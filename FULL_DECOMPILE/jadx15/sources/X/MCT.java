package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 X.MCT[], still in use, count: 1, list:
  (r0v5 X.MCT[]) from 0x003d: INVOKE (r0v5 X.MCT[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MCT {
    /* JADX INFO: Fake field, exist only in values array */
    CERTAIN("🎯"),
    /* JADX INFO: Fake field, exist only in values array */
    CONFIDENT("😎"),
    /* JADX INFO: Fake field, exist only in values array */
    FIFTY_FIFTY("🌓"),
    /* JADX INFO: Fake field, exist only in values array */
    UNSURE("🤞"),
    /* JADX INFO: Fake field, exist only in values array */
    GUESSING("🎲");

    public static final /* synthetic */ EnumEntries A00;
    public final String emoji;

    static {
        A00 = 39G.A00(mctArr);
    }

    public MCT(String str) {
        super(str, i);
        this.emoji = str;
    }

    public static MCT valueOf(String str) {
        return (MCT) Enum.valueOf(MCT.class, str);
    }

    public static MCT[] values() {
        return (MCT[]) A01.clone();
    }
}
