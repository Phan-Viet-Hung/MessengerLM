package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 X.MAO[], still in use, count: 1, list:
  (r0v2 X.MAO[]) from 0x0018: INVOKE (r0v2 X.MAO[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MAO {
    SEND,
    /* JADX INFO: Fake field, exist only in values array */
    PREFILL;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(maoArr);
    }

    public MAO() {
        super(str, i);
    }

    public static MAO valueOf(String str) {
        return (MAO) Enum.valueOf(MAO.class, str);
    }

    public static MAO[] values() {
        return (MAO[]) A01.clone();
    }
}
