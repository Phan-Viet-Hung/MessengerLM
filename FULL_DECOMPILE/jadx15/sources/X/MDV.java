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
public final class MDV {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MDV[] A01;
    public static final MDV A02;
    public static final MDV A03;
    public static final MDV A04;
    public static final MDV A05;
    public static final MDV A06;
    public static final MDV A07;
    public static final MDV A08;
    public final 2JS alignment;

    static {
        2JS r3 = 2JS.A07;
        MDV mdv = new MDV(r3, "HIDDEN", 0);
        A05 = mdv;
        MDV mdv2 = new MDV(r3, "START", 1);
        A06 = mdv2;
        2JS r2 = 2JS.A06;
        MDV mdv3 = new MDV(r2, "END", 2);
        A04 = mdv3;
        MDV mdv4 = new MDV(r3, "TOP_START", 3);
        A08 = mdv4;
        MDV mdv5 = new MDV(r2, "TOP_END", 4);
        A07 = mdv5;
        MDV mdv6 = new MDV(r3, "BOTTOM_START", 5);
        A03 = mdv6;
        MDV mdv7 = new MDV(r2, "BOTTOM_END", 6);
        A02 = mdv7;
        MDV[] mdvArr = {mdv, mdv2, mdv3, mdv4, mdv5, mdv6, mdv7};
        A01 = mdvArr;
        A00 = 39G.A00(mdvArr);
    }

    public MDV(2JS r1, String str, int i) {
        super(str, i);
        this.alignment = r1;
    }

    public static MDV valueOf(String str) {
        return (MDV) Enum.valueOf(MDV.class, str);
    }

    public static MDV[] values() {
        return (MDV[]) A01.clone();
    }
}
