package X;

import android.util.DisplayMetrics;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NKk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6511NKk extends Vuw implements Function0 {
    public final /* synthetic */ int $betweenMarginVariant;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ double $tileWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6511NKk(2Gk r2, double d, int i) {
        super(0);
        this.$this_render = r2;
        this.$tileWidth = d;
        this.$betweenMarginVariant = i;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        DisplayMetrics displayMetricsA0D = 7Bs.A0D(this.$this_render.A0D.A0B);
        float f = (displayMetricsA0D.widthPixels / displayMetricsA0D.density) - 16.0f;
        double d = this.$tileWidth;
        double d2 = d + ((double) this.$betweenMarginVariant);
        double d3 = 0.0d;
        int i = 0;
        while (true) {
            double d4 = d;
            if ((0.8d * d) + d3 > f) {
                return Integer.valueOf(Math.max(i - 1, 0));
            }
            i++;
            if (i != 1) {
                d4 = d2;
            }
            d3 += d4;
        }
    }
}
