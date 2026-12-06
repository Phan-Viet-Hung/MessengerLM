package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 X.MI3[], still in use, count: 1, list:
  (r0v3 X.MI3[]) from 0x002f: INVOKE (r0v3 X.MI3[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MI3 implements NQS {
    A02("DEFAULT", 0),
    A04("SUCCESS", 1),
    A03("ERROR", 2);

    public static final /* synthetic */ EnumEntries A00;
    public final 1js iconColor;
    public final ady iconName;

    static {
        A00 = 39G.A00(mi3Arr);
    }

    public MI3(String str, int i) {
        super(str, i);
        this.iconColor = 1jsVar;
        this.iconName = adyVar;
    }

    public static MI3 valueOf(String str) {
        return (MI3) Enum.valueOf(MI3.class, str);
    }

    public static MI3[] values() {
        return (MI3[]) A01.clone();
    }
}
