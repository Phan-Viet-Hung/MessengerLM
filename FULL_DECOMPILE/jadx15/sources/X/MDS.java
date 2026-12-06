package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v8 X.MDS[], still in use, count: 1, list:
  (r0v8 X.MDS[]) from 0x0062: INVOKE (r0v8 X.MDS[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MDS {
    /* JADX INFO: Fake field, exist only in values array */
    EF3(0),
    A02(1),
    A04(2),
    /* JADX INFO: Fake field, exist only in values array */
    EF6(3),
    A06(4),
    A05(5),
    A03(6),
    A07(7);

    public static final /* synthetic */ EnumEntries A00;
    public final EnumC4151MDu adaptation;

    static {
        A00 = 39G.A00(mdsArr);
    }

    public MDS(int i) {
        super(str, i);
        this.adaptation = enumC4151MDu;
    }

    public static MDS valueOf(String str) {
        return (MDS) Enum.valueOf(MDS.class, str);
    }

    public static MDS[] values() {
        return (MDS[]) A01.clone();
    }
}
