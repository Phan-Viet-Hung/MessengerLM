package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ll1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2939Ll1 extends 1NX {
    public U9U A00;
    public FbUserSession A01;
    public List A02;
    public boolean A03;
    public boolean A04;

    public 1Jx render(2Gk r21) {
        int i;
        20X r7 = Fv3.A0S(r21, 0);
        1Rt r10 = 2H1.A0U(r7, 4HX.A0S(r21, 2132410395));
        ArrayList arrayListA0z = 001.A0z();
        if (this.A04) {
            U9U u9u = this.A00;
            boolean z = this.A03;
            if (u9u != null) {
                switch (u9u.ordinal()) {
                    case TonePalette.NEUTRAL /* 1 */:
                    case 3:
                        i = 2132018994;
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                        i = 2132018991;
                        break;
                    case 5:
                        i = 2132019009;
                        break;
                    case 6:
                    case 8:
                    case 9:
                        i = 2132019039;
                        if (!z) {
                            i = 2132034006;
                        }
                        break;
                    case 7:
                        i = 2132019010;
                        break;
                }
                2RU r2 = 1Rq.A04(r21.A0D, 2132870116);
                r2.A1B(2132410395);
                r2.A2E(i);
                int i2 = -1;
                switch (u9u.ordinal()) {
                    case TonePalette.NEUTRAL /* 1 */:
                    case 3:
                        i2 = 2132345444;
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                        i2 = 2132345430;
                        break;
                    case 5:
                        i2 = 2132345398;
                        break;
                    case 6:
                    case 8:
                    case 9:
                        i2 = 2132345570;
                        break;
                    case 7:
                        i2 = 2132345276;
                        break;
                }
                r2.A2D(i2);
                Fv3.A1S(r2, arrayListA0z);
            }
        }
        List list = this.A02;
        if (list != null && !list.isEmpty()) {
            FbUserSession fbUserSession = this.A01;
            1Rt r3 = 2H1.A0S(r7, Fv5.A0t());
            csz.A0q(fbUserSession, 0);
            C3358Lrm c3358Lrm = new C3358Lrm();
            c3358Lrm.A00 = fbUserSession;
            c3358Lrm.A02 = list;
            c3358Lrm.A04 = false;
            c3358Lrm.A03 = true;
            c3358Lrm.A01 = r3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3358Lrm);
        }
        return new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
