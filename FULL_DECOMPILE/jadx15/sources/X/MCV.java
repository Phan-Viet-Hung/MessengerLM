package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 X.MCV[], still in use, count: 1, list:
  (r0v5 X.MCV[]) from 0x003d: INVOKE (r0v5 X.MCV[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MCV {
    /* JADX INFO: Fake field, exist only in values array */
    NOT_RELEVANT("not_relevant"),
    /* JADX INFO: Fake field, exist only in values array */
    TOO_REPETITIVE("too_repetitive"),
    /* JADX INFO: Fake field, exist only in values array */
    TOO_SPECIFIC("too_specific"),
    /* JADX INFO: Fake field, exist only in values array */
    DISLIKE("dislike"),
    /* JADX INFO: Fake field, exist only in values array */
    HIDE("hide");

    public static final /* synthetic */ EnumEntries A00;
    public final String analyticsValue;

    static {
        A00 = 39G.A00(mcvArr);
    }

    public MCV(String str) {
        super(str, i);
        this.analyticsValue = str;
    }

    public static MCV valueOf(String str) {
        return (MCV) Enum.valueOf(MCV.class, str);
    }

    public static MCV[] values() {
        return (MCV[]) A01.clone();
    }
}
