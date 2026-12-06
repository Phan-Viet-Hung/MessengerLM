package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 X.MFB[], still in use, count: 1, list:
  (r0v4 X.MFB[]) from 0x0028: INVOKE (r0v4 X.MFB[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MFB {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    TAP_TO_CONFIRM_CANCEL_EVENT("TAP_TO_CONFIRM_CANCEL_EVENT"),
    /* JADX INFO: Fake field, exist only in values array */
    TAP_TO_CONFIRM_CREATE_EVENT("TAP_TO_CONFIRM_CREATE_EVENT"),
    /* JADX INFO: Fake field, exist only in values array */
    TAP_TO_CONFIRM_UPDATE_EVENT("TAP_TO_CONFIRM_UPDATE_EVENT");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(mfbArr);
    }

    public MFB(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static MFB valueOf(String str) {
        return (MFB) Enum.valueOf(MFB.class, str);
    }

    public static MFB[] values() {
        return (MFB[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
