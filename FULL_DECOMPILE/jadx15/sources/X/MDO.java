package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 X.MDO[], still in use, count: 1, list:
  (r0v4 X.MDO[]) from 0x003a: INVOKE (r0v4 X.MDO[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MDO {
    SUBMIT(2132038760),
    NEXT(2132038724),
    SEE_STATS(2132038754),
    RETRY(2132038745);

    public static final /* synthetic */ EnumEntries A00;
    public final int labelRes;

    static {
        A00 = 39G.A00(mdoArr);
    }

    public MDO(int i) {
        super(str, i);
        this.labelRes = i;
    }

    public static MDO valueOf(String str) {
        return (MDO) Enum.valueOf(MDO.class, str);
    }

    public static MDO[] values() {
        return (MDO[]) A01.clone();
    }
}
