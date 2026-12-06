package X;

import android.view.View;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LgW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2660LgW extends 1NX {
    public View.OnClickListener A00;
    public boolean A01;

    public 1Jx render(2Gk r30) {
        long jA0E;
        20X r2 = Fv3.A0S(r30, 0);
        ArrayList arrayListA0z = 001.A0z();
        boolean z = this.A01;
        if (z) {
            jA0E = 2J6.A0E();
        } else {
            C3205LpJ c3205LpJ = new C3205LpJ();
            c3205LpJ.A00 = false;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3205LpJ);
            jA0E = 2J6.A0H();
        }
        1Rt r10 = 20Y.A0S(2H1.A0m(r2, 1S9.A06(jA0E), Fv7.A0x(z ? 14 : 18)), "privacy_policy_component");
        2JS r15 = 2JS.A04;
        ArrayList arrayListA0z2 = 001.A0z();
        ady adyVar = ady.A0k;
        EnumC4250MHz enumC4250MHz = EnumC4250MHz.FILLED;
        EnumC4248MHx enumC4248MHx = EnumC4248MHx.SIZE_16;
        1js r20 = 1js.A01;
        L79 l79 = L78.A00;
        arrayListA0z2.add(new C1834LHb(adyVar, enumC4248MHx, enumC4250MHz, r20, (L78) l79.A0N("android.widget.ImageView").A0F(null, 20Y.A0f(r2, true)).A0G(2ZT.A0I(r30, 2132017363)), false));
        arrayListA0z2.add(new FDSText(1js.A0E, L78.A02(l79, null, null, Fv5.A0l(), null, null, null).A0R(C6610NOh.A03(this, 72)), !z ? 5Hc.A09 : 5Hc.A0K, null, null, 2ZT.A0I(r30, 2132017362)));
        arrayListA0z.add(new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
