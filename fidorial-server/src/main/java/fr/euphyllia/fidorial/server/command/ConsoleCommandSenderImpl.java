package fr.euphyllia.fidorial.server.command;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.network.serialization.util.nbt.ComponentResolver;
import fr.fidorial.command.CommandSource;
import fr.fidorial.command.ConsoleCommandSender;
import fr.fidorial.permission.PermissionRegistry;
import fr.fidorial.permission.PermissionResolver;
import fr.fidorial.permission.PermissionState;
import fr.fidorial.permission.PermissionStateHolder;
import fr.fidorial.service.ServiceRegistry;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.permission.PermissionChecker;
import net.kyori.adventure.pointer.Pointers;
import net.kyori.adventure.pointer.PointersSupplier;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import net.kyori.adventure.translation.GlobalTranslator;

import java.util.List;
import java.util.Locale;

public final class ConsoleCommandSenderImpl implements ConsoleCommandSender, PermissionStateHolder {

    public static final ComponentLogger LOGGER = ComponentLogger.logger("Console");
    private static final PointersSupplier<ConsoleCommandSenderImpl> pointers = PointersSupplier.<ConsoleCommandSenderImpl>builder()
            .resolving(Identity.NAME, ConsoleCommandSenderImpl::name)
            .resolving(Identity.LOCALE, ConsoleCommandSenderImpl::locale)
            .resolving(PermissionChecker.POINTER, sender -> sender::permissionState)
            .build();

    private final FidorialServer server;
    private final PermissionState permissions;
    private Locale locale = Locale.US;

    /**
     * @param server             the server, only used once it is running (default world)
     * @param permissionRegistry the known permissions
     * @param services           where to look for plugin permission resolvers
     */
    public ConsoleCommandSenderImpl(final FidorialServer server, final PermissionRegistry permissionRegistry, final ServiceRegistry services) {
        this.server = server;
        this.permissions = new PermissionState(
                this,
                permissionRegistry,
                () -> services
                        .find(PermissionResolver.class)
                        .map(List::of)
                        .orElseGet(List::of));
    }

    public void setLocale(final String language) {
        this.locale = Locale.forLanguageTag(language);
    }

    public void setLocale(final Locale locale) {
        this.locale = locale;
    }

    public Locale locale() {
        return this.locale;
    }

    @Override
    public Pointers pointers() {
        return pointers.view(this);
    }

    @Override
    public void sendMessage(final Component message) {
        final Component resolved = ComponentResolver.resolve(message, this.commandSource());
        LOGGER.info(GlobalTranslator.render(resolved, locale()));
    }

    @Override
    public String name() {
        return "Console";
    }

    @Override
    public PermissionState permissions() {
        return permissions;
    }

    @Override
    public boolean isOperator() {
        return true;
    }

    @Override
    public void setOperator(final boolean operator) {
        throw new UnsupportedOperationException("The console is always an operator");
    }

    @Override
    public FidorialServer server() {
        return server;
    }

    @Override
    public CommandSource commandSource() {
        final CommandSource source = CommandSource.of(this);
        return server.worlds().manager().defaultWorld()
                .map(world -> source.at(world.spawnLocation()))
                .orElse(source);
    }
}
