package X;

import android.os.Handler;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lhq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2742Lhq extends 1NX {
    public Handler A00;
    public 09m A01;
    public List A02;

    public 1Jx render(2Gk r50) {
        20X r3 = Fv3.A0S(r50, 0);
        long jA0E = 2J6.A0E();
        1Rt r19 = 20Y.A0S(Fv5.A0U(2H1.A0N(r3, 1S9.A06(jA0E)), 100), "north_star_overflow_menu_hscroll");
        8ej r15 = AbstractC1603L6w.A0R(r50, 1S9.A06(jA0E), jA0E);
        long jA07 = ANS.A07();
        6C6 r14 = 8et.A0U;
        1PS r9 = r50.A0D;
        04s r2 = r9.A03.A01;
        XTE xte = r2.A06;
        boolean z = r2.A0O;
        boolean z2 = r2.A0g;
        Integer num = 0Rv.A00;
        8ek r6 = Fv3.A0b(r9);
        for (FtS ftS : this.A02) {
            09m r4 = this.A01;
            Handler handler = this.A00;
            Fv6.A1X(ftS, r4, handler);
            C2743Lhr c2743Lhr = new C2743Lhr();
            c2743Lhr.A02 = ftS;
            c2743Lhr.A01 = r4;
            c2743Lhr.A00 = handler;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            8ek.A02(c2743Lhr, r6, ftS);
        }
        return new 8er(r14, r15, (5yA) null, (9S6) null, (2Cj) null, r19, (2rI) null, (5pK) null, 9Pv.A06(r9, xte, Fv3.A02(r9, jA07), z, z2), r6.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
    }
}
