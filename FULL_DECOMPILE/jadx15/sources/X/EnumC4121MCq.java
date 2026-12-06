package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v19 X.MCq[], still in use, count: 1, list:
  (r0v19 X.MCq[]) from 0x0114: INVOKE (r0v19 X.MCq[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MCq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4121MCq {
    /* JADX INFO: Fake field, exist only in values array */
    BUTTON("button"),
    /* JADX INFO: Fake field, exist only in values array */
    SEARCH_FIELD("search_field"),
    /* JADX INFO: Fake field, exist only in values array */
    FOLLOW_BUTTON("follow_button"),
    /* JADX INFO: Fake field, exist only in values array */
    PILL("pill"),
    /* JADX INFO: Fake field, exist only in values array */
    TAB_BAR_ITEM("tab_bar_item"),
    /* JADX INFO: Fake field, exist only in values array */
    MENU("menu"),
    /* JADX INFO: Fake field, exist only in values array */
    STEPPER_BUTTON("stepper_button"),
    DATE_RANGE_SELECTOR("date_range_selector"),
    /* JADX INFO: Fake field, exist only in values array */
    CATEGORY_PILL("category_pill"),
    /* JADX INFO: Fake field, exist only in values array */
    FILTER_CHIP("filter_chip"),
    /* JADX INFO: Fake field, exist only in values array */
    DROPDOWN_CHIP("dropdown_chip"),
    /* JADX INFO: Fake field, exist only in values array */
    TAB_PILL("tab_pill"),
    /* JADX INFO: Fake field, exist only in values array */
    HOLD_BUTTON("hold_button"),
    /* JADX INFO: Fake field, exist only in values array */
    DISCRETE_SLIDER("discrete_slider"),
    /* JADX INFO: Fake field, exist only in values array */
    SHARE_TILE("share_tile"),
    /* JADX INFO: Fake field, exist only in values array */
    MENU_ROW("menu_row"),
    /* JADX INFO: Fake field, exist only in values array */
    CONTEXT_MENU("context_menu"),
    /* JADX INFO: Fake field, exist only in values array */
    EVENT_SUMMARY_FEEDBACK("event_summary_feedback"),
    /* JADX INFO: Fake field, exist only in values array */
    THREADS_POST_FEEDBACK("threads_post_feedback");

    public static final /* synthetic */ EnumEntries A00;
    public final String wireValue;

    static {
        A00 = 39G.A00(enumC4121MCqArr);
    }

    public EnumC4121MCq(String str) {
        super(str, i);
        this.wireValue = str;
    }

    public static EnumC4121MCq valueOf(String str) {
        return (EnumC4121MCq) Enum.valueOf(EnumC4121MCq.class, str);
    }

    public static EnumC4121MCq[] values() {
        return (EnumC4121MCq[]) A01.clone();
    }
}
