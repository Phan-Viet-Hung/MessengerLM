package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lkr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2929Lkr extends 1NX {
    public FbUserSession A00;
    public C4631MXf A01;
    public C5023MfX A02;
    public Lc7 A03;
    public MigColorScheme A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r11) throws 0Up {
        1Jx c2996Llw;
        Lc7 lc7 = this.A03;
        int iIntValue = lc7.A04.intValue();
        if (iIntValue == 0) {
            FbUserSession fbUserSession = this.A00;
            MigColorScheme migColorScheme = this.A04;
            C4631MXf c4631MXf = this.A01;
            C5023MfX c5023MfX = this.A02;
            C4972Meg c4972Meg = AbstractC5009MfI.A02;
            Fv6.A17(0, fbUserSession, migColorScheme, c4631MXf);
            csz.A0h(c5023MfX);
            c2996Llw = new C2996Llw();
            c2996Llw.A00 = fbUserSession;
            c2996Llw.A05 = migColorScheme;
            c2996Llw.A04 = lc7;
            c2996Llw.A01 = c4631MXf;
            c2996Llw.A03 = c5023MfX;
            c2996Llw.A02 = c4972Meg;
        } else {
            if (iIntValue != 1) {
                throw 18k.A1A();
            }
            FbUserSession fbUserSession2 = this.A00;
            MigColorScheme migColorScheme2 = this.A04;
            C4631MXf c4631MXf2 = this.A01;
            C5023MfX c5023MfX2 = this.A02;
            C4972Meg c4972Meg2 = AbstractC5009MfI.A02;
            C4973Meh c4973Meh = AbstractC5012MfL.A02;
            C4974Mei c4974Mei = AbstractC5012MfL.A03;
            4HX.A0z(0, 1, fbUserSession2, migColorScheme2, c4631MXf2);
            csz.A0h(c5023MfX2);
            c2996Llw = new C3078LnG();
            c2996Llw.A00 = fbUserSession2;
            c2996Llw.A07 = migColorScheme2;
            c2996Llw.A06 = lc7;
            c2996Llw.A01 = c4631MXf2;
            c2996Llw.A05 = c5023MfX2;
            c2996Llw.A02 = c4972Meg2;
            c2996Llw.A03 = c4973Meh;
            c2996Llw.A04 = c4974Mei;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2996Llw;
    }
}
