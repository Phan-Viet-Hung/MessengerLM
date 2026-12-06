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
public final class MEB {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MEB[] A01;
    public static final MEB A02;
    public static final MEB A03;
    public static final MEB A04;
    public final 1js addOnIconColor;
    public final 1js backgroundColor;
    public final EnumC4092MBm overlayType;
    public final 1js strokeColor;
    public final 1js textColor;

    static {
        1js r1 = 1js.A0M;
        1js r2 = 1js.A26;
        1js r3 = 1js.A0I;
        1js r4 = 1js.A22;
        EnumC4092MBm enumC4092MBm = EnumC4092MBm.NON_MEDIA;
        MEB meb = new MEB(r1, r2, r3, r4, enumC4092MBm, "PRIMARY", 0);
        A02 = meb;
        MEB meb2 = new MEB(r1, 1js.A2C, r3, 1js.A29, enumC4092MBm, "PRIMARY_DEEMPHASIZED", 1);
        A03 = meb2;
        1js r8 = 1js.A1T;
        1js r9 = 1js.A1a;
        1js r10 = 1js.A0J;
        1js r11 = 1js.A1W;
        EnumC4092MBm enumC4092MBm2 = EnumC4092MBm.NON_MEDIA_ON_MEDIA;
        MEB meb3 = new MEB(r8, r9, r10, r11, enumC4092MBm2, "PRIMARY_ON_MEDIA", 2);
        1js r14 = 1js.A1S;
        1js r15 = 1js.A1Z;
        1js r17 = 1js.A1V;
        EnumC4092MBm enumC4092MBm3 = EnumC4092MBm.HIGH_CONTRAST;
        MEB meb4 = new MEB(r14, r15, null, r17, enumC4092MBm3, "PRIMARY_ON_COLOR", 3);
        MEB meb5 = new MEB(1js.A1x, r2, null, r4, enumC4092MBm, "SECONDARY", 4);
        A04 = meb5;
        MEB[] mebArr = {meb, meb2, meb3, meb4, meb5, new MEB(1js.A20, 1js.A28, null, 1js.A24, enumC4092MBm2, "SECONDARY_ON_MEDIA", 5), new MEB(1js.A1z, 1js.A27, null, 1js.A23, enumC4092MBm3, "SECONDARY_ON_COLOR", 6)};
        A01 = mebArr;
        A00 = 39G.A00(mebArr);
    }

    public MEB(1js r1, 1js r2, 1js r3, 1js r4, EnumC4092MBm enumC4092MBm, String str, int i) {
        super(str, i);
        this.backgroundColor = r1;
        this.textColor = r2;
        this.strokeColor = r3;
        this.addOnIconColor = r4;
        this.overlayType = enumC4092MBm;
    }

    public static MEB valueOf(String str) {
        return (MEB) Enum.valueOf(MEB.class, str);
    }

    public static MEB[] values() {
        return (MEB[]) A01.clone();
    }
}
