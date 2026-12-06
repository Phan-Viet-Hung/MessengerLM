package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lkq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2928Lkq extends 1NX {
    public FbUserSession A00;
    public 1Rt A01;
    public C2404LbR A02;
    public MigColorScheme A03;
    public Function1 A04;

    public 1Jx render(2Gk r16) {
        csz.A0q(r16, 0);
        r16.A09(-1714322809, 0);
        try {
            Function1 function1A02 = C6614NOl.A02(r16, this, 153);
            Uvi uviA03 = Uvi.A03();
            String strA0v = HqA.A0v(this.A02.A02.A01);
            if (strA0v == null) {
                strA0v = "";
            }
            String strA05 = uviA03.A05(strA0v);
            String strA0I = 2ZT.A0I(r16, 2132030331);
            String strA0J = 2ZT.A0J(r16, strA05, 2132030332);
            MigColorScheme migColorScheme = this.A03;
            return new G1v(this.A00, (1i4) null, new 2LP((1PS) null, (Function0) null, function1A02), this.A01, 9A8.A03, 8fq.A02, EnumC1667L9i.DEFAULT, migColorScheme, strA0I, strA0J, Integer.MIN_VALUE, true);
        } catch (Throwable th) {
            r16.A07();
            throw th;
        }
    }
}
