package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7W extends ViewOutlineProvider {
    public final int $t;

    public L7W(int i) {
        this.$t = i;
    }

    public static void A00(Outline outline, View view, int i) {
        outline.setRoundRect(i, i, view.getWidth(), view.getHeight(), view.getWidth() / 2);
    }

    public static void A01(View view, Outline outline) {
        csz.A0q(view, 0);
        csz.A0o(outline);
        outline.setOval(0, 0, view.getWidth(), view.getHeight());
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        switch (this.$t) {
            case 0:
                boolean zA1U = 18m.A1U(view, outline);
                outline.setRoundRect(zA1U ? 1 : 0, zA1U ? 1 : 0, view.getWidth(), view.getHeight(), AbstractC1600L6t.A02(view) * 0.25f);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                A01(view, outline);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                boolean zA1U2 = 18m.A1U(view, outline);
                outline.setRoundRect(zA1U2 ? 1 : 0, zA1U2 ? 1 : 0, view.getWidth(), view.getHeight(), 16.0f * AbstractC1602L6v.A02(view));
                break;
            case 3:
                A01(view, outline);
                break;
            case 4:
                A01(view, outline);
                break;
            case 5:
                boolean zA1U3 = 18m.A1U(view, outline);
                outline.setRoundRect(zA1U3 ? 1 : 0, zA1U3 ? 1 : 0, view.getWidth(), view.getHeight(), 44.0f);
                break;
            case 6:
                A01(view, outline);
                break;
            case 7:
                A01(view, outline);
                break;
            case 8:
                A01(view, outline);
                break;
            case 9:
                A01(view, outline);
                break;
            case 10:
                boolean zA1U4 = 18m.A1U(view, outline);
                outline.setRoundRect(zA1U4 ? 1 : 0, zA1U4 ? 1 : 0, view.getWidth(), view.getHeight(), 20.0f);
                break;
            case 11:
                boolean zA1U5 = 18m.A1U(view, outline);
                outline.setRoundRect(zA1U5 ? 1 : 0, zA1U5 ? 1 : 0, view.getWidth(), view.getHeight(), AbstractC1600L6t.A01(view.getHeight()));
                break;
            case 12:
                boolean zA1U6 = 18m.A1U(view, outline);
                outline.setRoundRect(zA1U6 ? 1 : 0, zA1U6 ? 1 : 0, view.getWidth(), view.getHeight(), view.getResources().getDimensionPixelSize(2132410388));
                break;
            case 13:
                A00(outline, view, 18m.A1U(view, outline) ? 1 : 0);
                break;
            case 14:
                A00(outline, view, 18m.A1U(view, outline) ? 1 : 0);
                break;
            case 15:
                A00(outline, view, 18m.A1U(view, outline) ? 1 : 0);
                break;
            default:
                super.getOutline(view, outline);
                break;
        }
    }
}
