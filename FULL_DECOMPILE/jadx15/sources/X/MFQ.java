package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v9 X.MFQ[], still in use, count: 1, list:
  (r0v9 X.MFQ[]) from 0x0051: INVOKE (r0v9 X.MFQ[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MFQ {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CANCEL_REASONING("CANCEL_REASONING"),
    /* JADX INFO: Fake field, exist only in values array */
    COPY_LINK("COPY_LINK"),
    /* JADX INFO: Fake field, exist only in values array */
    DOWNLOAD_MEDIA("DOWNLOAD_MEDIA"),
    /* JADX INFO: Fake field, exist only in values array */
    GENERATE_IMAGE("GENERATE_IMAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    OPEN_FULL_VIEW("OPEN_FULL_VIEW"),
    /* JADX INFO: Fake field, exist only in values array */
    REMIX_MEDIA("REMIX_MEDIA"),
    /* JADX INFO: Fake field, exist only in values array */
    UPGRADE_TO_SUBS("UPGRADE_TO_SUBS"),
    /* JADX INFO: Fake field, exist only in values array */
    USE_TEMPLATE("USE_TEMPLATE");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(mfqArr);
    }

    public MFQ(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static MFQ valueOf(String str) {
        return (MFQ) Enum.valueOf(MFQ.class, str);
    }

    public static MFQ[] values() {
        return (MFQ[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
