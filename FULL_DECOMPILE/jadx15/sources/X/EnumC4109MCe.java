package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 X.MCe[], still in use, count: 1, list:
  (r0v4 X.MCe[]) from 0x0030: INVOKE (r0v4 X.MCe[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MCe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4109MCe {
    /* JADX INFO: Fake field, exist only in values array */
    EF6(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF5(1),
    A02(2),
    /* JADX INFO: Fake field, exist only in values array */
    EF39(3);

    public static final /* synthetic */ EnumEntries A00;
    public final NQN expressiveIconName;

    static {
        A00 = 39G.A00(enumC4109MCeArr);
    }

    public EnumC4109MCe(int i) {
        super(str, i);
        this.expressiveIconName = nqn;
    }

    public static EnumC4109MCe valueOf(String str) {
        return (EnumC4109MCe) Enum.valueOf(EnumC4109MCe.class, str);
    }

    public static EnumC4109MCe[] values() {
        return (EnumC4109MCe[]) A01.clone();
    }
}
