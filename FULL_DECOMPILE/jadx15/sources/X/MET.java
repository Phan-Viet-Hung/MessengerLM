package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v26 X.MET[], still in use, count: 1, list:
  (r0v26 X.MET[]) from 0x0135: INVOKE (r0v26 X.MET[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MET {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CONVERT_TO_COMMERCE_POST("CONVERT_TO_COMMERCE_POST"),
    /* JADX INFO: Fake field, exist only in values array */
    DELETE("DELETE"),
    /* JADX INFO: Fake field, exist only in values array */
    DELETE_AND_RELIST("DELETE_AND_RELIST"),
    /* JADX INFO: Fake field, exist only in values array */
    DISMISS("DISMISS"),
    /* JADX INFO: Fake field, exist only in values array */
    DROP_PRICE("DROP_PRICE"),
    /* JADX INFO: Fake field, exist only in values array */
    DROP_PRICE_RANGE("DROP_PRICE_RANGE"),
    /* JADX INFO: Fake field, exist only in values array */
    DROP_PRICE_WITH_DIALOG("DROP_PRICE_WITH_DIALOG"),
    /* JADX INFO: Fake field, exist only in values array */
    EDIT("EDIT"),
    /* JADX INFO: Fake field, exist only in values array */
    NO_ACTION_CLICK("NO_ACTION_CLICK"),
    /* JADX INFO: Fake field, exist only in values array */
    ONE_CLICK_MULTICHOICE("ONE_CLICK_MULTICHOICE"),
    /* JADX INFO: Fake field, exist only in values array */
    ONE_CLICK_SINGLECHOICE("ONE_CLICK_SINGLECHOICE"),
    /* JADX INFO: Fake field, exist only in values array */
    OPEN_APPEAL_FLOW("OPEN_APPEAL_FLOW"),
    /* JADX INFO: Fake field, exist only in values array */
    OPEN_CARE_CENTER("OPEN_CARE_CENTER"),
    /* JADX INFO: Fake field, exist only in values array */
    OPEN_COMMERCE_POLICIES_EDUCATION("OPEN_COMMERCE_POLICIES_EDUCATION"),
    /* JADX INFO: Fake field, exist only in values array */
    OPEN_CONVERT_TO_COMMERCE_POST_EDUCATION_BOTTOMSHEET("OPEN_CONVERT_TO_COMMERCE_POST_EDUCATION_BOTTOMSHEET"),
    /* JADX INFO: Fake field, exist only in values array */
    OPEN_INTEGRITY_REVIEW_BOTTOMSHEET("OPEN_INTEGRITY_REVIEW_BOTTOMSHEET"),
    /* JADX INFO: Fake field, exist only in values array */
    OPEN_MP_REELS_CREATION("OPEN_MP_REELS_CREATION"),
    /* JADX INFO: Fake field, exist only in values array */
    OPEN_NLU_AUTO_CONVERSION_EDUCATION_BOTTOMSHEET("OPEN_NLU_AUTO_CONVERSION_EDUCATION_BOTTOMSHEET"),
    /* JADX INFO: Fake field, exist only in values array */
    OPEN_URL("OPEN_URL"),
    /* JADX INFO: Fake field, exist only in values array */
    OPEN_VERIFICATION_HUB_COMET("OPEN_VERIFICATION_HUB_COMET"),
    /* JADX INFO: Fake field, exist only in values array */
    PROFILE_SELLING_APPROVAL_NOTIF_OPT_IN("PROFILE_SELLING_APPROVAL_NOTIF_OPT_IN"),
    /* JADX INFO: Fake field, exist only in values array */
    PROFILE_SELLING_APPROVAL_NOTIF_OPT_OUT("PROFILE_SELLING_APPROVAL_NOTIF_OPT_OUT"),
    /* JADX INFO: Fake field, exist only in values array */
    RENEW_LISTING("RENEW_LISTING"),
    /* JADX INFO: Fake field, exist only in values array */
    REVERT_NLU_AUTO_CONVERSION("REVERT_NLU_AUTO_CONVERSION"),
    /* JADX INFO: Fake field, exist only in values array */
    XPOST_TO_MP("XPOST_TO_MP");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(metArr);
    }

    public MET(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static MET valueOf(String str) {
        return (MET) Enum.valueOf(MET.class, str);
    }

    public static MET[] values() {
        return (MET[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
