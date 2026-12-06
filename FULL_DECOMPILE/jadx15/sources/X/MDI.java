package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 X.MDI[], still in use, count: 1, list:
  (r0v3 X.MDI[]) from 0x002a: INVOKE (r0v3 X.MDI[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MDI {
    CONTROL(0L),
    PRIVACY_PICKER(1L),
    AUDIENCE_PILLS(2L);

    public static final /* synthetic */ EnumEntries A00;
    public final long value;

    static {
        A00 = 39G.A00(mdiArr);
    }

    public MDI(long j) {
        super(str, i);
        this.value = j;
    }

    public static MDI valueOf(String str) {
        return (MDI) Enum.valueOf(MDI.class, str);
    }

    public static MDI[] values() {
        return (MDI[]) A01.clone();
    }
}
