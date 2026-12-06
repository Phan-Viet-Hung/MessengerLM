package X;

import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHH extends AbstractC3495Ltz {
    public final MD6 A00;
    public final ME0 A01;
    public final 1PX A02;
    public final String A03;

    public LHH(MD6 md6, ME0 me0, 1PX r4, String str) {
        super("FDSProgressBar");
        this.A02 = r4;
        this.A03 = str;
        this.A00 = md6;
        this.A01 = me0;
    }

    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r25, MM5 mm5) {
        boolean zA1Q = 18m.A1Q(r25, mm5);
        r25.A09(-1515122557, 0);
        try {
            69D r0 = 69D.A10;
            1PS r9 = r25.A0D;
            long jA0B = AbstractC5343Mmn.A0B(r0, r9, r25);
            r25.A09(-1515122556, 0);
            ME0 me0 = this.A01;
            int iA04 = AbstractC5343Mmn.A04(me0.containerColor, r9, r25);
            4MF r8 = mm5.A00();
            float fA03 = r8.A03(this.A00.height);
            String str = this.A03;
            1PW r12 = r9.A0E;
            1PX r3 = this.A02;
            1Rt r13 = 2Jv.A07(2Jv.A09(2Jv.A0B(20Y.A0f(20Y.A0G(Fv9.A0N(1Rt.A02, jA0B), iA04), false), zA1Q), "android.widget.ProgressBar"), AbstractC1604L6x.A0g(str, r12.A0C(2132023779, 001.A1Y((int) (1Zw.A02(AbstractC1602L6v.A05(r3)) * 100.0f)))));
            ArrayList arrayListA0z = 001.A0z();
            int iA08 = r8.A08(4MH.A0i);
            csz.A0q(str, 0);
            C3655Lwb c3655Lwb = new C3655Lwb();
            c3655Lwb.A04 = str;
            c3655Lwb.A03 = r3;
            c3655Lwb.A00 = fA03;
            c3655Lwb.A01 = iA08;
            c3655Lwb.A02 = me0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3655Lwb);
            return new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r25.A07();
            throw th;
        }
    }
}
