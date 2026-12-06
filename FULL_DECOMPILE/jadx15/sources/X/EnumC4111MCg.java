package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 X.MCg[], still in use, count: 1, list:
  (r0v3 X.MCg[]) from 0x0026: INVOKE (r0v3 X.MCg[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MCg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EnumC4111MCg {
    /* JADX INFO: Fake field, exist only in values array */
    EF5(0),
    A02(1),
    /* JADX INFO: Fake field, exist only in values array */
    EF29(2);

    public static final /* synthetic */ EnumEntries A00;
    public final 69D themeSpacing;

    static {
        A00 = 39G.A00(enumC4111MCgArr);
    }

    public EnumC4111MCg(int i) {
        super(str, i);
        this.themeSpacing = 69d;
    }

    public static EnumC4111MCg valueOf(String str) {
        return (EnumC4111MCg) Enum.valueOf(EnumC4111MCg.class, str);
    }

    public static EnumC4111MCg[] values() {
        return (EnumC4111MCg[]) A01.clone();
    }
}
