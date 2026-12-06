package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 X.MDi[], still in use, count: 1, list:
  (r0v2 X.MDi[]) from 0x0021: INVOKE (r0v2 X.MDi[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MDi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4139MDi {
    A03(1.0f, 0),
    A02(0.0f, 1);

    public static final /* synthetic */ EnumEntries A00;
    public final 2JS alignSelf;
    public final float flexGrow;

    static {
        A00 = 39G.A00(enumC4139MDiArr);
    }

    public EnumC4139MDi(float f, int i) {
        super(str, i);
        this.alignSelf = 2js;
        this.flexGrow = f;
    }

    public static EnumC4139MDi valueOf(String str) {
        return (EnumC4139MDi) Enum.valueOf(EnumC4139MDi.class, str);
    }

    public static EnumC4139MDi[] values() {
        return (EnumC4139MDi[]) A01.clone();
    }
}
