package X;

import android.content.Context;
import android.graphics.RectF;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Loz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3185Loz extends 1NX {
    public RectF A00;
    public 1Rt A01;
    public Float A02;
    public String A03;
    public List A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    /* JADX WARN: Code duplicated, block: B:6:0x0038  */
    public 1Jx render(2Gk r88) {
        float fFloatValue;
        2JV r23;
        boolean z = false;
        csz.A0q(r88, 0);
        ewE ewe = null;
        Fqo fqoA04 = 8f3.A04(this.A03, (java.util.Map) null);
        MGT mgt = MGT.A0I;
        long jA07 = AbstractC5346Mmq.A07(r88, mgt);
        1PS r14 = r88.A0D;
        Context context = r14.A0B;
        int iFzs = 7Bs.A0D(context).widthPixels - r88.Fzs(2J6.A0J());
        Float f = this.A02;
        if (f != null) {
            fFloatValue = f.floatValue();
            if (fFloatValue <= 0.0f) {
                fFloatValue = 1.0f;
            }
        } else {
            fFloatValue = 1.0f;
        }
        2JS r74 = 2JS.A04;
        2JR r75 = 2JR.A03;
        1Rt r70 = 2H1.A0B(2H1.A0V(this.A01, Fv6.A0t()), Fv5.A06(iFzs));
        ArrayList arrayListA0z = 001.A0z();
        20X r1 = 1Rt.A02;
        1Rt r60 = 20Y.A0d(Fv4.A0M(new G2i((int) (AbstractC5346Mmq.A00(r88, mgt) * 18m.A00(context))), 2QL.A0U(AbstractC1604L6x.A0I(r1, 100.0f, fFloatValue), 2ZX.A03)), true);
        ArrayList arrayListA0z2 = 001.A0z();
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        if (this.A0G || this.A0I) {
            r23 = AbstractC1600L6t.A0P();
        } else {
            long jA08 = AbstractC5346Mmq.A08(r88, MGW.A0B);
            long jA0B = 2J6.A0B();
            MGY mgy = MGY.A3d;
            MGY mgy2 = MGY.A3e;
            1Rt r49 = 2QL.A06(Fv5.A0Q(r1, 100.0f));
            ArrayList arrayListA0z3 = 001.A0z();
            boolean z2 = this.A0E;
            if (z2 || this.A0D || this.A0H) {
                1Rt r38 = Fv8.A0V(2QL.A06(r1), 2J6.A0E());
                ArrayList arrayListA0z4 = 001.A0z();
                if (z2) {
                    arrayListA0z4.add(new C3572LvF(Fv5.A0W(r1, jA08), AbstractC1604L6x.A0J(r1, jA0B), 7HS.A22, mgy2, mgy, ewe, ewe, C6612NOj.A03(this, 7), 3808, z));
                }
                boolean z3 = this.A0D;
                if (z3) {
                    arrayListA0z4.add(new C3572LvF(Fv5.A0W(r1, jA08), AbstractC1604L6x.A0J(r1, jA0B), 7HS.A1l, mgy2, mgy, ewe, ewe, C6612NOj.A03(this, 8), 3808, z));
                }
                if (this.A0H && !z3) {
                    arrayListA0z4.add(new C3572LvF(Fv5.A0W(r1, jA08), Fv5.A0W(r1, jA0B), 7HS.A1n, mgy2, mgy, ewe, ewe, C6612NOj.A03(this, 9), 3808, z));
                }
                arrayListA0z3.add(new 2JV(r38, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            }
            if (this.A0F) {
                1Rt r39 = Fv8.A0T(2QL.A06(r1), 2J6.A0E());
                ArrayList arrayListA0z5 = 001.A0z();
                arrayListA0z5.add(new C3572LvF(Fv5.A0W(r1, jA08), Fv5.A0W(r1, jA0B), 7HS.A1x, mgy2, mgy, ewe, "unified_intent_report_button", L89.A00(r14, this, r88, 84), 1760, z));
                arrayListA0z3.add(new 2JV(r39, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            }
            r23 = new 2JV(r49, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
        }
        boolean z4 = this.A0G;
        InterfaceC6691NRl interfaceC6691NRl = z4 ? C6205N6j.A00 : C6206N6k.A00;
        Function1 function1 = this.A0B;
        arrayListA0z2.add(new C3579LvM(scaleType, fqoA04, r23, Fv5.A0Q(r1, 100.0f), interfaceC6691NRl, null, function1 != null ? new ewE(C6612NOj.A03(function1, 10)) : null, null, null, null, null, null, C6612NOj.A03(fqoA04, 11), 150, jA07, true, false, false));
        List list = this.A04;
        if (!list.isEmpty() && !z4) {
            RectF rectF = this.A00;
            Function1 function2 = this.A0C;
            1Rt r0 = Fv5.A0Q(Fv8.A0V(2QL.A06(r1), ANS.A07()), 100.0f);
            C2879Lk3 c2879Lk3 = new C2879Lk3();
            c2879Lk3.A02 = list;
            c2879Lk3.A00 = rectF;
            c2879Lk3.A03 = function2;
            c2879Lk3.A01 = r0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c2879Lk3);
        }
        arrayListA0z.add(new 2IP(r60, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r70, (1S9) null, (1S9) null, (2JS) null, r74, r75, (5tT) null, (String) null, arrayListA0z, false);
    }
}
