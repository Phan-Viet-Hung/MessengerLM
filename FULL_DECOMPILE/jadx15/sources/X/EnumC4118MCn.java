package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 X.MCn[], still in use, count: 1, list:
  (r0v5 X.MCn[]) from 0x0030: INVOKE (r0v5 X.MCn[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MCn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4118MCn {
    ALWAYS(0),
    /* JADX INFO: Fake field, exist only in values array */
    NEVER(1),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_OPENED_TODAY(2),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_OPENED_IN_N_HOURS(3),
    /* JADX INFO: Fake field, exist only in values array */
    ONCE_PER_SESSION(4);

    public static final /* synthetic */ EnumEntries A00;
    public final int value;

    static {
        A00 = 39G.A00(enumC4118MCnArr);
    }

    public EnumC4118MCn(int i) {
        super(str, i);
        this.value = i;
    }

    public static EnumC4118MCn valueOf(String str) {
        return (EnumC4118MCn) Enum.valueOf(EnumC4118MCn.class, str);
    }

    public static EnumC4118MCn[] values() {
        return (EnumC4118MCn[]) A01.clone();
    }
}
