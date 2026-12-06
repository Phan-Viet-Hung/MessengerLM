package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Ln8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3070Ln8 extends 1NX {
    public 7HZ A00;
    public FbUserSession A01;
    public MQP A02;
    public C2506LdH A03;
    public MigColorScheme A04;
    public String A05;
    public String A06;
    public Function0 A07;

    public 1Jx render(2Gk r64) {
        20X r2 = Fv3.A0S(r64, 0);
        1Rt r53 = Fv7.A0W(Fv5.A0X(r2, this.A04));
        ArrayList arrayListA0z = 001.A0z();
        FbUserSession fbUserSession = this.A01;
        1PS r6 = r64.A0D;
        SxY sxYA04 = 8zu.A04(r6);
        sxYA04.A28(this.A04);
        sxYA04.A2F(false);
        sxYA04.A2H(false);
        sxYA04.A2G(false);
        sxYA04.A2C(this.A06);
        sxYA04.A2A(new HLP(this.A02, 1));
        arrayListA0z.add(sxYA04.A23());
        int iA00 = 2QH.A04.A00();
        2D0 r17 = new 2D0();
        C2506LdH c2506LdH = this.A03;
        float fA03 = C3618Lvz.A03(c2506LdH.A03) + (iA00 * 2);
        List list = c2506LdH.A00;
        1Rt r23 = Fv6.A0J(r2, fA03 * list.size());
        9Ua r16 = new 9Ua(0, C6557NMf.A02(this, 126));
        long jA04 = Fv3.A04(iA00);
        8ej r19 = 8ei.A00(r64, (1S9) null, 1S9.A06(jA04), (1S9) null, 1S9.A06(jA04));
        long jA07 = ANS.A07();
        6C6 r18 = 8et.A0U;
        04s r1 = r6.A03.A01;
        XTE xte = r1.A06;
        boolean z = r1.A0O;
        boolean z2 = r1.A0g;
        Integer num = 0Rv.A00;
        8ek r3 = Fv3.A0b(r6);
        8ek.A05(r3, list, C6608NOf.A01(25), new L95(2, fbUserSession, r17, this));
        arrayListA0z.add(new 8er(r18, r19, (5yA) null, (9S6) null, (2Cj) null, r23, (2rI) null, (5pK) null, 9Pv.A0A(r6, xte, AbstractC1601L6u.A03(r6, 1, jA07), z, z2), r3.A01, (62i) null, r16, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
        C2506LdH c2506LdH2 = this.A03;
        if (c2506LdH2.A02) {
            Fzx fzxA04 = Fzw.A04(r6);
            fzxA04.A0E();
            fzxA04.A25(this.A04);
            if (c2506LdH2.A00.isEmpty()) {
                int i = Fv5.A0A(r6).heightPixels;
                fzxA04.A0L();
                fzxA04.A1h(2J8.A09, i / 2);
            } else {
                fzxA04.A1k(2ZX.A03);
                fzxA04.A24(36.0f);
                fzxA04.A0i(6.0f);
            }
            arrayListA0z.add(fzxA04.A23());
        }
        return new 2IP(r53, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
