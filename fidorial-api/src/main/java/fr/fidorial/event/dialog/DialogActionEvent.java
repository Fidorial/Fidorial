package fr.fidorial.event.dialog;

import fr.fidorial.annotation.SinceMinecraft;
import fr.fidorial.dialog.DialogAction;
import fr.fidorial.dialog.DialogResponse;
import fr.fidorial.event.player.PlayerEvent;
import net.kyori.adventure.key.Key;

/// Fired when a player presses a dialog button carrying a
/// [`custom`][DialogAction#custom(Key)] or
/// [dynamic custom][DialogAction#dynamicCustom(Key)] action.
///
/// Fired on the thread of the player.
///
/// @since 0.1.0
@SinceMinecraft("1.21.6")
public interface DialogActionEvent extends PlayerEvent {

    /// {@return the identifier the action was declared with}
    ///
    /// @since 0.1.0
    Key id();

    /// {@return the input values the player submitted, empty for a static custom action}
    ///
    /// @since 0.1.0
    DialogResponse response();
}
