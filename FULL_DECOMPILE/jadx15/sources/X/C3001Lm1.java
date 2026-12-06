package X;

import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lm1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3001Lm1 extends 1NX {
    public FbUserSession A00;
    public 1PX A01;
    public 1PX A02;
    public 1PX A03;
    public Function0 A04;
    public Function1 A05;

    public 1Jx render(2Gk r66) {
        csz.A0q(r66, 0);
        r66.A09(-823726670, 0);
        try {
            1js r2 = 1js.A18;
            1PS r3 = r66.A0D;
            int iA04 = AbstractC5343Mmn.A04(r2, r3, r66);
            r66.A09(-823726669, 0);
            int iA05 = AbstractC5343Mmn.A04(1js.A1g, r3, r66);
            r66.A09(-823726668, 0);
            GradientDrawable gradientDrawableA09 = Fv6.A09(r66, new NMB(iA04, 12), new Object[]{Integer.valueOf(iA04)});
            2JS r39 = 2JS.A04;
            2JR r40 = 2JR.A03;
            20X r4 = 1Rt.A02;
            long jA09 = 2J6.A09();
            1Rt r55 = 20Y.A0c(Fv6.A0S(r4, jA09), false);
            ArrayList arrayListA0z = 001.A0z();
            1PX r7 = this.A02;
            1PX r5 = this.A01;
            FbUserSession fbUserSession = this.A00;
            Function1 function1 = this.A05;
            Function0 function0 = this.A04;
            long jA0L = 2J6.A0L();
            1Rt r45 = 20Y.A0R(20Y.A0c(20Y.A0b(Fv4.A0S(r4, jA0L), false), false), "status_bubble_trash_drop_target");
            ArrayList arrayListA0z2 = 001.A0z();
            1Rt r21 = 20Y.A0c(Fv4.A0N(r7, Fv4.A0S(r4, jA0L)), false);
            ArrayList arrayListA0z3 = 001.A0z();
            ady adyVar = ady.ALe;
            EnumC4250MHz enumC4250MHz = EnumC4250MHz.OUTLINE;
            MDS mds = MDS.A03;
            EnumC4104MBy enumC4104MBy = EnumC4104MBy.SECONDARY;
            C5087Mgl c5087Mgl = new C5087Mgl(2ZT.A0I(r66, 2132038378), L82.A01(22));
            Integer num = 0Rv.A00;
            arrayListA0z3.add(new LHK(adyVar, enumC4250MHz, mds, enumC4104MBy, null, c5087Mgl, num, false));
            1Rt r35 = 20Y.A02(gradientDrawableA09, AbstractC1601L6u.A0S(r5, AbstractC1605L6y.A03(r4)));
            ArrayList arrayListA0z4 = 001.A0z();
            1Rt r6 = Fv4.A0S(r4, jA0L);
            7Bs.A17(0, fbUserSession, function1, function0);
            C3683Lx3 c3683Lx3 = new C3683Lx3();
            c3683Lx3.A01 = fbUserSession;
            c3683Lx3.A00 = iA05;
            c3683Lx3.A04 = function1;
            c3683Lx3.A03 = function0;
            c3683Lx3.A02 = r6;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z4.add(c3683Lx3);
            arrayListA0z3.add(new 2IP(r35, (1S9) null, (1S9) null, (2JS) null, r39, r40, (5tT) null, (String) null, arrayListA0z4, false));
            arrayListA0z2.add(new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, r39, r40, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z.add(new 2IP(r45, (1S9) null, (1S9) null, (2JS) null, r39, r40, (5tT) null, (String) null, arrayListA0z2, false));
            1Rt r8 = AbstractC1601L6u.A0S(this.A03, ANS.A0P(r4, jA09));
            ArrayList arrayListA0z5 = 001.A0z();
            arrayListA0z5.add(new LHX(Layout.Alignment.ALIGN_NORMAL, null, null, null, null, C5072MgU.A00(r66, 2132038379), null, null, MBF.ON_SURFACE, null, null, null, 0Rv.A0N, num, false, true));
            arrayListA0z.add(new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            return new 2IP(r55, (1S9) null, (1S9) null, (2JS) null, r39, r40, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r66.A07();
            throw th;
        }
    }
}
