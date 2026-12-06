package X;

import android.content.Context;
import com.meta.metaai.imagine.creation.impl.ui.litho.ImagineContentList$render$3;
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

/* JADX INFO: renamed from: X.LvO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3581LvO extends 1NX {
    public int A00;
    public 1Rt A01;
    public InterfaceC6707NSb A02;
    public ImageAspectRatio A03;
    public Integer A04;
    public String A05;
    public List A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function0 A0D;
    public Function0 A0E;
    public Function1 A0F;
    public Function1 A0G;
    public fum A0H;
    public fum A0I;
    public Function3 A0J;
    public 1X3 A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;

    /* JADX WARN: Code duplicated, block: B:55:0x0131 A[PHI: r6
      0x0131: PHI (r6v1 java.lang.String) = (r6v4 java.lang.String), (r6v5 java.lang.String) binds: [B:54:0x012f, B:52:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x013d  */
    /* JADX WARN: Code duplicated, block: B:60:0x014a  */
    /* JADX WARN: Code duplicated, block: B:62:0x014f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0154  */
    /* JADX WARN: Code duplicated, block: B:65:0x0165  */
    /* JADX WARN: Code duplicated, block: B:72:0x0180 A[PHI: r2
      0x0180: PHI (r2v1 int) = (r2v0 int), (r2v9 int) binds: [B:3:0x000f, B:71:0x017e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public static final 2JV A03(65P r21, 1Rt r22, 1Rt r23, C3581LvO c3581LvO, AbstractC4684MZl abstractC4684MZl, Function3 function3, boolean z, boolean z2) {
        boolean z3;
        String strA0K;
        String str;
        String str2;
        1Jx r6;
        boolean z4;
        String str3;
        1Rt r14 = r23;
        int i = 3;
        boolean z5 = true;
        if (!A04(c3581LvO)) {
            List list = c3581LvO.A06;
            i = 4;
            if (list.size() == 4) {
                z3 = abstractC4684MZl.A00 < 2;
            } else if (list.size() == 6) {
                if (abstractC4684MZl.A00 < i) {
                }
            }
        } else if (abstractC4684MZl.A00 < i) {
        }
        boolean zA04 = A04(c3581LvO);
        int i2 = abstractC4684MZl.A00;
        int i3 = i2 % 2;
        if (!zA04 ? i3 != 0 : i3 != 1) {
            z5 = false;
        }
        int i4 = (z3 ? 80 : 48) | (z5 ? 3 : 5);
        int i5 = i2 + 1;
        int size = c3581LvO.A06.size();
        boolean z6 = abstractC4684MZl instanceof C3936M5b;
        if (z6) {
            ImagineSuggestion imagineSuggestion = ((C3936M5b) abstractC4684MZl).A01;
            strA0K = (imagineSuggestion == null || (str3 = imagineSuggestion.A05) == null || QJX.A19(str3)) ? 2ZT.A0K(r21, 18n.A1Z(i5, size), 2132029447) : 2ZT.A0K(r21, ANR.A1a(str3, Integer.valueOf(i5), size), 2132029445);
        } else if (abstractC4684MZl instanceof C3935M5a) {
            C5127MhR c5127MhR = ((C3935M5a) abstractC4684MZl).A01;
            ImagineGeneratedMedia imagineGeneratedMedia = c5127MhR.A01;
            if (imagineGeneratedMedia != null) {
                str = imagineGeneratedMedia.A07;
                if (str == null) {
                    str = imagineGeneratedMedia.A09;
                } else if (QJX.A19(str)) {
                    str = null;
                }
                if (abstractC4684MZl.A00() == null) {
                    strA0K = 2ZT.A0K(r21, 18n.A1Z(i5, size), 2132029439);
                } else if (str != null) {
                    strA0K = 2ZT.A0K(r21, ANR.A1a(str, Integer.valueOf(i5), size), 2132029441);
                } else {
                    strA0K = 2ZT.A0K(r21, 18n.A1Z(i5, size), 2132029440);
                }
            } else {
                str = c5127MhR.A03;
            }
            if (str == null) {
                str = null;
            } else if (QJX.A19(str)) {
                str = null;
            }
            if (abstractC4684MZl.A00() == null) {
                strA0K = 2ZT.A0K(r21, 18n.A1Z(i5, size), 2132029439);
            } else if (str != null) {
                strA0K = 2ZT.A0K(r21, ANR.A1a(str, Integer.valueOf(i5), size), 2132029441);
            } else {
                strA0K = 2ZT.A0K(r21, 18n.A1Z(i5, size), 2132029440);
            }
        } else {
            strA0K = null;
        }
        if (r23 == null) {
            r14 = 1Rt.A02;
        }
        2JS r19 = 2JS.A04;
        2JR r20 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        if (z6) {
            C3936M5b c3936M5b = (C3936M5b) abstractC4684MZl;
            ImagineSuggestion imagineSuggestion2 = c3936M5b.A01;
            str2 = imagineSuggestion2 != null ? imagineSuggestion2.A08 : null;
            r6 = c3936M5b.A00;
            z4 = false;
        } else {
            if (!(abstractC4684MZl instanceof C3935M5a)) {
                throw 001.A0O("Unsupported ImagineContentListItem type");
            }
            C3935M5a c3935M5a = (C3935M5a) abstractC4684MZl;
            ImagineGeneratedMedia imagineGeneratedMedia2 = c3935M5a.A01.A01;
            str2 = imagineGeneratedMedia2 != null ? imagineGeneratedMedia2.A0G : null;
            r6 = c3935M5a.A00;
            z4 = c3935M5a.A02;
        }
        MLG mlg = new MLG();
        mlg.A00 = i2;
        mlg.A02 = str2;
        mlg.A01 = r6;
        mlg.A03 = z4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean z7 = c3581LvO.A0L;
        String str4 = c3581LvO.A05;
        String str5 = null;
        if (i2 == A04(c3581LvO)) {
            str5 = str4;
        }
        Function0 function0 = c3581LvO.A0E;
        boolean z8 = c3581LvO.A0N;
        C6615NOm c6615NOmA04 = C6615NOm.A04(abstractC4684MZl, c3581LvO, 62);
        C6620NOr c6620NOr = new C6620NOr(function3, i4, 4);
        C6615NOm c6615NOmA05 = C6615NOm.A04(abstractC4684MZl, c3581LvO, 63);
        L81 l81A0K = L81.A0K(abstractC4684MZl, c3581LvO, 52);
        csz.A0q(function0, 12);
        C3157LoX c3157LoX = new C3157LoX();
        c3157LoX.A01 = mlg;
        c3157LoX.A05 = c6615NOmA04;
        c3157LoX.A08 = c6620NOr;
        c3157LoX.A06 = c6615NOmA05;
        c3157LoX.A07 = l81A0K;
        c3157LoX.A00 = r22;
        c3157LoX.A02 = strA0K;
        c3157LoX.A09 = z;
        c3157LoX.A0B = z2;
        c3157LoX.A0A = z7;
        c3157LoX.A03 = str5;
        c3157LoX.A0C = z8;
        c3157LoX.A04 = function0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3157LoX);
        return new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r19, r20, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final boolean A04(C3581LvO c3581LvO) {
        List list = c3581LvO.A06;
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
    public 1Jx render(2Gk r52) throws 0Up {
        Function1 function1A03;
        ArrayList arrayListA0z;
        boolean z;
        boolean z2;
        float f;
        csz.A0q(r52, 0);
        long jA08 = AbstractC5346Mmq.A08(r52, MGW.A0F);
        r52.A09(-330153640, 0);
        try {
            C6564NMm c6564NMmA05 = C6564NMm.A05(7);
            Object[] objArr = 1OA.A00;
            2Vu r32 = Fv5.A0I(r52, c6564NMmA05, objArr);
            ImageAspectRatio imageAspectRatio = this.A03;
            int i = 6;
            if (imageAspectRatio == ImageAspectRatio.SQUARE) {
                int i2 = this.A00;
                if (i2 > 0 && i2 <= 6) {
                    i = i2;
                }
            } else {
                i = 4;
            }
            r52.A09(-330153639, 0);
            List list = this.A06;
            List listA13 = Fv7.A13(r52, L7X.A00(this, i, 38), new Object[]{list});
            r52.A09(-330153638, 0);
            2Vu r31 = C6564NMm.A03(r52, objArr, 6);
            r31.getValue();
            r52.A09(-330153637, 0);
            62i r11 = (62i) C6564NMm.A04(r52, new Object[0], 5);
            r52.A07();
            LEK lek = new LEK(this, 4);
            r52.A09(-330153636, 0);
            InterfaceC6739NTh interfaceC6739NTh = (InterfaceC6739NTh) C6564NMm.A04(r52, new Object[]{Unit.INSTANCE}, 3);
            r52.A07();
            csz.A0p(interfaceC6739NTh);
            r52.A09(-330153635, 0);
            2Vu r13 = C6564NMm.A03(r52, objArr, 4);
            r52.A09(-330153634, 0);
            2nS.A00(r52, new NI9(r13, r11, listA13, this, null, 22), new Object[]{7Bs.A0i(listA13)});
            r52.A07();
            r52.A09(-330153633, 0);
            Integer numA0i = 7Bs.A0i(list);
            AbstractC4684MZl abstractC4684MZl = (AbstractC4684MZl) QJb.A0y(list);
            2Vw.A00(r52, C6571NMt.A02(r11, r13, this, 104), new Object[]{numA0i, abstractC4684MZl != null ? Boolean.valueOf(abstractC4684MZl.A01) : null, r13.getValue()});
            r52.A07();
            r52.A09(-330153632, 0);
            Function3 function3A03 = 2Vi.A03(r52, new NPZ(this, 13));
            r52.A07();
            r52.A09(-330153631, 0);
            Function1 function1A04 = C6613NOk.A03(r52, this, 18);
            Function0 function0 = this.A0C;
            if (function0 != null) {
                r52.A08(-1644828169);
                function1A03 = C6613NOk.A03(r52, function0, 19);
            } else {
                function1A03 = null;
            }
            r52.A09(-1644828168, 0);
            java.util.Map map = (java.util.Map) C6556NMe.A00(r52, this, new Object[]{list}, 85);
            r52.A07();
            Integer num = this.A04;
            Integer num2 = 0Rv.A00;
            if (num == num2) {
                arrayListA0z = 001.A0z();
                for (Object obj : list) {
                    if (obj instanceof C3935M5a) {
                        arrayListA0z.add(obj);
                    }
                }
            } else {
                arrayListA0z = QJa.A00;
            }
            boolean z3 = arrayListA0z instanceof Collection;
            if (!z3 || !arrayListA0z.isEmpty()) {
                Iterator it = arrayListA0z.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (((C3935M5a) it.next()).A01.A02 == num2) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            if (!z3 || !arrayListA0z.isEmpty()) {
                Iterator it2 = arrayListA0z.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = false;
                        break;
                    }
                    if (((C3935M5a) it2.next()).A01.A02 == 0Rv.A01) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
                break;
            }
            String strA0I = 2ZT.A0I(r52, 2132029442);
            String strA0I2 = 2ZT.A0I(r52, 2132029443);
            1PS r7 = r52.A0D;
            Context context = r7.A0B;
            r52.A09(-1644828167, 0);
            2np r19 = C6564NMm.A00(r52, 2);
            r52.A09(-1644828166, 0);
            2nS.A00(r52, new ImagineContentList$render$3(context, r19, strA0I, strA0I2, null, z, z2), new Object[]{Boolean.valueOf(z)});
            r52.A07();
            AbstractC4684MZl abstractC4684MZl2 = (AbstractC4684MZl) QJb.A0y(list);
            if (list.size() == 1 && abstractC4684MZl2 != null && ((abstractC4684MZl2 instanceof C3936M5b) || (abstractC4684MZl2 instanceof C3935M5a))) {
                return A03(r52, 2H1.A03(2QL.A07(1Rt.A02, imageAspectRatio.value), 100.0f), 2H1.A08(2H1.A0a(this.A01, Fv5.A0m(), Fv5.A0t()), 100.0f), this, abstractC4684MZl2, null, false, false);
            }
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                20X r3 = 1Rt.A02;
                long jA09 = 2J6.A09();
                return new 2tA(Fv5.A0Q(Fv6.A0M(Fv6.A0O(r3, jA09), jA09), 100.0f), new NPE(r32, r13, r31, r11, lek, this, listA13, 1, jA08));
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
            20X r4 = 1Rt.A02;
            long jA010 = 2J6.A09();
            1Rt r29 = Fv5.A0T(2QL.A07(Fv6.A0P(r4, jA010), f), 100.0f);
            1Rt r21 = 2Jv.A03(Fv6.A0Y(Fv5.A0Q(this.A01, 100.0f), 1S9.A06(jA010), jA010));
            C6556NMe c6556NMeA02 = C6556NMe.A02(r13, 83);
            1S9 r33 = 1S9.A06(jA08);
            long jA07 = ANS.A07();
            04s r0 = r7.A03.A01;
            boolean z4 = r0.A0O;
            XTE xte = r0.A06;
            boolean z5 = r0.A0g;
            C5727MuZ c5727MuZ = new C5727MuZ(r7);
            C5727MuZ.A01(c5727MuZ, C5745Mur.A00, null, list, L82.A01(151), new NPD(3, this, map, function1A03, interfaceC6739NTh, function1A04, r29, function3A03, r31));
            return new 8er((6C6) null, (6CF) null, (5yA) null, lek, (2Cj) null, r21, (2rI) null, (5pK) null, 9Pv.A01(r7, xte, AbstractC1601L6u.A03(r7, 1, jA07), z4, z5), c5727MuZ.A01, r11, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, r33, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num2, (List) null, (Function0) null, c6556NMeA02, (1X4) null, (1X4) null, true, true, false, true, false);
        } catch (Throwable th) {
            r52.A07();
            throw th;
        }
    }
}
