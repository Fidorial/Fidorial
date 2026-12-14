package fr.euphyllia.fidorial.server.network.protocol.proxy;

import com.google.common.base.Preconditions;
import com.google.common.net.InetAddresses;

import java.net.InetAddress;

/**
 * A block of IP addresses, written in CIDR notation: {@code 10.0.0.0/8}, {@code 2001:db8::/32}. A bare
 * address, such as {@code 192.0.2.10}, is the block of that address alone.
 *
 * <p>An IPv4 block holds no IPv6 address and the other way round.</p>
 *
 * @param network      an address of the block: the bits past the prefix are ignored
 * @param prefixLength the number of leading bits every address of the block shares with {@code network}
 */
public record AddressRange(InetAddress network, int prefixLength) {

    /**
     * Checks the arguments.
     *
     * @throws IllegalArgumentException if {@code network} is null, or {@code prefixLength} is not between
     *                                  0 and its number of bits
     */
    public AddressRange {
        Preconditions.checkArgument(network != null, "The network of an address range must not be null");
        final int bits = bits(network);
        Preconditions.checkArgument(prefixLength >= 0 && prefixLength <= bits,
                "The prefix length of %s must be between 0 and %s, not %s", network.getHostAddress(), bits, prefixLength);
    }

    /**
     * Reads a block in CIDR notation, or a bare address. Host names are refused: nothing is resolved.
     *
     * @param text the block, such as {@code 10.0.0.0/8} or {@code ::1}
     * @return the block
     * @throws IllegalArgumentException if {@code text} is neither an IP address nor a CIDR block
     */
    public static AddressRange parse(final String text) {
        final String value = text.strip();
        final int slash = value.indexOf('/');
        final InetAddress address = InetAddresses.forString(slash < 0 ? value : value.substring(0, slash));
        if (slash < 0) {
            return new AddressRange(address, bits(address));
        }
        final String prefix = value.substring(slash + 1);
        if (prefix.isEmpty() || prefix.length() > 3 || !prefix.chars().allMatch(c -> c >= '0' && c <= '9')) {
            throw new IllegalArgumentException("Not a prefix length: '" + prefix + "'");
        }
        return new AddressRange(address, Integer.parseInt(prefix));
    }

    /**
     * Checks whether an address belongs to this block.
     *
     * @param address the address
     * @return {@code true} if its first {@link #prefixLength()} bits are those of {@link #network()}
     */
    public boolean contains(final InetAddress address) {
        final byte[] network = this.network.getAddress();
        final byte[] candidate = address.getAddress();
        if (network.length != candidate.length) {
            return false;
        }
        int remaining = prefixLength;
        for (int i = 0; remaining > 0; i++, remaining -= Byte.SIZE) {
            final int mask = remaining >= Byte.SIZE ? 0xFF : (0xFF << (Byte.SIZE - remaining)) & 0xFF;
            if ((network[i] & mask) != (candidate[i] & mask)) {
                return false;
            }
        }
        return true;
    }

    private static int bits(final InetAddress address) {
        return address.getAddress().length * Byte.SIZE;
    }

    /**
     * Writes the block as {@link #parse(String)} reads it: without the prefix length when it is the
     * block of a single address.
     */
    @Override
    public String toString() {
        final String address = InetAddresses.toAddrString(network);
        return prefixLength == bits(network) ? address : address + "/" + prefixLength;
    }
}
