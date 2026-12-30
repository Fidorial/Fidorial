import fr.euphyllia.fidorial.server.adventure.providers.AdventurePropertiesDefaultOverrideProviderImpl;
import fr.euphyllia.fidorial.server.adventure.providers.ClickCallbackProviderImpl;
import fr.euphyllia.fidorial.server.adventure.providers.ComponentLoggerProviderImpl;
import fr.euphyllia.fidorial.server.adventure.providers.DataComponentValueConverterProviderImpl;
import fr.euphyllia.fidorial.server.command.brigadier.MessageComponentSerializerImpl;
import fr.euphyllia.fidorial.server.command.brigadier.argument.FidorialArguments;
import fr.euphyllia.fidorial.server.recipe.FidorialRecipeFactory;
import org.jspecify.annotations.NullMarked;

@NullMarked
module fr.fidorial.server {
    requires com.google.common;
    requires com.google.errorprone.annotations;
    requires com.google.gson;
    requires com.google.guice;
    requires dev.faststats.config;
    requires dev.faststats;
    requires fr.fidorial.auth;
    requires fr.fidorial;
    requires io.netty.buffer;
    requires io.netty.codec;
    requires io.netty.codec.haproxy;
    requires io.netty.transport.classes.epoll;
    requires io.netty.transport.classes.io_uring;
    requires io.netty.transport.classes.kqueue;
    requires io.netty.transport.unix.common;
    requires io.netty.transport;
    requires io.papermc.crumple;
    requires io.papermc.pearl.console.log4j;
    requires java.management;
    requires java.net.http;
    requires java.sql;
    requires net.kyori.adventure.api;
    requires net.kyori.adventure.key;
    requires net.kyori.adventure.text.logger.slf4j;
    requires net.kyori.adventure.text.minimessage;
    requires net.kyori.adventure.text.serializer.ansi;
    requires net.kyori.adventure.text.serializer.gson;
    requires net.kyori.adventure.text.serializer.plain;
    requires org.jline.reader;
    requires org.jline.terminal;
    requires org.slf4j;

    requires static org.jetbrains.annotations;
    requires static org.jspecify;
    requires net.kyori.adventure.nbt;
    requires io.github.classgraph;
    requires it.unimi.dsi.fastutil;
    requires io.papermc.adventurex.nbt.dfu;
    requires java.logging;
    requires java.instrument;
    requires org.lz4.java;
    requires com.github.luben.zstd_jni;
    requires fr.fidorial.bootstrap;

    requires static com.github.spotbugs.annotations;
    requires io.netty.common;
    requires org.geysermc.configurate.yaml;

    opens fr.euphyllia.fidorial.server.tests to fr.fidorial;
    opens fr.euphyllia.fidorial.server.tests.lighting to fr.fidorial;
    opens fr.euphyllia.fidorial.server.tests.redstone to fr.fidorial;
    opens fr.euphyllia.fidorial.server.permission to com.google.gson;
    opens fr.euphyllia.fidorial.server.moderation to com.google.gson;

    provides fr.fidorial.command.argument.Arguments with FidorialArguments;
    provides fr.fidorial.command.serializers.MessageComponentSerializer with MessageComponentSerializerImpl;
    provides fr.fidorial.recipe.RecipeFactory with FidorialRecipeFactory;
    provides net.kyori.adventure.text.event.DataComponentValueConverterRegistry.Provider
            with DataComponentValueConverterProviderImpl;
    provides net.kyori.adventure.text.event.ClickCallback.Provider with ClickCallbackProviderImpl;
    provides net.kyori.adventure.text.logger.slf4j.ComponentLoggerProvider with ComponentLoggerProviderImpl;
    provides net.kyori.adventure.internal.properties.AdventureProperties.DefaultOverrideProvider
            with AdventurePropertiesDefaultOverrideProviderImpl;
}
