package X;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import java.util.ArrayList;
import java.util.BitSet;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LrV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3341LrV extends 1NX {
    public final TimeAnimator A00;
    public final ValueAnimator A01;
    public final MM6 A02;
    public final Function0 A03;
    public final Function0 A04;

    public C3341LrV(MM6 mm6, Function0 function0, Function0 function1) {
        csz.A0o(function0);
        this.A02 = mm6;
        this.A04 = function0;
        this.A03 = function1;
        this.A01 = ValueAnimator.ofArgb(-14652379, -7835648, -7399905);
        this.A00 = new TimeAnimator();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    public 1Jx render(2Gk r45) {
        boolean z;
        csz.A0q(r45, 0);
        r45.A09(280045845, 0);
        try {
            Drawable drawableA07 = Fv6.A07(r45, C6557NMf.A02(r45, 59), new Object[0]);
            r45.A09(280045846, 0);
            MM6 mm6 = this.A02;
            1PX r2 = Fv4.A0K(r45, Long.valueOf(mm6.A00()));
            r45.A09(280045847, 0);
            1PX r14 = 4qk.A00(r45, r2, C6610NOh.A03(this, 83));
            r45.A07();
            if (!mm6.A03) {
                z = mm6.A00.A05 == 0;
            }
            r45.A09(280045848, 0);
            2Vw.A00(r45, new C6524NKy(1, r2, this, z), new Object[]{Boolean.valueOf(z)});
            r45.A07();
            2JS r37 = 2JS.A04;
            20X r15 = 1Rt.A02;
            1Rt r33 = C6610NOh.A00(2H1.A0W(r15, Fv5.A0l()), this, 81);
            ArrayList arrayListA0z = 001.A0z();
            Integer num = 0Rv.A0N;
            String str = mm6.A02;
            Integer num2 = 0Rv.A00;
            C5078Mgb c5078MgbA00 = C5078Mgb.A00(str, null, num2);
            1js r18 = 1js.A09;
            String str2 = mm6.A01;
            arrayListA0z.add(new LHX(Layout.Alignment.ALIGN_NORMAL, r18, null, r18, L78.A03(L78.A00, 7Bs.A0d(), null), null, c5078MgbA00, str2 != null ? new C2454LcL(str2, 0Rv.A01) : null, MBF.ON_SURFACE, null, null, null, num, num2, false, true));
            1PS r8 = r45.A0D;
            C3742Ly1 c3742Ly1 = new C3742Ly1();
            C2560Lej c2560Lej = new C2560Lej(c3742Ly1, r8, 0);
            String[] strArr = {"durationMs"};
            c2560Lej.A03 = strArr;
            BitSet bitSetA0y = Fv3.A0y(1);
            c2560Lej.A02 = bitSetA0y;
            c2560Lej.A00 = c3742Ly1;
            c2560Lej.A01 = r8;
            bitSetA0y.clear();
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c3742Ly1.A00 = r2;
            bitSetA0y.set(0);
            3DF.A05(bitSetA0y, strArr, 1);
            C3742Ly1 c3742Ly2 = c2560Lej.A00;
            c3742Ly2.A01 = new 1PX[]{c3742Ly2.A00};
            c2560Lej.A0B();
            arrayListA0z.add(c3742Ly2);
            2KG r5 = 2KB.A04(r8);
            2Ii.A00(r5, 2H1.A0G(C6610NOh.A00(r15, this, 82), Fv5.A0t()));
            r5.A26(drawableA07);
            r5.A23(-1);
            r5.A1c(2J8.A02, 8.0f);
            r5.A0S(16.0f);
            r5.A0f(16.0f);
            Fv7.A1H(r5, arrayListA0z);
            return new 8ep((Drawable) null, new 2JV(r33, (1S9) null, (1S9) null, (1S9) null, r37, r37, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), r14, r15, Fv5.A0m(), 1S9.A06(2J6.A07()), (1S9) null, (1S9) null, (1S9) null, (String) null, -1, Integer.MIN_VALUE, 922746880, 50331648, true, false, false, false, false);
        } catch (Throwable th) {
            r45.A07();
            throw th;
        }
    }
}
