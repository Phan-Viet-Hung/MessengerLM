package X;

import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lpk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3232Lpk extends 1NX {
    public final MPZ A00;
    public final /* synthetic */ C6002MzC A01;

    public C3232Lpk(C6002MzC c6002MzC, MPZ mpz) {
        this.A01 = c6002MzC;
        this.A00 = mpz;
    }

    public 1Jx render(2Gk r23) {
        4OB r15;
        4eH r17;
        csz.A0n(r23);
        MPZ mpz = this.A00;
        Integer num = mpz.A01;
        Integer num2 = 0Rv.A00;
        if (num == num2) {
            1i4 r9 = 1tf.A01(r23.A0D.A0B) ? 1i4.A1u : 1i4.A1t;
            1zw r10 = 1zw.A05;
            MigColorScheme migColorScheme = this.A01.A01;
            boolean z = mpz.A04;
            return new 8zP(ImageView.ScaleType.CENTER_INSIDE, r9, r10, L8W.A00(20Y.A02(2QY.A03(migColorScheme, Fv4.A01(r23, 22)), 20Y.A0e(Fv7.A0a(mpz.A00, mpz.A02), z)), this, 0), z ? 2HT.A0J : 2HT.A0G, migColorScheme, num2);
        }
        Integer num3 = 0Rv.A01;
        1iX r8 = num == num3 ? 1iX.A12 : 1iX.A1b;
        4Ib r11 = 4Ib.A03;
        MigColorScheme migColorScheme2 = this.A01.A01;
        if (num == num3) {
            r15 = 4OB.A0B;
            r17 = 4eH.A02;
        } else {
            r15 = null;
            r17 = 4eH.A04;
        }
        boolean z2 = mpz.A05;
        1gz r13 = z2 ? 1gz.A0H : 2HT.A0J;
        String str = mpz.A02;
        boolean z3 = mpz.A04;
        2LP r12 = new 2LP((1PS) null, (Function0) null, L8W.A03(this, 1));
        Integer num4 = 0Rv.A0C;
        1Rt r14 = mpz.A00;
        if (num == num4) {
            1Rt r5 = Fv4.A0U(r14, z2 ? 2QF.A0B : 2BO.A0B, migColorScheme2);
            AU4 au4 = AU3.A00;
            r14 = Fv6.A0U(r5, 2J6.A0E());
        }
        return new 37A(r8, r11, r12, (5nA) null, r14, r13, (5Dq) null, r15, 2HT.A0J, r17, (BGy) null, migColorScheme2, str, z3);
    }
}
