package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v8 X.MCu[], still in use, count: 1, list:
  (r0v8 X.MCu[]) from 0x005a: INVOKE (r0v8 X.MCu[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MCu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4125MCu {
    A02(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(1),
    A03(2),
    /* JADX INFO: Fake field, exist only in values array */
    EF41(3),
    /* JADX INFO: Fake field, exist only in values array */
    EF51(4),
    /* JADX INFO: Fake field, exist only in values array */
    EF61(5),
    /* JADX INFO: Fake field, exist only in values array */
    EF71(6),
    /* JADX INFO: Fake field, exist only in values array */
    EF81(7);

    public static final /* synthetic */ EnumEntries A00;
    public final 1js iconColor;

    static {
        A00 = 39G.A00(enumC4125MCuArr);
    }

    public EnumC4125MCu(int i) {
        super(str, i);
        this.iconColor = 1jsVar;
    }

    public static EnumC4125MCu valueOf(String str) {
        return (EnumC4125MCu) Enum.valueOf(EnumC4125MCu.class, str);
    }

    public static EnumC4125MCu[] values() {
        return (EnumC4125MCu[]) A01.clone();
    }
}
