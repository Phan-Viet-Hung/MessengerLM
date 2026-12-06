package X;

import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.publicchats.replies.MessageRepliesBottomSheetFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NKp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6515NKp extends Vuw implements Function0 {
    public final int $t;
    public final long A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6515NKp(Object obj, long j, int i) {
        super(0);
        this.$t = i;
        this.A01 = obj;
        this.A00 = j;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return Integer.valueOf(2Zc.A01(this.A00) - ((2Gk) this.A01).Fzs(2J6.A0K()));
            case TonePalette.NEUTRAL /* 1 */:
                long j = this.A00;
                return Integer.valueOf(((double) (((float) 2Zc.A00(j)) / ((float) 2Zc.A01(j)))) >= 1.5d ? 3 : 2);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment = (MessageRepliesBottomSheetFragment) this.A01;
                FragmentActivity activity = messageRepliesBottomSheetFragment.getActivity();
                if (activity != null) {
                    activity.runOnUiThread(new NAP(messageRepliesBottomSheetFragment, this.A00));
                }
                return Unit.INSTANCE;
            case 3:
                return AbstractC4938Me8.A01((2Gk) this.A01, -15976921, this.A00);
            case 4:
                2Gk r4 = (2Gk) this.A01;
                return Integer.valueOf(((AbstractC1603L6w.A04(r4) / 4) - r4.Fzs(this.A00)) - r4.Fzs(2J6.A0J()));
            case 5:
                2Gk r5 = (2Gk) this.A01;
                return MR9.A00(r5, new C5073MgV(4HX.A0R(1.5d), AbstractC5346Mmq.A0N(r5, MGY.A2P, null)), 1S9.A06(this.A00));
            default:
                return Float.valueOf(Fv3.A00((2Gk) this.A01, this.A00));
        }
    }
}
