package X;

import android.app.Dialog;
import android.view.View;
import android.view.ViewTreeObserver;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.publicchats.replies.MessageRepliesBottomSheetFragment;

/* JADX INFO: renamed from: X.MqE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC5459MqE implements ViewTreeObserver.OnGlobalLayoutListener {
    public final int $t;
    public final Object A00;

    public ViewTreeObserverOnGlobalLayoutListenerC5459MqE(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View viewFindViewById;
        switch (this.$t) {
            case 0:
                MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment = (MessageRepliesBottomSheetFragment) this.A00;
                Dialog dialogA1B = messageRepliesBottomSheetFragment.A1B();
                if (dialogA1B != null && (viewFindViewById = dialogA1B.findViewById(2131428814)) != null) {
                    MessageRepliesBottomSheetFragment.A05(viewFindViewById, messageRepliesBottomSheetFragment);
                    break;
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            default:
                4HW.A1R(this.A00);
                break;
            case 3:
                C4702MaE.A00((C4702MaE) this.A00);
                break;
        }
    }
}
