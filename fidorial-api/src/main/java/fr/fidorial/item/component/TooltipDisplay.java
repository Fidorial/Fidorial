package fr.fidorial.item.component;

import com.google.common.base.Preconditions;
import fr.fidorial.item.data.DataComponentType;
import fr.fidorial.registry.TypedKey;

import java.util.List;

/**
 * How the tooltip of a stack is shown, under {@code minecraft:tooltip_display}.
 *
 * @param splitLines       whether long lines of the tooltip are split and wrapped
 * @param hideTooltip      whether the stack has no tooltip at all
 * @param hiddenComponents the components whose lines are left out of the tooltip
 * @since 0.1.0
 */
public record TooltipDisplay(boolean splitLines, boolean hideTooltip, List<TypedKey<DataComponentType<?>>> hiddenComponents) {

    /**
     * The whole tooltip, with its long lines split.
     *
     * @since 0.1.0
     */
    public static final TooltipDisplay DEFAULT = new TooltipDisplay(true, false, List.of());

    /**
     * Creates how the tooltip of a stack is shown.
     *
     * @param splitLines       whether long lines of the tooltip are split and wrapped
     * @param hideTooltip      whether the stack has no tooltip at all
     * @param hiddenComponents the components whose lines are left out of the tooltip
     * @since 0.1.0
     */
    public TooltipDisplay {
        Preconditions.checkArgument(hiddenComponents != null, "The hidden components of a tooltip display must not be null");
        hiddenComponents = List.copyOf(hiddenComponents);
    }
}
