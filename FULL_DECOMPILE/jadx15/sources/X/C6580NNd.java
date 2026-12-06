package X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.msys.thread.reactions.reactors.fragment.MessageReactorsFragment;
import com.facebook.messaging.msys.thread.reactions.reactors.fragment.MessageReactorsParams;
import com.google.common.collect.ImmutableList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NNd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6580NNd extends Vuw implements Function1 {
    public final /* synthetic */ int $emojiCircleSizePx;
    public final /* synthetic */ int $emojiHorizontalPaddingPx;
    public final /* synthetic */ InterfaceC6656NQb $host;
    public final /* synthetic */ int $listItemVerticalPaddingPx;
    public final /* synthetic */ LEH $onScrollListener;
    public final /* synthetic */ int $reactorNameTextSizePx;
    public final /* synthetic */ Typeface $reactorNameTypeface;
    public final /* synthetic */ LFL this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6580NNd(Typeface typeface, InterfaceC6656NQb interfaceC6656NQb, LFL lfl, LEH leh, int i, int i2, int i3, int i4) {
        super(1);
        this.this$0 = lfl;
        this.$host = interfaceC6656NQb;
        this.$emojiCircleSizePx = i;
        this.$emojiHorizontalPaddingPx = i2;
        this.$listItemVerticalPaddingPx = i3;
        this.$reactorNameTextSizePx = i4;
        this.$reactorNameTypeface = typeface;
        this.$onScrollListener = leh;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        1Jx c3134LoA;
        5Sy r14 = (5Sy) obj;
        csz.A0n(r14);
        LithoView lithoView = this.this$0.A01;
        if (lithoView != null) {
            if (this.$host.A0B == null) {
                csz.A0x("messageReactorsReactionsListItemCreator");
                throw 0S4.createAndThrow();
            }
            ImmutableList immutableListA00 = C5209Mjl.A00(r14);
            if (immutableListA00.isEmpty()) {
                c3134LoA = new C3197LpB();
            } else {
                MessageReactorsFragment messageReactorsFragment = this.$host;
                FbUserSession fbUserSession = messageReactorsFragment.A02;
                if (fbUserSession == null) {
                    csz.A0x("fbUserSessionField");
                    throw 0S4.createAndThrow();
                }
                NTT ntt = (NTT) messageReactorsFragment.A0Q.getValue();
                int i = this.$emojiCircleSizePx;
                int i2 = this.$emojiHorizontalPaddingPx;
                int i3 = this.$listItemVerticalPaddingPx;
                int i4 = this.$reactorNameTextSizePx;
                Typeface typeface = this.$reactorNameTypeface;
                LEH leh = this.$onScrollListener;
                MessageReactorsFragment messageReactorsFragment2 = this.$host;
                NTU ntu = messageReactorsFragment2.A0O;
                MessageReactorsParams messageReactorsParams = messageReactorsFragment2.A07;
                if (messageReactorsParams == null) {
                    csz.A0x("reactorsParams");
                    throw 0S4.createAndThrow();
                }
                boolean z = messageReactorsParams.A0A;
                csz.A0o(ntt);
                c3134LoA = new C3134LoA();
                c3134LoA.A06 = fbUserSession;
                c3134LoA.A07 = ntt;
                c3134LoA.A09 = immutableListA00;
                c3134LoA.A00 = i;
                c3134LoA.A01 = i2;
                c3134LoA.A02 = i3;
                c3134LoA.A03 = i4;
                c3134LoA.A04 = typeface;
                c3134LoA.A05 = leh;
                c3134LoA.A08 = ntu;
                c3134LoA.A0A = z;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            lithoView.A12(c3134LoA);
        }
        return Unit.INSTANCE;
    }
}
