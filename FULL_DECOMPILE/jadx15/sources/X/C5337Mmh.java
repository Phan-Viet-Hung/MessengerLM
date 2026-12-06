package X;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import app.hushmessenger.extension.TonePalette;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mmh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5337Mmh {
    public static final C5337Mmh A00 = new C5337Mmh();

    public static final SpannableStringBuilder A00(String str, String str2, String str3, int i) {
        csz.A0q(str2, 1);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str.length() > 0) {
            spannableStringBuilder.append((CharSequence) str);
            spannableStringBuilder.append((CharSequence) " · ");
        }
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str2);
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i), length, length2, 33);
        spannableStringBuilder.setSpan(AbstractC1600L6t.A0J(1), length, length2, 33);
        if (str3 != null && !QJX.A19(str3)) {
            spannableStringBuilder.append((CharSequence) " · ");
            spannableStringBuilder.append((CharSequence) str3);
        }
        return spannableStringBuilder;
    }

    public static final CharSequence A01(C4849Mcg c4849Mcg, float f, boolean z) {
        String str;
        if (c4849Mcg == null) {
            return "";
        }
        ArrayList arrayListA0z = 001.A0z();
        Double d = c4849Mcg.A06;
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            long j = (long) dDoubleValue;
            arrayListA0z.add(0SF.A0b("★ ", dDoubleValue == ((double) j) ? String.valueOf(j) : String.format("%.1f", Dhh.A1b(d, 1))));
        }
        if (z && (str = c4849Mcg.A0F) != null) {
            arrayListA0z.add(str);
        }
        String strA01 = 39B.A01(" · ", arrayListA0z);
        if (d == null) {
            return strA01;
        }
        SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(strA01);
        int iA0O = QJX.A0O(strA01, (char) 9733, 0);
        if (iA0O < 0) {
            return spannableStringBuilderA0A;
        }
        spannableStringBuilderA0A.setSpan(new LBA((int) (1.0f * f)), iA0O, iA0O + 1, 33);
        return spannableStringBuilderA0A;
    }

    public static final String A02(C4843Mca c4843Mca) {
        csz.A0n(c4843Mca);
        C5144Mhj c5144Mhj = c4843Mca.A01;
        if (c5144Mhj != null) {
            ArrayList arrayListA0z = 001.A0z();
            AbstractC1603L6w.A1P(c5144Mhj.A04, arrayListA0z);
            AbstractC1603L6w.A1P(c5144Mhj.A03, arrayListA0z);
            AbstractC1603L6w.A1P(c5144Mhj.A02, arrayListA0z);
            AbstractC1603L6w.A1P(c5144Mhj.A00, arrayListA0z);
            String strA01 = 39B.A01(", ", arrayListA0z);
            if (!QJX.A19(strA01)) {
                return strA01;
            }
        }
        return null;
    }

    public static final String A03(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "$";
            case TonePalette.NEUTRAL /* 1 */:
                return "$$";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "$$$";
            case 3:
                return "$$$$";
            case 4:
            case 5:
                return null;
            default:
                throw 18k.A1A();
        }
    }

    public static final String A04(String str) {
        Integer numA1Q;
        try {
            String strA0H = 3C9.A0H(str, ":", "");
            if (strA0H.length() >= 3 && (numA1Q = Skh.A1Q(2aC.A06(strA0H, 2))) != null) {
                int iIntValue = numA1Q.intValue();
                Integer numA1Q2 = Skh.A1Q(2aC.A08(strA0H, 2));
                if (numA1Q2 != null) {
                    int iIntValue2 = numA1Q2.intValue();
                    Calendar calendar = Calendar.getInstance();
                    AbstractC1602L6v.A1V(calendar, iIntValue, iIntValue2);
                    return AbstractC1603L6w.A0p(iIntValue2 == 0 ? "h a" : "h:mm a", calendar, new 1DG().B0k()).toLowerCase(Locale.ROOT);
                }
            }
        } catch (Exception unused) {
        }
        return str;
    }

    public static final LinkedHashMap A05(java.util.Map map) {
        Object next;
        String str;
        csz.A0n(map);
        if (map.isEmpty()) {
            return null;
        }
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        Iterator itA17 = 001.A17(map);
        while (itA17.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA17);
            Object key = entryA1A.getKey();
            Iterator it = ((C4849Mcg) entryA1A.getValue()).A0h.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!"image".equals(((MQ6) next).A03));
            MQ6 mq6 = (MQ6) next;
            if (mq6 != null && (str = mq6.A04) != null) {
                linkedHashMapA13.put(key, str);
            }
        }
        if (linkedHashMapA13.isEmpty()) {
            return null;
        }
        return linkedHashMapA13;
    }

    public static final List A06(List list) {
        csz.A0n(list);
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : list) {
            C4843Mca c4843Mca = (C4843Mca) obj;
            Float f = c4843Mca.A03;
            Float f2 = c4843Mca.A04;
            if (f != null && f2 != null && (!csz.A16(f, 0.0f) || !csz.A16(f2, 0.0f))) {
                arrayListA0z.add(obj);
            }
        }
        return arrayListA0z;
    }

    public static final List A07(List list, Function0 function0) {
        boolean zA1U = 18m.A1U(list, function0);
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C4843Mca) it.next()).A0J) {
                    if (18m.A1b(function0)) {
                        break;
                    }
                    ArrayList arrayListA02 = 39B.A02(list);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        C4843Mca c4843Mca = (C4843Mca) it2.next();
                        if (c4843Mca.A0J) {
                            String str = c4843Mca.A0B;
                            String str2 = c4843Mca.A0E;
                            String str3 = c4843Mca.A0A;
                            C5144Mhj c5144Mhj = c4843Mca.A01;
                            Float f = c4843Mca.A03;
                            Float f2 = c4843Mca.A04;
                            int i = c4843Mca.A00;
                            String str4 = c4843Mca.A0D;
                            String str5 = c4843Mca.A08;
                            String str6 = c4843Mca.A09;
                            Integer num = c4843Mca.A07;
                            Integer num2 = c4843Mca.A06;
                            List list2 = c4843Mca.A0I;
                            String str7 = c4843Mca.A0H;
                            c4843Mca = new C4843Mca(c5144Mhj, c4843Mca.A02, f, f2, num, num2, c4843Mca.A05, str, str2, str3, str4, str5, str6, str7, c4843Mca.A0C, c4843Mca.A0F, c4843Mca.A0G, list2, i, zA1U);
                        }
                        arrayListA02.add(c4843Mca);
                    }
                    return arrayListA02;
                }
            }
        }
        return list;
    }

    public static final 02y A08(65P r3, C4849Mcg c4849Mcg) {
        String strA0I;
        MGY mgy;
        if (18m.A1V(c4849Mcg.A04, true)) {
            strA0I = 2ZT.A0I(r3, 2132029585);
            mgy = MGY.A25;
        } else {
            Integer num = c4849Mcg.A0D;
            if (num == 0Rv.A00) {
                strA0I = 2ZT.A0I(r3, 2132029584);
                mgy = MGY.A12;
            } else {
                if (num != 0Rv.A01) {
                    return null;
                }
                strA0I = 2ZT.A0I(r3, 2132029583);
                mgy = MGY.A15;
            }
        }
        return 4HX.A0v(strA0I, AbstractC5346Mmq.A06(r3, mgy, null));
    }

    public final boolean A09(C4843Mca c4843Mca, C4849Mcg c4849Mcg) {
        csz.A0q(c4843Mca, 0);
        String strA02 = A02(c4843Mca);
        if (strA02 != null && !QJX.A19(strA02)) {
            return true;
        }
        if (c4849Mcg != null) {
            String str = c4849Mcg.A0L;
            if (str != null && !QJX.A19(str)) {
                return true;
            }
            String str2 = c4849Mcg.A0K;
            if (str2 != null && !QJX.A19(str2)) {
                return true;
            }
            String str3 = c4849Mcg.A0T;
            if (str3 != null && !QJX.A19(str3)) {
                return true;
            }
        }
        return false;
    }
}
