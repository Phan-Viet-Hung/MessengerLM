package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v11 X.MEm[], still in use, count: 1, list:
  (r0v11 X.MEm[]) from 0x0063: INVOKE (r0v11 X.MEm[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MEm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4168MEm {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ADDRESS("ADDRESS"),
    /* JADX INFO: Fake field, exist only in values array */
    CATEGORY_PRIMARY("CATEGORY_PRIMARY"),
    /* JADX INFO: Fake field, exist only in values array */
    CATEGORY_SECONDARY("CATEGORY_SECONDARY"),
    /* JADX INFO: Fake field, exist only in values array */
    CHAIN("CHAIN"),
    /* JADX INFO: Fake field, exist only in values array */
    EXPLICIT_PREFERENCE("EXPLICIT_PREFERENCE"),
    /* JADX INFO: Fake field, exist only in values array */
    HIGH_CONFIDENCE("HIGH_CONFIDENCE"),
    /* JADX INFO: Fake field, exist only in values array */
    OFFERING("OFFERING"),
    /* JADX INFO: Fake field, exist only in values array */
    PAST_ENGAGEMENT("PAST_ENGAGEMENT"),
    /* JADX INFO: Fake field, exist only in values array */
    PLACE_EMBEDDING("PLACE_EMBEDDING"),
    /* JADX INFO: Fake field, exist only in values array */
    TEXT("TEXT");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(enumC4168MEmArr);
    }

    public EnumC4168MEm(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static EnumC4168MEm valueOf(String str) {
        return (EnumC4168MEm) Enum.valueOf(EnumC4168MEm.class, str);
    }

    public static EnumC4168MEm[] values() {
        return (EnumC4168MEm[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
