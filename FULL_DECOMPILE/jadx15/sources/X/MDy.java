package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 X.MDy[], still in use, count: 1, list:
  (r0v1 X.MDy[]) from 0x0036: INVOKE (r0v1 X.MDy[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MDy {
    A04(MEL.BUTTON3, "SMALL", 0),
    A03(MEL.BUTTON2, "MEDIUM", 1),
    A02(MEL.BUTTON1, "LARGE", 2);

    public static final /* synthetic */ EnumEntries A00;
    public final 4MH cornerRadiusAttribute;
    public final 5vf sizeAttribute;
    public final MEL textStyle;

    static {
        A00 = 39G.A00(mDyArr);
    }

    public MDy(MEL mel, String str, int i) {
        super(str, i);
        this.sizeAttribute = 5vfVar;
        this.textStyle = mel;
        this.cornerRadiusAttribute = 4mh;
    }

    public static MDy valueOf(String str) {
        return (MDy) Enum.valueOf(MDy.class, str);
    }

    public static MDy[] values() {
        return (MDy[]) A01.clone();
    }
}
