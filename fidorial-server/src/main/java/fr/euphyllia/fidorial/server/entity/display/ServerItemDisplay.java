package fr.euphyllia.fidorial.server.entity.display;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.item.data.ItemStackData;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetEntityMetadataPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetEntityMetadataPacket.Entry;
import fr.fidorial.entity.ItemDisplay;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.FinePosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;

import java.util.UUID;

public final class ServerItemDisplay extends AbstractDisplayedEntity implements ItemDisplay {

    private static final int METADATA_TRANSLATION = 11;
    private static final int METADATA_SCALE = 12;
    private static final int METADATA_ITEM = 23;
    private static final int METADATA_TRANSFORM = 24;
    private static final int METADATA_TYPE_SLOT = 7;

    private volatile ItemStack item;
    private volatile Transform transform = Transform.NONE;
    private volatile FinePosition translation = Position.fine(0, 0, 0);
    private volatile FinePosition scale = Position.fine(1, 1, 1);

    public ServerItemDisplay(final int entityId, final UUID uuid, final Location location, final ItemStack item) {
        super(entityId, uuid, EntityTypes.ITEM_DISPLAY, location);
        this.item = item;
    }

    @Override
    public ItemStack item() {
        return item;
    }

    @Override
    public void setItem(final ItemStack item) {
        Preconditions.checkArgument(item != null, "The item must not be null");
        this.item = item;
        changed();
    }

    @Override
    public Transform transform() {
        return transform;
    }

    @Override
    public void setTransform(final Transform transform) {
        Preconditions.checkArgument(transform != null, "The transform must not be null");
        this.transform = transform;
        changed();
    }

    @Override
    public FinePosition translation() {
        return translation;
    }

    @Override
    public void setTranslation(final FinePosition translation) {
        Preconditions.checkArgument(translation != null, "The translation must not be null");
        this.translation = translation;
        changed();
    }

    @Override
    public FinePosition scale() {
        return scale;
    }

    @Override
    public void setScale(final FinePosition scale) {
        Preconditions.checkArgument(scale != null, "The scale must not be null");
        this.scale = scale;
        changed();
    }

    @Override
    protected ClientboundSetEntityMetadataPacket metadata() {
        final FinePosition offset = translation;
        final FinePosition factor = scale;
        // the wire ids of the transforms are their declaration order
        return ClientboundSetEntityMetadataPacket.of(entityId(),
                Entry.ofVector3(METADATA_TRANSLATION, (float) offset.x(), (float) offset.y(), (float) offset.z()),
                Entry.ofVector3(METADATA_SCALE, (float) factor.x(), (float) factor.y(), (float) factor.z()),
                Entry.raw(METADATA_ITEM, METADATA_TYPE_SLOT, ItemStackData.SLOT, item),
                Entry.ofByte(METADATA_TRANSFORM, transform.ordinal()));
    }
}
