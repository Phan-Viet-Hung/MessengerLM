package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 X.MCX[], still in use, count: 1, list:
  (r0v2 X.MCX[]) from 0x001c: INVOKE (r0v2 X.MCX[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MCX {
    A02(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF19(1);

    public static final /* synthetic */ EnumEntries A00;
    public final 5Hc textStyle;

    static {
        A00 = 39G.A00(mcxArr);
    }

    public MCX(int i) {
        super(str, i);
        this.textStyle = 5hc;
    }

    public static MCX valueOf(String str) {
        return (MCX) Enum.valueOf(MCX.class, str);
    }

    public static MCX[] values() {
        return (MCX[]) A01.clone();
    }
}
