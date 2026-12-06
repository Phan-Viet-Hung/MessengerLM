package X;

import androidx.fragment.app.FragmentActivity;
import com.facebook.messaging.publicchats.replies.MessageRepliesBottomSheetFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPY extends Vuw implements Function3 {
    public final /* synthetic */ long $requestVersion;
    public final /* synthetic */ MessageRepliesBottomSheetFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPY(MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment, long j) {
        super(3);
        this.this$0 = messageRepliesBottomSheetFragment;
        this.$requestVersion = j;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zA1V = 001.A1V(obj);
        String str = (String) obj3;
        MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment = this.this$0;
        FragmentActivity activity = messageRepliesBottomSheetFragment.getActivity();
        if (activity != null) {
            activity.runOnUiThread(new RunnableC6325NBa(messageRepliesBottomSheetFragment, str, this.$requestVersion, zA1V));
        }
        return Unit.INSTANCE;
    }
}
