package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.LBk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1718LBk extends ViewOutlineProvider {
    public final int $t;
    public final Object A00;

    public C1718LBk(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        int width;
        int height;
        float fA09;
        int i = this.$t;
        boolean zA1U = 18m.A1U(view, outline);
        switch (i) {
            case 0:
                width = view.getRight() - view.getLeft();
                int bottom = view.getBottom() - view.getTop();
                65P r2 = (65P) this.A00;
                height = bottom + 0AL.A00(Fv3.A05(r2), 20.0f);
                1PS r3 = r2.BMg();
                fA09 = 4MF.A01(r3).A09(4MH.A03, r3);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                width = view.getWidth();
                height = view.getHeight();
                fA09 = ((LBz) this.A00).A01;
                break;
            default:
                width = view.getWidth();
                height = view.getHeight();
                fA09 = ((C1713LBf) this.A00).A00;
                break;
        }
        outline.setRoundRect(zA1U ? 1 : 0, zA1U ? 1 : 0, width, height, fA09);
    }
}
