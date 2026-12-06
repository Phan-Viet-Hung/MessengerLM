package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.arenamarket.logging.MsgrArenaLoggingContext;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5507Mr0 implements ViewModelProvider.Factory {
    public FbUserSession A00;
    public MsgrArenaLoggingContext A01;
    public InterfaceC6676NQw A02;
    public C4770MbN A03;
    public String A04;

    public ViewModel create(Class cls) {
        FbUserSession fbUserSession = this.A00;
        String str = this.A04;
        InterfaceC6676NQw interfaceC6676NQw = this.A02;
        MsgrArenaLoggingContext msgrArenaLoggingContext = this.A01;
        C4770MbN c4770MbN = this.A03;
        csz.A0q(fbUserSession, 0);
        7Bs.A17(1, str, interfaceC6676NQw, msgrArenaLoggingContext);
        csz.A0h(c4770MbN);
        C1747LDa c1747LDa = new C1747LDa();
        c1747LDa.A00 = fbUserSession;
        c1747LDa.A0B = str;
        c1747LDa.A09 = interfaceC6676NQw;
        c1747LDa.A04 = msgrArenaLoggingContext;
        C6008MzI c6008MzI = C6008MzI.A00;
        Integer num = 0Rv.A00;
        C6010MzK c6010MzK = C6010MzK.A00;
        3Bf r0 = Dhg.A11(new C5333Mmd(c6008MzI, c6010MzK, c6010MzK, null, c4770MbN, num, null, null, "", null, null, 10, 0));
        c1747LDa.A0O = r0;
        c1747LDa.A0P = r0;
        19I r3 = 1DJ.A01(fbUserSession, 131337);
        c1747LDa.A01 = r3;
        if (interfaceC6676NQw instanceof C6004MzE) {
            ((MMS) 19I.A0F(r3)).A01 = 18l.A0f();
        }
        c1747LDa.A0C = 18l.A0f();
        c1747LDa.A0R = true;
        c1747LDa.A0X = true;
        c1747LDa.A05 = new MZt(C1747LDa.A02(C1747LDa.A03(c1747LDa)), c1747LDa, c1747LDa.A0C);
        c1747LDa.A08 = new C5333Mmd(c6008MzI, c6010MzK, c6010MzK, null, C4770MbN.A02, num, null, null, "", null, null, 10, 0);
        c1747LDa.A02 = new C5080Mgd(L7G.A03(c1747LDa, 94));
        1hc r1 = 1wV.A00();
        c1747LDa.A0M = r1;
        c1747LDa.A0N = 1wd.A02(r1);
        c1747LDa.A0I = new AtomicReference();
        c1747LDa.A0K = new AtomicReference();
        c1747LDa.A0F = 4HW.A18();
        c1747LDa.A0G = new AtomicInteger(0);
        c1747LDa.A0H = new AtomicInteger(0);
        c1747LDa.A0A = 001.A0V();
        c1747LDa.A0V = MDP.ALL;
        c1747LDa.A0J = new AtomicReference();
        C1747LDa.A0C(c1747LDa);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1747LDa;
    }

    public /* bridge */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* bridge */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
