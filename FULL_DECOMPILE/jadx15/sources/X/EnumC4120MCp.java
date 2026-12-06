package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v8 X.MCp[], still in use, count: 1, list:
  (r0v8 X.MCp[]) from 0x0058: INVOKE (r0v8 X.MCp[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MCp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4120MCp {
    DP24(24),
    /* JADX INFO: Fake field, exist only in values array */
    DP32(32),
    /* JADX INFO: Fake field, exist only in values array */
    DP36(36),
    /* JADX INFO: Fake field, exist only in values array */
    DP40(40),
    /* JADX INFO: Fake field, exist only in values array */
    DP48(48),
    /* JADX INFO: Fake field, exist only in values array */
    DP60(60),
    /* JADX INFO: Fake field, exist only in values array */
    DP72(72),
    /* JADX INFO: Fake field, exist only in values array */
    DP180(180);

    public static final /* synthetic */ EnumEntries A00;
    public final int sizeDp;

    static {
        A00 = 39G.A00(enumC4120MCpArr);
    }

    public EnumC4120MCp(int i) {
        super(str, i);
        this.sizeDp = i;
    }

    public static EnumC4120MCp valueOf(String str) {
        return (EnumC4120MCp) Enum.valueOf(EnumC4120MCp.class, str);
    }

    public static EnumC4120MCp[] values() {
        return (EnumC4120MCp[]) A01.clone();
    }
}
