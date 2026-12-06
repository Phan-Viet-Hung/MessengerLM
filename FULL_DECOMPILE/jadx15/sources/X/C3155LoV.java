package X;

import android.graphics.drawable.Drawable;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LoV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3155LoV extends 1NX {
    public float A00;
    public int A01;
    public 1Rt A02;
    public C5304Mm0 A03;
    public C4731Maj A04;
    public MEK A05;
    public String A06;
    public Function0 A07;
    public Function1 A08;
    public Function1 A09;
    public Yod A0A;
    public boolean A0B;
    public boolean A0C;

    public 1Jx render(2Gk r53) {
        csz.A0q(r53, 0);
        r53.A09(1898452274, 0);
        try {
            62i r27 = (62i) C6567NMp.A06(r53, new Object[0], 79);
            r53.A07();
            r53.A09(1898452275, 0);
            MZZ mzz = (MZZ) C6567NMp.A06(r53, new Object[0], 80);
            r53.A07();
            r53.A09(1898452276, 0);
            Yod yod = this.A0A;
            java.util.Map map = (java.util.Map) C1618L7l.A01(r53, this, new Object[]{yod}, 43);
            20X r5 = Fv3.A0R(r53);
            long jA09 = 2J6.A09();
            1Rt r31 = Fv5.A0T(2QL.A07(2H1.A0G(r5, 1S9.A06(jA09)), this.A00), 100.0f);
            r53.A09(1898452277, 0);
            Drawable drawableA07 = Fv6.A07(r53, C1618L7l.A04(r53, 44), new Object[0]);
            r53.A09(1898452278, 0);
            1X4 r46 = 2Vi.A05(r53, new C6641NPm(mzz, 2));
            r53.A07();
            9Ua r15 = new 9Ua(0, C1618L7l.A04(this, 42));
            1Rt r22 = ANS.A0P(this.A02, jA09);
            long jA07 = ANS.A07();
            6C6 r17 = 8et.A0U;
            1PS r1 = r53.A0D;
            04s r0 = r1.A03.A01;
            boolean z = r0.A0O;
            XTE xte = r0.A06;
            boolean z2 = r0.A0g;
            Integer num = 0Rv.A00;
            C5727MuZ c5727MuZ = new C5727MuZ(r1);
            C5727MuZ.A02(c5727MuZ, yod, L82.A01(92), new NPP(9, drawableA07, r31, this, map));
            if (this.A0C) {
                C5727MuZ.A00(new iDD(Fv5.A0U(2H1.A08(r5, 100.0f), 64)), c5727MuZ, "loading_next_page", false, true);
            }
            return new 8er(r17, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r22, (2rI) null, (5pK) null, 9Pv.A01(r1, xte, AbstractC1601L6u.A03(r1, 1, jA07), z, z2), c5727MuZ.A01, r27, r15, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, r46, true, true, false, true, false);
        } catch (Throwable th) {
            r53.A07();
            throw th;
        }
    }
}
