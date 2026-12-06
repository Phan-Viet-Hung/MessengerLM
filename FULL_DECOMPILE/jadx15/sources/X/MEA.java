package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A06' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MEA {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MEA[] A01;
    public static final MEA A02;
    public static final MEA A03;
    public static final MEA A04;
    public static final MEA A05;
    public static final MEA A06;
    public final 1QY closedTransition;
    public final 1QY openTransition;
    public final 1QY openTransitionWithoutEnter;
    public final ME3 style;

    static {
        ME3 me3 = ME3.A03;
        1QY r3 = MWA.A04;
        1QY r4 = MWA.A03;
        1QY r5 = MWA.A05;
        MEA mea = new MEA(me3, r3, r4, r5, "TRANSPARENT", 0);
        A06 = mea;
        MEA mea2 = new MEA(me3, r3, r4, r5, "FLAT", 1);
        A03 = mea2;
        MEA mea3 = new MEA(ME3.A02, MWA.A01, MWA.A00, MWA.A02, "ELEVATED", 2);
        A02 = mea3;
        MEA mea4 = new MEA(ME3.A05, r3, r4, r5, "SURFACE", 3);
        A05 = mea4;
        MEA mea5 = new MEA(ME3.A04, r3, r4, r5, "MEDIA", 4);
        A04 = mea5;
        MEA[] meaArr = {mea, mea2, mea3, mea4, mea5};
        A01 = meaArr;
        A00 = 39G.A00(meaArr);
    }

    public MEA(ME3 me3, 1QY r2, 1QY r3, 1QY r4, String str, int i) {
        super(str, i);
        this.style = me3;
        this.openTransition = r2;
        this.closedTransition = r3;
        this.openTransitionWithoutEnter = r4;
    }

    public static MEA valueOf(String str) {
        return (MEA) Enum.valueOf(MEA.class, str);
    }

    public static MEA[] values() {
        return (MEA[]) A01.clone();
    }
}
