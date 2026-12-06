package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v7 X.MDW[], still in use, count: 1, list:
  (r0v7 X.MDW[]) from 0x0061: INVOKE (r0v7 X.MDW[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MDW {
    AMOUNT("amount"),
    CTA_INDEX("cta_index"),
    EXPANDED("expanded"),
    HAS_TAKE_TEXT("has_take_text"),
    INPUT_MODE("input_mode"),
    KEY("key"),
    RETRY_TARGET("retry_target");

    public static final /* synthetic */ EnumEntries A00;
    public final String wireValue;

    static {
        A00 = 39G.A00(mdwArr);
    }

    public MDW(String str) {
        super(str, i);
        this.wireValue = str;
    }

    public static MDW valueOf(String str) {
        return (MDW) Enum.valueOf(MDW.class, str);
    }

    public static MDW[] values() {
        return (MDW[]) A01.clone();
    }
}
