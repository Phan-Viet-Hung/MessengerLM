package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v17 X.L8M[], still in use, count: 1, list:
  (r0v17 X.L8M[]) from 0x00c2: INVOKE (r0v17 X.L8M[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class L8M {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ABRA_USER("ABRA_USER"),
    /* JADX INFO: Fake field, exist only in values array */
    AR_USER("AR_USER"),
    /* JADX INFO: Fake field, exist only in values array */
    EXAMPLE_USER("EXAMPLE_USER"),
    /* JADX INFO: Fake field, exist only in values array */
    FB_ADDITIONAL_PROFILE("FB_ADDITIONAL_PROFILE"),
    /* JADX INFO: Fake field, exist only in values array */
    FB_ADDITIONAL_PROFILE_WITH_BIZ_TOOLS("FB_ADDITIONAL_PROFILE_WITH_BIZ_TOOLS"),
    /* JADX INFO: Fake field, exist only in values array */
    FB_PAGE("FB_PAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    FB_USER("FB_USER"),
    /* JADX INFO: Fake field, exist only in values array */
    FRL_USER("FRL_USER"),
    /* JADX INFO: Fake field, exist only in values array */
    IG_PROFESSIONAL("IG_PROFESSIONAL"),
    /* JADX INFO: Fake field, exist only in values array */
    IG_USER("IG_USER"),
    /* JADX INFO: Fake field, exist only in values array */
    MESSENGER_KID("MESSENGER_KID"),
    /* JADX INFO: Fake field, exist only in values array */
    META("META"),
    /* JADX INFO: Fake field, exist only in values array */
    THREADS_USER("THREADS_USER"),
    /* JADX INFO: Fake field, exist only in values array */
    VR_PROFILE("VR_PROFILE"),
    /* JADX INFO: Fake field, exist only in values array */
    WA_BUSINESS_PROFILE("WA_BUSINESS_PROFILE"),
    /* JADX INFO: Fake field, exist only in values array */
    WA_USER("WA_USER");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(l8mArr);
    }

    public L8M(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static L8M valueOf(String str) {
        return (L8M) Enum.valueOf(L8M.class, str);
    }

    public static L8M[] values() {
        return (L8M[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
