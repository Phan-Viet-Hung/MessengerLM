package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.LBm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1720LBm extends ViewOutlineProvider {
    public final int $t;
    public final int A00;

    public C1720LBm(int i, int i2) {
        this.$t = i2;
        this.A00 = i;
    }

    public static void A00(Outline outline, View view, C1720LBm c1720LBm, int i) {
        outline.setRoundRect(i, i, view.getWidth(), view.getHeight(), c1720LBm.A00);
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        switch (this.$t) {
            case 0:
                A00(outline, view, this, 18m.A1U(view, outline) ? 1 : 0);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                A00(outline, view, this, 18m.A1U(view, outline) ? 1 : 0);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                A00(outline, view, this, 18m.A1U(view, outline) ? 1 : 0);
                break;
            case 3:
                A00(outline, view, this, 18m.A1U(view, outline) ? 1 : 0);
                break;
            default:
                csz.A0n(view);
                csz.A0o(outline);
                int width = view.getWidth();
                int i = this.A00;
                int i2 = (width - i) / 2;
                int height = (view.getHeight() - i) / 2;
                outline.setOval(i2, height, i2 + i, i + height);
                break;
        }
    }
}
