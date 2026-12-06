package X;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.net.Uri;
import android.view.animation.AccelerateDecelerateInterpolator;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NL4 extends Vuw implements Function0 {
    public final int $t;
    public final float A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NL4(Object obj, Object obj2, Object obj3, float f, int i) {
        super(0);
        this.$t = i;
        this.A03 = obj3;
        this.A02 = obj2;
        this.A01 = obj;
        this.A00 = f;
    }

    public final Object invoke() {
        Function0 function0A03;
        switch (this.$t) {
            case 0:
                AbstractC1831LGx abstractC1831LGx = (AbstractC1831LGx) this.A03;
                9BM r3 = 1Oi.A01(((LH3) abstractC1831LGx).A02);
                AbstractC5347Mmr.A0V((C4439MPo) this.A02, (1js) this.A01, abstractC1831LGx, r3, 2J8.A02);
                r3.A02(this.A00);
                return r3.A01();
            case TonePalette.NEUTRAL /* 1 */:
                1PX r5 = (1PX) this.A02;
                float f = this.A00;
                Fv4.A1G(r5, f);
                FyB fyBA03 = B3Y.A00.A03(B3Y.A01(new AccelerateDecelerateInterpolator(), r5, f + 6.0f, 250L), 250L);
                fyBA03.start();
                GXd gXd = (GXd) this.A03;
                String id = gXd.A03.getId();
                if (id != null) {
                    K2y k2y = (K2y) ANS.A0j(this.A01);
                    FbUserSessionImpl fbUserSessionImpl = gXd.A00;
                    MessengerStoryViewerLoggerData messengerStoryViewerLoggerData = new MessengerStoryViewerLoggerData(gXd.A02, 18l.A0Z(id), (Long) null, (Long) null, Long.parseLong(fbUserSessionImpl.A02), false);
                    K2y.A01(k2y);
                    Nl3.A00((2lG) null, 2bL.A06, 2bM.A09, 2bQ.A04, (Nqj) null, fbUserSessionImpl, messengerStoryViewerLoggerData);
                }
                function0A03 = C1629L7w.A03(fyBA03, 145);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C4662MYk c4662MYk = (C4662MYk) this.A02;
                int i = c4662MYk.A00 + 1;
                c4662MYk.A00 = i;
                LAI lai = c4662MYk.A02;
                AnimatorSet[] animatorSetArr = c4662MYk.A03;
                ValueAnimator[] valueAnimatorArr = c4662MYk.A04;
                c4662MYk.A01.post(new NCA(c4662MYk, (C2864Ljo) this.A03, lai, (List) this.A01, animatorSetArr, valueAnimatorArr, this.A00, i));
                function0A03 = L7B.A06(53);
                break;
            default:
                2Gk r4 = (2Gk) this.A02;
                Uri uri = (Uri) this.A01;
                float f2 = this.A00;
                2Qp r0 = GbQ.A08;
                if (uri == null) {
                    return null;
                }
                float f3 = f2 * 12.0f;
                2Qp r2 = Fv3.A0J(new 2Qr(GbQ.A08), 8f6.A01(f3, f3, 0.0f, 0.0f));
                8f2 r1 = Fv4.A0D(uri, r4.A0D);
                r1.A28(GbQ.A06);
                r1.A26(r2);
                r1.A23(2.0f);
                r1.A0B();
                return r1.A00;
        }
        return Fv3.A0K(function0A03);
    }
}
