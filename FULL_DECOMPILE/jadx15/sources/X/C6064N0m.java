package X;

import android.text.Editable;
import android.util.DisplayMetrics;
import app.hushmessenger.extension.TonePalette;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.N0m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6064N0m implements 5uL {
    public final int $t;
    public final Object A00;

    @NeverInline
    public C6064N0m(2o3 r1, int i) {
        this.$t = i;
        this.A00 = r1;
    }

    public final List AeJ(C5038Mfp c5038Mfp) {
        Object next;
        String strA0y;
        Object m48;
        Integer num;
        switch (this.$t) {
            case 0:
                csz.A0n(c5038Mfp);
                int iA00 = AbstractC4989Mey.A00(c5038Mfp.A02, c5038Mfp.A01, c5038Mfp.A00);
                2o3 r4 = (2o3) this.A00;
                4oP r3 = r4.A03;
                if (r3 == null || !r3.A03) {
                    Integer num2 = iA00 == 0 ? 0Rv.A00 : 0Rv.A01;
                    Integer num3 = c5038Mfp.A03;
                    int iIntValue = num3 != null ? num3.intValue() : r4.A01;
                    DisplayMetrics displayMetricsA0D = 7Bs.A0D(r4.A02);
                    csz.A0a(displayMetricsA0D);
                    m48 = new M48(displayMetricsA0D, null, num2, iA00, iIntValue, iA00);
                } else {
                    if (iA00 != 0) {
                        num = iA00 != 1 ? 0Rv.A0N : 0Rv.A0C;
                    } else {
                        num = 0Rv.A00;
                    }
                    int i = r3.A00;
                    Integer num4 = c5038Mfp.A03;
                    int iIntValue2 = num4 != null ? num4.intValue() : r4.A01;
                    DisplayMetrics displayMetricsA0D2 = 7Bs.A0D(r4.A02);
                    csz.A0a(displayMetricsA0D2);
                    m48 = new M4D(displayMetricsA0D2, null, num, 1.0f, iA00, i, iIntValue2, 0, iA00, r4.A0O);
                }
                return Collections.singletonList(m48);
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0q(c5038Mfp, 0);
                Iterator it = 19A.A00(C5038Mfp.A00(c5038Mfp), Dhg.A0x("\\(([^)]+)\\)")).iterator();
                if (it.hasNext()) {
                    do {
                        next = it.next();
                    } while (it.hasNext());
                } else {
                    next = null;
                }
                B1W b1w = (B1W) next;
                return (b1w == null || (strA0y = 18k.A0y(b1w.A01(), 1)) == null) ? QJa.A00 : Collections.singletonList(new LBL(null, null, 2o3.A00(strA0y), true, false));
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(c5038Mfp);
                Editable editable = c5038Mfp.A02;
                int i2 = c5038Mfp.A01;
                int i3 = c5038Mfp.A00;
                int iA01 = AbstractC4989Mey.A00(editable, i2, i3);
                Integer num5 = c5038Mfp.A03;
                int iIntValue3 = num5 != null ? num5.intValue() : ((2o3) this.A00).A01;
                2o3 r1 = (2o3) this.A00;
                DisplayMetrics displayMetricsA0D3 = 7Bs.A0D(r1.A02);
                csz.A0a(displayMetricsA0D3);
                4oP r0 = r1.A03;
                return Collections.singletonList(new M4A(editable, displayMetricsA0D3, 1.0f, iA01, i2, i3, iIntValue3, r0.A00, 0, r0.A02, r1.A0O));
            case 3:
                csz.A0q(c5038Mfp, 0);
                Editable editable2 = c5038Mfp.A02;
                int i4 = c5038Mfp.A01;
                int i5 = c5038Mfp.A00;
                Integer num6 = c5038Mfp.A03;
                int iIntValue4 = num6 != null ? num6.intValue() : ((2o3) this.A00).A01;
                DisplayMetrics displayMetricsA0D4 = 7Bs.A0D(((2o3) this.A00).A02);
                csz.A0a(displayMetricsA0D4);
                return Collections.singletonList(new M4B(editable2, displayMetricsA0D4, 0, i4, i5, iIntValue4));
            default:
                csz.A0q(c5038Mfp, 0);
                return Collections.singletonList(new LBL(null, null, 2o3.A00(C5038Mfp.A00(c5038Mfp)), true, false));
        }
    }
}
