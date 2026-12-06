package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A04' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ME0 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ ME0[] A01;
    public static final ME0 A02;
    public static final ME0 A03;
    public static final ME0 A04;
    public final 1js barColor;
    public final 1js containerColor;
    public final 1js trackColor;

    static {
        1js r1 = 1js.A1l;
        1js r2 = 1js.A1o;
        1js r3 = 1js.A08;
        ME0 me0 = new ME0(r1, r2, r3, "PRIMARY", 0);
        A04 = me0;
        ME0 me1 = new ME0(1js.A29, r2, r3, "SECONDARY", 1);
        ME0 me2 = new ME0(1js.A1t, 1js.A1s, r3, "ON_MEDIA", 2);
        A03 = me2;
        ME0 me3 = new ME0(1js.A1r, 1js.A1q, r3, "ON_COLOR", 3);
        A02 = me3;
        ME0[] me0Arr = {me0, me1, me2, me3};
        A01 = me0Arr;
        A00 = 39G.A00(me0Arr);
    }

    public ME0(1js r1, 1js r2, 1js r3, String str, int i) {
        super(str, i);
        this.barColor = r1;
        this.trackColor = r2;
        this.containerColor = r3;
    }

    public static ME0 valueOf(String str) {
        return (ME0) Enum.valueOf(ME0.class, str);
    }

    public static ME0[] values() {
        return (ME0[]) A01.clone();
    }
}
