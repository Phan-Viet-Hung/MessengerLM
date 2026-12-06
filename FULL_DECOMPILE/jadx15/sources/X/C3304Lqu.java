package X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lqu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3304Lqu extends 1NX {
    public static final long A03 = 2J6.A0d(80);
    public static final long A04 = 2J6.A0E();
    public 1Rt A00;
    public List A01;
    public Function1 A02;

    public 1Jx render(2Gk r49) {
        csz.A0q(r49, 0);
        int iFzs = r49.Fzs(A04);
        r49.A09(722132224, 0);
        try {
            LE5 le5 = (LE5) NMB.A00(r49, new Object[]{Integer.valueOf(iFzs)}, iFzs, 20);
            r49.A07();
            r49.A09(722132225, 0);
            Function1 function1A0r = Fv4.A0r(r49, new Hqz(this, 128));
            1Rt r18 = 2H1.A09(this.A00, A03);
            Integer numA0v = AbstractC1600L6t.A0v();
            long jA07 = ANS.A07();
            6C6 r13 = 8et.A0U;
            1PS r8 = r49.A0D;
            04s r3 = r8.A03.A01;
            XTE xte = r3.A06;
            boolean z = r3.A0O;
            boolean z2 = r3.A0g;
            Integer num = 0Rv.A00;
            8ek r5 = Fv3.A0b(r8);
            8ek.A05(r5, QJb.A1a(this.A01), new KlG(6), new KmF(function1A0r, 52));
            return new 8er(r13, le5, (5yA) null, (9S6) null, (2Cj) null, r18, (2rI) null, (5pK) null, 9Pv.A06(r8, xte, Fv3.A02(r8, jA07), z, z2), r5.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, numA0v, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
        } catch (Throwable th) {
            r49.A07();
            throw th;
        }
    }
}
