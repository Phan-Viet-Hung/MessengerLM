package X;

import androidx.fragment.app.Fragment;
import com.facebook.messaging.publicchats.replies.MessageRepliesBottomSheetFragment;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: X.N8d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6250N8d implements Runnable {
    public static final String __redex_internal_original_name = "MessageRepliesBottomSheetFragment$refreshUI$1";
    public final /* synthetic */ MessageRepliesBottomSheetFragment A00;

    public RunnableC6250N8d(MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment) {
        this.A00 = messageRepliesBottomSheetFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment = this.A00;
        if (((Fragment) messageRepliesBottomSheetFragment).mView != null) {
            ConcurrentHashMap concurrentHashMap = MessageRepliesBottomSheetFragment.A0O;
            messageRepliesBottomSheetFragment.A24().A12(MessageRepliesBottomSheetFragment.A03(messageRepliesBottomSheetFragment));
        }
    }
}
