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
public final class MI5 implements InterfaceC6699NRt {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MI5[] A01;
    public static final MI5 A02;
    public static final MI5 A03;
    public static final MI5 A04;
    public static final MI5 A05;
    public static final MI5 A06;
    public static final MI5 A07;
    public static final MI5 A08;
    public final MGY color;
    public final 7HS iconName;

    static {
        7HS r2 = 7HS.A0M;
        MGY mgy = MGY.A0n;
        MI5 mi5 = new MI5(r2, mgy, "STATIC_TEXT", 0);
        A06 = mi5;
        MI5 mi6 = new MI5(7HS.A0N, MGY.A0o, "STATIC_VOICE", 1);
        A07 = mi6;
        MI5 mi7 = new MI5(7HS.A2E, MGY.A0m, "STATIC_IMAGINE", 2);
        A04 = mi7;
        MI5 mi8 = new MI5(7HS.A0L, mgy, "STATIC_PHOTO", 3);
        A05 = mi8;
        MI5 mi9 = new MI5(7HS.A0P, MGY.A0p, "CULTURAL_TRENDS_AND_NEWS", 4);
        A02 = mi9;
        MI5 mi10 = new MI5(7HS.A0K, MGY.A0l, "LEARN_GENERAL_KNOWLEDGE", 5);
        A03 = mi10;
        MI5 mi11 = new MI5(7HS.A0O, MGY.A0k, "SUPPORT_AND_ADVICE", 6);
        A08 = mi11;
        MI5[] mi5Arr = {mi5, mi6, mi7, mi8, mi9, mi10, mi11};
        A01 = mi5Arr;
        A00 = 39G.A00(mi5Arr);
    }

    public MI5(7HS r1, MGY mgy, String str, int i) {
        super(str, i);
        this.iconName = r1;
        this.color = mgy;
    }

    public static MI5 valueOf(String str) {
        return (MI5) Enum.valueOf(MI5.class, str);
    }

    public static MI5[] values() {
        return (MI5[]) A01.clone();
    }
}
