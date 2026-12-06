package X;

import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lsi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3416Lsi extends 1NX {
    public 1js A00;
    public 1PX A01;
    public 1PX A02;
    public List A03;
    public List A04;
    public Function0 A05;
    public Function1 A06;
    public Function1 A07;

    public static final boolean A03(MotionEvent motionEvent, 2np r4, 2np r5, Function0 function0, int i) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            r4.A03(Float.valueOf(motionEvent.getRawY()));
            r5.A02();
        } else if (actionMasked == 2 && !Fv7.A1a(r5) && motionEvent.getRawY() - AbstractC1602L6v.A06(r4) > i) {
            r5.A01();
            function0.invoke();
            return true;
        }
        return false;
    }

    public 1Jx render(2Gk r44) {
        1PS r8 = Fv3.A0N(r44);
        float fA00 = 18m.A00(r8.A0B);
        r44.A09(723445363, 0);
        try {
            int iA04 = AbstractC5343Mmn.A04(this.A00, r8, r44);
            r44.A09(723445364, 0);
            GradientDrawable gradientDrawableA09 = Fv6.A09(r44, new C6513NKn(fA00, iA04, 6), new Object[]{Integer.valueOf(iA04)});
            r44.A09(723445365, 0);
            int iA05 = AbstractC5343Mmn.A04(1js.A0L, r8, r44);
            r44.A09(723445366, 0);
            GradientDrawable gradientDrawableA010 = Fv6.A09(r44, new C6513NKn(fA00, iA05, 5), new Object[]{Integer.valueOf(iA05)});
            r44.A09(723445367, 0);
            2np r11 = L7B.A01(r44, 62);
            r44.A09(723445368, 0);
            2np r10 = L7B.A01(r44, 61);
            r44.A09(723445369, 0);
            2np r2 = Fv3.A0Q(r44, C6559NMh.A02(r44, 96));
            20X r9 = 1Rt.A02;
            1Rt r33 = 20Y.A0W(20Y.A0U(20Y.A02(gradientDrawableA09, 5H5.A00(this.A01, 5H5.A06(this.A02, r9))), L8U.A00(r10, r2, this, r11, 33)), L8U.A00(r10, r2, this, r11, 34));
            2JS r27 = 2JS.A04;
            ArrayList arrayListA0z = 001.A0z();
            1Rt r23 = C6611NOi.A01(Fv7.A0a(AbstractC1603L6w.A0J(Fv4.A0Q(r9, 64), 2J6.A09()), 2ZT.A0I(r44, 2132038370)), this, 60);
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(new 2JV(20Y.A02(gradientDrawableA010, Fv5.A0U(2H1.A0E(r9, 2J6.A0B()), 4)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            arrayListA0z.add(new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, r27, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            List list = this.A03;
            List list2 = this.A04;
            Function1 function1 = this.A07;
            Function1 function2 = this.A06;
            4HX.A0z(0, 1, list, list2, function1);
            csz.A0q(function2, 4);
            C3359Lrn c3359Lrn = new C3359Lrn();
            c3359Lrn.A01 = list;
            c3359Lrn.A02 = list2;
            c3359Lrn.A00 = 6;
            c3359Lrn.A04 = function1;
            c3359Lrn.A03 = function2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3359Lrn);
            return new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, r27, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r44.A07();
            throw th;
        }
    }
}
