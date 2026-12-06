package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v11 X.MF2[], still in use, count: 1, list:
  (r0v11 X.MF2[]) from 0x0063: INVOKE (r0v11 X.MF2[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MF2 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    AWAITING_ENQUEUE("AWAITING_ENQUEUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CANCELED("CANCELED"),
    /* JADX INFO: Fake field, exist only in values array */
    COMPLETE("COMPLETE"),
    /* JADX INFO: Fake field, exist only in values array */
    FAILED("FAILED"),
    /* JADX INFO: Fake field, exist only in values array */
    INTEGRITY_FAILED("INTEGRITY_FAILED"),
    /* JADX INFO: Fake field, exist only in values array */
    OUT_OF_QUOTA("OUT_OF_QUOTA"),
    /* JADX INFO: Fake field, exist only in values array */
    PENDING("PENDING"),
    /* JADX INFO: Fake field, exist only in values array */
    PENDING_1P_INGEST("PENDING_1P_INGEST"),
    /* JADX INFO: Fake field, exist only in values array */
    RATE_LIMIT_FAILED("RATE_LIMIT_FAILED"),
    /* JADX INFO: Fake field, exist only in values array */
    RUNNING("RUNNING");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(mf2Arr);
    }

    public MF2(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static MF2 valueOf(String str) {
        return (MF2) Enum.valueOf(MF2.class, str);
    }

    public static MF2[] values() {
        return (MF2[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
