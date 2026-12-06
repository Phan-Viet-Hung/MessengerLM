package X;

import android.widget.ImageView;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LsT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3401LsT extends 1NX {
    public 1Rt A00;
    public C5169Mi8 A01;
    public Function1 A02;
    public Function1 A03;
    public Function1 A04;
    public Function1 A05;
    public fum A06;

    /* JADX WARN: Code duplicated, block: B:35:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:48:0x013c  */
    private final 1Jx A03(65P r42, NSE nse) {
        boolean z;
        boolean z2;
        long jA08 = AbstractC5346Mmq.A08(r42, MGW.A2E);
        long jA0A = 2J6.A0A();
        long jA09 = AbstractC5346Mmq.A08(r42, MGW.A1D);
        C5169Mi8 c5169Mi8 = this.A01;
        if (!c5169Mi8.A0C || !(c5169Mi8.A01 instanceof N2F) || (!c5169Mi8.A0I && !c5169Mi8.A0G && !c5169Mi8.A0J)) {
            return AbstractC1600L6t.A0P();
        }
        20X r0 = 1Rt.A02;
        1Rt r29 = 2QL.A06(Fv7.A0W(r0));
        ArrayList arrayListA0z = 001.A0z();
        1Rt r11 = 2QL.A06(r0);
        long jA0E = 2J6.A0E();
        String str = null;
        1Rt r17 = 2QL.A0J(r11, 1S9.A06(jA0E), 1S9.A06(jA0E));
        ArrayList arrayListA0z2 = 001.A0z();
        C5169Mi8 c5169Mi9 = this.A01;
        if (c5169Mi9.A0I && c5169Mi9.A0C && (c5169Mi9.A01 instanceof N2F)) {
            arrayListA0z2.add(new C3572LvF(Fv5.A0W(r0, jA08), AbstractC1604L6x.A0J(r0, jA0A), 7HS.A22, MGY.A3e, MGY.A3d, str, str, C6613NOk.A04(this, 79), 3808, false));
        }
        C5169Mi8 c5169Mi10 = this.A01;
        if (c5169Mi10.A0G && c5169Mi10.A0C && (c5169Mi10.A01 instanceof N2F)) {
            arrayListA0z2.add(new C3572LvF(Fv5.A0W(r0, jA08), AbstractC1604L6x.A0J(r0, jA0A), 7HS.A1l, MGY.A3e, MGY.A3d, str, str, C6613NOk.A04(this, 80), 3808, false));
        }
        C5169Mi8 c5169Mi11 = this.A01;
        ImagineGeneratedMedia imagineGeneratedMedia = c5169Mi11.A04;
        MCF mcf = imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : null;
        MCF mcf2 = MCF.IMAGE;
        if (mcf != mcf2) {
            z = (imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : null) == MCF.FLASH_IMAGE;
        }
        if (c5169Mi11.A0H && z && !c5169Mi11.A0G) {
            arrayListA0z2.add(new C3572LvF(Fv5.A0W(r0, jA09), Fv5.A0W(r0, jA0A), 7HS.A1n, MGY.A3e, MGY.A3d, str, str, C6613NOk.A04(this, 81), 3808, false));
        }
        1Rt r18 = Fv8.A0T(AbstractC1601L6u.A0X(r0, new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), arrayListA0z), jA0E);
        ArrayList arrayListA0z3 = 001.A0z();
        C5169Mi8 c5169Mi12 = this.A01;
        ImagineGeneratedMedia imagineGeneratedMedia2 = c5169Mi12.A04;
        MCF mcf3 = null;
        if (imagineGeneratedMedia2 == null || (mcf3 = imagineGeneratedMedia2.A00) != mcf2) {
            z2 = mcf3 == MCF.FLASH_IMAGE;
        }
        if (c5169Mi12.A0B && z2 && !c5169Mi12.A0D) {
            arrayListA0z3.add(new C3572LvF(Fv5.A0W(r0, jA09), AbstractC1604L6x.A0J(r0, jA0A), 7HS.A0j, MGY.A3e, MGY.A3d, str, str, C6613NOk.A04(this, 82), 3680, this.A01.A0J));
        }
        arrayListA0z3.add(new C3572LvF(Fv5.A0W(r0, jA09), Fv5.A0W(r0, jA0A), 7HS.A1x, MGY.A3e, MGY.A3d, str, "meta_ai_report_button", L89.A00(nse, this, r42, 82), 1632, this.A01.A0J));
        arrayListA0z.add(new 2JV(r18, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        return new 2JV(r29, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r62) {
        String str;
        String str2;
        boolean z = false;
        csz.A0q(r62, 0);
        C5169Mi8 c5169Mi8 = this.A01;
        ImagineGeneratedMedia imagineGeneratedMedia = c5169Mi8.A04;
        Fqo fqoA04 = null;
        if (imagineGeneratedMedia != null) {
            str = imagineGeneratedMedia.A0G;
            str2 = imagineGeneratedMedia.A08;
        } else {
            str = null;
            str2 = null;
        }
        r62.A09(-1993674027, 0);
        try {
            ex6 ex6VarA01 = AbstractC4917Mdm.A01(r62, "android.permission.WRITE_EXTERNAL_STORAGE", null);
            r62.A07();
            r62.A09(-1993674026, 0);
            long jA07 = AbstractC1604L6x.A07(r62, C6558NMg.A02(r62, 23), new Object[0]);
            r62.A09(-1993674025, 0);
            float f = c5169Mi8.A00;
            int iA03 = Fv8.A03(r62, C6558NMg.A02(r62, 22), new Object[]{Float.valueOf(f)});
            20X r5 = 1Rt.A02;
            1Rt r16 = 2H1.A0B(r5, Fv5.A06(iA03));
            1Rt r51 = AbstractC1601L6u.A0V(2H1.A0N(r5, Fv5.A0t()), this.A00, r16);
            2JS r55 = 2JS.A04;
            2JR r56 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            int iOrdinal = (imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : MCF.IMAGE).ordinal();
            if (iOrdinal == 1 || iOrdinal == 2) {
                fqoA04 = str != null ? 8f3.A04(str, (java.util.Map) null) : null;
                ArrayList arrayListA0z2 = 001.A0z();
                arrayListA0z2.add(new C3579LvM(ImageView.ScaleType.CENTER_CROP, fqoA04, A03(r62, ex6VarA01), 2H1.A00(2QL.A07(r5, f)), csz.areEqual(c5169Mi8.A01, N2E.A00) ? C6205N6j.A00 : C6206N6k.A00, null, new ewE(new NOZ(str2, this, 22)), null, null, null, null, C6570NMs.A00(imagineGeneratedMedia, this, 75), C6613NOk.A04(fqoA04, 83), 150, jA07, true, false, false));
                arrayListA0z.add(new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            } else if (iOrdinal == 3) {
                ArrayList arrayListA0z3 = 001.A0z();
                arrayListA0z3.add(new C3478Lti(A03(r62, ex6VarA01), 2H1.A00(2QL.A07(r5, f)), str, str2, C6558NMg.A02(this, 21), fqoA04, L82.A01(161), 7228, 0L, jA07, z, z, z, z));
                arrayListA0z.add(new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            }
            return new 2IP(r51, (1S9) null, (1S9) null, (2JS) null, r55, r56, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r62.A07();
            throw th;
        }
    }
}
