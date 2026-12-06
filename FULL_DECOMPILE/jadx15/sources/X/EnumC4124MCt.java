package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 X.MCt[], still in use, count: 1, list:
  (r0v4 X.MCt[]) from 0x0032: INVOKE (r0v4 X.MCt[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MCt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4124MCt {
    /* JADX INFO: Fake field, exist only in values array */
    EF6(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF5(1),
    A02(2),
    A03(3);

    public static final /* synthetic */ EnumEntries A00;
    public final 5vf themeSize;

    static {
        A00 = 39G.A00(enumC4124MCtArr);
    }

    public EnumC4124MCt(int i) {
        super(str, i);
        this.themeSize = 5vfVar;
    }

    public static EnumC4124MCt valueOf(String str) {
        return (EnumC4124MCt) Enum.valueOf(EnumC4124MCt.class, str);
    }

    public static EnumC4124MCt[] values() {
        return (EnumC4124MCt[]) A01.clone();
    }
}
