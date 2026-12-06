package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 X.MDx[], still in use, count: 1, list:
  (r0v2 X.MDx[]) from 0x0020: INVOKE (r0v2 X.MDx[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MDx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4154MDx {
    A02(0, 0),
    A03(1, 8);

    public static final /* synthetic */ EnumEntries A00;
    public final int borderWidth;
    public final ANe fdsShapeType;
    public final int glimmerBorderRadius;

    static {
        A00 = 39G.A00(enumC4154MDxArr);
    }

    public EnumC4154MDx(int i, int i2) {
        super(str, i);
        this.borderWidth = 1;
        this.glimmerBorderRadius = i2;
        this.fdsShapeType = aNe;
    }

    public static EnumC4154MDx valueOf(String str) {
        return (EnumC4154MDx) Enum.valueOf(EnumC4154MDx.class, str);
    }

    public static EnumC4154MDx[] values() {
        return (EnumC4154MDx[]) A01.clone();
    }
}
