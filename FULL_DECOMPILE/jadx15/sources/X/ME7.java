package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A03' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ME7 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ ME7[] A01;
    public static final ME7 A02;
    public static final ME7 A03;
    public static final ME7 A04;
    public final 1js backgroundColor;
    public final 1js foregroundColor;
    public final 1js labelColor;
    public final MBF parentContentType;

    static {
        1js r1 = 1js.A1l;
        1js r2 = 1js.A1o;
        1js r3 = 1js.A2C;
        MBF mbf = MBF.ON_SURFACE;
        ME7 me7 = new ME7(r1, r2, r3, mbf, "PRIMARY", 0);
        A03 = me7;
        ME7 me8 = new ME7(1js.A29, r2, r3, mbf, "SECONDARY", 1);
        A04 = me8;
        ME7 me9 = new ME7(1js.A1t, 1js.A1s, 1js.A2E, MBF.ON_MEDIA, "ON_MEDIA", 2);
        A02 = me9;
        ME7[] me7Arr = {me7, me8, me9, new ME7(1js.A1r, 1js.A1q, 1js.A2D, MBF.ON_COLOR, "ON_COLOR", 3)};
        A01 = me7Arr;
        A00 = 39G.A00(me7Arr);
    }

    public ME7(1js r1, 1js r2, 1js r3, MBF mbf, String str, int i) {
        super(str, i);
        this.foregroundColor = r1;
        this.backgroundColor = r2;
        this.labelColor = r3;
        this.parentContentType = mbf;
    }

    public static ME7 valueOf(String str) {
        return (ME7) Enum.valueOf(ME7.class, str);
    }

    public static ME7[] values() {
        return (ME7[]) A01.clone();
    }
}
