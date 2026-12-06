package X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LhF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2705LhF extends 1NX {
    public 1Rt A00;
    public C1738LCj A01;

    public 1Jx render(2Gk r65) {
        csz.A0q(r65, 0);
        r65.A09(-1929585712, 0);
        try {
            C1738LCj c1738LCj = this.A01;
            MP0 mp0 = (MP0) 4a9.A01(r65, c1738LCj.A0F);
            r65.A07();
            r65.A09(-1929585711, 0);
            L9P l9pA00 = AbstractC4943MeD.A00(r65);
            2JS r57 = 2JS.A04;
            2JR r59 = 2JR.A03;
            1Rt r15 = this.A00;
            ArrayList arrayListA0z = 001.A0z();
            C3939M5e c3939M5e = new C3939M5e(mp0.A01, false);
            ImageAspectRatio imageAspectRatio = mp0.A00;
            NIY niyA13 = AbstractC1600L6t.A13(c1738LCj, 67);
            20X r9 = 1Rt.A02;
            1Rt r10 = 2H1.A0L(Fv5.A0T(r9, 100.0f), Fv5.A0t());
            MB3 mb3 = MB3.META_AI_APP_UPSELL;
            csz.A0f(imageAspectRatio);
            C3055Lmt c3055Lmt = new C3055Lmt();
            c3055Lmt.A01 = null;
            c3055Lmt.A02 = c3939M5e;
            c3055Lmt.A03 = imageAspectRatio;
            c3055Lmt.A05 = niyA13;
            c3055Lmt.A06 = false;
            c3055Lmt.A04 = mb3;
            c3055Lmt.A00 = r10;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3055Lmt);
            long jA0G = 2J6.A0G();
            1Rt r53 = AbstractC1604L6x.A0H(Fv6.A0a(r9, 1S9.A06(jA0G), jA0G));
            ArrayList arrayListA0z2 = 001.A0z();
            String str = mp0.A02;
            MGY mgy = MGY.A07;
            1Rt r18 = Fv5.A0Q(r9, 100.0f);
            7HS r39 = 7HS.A1o;
            MGW mgw = MGW.A2C;
            String strA0I = 2ZT.A0I(r65, 2132029444);
            Integer numA0M = AbstractC5346Mmq.A0M(r65);
            Integer num = mp0.A03 ? 0Rv.A00 : 0Rv.A0u;
            C6570NMs c6570NMsA00 = C6570NMs.A00(l9pA00, this, 40);
            MGY mgy2 = MGY.A3Y;
            MGY mgy3 = MGY.A3Z;
            MGT mgt = MGT.A0m;
            MGX mgx = MGX.A2N;
            arrayListA0z2.add(new C3490Ltu(null, r18, l9pA00, null, mgy, null, null, null, MGT.A0l, MGW.A2D, C6050Mzy.A0G, C6050Mzy.A0H, new C4036M9h(r39, mgy2, mgy3, mgt, MGU.A1D, mgw, MGW.A2B, mgx, mgx, num, numA0M, strA0I, c6570NMsA00, true), null, str, "", null, null, C6556NMe.A02(this, 102), null, 1, true));
            arrayListA0z.add(new 2JV(r53, (1S9) null, (1S9) null, (1S9) null, r57, r57, r59, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, r57, r59, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r65.A07();
            throw th;
        }
    }
}
