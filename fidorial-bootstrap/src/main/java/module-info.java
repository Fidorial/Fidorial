import org.jspecify.annotations.NullMarked;

@NullMarked
module fr.fidorial.bootstrap {
    exports fr.euphyllia.fidorial.bootstrap;

    requires java.desktop;
    requires java.instrument;
    requires java.logging;
    requires java.management;
    requires java.net.http;
    requires java.scripting;
    requires java.sql;
    requires java.xml;
    requires jdk.management;
    requires jdk.unsupported;

    requires static org.jspecify;
}
