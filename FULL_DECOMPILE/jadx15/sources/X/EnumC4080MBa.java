package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 X.MBa[], still in use, count: 1, list:
  (r0v4 X.MBa[]) from 0x002c: INVOKE (r0v4 X.MBa[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MBa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4080MBa {
    ADDED,
    REMOVED,
    MAX_SELECTED_ERROR,
    /* JADX INFO: Fake field, exist only in values array */
    NONE;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(enumC4080MBaArr);
    }

    public EnumC4080MBa() {
        super(str, i);
    }

    public static EnumC4080MBa valueOf(String str) {
        return (EnumC4080MBa) Enum.valueOf(EnumC4080MBa.class, str);
    }

    public static EnumC4080MBa[] values() {
        return (EnumC4080MBa[]) A01.clone();
    }
}
