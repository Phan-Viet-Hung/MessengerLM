package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.FDSButton;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: renamed from: X.Ll9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2947Ll9 extends 1NX {
    public View.OnTouchListener A00;
    public FbUserSession A01;
    public Uag A02;
    public String A03;
    public String A04;

    public 1Jx render(2Gk r54) {
        1PS r3 = Fv3.A0N(r54);
        4MF r0 = 4MF.A01(r3);
        9A6 r6 = 9A6.A00();
        AbstractC5343Mmn.A0H(r6, 1js.A1F, r3);
        Fv4.A0w(r6, r54, AbstractC1602L6v.A0F(r0, 4MH.A09));
        r54.A09(1571487791, 0);
        try {
            2Vu r7 = L7B.A02(r54, 131);
            r54.A09(1571487792, 0);
            2Vw.A00(r54, new SlE(r7, this, 16), new Object[]{Unit.INSTANCE});
            20X r9 = Fv3.A0R(r54);
            1Rt r5 = 20Y.A0W(r9, C6611NOi.A03(this, 156));
            69D r1 = 69D.A10;
            1Rt r42 = 2H1.A02(2H1.A0W(r5, AbstractC1603L6w.A0W(r0, r1)));
            ArrayList arrayListA0z = 001.A0z();
            1Rt r32 = 2H1.A0V(20Y.A02(r6, r9), AbstractC1603L6w.A0W(r0, r1));
            ArrayList arrayListA0z2 = 001.A0z();
            1PX r11 = new 1PX(r7.getValue());
            arrayListA0z2.add(new LHH(MD6.A02, ME0.A03, r11, "Recording"));
            2JS r19 = 2JS.A04;
            2JR r20 = 2JR.A08;
            1Rt r14 = 2H1.A0U(r9, AbstractC1603L6w.A0W(r0, r1));
            ArrayList arrayListA0z3 = 001.A0z();
            arrayListA0z3.add(new C1834LHb(ady.A8Q, EnumC4248MHx.SIZE_24, EnumC4250MHz.FILLED, 1js.A1g, (L78) AbstractC1610L7d.A0E(L78.A00, null, null, null, null, null, null, null, null, AbstractC1603L6w.A0W(r0, r1)), false));
            String str = this.A03;
            Integer num = 0Rv.A0j;
            Sm5 sm5 = new Sm5(r54, this, 49);
            C1836LHj c1836LHj = (C1836LHj) AbstractC1610L7d.A0E(C1836LHj.A00, null, null, null, null, null, null, null, null, AbstractC1603L6w.A0W(r0, r1));
            Integer num2 = 0Rv.A01;
            Integer num3 = 0Rv.A00;
            arrayListA0z3.add(new FDSButton(null, c1836LHj, num, num2, num3, str, sm5, false, true, false));
            arrayListA0z3.add(new FDSButton(null, null, 0Rv.A0C, num2, num3, this.A04, new Sm5(r54, this, 50), false, true, false));
            arrayListA0z2.add(new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r19, r20, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z.add(new 2IP(r32, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r42, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r54.A07();
            throw th;
        }
    }
}
