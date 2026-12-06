package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 X.MBh[], still in use, count: 1, list:
  (r0v4 X.MBh[]) from 0x002c: INVOKE (r0v4 X.MBh[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MBh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4087MBh {
    TRENDING,
    INFERRED,
    CUSTOM,
    /* JADX INFO: Fake field, exist only in values array */
    SUBSCRIBED;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(enumC4087MBhArr);
    }

    public EnumC4087MBh() {
        super(str, i);
    }

    public static EnumC4087MBh valueOf(String str) {
        return (EnumC4087MBh) Enum.valueOf(EnumC4087MBh.class, str);
    }

    public static EnumC4087MBh[] values() {
        return (EnumC4087MBh[]) A01.clone();
    }
}
