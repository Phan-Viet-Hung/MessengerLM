package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LiT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2781LiT extends 1NX {
    public FbUserSession A00;
    public 1Rt A01;
    public boolean A02;

    public 1Jx render(2Gk r29) {
        csz.A0q(r29, 0);
        1Rt r3 = this.A01;
        1PS r6 = r29.A0D;
        2Ib r2 = 2IW.A00(r6);
        2JS r15 = 2JS.A04;
        2JR r16 = 2JR.A03;
        20X r7 = 1Rt.A02;
        1Rt r10 = Fv4.A0V(2QL.A0R(Fv6.A0L(r7, 2ZT.A0C(r29, this.A02 ? 0 : 2132410373)), r15), r29, 2132026601);
        ArrayList arrayListA0z = 001.A0z();
        EnumC4248MHx enumC4248MHx = 18k.A1Y(18k.A0X(this.A00, 0), 72341564391564421L) ? EnumC4248MHx.SIZE_32 : EnumC4248MHx.SIZE_24;
        1Rt r18 = Fv7.A0X(r7, (enumC4248MHx.mSizeDp * 3) / 2);
        ArrayList arrayListA0z2 = 001.A0z();
        2KG r8 = 2KB.A04(r6);
        r8.A25(enumC4248MHx == EnumC4248MHx.SIZE_32 ? 2132476387 : 2132476386);
        r8.A23(Fv5.A01(1js.A09, r6));
        Fv7.A1H(r8, arrayListA0z2);
        arrayListA0z.add(new 2IP(r18, (1S9) null, (1S9) null, (2JS) null, r15, r16, (5tT) null, (String) null, arrayListA0z2, false));
        return Fv7.A0c(new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, r16, (5tT) null, (String) null, arrayListA0z, false), r3, r2);
    }
}
