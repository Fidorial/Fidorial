package fr.euphyllia.fidorial.server.events.chat;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.chat.SignedChatEvent;
import net.kyori.adventure.chat.SignedMessage;
import net.kyori.adventure.text.Component;

public final class SignedChatEventImpl extends ChatEventImpl implements SignedChatEvent {

    private final SignedMessage signedMessage;

    public SignedChatEventImpl(final Player player, final SignedMessage signedMessage) {
        super(player, contentOf(signedMessage));
        Preconditions.checkArgument(signedMessage != null, "The signed message of a player signed chat event must not be null");
        this.signedMessage = signedMessage;
    }

    private static Component contentOf(final SignedMessage signedMessage) {
        final Component unsigned = signedMessage.unsignedContent();
        return unsigned != null ? unsigned : Component.text(signedMessage.message());
    }

    @Override
    public SignedMessage signedMessage() {
        return signedMessage;
    }
}
