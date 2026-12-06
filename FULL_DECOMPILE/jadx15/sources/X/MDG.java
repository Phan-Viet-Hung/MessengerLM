package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 X.MDG[], still in use, count: 1, list:
  (r0v3 X.MDG[]) from 0x002a: INVOKE (r0v3 X.MDG[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MDG {
    A03(0),
    A04(1),
    A02(2);

    public static final /* synthetic */ EnumEntries A00;
    public final 2qm badgeType;

    static {
        A00 = 39G.A00(mdgArr);
    }

    public MDG(int i) {
        super(str, i);
        this.badgeType = 2qmVar;
    }

    public static MDG valueOf(String str) {
        return (MDG) Enum.valueOf(MDG.class, str);
    }

    public static MDG[] values() {
        return (MDG[]) A01.clone();
    }
}
