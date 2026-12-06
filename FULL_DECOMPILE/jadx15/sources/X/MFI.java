package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v10 X.MFI[], still in use, count: 1, list:
  (r0v10 X.MFI[]) from 0x005c: INVOKE (r0v10 X.MFI[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MFI {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    COMPLETED("COMPLETED"),
    /* JADX INFO: Fake field, exist only in values array */
    FAILED("FAILED"),
    /* JADX INFO: Fake field, exist only in values array */
    NEEDS_USER("NEEDS_USER"),
    /* JADX INFO: Fake field, exist only in values array */
    PAUSED("PAUSED"),
    /* JADX INFO: Fake field, exist only in values array */
    QUEUED("QUEUED"),
    /* JADX INFO: Fake field, exist only in values array */
    STARTING("STARTING"),
    /* JADX INFO: Fake field, exist only in values array */
    STOPPED("STOPPED"),
    /* JADX INFO: Fake field, exist only in values array */
    WAITING("WAITING"),
    /* JADX INFO: Fake field, exist only in values array */
    WORKING("WORKING");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(mfiArr);
    }

    public MFI(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static MFI valueOf(String str) {
        return (MFI) Enum.valueOf(MFI.class, str);
    }

    public static MFI[] values() {
        return (MFI[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
