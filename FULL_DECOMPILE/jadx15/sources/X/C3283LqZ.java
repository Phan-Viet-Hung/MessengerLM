package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LqZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3283LqZ extends 1NX {
    public 1Rt A00;
    public CanvasCreationViewModel A01;
    public boolean A02;

    public static final String A03(String str, String str2) {
        if (!QJX.A1K(str, "{subject}", false)) {
            return 3C9.A0I(str2, str, "");
        }
        List listA0D = 39F.A0D(str, "{subject}", 0);
        String str3 = (String) listA0D.get(0);
        return 3C9.A0I(3C9.A0I(str2, str3, ""), 18k.A0y(listA0D, 1), "");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:51:0x0388  */
    /* JADX WARN: Code duplicated, block: B:54:0x039a  */
    /* JADX WARN: Code duplicated, block: B:62:0x03be  */
    /* JADX WARN: Code duplicated, block: B:66:0x03ce A[LOOP:1: B:60:0x03b8->B:66:0x03ce, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x03c6 A[SYNTHETIC] */
    public 1Jx render(2Gk r71) throws 0S4 {
        20X r8;
        2JV c3171Lol;
        ArrayList arrayListA0z;
        ArrayList arrayListA02;
        int iA0B;
        int i;
        C5243MkT c5243MkT;
        Function0 function0;
        csz.A0q(r71, 0);
        r71.A09(-1010775145, 0);
        try {
            CanvasCreationViewModel canvasCreationViewModel = this.A01;
            C4836McS c4836McS = (C4836McS) 4a9.A01(r71, canvasCreationViewModel.A0M);
            r71.A07();
            r71.A09(-1010775144, 0);
            L9P l9pA00 = AbstractC4943MeD.A00(r71);
            r71.A09(-1010775143, 0);
            C6567NMp c6567NMpA08 = C6567NMp.A08(157);
            Object[] objArr = 1OA.A00;
            2Vu r9 = Fv5.A0I(r71, c6567NMpA08, objArr);
            r71.A09(-1010775142, 0);
            2Vu r25 = C6567NMp.A04(r71, objArr, 158);
            r71.A09(-1010775141, 0);
            CharSequence charSequence = (String) 2Gp.A00(r71, C6556NMe.A02(r71, 66), new Object[0]);
            r71.A07();
            CharSequence charSequence2 = c4836McS.A03;
            C4778MbV c4778MbV = c4836McS.A00;
            List list = c4778MbV != null ? c4778MbV.A01 : null;
            r71.A09(-1010775140, 0);
            2Vu r24 = C6567NMp.A05(r71, objArr, 156);
            r71.A09(-1010775139, 0);
            boolean z = c4836McS.A07;
            Boolean boolValueOf = Boolean.valueOf(z);
            Boolean boolValueOf2 = Boolean.valueOf(c4836McS.A08);
            Boolean boolValueOf3 = Boolean.valueOf(c4836McS.A0B);
            2Gp.A00(r71, C6571NMt.A02(r24, list, c4836McS, 98), new Object[]{list, boolValueOf, boolValueOf2, boolValueOf3, Boolean.valueOf(c4836McS.A0A)});
            r71.A07();
            r71.A09(-1010775138, 0);
            2nS.A00(r71, NIA.A01(l9pA00, c4836McS, null, 58), new Object[]{boolValueOf3});
            r71.A07();
            r71.A09(-1010775137, 0);
            2mc.A01(r71, L82.A01(141), new Object[]{c4836McS});
            r71.A07();
            r71.A09(-1010775136, 0);
            2mc.A01(r71, L82.A01(142), new Object[]{c4836McS});
            r71.A07();
            r71.A09(-1269258344, 0);
            Object value = r9.getValue();
            List list2 = c4836McS.A06;
            C4447MPw c4447MPw = (C4447MPw) 2Gp.A00(r71, C6570NMs.A00(r9, c4836McS, 25), new Object[]{value, list2});
            r71.A07();
            r71.A09(-1269258343, 0);
            List listA13 = Fv7.A13(r71, C6571NMt.A02(r9, c4447MPw, r25, 100), new Object[]{c4447MPw, r9.getValue(), r25.getValue()});
            r71.A09(-1269258342, 0);
            MBZ mbz = (MBZ) C6556NMe.A00(r71, c4447MPw, new Object[]{c4447MPw}, 65);
            r71.A07();
            r71.A09(-1269258341, 0);
            List listA14 = Fv7.A13(r71, new C6554NMc(22, c4447MPw, r9, this, r71, c4836McS), new Object[]{r9.getValue(), list2});
            r71.A09(-1269258340, 0);
            2Vw.A00(r71, C6570NMs.A00(r71, c4836McS, 23), new Object[]{boolValueOf2});
            r71.A07();
            2JS r47 = 2JS.A04;
            2JR r58 = 2JR.A05;
            1Rt r53 = 2QR.A04(this.A00, C1612L7f.A03(this, 167));
            ArrayList arrayListA0z2 = 001.A0z();
            if (c4836McS.A09) {
                2JR r15 = 2JR.A03;
                r8 = 1Rt.A02;
                1Rt r10 = 4bK.A02(r71.A0D, Fv5.A0T(r8, 100.0f), "keyboard_up_visibility");
                ArrayList arrayListA0z3 = 001.A0z();
                function0 = null;
                arrayListA0z3.add(new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, (8f6) null, AbstractC5346Mmq.A0G(r71, 7HS.A1Y, null), (5Tr) null, Fv8.A0S(r8, 112), "CanvasLandingPageNullStateDonut", 0, false, true, false, false));
                arrayListA0z2.add(new 2IP(r10, (1S9) null, (1S9) null, r47, r47, r15, (5tT) null, (String) null, arrayListA0z3, false));
            } else {
                r8 = 1Rt.A02;
                1Rt r6 = 2H1.A08(r8, 100.0f);
                Float fA0d = 7Bs.A0d();
                1Rt r60 = 4bK.A02(r71.A0D, 2QL.A0Q(r6, (1S9) null, fA0d, (Float) null, (Float) null), "keyboard_down_visibility");
                2JR r48 = 2JR.A03;
                ArrayList arrayListA0z4 = 001.A0z();
                1Rt r32 = 2QL.A0Q(r8, (1S9) null, fA0d, (Float) null, (Float) null);
                ArrayList arrayListA0z5 = 001.A0z();
                if (z) {
                    if (list == null) {
                        c3171Lol = new C3243Lpv(r8, C6556NMe.A02(this, 63));
                    } else {
                        ImageAspectRatio imageAspectRatio = c4836McS.A02;
                        arrayListA0z = 001.A0z();
                        for (Object obj : list) {
                            c5243MkT = (C5243MkT) obj;
                            if (c5243MkT.A03 == 0Rv.A00 || !c5243MkT.A04) {
                                arrayListA0z.add(obj);
                            }
                        }
                        arrayListA02 = 39B.A02(arrayListA0z);
                        iA0B = 0;
                        for (Object obj2 : arrayListA0z) {
                            i = iA0B + 1;
                            if (iA0B < 0) {
                                3Bc.A0L();
                                throw 0S4.createAndThrow();
                            }
                            C5243MkT c5243MkT2 = (C5243MkT) obj2;
                            csz.A0q(c5243MkT2, 1);
                            MNY mny = new MNY();
                            mny.A00 = iA0B;
                            mny.A01 = c5243MkT2;
                            iA0B = AbstractC1600L6t.A0B(mny, arrayListA02, i);
                        }
                        boolean z2 = this.A02;
                        NIY niyA13 = AbstractC1600L6t.A13(canvasCreationViewModel, 63);
                        boolean z3 = canvasCreationViewModel.A0O;
                        C6613NOk c6613NOkA04 = C6613NOk.A04(this, 1);
                        C6615NOm c6615NOmA04 = C6615NOm.A04(list, this, 59);
                        C6613NOk c6613NOkA05 = C6613NOk.A04(this, 2);
                        C6613NOk c6613NOkA06 = C6613NOk.A04(this, 3);
                        C1612L7f c1612L7fA03 = C1612L7f.A03(this, 168);
                        C1612L7f c1612L7fA04 = C1612L7f.A03(this, 169);
                        C6613NOk c6613NOkA07 = C6613NOk.A04(this, 0);
                        csz.A0q(imageAspectRatio, 0);
                        c3171Lol = new C3171Lol();
                        c3171Lol.A01 = imageAspectRatio;
                        c3171Lol.A02 = arrayListA02;
                        c3171Lol.A07 = c6613NOkA04;
                        c3171Lol.A05 = c6615NOmA04;
                        c3171Lol.A0B = z2;
                        c3171Lol.A04 = c6613NOkA05;
                        c3171Lol.A09 = c6613NOkA06;
                        c3171Lol.A08 = c1612L7fA03;
                        c3171Lol.A0A = c1612L7fA04;
                        c3171Lol.A06 = c6613NOkA07;
                        c3171Lol.A03 = niyA13;
                        c3171Lol.A0C = z3;
                        c3171Lol.A00 = r8;
                        c3171Lol.A0D = true;
                        c3171Lol.A0E = true;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                } else if (list == null) {
                    1Rt r42 = 2H1.A0W(20Y.A0d(2QL.A07(2H1.A08(r8, 80.0f), c4836McS.A02.value), true), Fv5.A0m());
                    ArrayList arrayListA0z6 = 001.A0z();
                    arrayListA0z6.add(new C3673Lwt(new ed4(09E.A04(MVZ.A00.A00.A02), ImageView.ScaleType.FIT_CENTER, Fv5.A0Q(r8, 100.0f), (Integer) null, 270, (Integer) null)));
                    c3171Lol = new 2JV(r42, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r47, r48, (5tT) null, (String) null, arrayListA0z6, false);
                } else {
                    ImageAspectRatio imageAspectRatio2 = c4836McS.A02;
                    arrayListA0z = 001.A0z();
                    while (r13.hasNext()) {
                        c5243MkT = (C5243MkT) obj;
                        if (c5243MkT.A03 == 0Rv.A00) {
                        }
                        arrayListA0z.add(obj);
                    }
                    arrayListA02 = 39B.A02(arrayListA0z);
                    iA0B = 0;
                    while (r12.hasNext()) {
                        i = iA0B + 1;
                        if (iA0B < 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        C5243MkT c5243MkT3 = (C5243MkT) obj2;
                        csz.A0q(c5243MkT3, 1);
                        MNY mny2 = new MNY();
                        mny2.A00 = iA0B;
                        mny2.A01 = c5243MkT3;
                        iA0B = AbstractC1600L6t.A0B(mny2, arrayListA02, i);
                    }
                    boolean z4 = this.A02;
                    NIY niyA14 = AbstractC1600L6t.A13(canvasCreationViewModel, 63);
                    boolean z5 = canvasCreationViewModel.A0O;
                    C6613NOk c6613NOkA08 = C6613NOk.A04(this, 1);
                    C6615NOm c6615NOmA05 = C6615NOm.A04(list, this, 59);
                    C6613NOk c6613NOkA09 = C6613NOk.A04(this, 2);
                    C6613NOk c6613NOkA010 = C6613NOk.A04(this, 3);
                    C1612L7f c1612L7fA05 = C1612L7f.A03(this, 168);
                    C1612L7f c1612L7fA06 = C1612L7f.A03(this, 169);
                    C6613NOk c6613NOkA011 = C6613NOk.A04(this, 0);
                    csz.A0q(imageAspectRatio2, 0);
                    c3171Lol = new C3171Lol();
                    c3171Lol.A01 = imageAspectRatio2;
                    c3171Lol.A02 = arrayListA02;
                    c3171Lol.A07 = c6613NOkA08;
                    c3171Lol.A05 = c6615NOmA05;
                    c3171Lol.A0B = z4;
                    c3171Lol.A04 = c6613NOkA09;
                    c3171Lol.A09 = c6613NOkA010;
                    c3171Lol.A08 = c1612L7fA05;
                    c3171Lol.A0A = c1612L7fA06;
                    c3171Lol.A06 = c6613NOkA011;
                    c3171Lol.A03 = niyA14;
                    c3171Lol.A0C = z5;
                    c3171Lol.A00 = r8;
                    c3171Lol.A0D = true;
                    c3171Lol.A0E = true;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                arrayListA0z5.add(c3171Lol);
                function0 = null;
                arrayListA0z4.add(new 2IP(r32, (1S9) null, (1S9) null, (2JS) null, r47, r48, (5tT) null, (String) null, arrayListA0z5, false));
                NP2 np2 = new NP2(1, r25, charSequence2, this, r24, c4447MPw);
                L81 l81A0K = L81.A0K(c4447MPw, this, 51);
                C6570NMs c6570NMsA00 = C6570NMs.A00(c4447MPw, this, 24);
                1Rt r2 = 2H1.A08(r8, 100.0f);
                long jA0d = 2J6.A0d(160);
                arrayListA0z4.add(new GYi(AbstractC1603L6w.A0G(20Y.A0d(2H1.A0C(2H1.A09(r2, jA0d), jA0d), false)), r48, mbz, listA14, listA13, c6570NMsA00, np2, l81A0K));
                arrayListA0z2.add(new 2IP(r60, (1S9) null, (1S9) null, r47, (2JS) null, r48, (5tT) null, (String) null, arrayListA0z4, false));
            }
            if (!4HX.A1X(r24)) {
                charSequence = charSequence2;
            }
            arrayListA0z2.add(new C3484Lto(AbstractC5346Mmq.A0H(r71, 2H1.A08(r8, 100.0f), MGY.A1t, null), l9pA00, MGT.A08, charSequence, c4836McS.A05, C6571NMt.A02(l9pA00, r25, this, 99), C6556NMe.A02(this, 64), function0, null, null, null, AbstractC1600L6t.A13(canvasCreationViewModel, 64), 0, ANS.A07(), !4HX.A1X(r24), false, true));
            return new 2IP(r53, (1S9) null, (1S9) null, (2JS) null, r47, r58, (5tT) null, (String) null, arrayListA0z2, false);
        } catch (Throwable th) {
            r71.A07();
            throw th;
        }
    }
}
