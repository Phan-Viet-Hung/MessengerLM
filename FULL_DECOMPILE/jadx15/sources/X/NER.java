package X;

import android.app.Application;
import android.content.Context;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NER implements NTJ, DY2 {
    public Application A00;

    public static final MPU A00(LL3 ll3) {
        ArrayList arrayListA02;
        L76 l76A05 = ll3.A05(LL2.class, "question");
        C1948LLx c1948LLx = l76A05 != null ? new C1948LLx(l76A05.A00) : null;
        if (c1948LLx != null) {
            ImmutableList immutableListA07 = ll3.A07("correct_indices");
            if (immutableListA07 == null) {
                immutableListA07 = ImmutableList.of();
            }
            List<Number> listA1K = QJb.A1K(immutableListA07);
            if (!listA1K.isEmpty()) {
                if (!(listA1K instanceof Collection) || !listA1K.isEmpty()) {
                    for (Number number : listA1K) {
                        int size = ll3.A0A("options", LL1.class).size();
                        csz.A0p(number);
                        int iIntValue = number.intValue();
                        if (iIntValue < 0 || iIntValue >= size) {
                        }
                    }
                }
                C5238MkJ c5238MkJ = C5238MkJ.A00;
                C4853Mck c4853MckA03 = c5238MkJ.A03(c1948LLx);
                ImmutableList immutableListA0A = ll3.A0A("options", LL1.class);
                ArrayList arrayListA03 = 39B.A02(immutableListA0A);
                Iterator it = immutableListA0A.iterator();
                while (it.hasNext()) {
                    arrayListA03.add(c5238MkJ.A03(new C1948LLx(4HW.A1F(it))));
                }
                L76 l76A06 = ll3.A05(C1924LKz.class, "explanation");
                C4853Mck c4853MckA04 = l76A06 != null ? c5238MkJ.A03(new C1948LLx(l76A06.A00)) : null;
                ImmutableList immutableListA09 = ll3.A09("hints", LL0.class);
                if (immutableListA09 != null) {
                    arrayListA02 = 39B.A02(immutableListA09);
                    Iterator it2 = immutableListA09.iterator();
                    while (it2.hasNext()) {
                        arrayListA02.add(c5238MkJ.A03(new C1948LLx(4HW.A1F(it2))));
                    }
                } else {
                    arrayListA02 = QJa.A00;
                }
                MPU mpu = new MPU();
                mpu.A01 = c4853MckA03;
                mpu.A04 = arrayListA03;
                mpu.A02 = listA1K;
                mpu.A00 = c4853MckA04;
                mpu.A03 = arrayListA02;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mpu;
            }
        }
        return null;
    }

    public static final String A01(C4853Mck c4853Mck) {
        List list = c4853Mck.A01;
        ArrayList<C3984M7h> arrayListA0z = 001.A0z();
        for (Object obj : list) {
            if (obj instanceof C3984M7h) {
                arrayListA0z.add(obj);
            }
        }
        String strA03 = c4853Mck.A00;
        for (C3984M7h c3984M7h : arrayListA0z) {
            String str = c3984M7h.A00.A09;
            String str2 = c3984M7h.A01;
            csz.A0n(str2);
            String strQuote = Pattern.quote(str2);
            csz.A0a(strQuote);
            19A r1 = new 19A(0SF.A15("\\{\\{", strQuote, "\\}\\}.*?\\{\\{/", strQuote, "\\}\\}"), 197.A02);
            String strQuoteReplacement = Matcher.quoteReplacement(str);
            csz.A0a(strQuoteReplacement);
            strA03 = r1.A03(strA03, strQuoteReplacement);
        }
        return 4HW.A12(18k.A0w(C5285MlC.A00(strA03)));
    }

    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if ((abstractC4550MUbA00 instanceof NQE) && (lm3 = ((NQE) abstractC4550MUbA00).A00) != null && 4HX.A04(lm3) == -6019686) {
            CFe cFe = new CFe(lm3.A00);
            ImmutableList immutableListA0A = cFe.A0A("questions", CFd.class);
            ArrayList arrayListA0z = 001.A0z();
            Iterator it = immutableListA0A.iterator();
            while (it.hasNext()) {
                MPU mpuA00 = A00(new LL3(4HW.A1F(it)));
                if (mpuA00 != null) {
                    arrayListA0z.add(mpuA00);
                }
            }
            if (!arrayListA0z.isEmpty()) {
                String strA0E = cFe.A0E("title");
                String strA0E2 = cFe.A0E("subject");
                N5W n5w = new N5W();
                n5w.A01 = strA0E;
                n5w.A00 = strA0E2;
                n5w.A02 = arrayListA0z;
                return C5307Mm5.A03(n5w);
            }
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        if (!(interfaceC6732NTa instanceof N5W)) {
            return null;
        }
        N5W n5w = (N5W) interfaceC6732NTa;
        String str = n5w.A01;
        int length = str != null ? str.length() : 0;
        String str2 = n5w.A00;
        int length2 = length + (str2 != null ? str2.length() : 0);
        int i = 0;
        for (MPU mpu : n5w.A02) {
            int length3 = mpu.A01.A00.length();
            Iterator it = mpu.A04.iterator();
            int length4 = 0;
            while (it.hasNext()) {
                length4 += ((C4853Mck) it.next()).A00.length();
            }
            int i2 = length3 + length4;
            C4853Mck c4853Mck = mpu.A00;
            int length5 = i2 + (c4853Mck != null ? c4853Mck.A00.length() : 0);
            Iterator it2 = mpu.A03.iterator();
            int length6 = 0;
            while (it2.hasNext()) {
                length6 += ((C4853Mck) it2.next()).A00.length();
            }
            i += length5 + length6;
        }
        return Integer.valueOf(length2 + i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public CharSequence DFf(Context context, CGZ cgz) throws 0S4 {
        String strA01;
        csz.A0q(cgz, 0);
        L76 cFe = 4HX.A04(cgz) != -6019686 ? null : new CFe(cgz.A00);
        if (cFe == null) {
            return null;
        }
        String strA0E = cFe.A0E("subject");
        if (strA0E == null || QJX.A19(strA0E)) {
            strA0E = null;
        }
        String strA0E2 = cFe.A0E("title");
        if (strA0E2 == null || QJX.A19(strA0E2)) {
            strA0E2 = null;
        }
        ImmutableList immutableListA0A = cFe.A0A("questions", CFd.class);
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = immutableListA0A.iterator();
        while (it.hasNext()) {
            MPU mpuA00 = A00(new LL3(4HW.A1F(it)));
            if (mpuA00 != null) {
                arrayListA0z.add(mpuA00);
            }
        }
        if (arrayListA0z.isEmpty()) {
            return strA0E2 != null ? strA0E2 : strA0E;
        }
        if (context == null) {
            context = this.A00;
        }
        ArrayList arrayListA0z2 = 001.A0z();
        List listA0x = Dhk.A0x(strA0E, strA0E2);
        if (!listA0x.isEmpty()) {
            arrayListA0z2.add(39B.A01("\n", listA0x));
        }
        int i = 0;
        for (Object obj : arrayListA0z) {
            int i2 = i + 1;
            if (i >= 0) {
                MPU mpu = (MPU) obj;
                ArrayList arrayListA0C = 3Bc.A0C(new String[]{Fv4.A0l(context, Integer.valueOf(i2), A01(mpu.A01), 2132038710)});
                int i3 = 0;
                for (Object obj2 : mpu.A04) {
                    int i4 = i3 + 1;
                    if (i3 >= 0) {
                        arrayListA0C.add(Fv4.A0l(context, i3 < 26 ? String.valueOf((char) (i3 + 65)) : String.valueOf(i3 + 1), A01((C4853Mck) obj2), 2132038709));
                        i3 = i4;
                    }
                }
                arrayListA0z2.add(39B.A01("\n", arrayListA0C));
                i = i2;
            }
            3Bc.A0L();
            throw 0S4.createAndThrow();
        }
        ArrayList arrayListA0C2 = 3Bc.A0C(new String[]{context.getString(2132038708)});
        int i5 = 0;
        for (Object obj3 : arrayListA0z) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            MPU mpu2 = (MPU) obj3;
            Integer numValueOf = Integer.valueOf(i6);
            String strA15 = QJb.A15(", ", "", "", mpu2.A02, L82.A01(118));
            C4853Mck c4853Mck = mpu2.A00;
            if (c4853Mck != null && (strA01 = A01(c4853Mck)) != null && !QJX.A19(strA01)) {
                strA15 = Fv4.A0l(context, strA15, strA01, 2132038706);
            }
            arrayListA0C2.add(Fv4.A0l(context, numValueOf, strA15, 2132038707));
            i5 = i6;
        }
        arrayListA0z2.add(QJb.A14("\n", "", "", arrayListA0C2));
        return QJb.A14("\n\n", "", "", arrayListA0z2);
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N5W) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
