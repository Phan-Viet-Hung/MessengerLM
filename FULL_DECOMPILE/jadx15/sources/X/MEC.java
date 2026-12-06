package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A02' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MEC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MEC[] A01;
    public static final MEC A02;
    public static final MEC A03;
    public static final MEC A04;
    public static final MEC A05;
    public static final MEC A06;
    public static final MEC A07;
    public static final MEC A08;
    public final 1js backgroundColor;
    public final 1js disabledBackgroundColor;
    public final 1js iconColor;
    public final boolean isPrimary;
    public final 1js textColor;

    static {
        1js r1 = 1js.A1R;
        1js r2 = 1js.A1Y;
        1js r3 = 1js.A1U;
        1js r4 = 1js.A0e;
        MEC mec = new MEC(r1, r2, r3, r4, "PRIMARY", 0, true);
        A02 = mec;
        MEC mec2 = new MEC(1js.A1b, 1js.A1d, 1js.A1c, r4, "PRIMARY_DEEMPHASIZED", 1, true);
        A03 = mec2;
        1js r7 = 1js.A1T;
        MEC mec3 = new MEC(r7, 1js.A1a, 1js.A1W, r7, "PRIMARY_ON_MEDIA", 2, true);
        A05 = mec3;
        1js r15 = 1js.A1S;
        MEC mec4 = new MEC(r15, 1js.A1Z, 1js.A1V, r15, "PRIMARY_ON_COLOR", 3, true);
        A04 = mec4;
        MEC mec5 = new MEC(1js.A1y, 1js.A26, 1js.A22, r4, "SECONDARY", 4, false);
        A06 = mec5;
        1js r24 = 1js.A20;
        MEC mec6 = new MEC(r24, 1js.A28, 1js.A24, r24, "SECONDARY_ON_MEDIA", 5, false);
        A08 = mec6;
        1js r25 = 1js.A1z;
        MEC mec7 = new MEC(r25, 1js.A27, 1js.A23, r25, "SECONDARY_ON_COLOR", 6, false);
        A07 = mec7;
        MEC[] mecArr = {mec, mec2, mec3, mec4, mec5, mec6, mec7};
        A01 = mecArr;
        A00 = 39G.A00(mecArr);
    }

    public MEC(1js r1, 1js r2, 1js r3, 1js r4, String str, int i, boolean z) {
        super(str, i);
        this.backgroundColor = r1;
        this.textColor = r2;
        this.iconColor = r3;
        this.isPrimary = z;
        this.disabledBackgroundColor = r4;
    }

    public static MEC valueOf(String str) {
        return (MEC) Enum.valueOf(MEC.class, str);
    }

    public static MEC[] values() {
        return (MEC[]) A01.clone();
    }
}
