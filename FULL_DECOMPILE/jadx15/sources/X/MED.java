package X;

import kotlin.enums.EnumEntries;
import redex.$StoreFenceHelper;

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
public final class MED {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MED[] A01;
    public static final MED A02;
    public final long containerSize;
    public final int containerSizeDp;
    public final NSA mappedSize;
    public final int photoSizePx;
    public final long profilePhotoSize;
    public final 5vf protectionBorderWidthToken;

    static {
        long jA0d = 2J6.A0d(24);
        5vf r4 = 5vf.A0Y;
        MED med = new MED(r4, MI2.SIZE_16, "SIZE_24", 0, 16, 24, jA0d, jA0d);
        A02 = med;
        long jA0d2 = 2J6.A0d(32);
        MED med2 = new MED(r4, MI2.SIZE_20, "SIZE_32", 1, 20, 32, jA0d2, jA0d2);
        long jA0d3 = 2J6.A0d(40);
        MED med3 = new MED(r4, MI2.SIZE_24, "SIZE_40", 2, 24, 40, jA0d3, jA0d3);
        long jA0d4 = 2J6.A0d(52);
        MED med4 = new MED(r4, MI2.SIZE_32, "SIZE_52", 3, 32, 52, jA0d4, jA0d4);
        long jA0d5 = 2J6.A0d(60);
        MED med5 = new MED(r4, MI2.SIZE_40, "SIZE_60", 4, 40, 60, jA0d5, jA0d5);
        long jA0d6 = 2J6.A0d(72);
        long jA0d7 = 2J6.A0d(48);
        C5629Msz c5629Msz = new C5629Msz();
        c5629Msz.A00 = jA0d7;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        MED med6 = new MED(r4, c5629Msz, "SIZE_72", 5, 48, 72, jA0d6, jA0d6);
        long jA0d8 = 2J6.A0d(96);
        5vf r31 = 5vf.A0Z;
        MED med7 = new MED(r31, MI2.SIZE_60, "SIZE_96", 6, 60, 96, jA0d8, jA0d8);
        long jA0d9 = 2J6.A0d(132);
        long jA0d10 = 2J6.A0d(90);
        C5629Msz c5629Msz2 = new C5629Msz();
        c5629Msz2.A00 = jA0d10;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        MED med8 = new MED(r31, c5629Msz2, "SIZE_132", 7, 90, 132, jA0d9, jA0d9);
        long jA0d11 = 2J6.A0d(172);
        long jA0d12 = 2J6.A0d(112);
        C5629Msz c5629Msz3 = new C5629Msz();
        c5629Msz3.A00 = jA0d12;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        MED[] medArr = {med, med2, med3, med4, med5, med6, med7, med8, new MED(r31, c5629Msz3, "SIZE_172", 8, 112, 172, jA0d11, jA0d11)};
        A01 = medArr;
        A00 = 39G.A00(medArr);
    }

    public MED(5vf r1, NSA nsa, String str, int i, int i2, int i3, long j, long j2) {
        super(str, i);
        this.profilePhotoSize = j;
        this.photoSizePx = i2;
        this.containerSize = j2;
        this.containerSizeDp = i3;
        this.protectionBorderWidthToken = r1;
        this.mappedSize = nsa;
    }

    public static MED valueOf(String str) {
        return (MED) Enum.valueOf(MED.class, str);
    }

    public static MED[] values() {
        return (MED[]) A01.clone();
    }
}
