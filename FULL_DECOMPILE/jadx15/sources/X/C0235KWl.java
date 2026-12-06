package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: renamed from: X.KWl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0235KWl implements 2r7 {
    public FbUserSession A00;
    public ThreadKey A01;
    public Jlx A02;
    public MigColorScheme A03;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public /* bridge */ /* synthetic */ 1Jx FVy(1PS r16, Object obj, Object obj2) throws 0Up {
        U60 u60;
        int iBW3;
        IsP isP = (IsP) obj;
        boolean zA1Q = 18m.A1Q(r16, isP);
        190.A03(115677);
        K5Z k5zA00 = Jxi.A00(this.A00, this.A01);
        HBu hBuA0U = HqA.A0U();
        hBuA0U.A00 = 0L;
        hBuA0U.A03(this.A03);
        String str = isP.A06;
        hBuA0U.A05(str);
        Integer num = isP.A03;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            u60 = U60.A03;
        } else {
            if (iIntValue != zA1Q) {
                throw 18k.A1A();
            }
            u60 = U60.A02;
        }
        hBuA0U.A06 = u60;
        boolean z = isP.A09;
        String str2 = isP.A05;
        hBuA0U.A02 = (ACo) (z ? 8zy.A00(str2) : 94Q.A00(str2));
        boolean z2 = isP.A08;
        hBuA0U.A0B = z2;
        if (str2 == null) {
            str2 = "";
        }
        hBuA0U.A08 = 0SF.A0o(str, " ", str2);
        hBuA0U.A0C = !z2;
        KQ7 kq7 = new KQ7(16, r16, k5zA00, this, isP);
        if (!z2) {
            kq7 = null;
        }
        hBuA0U.A04 = kq7;
        9RQ r1 = isP.A01;
        99p r2 = null;
        if (r1 instanceof 9RQ) {
            1i4 r7 = r1.A00;
            1zx r6 = 4HX.A0I();
            if (z2) {
                Integer num2 = 0Rv.A01;
                MigColorScheme migColorScheme = this.A03;
                iBW3 = num == num2 ? migColorScheme.BW3() : migColorScheme.ChD();
            } else {
                iBW3 = this.A03.BX7();
            }
            r2 = 99p.A03(r6.A0B(r7, iBW3), (String) null, iBW3, 0, 2);
        }
        hBuA0U.A03 = r2;
        AF4 af4A01 = hBuA0U.A01();
        20X r3 = 1Rt.A02;
        return HqA.A0O(r3.A00(2QR.A04(r3, new C0600Klr(21, k5zA00, this, r16, isP))), af4A01);
    }
}
