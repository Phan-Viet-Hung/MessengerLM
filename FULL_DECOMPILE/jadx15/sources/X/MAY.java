package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v6 X.MAY[], still in use, count: 1, list:
  (r0v6 X.MAY[]) from 0x003b: INVOKE (r0v6 X.MAY[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MAY {
    /* JADX INFO: Fake field, exist only in values array */
    FIXED_1_COLUMN_WITH_PEEK,
    FIXED_1_5_COLUMN,
    /* JADX INFO: Fake field, exist only in values array */
    FIXED_2_COLUMN_WITH_PEEK,
    /* JADX INFO: Fake field, exist only in values array */
    FIXED_3_COLUMN_WITH_PEEK,
    /* JADX INFO: Fake field, exist only in values array */
    FIXED_4_COLUMN_WITH_PEEK,
    VARIABLE_WIDTH;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(mayArr);
    }

    public MAY() {
        super(str, i);
    }

    public static MAY valueOf(String str) {
        return (MAY) Enum.valueOf(MAY.class, str);
    }

    public static MAY[] values() {
        return (MAY[]) A01.clone();
    }
}
