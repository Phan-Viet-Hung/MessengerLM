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
public final class ME5 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ ME5[] A01;
    public static final ME5 A02;
    public static final ME5 A03;
    public static final ME5 A04;
    public static final ME5 A05;
    public static final ME5 A06;
    public static final ME5 A07;
    public final 1js containerColor;
    public final 1js iconColor;
    public final EnumC4250MHz iconVariant;

    static {
        1js r2 = 1js.A1e;
        1js r3 = 1js.A1y;
        EnumC4250MHz enumC4250MHz = EnumC4250MHz.FILLED;
        ME5 me5 = new ME5(enumC4250MHz, r2, r3, "DEFAULT", 0);
        A02 = me5;
        ME5 me6 = new ME5(enumC4250MHz, 1js.A1c, 1js.A1b, "PRIMARY_DEEMPHASIZED", 1);
        A06 = me6;
        1js r7 = 1js.A08;
        ME5 me7 = new ME5(enumC4250MHz, r2, r7, "TRANSPARENT", 2);
        A07 = me7;
        ME5 me8 = new ME5(EnumC4250MHz.OUTLINE, r2, r7, "NO_BACKGROUND_WITH_OUTLINE_ICON", 3);
        A05 = me8;
        ME5 me9 = new ME5(enumC4250MHz, 1js.A2f, 1js.A2e, "HIGHLIGHTED", 4);
        A03 = me9;
        ME5 me10 = new ME5(enumC4250MHz, 1js.A1g, 1js.A1F, "MEDIA_OVERLAY", 5);
        A04 = me10;
        ME5[] me5Arr = {me5, me6, me7, me8, me9, me10};
        A01 = me5Arr;
        A00 = 39G.A00(me5Arr);
    }

    public ME5(EnumC4250MHz enumC4250MHz, 1js r2, 1js r3, String str, int i) {
        super(str, i);
        this.iconColor = r2;
        this.containerColor = r3;
        this.iconVariant = enumC4250MHz;
    }

    public static ME5 valueOf(String str) {
        return (ME5) Enum.valueOf(ME5.class, str);
    }

    public static ME5[] values() {
        return (ME5[]) A01.clone();
    }
}
