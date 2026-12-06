package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ml3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5276Ml3 {
    public static C4420MOv A00;
    public static WeakReference A02;
    public static boolean A03;
    public static final AtomicLong A06 = new AtomicLong();
    public static final Set A05 = 4HW.A18();
    public static Integer A01 = 0Rv.A00;
    public static final Set A04 = 18r.A0O(new String[]{"rid", "response_id", "out_of_quota_response_id"});

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    public static final C4420MOv A00(C6403NEb c6403NEb) {
        String str;
        String str2 = c6403NEb.A0K;
        String str3 = null;
        if (str2 == null || QJX.A19(str2)) {
            str2 = null;
        }
        String str4 = c6403NEb.A0M;
        if (str4 == null || QJX.A19(str4)) {
            str = null;
        } else {
            str = str4;
            if (A04.contains(4HW.A15(str4))) {
                str = null;
            }
        }
        String str5 = c6403NEb.A0N;
        if (str5 == null || QJX.A19(str5)) {
            str5 = null;
        }
        if (str2 != null && !QJX.A19(str2)) {
            str3 = str2;
        } else if (str4 != null && !QJX.A19(str4)) {
            str3 = str4;
        }
        C4420MOv c4420MOv = new C4420MOv();
        c4420MOv.A01 = str2;
        c4420MOv.A02 = str;
        c4420MOv.A03 = str5;
        c4420MOv.A00 = str3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4420MOv;
    }

    public static final void A01(Context context, 0YG r30, InterfaceC6707NSb interfaceC6707NSb, C6403NEb c6403NEb, Integer num, String str, String str2, NEU neu, C5309Mm7 c5309Mm7, NTK ntk, boolean z, boolean z2) {
        Object value;
        String strA0a;
        MPN mpn;
        List list = neu.A01;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!((MPG) it.next()).A02.isEmpty()) {
                List listA02 = Ssn.A02(Ssn.A00(context));
                if (listA02 == null || listA02.isEmpty() || Ssn.A01(Ssn.A00, C3901M3r.class, listA02) == null) {
                    A02 = null;
                    A00 = null;
                    boolean z3 = false;
                    A03 = false;
                    A05.clear();
                    MLF mlf = new MLF();
                    mlf.A00 = interfaceC6707NSb;
                    mlf.A03 = c6403NEb;
                    3Bf r0 = 3Bd.A00((Object) null);
                    mlf.A01 = r0;
                    mlf.A02 = Dhg.A10((5Jf) null, r0);
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Yoq yoq = mlf.A01;
                    do {
                        value = yoq.getValue();
                        MPN mpn2 = (MPN) value;
                        if (mpn2 == null || (strA0a = mpn2.A02) == null) {
                            strA0a = 001.A0a();
                        }
                        mpn = new MPN();
                        mpn.A03 = neu;
                        mpn.A04 = z;
                        mpn.A00 = num;
                        mpn.A01 = str;
                        mpn.A02 = strA0a;
                    } while (!AbstractC1600L6t.A1a(value, mpn, yoq));
                    NMQ nmq = new NMQ(c5309Mm7, ntk, mlf, interfaceC6707NSb, str2, 4);
                    N0G n0g = new N0G();
                    n0g.A00 = mlf;
                    n0g.A01 = nmq;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Vkp vkp = (Vkp) (num.intValue() != 0 ? new VNJ(0.53f, false) : new Szl(7Bs.A0d(), true, false));
                    T0l t0l = T0l.A04;
                    CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins = new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0);
                    ColorData colorDataA00 = !AbstractC1600L6t.A0r().Aqe(MGU.A05) ? null : MUT.A00(context, MGY.A1S);
                    N0C n0c = r30 != null ? new N0C(r30, null) : null;
                    Float fValueOf = Float.valueOf(4.0f);
                    MEJ mej = MEJ.Default;
                    U9o u9o = T1o.A0e;
                    U9p u9p = T1o.A0b;
                    T1n t1n = T1o.A0d;
                    CdsBottomSheetDimmingBehaviour.Default r16 = CdsBottomSheetDimmingBehaviour.Default.A00;
                    csz.A0o(mej);
                    AbstractC4944MeE.A00(context, n0g, AbstractC4534MTl.A00(null, colorDataA00, null, r16, null, u9p, bottomSheetMargins, t0l, t1n, u9o, vkp, null, mej, n0c, null, null, fValueOf, null, null, null, null, false, true, false, false, false, false), interfaceC6707NSb, C6567NMp.A08(136));
                    A02 = 18k.A10(mlf);
                    A00 = A00(c6403NEb);
                    A01 = num;
                    if (num == 0Rv.A01 && z2) {
                        z3 = true;
                    }
                    A03 = z3;
                    A06.incrementAndGet();
                    return;
                }
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0131  */
    /* JADX WARN: Code duplicated, block: B:112:0x0138  */
    /* JADX WARN: Code duplicated, block: B:116:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0154  */
    /* JADX WARN: Code duplicated, block: B:118:0x0157  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    public static final void A02(C6403NEb c6403NEb, String str, NEU neu, boolean z, boolean z2) {
        MLF mlf;
        String str2;
        String str3;
        Integer num;
        C4420MOv c4420MOv;
        Integer num2;
        boolean z3;
        Yoq yoq;
        Object value;
        MPN mpn;
        String str4;
        String strA0a;
        MPN mpn2;
        String str5;
        csz.A0n(neu);
        WeakReference weakReference = A02;
        if (weakReference == null || (mlf = (MLF) weakReference.get()) == null) {
            return;
        }
        C4420MOv c4420MOvA00 = A00(c6403NEb);
        String str6 = c6403NEb.A0I;
        boolean z4 = A03;
        C4420MOv c4420MOv2 = A00;
        Integer num3 = A01;
        Set set = A05;
        if (c4420MOv2 == null) {
            num = 0Rv.A0u;
        } else {
            String str7 = c4420MOv2.A03;
            if (str7 == null && (c4420MOvA00.A03 == null || csz.areEqual(c4420MOv2.A00, c4420MOvA00.A00))) {
                str2 = c4420MOv2.A00;
                str3 = c4420MOvA00.A00;
            } else if (num3 == 0Rv.A00) {
                String str8 = c4420MOvA00.A03;
                if (str8 != null && set.contains(str8)) {
                    num = 0Rv.A0N;
                } else if (str7 == null || !str7.equals(str8)) {
                    String str9 = c4420MOv2.A02;
                    if (str9 == null || !str9.equals(c4420MOvA00.A02) || str6 == null || !str6.equals(str7) || str8 == null || str8.equals(str6)) {
                        str2 = c4420MOv2.A01;
                        if (str2 != null) {
                            str3 = c4420MOvA00.A01;
                        } else {
                            num = 0Rv.A0Y;
                        }
                    } else {
                        num = 0Rv.A0C;
                    }
                } else {
                    num = 0Rv.A01;
                }
            } else if (num3 == 0Rv.A01 && z4) {
                Object obj = c4420MOvA00.A03;
                if (obj != null && set.contains(obj)) {
                    num = 0Rv.A0N;
                } else if (str7 == null || !str7.equals(obj)) {
                    num = 0Rv.A0Y;
                } else {
                    num = 0Rv.A01;
                }
            } else {
                num = 0Rv.A0j;
            }
            if (csz.areEqual(str2, str3)) {
                num = 0Rv.A00;
            } else {
                num = 0Rv.A0Y;
            }
        }
        String str10 = null;
        switch (num.intValue()) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
                C4420MOv c4420MOv3 = A00;
                if (c4420MOv3 != null) {
                    String str11 = c4420MOvA00.A01;
                    if (str11 == null) {
                        str11 = c4420MOv3.A01;
                    }
                    String str12 = c4420MOv3.A02;
                    if (str12 == null) {
                        str12 = c4420MOvA00.A02;
                    }
                    String str13 = c4420MOv3.A03;
                    if (str13 == null) {
                        String str14 = c4420MOvA00.A03;
                        if (A01 == 0Rv.A00) {
                            str10 = str14;
                        }
                    } else {
                        str10 = str13;
                    }
                    String str15 = c4420MOv3.A00;
                    c4420MOv = new C4420MOv();
                    c4420MOv.A01 = str11;
                    c4420MOv.A02 = str12;
                    c4420MOv.A03 = str10;
                    c4420MOv.A00 = str15;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A00 = c4420MOv;
                }
                mlf.A03 = c6403NEb;
                num2 = A01;
                z3 = false;
                if (z2 && num == 0Rv.A0C) {
                    z3 = true;
                }
                yoq = mlf.A01;
                do {
                    value = yoq.getValue();
                    mpn = (MPN) value;
                    if (z3) {
                        str4 = str;
                    } else if (mpn != null) {
                        str4 = mpn.A01;
                    } else {
                        str4 = null;
                    }
                    if (mpn != null || (strA0a = mpn.A02) == null) {
                        strA0a = 001.A0a();
                    }
                    mpn2 = new MPN();
                    mpn2.A03 = neu;
                    mpn2.A04 = z;
                    mpn2.A00 = num2;
                    mpn2.A01 = str4;
                    mpn2.A02 = strA0a;
                } while (!AbstractC1600L6t.A1a(value, mpn2, yoq));
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C4420MOv c4420MOv4 = A00;
                if (c4420MOv4 != null && (str5 = c4420MOv4.A03) != null) {
                    set.add(str5);
                }
                String str16 = c4420MOvA00.A01;
                if (str16 == null) {
                    str16 = c4420MOv4 != null ? c4420MOv4.A01 : null;
                }
                String str17 = c4420MOvA00.A02;
                if (str17 == null) {
                    str17 = c4420MOv4 != null ? c4420MOv4.A02 : null;
                }
                String str18 = c4420MOvA00.A03;
                if (str18 == null) {
                    if (c4420MOv4 != null) {
                        str18 = c4420MOv4.A03;
                        str10 = c4420MOv4.A00;
                    } else {
                        str18 = null;
                    }
                } else if (c4420MOv4 != null) {
                    str10 = c4420MOv4.A00;
                }
                c4420MOv = new C4420MOv();
                c4420MOv.A01 = str16;
                c4420MOv.A02 = str17;
                c4420MOv.A03 = str18;
                c4420MOv.A00 = str10;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                A00 = c4420MOv;
                mlf.A03 = c6403NEb;
                num2 = A01;
                z3 = false;
                if (z2) {
                    z3 = true;
                }
                yoq = mlf.A01;
                do {
                    value = yoq.getValue();
                    mpn = (MPN) value;
                    if (z3) {
                        str4 = str;
                    } else if (mpn != null) {
                        str4 = mpn.A01;
                    } else {
                        str4 = null;
                    }
                    if (mpn != null) {
                        strA0a = 001.A0a();
                    } else {
                        strA0a = 001.A0a();
                    }
                    mpn2 = new MPN();
                    mpn2.A03 = neu;
                    mpn2.A04 = z;
                    mpn2.A00 = num2;
                    mpn2.A01 = str4;
                    mpn2.A02 = strA0a;
                } while (!AbstractC1600L6t.A1a(value, mpn2, yoq));
                break;
        }
    }
}
