package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v7 X.MCU[], still in use, count: 1, list:
  (r0v7 X.MCU[]) from 0x0040: INVOKE (r0v7 X.MCU[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MCU {
    /* JADX INFO: Fake field, exist only in values array */
    OPEN(0),
    /* JADX INFO: Fake field, exist only in values array */
    LOST(1),
    /* JADX INFO: Fake field, exist only in values array */
    REJECTED(2),
    /* JADX INFO: Fake field, exist only in values array */
    NO_ROUTE(3),
    /* JADX INFO: Fake field, exist only in values array */
    OPEN_TO_ADVERTISE(4),
    /* JADX INFO: Fake field, exist only in values array */
    CONNECT(5),
    /* JADX INFO: Fake field, exist only in values array */
    ADVERTISEMENT(128);

    public static final /* synthetic */ EnumEntries A00;
    public final int code;

    static {
        A00 = 39G.A00(mcuArr);
    }

    public MCU(int i) {
        super(str, i);
        this.code = i;
    }

    public static MCU valueOf(String str) {
        return (MCU) Enum.valueOf(MCU.class, str);
    }

    public static MCU[] values() {
        return (MCU[]) A01.clone();
    }
}
