package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 X.MAw[], still in use, count: 1, list:
  (r0v2 X.MAw[]) from 0x001a: INVOKE (r0v2 X.MAw[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MAw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4076MAw {
    EVEN_WIDTH,
    CENTERED;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(enumC4076MAwArr);
    }

    public EnumC4076MAw() {
        super(str, i);
    }

    public static EnumC4076MAw valueOf(String str) {
        return (EnumC4076MAw) Enum.valueOf(EnumC4076MAw.class, str);
    }

    public static EnumC4076MAw[] values() {
        return (EnumC4076MAw[]) A01.clone();
    }
}
