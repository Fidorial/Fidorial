package fr.fidorial.scheduler;

/// The order scheduled ticks due on the same game tick run in: every [#EXTREMELY_HIGH] tick
/// first, then every [#VERY_HIGH] one, and so on. Ticks of the same priority run in the order
/// they were scheduled.
///
/// @since 0.1.0
public enum TickPriority {
    /// Runs before every other tick.
    EXTREMELY_HIGH,
    /// Runs right after [#EXTREMELY_HIGH].
    VERY_HIGH,
    /// Runs right after [#VERY_HIGH].
    HIGH,
    /// The default priority.
    NORMAL,
    /// Runs right after [#NORMAL].
    LOW,
    /// Runs right after [#LOW].
    VERY_LOW,
    /// Runs after every other tick.
    EXTREMELY_LOW
}
