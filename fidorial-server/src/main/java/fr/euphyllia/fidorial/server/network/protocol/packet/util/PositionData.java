package fr.euphyllia.fidorial.server.network.protocol.packet.util;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkCodec;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkRecordCodec;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;
import org.jspecify.annotations.Nullable;

@SuppressWarnings("unused")
public final class PositionData {

    private PositionData() {
    }

    public record Vec3D(double x, double y, double z) {
        public static final NetworkCodec<PacketBuffer, Vec3D> CODEC = NetworkRecordCodec.builder()
                .required(Vec3D::x, PrimitiveCodecs.DOUBLE)
                .required(Vec3D::y, PrimitiveCodecs.DOUBLE)
                .required(Vec3D::z, PrimitiveCodecs.DOUBLE)
                .build(Vec3D::new);
    }

    public record DeltaVec3D(short x, short y, short z) {
        public static final NetworkCodec<PacketBuffer, DeltaVec3D> CODEC = NetworkRecordCodec.builder()
                .required(DeltaVec3D::x, PrimitiveCodecs.SHORT)
                .required(DeltaVec3D::y, PrimitiveCodecs.SHORT)
                .required(DeltaVec3D::z, PrimitiveCodecs.SHORT)
                .build(DeltaVec3D::new);

        private static final double SCALE = 4096.0;
        private static final long MIN = -32768L;
        private static final long MAX = 32767L;

        public static @Nullable DeltaVec3D between(final Vec3D prev, final Vec3D current) {
            final long dx = encode(current.x()) - encode(prev.x());
            final long dy = encode(current.y()) - encode(prev.y());
            final long dz = encode(current.z()) - encode(prev.z());
            if (isTooBig(dx) || isTooBig(dy) || isTooBig(dz)) {
                return null;
            }
            return new DeltaVec3D((short) dx, (short) dy, (short) dz);
        }

        private static long encode(final double v) {
            return Math.round(v * SCALE);
        }

        private static boolean isTooBig(final long v) {
            return v < MIN || v > MAX;
        }
    }

    public record VelocityVec3D(double x, double y, double z) {
        public static final NetworkCodec<PacketBuffer, VelocityVec3D> CODEC = NetworkCodec.of(
                buf -> {
                    final double[] velocity = buf.readLpVec3();
                    return new VelocityVec3D(velocity[0], velocity[1], velocity[2]);
                },
                (buf, value) -> buf.writeLpVec3(value.x, value.y, value.z));
    }

    public record FloatRotation(float yaw, float pitch) {
        public static final NetworkCodec<PacketBuffer, FloatRotation> CODEC = NetworkRecordCodec.builder()
                .required(FloatRotation::yaw, PrimitiveCodecs.FLOAT)
                .required(FloatRotation::pitch, PrimitiveCodecs.FLOAT)
                .build(FloatRotation::new);
    }

    public record AngleRotation(float yaw, float pitch) {
        public static final NetworkCodec<PacketBuffer, AngleRotation> CODEC = NetworkRecordCodec.builder()
                .required(AngleRotation::yaw, PrimitiveCodecs.ANGLE)
                .required(AngleRotation::pitch, PrimitiveCodecs.ANGLE)
                .build(AngleRotation::new);
    }

    public record PositionMoveRotationData(Vec3D position, Vec3D deltaMovement, FloatRotation rotation) {
        public static final NetworkCodec<PacketBuffer, PositionMoveRotationData> CODEC = NetworkRecordCodec.builder()
                .required(PositionMoveRotationData::position, Vec3D.CODEC)
                .required(PositionMoveRotationData::deltaMovement, Vec3D.CODEC)
                .required(PositionMoveRotationData::rotation, FloatRotation.CODEC)
                .build(PositionMoveRotationData::new);
    }

    public record LinearPositionPath(Vec3D position) {
        public static final NetworkEncoder<PacketBuffer, LinearPositionPath> CODEC = NetworkEncoder
                .constant(PrimitiveCodecs.VAR_INT, 0) // position tag (0 = linear (absolute), 1 = stepped (interpolated multi-tick path))
                .then(Vec3D.CODEC, LinearPositionPath::position);
    }
}
