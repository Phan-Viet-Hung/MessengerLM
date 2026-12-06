package X;

import android.widget.Button;
import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.homebase.threadsettings.HomebasePauseDurationDialogFragment;
import com.facebook.messaging.homebase.threadsettings.dailysummarypausesurface.HomebaseDailySummaryPauseDurationDialogFragment;
import com.facebook.messaging.montage.composer.CanvasOverlayCropViewFragment;
import com.facebook.messaging.montage.composer.crop.AspectRatioOptionsDialog;
import com.facebook.messaging.montage.composer.crop.CanvasOverlayCropOverlayView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRH implements InterfaceC0700KoD {
    public final int $t;
    public final Object A00;

    public KRH(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    @Override // X.InterfaceC0700KoD
    public final void Ek8(int i, boolean z) throws 0S4 {
        boolean z2;
        switch (this.$t) {
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                HomebasePauseDurationDialogFragment homebasePauseDurationDialogFragment = (HomebasePauseDurationDialogFragment) this.A00;
                homebasePauseDurationDialogFragment.A00 = i;
                HomebasePauseDurationDialogFragment.A03(homebasePauseDurationDialogFragment.A1B(), homebasePauseDurationDialogFragment);
                return;
            case 3:
                HomebaseDailySummaryPauseDurationDialogFragment homebaseDailySummaryPauseDurationDialogFragment = (HomebaseDailySummaryPauseDurationDialogFragment) this.A00;
                homebaseDailySummaryPauseDurationDialogFragment.A00 = i;
                HomebaseDailySummaryPauseDurationDialogFragment.A03(homebaseDailySummaryPauseDurationDialogFragment.A1B(), homebaseDailySummaryPauseDurationDialogFragment);
                return;
            case 4:
                UeC ueC = new UeC(U6P.values()[i]);
                AspectRatioOptionsDialog aspectRatioOptionsDialog = (AspectRatioOptionsDialog) this.A00;
                UZ9 uz9 = aspectRatioOptionsDialog.A00;
                if (uz9 != null) {
                    CanvasOverlayCropViewFragment canvasOverlayCropViewFragment = uz9.A00;
                    CallerContext callerContext = CanvasOverlayCropViewFragment.A0I;
                    CanvasOverlayCropOverlayView canvasOverlayCropOverlayView = canvasOverlayCropViewFragment.A0C;
                    if (canvasOverlayCropOverlayView == null) {
                        csz.A0x("targetImageOverlay");
                        throw 0S4.createAndThrow();
                    }
                    canvasOverlayCropOverlayView.A08(ueC);
                }
                aspectRatioOptionsDialog.A1P();
                return;
            case 5:
                JoA joA = (JoA) this.A00;
                joA.A00 = i;
                Vw9 vw9 = joA.A03;
                csz.A0t(vw9, AbstractC1599L6s.A00(53));
                Button button = vw9.A00.A0H;
                if (button != null) {
                    int i2 = joA.A00;
                    if (i2 >= 0) {
                        z2 = i2 < JoA.A08;
                    }
                    button.setEnabled(z2);
                    return;
                }
                return;
            default:
                ((2D0) this.A00).element = i;
                return;
        }
    }
}
