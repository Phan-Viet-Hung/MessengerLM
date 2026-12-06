package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2814Lj0 extends 1NX {
    public InterfaceC6707NSb A00;
    public C6403NEb A01;
    public N5T A02;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0078  */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    /* JADX WARN: Code duplicated, block: B:30:0x0089  */
    public 1Jx render(2Gk r25) throws 0Up {
        boolean z;
        long jA0G;
        long jA07;
        C6403NEb c6403NEb;
        csz.A0q(r25, 0);
        int iIntValue = this.A02.A00.intValue();
        boolean z2 = true;
        if (iIntValue == 1) {
            2JS r18 = 2JS.A04;
            C6403NEb c6403NEb2 = this.A01;
            2JR r19 = (c6403NEb2 == null || !c6403NEb2.A0s) ? 2JR.A03 : 2JR.A06;
            20X r5 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(new 2JV(AbstractC1604L6x.A0F(r25, 20Y.A0d(AbstractC5346Mmq.A0H(r25, 2QL.A05(Fv4.A0P(r5, 3.0f)), MGY.A2d, null), true), 2J6.A0c(1.5f)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            return new 2JV(r5, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, r19, (5tT) null, (String) null, arrayListA0z, false);
        }
        if (iIntValue != 0) {
            throw 18k.A1A();
        }
        if (!18k.A1Y(18l.A0N(this.A00, 0), 36319677975837721L) && ((c6403NEb = this.A01) == null || !c6403NEb.A17)) {
            return null;
        }
        C6403NEb c6403NEb3 = this.A01;
        if (c6403NEb3 != null && c6403NEb3.A00 > 0.0f) {
            z = true;
            if (!c6403NEb3.A0s) {
            }
            1Rt r6 = Fv5.A0R(Fv3.A0T(), 0.5f);
            if (z2) {
                jA0G = 2J6.A0T();
            } else if (z) {
                jA0G = ANS.A07();
            } else {
                jA0G = 2J6.A0G();
            }
            1S9 r4 = 1S9.A06(jA0G);
            if (z2) {
                jA07 = 2J6.A0O();
            } else if (z) {
                jA07 = ANS.A07();
            } else {
                jA07 = 2J6.A07();
            }
            return new 2JV(AbstractC5346Mmq.A0H(r25, Fv6.A0c(r6, r4, jA07), MGY.A0q, null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
        }
        z = false;
        z2 = false;
        1Rt r7 = Fv5.A0R(Fv3.A0T(), 0.5f);
        if (z2) {
            jA0G = 2J6.A0T();
        } else if (z) {
            jA0G = ANS.A07();
        } else {
            jA0G = 2J6.A0G();
        }
        1S9 r8 = 1S9.A06(jA0G);
        if (z2) {
            jA07 = 2J6.A0O();
        } else if (z) {
            jA07 = ANS.A07();
        } else {
            jA07 = 2J6.A07();
        }
        return new 2JV(AbstractC5346Mmq.A0H(r25, Fv6.A0c(r7, r8, jA07), MGY.A0q, null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
    }
}
