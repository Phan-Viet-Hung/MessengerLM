package X;

import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.status.viewer.FriendStatusViewerDelegate;
import com.facebook.presence.status.viewer.StatusViewerBottomSheetFragment;

/* JADX INFO: renamed from: X.Mq3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnLayoutChangeListenerC5448Mq3 implements View.OnLayoutChangeListener {
    public final int $t;
    public final Object A00;

    public ViewOnLayoutChangeListenerC5448Mq3(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        switch (this.$t) {
            case 0:
                Mm4 mm4 = (Mm4) this.A00;
                csz.A0p(view);
                Mm4.A03(view, mm4);
                break;
            case TonePalette.NEUTRAL /* 1 */:
            case 3:
            default:
                4HW.A1R(this.A00);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                L9j.A09((L9j) this.A00);
                break;
            case 4:
                view.removeOnLayoutChangeListener(this);
                StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = ((FriendStatusViewerDelegate) this.A00).A0L;
                if (statusViewerBottomSheetFragment != null && statusViewerBottomSheetFragment.A1s().A0G != 3) {
                    statusViewerBottomSheetFragment.A1s().A0B(3);
                    break;
                }
                break;
            case 5:
                C5422Mpd c5422Mpd = (C5422Mpd) this.A00;
                c5422Mpd.A02.removeOnLayoutChangeListener(this);
                C5422Mpd.A00(c5422Mpd);
                break;
            case 6:
                csz.A0n(view);
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    view.removeOnLayoutChangeListener(this);
                    Dhg.A1N(Integer.valueOf(view.getWidth()), (fum) this.A00, view.getHeight());
                    break;
                }
                break;
        }
    }
}
