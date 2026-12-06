package X;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LjP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2839LjP extends 1NX {
    public Handler A00;
    public 09m A01;
    public FtS A02;
    public List A03;

    public 1Jx render(2Gk r16) {
        csz.A0q(r16, 0);
        9A6 r5 = Fv3.A0Z();
        1PS r2 = r16.A0D;
        AbstractC5343Mmn.A0H(r5, 1js.A0M, r2);
        AbstractC1601L6u.A1F(r5, 4MF.A01(r2), 4MH.A0l, r2);
        20X r0 = 1Rt.A02;
        long jA0T = 2J6.A0T();
        1Rt r6 = 20Y.A0S(20Y.A02(r5, AbstractC1603L6w.A0M(Fv6.A0N(r0, jA0T), 2J6.A0U(), jA0T)), "north_star_overflow_menu_consideration_feature_list");
        ArrayList arrayListA0z = 001.A0z();
        List list = this.A03;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((FtS) it.next()).EF4();
        }
        ArrayList<FtS> arrayListA0z2 = 001.A0z();
        for (Object obj : list) {
            if (((FtS) obj).isEnabled()) {
                arrayListA0z2.add(obj);
            }
        }
        for (FtS ftS : arrayListA0z2) {
            09m r3 = this.A01;
            Handler handler = this.A00;
            Fv6.A1X(ftS, r3, handler);
            C2739Lhn c2739Lhn = new C2739Lhn();
            c2739Lhn.A02 = ftS;
            c2739Lhn.A01 = r3;
            c2739Lhn.A00 = handler;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2739Lhn);
        }
        F7W f7w = this.A02;
        if (f7w != null) {
            09m r4 = this.A01;
            Handler handler2 = this.A00;
            csz.A0o(r4);
            csz.A0f(handler2);
            C2740Lho c2740Lho = new C2740Lho();
            c2740Lho.A02 = f7w;
            c2740Lho.A01 = r4;
            c2740Lho.A00 = handler2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2740Lho);
        }
        return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
