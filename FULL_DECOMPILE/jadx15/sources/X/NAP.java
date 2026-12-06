package X;

import com.facebook.messaging.publicchats.replies.MessageRepliesBottomSheetFragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAP implements Runnable {
    public static final String __redex_internal_original_name = "MessageRepliesBottomSheetFragment$fetchPermissionsAndReplies$2$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ MessageRepliesBottomSheetFragment A01;

    public NAP(MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment, long j) {
        this.A01 = messageRepliesBottomSheetFragment;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment = this.A01;
        if (messageRepliesBottomSheetFragment.isAdded() && MessageRepliesBottomSheetFragment.A0G(messageRepliesBottomSheetFragment, this.A00, true)) {
            MessageRepliesBottomSheetFragment.A09(messageRepliesBottomSheetFragment);
        }
    }
}
