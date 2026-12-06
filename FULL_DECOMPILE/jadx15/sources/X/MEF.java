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
public final class MEF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MEF[] A01;
    public static final MEF A02;
    public static final MEF A03;
    public static final MEF A04;
    public final MB8 betweenItemDecoration;
    public final MB9 bubbleRenderStrategy;
    public final MBA bubbleStyle;
    public final int categoryTitleTopPaddingDp;
    public final MGY iconBackgroundColor;
    public final MPE itemConfig;

    static {
        MB8 mb8 = MB8.SPACING;
        MB9 mb9 = MB9.PER_ITEM;
        MBA mba = MBA.FILLED;
        MGY mgy = MGY.A2o;
        MBB mbb = MBB.CIRCLE;
        MPE mpe = new MPE();
        mpe.A03 = mbb;
        mpe.A01 = 32;
        mpe.A00 = 12;
        mpe.A02 = 60;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        MEF mef = new MEF(mgy, mb8, mb9, mba, mpe, "DEFAULT", 0, 0);
        A02 = mef;
        MB8 mb10 = MB8.LINE_DIVIDER;
        MB9 mb11 = MB9.PER_SECTION;
        MGY mgy2 = MGY.A0j;
        MBB mbb2 = MBB.SQUIRCLE;
        MPE mpe2 = new MPE();
        mpe2.A03 = mbb2;
        mpe2.A01 = 48;
        mpe2.A00 = 16;
        mpe2.A02 = 80;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        MEF mef2 = new MEF(mgy2, mb10, mb11, mba, mpe2, "REDESIGNED", 1, 16);
        A04 = mef2;
        MBA mba2 = MBA.OUTLINED;
        MGY mgy3 = MGY.A0i;
        MPE mpe3 = new MPE();
        mpe3.A03 = mbb2;
        mpe3.A01 = 60;
        mpe3.A00 = 12;
        mpe3.A02 = 84;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        MEF mef3 = new MEF(mgy3, mb8, mb9, mba2, mpe3, "MAI2_REDESIGNED", 2, 0);
        A03 = mef3;
        MEF[] mefArr = {mef, mef2, mef3};
        A01 = mefArr;
        A00 = 39G.A00(mefArr);
    }

    public MEF(MGY mgy, MB8 mb8, MB9 mb9, MBA mba, MPE mpe, String str, int i, int i2) {
        super(str, i);
        this.betweenItemDecoration = mb8;
        this.bubbleRenderStrategy = mb9;
        this.bubbleStyle = mba;
        this.categoryTitleTopPaddingDp = i2;
        this.iconBackgroundColor = mgy;
        this.itemConfig = mpe;
    }

    public static MEF valueOf(String str) {
        return (MEF) Enum.valueOf(MEF.class, str);
    }

    public static MEF[] values() {
        return (MEF[]) A01.clone();
    }
}
