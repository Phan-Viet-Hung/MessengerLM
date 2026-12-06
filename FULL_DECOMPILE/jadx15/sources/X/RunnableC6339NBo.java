package X;

import android.widget.ImageView;
import androidx.core.widget.NestedScrollView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NBo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6339NBo implements Runnable {
    public static final String __redex_internal_original_name = "AiBotNullStateView$startDonutRotateAnimation$2";
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C1731LCa A03;
    public final /* synthetic */ Function0 A04;

    public RunnableC6339NBo(C1731LCa c1731LCa, Function0 function0, float f, int i, long j) {
        this.A01 = i;
        this.A03 = c1731LCa;
        this.A00 = f;
        this.A02 = j;
        this.A04 = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.A01;
        if (i <= 1) {
            this.A04.invoke();
            return;
        }
        C1731LCa c1731LCa = this.A03;
        float f = this.A00;
        long j = this.A02;
        Function0 function0 = this.A04;
        float f2 = NestedScrollView.A0T;
        ImageView imageView = c1731LCa.A0K;
        AbstractC1600L6t.A1O(imageView);
        imageView.animate().setStartDelay(0L).rotationBy(f).setDuration(j).withEndAction(new RunnableC6339NBo(c1731LCa, function0, f, i - 1, j)).start();
    }
}
