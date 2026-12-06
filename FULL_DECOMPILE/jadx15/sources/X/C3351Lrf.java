package X;

import android.widget.ImageView;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lrf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3351Lrf extends 1NX {
    public 1Rt A00;
    public C5317MmK A01;
    public Function1 A02;
    public fum A03;
    public boolean A04;

    /* JADX WARN: Code duplicated, block: B:41:0x00de  */
    /* JADX WARN: Code duplicated, block: B:54:0x0140  */
    private final 1Jx A03(65P r42, NSE nse) {
        boolean z;
        boolean z2;
        long jA08 = AbstractC5346Mmq.A08(r42, MGW.A0B);
        long jA09 = AbstractC5346Mmq.A08(r42, MGW.A0A);
        long jA0B = 2J6.A0B();
        MGY mgy = MGY.A3d;
        MGY mgy2 = MGY.A3e;
        if (!this.A04) {
            C5317MmK c5317MmK = this.A01;
            if (c5317MmK.A0K && (c5317MmK.A01 instanceof N2F) && (c5317MmK.A0G || c5317MmK.A0E || c5317MmK.A0H || c5317MmK.A0B || c5317MmK.A0F)) {
                20X r1 = 1Rt.A02;
                1Rt r29 = 2QL.A06(Fv7.A0W(r1));
                ArrayList arrayListA0z = 001.A0z();
                1Rt r8 = 2QL.A06(r1);
                long jA0E = 2J6.A0E();
                String str = null;
                1Rt r17 = 2QL.A0J(r8, 1S9.A06(jA0E), 1S9.A06(jA0E));
                ArrayList arrayListA0z2 = 001.A0z();
                C5317MmK c5317MmK2 = this.A01;
                if (c5317MmK2.A0G && !this.A04 && (c5317MmK2.A01 instanceof N2F)) {
                    arrayListA0z2.add(new C3572LvF(Fv5.A0W(r1, jA08), AbstractC1604L6x.A0J(r1, jA0B), 7HS.A22, mgy2, mgy, str, str, C6613NOk.A04(this, 72), 3808, false));
                }
                C5317MmK c5317MmK3 = this.A01;
                if (c5317MmK3.A0E && !this.A04 && (c5317MmK3.A01 instanceof N2F)) {
                    arrayListA0z2.add(new C3572LvF(Fv5.A0W(r1, jA08), AbstractC1604L6x.A0J(r1, jA0B), 7HS.A1l, mgy2, mgy, str, str, C6613NOk.A04(this, 73), 3808, false));
                }
                C5317MmK c5317MmK4 = this.A01;
                ImagineGeneratedMedia imagineGeneratedMedia = c5317MmK4.A03;
                MCF mcf = imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : null;
                MCF mcf2 = MCF.IMAGE;
                if (mcf != mcf2) {
                    z = (imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : null) == MCF.FLASH_IMAGE;
                }
                if (c5317MmK4.A0F && z && !c5317MmK4.A0E) {
                    arrayListA0z2.add(new C3572LvF(Fv5.A0W(r1, jA09), Fv5.A0W(r1, jA0B), 7HS.A1n, mgy2, mgy, str, str, C6613NOk.A04(this, 74), 3808, false));
                }
                1Rt r18 = Fv8.A0T(AbstractC1601L6u.A0X(r1, new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), arrayListA0z), jA0E);
                ArrayList arrayListA0z3 = 001.A0z();
                C5317MmK c5317MmK5 = this.A01;
                ImagineGeneratedMedia imagineGeneratedMedia2 = c5317MmK5.A03;
                MCF mcf3 = null;
                if (imagineGeneratedMedia2 == null || (mcf3 = imagineGeneratedMedia2.A00) != mcf2) {
                    z2 = mcf3 == MCF.FLASH_IMAGE;
                }
                if (c5317MmK5.A0B && z2) {
                    arrayListA0z3.add(new C3572LvF(Fv5.A0W(r1, jA09), AbstractC1604L6x.A0J(r1, jA0B), 7HS.A0j, mgy2, mgy, str, str, C6613NOk.A04(this, 75), 3680, true));
                }
                arrayListA0z3.add(new C3572LvF(Fv5.A0W(r1, jA09), Fv5.A0W(r1, jA0B), 7HS.A1x, mgy2, mgy, str, "meta_ai_report_button", L89.A00(nse, this, r42, 81), 1632, this.A01.A0H));
                arrayListA0z.add(new 2JV(r18, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                return new 2JV(r29, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
        }
        return AbstractC1600L6t.A0P();
    }

    public 1Jx render(2Gk r51) {
        String str;
        String str2;
        csz.A0q(r51, 0);
        C5317MmK c5317MmK = this.A01;
        ImagineGeneratedMedia imagineGeneratedMedia = c5317MmK.A03;
        if (imagineGeneratedMedia != null) {
            str = imagineGeneratedMedia.A0G;
            str2 = imagineGeneratedMedia.A08;
        } else {
            str = null;
            str2 = null;
        }
        r51.A09(-168865423, 0);
        try {
            ex6 ex6VarA01 = AbstractC4917Mdm.A01(r51, "android.permission.WRITE_EXTERNAL_STORAGE", null);
            r51.A07();
            r51.A09(-168865422, 0);
            long jA07 = AbstractC1604L6x.A07(r51, C6558NMg.A02(r51, 19), new Object[0]);
            r51.A09(-168865421, 0);
            float f = c5317MmK.A00;
            int iA03 = Fv8.A03(r51, C6558NMg.A02(r51, 18), new Object[]{Float.valueOf(f)});
            20X r4 = 1Rt.A02;
            1Rt r18 = 2H1.A0B(r4, Fv5.A06(iA03));
            1Rt r40 = AbstractC1601L6u.A0V(2H1.A0N(r4, Fv5.A0o()), this.A00, r18);
            2JS r44 = 2JS.A04;
            2JR r45 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            int iOrdinal = (imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : MCF.IMAGE).ordinal();
            if (iOrdinal == 1 || iOrdinal == 2) {
                Fqo fqoA04 = str != null ? 8f3.A04(str, (java.util.Map) null) : null;
                ArrayList arrayListA0z2 = 001.A0z();
                arrayListA0z2.add(new C3579LvM(ImageView.ScaleType.CENTER_CROP, fqoA04, A03(r51, ex6VarA01), 2H1.A00(2QL.A07(r4, f)), csz.areEqual(c5317MmK.A01, N2E.A00) ? C6205N6j.A00 : C6206N6k.A00, null, new ewE(new NOZ(str2, this, 21)), null, null, null, null, new C6553NMb(imagineGeneratedMedia, this, str2, 17), C6613NOk.A04(fqoA04, 76), 150, jA07, true, false, false));
                arrayListA0z.add(new 2JV(r18, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            } else if (iOrdinal == 3) {
                ArrayList arrayListA0z3 = 001.A0z();
                InterfaceC6693NRn interfaceC6693NRn = csz.areEqual(c5317MmK.A01, N2E.A00) ? C6220N6y.A00 : C6221N6z.A00;
                1Jx r14 = A03(r51, ex6VarA01);
                1Rt r12 = 2H1.A00(2QL.A07(r4, f));
                C6553NMb c6553NMb = new C6553NMb(imagineGeneratedMedia, this, str2, 18);
                C6613NOk c6613NOkA04 = C6613NOk.A04(this, 77);
                C3478Lti c3478Lti = new C3478Lti();
                c3478Lti.A05 = str;
                c3478Lti.A06 = str2;
                c3478Lti.A04 = interfaceC6693NRn;
                c3478Lti.A0B = true;
                c3478Lti.A01 = 0L;
                c3478Lti.A0A = true;
                c3478Lti.A07 = c6553NMb;
                c3478Lti.A00 = jA07;
                c3478Lti.A02 = r14;
                c3478Lti.A03 = r12;
                c3478Lti.A0D = false;
                c3478Lti.A09 = null;
                c3478Lti.A0C = false;
                c3478Lti.A08 = c6613NOkA04;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z3.add(c3478Lti);
                arrayListA0z.add(new 2JV(r18, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            }
            return new 2IP(r40, (1S9) null, (1S9) null, (2JS) null, r44, r45, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r51.A07();
            throw th;
        }
    }
}
