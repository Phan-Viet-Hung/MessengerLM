package X;

import android.widget.ImageView;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lsx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3431Lsx extends 1NX {
    public float A00;
    public long A01;
    public 1Rt A02;
    public C3944M5j A03;
    public Function1 A04;
    public fum A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    /* JADX WARN: Code duplicated, block: B:35:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:48:0x0151  */
    private final 1Jx A03(65P r42, C5110MhA c5110MhA) {
        boolean z;
        boolean z2;
        long jA08 = AbstractC5346Mmq.A08(r42, MGW.A2E);
        long jA0A = 2J6.A0A();
        long jA09 = AbstractC5346Mmq.A08(r42, MGW.A1D);
        C3944M5j c3944M5j = this.A03;
        if (!(c3944M5j.A02 instanceof C3937M5c) || !(c3944M5j.A01 instanceof N2F) || (!c3944M5j.A09 && !c3944M5j.A08 && !c3944M5j.A0A)) {
            return AbstractC1600L6t.A0P();
        }
        20X r1 = 1Rt.A02;
        1Rt r29 = 2QL.A06(Fv7.A0W(r1));
        ArrayList arrayListA0z = 001.A0z();
        1Rt r11 = 2QL.A06(r1);
        long jA0E = 2J6.A0E();
        String str = null;
        1Rt r17 = 2QL.A0J(r11, 1S9.A06(jA0E), 1S9.A06(jA0E));
        ArrayList arrayListA0z2 = 001.A0z();
        C3944M5j c3944M5j2 = this.A03;
        if (c3944M5j2.A09 && (c3944M5j2.A02 instanceof C3937M5c) && (c3944M5j2.A01 instanceof N2F)) {
            arrayListA0z2.add(new C3572LvF(Fv5.A0W(r1, jA08), AbstractC1604L6x.A0J(r1, jA0A), 7HS.A22, MGY.A3e, MGY.A3d, 2ZT.A0I(r42, 2132029388), str, C6613NOk.A04(this, 31), 3744, false));
        }
        C3944M5j c3944M5j3 = this.A03;
        if (c3944M5j3.A08 && (c3944M5j3.A02 instanceof C3937M5c) && (c3944M5j3.A01 instanceof N2F)) {
            arrayListA0z2.add(new C3572LvF(Fv5.A0W(r1, jA08), AbstractC1604L6x.A0J(r1, jA0A), 7HS.A1l, MGY.A3e, MGY.A3d, 2ZT.A0I(r42, 2132029381), str, C6613NOk.A04(this, 32), 3744, false));
        }
        C3944M5j c3944M5j4 = this.A03;
        ImagineGeneratedMedia imagineGeneratedMedia = c3944M5j4.A04;
        MCF mcf = imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : null;
        MCF mcf2 = MCF.IMAGE;
        if (mcf != mcf2) {
            z = (imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : null) == MCF.FLASH_IMAGE;
        }
        if (this.A08 && z && !c3944M5j4.A08) {
            arrayListA0z2.add(new C3572LvF(Fv5.A0W(r1, jA09), Fv5.A0W(r1, jA0A), 7HS.A1n, MGY.A3e, MGY.A3d, 2ZT.A0I(r42, 2132029382), str, C6613NOk.A04(this, 33), 3744, false));
        }
        1Rt r18 = Fv8.A0T(AbstractC1601L6u.A0X(r1, new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), arrayListA0z), jA0E);
        ArrayList arrayListA0z3 = 001.A0z();
        ImagineGeneratedMedia imagineGeneratedMedia2 = this.A03.A04;
        MCF mcf3 = null;
        if (imagineGeneratedMedia2 == null || (mcf3 = imagineGeneratedMedia2.A00) != mcf2) {
            z2 = mcf3 == MCF.FLASH_IMAGE;
        }
        if (this.A06 && z2 && !this.A07) {
            arrayListA0z3.add(new C3572LvF(Fv5.A0W(r1, jA09), AbstractC1604L6x.A0J(r1, jA0A), 7HS.A0j, MGY.A3e, MGY.A3d, 2ZT.A0I(r42, 2132029366), str, C6613NOk.A04(this, 34), 3616, this.A03.A0A));
        }
        String strA0I = 2ZT.A0I(r42, 2132029384);
        C3572LvF c3572LvF = new C3572LvF(Fv5.A0W(r1, jA09), Fv5.A0W(r1, jA0A).A00(c5110MhA != null ? 20Y.A0R(r1, c5110MhA.A01) : null), 7HS.A1x, MGY.A3e, MGY.A3d, strA0I, str, C6615NOm.A04(c5110MhA, this, 67), 3616, this.A03.A0A);
        if (c5110MhA != null) {
            ((1Jx) c3572LvF).mHandle = c5110MhA.A00;
        }
        arrayListA0z3.add(c3572LvF);
        arrayListA0z.add(new 2JV(r18, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        return new 2JV(r29, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r53) {
        String str;
        String str2;
        boolean z = false;
        csz.A0q(r53, 0);
        C3944M5j c3944M5j = this.A03;
        ImagineGeneratedMedia imagineGeneratedMedia = c3944M5j.A04;
        Fqo fqoA04 = null;
        if (imagineGeneratedMedia != null) {
            str = imagineGeneratedMedia.A0G;
            str2 = imagineGeneratedMedia.A08;
        } else {
            str = null;
            str2 = null;
        }
        Object objA0L = r53.A0D.A0L(7HR.class);
        if (objA0L == null) {
            throw 001.A0P();
        }
        7HR r10 = (7HR) objA0L;
        r53.A09(-1486522492, 0);
        try {
            float f = this.A00;
            int iA03 = Fv8.A03(r53, C6556NMe.A02(r53, 101), new Object[]{Float.valueOf(f)});
            20X r2 = 1Rt.A02;
            1Rt r17 = 2H1.A0B(r2, Fv5.A06(iA03));
            r53.A09(-1486522491, 0);
            C5110MhA c5110MhA = (C5110MhA) C6556NMe.A00(r53, r10, new Object[]{Boolean.valueOf(r10.A03)}, 100);
            r53.A07();
            1Rt r42 = AbstractC1601L6u.A0V(2H1.A0N(r2, Fv5.A0t()), this.A02, r17);
            2JS r46 = 2JS.A04;
            2JR r47 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            int iOrdinal = (imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : MCF.IMAGE).ordinal();
            if (iOrdinal == 1 || iOrdinal == 2) {
                fqoA04 = str != null ? 8f3.A04(str, (java.util.Map) null) : null;
                ArrayList arrayListA0z2 = 001.A0z();
                long j = this.A01;
                arrayListA0z2.add(new C3579LvM(ImageView.ScaleType.CENTER_CROP, fqoA04, A03(r53, c5110MhA), 2H1.A00(2QL.A07(r2, f)), csz.areEqual(c3944M5j.A01, N2E.A00) ? C6205N6j.A00 : C6206N6k.A00, null, new ewE(new NOZ(str2, this, 20)), null, null, null, null, C6570NMs.A00(imagineGeneratedMedia, this, 39), C6613NOk.A04(fqoA04, 35), 150, j, true, false, false));
                arrayListA0z.add(new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            } else if (iOrdinal == 3) {
                ArrayList arrayListA0z3 = 001.A0z();
                arrayListA0z3.add(new C3478Lti(A03(r53, c5110MhA), 2H1.A00(2QL.A07(r2, f)), str, str2, C6556NMe.A02(this, 99), fqoA04, L82.A01(156), 7228, 0L, this.A01, z, z, z, z));
                arrayListA0z.add(new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            }
            return new 2IP(r42, (1S9) null, (1S9) null, (2JS) null, r46, r47, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r53.A07();
            throw th;
        }
    }
}
