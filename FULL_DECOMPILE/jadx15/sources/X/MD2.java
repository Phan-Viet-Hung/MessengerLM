package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 X.MD2[], still in use, count: 1, list:
  (r0v2 X.MD2[]) from 0x001e: INVOKE (r0v2 X.MD2[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MD2 {
    A02(0),
    A03(1);

    public static final /* synthetic */ EnumEntries A00;
    public final EnumC4090MBk hierarchyLevel;

    static {
        A00 = 39G.A00(md2Arr);
    }

    public MD2(int i) {
        super(str, i);
        this.hierarchyLevel = enumC4090MBk;
    }

    public static MD2 valueOf(String str) {
        return (MD2) Enum.valueOf(MD2.class, str);
    }

    public static MD2[] values() {
        return (MD2[]) A01.clone();
    }
}
