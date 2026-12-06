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
public final class MGN {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGN[] A01;
    public static final MGN A02;
    public static final MGN A03;
    public static final MGN A04;
    public static final MGN A05;
    public static final MGN A06;
    public static final MGN A07;
    public static final MGN A08;
    public static final MGN A09;
    public static final MGN A0A;
    public static final MGN A0B;
    public static final MGN A0C;
    public final MDX product;
    public final EnumC4134MDd surface;

    static {
        MGN mgn = new MGN("UNINITIALIZED", MDX.UNINITIALIZED, EnumC4134MDd.UNINITIALIZED, 0);
        A0C = mgn;
        MGN mgn2 = new MGN("TEST_ENVIRONMENT", MDX.TEST, EnumC4134MDd.TEST, 1);
        A0B = mgn2;
        MDX mdx = MDX.FB_SEARCH;
        MGN mgn3 = new MGN("FB_SEARCH_AI_MODE", mdx, EnumC4134MDd.FB_SEARCH_AI_MODE, 2);
        A02 = mgn3;
        MGN mgn4 = new MGN("FB_SEARCH_SERP", mdx, EnumC4134MDd.FB_SEARCH_RESULTS_PAGE, 3);
        MDX mdx2 = MDX.BIZ_AI;
        EnumC4134MDd enumC4134MDd = EnumC4134MDd.CHAT;
        MGN mgn5 = new MGN("BIZ_AI_CHAT", mdx2, enumC4134MDd, 4);
        MDX mdx3 = MDX.META_AI;
        MGN mgn6 = new MGN("META_AI_CHAT", mdx3, enumC4134MDd, 5);
        A05 = mgn6;
        MGN mgn7 = new MGN("META_AI_MSGR_THREAD_VIEW", mdx3, EnumC4134MDd.MSGR_THREAD_VIEW, 6);
        A06 = mgn7;
        MGN mgn8 = new MGN("META_AI_IGD_THREAD_VIEW", mdx3, EnumC4134MDd.IGD_THREAD_VIEW, 7);
        MGN mgn9 = new MGN("META_AI_SUMMARY", mdx3, EnumC4134MDd.SUMMARY, 8);
        A09 = mgn9;
        MGN mgn10 = new MGN("META_AI_ANSWER_SHEET", mdx3, EnumC4134MDd.ANSWER_SHEET, 9);
        MGN mgn11 = new MGN("META_AI_ARTIFACTS", mdx3, EnumC4134MDd.ARTIFACTS, 10);
        A03 = mgn11;
        MGN mgn12 = new MGN("META_AI_SLV", mdx3, EnumC4134MDd.SLV, 11);
        A08 = mgn12;
        EnumC4134MDd enumC4134MDd2 = EnumC4134MDd.BCN_THREAD_VIEW;
        MGN mgn13 = new MGN("META_AI_BCN_THREAD_VIEW", mdx3, enumC4134MDd2, 12);
        MGN mgn14 = new MGN("META_AI_WA_THREAD_VIEW", mdx3, EnumC4134MDd.WA_THREAD_VIEW, 13);
        A0A = mgn14;
        MGN mgn15 = new MGN("META_AI_WA_VOICE", mdx3, EnumC4134MDd.WA_VOICE, 14);
        MGN mgn16 = new MGN("META_AI_SIDE_BY_SIDE", mdx3, EnumC4134MDd.SIDE_BY_SIDE, 15);
        A07 = mgn16;
        EnumC4134MDd enumC4134MDd3 = EnumC4134MDd.BOTTOM_SHEET;
        MGN mgn17 = new MGN("META_AI_BOTTOM_SHEET", mdx3, enumC4134MDd3, 16);
        A04 = mgn17;
        MGN mgn18 = new MGN("META_AI_MARKETPLACE", mdx3, EnumC4134MDd.MARKETPLACE_BOTTOM_SHEET, 17);
        MDX mdx4 = MDX.THREADS;
        MGN[] mgnArr = {mgn, mgn2, mgn3, mgn4, mgn5, mgn6, mgn7, mgn8, mgn9, mgn10, mgn11, mgn12, mgn13, mgn14, mgn15, mgn16, mgn17, mgn18, new MGN("THREADS_BOTTOM_SHEET", mdx4, enumC4134MDd3, 18), new MGN("THREADS_THREAD_VIEW", mdx4, enumC4134MDd2, 19), new MGN("AI_COACH_BOTTOM_SHEET", MDX.AI_COACH, enumC4134MDd3, 20)};
        A01 = mgnArr;
        A00 = 39G.A00(mgnArr);
    }

    public MGN(String str, MDX mdx, EnumC4134MDd enumC4134MDd, int i) {
        super(str, i);
        this.product = mdx;
        this.surface = enumC4134MDd;
    }

    public static MGN valueOf(String str) {
        return (MGN) Enum.valueOf(MGN.class, str);
    }

    public static MGN[] values() {
        return (MGN[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return 002.A0J(this.surface, ".", 18m.A0m(this.product));
    }
}
