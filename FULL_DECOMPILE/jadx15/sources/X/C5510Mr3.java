package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummarySingletonRepository;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mr3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5510Mr3 implements ViewModelProvider.Factory {
    public int A00;
    public long A01;
    public Application A02;
    public FbUserSession A03;
    public ThreadKey A04;
    public String A05;
    public Function0 A06;

    public ViewModel create(Class cls) {
        boolean zA1W;
        Application application = this.A02;
        FbUserSession fbUserSession = this.A03;
        ThreadKey threadKey = this.A04;
        long j = this.A01;
        int i = this.A00;
        String str = this.A05;
        Function0 function0 = this.A06;
        18m.A1A(application, fbUserSession, threadKey);
        csz.A0i(str);
        csz.A0j(function0);
        LDP ldp = new LDP();
        ldp.A02 = application;
        ldp.A03 = fbUserSession;
        ldp.A07 = threadKey;
        ldp.A01 = j;
        ldp.A00 = i;
        ldp.A0A = str;
        ldp.A0F = function0;
        ldp.A04 = 18v.A00(98579);
        19I r0 = 1DJ.A01(fbUserSession, 98770);
        ldp.A05 = r0;
        r0.DRE();
        if (j != 10) {
            zA1W = false;
        } else {
            zA1W = 18k.A1W(1Dr.A0A, 1B2.A06(), 72339459861055829L);
        }
        ldp.A0P = zA1W;
        Integer num = 0Rv.A0C;
        ldp.A0D = C1617L7k.A02(num, ldp, 87);
        3Bf r1 = Dhg.A11(new C2512LdN(application.getString(2132039651), null, null, null, 0, false, false));
        ldp.A0K = r1;
        ldp.A0N = r1;
        C2359Lai c2359Lai = new C2359Lai();
        c2359Lai.A00 = 0L;
        3Bf r2 = Dhh.A0y(c2359Lai);
        ldp.A0J = r2;
        ldp.A0M = r2;
        C2358Lah c2358Lah = new C2358Lah();
        c2358Lah.A00 = false;
        3Bf r3 = Dhh.A0y(c2358Lah);
        ldp.A0I = r3;
        ldp.A0L = r3;
        1tR r4 = 1wP.A00(0);
        ldp.A0H = r4;
        ldp.A0G = r4;
        String strA00 = 5ly.A00(ldp.A04.DRE());
        MMa mMa = new MMa();
        mMa.A00 = fbUserSession;
        mMa.A01 = threadKey;
        mMa.A03 = strA00;
        mMa.A02 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        ldp.A08 = mMa;
        ldp.A06 = 18w.A00(100217);
        ldp.A0E = C1617L7k.A02(num, ldp, 88);
        MZ5 mz5 = MetaAiThreadSummarySingletonRepository.A0J;
        C5235MkF c5235MkFA0k = AbstractC1601L6u.A0k(ldp);
        csz.A0a(c5235MkFA0k);
        ldp.A09 = mz5.A00(application, fbUserSession, threadKey, c5235MkFA0k, 5ly.A00(ldp.A04.DRE()), str, j);
        ldp.A0B = 4HW.A18();
        ldp.A0C = C1617L7k.A02(num, ldp, 86);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ldp;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
