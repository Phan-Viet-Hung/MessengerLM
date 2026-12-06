package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.models.AiThreadIdentifier;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.surface.key.SurfaceKey;
import java.util.LinkedHashMap;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5509Mr2 implements ViewModelProvider.Factory {
    public 7HZ A00;
    public FbUserSession A01;
    public AiThreadIdentifier A02;
    public 1y8 A03;
    public 7HF A04;
    public LDY A05;
    public boolean A06;

    public ViewModel create(Class cls) {
        csz.A0q(cls, 0);
        if (!cls.isAssignableFrom(G36.class)) {
            throw 18n.A0L(cls, "Unknown ViewModel class: ");
        }
        LDY ldy = this.A05;
        FbUserSession fbUserSession = this.A01;
        1y8 r5 = this.A03;
        AiThreadIdentifier aiThreadIdentifier = this.A02;
        7HF r2 = this.A04;
        7HZ r0 = this.A00;
        boolean z = this.A06;
        csz.A0q(ldy, 0);
        Fv8.A1R(fbUserSession, r5, aiThreadIdentifier, r2, r0);
        G36 g36 = new G36();
        g36.A0C = ldy;
        g36.A01 = fbUserSession;
        g36.A08 = r5;
        g36.A07 = aiThreadIdentifier;
        g36.A0A = r2;
        g36.A00 = r0;
        g36.A04 = 1DJ.A01(fbUserSession, 131296);
        g36.A02 = 1DJ.A01(fbUserSession, 100313);
        g36.A05 = 1DJ.A01(fbUserSession, 131298);
        g36.A06 = 1DJ.A01(fbUserSession, 131297);
        FzH fzH = new FzH(g36, 76);
        Gu9 gu9 = new Gu9();
        gu9.A01 = fzH;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        g36.A09 = gu9;
        ThreadKey threadKey = aiThreadIdentifier.A00;
        MI4 mi4 = MI4.LOADING;
        boolean z2 = !z;
        boolean z3 = !((H8R) 19I.A0F(g36.A02)).A01();
        QJa qJa = QJa.A00;
        C3910M4a c3910M4a = C3910M4a.A00;
        Integer num = 0Rv.A01;
        6VF r13 = 6VF.A04;
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        LinkedHashMap linkedHashMapA14 = 18k.A13();
        C5112MhC c5112MhC = new C5112MhC(C4038M9j.A00, qJa);
        C5338Mmi c5338Mmi = new C5338Mmi();
        c5338Mmi.A0I = null;
        c5338Mmi.A0J = null;
        c5338Mmi.A0G = null;
        c5338Mmi.A0H = null;
        c5338Mmi.A0M = qJa;
        c5338Mmi.A0K = null;
        c5338Mmi.A0E = null;
        c5338Mmi.A08 = c3910M4a;
        c5338Mmi.A0d = false;
        c5338Mmi.A0Y = false;
        c5338Mmi.A0U = z3;
        c5338Mmi.A0g = false;
        c5338Mmi.A0f = false;
        c5338Mmi.A0V = false;
        c5338Mmi.A0S = false;
        c5338Mmi.A0a = true;
        c5338Mmi.A01 = null;
        c5338Mmi.A0F = num;
        c5338Mmi.A0A = null;
        c5338Mmi.A0X = false;
        c5338Mmi.A0L = null;
        C5338Mmi.A09(c5338Mmi, r13, linkedHashMapA13, linkedHashMapA14);
        c5338Mmi.A07 = null;
        c5338Mmi.A0D = c5112MhC;
        c5338Mmi.A05 = null;
        c5338Mmi.A06 = null;
        c5338Mmi.A09 = null;
        c5338Mmi.A0c = false;
        c5338Mmi.A0C = null;
        c5338Mmi.A03 = null;
        c5338Mmi.A04 = null;
        c5338Mmi.A0T = false;
        c5338Mmi.A0e = false;
        c5338Mmi.A0W = false;
        c5338Mmi.A02 = null;
        c5338Mmi.A0N = qJa;
        c5338Mmi.A0Q = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C5755Mv1 c5755Mv1 = C5755Mv1.A00;
        csz.A0q(threadKey, 0);
        C2440Lc1 c2440Lc1 = new C2440Lc1();
        c2440Lc1.A03 = threadKey;
        c2440Lc1.A02 = c5755Mv1;
        c2440Lc1.A01 = null;
        c2440Lc1.A00 = mi4;
        c2440Lc1.A07 = false;
        c2440Lc1.A04 = c5338Mmi;
        c2440Lc1.A05 = null;
        c2440Lc1.A08 = z2;
        c2440Lc1.A06 = false;
        3Bf r12 = Dhh.A0y(c2440Lc1);
        g36.A0F = r12;
        g36.A0L = Dhg.A10((5Jf) null, r12);
        Integer num2 = 0Rv.A00;
        1hc r1 = 1wV.A00();
        g36.A0D = r1;
        g36.A0E = 1wd.A02(r1);
        g36.A0B = SurfaceKey.A00();
        g36.A0G = Dhg.A11(new C2502LdD(c5755Mv1, null, qJa));
        g36.A0I = Dhg.A11(z ? Gs3.A03 : Gs3.A02);
        3Bf r11 = 3Bd.A00((Object) null);
        g36.A0H = r11;
        g36.A03 = 1DJ.A01(fbUserSession, 99772);
        g36.A0J = 1wL.A02(((C2440Lc1) r12.getValue()).A00, ViewModelKt.getViewModelScope(g36), new fvC(r12, 7), new 1wS(5000L, Long.MAX_VALUE));
        g36.A0K = Dhg.A10((5Jf) null, r11);
        g36.A0N = z2;
        1G9.A03(num2, 1Eu.A00, new FzD(g36, (5Bx) null, 43), ViewModelKt.getViewModelScope(g36));
        if (1Y8.A0m(String.valueOf(g36.A07.A01))) {
            GCN gcn = new GCN();
            gcn.A00 = num2;
            gcn.A01 = null;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            while (!AbstractC1601L6u.A1b(gcn, g36.A0H)) {
            }
        }
        g36.A0D(((C2440Lc1) g36.A0F.getValue()).A03);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return g36;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
