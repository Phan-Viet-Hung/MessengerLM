package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 X.MDF[], still in use, count: 1, list:
  (r0v3 X.MDF[]) from 0x002a: INVOKE (r0v3 X.MDF[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MDF {
    A03(0),
    A02(1),
    A04(2);

    public static final /* synthetic */ EnumEntries A00;
    public final 2Qs textAlignment;

    static {
        A00 = 39G.A00(mdfArr);
    }

    public MDF(int i) {
        super(str, i);
        this.textAlignment = 2qs;
    }

    public static MDF valueOf(String str) {
        return (MDF) Enum.valueOf(MDF.class, str);
    }

    public static MDF[] values() {
        return (MDF[]) A01.clone();
    }
}
