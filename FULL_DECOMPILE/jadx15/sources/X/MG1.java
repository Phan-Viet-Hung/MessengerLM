package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 X.MG1[], still in use, count: 1, list:
  (r0v4 X.MG1[]) from 0x002a: INVOKE (r0v4 X.MG1[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MG1 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ELIGIBLE_FOR_PARODY_PENDING_ACKNOWLEDGEMENT("ELIGIBLE_FOR_PARODY_PENDING_ACKNOWLEDGEMENT"),
    IS_PARODY_AND_ACKNOWLEDGED("IS_PARODY_AND_ACKNOWLEDGED"),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_ELIGIBLE_FOR_PARODY("NOT_ELIGIBLE_FOR_PARODY");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(mg1Arr);
    }

    public MG1(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static MG1 valueOf(String str) {
        return (MG1) Enum.valueOf(MG1.class, str);
    }

    public static MG1[] values() {
        return (MG1[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
