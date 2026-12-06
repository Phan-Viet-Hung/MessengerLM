package X;

import android.content.Context;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQ4 implements InterfaceC0805Kpv {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    public KQ4(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.$t = i;
        this.A02 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
        this.A03 = z;
    }

    @Override // X.InterfaceC0805Kpv
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                K59 k59 = (K59) this.A02;
                FbUserSessionImpl fbUserSessionImpl = (FbUserSession) this.A00;
                K59.A02(JHK.A0C, fbUserSessionImpl, k59);
                K1W k1w = (K1W) 19I.A0F(k59.A05);
                if (k1w.A01(fbUserSessionImpl, 0Rv.A00) || k1w.A00) {
                    String str = fbUserSessionImpl.A00;
                    18l.A1M(19I.A0B(k1w.A02), 1Dn.A02(K1W.A03, str), true);
                    K59.A02(JHK.A0D, fbUserSessionImpl, k59);
                }
                RZH rzh = (RZH) this.A01;
                boolean z = this.A03;
                Qum qum = rzh.A00;
                CallerContext callerContext = Qum.A11;
                FbUserSession fbUserSession = qum.A02;
                if (fbUserSession == null) {
                    throw 001.A0P();
                }
                JcF.A00(qum.requireContext(), fbUserSession, JEx.A02, (String) null, z);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                ((JrJ) this.A00).A01.A00((User) this.A02, this.A03);
                return;
            default:
                boolean z2 = this.A03;
                Jov jov = (Jov) this.A02;
                if (z2) {
                    62r r2 = (62r) 19I.A0F(jov.A05);
                    ThreadKey threadKey = (ThreadKey) this.A01;
                    r2.A05(threadKey, 0L);
                    ((62r) 19I.A0F(jov.A05)).A02(threadKey);
                    ((62r) 19I.A0F(jov.A05)).A03(threadKey);
                    FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                    19I.A0H(jov.A0D);
                    if (18k.A1Y(18l.A0M(fbUserSession2), 72341079059800010L)) {
                        ((Jt1) 19I.A0F(jov.A0E)).A01(threadKey, (String) null, 32L, true);
                    }
                    jov.A0I.A01.A1q();
                    return;
                }
                Context context = jov.A00;
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                0qG r6 = (0qG) 19I.A0F(jov.A06);
                Km5 km5 = new Km5(1, fbUserSession3, this.A01, jov);
                HqK hqKA06 = HqK.A06(92);
                boolean zA1T = 18m.A1T(context, r6);
                JV1 jv1 = new JV1();
                jv1.A00 = context;
                jv1.A01 = fbUserSession3;
                jv1.A02 = r6;
                jv1.A05 = zA1T;
                jv1.A04 = km5;
                jv1.A03 = hqKA06;
                jv1.A06 = zA1T;
                jv1.A07 = true;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                jv1.A00();
                return;
        }
    }

    public KQ4(JrJ jrJ, QJ1 qj1, User user, boolean z) {
        this.$t = 1;
        this.A00 = jrJ;
        this.A02 = user;
        this.A03 = z;
        this.A01 = qj1;
    }
}
