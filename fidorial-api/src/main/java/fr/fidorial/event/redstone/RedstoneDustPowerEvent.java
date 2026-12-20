package fr.fidorial.event.redstone;

import fr.fidorial.event.Cancellable;

/// Fired when redstone dust is about to change the power it carries, as a signal spreads along a
/// line of dust or fades from it: one event per dust whose power changes.
///
/// The event is fired whatever implementation of redstone dust the world uses. With the vanilla
/// one, dust takes its power from its own neighbours, one dust at a time, and may go through several
/// levels before settling. With Alternate Current, the power of a whole network of dust is worked out
/// at once, and each dust only fires the event for the level it settles on.
///
/// Changing [the new power][#setNewPower(int)] changes what the dust carries, and so what
/// it passes on to the dust after it. Cancelling the event keeps the power the dust carries, as if
/// [#oldPower()] had been set as the new power.
///
/// @since 0.1.0
public interface RedstoneDustPowerEvent extends RedstoneEvent, Cancellable {

    /// The lowest power redstone dust carries.
    ///
    /// @since 0.1.0
    int MIN_POWER = 0;

    /// The highest power redstone dust carries.
    ///
    /// @since 0.1.0
    int MAX_POWER = 15;

    /// {@return the power the dust carries, from `0` to `15`}
    ///
    /// @since 0.1.0
    int oldPower();

    /// {@return the power the dust is about to carry, from `0` to `15`}
    ///
    /// @since 0.1.0
    int newPower();

    /// Sets the power the dust carries once the event is over, in place of the one the signal gives
    /// it. The dust passes it on to the dust it powers, one less per block.
    ///
    /// @param newPower the power, from `0` to `15`
    /// @throws IllegalArgumentException if the power is not between [#MIN_POWER] and [#MAX_POWER]
    /// @since 0.1.0
    void setNewPower(int newPower);

    /// {@return the power the dust carries once the event is over: [#oldPower()] if the event is
    /// cancelled, [#newPower()] otherwise}
    ///
    /// @since 0.1.0
    default int resultingPower() {
        return isCancelled() ? oldPower() : newPower();
    }
}
