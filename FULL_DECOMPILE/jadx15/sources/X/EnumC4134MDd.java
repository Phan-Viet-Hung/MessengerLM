package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v17 X.MDd[], still in use, count: 1, list:
  (r0v17 X.MDd[]) from 0x0116: INVOKE (r0v17 X.MDd[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: X.MDd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4134MDd {
    UNINITIALIZED("uninitialized"),
    TEST("test"),
    CHAT("chat"),
    ANSWER_SHEET("answer_sheet"),
    FB_SEARCH_AI_MODE("fb_search_ai_mode"),
    FB_SEARCH_RESULTS_PAGE("fb_search_results_page"),
    BOTTOM_SHEET("bottom_sheet"),
    MSGR_THREAD_VIEW("msgr_thread_view"),
    IGD_THREAD_VIEW("igd_thread_view"),
    SUMMARY("summary"),
    ARTIFACTS("artifacts"),
    SLV("slv"),
    BCN_THREAD_VIEW("bcn_thread_view"),
    WA_THREAD_VIEW("wa_thread_view"),
    WA_VOICE("wa_voice"),
    SIDE_BY_SIDE("side_by_side"),
    MARKETPLACE_BOTTOM_SHEET("marketplace_bottom_sheet");

    public static final /* synthetic */ EnumEntries A00;
    public final String stringValue;

    static {
        A00 = 39G.A00(enumC4134MDdArr);
    }

    public EnumC4134MDd(String str) {
        super(str, i);
        this.stringValue = str;
    }

    public static EnumC4134MDd valueOf(String str) {
        return (EnumC4134MDd) Enum.valueOf(EnumC4134MDd.class, str);
    }

    public static EnumC4134MDd[] values() {
        return (EnumC4134MDd[]) A01.clone();
    }
}
