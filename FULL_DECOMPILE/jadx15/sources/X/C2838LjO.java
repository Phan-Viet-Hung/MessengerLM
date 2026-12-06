package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LjO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2838LjO extends 1NX {
    public View.OnClickListener A00;
    public 09m A01;
    public FbUserSession A02;
    public List A03;

    public 1Jx render(2Gk r52) {
        20X r14 = Fv3.A0S(r52, 0);
        2IP r10 = new 2IP(2H1.A09(r14, 2J6.A0U()), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
        ArrayList arrayListA0z = 001.A0z();
        long jA07 = ANS.A07();
        6C6 r16 = 8et.A0U;
        1PS r11 = r52.A0D;
        04s r0 = r11.A03.A01;
        XTE xte = r0.A06;
        boolean z = r0.A0O;
        boolean z2 = r0.A0g;
        Integer num = 0Rv.A00;
        8ek r4 = Fv3.A0b(r11);
        8ek.A00(r10, r4);
        for (FtS ftS : this.A03) {
            if (ftS instanceof C5539MrW) {
                C3205LpJ c3205LpJ = new C3205LpJ();
                c3205LpJ.A00 = true;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                8ek.A02(c3205LpJ, r4, ftS);
            } else {
                09m r3 = this.A01;
                csz.A0q(r3, 0);
                csz.A0o(ftS);
                C3250Lq2 c3250Lq2 = new C3250Lq2();
                c3250Lq2.A00 = r3;
                c3250Lq2.A01 = ftS;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                8ek.A02(c3250Lq2, r4, ftS);
            }
        }
        8ek.A00(r10, r4);
        arrayListA0z.add(new 8er(r16, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r14, (2rI) null, (5pK) null, 9Pv.A09(r11, xte, Fv3.A02(r11, jA07), z, z2), r4.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
        View.OnClickListener onClickListener = this.A00;
        C2660LgW c2660LgW = new C2660LgW();
        c2660LgW.A00 = onClickListener;
        c2660LgW.A01 = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c2660LgW);
        return new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
