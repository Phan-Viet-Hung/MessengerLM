package X;

import android.view.View;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lfh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2610Lfh extends 1NX {
    public View.OnClickListener A00;

    public 1Jx render(2Gk r14) {
        csz.A0q(r14, 0);
        9A6 r3 = Fv3.A0Z();
        1PS r2 = r14.A0D;
        AbstractC5343Mmn.A0H(r3, 1js.A0M, r2);
        AbstractC1601L6u.A1F(r3, 4MF.A01(r2), 4MH.A0l, r2);
        1Rt r4 = C6610NOh.A00(20Y.A0S(2H1.A0n(20Y.A02(r3, 1Rt.A02), Fv6.A0r(), Fv6.A0t(), Fv5.A0l()), "north_star_overflow_menu_privacy_policy_component"), this, 71);
        ArrayList arrayListA0z = 001.A0z();
        View.OnClickListener onClickListener = this.A00;
        C2660LgW c2660LgW = new C2660LgW();
        c2660LgW.A00 = onClickListener;
        c2660LgW.A01 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c2660LgW);
        return new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
