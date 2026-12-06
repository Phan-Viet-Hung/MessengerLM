package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 X.ME8[], still in use, count: 1, list:
  (r0v1 X.ME8[]) from 0x0039: INVOKE (r0v1 X.ME8[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class ME8 {
    BUBBLE(3.0f, 8.0f, 28.0f, 0),
    COMPACT(1.5f, 2.0f, 16.0f, 1),
    RECORDER(3.0f, 4.0f, 26.0f, 2);

    public static final /* synthetic */ EnumEntries A00;
    public final float barGapDp;
    public final float barWidthDp;
    public final float maxBarHeightDp;
    public final float minBarHeightDp;

    static {
        A00 = 39G.A00(me8Arr);
    }

    public ME8(float f, float f2, float f3, int i) {
        super(str, i);
        this.barWidthDp = f;
        this.barGapDp = f;
        this.minBarHeightDp = f2;
        this.maxBarHeightDp = f3;
    }

    public static ME8 valueOf(String str) {
        return (ME8) Enum.valueOf(ME8.class, str);
    }

    public static ME8[] values() {
        return (ME8[]) A01.clone();
    }
}
