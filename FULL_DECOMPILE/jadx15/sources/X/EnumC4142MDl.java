package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 X.MDl[], still in use, count: 1, list:
  (r0v2 X.MDl[]) from 0x0024: INVOKE (r0v2 X.MDl[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MDl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4142MDl {
    A03(0, 2132020914),
    A02(1, 2132024436);

    public static final /* synthetic */ EnumEntries A00;
    public final int contentDescriptionRes;
    public final 1i4 iconName;

    static {
        A00 = 39G.A00(enumC4142MDlArr);
    }

    public EnumC4142MDl(int i, int i2) {
        super(str, i);
        this.iconName = 1i4Var;
        this.contentDescriptionRes = i2;
    }

    public static EnumC4142MDl valueOf(String str) {
        return (EnumC4142MDl) Enum.valueOf(EnumC4142MDl.class, str);
    }

    public static EnumC4142MDl[] values() {
        return (EnumC4142MDl[]) A01.clone();
    }
}
