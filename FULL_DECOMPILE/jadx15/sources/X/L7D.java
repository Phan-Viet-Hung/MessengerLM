package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.reactions.model.Reaction;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7D extends 579 {
    public final float A00;
    public final FbUserSession A01;
    public final Reaction A02;
    public final 1Rt A03;

    public L7D(FbUserSession fbUserSession, 1Rt r2, Reaction reaction, float f) {
        csz.A0n(fbUserSession);
        csz.A0g(r2);
        this.A01 = fbUserSession;
        this.A02 = reaction;
        this.A00 = f;
        this.A03 = r2;
    }

    public 2L5 A08(2Ks r7) {
        csz.A0q(r7, 0);
        return AbstractC1600L6t.A0Q(this.A03, new 1RY(9221401712017801216L, 9221401712017801216L), AbstractC1602L6v.A0o(r7, AbstractC1602L6v.A0p(C5881Mx4.A00, null, false), new Fvt(r7, this, 154)));
    }
}
