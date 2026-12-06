package X;

import android.widget.ImageView;
import com.meta.metaai.imagine.video.model.ImagineVideoPromptPiece;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lpw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3244Lpw extends 1NX {
    public 1Rt A00;
    public ImagineVideoViewModel A01;

    private final 1NX A03(C5339Mmj c5339Mmj) {
        1NX r13;
        if (c5339Mmj.A0Q) {
            1Rt r0 = 2QL.A06(Fv5.A0Q(1Rt.A02, 100.0f));
            C3212LpQ c3212LpQ = new C3212LpQ();
            c3212LpQ.A00 = r0;
            r13 = c3212LpQ;
        } else {
            if (!c5339Mmj.A0e) {
                return null;
            }
            boolean z = c5339Mmj.A0W;
            boolean z2 = c5339Mmj.A0R;
            boolean z3 = c5339Mmj.A0T;
            boolean z4 = c5339Mmj.A0a;
            boolean z5 = c5339Mmj.A0Z;
            boolean z6 = c5339Mmj.A0b;
            boolean z7 = c5339Mmj.A0Y;
            ImagineVideoViewModel imagineVideoViewModel = this.A01;
            NIU niuA14 = AbstractC1600L6t.A14(imagineVideoViewModel, 123);
            NIU niuA15 = AbstractC1600L6t.A14(imagineVideoViewModel, 124);
            NIU niuA16 = AbstractC1600L6t.A14(imagineVideoViewModel, 125);
            NIU niuA17 = AbstractC1600L6t.A14(imagineVideoViewModel, 126);
            1Rt r1 = 2QL.A06(Fv5.A0Q(1Rt.A02, 100.0f));
            C6570NMs c6570NMsA00 = C6570NMs.A00(c5339Mmj, this, 123);
            C6570NMs c6570NMsA01 = C6570NMs.A00(c5339Mmj, this, 124);
            C6570NMs c6570NMsA02 = C6570NMs.A00(c5339Mmj, this, 125);
            C3480Ltk c3480Ltk = new C3480Ltk();
            c3480Ltk.A00 = r1;
            c3480Ltk.A0A = z;
            c3480Ltk.A09 = z3;
            c3480Ltk.A08 = z2;
            c3480Ltk.A0D = z4;
            c3480Ltk.A0C = z5;
            c3480Ltk.A0E = z6;
            c3480Ltk.A0B = z7;
            c3480Ltk.A06 = c6570NMsA00;
            c3480Ltk.A03 = c6570NMsA01;
            c3480Ltk.A02 = c6570NMsA02;
            c3480Ltk.A01 = niuA14;
            c3480Ltk.A07 = niuA15;
            c3480Ltk.A04 = niuA16;
            c3480Ltk.A05 = niuA17;
            r13 = c3480Ltk;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r13;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0238  */
    public 1Jx render(2Gk r64) {
        1NX c3478Lti;
        boolean z;
        Object obj;
        String str;
        boolean z2 = false;
        csz.A0q(r64, 0);
        r64.A09(-658209876, 0);
        try {
            ImagineVideoViewModel imagineVideoViewModel = this.A01;
            C5339Mmj c5339Mmj = (C5339Mmj) 4a9.A01(r64, imagineVideoViewModel.A0R);
            r64.A07();
            r64.A09(-658209875, 0);
            Yod yod = c5339Mmj.A0M;
            boolean z3 = true;
            C5110MhA c5110MhA = (C5110MhA) C6564NMm.A04(r64, new Object[]{yod}, 70);
            r64.A07();
            r64.A09(-658209874, 0);
            r64.A09(-599498442, 0);
            try {
                Unit unit = Unit.INSTANCE;
                Function0 function0 = null;
                2nS.A00(r64, new NHo(c5110MhA, this, null, 4), new Object[]{unit});
                r64.A07();
                r64.A07();
                r64.A09(-658209873, 0);
                long jA0J = 2J6.A0J();
                long jA00 = iSV.A00(r64, 0, jA0J);
                r64.A07();
                r64.A09(-658209872, 0);
                int iA03 = Fv8.A03(r64, C6563NMl.A03(r64, 1), new Object[]{unit});
                r64.A09(-658209871, 0);
                1Rt r26 = (1Rt) 2Gp.A00(r64, L7X.A00(c5339Mmj, iA03, 40), new Object[]{Integer.valueOf(iA03), c5339Mmj.A0B});
                r64.A07();
                2JS r47 = 2JS.A04;
                2JR r58 = 2JR.A03;
                1Rt r12 = AbstractC5346Mmq.A0H(r64, this.A00, MGY.A1t, null);
                long jA0G = 2J6.A0G();
                1S9 r11 = 1S9.A06(jA0G);
                if (!c5339Mmj.A0N) {
                    jA00 = ANS.A07();
                }
                1Rt r53 = AbstractC1602L6v.A0d(r12, r11, jA00);
                ArrayList arrayListA0z = 001.A0z();
                20X r8 = 1Rt.A02;
                1Rt r42 = 2H1.A0L(2H1.A03(r8, 100.0f), Fv5.A0t());
                ArrayList arrayListA0z2 = 001.A0z();
                String str2 = c5339Mmj.A0J;
                if (str2 != null || (str = c5339Mmj.A0G) == null) {
                    String str3 = c5339Mmj.A0I;
                    if (str3 == null) {
                        str3 = str2;
                    }
                    c3478Lti = new C3478Lti(A03(c5339Mmj), r26, str2, str3, function0, AbstractC1600L6t.A13(imagineVideoViewModel, 99), C6615NOm.A04(c5339Mmj, this, 82), 4164, c5339Mmj.A03, jA0G, c5339Mmj.A0W, c5339Mmj.A0U, z3, z2);
                } else {
                    c3478Lti = new C3579LvM(ImageView.ScaleType.CENTER_CROP, 8f3.A04(str, (java.util.Map) null), A03(c5339Mmj), r26, C6206N6k.A00, null, null, null, null, null, null, null, C6615NOm.A04(c5339Mmj, this, 82), 150, jA0G, true, false, false);
                }
                arrayListA0z2.add(c3478Lti);
                arrayListA0z.add(new 2JV(r42, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r47, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                if (!c5339Mmj.A0h) {
                    if (c5339Mmj.A0g) {
                        String str4 = c5339Mmj.A0H;
                        CharSequence charSequence = c5339Mmj.A08;
                        boolean z4 = !c5339Mmj.A0Q;
                        if (c5339Mmj.A0O) {
                            z = c5339Mmj.A0S ? false : true;
                        }
                        NIY niyA13 = AbstractC1600L6t.A13(imagineVideoViewModel, 101);
                        1Rt r9 = ANS.A0P(2H1.A08(r8, 100.0f), jA0J);
                        C6612NOj c6612NOjA03 = C6612NOj.A03(this, 13);
                        C3060Lmy c3060Lmy = new C3060Lmy();
                        c3060Lmy.A02 = str4;
                        c3060Lmy.A01 = charSequence;
                        c3060Lmy.A06 = z4;
                        c3060Lmy.A05 = z;
                        c3060Lmy.A03 = c6612NOjA03;
                        c3060Lmy.A04 = niyA13;
                        c3060Lmy.A00 = r9;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        obj = c3060Lmy;
                    } else if (!c5339Mmj.A0V) {
                        if (yod.size() > 1) {
                            1Pz r0 = c5110MhA.A00;
                            MNZ mnz = c5339Mmj.A06;
                            AP2 ap2A00 = AP1.A00(r64, 20Y.A0a(20Y.A0R(r8, c5110MhA.A01), C6607NOe.A02(11), !(!c5339Mmj.A0Q)), (H2J) null, (9B0) null, new C6605NOc(0, AbstractC1600L6t.A13(imagineVideoViewModel, 102), mnz, yod), (Function3) null, 1, r64.Fzs(jA0G), AbstractC1600L6t.A0D(), false, true, true);
                            ((1Jx) ap2A00).mHandle = r0;
                            arrayListA0z.add(ap2A00);
                        }
                        Yod yod2 = c5339Mmj.A0L;
                        NIS nis = new NIS(imagineVideoViewModel, 13);
                        boolean z5 = !c5339Mmj.A0Q;
                        ImagineVideoPromptPiece imagineVideoPromptPiece = c5339Mmj.A04;
                        boolean z6 = c5339Mmj.A0f;
                        NIU niuA14 = AbstractC1600L6t.A14(imagineVideoViewModel, 127);
                        ImagineVideoPromptPiece imagineVideoPromptPiece2 = c5339Mmj.A05;
                        boolean z7 = c5339Mmj.A0c;
                        csz.A0q(yod2, 0);
                        GRz gRz = new GRz();
                        gRz.A04 = yod2;
                        gRz.A03 = nis;
                        gRz.A00 = imagineVideoPromptPiece;
                        gRz.A07 = z6;
                        gRz.A02 = niuA14;
                        gRz.A05 = z5;
                        gRz.A01 = imagineVideoPromptPiece2;
                        gRz.A06 = z7;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(gRz);
                    }
                    return new 2IP(r53, (1S9) null, (1S9) null, r47, r47, r58, (5tT) null, (String) null, arrayListA0z, false);
                }
                long jA08 = 2J6.A08();
                C4035M9g c4035M9gA00 = C4035M9g.A00(jA08);
                1Pz r4 = c5110MhA.A00;
                String strA11 = Fv8.A11(r64, c5339Mmj.A02, 2131886338);
                MGV mgv = MGV.A03;
                boolean z8 = c5339Mmj.A0Q;
                C3489Ltt c3489Ltt = new C3489Ltt(null, null, 20Y.A0R(ANS.A0P(r8, jA0G), c5110MhA.A01), 1QN.A07, null, 1RT.A03, z8 ? MGY.A2p : MGY.A2d, mgv, c4035M9gA00, strA11, null, null, null, null, null, 0, 0, 0, false, false, false, false);
                ((1Jx) c3489Ltt).mHandle = r4;
                arrayListA0z.add(c3489Ltt);
                Yod yod3 = c5339Mmj.A0K;
                boolean z9 = !z8;
                1Rt r15 = Fv6.A0c(Fv5.A0U(2H1.A08(r8, 100.0f), 86), Fv5.A0n(), 2J6.A0K());
                float f = c5339Mmj.A00;
                float f2 = c5339Mmj.A01;
                boolean z10 = c5339Mmj.A0U;
                NIU niuA15 = AbstractC1600L6t.A14(imagineVideoViewModel, 128);
                NKM nkm = new NKM(imagineVideoViewModel, 29);
                NKM nkm2 = new NKM(imagineVideoViewModel, 30);
                NIY niyA14 = AbstractC1600L6t.A13(imagineVideoViewModel, 100);
                Float fValueOf = Float.valueOf(f2);
                long jA0E = 2J6.A0E();
                long jA0d = 2J6.A0d(2);
                csz.A0q(yod3, 0);
                C3476Ltg c3476Ltg = new C3476Ltg();
                c3476Ltg.A0B = yod3;
                c3476Ltg.A06 = fValueOf;
                c3476Ltg.A0C = z9;
                c3476Ltg.A01 = f;
                c3476Ltg.A03 = jA0E;
                c3476Ltg.A04 = jA08;
                c3476Ltg.A02 = jA0d;
                c3476Ltg.A00 = 0.75f;
                c3476Ltg.A0D = z10;
                c3476Ltg.A07 = niuA15;
                c3476Ltg.A0A = nkm;
                c3476Ltg.A09 = nkm2;
                c3476Ltg.A08 = niyA14;
                c3476Ltg.A05 = r15;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                obj = c3476Ltg;
                arrayListA0z.add(obj);
                return new 2IP(r53, (1S9) null, (1S9) null, r47, r47, r58, (5tT) null, (String) null, arrayListA0z, false);
            } catch (Throwable th) {
                r64.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r64.A07();
            throw th2;
        }
    }
}
