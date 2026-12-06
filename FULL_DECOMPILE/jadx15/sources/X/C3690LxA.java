package X;

import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LxA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3690LxA extends 579 {
    public static final 1Rc A09 = new 1Rc(1SN.A00, C5884Mx7.A00, (Function1) null, 0, false);
    public int A00;
    public Fragment A01;
    public 1Rt A02;
    public C4688MZu A03;
    public MBT A04;
    public Function0 A05;
    public Function1 A06;
    public boolean A07;
    public boolean A08;

    public 2L5 A08(2Ks r12) {
        csz.A0q(r12, 0);
        r12.A09(635129485, 0);
        try {
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) 2Gp.A00(r12, new Bww(59), new Object[0]);
            r12.A07();
            FbUserSession fbUserSessionA08 = 392.A08(((2Gk) r12).A0D.A0B, 18m.A0F());
            1Rt r2 = 2QL.A0Q(this.A02, (1S9) null, 7Bs.A0d(), ANR.A0i(), (Float) null);
            long jA0B = r12.A0B();
            1Rc r6 = A09;
            1RG r5 = new 1RG(r6, C6567NMp.A08(32), L89.A00(fbUserSessionA08, this, copyOnWriteArraySet, 74), jA0B);
            C5938Mxz c5938Mxz = new C5938Mxz();
            c5938Mxz.A00 = r6;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return AbstractC1600L6t.A0Q(r2, c5938Mxz, r5);
        } catch (Throwable th) {
            r12.A07();
            throw th;
        }
    }
}
