package X;

import java.util.Iterator;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v6 X.MGZ[], still in use, count: 1, list:
  (r0v6 X.MGZ[]) from 0x0038: INVOKE (r0v6 X.MGZ[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MGZ {
    /* JADX INFO: Fake field, exist only in values array */
    FB_GROUP("FB_GROUP"),
    /* JADX INFO: Fake field, exist only in values array */
    FB_PAGE("FB_PAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    FB_PROFILE("FB_PROFILE"),
    /* JADX INFO: Fake field, exist only in values array */
    IG_PROFILE("IG_PROFILE"),
    /* JADX INFO: Fake field, exist only in values array */
    THREADS_PROFILE("THREADS_PROFILE"),
    UNKNOWN("UNKNOWN");

    public static final /* synthetic */ EnumEntries A00;
    public final String value;

    static {
        A00 = 39G.A00(mgzArr);
    }

    public MGZ(String str) {
        super(str, i);
        this.value = str;
    }

    public static final MGZ A00(String str) {
        Object next;
        Iterator it = A00.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!csz.areEqual(((MGZ) next).value, str));
        MGZ mgz = (MGZ) next;
        return mgz == null ? UNKNOWN : mgz;
    }

    public static MGZ valueOf(String str) {
        return (MGZ) Enum.valueOf(MGZ.class, str);
    }

    public static MGZ[] values() {
        return (MGZ[]) A01.clone();
    }
}
