package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v13 X.MDZ[], still in use, count: 1, list:
  (r0v13 X.MDZ[]) from 0x00a3: INVOKE (r0v13 X.MDZ[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MDZ {
    TOGGLE_ON("Toggle On"),
    TOGGLE_OFF("Toggle Off"),
    DRAG_TO_DISMISS("Drag to Dismiss"),
    /* JADX INFO: Fake field, exist only in values array */
    PAGINATED_SWIPE("Paginated Swipe"),
    PULL_TO_REFRESH("Pull to Refresh"),
    SELECTION("Selection"),
    LONG_PRESS("Long Press"),
    DRAG_BOUNDARY("Drag Boundary"),
    DRAG_TO_NAVIGATE("Drag to Navigate"),
    /* JADX INFO: Fake field, exist only in values array */
    ERROR("Error"),
    SUCCESS("Success"),
    /* JADX INFO: Fake field, exist only in values array */
    WARNING("Warning"),
    NON_FDS("Non-FDS");

    public static final /* synthetic */ EnumEntries A00;
    public final String stringValue;

    static {
        A00 = 39G.A00(mdzArr);
    }

    public MDZ(String str) {
        super(str, i);
        this.stringValue = str;
    }

    public static MDZ valueOf(String str) {
        return (MDZ) Enum.valueOf(MDZ.class, str);
    }

    public static MDZ[] values() {
        return (MDZ[]) A01.clone();
    }
}
