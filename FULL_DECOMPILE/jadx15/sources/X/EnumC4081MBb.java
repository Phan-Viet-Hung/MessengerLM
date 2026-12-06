package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 X.MBb[], still in use, count: 1, list:
  (r0v3 X.MBb[]) from 0x0024: INVOKE (r0v3 X.MBb[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MBb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4081MBb {
    UNKNOWN,
    CREATED,
    NOT_CREATED;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(enumC4081MBbArr);
    }

    public EnumC4081MBb() {
        super(str, i);
    }

    public static EnumC4081MBb valueOf(String str) {
        return (EnumC4081MBb) Enum.valueOf(EnumC4081MBb.class, str);
    }

    public static EnumC4081MBb[] values() {
        return (EnumC4081MBb[]) A01.clone();
    }
}
