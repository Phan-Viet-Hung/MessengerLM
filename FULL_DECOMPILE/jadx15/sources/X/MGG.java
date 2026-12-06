package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v7 X.MGG[], still in use, count: 1, list:
  (r0v7 X.MGG[]) from 0x0045: INVOKE (r0v7 X.MGG[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MGG {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    FOLLOW("FOLLOW"),
    /* JADX INFO: Fake field, exist only in values array */
    JOIN("JOIN"),
    LEAVE("LEAVE"),
    /* JADX INFO: Fake field, exist only in values array */
    MESSAGE("MESSAGE"),
    UNFOLLOW("UNFOLLOW"),
    /* JADX INFO: Fake field, exist only in values array */
    VIEW_DETAILS("VIEW_DETAILS");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(mggArr);
    }

    public MGG(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static MGG valueOf(String str) {
        return (MGG) Enum.valueOf(MGG.class, str);
    }

    public static MGG[] values() {
        return (MGG[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
