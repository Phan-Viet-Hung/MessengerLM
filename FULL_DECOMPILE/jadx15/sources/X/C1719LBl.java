package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.LBl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1719LBl extends ViewOutlineProvider {
    public final int $t;
    public final float A00;

    public C1719LBl(float f, int i) {
        this.$t = i;
        this.A00 = f;
    }

    public static void A00(Outline outline, View view, C1719LBl c1719LBl) {
        csz.A0q(view, 0);
        csz.A0o(outline);
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), c1719LBl.A00);
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        switch (this.$t) {
            case 0:
                A00(outline, view, this);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                A00(outline, view, this);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                A00(outline, view, this);
                break;
            case 3:
                A00(outline, view, this);
                break;
            case 4:
                A00(outline, view, this);
                break;
            case 5:
                A00(outline, view, this);
                break;
            default:
                boolean zA1U = 18m.A1U(view, outline);
                int width = view.getWidth();
                int height = view.getHeight();
                if (width != 0 && height != 0) {
                    outline.setRoundRect(zA1U ? 1 : 0, zA1U ? 1 : 0, width, height, this.A00);
                    break;
                }
                break;
        }
    }
}
