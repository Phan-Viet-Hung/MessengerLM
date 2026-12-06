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
public final class ME4 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ ME4[] A01;
    public static final ME4 A02;
    public static final ME4 A03;
    public static final ME4 A04;
    public static final ME4 A05;
    public static final ME4 A06;
    public final EnumC4248MHx overflowIconSize;
    public final EnumC4133MDc size;
    public final int sizeDip;

    static {
        EnumC4133MDc enumC4133MDc = EnumC4133MDc.SIZE_16;
        EnumC4248MHx enumC4248MHx = EnumC4248MHx.SIZE_8;
        ME4 me4 = new ME4(enumC4248MHx, enumC4133MDc, "SIZE_16", 0, 16);
        A02 = me4;
        ME4 me5 = new ME4(enumC4248MHx, EnumC4133MDc.SIZE_20, "SIZE_20", 1, 20);
        A03 = me5;
        ME4 me6 = new ME4(EnumC4248MHx.SIZE_12, EnumC4133MDc.SIZE_24, "SIZE_24", 2, 24);
        A04 = me6;
        ME4 me7 = new ME4(EnumC4248MHx.SIZE_16, EnumC4133MDc.SIZE_32, "SIZE_32", 3, 32);
        A05 = me7;
        ME4 me8 = new ME4(EnumC4248MHx.SIZE_24, EnumC4133MDc.SIZE_40, "SIZE_40", 4, 40);
        A06 = me8;
        ME4[] me4Arr = {me4, me5, me6, me7, me8};
        A01 = me4Arr;
        A00 = 39G.A00(me4Arr);
    }

    public ME4(EnumC4248MHx enumC4248MHx, EnumC4133MDc enumC4133MDc, String str, int i, int i2) {
        super(str, i);
        this.size = enumC4133MDc;
        this.overflowIconSize = enumC4248MHx;
        this.sizeDip = i2;
    }

    public static ME4 valueOf(String str) {
        return (ME4) Enum.valueOf(ME4.class, str);
    }

    public static ME4[] values() {
        return (ME4[]) A01.clone();
    }
}
