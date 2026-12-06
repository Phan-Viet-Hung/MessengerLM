package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: renamed from: X.Mt1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5631Mt1 implements 78B {
    public final /* synthetic */ C4654MYc A00;

    public C5631Mt1(C4654MYc c4654MYc) {
        this.A00 = c4654MYc;
    }

    public void ENX(Drawable drawable, int i) {
    }

    public /* synthetic */ void ENY() {
    }

    public void ENa() {
    }

    public void ENb() {
        C4654MYc c4654MYc = this.A00;
        5TU r0 = c4654MYc.A00;
        if (r0 != null) {
            r0.stop();
        }
        5TU r1 = c4654MYc.A00;
        if (r1 != null) {
            r1.A01(0);
        }
        C4608MWh c4608MWh = c4654MYc.A01;
        if (c4608MWh != null) {
            boolean zA1Y = 18k.A1Y(1B2.A06(), 72339996728234654L);
            C1731LCa c1731LCa = c4608MWh.A00;
            float f = NestedScrollView.A0T;
            ImageView imageView = c1731LCa.A0K;
            imageView.setImageResource(zA1Y ? 2132478493 : 2132478496);
            float f2 = c1731LCa.A00;
            NIR nir = new NIR(c1731LCa, 0);
            AbstractC1600L6t.A1O(imageView);
            imageView.animate().setStartDelay(300L).rotationBy(f2).setDuration(1L).withEndAction(new RunnableC6339NBo(c1731LCa, nir, f2, (int) (4.0f * (360.0f / f2)), 1L)).start();
        }
    }
}
