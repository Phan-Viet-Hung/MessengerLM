package X;

import java.util.Iterator;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 X.MGc[], still in use, count: 1, list:
  (r0v4 X.MGc[]) from 0x002c: INVOKE (r0v4 X.MGc[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MGc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4210MGc {
    FAST("FAST"),
    THINKING("THINKING"),
    /* JADX INFO: Fake field, exist only in values array */
    SHOPPING("SHOPPING"),
    UNKNOWN("UNKNOWN");

    public static final /* synthetic */ EnumEntries A00;
    public final String value;

    static {
        A00 = 39G.A00(enumC4210MGcArr);
    }

    public EnumC4210MGc(String str) {
        super(str, i);
        this.value = str;
    }

    public static final EnumC4210MGc A00(String str) {
        Object next;
        Iterator it = A00.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!csz.areEqual(((EnumC4210MGc) next).value, str));
        EnumC4210MGc enumC4210MGc = (EnumC4210MGc) next;
        return enumC4210MGc == null ? UNKNOWN : enumC4210MGc;
    }

    public static EnumC4210MGc valueOf(String str) {
        return (EnumC4210MGc) Enum.valueOf(EnumC4210MGc.class, str);
    }

    public static EnumC4210MGc[] values() {
        return (EnumC4210MGc[]) A01.clone();
    }
}
