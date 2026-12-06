package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 X.MDf[], still in use, count: 1, list:
  (r0v5 X.MDf[]) from 0x0047: INVOKE (r0v5 X.MDf[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MDf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4136MDf {
    /* JADX INFO: Fake field, exist only in values array */
    NOT_RELEVANT(2132024352, "BOT_FEEDBACK_NEGATIVE_NOT_RELEVANT_TO_TEXT"),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_ACCURATE(2132024351, "BOT_FEEDBACK_NEGATIVE_ACCURATE"),
    /* JADX INFO: Fake field, exist only in values array */
    TOO_REPETITIVE(2132024355, "BOT_FEEDBACK_NEGATIVE_CLARITY"),
    /* JADX INFO: Fake field, exist only in values array */
    HARMFUL(2132024350, "BOT_FEEDBACK_NEGATIVE_SAFE"),
    /* JADX INFO: Fake field, exist only in values array */
    SOMETHING_ELSE(2132024353, "BOT_FEEDBACK_NEGATIVE_OTHER");

    public static final /* synthetic */ EnumEntries A00;
    public final String kind;
    public final int labelResId;

    static {
        A00 = 39G.A00(enumC4136MDfArr);
    }

    public EnumC4136MDf(int i, String str) {
        super(str, i);
        this.labelResId = i;
        this.kind = str;
    }

    public static EnumC4136MDf valueOf(String str) {
        return (EnumC4136MDf) Enum.valueOf(EnumC4136MDf.class, str);
    }

    public static EnumC4136MDf[] values() {
        return (EnumC4136MDf[]) A01.clone();
    }
}
