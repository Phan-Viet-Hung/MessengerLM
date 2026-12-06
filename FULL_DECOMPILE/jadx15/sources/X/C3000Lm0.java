package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3000Lm0 extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Integer A02;
    public List A03;
    public Function1 A04;
    public Function1 A05;

    public 1Jx render(2Gk r50) {
        1Rt r1 = Fv5.A0U(Fv3.A0S(r50, 0), 100);
        Integer num = this.A02;
        1Rt r19 = 20Y.A0G(r1, num != null ? num.intValue() : this.A01.DCs());
        8ej r15 = 8ei.A00(r50, Fv6.A0u(5), (1S9) null, (1S9) null, (1S9) null);
        long jA07 = ANS.A07();
        1PS r10 = r50.A0D;
        04s r2 = r10.A03.A01;
        XTE xte = r2.A06;
        boolean z = r2.A0O;
        boolean z2 = r2.A0g;
        Integer num2 = 0Rv.A00;
        8ek r6 = Fv3.A0b(r10);
        8ek.A05(r6, QJb.A1a(this.A03), new Fvj(147), new FzU(this, 46));
        return new 8er((6C6) null, r15, (5yA) null, (9S6) null, (2Cj) null, r19, (2rI) null, (5pK) null, 9Pv.A06(r10, xte, Fv3.A02(r10, jA07), z, z2), r6.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num2, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
    }
}
