package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 X.MAc[], still in use, count: 1, list:
  (r0v2 X.MAc[]) from 0x001a: INVOKE (r0v2 X.MAc[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MAc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4057MAc {
    NON_ACTOR,
    ACTOR;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(enumC4057MAcArr);
    }

    public EnumC4057MAc() {
        super(str, i);
    }

    public static EnumC4057MAc valueOf(String str) {
        return (EnumC4057MAc) Enum.valueOf(EnumC4057MAc.class, str);
    }

    public static EnumC4057MAc[] values() {
        return (EnumC4057MAc[]) A01.clone();
    }
}
