package X;

import java.util.Locale;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v11 X.L9G[], still in use, count: 1, list:
  (r0v11 X.L9G[]) from 0x0077: INVOKE (r0v11 X.L9G[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L9G {
    HAS_PREFETCH,
    CONTAINER_CONFIG_CLASS,
    KEYBOARD_MODE,
    IS_FULL_SCREEN,
    HAS_CONTAINER_TRANSITION,
    HAS_PARCELABLE_ARGS,
    CONTAINER_TYPE,
    DARK_THEME_CONFIG,
    LAYOUT_TYPE,
    PLATFORM_BEHAVIOR,
    ANALYTICS_TAG;

    public static final /* synthetic */ EnumEntries A00;
    public final String key;

    static {
        A00 = 39G.A00(l9gArr);
    }

    public L9G() {
        super(str, i);
        this.key = name().toLowerCase(Locale.ROOT);
    }

    public static L9G valueOf(String str) {
        return (L9G) Enum.valueOf(L9G.class, str);
    }

    public static L9G[] values() {
        return (L9G[]) A01.clone();
    }
}
