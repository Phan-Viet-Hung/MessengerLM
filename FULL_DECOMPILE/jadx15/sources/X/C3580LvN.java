package X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LvN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3580LvN extends 1NX {
    public 1Rt A00;
    public InterfaceC6707NSb A01;
    public ImageAspectRatio A02;
    public Integer A03;
    public List A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public Function1 A0D;
    public Function1 A0E;
    public Function1 A0F;
    public Function1 A0G;
    public Function1 A0H;
    public Function1 A0I;
    public fum A0J;
    public Function3 A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;

    /* JADX WARN: Code duplicated, block: B:50:0x0113  */
    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    public static final 2JV A03(65P r20, 1Rt r21, 1Rt r22, C3580LvN c3580LvN, AbstractC4684MZl abstractC4684MZl, Function3 function3, boolean z, boolean z2) {
        boolean z3;
        String str;
        1Jx r5;
        boolean z4;
        1Rt r13 = r22;
        if (!A04(c3580LvN)) {
            List list = c3580LvN.A04;
            if (list.size() != 4 ? list.size() != 6 || abstractC4684MZl.A00 >= 4 : abstractC4684MZl.A00 >= 2) {
                z3 = false;
            } else {
                z3 = true;
            }
        } else if (abstractC4684MZl.A00 < 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean zA04 = A04(c3580LvN);
        int i = abstractC4684MZl.A00;
        int i2 = i % 2;
        int i3 = (z3 ? 80 : 48) | (!zA04 ? i2 == 0 : i2 == 1 ? 3 : 5);
        boolean z5 = abstractC4684MZl instanceof C3935M5a;
        String strA0y = (!z5 || abstractC4684MZl.A00() == null) ? null : Fv5.A0y(r20, AbstractC1600L6t.A0x(i), 7Bs.A0i(c3580LvN.A04), 2132029440);
        if (r22 == null) {
            r13 = 1Rt.A02;
        }
        2JS r18 = 2JS.A04;
        2JR r19 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        if (abstractC4684MZl instanceof C3936M5b) {
            C3936M5b c3936M5b = (C3936M5b) abstractC4684MZl;
            ImagineSuggestion imagineSuggestion = c3936M5b.A01;
            str = imagineSuggestion != null ? imagineSuggestion.A08 : null;
            r5 = c3936M5b.A00;
            z4 = false;
        } else {
            if (!z5) {
                throw 001.A0O("Unsupported ImagineContentListItem type");
            }
            C3935M5a c3935M5a = (C3935M5a) abstractC4684MZl;
            ImagineGeneratedMedia imagineGeneratedMedia = c3935M5a.A01.A01;
            str = imagineGeneratedMedia != null ? imagineGeneratedMedia.A0G : null;
            r5 = c3935M5a.A00;
            z4 = c3935M5a.A02;
        }
        MLG mlg = new MLG();
        mlg.A00 = i;
        mlg.A02 = str;
        mlg.A01 = r5;
        mlg.A03 = z4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean z6 = c3580LvN.A0L;
        A04(c3580LvN);
        Function0 function0 = c3580LvN.A0A;
        boolean z7 = c3580LvN.A0N;
        C6615NOm c6615NOmA04 = C6615NOm.A04(abstractC4684MZl, c3580LvN, 57);
        C6620NOr c6620NOr = new C6620NOr(function3, i3, 3);
        C6615NOm c6615NOmA05 = C6615NOm.A04(abstractC4684MZl, c3580LvN, 58);
        L81 l81A0K = L81.A0K(abstractC4684MZl, c3580LvN, 50);
        csz.A0q(function0, 12);
        C3157LoX c3157LoX = new C3157LoX();
        c3157LoX.A01 = mlg;
        c3157LoX.A05 = c6615NOmA04;
        c3157LoX.A08 = c6620NOr;
        c3157LoX.A06 = c6615NOmA05;
        c3157LoX.A07 = l81A0K;
        c3157LoX.A00 = r21;
        c3157LoX.A02 = strA0y;
        c3157LoX.A09 = z;
        c3157LoX.A0B = z2;
        c3157LoX.A0A = z6;
        c3157LoX.A03 = null;
        c3157LoX.A0C = z7;
        c3157LoX.A04 = function0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3157LoX);
        return new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, r19, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final boolean A04(C3580LvN c3580LvN) {
        List list = c3580LvN.A04;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((AbstractC4684MZl) it.next()).A01) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r56) throws 0Up {
        Function1 function1A02;
        Function1 function1A03;
        Function1 function1A04;
        Function1 function1A05;
        Function1 function1A06;
        float f;
        csz.A0q(r56, 0);
        long jA08 = AbstractC5346Mmq.A08(r56, MGW.A0F);
        r56.A09(-964935266, 0);
        try {
            C6567NMp c6567NMpA08 = C6567NMp.A08(155);
            Object[] objArr = 1OA.A00;
            2Vu r13 = Fv5.A0I(r56, c6567NMpA08, objArr);
            ImageAspectRatio imageAspectRatio = this.A02;
            int i = imageAspectRatio != ImageAspectRatio.SQUARE ? 4 : 6;
            r56.A09(-964935265, 0);
            List list = this.A04;
            List listA13 = Fv7.A13(r56, L7X.A00(this, i, 37), new Object[]{list});
            r56.A09(-964935264, 0);
            2Vu r43 = C6567NMp.A04(r56, objArr, 154);
            r56.A09(-964935263, 0);
            62i r10 = (62i) C6567NMp.A06(r56, new Object[0], 153);
            r56.A07();
            LEK lek = new LEK(this, 3);
            r56.A09(-964935262, 0);
            InterfaceC6739NTh interfaceC6739NTh = (InterfaceC6739NTh) C6567NMp.A06(r56, new Object[]{Unit.INSTANCE}, 151);
            r56.A07();
            csz.A0p(interfaceC6739NTh);
            r56.A09(-964935261, 0);
            2Vu r8 = C6567NMp.A05(r56, objArr, 152);
            r56.A09(-964935260, 0);
            2nS.A00(r56, new NI9(r8, r10, listA13, this, null, 21), new Object[]{7Bs.A0i(listA13)});
            r56.A07();
            r56.A09(-964935259, 0);
            Integer numA0i = 7Bs.A0i(list);
            AbstractC4684MZl abstractC4684MZl = (AbstractC4684MZl) QJb.A0y(list);
            2Vw.A00(r56, C6571NMt.A02(r10, r8, this, 97), new Object[]{numA0i, abstractC4684MZl != null ? Boolean.valueOf(abstractC4684MZl.A01) : null, r8.getValue()});
            r56.A07();
            r56.A09(-964935258, 0);
            Function3 function3A03 = 2Vi.A03(r56, new NPZ(this, 12));
            r56.A07();
            r56.A09(-964935257, 0);
            Function1 function1A07 = C1612L7f.A02(r56, this, 161);
            Function1 function1 = this.A0F;
            if (function1 != null) {
                r56.A08(151777905);
                function1A02 = C1612L7f.A02(r56, function1, 165);
            } else {
                function1A02 = null;
            }
            Function1 function2 = this.A0H;
            if (function2 != null) {
                r56.A08(151777906);
                function1A03 = C1612L7f.A02(r56, function2, 166);
            } else {
                function1A03 = null;
            }
            Function1 function3 = this.A0C;
            if (function3 != null) {
                r56.A08(151777907);
                function1A04 = C1612L7f.A02(r56, function3, 162);
            } else {
                function1A04 = null;
            }
            Function1 function4 = this.A0G;
            if (function4 != null) {
                r56.A08(151777908);
                function1A05 = C1612L7f.A02(r56, function4, 163);
            } else {
                function1A05 = null;
            }
            Function1 function5 = this.A0I;
            if (function5 != null) {
                r56.A08(151777909);
                function1A06 = C1612L7f.A02(r56, function5, 164);
            } else {
                function1A06 = null;
            }
            r56.A09(151777910, 0);
            java.util.Map map = (java.util.Map) C6556NMe.A00(r56, this, new Object[]{list}, 62);
            r56.A07();
            AbstractC4684MZl abstractC4684MZl2 = (AbstractC4684MZl) QJb.A0y(list);
            if (list.size() == 1 && abstractC4684MZl2 != null && ((abstractC4684MZl2 instanceof C3936M5b) || (abstractC4684MZl2 instanceof C3935M5a))) {
                return A03(r56, 2H1.A03(2QL.A07(1Rt.A02, imageAspectRatio.value), 100.0f), 2H1.A08(2H1.A0a(this.A00, Fv5.A0m(), Fv5.A0t()), 100.0f), this, abstractC4684MZl2, null, false, false);
            }
            int iIntValue = this.A03.intValue();
            if (iIntValue == 0) {
                20X r4 = 1Rt.A02;
                long jA09 = 2J6.A09();
                return new 2tA(Fv7.A0W(Fv6.A0M(Fv6.A0O(r4, jA09), jA09)), new NPE(r13, r8, r43, r10, lek, this, listA13, 0, jA08));
            }
            if (iIntValue != 1) {
                throw 18k.A1A();
            }
            int iOrdinal = imageAspectRatio.ordinal();
            if (iOrdinal == 0) {
                f = 0.65f;
            } else {
                if (iOrdinal != 1 && iOrdinal != 2) {
                    throw 18k.A1A();
                }
                f = imageAspectRatio.value;
            }
            20X r6 = 1Rt.A02;
            long jA010 = 2J6.A09();
            1Rt r44 = Fv5.A0T(2QL.A07(Fv6.A0P(r6, jA010), f), 100.0f);
            1Rt r19 = Fv6.A0Y(Fv5.A0Q(this.A00, 100.0f), 1S9.A06(jA010), jA010);
            C6556NMe c6556NMeA02 = C6556NMe.A02(r8, 61);
            1S9 r30 = 1S9.A06(jA08);
            long jA07 = ANS.A07();
            1PS r0 = r56.A0D;
            04s r1 = r0.A03.A01;
            boolean z = r1.A0O;
            XTE xte = r1.A06;
            boolean z2 = r1.A0g;
            Integer num = 0Rv.A00;
            C5727MuZ c5727MuZ = new C5727MuZ(r0);
            C5727MuZ.A01(c5727MuZ, C5744Muq.A00, null, list, L82.A01(140), new NPH(r43, r44, this, interfaceC6739NTh, map, function1A07, function1A02, function1A03, function1A04, function1A05, function1A06, function3A03));
            return new 8er((6C6) null, (6CF) null, (5yA) null, lek, (2Cj) null, r19, (2rI) null, (5pK) null, 9Pv.A01(r0, xte, AbstractC1601L6u.A03(r0, 1, jA07), z, z2), c5727MuZ.A01, r10, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, r30, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num, (List) null, (Function0) null, c6556NMeA02, (1X4) null, (1X4) null, true, true, false, true, false);
        } catch (Throwable th) {
            r56.A07();
            throw th;
        }
    }
}
