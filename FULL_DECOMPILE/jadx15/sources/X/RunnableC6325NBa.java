package X;

import com.facebook.messaging.publicchats.replies.MessageRepliesBottomSheetFragment;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: X.NBa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6325NBa implements Runnable {
    public static final String __redex_internal_original_name = "MessageRepliesBottomSheetFragment$fetchPermissionsAndReplies$1$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ MessageRepliesBottomSheetFragment A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ boolean A03;

    public RunnableC6325NBa(MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment, String str, long j, boolean z) {
        this.A01 = messageRepliesBottomSheetFragment;
        this.A00 = j;
        this.A02 = str;
        this.A03 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        String str;
        MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment = this.A01;
        if (messageRepliesBottomSheetFragment.isAdded()) {
            long j = this.A00;
            ConcurrentHashMap concurrentHashMap = MessageRepliesBottomSheetFragment.A0O;
            synchronized (messageRepliesBottomSheetFragment.A0G) {
                if (messageRepliesBottomSheetFragment.A07) {
                    z = j == messageRepliesBottomSheetFragment.A00;
                }
            }
            if (z) {
                if (messageRepliesBottomSheetFragment.A0M == null && (str = this.A02) != null) {
                    messageRepliesBottomSheetFragment.A0M = str;
                }
                if (this.A03) {
                    MessageRepliesBottomSheetFragment.A0A(messageRepliesBottomSheetFragment, Long.valueOf(j));
                } else {
                    MessageRepliesBottomSheetFragment.A0G(messageRepliesBottomSheetFragment, j, false);
                    messageRepliesBottomSheetFragment.A1P();
                }
            }
        }
    }
}
