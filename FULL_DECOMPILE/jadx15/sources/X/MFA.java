package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v7 X.MFA[], still in use, count: 1, list:
  (r0v7 X.MFA[]) from 0x0041: INVOKE (r0v7 X.MFA[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MFA {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ADMIN_MESSAGE("ADMIN_MESSAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    BANNER("BANNER"),
    /* JADX INFO: Fake field, exist only in values array */
    CHAT_MESSAGE("CHAT_MESSAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    FOOTER_TEXT("FOOTER_TEXT"),
    /* JADX INFO: Fake field, exist only in values array */
    TOAST("TOAST"),
    /* JADX INFO: Fake field, exist only in values array */
    XMA_CARD("XMA_CARD");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(mfaArr);
    }

    public MFA(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static MFA valueOf(String str) {
        return (MFA) Enum.valueOf(MFA.class, str);
    }

    public static MFA[] values() {
        return (MFA[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
