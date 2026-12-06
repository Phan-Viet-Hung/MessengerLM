package X;

import androidx.lifecycle.MutableLiveData;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kl0 extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kl0(int i, int i2, Object obj, Object obj2, Object obj3) {
        super(0);
        this.$t = i2;
        this.A02 = obj2;
        this.A00 = i;
        this.A03 = obj3;
        this.A01 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        K5y k5y;
        int i;
        Boolean bool;
        Long l;
        boolean z;
        2OD r0;
        switch (this.$t) {
            case 0:
                3Oq r5 = (3Oq) this.A03;
                if (r5.A04 == this.A01) {
                    int i2 = this.A00;
                    5Sd r3 = (5Sd) this.A02;
                    if (i2 < 0) {
                        i2 = 0;
                    }
                    if (r5.A06 != i2) {
                        r5.A06 = i2;
                        r5.A0F(i2 > 0 ? new 1vG("RED_WITH_TEXT", i2, 0Rv.A0Y) : 1vG.A03);
                        r3.FCN();
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            default:
                ((7Yi) this.A02).A04(this.A00);
                Fv6.A0E(((Jph) this.A03).A00).A00((MutableLiveData) this.A01, JDi.A03);
                break;
            case 3:
                K4q.A03((K4q) this.A03, (CommunityMessagingInviteLinkData) this.A02, (Function0) this.A01, this.A00);
                break;
            case 4:
                HqA.A1M(this.A02);
                K0u.A01((IpV) this.A01, (K0u) this.A03, this.A00);
                break;
            case 5:
                k5y = (K5y) this.A03;
                i = this.A00;
                bool = (Boolean) this.A02;
                l = (Long) this.A01;
                z = true;
                r0 = K5y.A01(k5y);
                K5y.A06(k5y, new KY9(k5y, bool, l, i, z), r0);
                break;
            case 6:
                k5y = (K5y) this.A03;
                i = this.A00;
                bool = (Boolean) this.A02;
                l = (Long) this.A01;
                z = false;
                r0 = K5y.A02(k5y);
                K5y.A06(k5y, new KY9(k5y, bool, l, i, z), r0);
                break;
            case 7:
                if (HtR.A02((HtR) this.A03, this.A02, this.A00)) {
                    4HW.A1R(this.A01);
                }
                break;
            case 8:
                JEW jew = (JEW) this.A02;
                if (jew == JEW.A04) {
                    ((HtJ) this.A03).A0y = false;
                }
                HtJ htJ = (HtJ) this.A03;
                htJ.A0f = jew;
                HtP htP = htJ.A0S;
                int i3 = this.A00;
                List list = (List) this.A01;
                csz.A0o(list);
                HtP.A02(htP, JDs.A02, (List) null, list, i3);
                break;
            case 9:
                JEW jew2 = (JEW) this.A02;
                if (jew2 == JEW.A04) {
                    ((HtJ) this.A03).A10 = false;
                }
                HtJ htJ2 = (HtJ) this.A03;
                if (jew2 == JEW.A02) {
                    jew2 = null;
                }
                htJ2.A0g = jew2;
                HtP htP2 = htJ2.A0S;
                int i4 = this.A00;
                List list2 = (List) this.A01;
                csz.A0o(list2);
                HtP.A02(htP2, JDs.A03, list2, (List) null, i4);
                break;
            case 10:
                HtJ htJ3 = (HtJ) this.A03;
                htJ3.A0a = true;
                htJ3.A0n = (List) this.A02;
                htJ3.A0x = true;
                htJ3.A0o = (List) this.A01;
                HtJ.A00(htJ3.A04, htJ3, 0Rv.A0N, Integer.valueOf(this.A00));
                break;
        }
        return Unit.INSTANCE;
    }
}
