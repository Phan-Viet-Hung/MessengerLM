package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v8 X.MFY[], still in use, count: 1, list:
  (r0v8 X.MFY[]) from 0x0048: INVOKE (r0v8 X.MFY[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MFY {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    BING("BING"),
    /* JADX INFO: Fake field, exist only in values array */
    BRAVE("BRAVE"),
    /* JADX INFO: Fake field, exist only in values array */
    GOOGLE("GOOGLE"),
    /* JADX INFO: Fake field, exist only in values array */
    HELP_CENTER("HELP_CENTER"),
    /* JADX INFO: Fake field, exist only in values array */
    IN_HOUSE("IN_HOUSE"),
    /* JADX INFO: Fake field, exist only in values array */
    KSS("KSS"),
    /* JADX INFO: Fake field, exist only in values array */
    MASE("MASE");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(mfyArr);
    }

    public MFY(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static MFY valueOf(String str) {
        return (MFY) Enum.valueOf(MFY.class, str);
    }

    public static MFY[] values() {
        return (MFY[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
