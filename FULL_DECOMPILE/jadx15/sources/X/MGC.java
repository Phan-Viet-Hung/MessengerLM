package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v6 X.MGC[], still in use, count: 1, list:
  (r0v6 X.MGC[]) from 0x003c: INVOKE (r0v6 X.MGC[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MGC {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    FACEBOOK_APPOINTMENT("FACEBOOK_APPOINTMENT"),
    INSTANT_BOOKING("INSTANT_BOOKING"),
    /* JADX INFO: Fake field, exist only in values array */
    JOB_INTERVIEW("JOB_INTERVIEW"),
    MESSAGING_APPOINTMENTS_WEBHOOK("MESSAGING_APPOINTMENTS_WEBHOOK"),
    /* JADX INFO: Fake field, exist only in values array */
    REQUEST_TIME("REQUEST_TIME");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(mgcArr);
    }

    public MGC(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static MGC valueOf(String str) {
        return (MGC) Enum.valueOf(MGC.class, str);
    }

    public static MGC[] values() {
        return (MGC[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
