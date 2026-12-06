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
public final class MDN {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MDN[] A01;
    public static final MDN A02;
    public static final MDN A03;
    public static final MDN A04;
    public static final MDN A05;
    public final C2481Lcp dimensions;

    static {
        long jA0E = 2J6.A0E();
        long jA0M = 2J6.A0M();
        long jA0H = 2J6.A0H();
        long jA0G = 2J6.A0G();
        MDN mdn = new MDN(new C2481Lcp(jA0E, jA0M, jA0H, jA0G, 2J6.A0d(3)), "DYNAMIC_CONSUMPTION", 0);
        A02 = mdn;
        long jA09 = 2J6.A09();
        long jA0d = 2J6.A0d(6);
        long jA0d2 = 2J6.A0d(2);
        MDN mdn2 = new MDN(new C2481Lcp(jA09, jA0d, jA0E, jA0G, jA0d2), "INBOX_TRAY", 1);
        A04 = mdn2;
        MDN mdn3 = new MDN(new C2481Lcp(jA0E, jA09, jA0G, jA0G, jA0d2), "PROMPT_CONSUMPTION", 2);
        MDN mdn4 = new MDN(new C2481Lcp(jA0G, jA0M, jA0H, jA0G, jA0d2), "MULTI_ELEMENT_TILE", 3);
        MDN mdn5 = new MDN(new C2481Lcp(jA0E, jA0d, jA0E, jA0G, jA0d2), "THREAD_SETTINGS_POG", 4);
        A05 = mdn5;
        MDN mdn6 = new MDN(new C2481Lcp(jA0G, 2J6.A0c(9.4f), 2J6.A0c(19.0f), jA0G, jA0d2), "IMMERSIVE_PROFILE_POG", 5);
        A03 = mdn6;
        MDN[] mdnArr = {mdn, mdn2, mdn3, mdn4, mdn5, mdn6};
        A01 = mdnArr;
        A00 = 39G.A00(mdnArr);
    }

    public MDN(C2481Lcp c2481Lcp, String str, int i) {
        super(str, i);
        this.dimensions = c2481Lcp;
    }

    public static MDN valueOf(String str) {
        return (MDN) Enum.valueOf(MDN.class, str);
    }

    public static MDN[] values() {
        return (MDN[]) A01.clone();
    }
}
