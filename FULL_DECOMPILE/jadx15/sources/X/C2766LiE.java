package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: X.LiE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2766LiE extends 1NX {
    public Sba A00;
    public MigColorScheme A01;
    public Locale A02;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:11:0x00a1  */
    public 1Jx render(2Gk r48) throws 0Up {
        String strA0I;
        int i;
        MigColorScheme migColorScheme;
        TextUtils.TruncateAt truncateAt;
        Layout.Alignment alignment;
        5dD r20;
        2QN r24;
        20X r16 = Fv3.A0S(r48, 0);
        1Rt r8 = 2H1.A02(r16);
        long jA0W = 2J6.A0W();
        long jA0d = 2J6.A0d(10);
        Sba sba = this.A00;
        C5780MvQ c5780MvQ = C5780MvQ.A00;
        1Rt r12 = 2H1.A0w(r8, 1S9.A06(jA0W), 1S9.A06(jA0d), 1S9.A06(jA0W), 1S9.A06(Fv3.A04(csz.areEqual(sba, c5780MvQ) ? 18 : 10)));
        ArrayList arrayListA0z = 001.A0z();
        Sba sba2 = this.A00;
        if (!csz.areEqual(sba2, c5780MvQ)) {
            if (csz.areEqual(sba2, C5781MvR.A00)) {
                i = 2132030803;
            } else {
                if (!(sba2 instanceof C2541LeP)) {
                    throw 18k.A1A();
                }
                C2541LeP c2541LeP = (C2541LeP) sba2;
                Locale locale = this.A02;
                boolean zA1Q = 18m.A1Q(c2541LeP, locale);
                Calendar calendar = Calendar.getInstance();
                calendar.clear();
                calendar.set(c2541LeP.A01, c2541LeP.A00, zA1Q ? 1 : 0);
                strA0I = Fv6.A14("MMMM y", locale).format(new Date(calendar.getTimeInMillis()));
                csz.A0a(strA0I);
            }
            20V r27 = 20V.A0E;
            migColorScheme = this.A01;
            2QF r25 = 2QF.A0C;
            1Rt r22 = 2Jv.A0A(2H1.A02(r16), true);
            truncateAt = TextUtils.TruncateAt.END;
            alignment = Layout.Alignment.ALIGN_NORMAL;
            r20 = 1VA.A03;
            r24 = 2QN.A04;
            arrayListA0z.add(new 2QO(alignment, truncateAt, r20, (5nA) null, r22, (2Qs) null, r24, r25, (5Dq) null, r27, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            if (csz.areEqual(sba, c5780MvQ)) {
                String strA0I2 = 2ZT.A0I(r48, 2132030802);
                arrayListA0z.add(new 2QO(alignment, truncateAt, r20, (5nA) null, 2H1.A02(r16), (2Qs) null, r24, 2QF.A0F, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA0I2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            }
            return new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        }
        i = 2132030801;
        strA0I = 2ZT.A0I(r48, i);
        20V r28 = 20V.A0E;
        migColorScheme = this.A01;
        2QF r26 = 2QF.A0C;
        1Rt r23 = 2Jv.A0A(2H1.A02(r16), true);
        truncateAt = TextUtils.TruncateAt.END;
        alignment = Layout.Alignment.ALIGN_NORMAL;
        r20 = 1VA.A03;
        r24 = 2QN.A04;
        arrayListA0z.add(new 2QO(alignment, truncateAt, r20, (5nA) null, r23, (2Qs) null, r24, r26, (5Dq) null, r28, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
        if (csz.areEqual(sba, c5780MvQ)) {
            String strA0I3 = 2ZT.A0I(r48, 2132030802);
            arrayListA0z.add(new 2QO(alignment, truncateAt, r20, (5nA) null, 2H1.A02(r16), (2Qs) null, r24, 2QF.A0F, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA0I3, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
        }
        return new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
