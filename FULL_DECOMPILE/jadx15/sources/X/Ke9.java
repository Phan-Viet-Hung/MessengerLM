package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aiagent.messagingconsent.MobiClawE2EESemanticSearchBackendImpl;
import com.facebook.messaging.aibot.threading.chats.MetaAiThreadingChatsBottomSheetFragment;
import com.facebook.messaging.aibot.threading.emptythread.EmptyMetaAiThreadProvider;
import com.facebook.messaging.photobucket.presentation.mediagallery.PhotoBucketMomentsPresenter;
import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Ke9 extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ke9(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A02 = obj;
    }

    public static Object A00(Object obj, Ke9 ke9) {
        ke9.A01 = obj;
        ke9.A00 |= Integer.MIN_VALUE;
        return ke9.A02;
    }

    public final Object invokeSuspend(Object obj) {
        switch (this.$t) {
            case 0:
                return ((MobiClawE2EESemanticSearchBackendImpl) A00(obj, this)).A04(this);
            case TonePalette.NEUTRAL /* 1 */:
                return MetaAiThreadingChatsBottomSheetFragment.A05((MetaAiThreadingChatsBottomSheetFragment) A00(obj, this), this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return ((EmptyMetaAiThreadProvider) A00(obj, this)).A01(this);
            case 3:
                return PhotoBucketMomentsPresenter.A02((PhotoBucketMomentsPresenter) A00(obj, this), this);
            case 4:
                return PhotoBucketMomentsPresenter.A05((PhotoBucketMomentsPresenter) A00(obj, this), this);
            default:
                return QrCodeFragment.A01((QrCodeFragment) A00(obj, this), this);
        }
    }
}
