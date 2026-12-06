package X;

import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: X.LkH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2893LkH extends 1NX {
    public C5305Mm2 A00;
    public C5165Mi4 A01;
    public ScheduleMessageViewModel A02;
    public C3246Lpy A03;

    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x0131  */
    public 1Jx render(2Gk r53) {
        Object next;
        boolean z;
        String strA17;
        boolean z2;
        String str;
        6wt r8 = AbstractC1602L6v.A0x(Fv3.A0N(r53));
        r53.A09(-1158166347, 0);
        try {
            C5331Mmb c5331Mmb = (C5331Mmb) 4a9.A01(r53, this.A02.A0A);
            r53.A07();
            r53.A09(-1158166346, 0);
            L9P l9pA00 = AbstractC4943MeD.A00(r53);
            C5165Mi4 c5165Mi4 = this.A01;
            String str2 = c5165Mi4.A0A;
            if (str2 == null) {
                str2 = "";
            }
            Iterator it = c5331Mmb.A04.A01.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                C5165Mi4 c5165Mi5 = (C5165Mi4) next;
                if (c5165Mi5.A01 == c5165Mi4.A01) {
                    String str3 = c5165Mi4.A03;
                    if ((str3.length() > 0 && c5165Mi5.A03.equals(str3)) || (((str = c5165Mi4.A06) != null && str.equals(c5165Mi5.A06)) || c5165Mi5.A05.equals(c5165Mi4.A05))) {
                        break;
                    }
                }
            }
            C5165Mi4 c5165Mi6 = (C5165Mi4) next;
            List list = c5165Mi6 != null ? c5165Mi6.A0C : c5165Mi4.A0C;
            if (c5331Mmb.A0B) {
                z = list.isEmpty();
            }
            Date date = c5331Mmb.A08;
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(date);
            if (calendar2.get(1) == calendar.get(1) && calendar2.get(6) == calendar.get(6)) {
                strA17 = "Today";
            } else {
                strA17 = AbstractC1602L6v.A17("EEE, MMM d", date, Locale.getDefault());
                csz.A0a(strA17);
            }
            int i = c5331Mmb.A01;
            int i2 = c5331Mmb.A02;
            Calendar calendar3 = Calendar.getInstance();
            AbstractC1602L6v.A1V(calendar3, i, i2);
            String strA0p = AbstractC1603L6w.A0p("h:mm a", calendar3, Locale.getDefault());
            String strA04 = AbstractC1605L6y.A04(date, c5331Mmb.A09, c5331Mmb.A0C ? 1 : 0);
            String strA0y = 0SF.A0y(strA17, " at ", strA0p, strA04);
            r53.A09(-1158166345, 0);
            Calendar calendar4 = (Calendar) C6563NMl.A00(r53, c5331Mmb, new Object[]{date}, 97);
            r53.A07();
            r53.A09(-1158166344, 0);
            3Bf r40 = (Yoq) C6563NMl.A00(r53, c5331Mmb, new Object[0], 98);
            r53.A07();
            boolean z3 = c5331Mmb.A0E;
            3Bf.A00((Object) null, Boolean.valueOf(z3), r40);
            String strA0J = z3 ? 2ZT.A0J(r53, strA0y, 2132024067) : 2ZT.A0I(r53, 2132024068);
            if (!QJX.A19(c5331Mmb.A06)) {
                z2 = c5331Mmb.A0D ? false : true;
            }
            20X r4 = 1Rt.A02;
            Float fA0d = 7Bs.A0d();
            1Rt r42 = 2QR.A06(2QR.A07(AbstractC1604L6x.A0L(2H1.A0R(2QL.A0Q(r4, (1S9) null, fA0d, (Float) null, (Float) null), Fv5.A0o()), r8), C6612NOj.A03(this, 74), 0.0f, 0.0f), C6612NOj.A03(this, 75), 0.0f, 0.0f);
            ArrayList arrayListA0z = 001.A0z();
            C3246Lpy c3246Lpy = this.A03;
            if (c3246Lpy != null) {
                arrayListA0z.add(c3246Lpy);
            }
            1Rt r7 = 2QL.A0Q(r4, (1S9) null, fA0d, fA0d, (Float) null);
            NOY noy = new NOY(l9pA00, this, c5331Mmb, str2, strA17, strA0p, strA04, calendar4, list, r40, z);
            long jA07 = ANS.A07();
            arrayListA0z.add(AbstractC5327MmX.A04(r53, r7, noy, jA07, jA07));
            long jA0G = 2J6.A0G();
            1Rt r9 = ANS.A0P(Fv6.A0O(r4, jA0G), jA0G);
            ArrayList arrayListA0z2 = 001.A0z();
            Integer num = 0Rv.A01;
            Integer num2 = 0Rv.A00;
            C6563NMl c6563NMlA03 = C6563NMl.A03(this, 96);
            Integer numA0w = AbstractC1600L6t.A0w();
            arrayListA0z2.add(new C3485Ltp(null, null, null, null, null, null, null, null, strA0J, num, num2, num2, numA0w, numA0w, c6563NMlA03, z2, false));
            arrayListA0z.add(new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r42, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r53.A07();
            throw th;
        }
    }
}
