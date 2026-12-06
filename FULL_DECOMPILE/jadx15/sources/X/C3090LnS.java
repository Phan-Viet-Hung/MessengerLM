package X;

import android.text.SpannableString;
import android.view.View;
import com.meta.metaai.imagine.model.PopoverParams;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LnS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3090LnS extends 1NX {
    public C1745LCx A00;
    public Function0 A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public 1Jx render(2Gk r31) {
        SpannableString spannableStringA0I;
        csz.A0q(r31, 0);
        r31.A09(890160148, 0);
        try {
            C1745LCx c1745LCx = this.A00;
            C3944M5j c3944M5j = (C3944M5j) 4a9.A01(r31, c1745LCx.A0I);
            r31.A07();
            r31.A09(890160149, 0);
            C5150Mhp c5150Mhp = (C5150Mhp) 4a9.A01(r31, c1745LCx.A0J);
            r31.A07();
            r31.A09(890160150, 0);
            C6556NMe c6556NMeA02 = C6556NMe.A02(r31, 96);
            Object[] objArr = 1OA.A00;
            2Vu r11 = Fv5.A0I(r31, c6556NMeA02, objArr);
            r31.A09(890160151, 0);
            L9P l9pA00 = AbstractC4943MeD.A00(r31);
            Object objA0L = r31.A0D.A0L(NR8.class);
            C6024MzY c6024MzY = objA0L instanceof C6024MzY ? (C6024MzY) objA0L : null;
            r31.A09(890160152, 0);
            PopoverParams popoverParams = c1745LCx.A07;
            boolean z = popoverParams != null ? popoverParams.A01 : false;
            View view = c6024MzY != null ? c6024MzY.B1j().mView : null;
            if (popoverParams == null || (spannableStringA0I = popoverParams.A00) == null) {
                spannableStringA0I = AbstractC1600L6t.A0I("");
            }
            MTA.A00(spannableStringA0I, view, r31, r11, C6556NMe.A02(r11, 94), z);
            r31.A07();
            r31.A09(890160153, 0);
            2Vu r12 = C6564NMm.A03(r31, objArr, 11);
            r31.A09(890160154, 0);
            2Vu r9 = ANR.A0U(r31, C6556NMe.A02(r31, 95), objArr);
            r31.A09(890160155, 0);
            2Vw.A00(r31, new Fvu(126, r9, r31, r12), new Object[]{Unit.INSTANCE});
            long j = Fv8.A1W(r31, r12) ? 9221401712017801216L : ((1S9) r9.getValue()).A00;
            20X r18 = 1Rt.A02;
            1Rt r20 = 2H1.A0R(2H1.A00(r18), 1S9.A06(j));
            ArrayList arrayListA0z = 001.A0z();
            boolean z2 = this.A03;
            boolean z3 = !c1745LCx.A0N;
            boolean z4 = this.A05;
            boolean z5 = this.A02;
            float f = c3944M5j.A00;
            boolean z6 = this.A07;
            boolean z7 = this.A04;
            boolean z8 = this.A06;
            boolean z9 = c1745LCx.A0K;
            1Rt r16 = 2QL.A0Q(r18, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            L95 l95 = new L95(26, r31, c3944M5j, this);
            C6613NOk c6613NOkA04 = C6613NOk.A04(this, 29);
            csz.A0m(l9pA00);
            C3575LvI c3575LvI = new C3575LvI();
            c3575LvI.A03 = c3944M5j;
            c3575LvI.A08 = z2;
            c3575LvI.A0B = z3;
            c3575LvI.A0C = z4;
            c3575LvI.A07 = z5;
            c3575LvI.A00 = f;
            c3575LvI.A0D = z6;
            c3575LvI.A05 = l95;
            c3575LvI.A04 = c6613NOkA04;
            c3575LvI.A02 = l9pA00;
            c3575LvI.A09 = z7;
            c3575LvI.A01 = r16;
            c3575LvI.A0A = z8;
            c3575LvI.A06 = z9;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3575LvI);
            if (z4) {
                String strA0I = z7 ? 2ZT.A0I(r31, 2132029377) : null;
                1Rt r10 = 2QL.A0Q(AbstractC1604L6x.A0H(r18), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
                long jA0G = 2J6.A0G();
                1Rt r13 = Fv6.A0M(Fv6.A0O(r10, jA0G), jA0G);
                Function0 function0 = this.A01;
                C6615NOm c6615NOmA04 = C6615NOm.A04(l9pA00, this, 65);
                csz.A0q(c5150Mhp, 1);
                C3464LtU c3464LtU = new C3464LtU();
                c3464LtU.A04 = c3944M5j;
                c3464LtU.A03 = c5150Mhp;
                c3464LtU.A01 = l9pA00;
                c3464LtU.A0B = false;
                c3464LtU.A05 = null;
                c3464LtU.A06 = strA0I;
                c3464LtU.A00 = r13;
                c3464LtU.A08 = c6615NOmA04;
                c3464LtU.A09 = false;
                c3464LtU.A0A = z8;
                c3464LtU.A07 = function0;
                c3464LtU.A02 = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3464LtU);
            } else {
                Function0 function1 = this.A01;
                if (function1 != null) {
                    C2634Lg5 c2634Lg5 = new C2634Lg5();
                    c2634Lg5.A00 = function1;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c2634Lg5);
                }
            }
            return new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r31.A07();
            throw th;
        }
    }
}
