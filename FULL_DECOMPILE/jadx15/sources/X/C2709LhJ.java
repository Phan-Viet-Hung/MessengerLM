package X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LhJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2709LhJ extends 1NX {
    public 1Rt A00;
    public C1736LCh A01;

    public 1Jx render(2Gk r67) {
        csz.A0q(r67, 0);
        r67.A09(1327426158, 0);
        try {
            C1736LCh c1736LCh = this.A01;
            C4442MPr c4442MPr = (C4442MPr) 4a9.A01(r67, c1736LCh.A0K);
            r67.A07();
            r67.A09(1327426159, 0);
            L9P l9pA00 = AbstractC4943MeD.A00(r67);
            r67.A09(1327426160, 0);
            ex6 ex6VarA01 = AbstractC4917Mdm.A01(r67, "android.permission.WRITE_EXTERNAL_STORAGE", null);
            r67.A07();
            2JS r58 = 2JS.A04;
            2JR r60 = 2JR.A03;
            1Rt r0 = this.A00;
            ArrayList arrayListA0z = 001.A0z();
            String str = c4442MPr.A03;
            String str2 = c4442MPr.A02;
            ImageAspectRatio imageAspectRatio = c4442MPr.A00;
            List list = c4442MPr.A04;
            boolean z = c4442MPr.A06;
            NKM nkm = new NKM(c1736LCh, 19);
            NIU niuA14 = AbstractC1600L6t.A14(c1736LCh, 95);
            NKM nkm2 = new NKM(c1736LCh, 20);
            NIU niuA15 = AbstractC1600L6t.A14(c1736LCh, 96);
            C6646NPr c6646NPr = new C6646NPr(1, r67, ex6VarA01, this);
            20X r5 = 1Rt.A02;
            18n.A1B(str, str2, imageAspectRatio, list);
            C3138LoE c3138LoE = new C3138LoE();
            c3138LoE.A03 = str;
            c3138LoE.A02 = str2;
            c3138LoE.A01 = imageAspectRatio;
            c3138LoE.A04 = list;
            c3138LoE.A07 = nkm;
            c3138LoE.A09 = c6646NPr;
            c3138LoE.A0A = z;
            c3138LoE.A06 = niuA14;
            c3138LoE.A08 = nkm2;
            c3138LoE.A05 = niuA15;
            c3138LoE.A00 = r5;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3138LoE);
            1Rt r9 = AbstractC1604L6x.A0H(2H1.A08(r5, 100.0f));
            long jA0G = 2J6.A0G();
            1Rt r54 = Fv6.A0a(r9, 1S9.A06(jA0G), jA0G);
            ArrayList arrayListA0z2 = 001.A0z();
            String str3 = c4442MPr.A01;
            MGY mgy = MGY.A07;
            T1F t1f = T1F.A05;
            NIU niuA16 = AbstractC1600L6t.A14(c1736LCh, 97);
            1Rt r21 = C6607NOe.A00(Fv6.A0L(Fv5.A0Q(r5, 100.0f), jA0G));
            7HS r40 = 7HS.A1o;
            MGW mgw = MGW.A2C;
            String strA0I = 2ZT.A0I(r67, 2132029444);
            Integer numA0M = AbstractC5346Mmq.A0M(r67);
            Integer num = c4442MPr.A05 ? 0Rv.A00 : 0Rv.A0u;
            C6570NMs c6570NMsA00 = C6570NMs.A00(l9pA00, this, 61);
            MGY mgy2 = MGY.A3Y;
            MGY mgy3 = MGY.A3Z;
            MGT mgt = MGT.A0m;
            MGX mgx = MGX.A2N;
            arrayListA0z2.add(new C3490Ltu(null, r21, l9pA00, t1f, mgy, null, null, null, MGT.A0l, MGW.A2D, C6050Mzy.A0G, C6050Mzy.A0H, new C4036M9h(r40, mgy2, mgy3, mgt, MGU.A1D, mgw, MGW.A2B, mgx, mgx, num, numA0M, strA0I, c6570NMsA00, true), null, str3, "", null, null, niuA16, null, 3, true));
            arrayListA0z.add(new 2JV(r54, (1S9) null, (1S9) null, (1S9) null, r58, r58, r60, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r0, (1S9) null, (1S9) null, (2JS) null, r58, r60, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r67.A07();
            throw th;
        }
    }
}
