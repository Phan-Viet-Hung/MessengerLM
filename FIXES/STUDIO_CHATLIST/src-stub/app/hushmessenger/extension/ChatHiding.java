package app.hushmessenger.extension;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * Compile-time stub of the real HushMessenger class that lives in classes15.dex.
 * Only the members ChatVault touches are declared here. This file is never packaged
 * into the new dex: it is compiled to a separate classpath directory.
 */
public final class ChatHiding {
    static Route route;

    private ChatHiding() {
    }

    public static Object inboxRows(Object supplier, Object rows) {
        return rows;
    }

    static final class Route {
        final Field menuSummary;
        final Class<?> menu;
        final Class<?> summary;

        Route(Field menuSummary, Class<?> menu, Class<?> summary) {
            this.menuSummary = menuSummary;
            this.menu = menu;
            this.summary = summary;
        }

        String key(Object summary) {
            return null;
        }

        String name(Object summary, String accountId) {
            return null;
        }

        Object row(int id, String description, String title, String... icons) {
            return null;
        }
    }
}
