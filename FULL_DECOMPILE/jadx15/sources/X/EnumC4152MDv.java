package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v15 X.MDv[], still in use, count: 1, list:
  (r0v15 X.MDv[]) from 0x00e6: INVOKE (r0v15 X.MDv[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MDv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4152MDv {
    A03(0, 2132541776),
    A0A(1, 2132541781),
    A08(2, 2132541775),
    A0D(3, 2132541771),
    A07(4, 2132541773),
    A06(5, 2132541774),
    A0E(6, 2132541779),
    A0B(7, 2132541780),
    A02(8, 2132541782),
    A09(9, 2132541784),
    A0C(10, 2132541772),
    A05(11, 2132541778),
    A04(12, 2132541777),
    /* JADX INFO: Fake field, exist only in values array */
    EF195(13, 2132541783);

    public static final /* synthetic */ EnumEntries A00;
    public final Integer darkIconResId;
    public final int iconResId;

    static {
        A00 = 39G.A00(enumC4152MDvArr);
    }

    public EnumC4152MDv(int i, int i2) {
        super(str, i);
        this.iconResId = i2;
        this.darkIconResId = num;
    }

    public static EnumC4152MDv valueOf(String str) {
        return (EnumC4152MDv) Enum.valueOf(EnumC4152MDv.class, str);
    }

    public static EnumC4152MDv[] values() {
        return (EnumC4152MDv[]) A01.clone();
    }
}
