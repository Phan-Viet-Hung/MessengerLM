package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MRK {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    /* JADX WARN: Code duplicated, block: B:8:0x002d  */
    public static final 1NX A00(65P r7, MigColorScheme migColorScheme, MIS mis, Function0 function0, int i) throws 0Up {
        int i2;
        String strA0J;
        if (!(mis instanceof M1K)) {
            if (mis instanceof M1L) {
                strA0J = 2ZT.A0J(r7, Uvi.A03().A05(((M1L) mis).A03), 2132020783);
            } else {
                if (!(mis instanceof M1J)) {
                    throw 18k.A1A();
                }
                i2 = 2132020787;
            }
            1Rt r2 = 2H1.A0N(Fv3.A0T(), Fv7.A0x(i));
            2LP r1 = new 2LP((1PS) null, (Function0) null, C6614NOl.A03(function0, 42));
            boolean z = mis instanceof M1J;
            9A8 r3 = 9A8.A03;
            8fq r4 = 8fq.A02;
            return z ? new GYt(r1, r2, r3, r4, migColorScheme, strA0J, (CharSequence) null, true) : new GYs(r1, r2, r3, r4, migColorScheme, strA0J, (CharSequence) null, true);
        }
        i2 = 2132020786;
        strA0J = 2ZT.A0I(r7, i2);
        1Rt r5 = 2H1.A0N(Fv3.A0T(), Fv7.A0x(i));
        2LP r6 = new 2LP((1PS) null, (Function0) null, C6614NOl.A03(function0, 42));
        boolean z2 = mis instanceof M1J;
        9A8 r8 = 9A8.A03;
        8fq r9 = 8fq.A02;
        if (z2) {
        }
    }
}
