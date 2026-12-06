package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v6 X.MFH[], still in use, count: 1, list:
  (r0v6 X.MFH[]) from 0x0038: INVOKE (r0v6 X.MFH[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MFH {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ACCOUNT("ACCOUNT"),
    /* JADX INFO: Fake field, exist only in values array */
    AD("AD"),
    /* JADX INFO: Fake field, exist only in values array */
    ADSET("ADSET"),
    /* JADX INFO: Fake field, exist only in values array */
    CAMPAIGN("CAMPAIGN"),
    /* JADX INFO: Fake field, exist only in values array */
    CREATIVE("CREATIVE");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(mfhArr);
    }

    public MFH(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static MFH valueOf(String str) {
        return (MFH) Enum.valueOf(MFH.class, str);
    }

    public static MFH[] values() {
        return (MFH[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
