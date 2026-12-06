package X;

import android.content.Context;
import java.util.Set;

/* JADX INFO: renamed from: X.Lqq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3300Lqq extends 1NX {
    public static final Set A03 = 18r.A0O(new Character[]{'.', '!', '?'});
    public long A00;
    public MNJ A01;
    public String A02;

    public 1Jx render(2Gk r36) {
        02y r1;
        iDL idl;
        iDL idl2;
        csz.A0q(r36, 0);
        r36.A09(-2044932033, 0);
        try {
            2Vu r3 = Fv5.A0H(r36, C1655L8w.A01(77));
            r36.A09(-2044932032, 0);
            2Vw.A00(r36, C6568NMq.A01(r3, this, 82), new Object[]{this.A02});
            r36.A07();
            r36.A09(-2044932031, 0);
            boolean zA1X = Fv8.A1X(r36, NMD.A00(this, 7), new Object[]{this.A01});
            String str = ((C4738Maq) r3.getValue()).A00;
            int length = str.length();
            int i = 0;
            while (true) {
                if (i < length) {
                    if (!A03.contains(Character.valueOf(str.charAt(i)))) {
                        i++;
                    } else if (i != -1) {
                        int i2 = i + 1;
                        r1 = 02y.A00(str.substring(0, i2), QJX.A0y(str.substring(i2), new char[]{' '}));
                        break;
                    }
                }
                r1 = 02y.A00(str, "");
                break;
            }
            String str2 = (String) r1.first;
            String str3 = (String) r1.second;
            float fA00 = MUM.A00(r36) * 0.88f;
            if (353.0f <= fA00) {
                fA00 = 353.0f;
            }
            20X r4 = 1Rt.A02;
            1Rt r2 = 2QL.A04(Fv5.A0P(r4, fA00));
            Float fA0i = ANR.A0i();
            1Rt r13 = 2H1.A0F(2QL.A0Q(r2, (1S9) null, fA0i, fA0i, (Float) null), 1S9.A05(25.0f));
            1Rz r5 = Fv3.A0a();
            MNJ mnj = this.A01;
            if (mnj == null || !mnj.A01) {
                idl = null;
            } else {
                idl = new iDL(2QL.A03(Fv6.A0S(r4, 2J6.A0S())), 1QN.A07, 0Rv.A00, (String) null);
            }
            r5.A00(idl);
            if (zA1X) {
                Integer num = 0Rv.A01;
                1QN r10 = 1QN.A07;
                MNJ mnj2 = this.A01;
                idl2 = new iDL(2QL.A03(Fv6.A0S(r4, 2J6.A0U())), r10, num, mnj2 != null ? mnj2.A00 : null);
            } else {
                idl2 = null;
            }
            r5.A00(idl2);
            1Rt r16 = AbstractC1604L6x.A0G(r4);
            2Qs r17 = 2Qs.A08;
            Context context = r36.A0D.A0B;
            long jA0b = 2J6.A0b(10.0f / 18m.A00(context));
            long jA0b2 = 2J6.A0b(20.0f);
            MGY mgy = MGY.A2d;
            r5.A00(8hY.A0K(r36, r16, r17, 1S9.A06(jA0b), str2, AbstractC5346Mmq.A06(r36, mgy, null), 1, -2229280, jA0b2));
            if (str3.length() > 0) {
                r5.A00(8hY.A0K(r36, ANS.A0P(AbstractC1604L6x.A0G(r4), 2J6.A0c(20.0f)), r17, 1S9.A06(2J6.A0b(10.0f / 18m.A00(context))), str3, AbstractC5346Mmq.A06(r36, mgy, null), 0, -2229264, jA0b2));
            }
            return new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r5.A00, false);
        } catch (Throwable th) {
            r36.A07();
            throw th;
        }
    }
}
