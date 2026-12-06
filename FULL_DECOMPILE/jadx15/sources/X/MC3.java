package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v12 X.MC3[], still in use, count: 1, list:
  (r0v12 X.MC3[]) from 0x0074: INVOKE (r0v12 X.MC3[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MC3 {
    Text,
    Number,
    Email,
    /* JADX INFO: Fake field, exist only in values array */
    Phone,
    Password,
    /* JADX INFO: Fake field, exist only in values array */
    Passcode,
    /* JADX INFO: Fake field, exist only in values array */
    Amount,
    /* JADX INFO: Fake field, exist only in values array */
    Date,
    /* JADX INFO: Fake field, exist only in values array */
    CapWords,
    CapSentences,
    /* JADX INFO: Fake field, exist only in values array */
    CapLetters,
    /* JADX INFO: Fake field, exist only in values array */
    TextNoSuggestions;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(mc3Arr);
    }

    public MC3() {
        super(str, i);
    }

    public static MC3 valueOf(String str) {
        return (MC3) Enum.valueOf(MC3.class, str);
    }

    public static MC3[] values() {
        return (MC3[]) A01.clone();
    }
}
