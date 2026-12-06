package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LmQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3026LmQ extends 1NX {
    public int A00;
    public 1Rt A01;
    public C5305Mm2 A02;
    public C4377MNe A03;
    public C5165Mi4 A04;
    public Function0 A05;

    /* JADX WARN: Code duplicated, block: B:37:0x0278  */
    /* JADX WARN: Code duplicated, block: B:39:0x027c  */
    public 1Jx render(2Gk r56) {
        String strA0J;
        20X r4;
        GZk gZk;
        CharSequence charSequence;
        String strA0o;
        int i;
        Integer num;
        csz.A0q(r56, 0);
        C5165Mi4 c5165Mi4 = this.A04;
        Integer num2 = c5165Mi4.A01;
        Integer num3 = 0Rv.A00;
        if (num2 == num3) {
            String str = c5165Mi4.A02;
            if (str.length() > 0) {
                strA0J = 2ZT.A0J(r56, str, 2132024076);
            } else {
                strA0J = c5165Mi4.A0A;
                if (strA0J == null) {
                    strA0J = c5165Mi4.A05;
                }
            }
        } else {
            strA0J = c5165Mi4.A0A;
            if (strA0J == null) {
                strA0J = c5165Mi4.A05;
            }
        }
        2JS r42 = 2JS.A04;
        1Rt r1 = this.A01;
        long jA09 = 2J6.A09();
        1Rt r37 = C6612NOj.A01(2H1.A0V(r1, 1S9.A06(jA09)), this, 70);
        ArrayList arrayListA0z = 001.A0z();
        C5165Mi4 c5165Mi5 = this.A04;
        String str2 = c5165Mi5.A09;
        if (str2 == null || !((num = c5165Mi5.A01) == num3 || num == 0Rv.A01)) {
            String str3 = c5165Mi5.A07;
            if (str3 != null) {
                2JR r50 = 2JR.A03;
                r4 = 1Rt.A02;
                1Rt r7 = Fv5.A0W(r4, 2J6.A0B());
                int i2 = this.A00;
                List list = iPU.A00;
                1Rt r44 = Fv7.A0R(new G2i(0, 0, 0, 0, true), 20Y.A02(new GradientDrawable(GradientDrawable.Orientation.TL_BR, (int[]) list.get(MQV.A00(i2, list.size()))), r7));
                ArrayList arrayListA0z2 = 001.A0z();
                charSequence = null;
                arrayListA0z2.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2d, MGV.A02, GqK.A00, str3, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                gZk = new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, r50, (5tT) null, (String) null, arrayListA0z2, false);
            } else {
                r4 = 1Rt.A02;
                1Rt r17 = Fv7.A0R(new G2i(0, 0, 0, 0, true), AbstractC5346Mmq.A0H(r56, Fv5.A0W(r4, 2J6.A0B()), MGY.A1u, null));
                Integer num4 = c5165Mi5.A01;
                7HS r8 = (num4 == 0Rv.A0C || num4 == 0Rv.A0N) ? 7HS.A0U : 7HS.A0n;
                2JR r23 = 2JR.A03;
                ArrayList arrayListA0z3 = 001.A0z();
                AbstractC1601L6u.A1R(Fv5.A0W(r4, 2J6.A0H()), r8, AbstractC5346Mmq.A0N(r56, MGY.A2n, null), arrayListA0z3);
                charSequence = null;
                gZk = new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, r23, (5tT) null, (String) null, arrayListA0z3, false);
            }
        } else {
            Fqo fqoA04 = 8f3.A04(str2, (java.util.Map) null);
            8f6 r19 = 8f6.A05;
            r4 = 1Rt.A02;
            charSequence = null;
            gZk = new GZk((ColorFilter) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, r19, fqoA04, (1Jx) null, Fv5.A0W(r4, 2J6.A0B()), (MC9) null, (CharSequence) null, (Object) null, "NotableEventItemComponent", (Function1) null, 0, true, false, true, false, false);
        }
        1Rt r45 = 2H1.A0I(2QL.A0Q(r4, (1S9) null, AbstractC1604L6x.A0a(gZk, arrayListA0z), (Float) null, (Float) null), Fv5.A0l());
        ArrayList arrayListA0z4 = 001.A0z();
        MGV mgv = MGV.A0l;
        MGY mgy = MGY.A2d;
        1QN r18 = 1QN.A07;
        1RT r20 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z4.add(new C3489Ltt(null, null, null, r18, null, r20, mgy, mgv, gqK, strA0J, charSequence, null, null, null, null, 2, 0, 0, false, false, false, false));
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.A04.A00;
        int i3 = (int) ((j - jCurrentTimeMillis) / 86400000);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEEE, MMM d", Fv8.A14());
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        String str4 = simpleDateFormat.format(calendar.getTime());
        if (i3 > 0) {
            if (i3 == 1) {
                i = 2132029750;
            } else {
                int i4 = 2132024074;
                if (i3 >= 14) {
                    i4 = 2132024075;
                    i3 /= 7;
                }
                strA0o = Fv4.A0o(r56, i3, i4);
            }
            arrayListA0z4.add(new C3489Ltt(null, null, ANS.A0P(r4, 2J6.A0d(2)), r18, null, r20, MGY.A2p, MGV.A0A, gqK, 0SF.A0o(str4, " · ", strA0o), charSequence, null, null, null, null, 1, 0, 0, false, false, false, false));
            arrayListA0z.add(new 2IP(r45, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            AbstractC1601L6u.A1R(Fv6.A0V(Fv5.A0W(r4, 2J6.A0G()), jA09), 7HS.A0y, AbstractC5346Mmq.A0N(r56, MGY.A2n, null), arrayListA0z);
            return AbstractC1600L6t.A0c(new 2JV(r37, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), r4, AbstractC1601L6u.A0m(), C6612NOj.A03(this, 71), null);
        }
        i = 2132029749;
        strA0o = 2ZT.A0I(r56, i);
        arrayListA0z4.add(new C3489Ltt(null, null, ANS.A0P(r4, 2J6.A0d(2)), r18, null, r20, MGY.A2p, MGV.A0A, gqK, 0SF.A0o(str4, " · ", strA0o), charSequence, null, null, null, null, 1, 0, 0, false, false, false, false));
        arrayListA0z.add(new 2IP(r45, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        AbstractC1601L6u.A1R(Fv6.A0V(Fv5.A0W(r4, 2J6.A0G()), jA09), 7HS.A0y, AbstractC5346Mmq.A0N(r56, MGY.A2n, null), arrayListA0z);
        return AbstractC1600L6t.A0c(new 2JV(r37, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), r4, AbstractC1601L6u.A0m(), C6612NOj.A03(this, 71), null);
    }
}
