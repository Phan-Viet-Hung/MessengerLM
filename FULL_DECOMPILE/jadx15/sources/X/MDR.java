package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 X.MDR[], still in use, count: 1, list:
  (r0v5 X.MDR[]) from 0x0048: INVOKE (r0v5 X.MDR[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MDR {
    HOURLY(2132039757),
    DAILY(2132039755),
    WEEKLY(2132039760),
    MONTHLY(2132039758),
    ONE_TIME(2132039759);

    public static final /* synthetic */ EnumEntries A00;
    public final int displayNameRes;

    static {
        A00 = 39G.A00(mdrArr);
    }

    public MDR(int i) {
        super(str, i);
        this.displayNameRes = i;
    }

    public static MDR valueOf(String str) {
        return (MDR) Enum.valueOf(MDR.class, str);
    }

    public static MDR[] values() {
        return (MDR[]) A01.clone();
    }
}
