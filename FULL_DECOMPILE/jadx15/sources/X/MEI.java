package X;

import android.graphics.Color;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 X.MEI[], still in use, count: 1, list:
  (r0v5 X.MEI[]) from 0x007b: INVOKE (r0v5 X.MEI[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MEI {
    A02(16.0f, 4.0f, 15.0f, 0, 16, 16, Color.argb(255, 51, 51, 52), Color.argb(255, 77, 165, 255), Color.argb(255, 51, 51, 52), Color.argb(255, 24, 119, 242), 280, 200),
    A03(4.0f, 6.0f, 14.0f, 1, 8, 14, Color.argb(255, 34, 34, 34), Color.argb(255, 0, 149, 246), Color.argb(255, 242, 244, 247), Color.argb(255, 0, 132, 255), 250L, 250L);

    public static final /* synthetic */ EnumEntries A00;
    public final long autoDismissMs;
    public final MB6 colorScheme;
    public final float cornerRadiusDp;
    public final int ctaColorOnDark;
    public final int ctaColorOnLight;
    public final float elevationDp;
    public final long enterDurationMs;
    public final long exitDurationMs;
    public final int innerPaddingEndDp;
    public final int innerPaddingStartDp;
    public final int innerPaddingVerticalDp;
    public final int minHeightDp;
    public final int surfaceColorOnDark;
    public final int surfaceColorOnLight;
    public final float textSizeSp;

    static {
        A00 = 39G.A00(new MEI[]{A02, r3});
    }

    public MEI(float f, float f2, float f3, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, long j2) {
        super(str, i);
        this.cornerRadiusDp = f;
        this.innerPaddingStartDp = 16;
        this.innerPaddingEndDp = i2;
        this.innerPaddingVerticalDp = i3;
        this.elevationDp = f2;
        this.minHeightDp = 48;
        this.textSizeSp = f3;
        this.enterDurationMs = j;
        this.exitDurationMs = j2;
        this.autoDismissMs = 5000L;
        this.colorScheme = mb6;
        this.surfaceColorOnDark = i4;
        this.ctaColorOnDark = i5;
        this.surfaceColorOnLight = i6;
        this.ctaColorOnLight = i7;
    }

    public static MEI valueOf(String str) {
        return (MEI) Enum.valueOf(MEI.class, str);
    }

    public static MEI[] values() {
        return (MEI[]) A01.clone();
    }
}
