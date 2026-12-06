package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A05' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ME3 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ ME3[] A01;
    public static final ME3 A02;
    public static final ME3 A03;
    public static final ME3 A04;
    public static final ME3 A05;
    public final 1js background;
    public final 5LO border;
    public final boolean elevated;

    static {
        1js r1 = 1js.A0M;
        5LO r2 = 5LO.A0D;
        ME3 me3 = new ME3(r1, r2, "SURFACE", 0, false);
        A05 = me3;
        ME3 me4 = new ME3(r1, r2, "ELEVATED", 1, true);
        A02 = me4;
        ME3 me5 = new ME3(1js.A0O, r2, "FLAT", 2, false);
        A03 = me5;
        ME3 me6 = new ME3(1js.A0Q, 5LO.A0E, "MEDIA", 3, false);
        A04 = me6;
        ME3[] me3Arr = {me3, me4, me5, me6};
        A01 = me3Arr;
        A00 = 39G.A00(me3Arr);
    }

    public ME3(1js r1, 5LO r2, String str, int i, boolean z) {
        super(str, i);
        this.background = r1;
        this.border = r2;
        this.elevated = z;
    }

    public static ME3 valueOf(String str) {
        return (ME3) Enum.valueOf(ME3.class, str);
    }

    public static ME3[] values() {
        return (ME3[]) A01.clone();
    }
}
