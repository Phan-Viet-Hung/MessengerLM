package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Loe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3164Loe extends 1NX {
    public FbUserSession A00;
    public 1Jx A01;
    public 2Vu A02;
    public 2Vu A03;
    public XbU A04;
    public MigColorScheme A05;
    public C2524Lds A06;
    public InterfaceC6744NTn A07;
    public GwK A08;
    public Object A09;
    public Function0 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public boolean A0D;

    public 1Jx render(2Gk r11) {
        C3106Lni gso;
        boolean z = this.A0D;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A05;
        InterfaceC6744NTn interfaceC6744NTn = this.A07;
        if (z) {
            C2524Lds c2524Lds = this.A06;
            Function1 function1 = this.A0C;
            Object obj = this.A09;
            XbU xbU = this.A04;
            Function1 function2 = this.A0B;
            GwK gwK = this.A08;
            csz.A0n(fbUserSession);
            Fv8.A1R(migColorScheme, interfaceC6744NTn, c2524Lds, function1, obj);
            gso = new C3106Lni();
            gso.A00 = fbUserSession;
            gso.A02 = migColorScheme;
            gso.A04 = interfaceC6744NTn;
            gso.A03 = c2524Lds;
            gso.A08 = function1;
            gso.A06 = obj;
            gso.A01 = xbU;
            gso.A07 = function2;
            gso.A05 = gwK;
        } else {
            2Vu r5 = this.A02;
            2Vu r4 = this.A03;
            Function0 function0 = this.A0A;
            1Jx r2 = this.A01;
            C2524Lds c2524Lds2 = this.A06;
            GwK gwK2 = this.A08;
            csz.A0n(fbUserSession);
            Fv8.A1R(migColorScheme, interfaceC6744NTn, r5, r4, function0);
            csz.A0k(c2524Lds2);
            gso = new GSO();
            ((GSO) gso).A00 = fbUserSession;
            ((GSO) gso).A04 = migColorScheme;
            ((GSO) gso).A06 = interfaceC6744NTn;
            ((GSO) gso).A02 = r5;
            ((GSO) gso).A03 = r4;
            ((GSO) gso).A08 = function0;
            ((GSO) gso).A01 = r2;
            ((GSO) gso).A05 = c2524Lds2;
            ((GSO) gso).A07 = gwK2;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gso;
    }
}
