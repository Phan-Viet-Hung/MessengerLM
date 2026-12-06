package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.resources.ui.FbFrameLayout;

/* JADX INFO: renamed from: X.LaY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2349LaY extends V7l {
    public final int $t;
    public final Object A00;

    public C2349LaY(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public void ENQ(78v r14) {
        int i;
        switch (this.$t) {
            case 0:
                csz.A0n(r14);
                C4676MYy c4676MYy = (C4676MYy) this.A00;
                2Vu r6 = c4676MYy.A03;
                r6.A05(C6608NOf.A01(112));
                Drawable drawable = (Drawable) r14;
                drawable.mutate();
                FbFrameLayout fbFrameLayout = c4676MYy.A07;
                ImageView imageView = new ImageView(fbFrameLayout.getContext());
                imageView.setTag("reaction_sticker_tap_view");
                AbstractC1601L6u.A1H(imageView, -1);
                fbFrameLayout.addView(imageView);
                imageView.setImageDrawable(drawable);
                NmS.A03(imageView, c4676MYy.A02, fbFrameLayout.getMeasuredWidth(), fbFrameLayout.getMeasuredHeight());
                78v r0 = r14.FWQ(1);
                P3b p3b = c4676MYy.A05;
                r0.A8F(new OWM(imageView, c4676MYy.A01, r6, c4676MYy.A04, p3b, c4676MYy.A06, fbFrameLayout, c4676MYy.A08, c4676MYy.A0A)).FL5();
                c4676MYy.A00.vibrate(10L);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(r14);
                i = 6;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(r14);
                i = 7;
                break;
            case 3:
                r14.FWQ(1);
                r14.FL5();
                return;
            case 4:
                csz.A0n(r14);
                ((1PX) this.A00).A00(r14);
                r14.pause();
                return;
            default:
                csz.A0n(r14);
                ((Drawable) r14).setVisible(true, true);
                r14.FcU(0.0f);
                r14.pause();
                ((C3683Lx3) this.A00).A04.invoke(r14);
                return;
        }
        r14.A8F(new L8Z(r14, i));
        ((1G5) this.A00).element = r14;
    }

    public void Edf(Throwable th) {
    }
}
