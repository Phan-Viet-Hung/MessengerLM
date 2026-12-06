package X;

import java.util.BitSet;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.L7b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1608L7b extends 1NX {
    public final int A00;
    public final int A01;
    public final int A02;
    public final NSQ A03;
    public final 6Bf A04;
    public final 50u A05;
    public final 1Jx A06;

    public C1608L7b(1Jx r1, NSQ nsq, 6Bf r3, 50u r4, int i, int i2, int i3) {
        csz.A0o(r3);
        csz.A0f(r4);
        this.A06 = r1;
        this.A04 = r3;
        this.A05 = r4;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
        this.A03 = nsq;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0113  */
    public 1Jx render(2Gk r12) {
        csz.A0q(r12, 0);
        r12.A09(173548084, 0);
        try {
            L7B l7bA06 = L7B.A06(168);
            Object[] objArr = 1OA.A00;
            2Vu r7 = ANR.A0U(r12, l7bA06, objArr);
            r12.A09(173548085, 0);
            2Vu r3 = ANR.A0U(r12, L7G.A03(this, 78), objArr);
            r12.A09(173548086, 0);
            2Vu r9 = ANR.A0U(r12, C1664L9f.A03(r7, this, 94), objArr);
            C5041Mfs c5041Mfs = (C5041Mfs) r9.getValue();
            6Bf r2 = this.A04;
            csz.A0q(r2, 0);
            6Bf r5 = (6Bf) c5041Mfs.A05.getAndSet(r2);
            if (!r2.equals(r5)) {
                if (c5041Mfs.A03.get()) {
                    if (r5 != null) {
                        50u r0 = c5041Mfs.A01;
                        if (r0.A01(r2) != r0.A01(r5)) {
                            C5041Mfs.A01(c5041Mfs);
                        }
                    } else {
                        C5041Mfs.A01(c5041Mfs);
                    }
                } else if (!c5041Mfs.A01.A01(r2)) {
                    c5041Mfs.A02.execute(new RunnableC6314NAp(r2, c5041Mfs));
                }
            }
            if (4HX.A1X(r3) || this.A05.A01(r2)) {
                return AbstractC1600L6t.A0P();
            }
            ((C5041Mfs) r9.getValue()).A06.set(new 2LP((1PS) null, (Function0) null, L89.A00(r3, this, r12, 64)));
            02y[] r4 = Fv9.A1b();
            C1611L7e c1611L7e = new C1611L7e(r12.A0D, new C1609L7c());
            NSQ nsq = this.A03;
            C1609L7c c1609L7c = c1611L7e.A01;
            c1609L7c.A03 = nsq;
            c1609L7c.A02 = (1PX) r7.getValue();
            BitSet bitSet = c1611L7e.A02;
            bitSet.set(1);
            int i = this.A00;
            c1609L7c.A00 = i;
            bitSet.set(0);
            c1609L7c.A01 = this.A01;
            c1611L7e.A0f(36.0f);
            int i2 = this.A02;
            c1611L7e.A0S(i + i2);
            c1611L7e.A1f(2J8.A03, i2);
            c1611L7e.A1T(new 2LP((1PS) null, (Function0) null, L89.A00(r9, this, r12, 65)));
            c1611L7e.A1N(new 2LP((1PS) null, (Function0) null, L89.A00(r9, this, r12, 66)));
            3DF.A03(bitSet, c1611L7e.A03);
            c1609L7c.A04 = new 1PX[]{c1609L7c.A02};
            if (04s.isZeroAlphaLoggingEnabled) {
                c1611L7e.A0B();
            }
            return Fv3.A0Y(c1609L7c, (02y[]) null, r4);
        } catch (Throwable th) {
            r12.A07();
            throw th;
        }
    }
}
