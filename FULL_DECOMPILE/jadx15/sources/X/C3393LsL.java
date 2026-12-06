package X;

import android.os.Handler;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LsL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3393LsL extends 1NX {
    public View.OnClickListener A00;
    public 09m A01;
    public FtS A02;
    public FtS A03;
    public List A04;
    public List A05;
    public boolean A06;

    public static final void A03(Handler handler, 09m r4, FtS ftS) {
        csz.A0n(r4);
        csz.A0o(handler);
        handler.postDelayed(new RunnableC6245N7y(ftS), 200L);
        r4.A1O();
    }

    public 1Jx render(2Gk r10) {
        csz.A0q(r10, 0);
        Handler handlerA07 = 001.A07();
        1Rt r5 = 20Y.A0S(1Rt.A02, "north_star_overflow_menu");
        ArrayList arrayListA0z = 001.A0z();
        09m r7 = this.A01;
        List list = this.A05;
        csz.A0q(r7, 0);
        csz.A0f(list);
        C2742Lhq c2742Lhq = new C2742Lhq();
        c2742Lhq.A01 = r7;
        c2742Lhq.A00 = handlerA07;
        c2742Lhq.A02 = list;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c2742Lhq);
        FtS ftS = this.A03;
        if (ftS != null && this.A06) {
            csz.A0o(ftS);
            C2741Lhp c2741Lhp = new C2741Lhp();
            c2741Lhp.A01 = r7;
            c2741Lhp.A02 = ftS;
            c2741Lhp.A00 = handlerA07;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2741Lhp);
        }
        List list2 = this.A04;
        FtS ftS2 = this.A02;
        csz.A0o(list2);
        C2839LjP c2839LjP = new C2839LjP();
        c2839LjP.A01 = r7;
        c2839LjP.A03 = list2;
        c2839LjP.A02 = ftS2;
        c2839LjP.A00 = handlerA07;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c2839LjP);
        if (ftS != null && !this.A06) {
            C2741Lhp c2741Lhp2 = new C2741Lhp();
            c2741Lhp2.A01 = r7;
            c2741Lhp2.A02 = ftS;
            c2741Lhp2.A00 = handlerA07;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2741Lhp2);
        }
        View.OnClickListener onClickListener = this.A00;
        C2610Lfh c2610Lfh = new C2610Lfh();
        c2610Lfh.A00 = onClickListener;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ANS.A0Q(r5, c2610Lfh, arrayListA0z, false);
    }
}
