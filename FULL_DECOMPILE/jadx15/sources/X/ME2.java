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
public final class ME2 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ ME2[] A01;
    public static final ME2 A02;
    public static final ME2 A03;
    public static final ME2 A04;
    public static final ME2 A05;
    public final 1js backgroundColor;
    public final 1js iconColor;
    public final 1js textColor;

    static {
        1js r1 = 1js.A2N;
        1js r2 = 1js.A2C;
        1js r3 = 1js.A29;
        ME2 me2 = new ME2(r1, r2, r3, "DEFAULT", 0);
        A03 = me2;
        ME2 me3 = new ME2(1js.A2j, 1js.A1h, 1js.A1e, "WASH", 1);
        A05 = me3;
        ME2 me4 = new ME2(1js.A0K, r2, r3, "DEEMPHASIZED", 2);
        A02 = me4;
        ME2 me5 = new ME2(1js.A0c, 1js.A1i, 1js.A1f, "ON_DEVICE_BACKGROUND", 3);
        A04 = me5;
        ME2[] me2Arr = {me2, me3, me4, me5};
        A01 = me2Arr;
        A00 = 39G.A00(me2Arr);
    }

    public ME2(1js r1, 1js r2, 1js r3, String str, int i) {
        super(str, i);
        this.backgroundColor = r1;
        this.textColor = r2;
        this.iconColor = r3;
    }

    public static ME2 valueOf(String str) {
        return (ME2) Enum.valueOf(ME2.class, str);
    }

    public static ME2[] values() {
        return (ME2[]) A01.clone();
    }
}
