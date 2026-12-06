package X;

import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.marketingmessaging.byosthreadbanner.BYOSTopComposerThreadBannerImplementation;
import com.facebook.messaging.communitymessaging.model.CommunityCreationStatus;
import com.facebook.messaging.nativepagereply.orders.threadsettings.model.BusinessInboxPlacedOrder;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Optional;
import java.util.Collections;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.Kkw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0579Kkw extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0579Kkw(Object obj, Object obj2, String str, int i) {
        super(0);
        this.$t = i;
        this.A00 = obj2;
        this.A01 = obj;
        this.A02 = str;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        CommunityCreationStatus communityCreationStatus;
        switch (this.$t) {
            case 0:
                ((78N) this.A00).EQv((View) this.A01, this.A02, 44);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                ((78N) this.A00).EQv((View) this.A01, this.A02, 42);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if ("user_inbox".equals(this.A02)) {
                    FbUserSession fbUserSession = (FbUserSession) this.A00;
                    long jA04 = HqB.A04(1DX.A02(fbUserSession).mUserId);
                    190.A03(246673);
                    long jA05 = HqB.A04(((BusinessInboxPlacedOrder) this.A01).A03);
                    0K2 r2 = HqB.A05(fbUserSession).A5Z(18j.A00(2631));
                    if (r2.isSampled()) {
                        Fv6.A19(r2, jA04);
                        r2.A8Y("order_id", Long.valueOf(jA05));
                        r2.EAs();
                    }
                }
                break;
            case 3:
                BYOSTopComposerThreadBannerImplementation.A00((BYOSTopComposerThreadBannerImplementation) this.A01, (InterfaceC0807Kpx) this.A00, this.A02);
                break;
            case 4:
                AGv aGv = (AGv) this.A00;
                String str = this.A02;
                HqE.A1I(aGv, str);
                fpi fpiVar = (fpi) ((Optional) this.A01).orNull();
                if (fpiVar != null) {
                    fpiVar.AUs(str);
                }
                break;
            case 5:
                String str2 = this.A02;
                if (str2 == null) {
                    return null;
                }
                WYs wYs = (WYs) this.A01;
                2Gk r3 = (2Gk) this.A00;
                1zx r1 = 4HX.A0I();
                int i = 4zs.A00;
                55h r4 = HqC.A0q(r3, 2132025868);
                r4.A00(wYs.A04);
                HqA.A1F(1i4.A5Q, r1, r4);
                r4.A0A = "homebase_list_create_button";
                r4.A06 = new PhD(str2, wYs, 0);
                return Collections.singletonList(new 4sW(r4));
            case 6:
                Iyz iyz = (Iyz) this.A01;
                String str3 = this.A02;
                boolean z = iyz.A0K;
                boolean z2 = true;
                boolean z3 = !iyz.A0J && ((communityCreationStatus = iyz.A02) == CommunityCreationStatus.A04 || communityCreationStatus == CommunityCreationStatus.A03);
                int i2 = 4zs.A00;
                7gN.A00();
                20V r7 = 20V.A03;
                csz.A0n(str3);
                MigColorScheme migColorScheme = iyz.A05;
                csz.A0n(migColorScheme);
                if (iyz.A0A == null || (!z && (!z3 || iyz.A04 == null))) {
                    z2 = false;
                }
                return Collections.singletonList(new J5s(20Y.A0N(2H1.A09(1Rt.A02, 2J6.A0K()), Fv5.A0t()), r7, new C0092KQu(iyz, z, z3), migColorScheme, str3, (CharSequence) null, str3, (String) null, z2));
            default:
                Ivf ivf = (Ivf) this.A01;
                Function3 function3 = ivf.A04;
                if (function3 != null) {
                    Dhg.A1L(this.A02, this.A00, function3, ivf.A00);
                }
                return new 2ac(new C0569Kkm(6));
        }
        return Unit.INSTANCE;
    }
}
