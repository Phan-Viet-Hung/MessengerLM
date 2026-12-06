package X;

import android.content.Context;
import android.net.Uri;
import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsBottomSheetTopSpan;
import com.meta.foa.cds.CdsOpenScreenConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mkm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5260Mkm {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final EnumC4101MBv A00(Integer num) throws 0Up {
        int iIntValue = num.intValue();
        if (iIntValue == 2) {
            return EnumC4101MBv.COMPLETED;
        }
        if (iIntValue == 1) {
            return EnumC4101MBv.IN_PROGRESS;
        }
        if (iIntValue == 0) {
            return EnumC4101MBv.PENDING;
        }
        if (iIntValue == 3) {
            return EnumC4101MBv.STOPPED;
        }
        throw 18k.A1A();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005e A[PHI: r8 r10
      0x005e: PHI (r8v3 java.lang.String) = (r8v1 java.lang.String), (r8v1 java.lang.String), (r8v4 java.lang.String) binds: [B:37:0x0091, B:41:0x009e, B:19:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x005e: PHI (r10v3 java.lang.String) = (r10v1 java.lang.String), (r10v1 java.lang.String), (r10v4 java.lang.String) binds: [B:37:0x0091, B:41:0x009e, B:19:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x008f A[PHI: r8 r10
      0x008f: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v4 java.lang.String) binds: [B:34:0x008c, B:19:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v4 java.lang.String) binds: [B:34:0x008c, B:19:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x0093  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:46:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final List A01(List list) {
        String str;
        C5152Mhr c5152Mhr;
        String strA00;
        Uri uriA04;
        String string;
        C5152Mhr c5152Mhr2;
        csz.A0n(list);
        LinkedHashSet linkedHashSetA18 = 4HW.A18();
        ArrayList<C4831McN> arrayListA0z = 001.A0z();
        for (Object obj : list) {
            C4831McN c4831McN = (C4831McN) obj;
            if (c4831McN.A01 != 0Rv.A1P || linkedHashSetA18.add(AbstractC5311MmE.A04(c4831McN.A04, c4831McN.A02))) {
                arrayListA0z.add(obj);
            }
        }
        ArrayList arrayListA02 = 39B.A02(arrayListA0z);
        for (C4831McN c4831McN2 : arrayListA0z) {
            Integer num = c4831McN2.A01;
            boolean zA1W = 001.A1W(num, 0Rv.A1P);
            String string2 = null;
            String str2 = c4831McN2.A02;
            if (str2 == null) {
                str2 = "";
            }
            if (zA1W) {
                str = null;
            } else {
                str = c4831McN2.A05;
                Uri uri = c4831McN2.A00;
                if (uri != null && (string = uri.toString()) != null) {
                    c5152Mhr = c4831McN2.A06;
                    if (c5152Mhr != null) {
                        strA00 = C5152Mhr.A00(c5152Mhr);
                        uriA04 = null;
                        if (strA00 != null) {
                            try {
                                uriA04 = 09E.A04(strA00);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                        }
                        if (uriA04 != null) {
                            string = uriA04.toString();
                        } else {
                            string = null;
                        }
                    } else {
                        string = null;
                    }
                }
                String str3 = c4831McN2.A04;
                if (zA1W && (c5152Mhr2 = c4831McN2.A07) != null) {
                    String strA01 = C5152Mhr.A00(c5152Mhr2);
                    Uri uriA05 = null;
                    if (strA01 != null) {
                        try {
                            uriA05 = 09E.A04(strA01);
                        } catch (SecurityException | UnsupportedOperationException unused2) {
                        }
                    }
                    if (uriA05 != null) {
                        string2 = uriA05.toString();
                    }
                }
                arrayListA02.add(new C4825McH(str2, string, num, str, string, null, str3, string2));
            }
            String string3 = "";
            if (zA1W) {
                string = null;
            } else {
                c5152Mhr = c4831McN2.A06;
                if (c5152Mhr != null) {
                    strA00 = C5152Mhr.A00(c5152Mhr);
                    uriA04 = null;
                    if (strA00 != null) {
                        uriA04 = 09E.A04(strA00);
                    }
                    if (uriA04 != null) {
                        string = uriA04.toString();
                    } else {
                        string = null;
                    }
                } else {
                    string = null;
                }
            }
            String str4 = c4831McN2.A04;
            if (zA1W) {
            }
            arrayListA02.add(new C4825McH(str2, string3, num, str, string, null, str4, string2));
        }
        return arrayListA02;
    }

    public static final NPS A02(InterfaceC6707NSb interfaceC6707NSb) {
        csz.A0n(interfaceC6707NSb);
        if (18k.A1Y(1B2.A06(), 72342844292084430L)) {
            return new NPS(interfaceC6707NSb, 24);
        }
        return null;
    }

    public static final void A03(Context context, 0YG r44, InterfaceC6707NSb interfaceC6707NSb, C4713MaP c4713MaP, Hq8 hq8, C5167Mi6 c5167Mi6, List list, List list2, java.util.Map map, Function1 function1) {
        String str;
        boolean z;
        C5167Mi6 c5167Mi6A0C = c5167Mi6;
        csz.A0n(context);
        csz.A0f(list);
        csz.A0q(map, 10);
        if (list2 == null || !ANR.A1Y(list2)) {
            if (c5167Mi6 == null) {
                c5167Mi6A0C = 1Y8.A0C();
            }
            boolean z2 = 18k.A1Y(1B2.A09(), 36319677977410599L);
            NPS npsA02 = A02(interfaceC6707NSb);
            MEJ mej = 1bu.A00() ? MEJ.ForceDarkMode : MEJ.Default;
            C6533NLh c6533NLh = new C6533NLh(6, map, hq8, c5167Mi6A0C, c4713MaP, list, function1, npsA02, z2);
            boolean z3 = c5167Mi6A0C.A00;
            boolean z4 = c5167Mi6A0C.A0F;
            N0O n0o = new N0O();
            n0o.A01 = c6533NLh;
            n0o.A02 = z3;
            n0o.A03 = z4;
            n0o.A00 = mej;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            N0C n0c = r44 != null ? new N0C(r44, null) : null;
            new VNK(1.0f, false);
            ColorData colorDataA00 = MUT.A00(context, c5167Mi6A0C.A0E ? MGY.A3A : MGY.A39);
            Integer num = 0Rv.A0N;
            CdsBottomSheetDimmingBehaviour.Default r19 = CdsBottomSheetDimmingBehaviour.Default.A00;
            VNK vnk = new VNK(1.0f, false);
            U9o u9o = U9o.A05;
            T0l t0l = T0l.A04;
            CdsBottomSheetTopSpan.Dp dp = new CdsBottomSheetTopSpan.Dp();
            dp.A00 = 16;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins = new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0);
            float fFvB = AbstractC1600L6t.A0r().FvB(MGX.A20);
            Float fValueOf = Float.valueOf(16.0f);
            Float fValueOf2 = Float.valueOf(fFvB);
            U9p u9p = T1o.A0b;
            T1n t1n = T1o.A0d;
            csz.A0o(mej);
            AbstractC4944MeE.A00(context, n0o, AbstractC4534MTl.A00(null, colorDataA00, null, r19, dp, u9p, bottomSheetMargins, t0l, t1n, u9o, vnk, null, mej, n0c, null, fValueOf, fValueOf2, null, null, 48, num, true, true, false, false, false, true), interfaceC6707NSb, C1655L8w.A01(48));
            return;
        }
        boolean zA00 = 1bu.A00();
        MEJ mej2 = zA00 ? MEJ.ForceDarkMode : MEJ.Default;
        ArrayList arrayListA0T = Dhq.A0T(list2);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            C4784Mbb c4784Mbb = (C4784Mbb) it.next();
            csz.A0n(c4784Mbb);
            csz.A0o(map);
            String str2 = c4784Mbb.A01;
            if (str2 == null) {
                str2 = "";
            }
            Integer num2 = c4784Mbb.A00;
            EnumC4101MBv enumC4101MBvA00 = A00(num2);
            List<C4758MbA> list3 = c4784Mbb.A02;
            ArrayList arrayListA02 = 39B.A02(list3);
            for (C4758MbA c4758MbA : list3) {
                String str3 = c4758MbA.A00;
                if (str3 == null) {
                    str3 = "";
                }
                List list4 = c4758MbA.A01;
                ArrayList<C4831McN> arrayListA0z = 001.A0z();
                for (Object obj : list4) {
                    if (((C4831McN) obj).A01 != 0Rv.A1P) {
                        arrayListA0z.add(obj);
                    }
                }
                ArrayList arrayListA03 = 39B.A02(arrayListA0z);
                for (C4831McN c4831McN : arrayListA0z) {
                    String str4 = c4831McN.A02;
                    if (str4 == null) {
                        str4 = "";
                    }
                    Uri uri = c4831McN.A00;
                    String string = uri != null ? uri.toString() : null;
                    C5152Mhr c5152Mhr = c4831McN.A06;
                    if (c5152Mhr != null) {
                        str = c5152Mhr.A05;
                        if (str != null) {
                            z = false;
                            if (str.length() == 0) {
                            }
                        }
                        boolean z5 = !z;
                        csz.A0n(str4);
                        C4443MPs c4443MPs = new C4443MPs();
                        c4443MPs.A03 = str4;
                        c4443MPs.A04 = string;
                        c4443MPs.A01 = str;
                        c4443MPs.A06 = z5;
                        c4443MPs.A00 = null;
                        c4443MPs.A02 = null;
                        c4443MPs.A05 = map;
                        arrayListA03.add(c4443MPs);
                    } else {
                        str = null;
                    }
                    z = true;
                    boolean z6 = !z;
                    csz.A0n(str4);
                    C4443MPs c4443MPs2 = new C4443MPs();
                    c4443MPs2.A03 = str4;
                    c4443MPs2.A04 = string;
                    c4443MPs2.A01 = str;
                    c4443MPs2.A06 = z6;
                    c4443MPs2.A00 = null;
                    c4443MPs2.A02 = null;
                    c4443MPs2.A05 = map;
                    arrayListA03.add(c4443MPs2);
                }
                Yod yodA02 = EyS.A02(arrayListA03);
                EnumC4101MBv enumC4101MBvA01 = A00(num2);
                csz.A0o(yodA02);
                MON mon = new MON();
                mon.A01 = str3;
                mon.A02 = yodA02;
                mon.A00 = enumC4101MBvA01;
                arrayListA02.add(mon);
            }
            Yod yodA03 = EyS.A02(arrayListA02);
            csz.A0f(yodA03);
            MOO moo = new MOO();
            moo.A01 = str2;
            moo.A00 = enumC4101MBvA00;
            moo.A02 = yodA03;
            arrayListA0T.add(moo);
        }
        ArrayList arrayListA0T2 = Dhq.A0T(list);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C4825McH c4825McH = (C4825McH) it2.next();
            String str5 = c4825McH.A06;
            String str6 = c4825McH.A07;
            String str7 = c4825McH.A03;
            Integer num3 = c4825McH.A00;
            String str8 = c4825McH.A04;
            C4443MPs c4443MPs3 = new C4443MPs();
            c4443MPs3.A03 = str5;
            c4443MPs3.A04 = str6;
            c4443MPs3.A01 = str7;
            c4443MPs3.A06 = true;
            c4443MPs3.A00 = num3;
            c4443MPs3.A02 = str8;
            c4443MPs3.A05 = map;
            arrayListA0T2.add(c4443MPs3);
        }
        C4427MPc c4427MPc = new C4427MPc();
        c4427MPc.A02 = arrayListA0T;
        c4427MPc.A00 = "FOA_INTENTS";
        c4427MPc.A01 = arrayListA0T2;
        c4427MPc.A05 = true;
        c4427MPc.A04 = true;
        c4427MPc.A03 = zA00;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        M93 m93 = new M93(interfaceC6707NSb, 0Rv.A0N, 48);
        m93.A00 = interfaceC6707NSb;
        m93.A01 = c4427MPc;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC4958MeS.A00(context, null, null, AbstractC5336Mmg.A02(null, CdsBottomSheetDimmingBehaviour.Default.A00, T1o.A0b, AbstractC5336Mmg.A00(context), AbstractC5336Mmg.A01(context), T1o.A0d, U9o.A05, new Szl(Float.valueOf(0.55f), false, false), null, mej2, false, null, false), null, null, m93, 18j.A00(1163), true);
    }
}
