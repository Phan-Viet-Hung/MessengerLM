package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lu7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3503Lu7 extends 1NX {
    public static final long A02;
    public static final fu1 A03;
    public static final fu1 A04;
    public static final fu1 A05;
    public MigColorScheme A00;
    public boolean A01;

    static {
        long jA05 = 1MO.A05(1MK.A08, 1.2566370614359172d);
        A02 = jA05;
        A04 = new Xz7(new C5729Mub(0), jA05, 0L);
        long j = A02;
        A03 = new Xz7(new C5729Mub(1), j, 0L);
        A05 = new Xz7(new C5729Mub(2), j, 0L);
    }

    private final 2IP A03(5WF r4, float f, int i) {
        1Rt r1 = 2H1.A0E(1Rt.A02, 2J6.A0a());
        1Rt r2 = 20Y.A0G(this.A01 ? GxQ.A00(r1, r4) : Fv6.A0J(r1, f), i);
        AU4 au4 = AU3.A00;
        return Fv7.A0d(Fv6.A0U(r2, 2J6.A0c(1.0f)), 001.A0z());
    }

    public 1Jx render(2Gk r22) {
        csz.A0q(r22, 0);
        r22.A09(-768674603, 0);
        try {
            boolean z = this.A01;
            1Ng r1 = r22.A04();
            1PS r8 = r22.A0D;
            20q r0 = r8.A0C;
            if (r0 == null) {
                throw 001.A0Q("useInfiniteAnimationGroup must be called within a LithoTree");
            }
            e7i e7iVar = (e7i) 2Vk.A03(r22, new fcb(r22, r1, r0), 1OA.A00);
            1PW r2 = r8.A0E;
            csz.A0q(e7iVar, 0);
            csz.A0q(r2, 1);
            eLQ elq = new eLQ();
            elq.A01 = e7iVar;
            elq.A02 = r2;
            elq.A03 = 001.A0z();
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r22.A09(-1822861935, 0);
            try {
                2Vw.A00(r22, new fca(elq, e7iVar, z), new Object[]{elq});
                r22.A07();
                r22.A09(-1822861934, 0);
                2Vw.A00(r22, new cud(e7iVar, 91), new Object[]{Unit.INSTANCE});
                r22.A07();
                r22.A07();
                long jA0c = 2J6.A0c(2.5f);
                long jA0c2 = 2J6.A0c(10.0f);
                fu1 fu1Var = A04;
                Integer num = 0Rv.A00;
                ewz ewzVarA00 = eLQ.A00(fu1Var, elq, num, "leftBar", jA0c, jA0c2);
                ewz ewzVarA01 = eLQ.A00(A03, elq, num, "centerBar", jA0c, jA0c2);
                ewz ewzVarA02 = eLQ.A00(A05, elq, num, "rightBar", jA0c, jA0c2);
                int iFZ9 = this.A00.FZ9(2HT.A04);
                2JS r15 = 2JS.A04;
                2JR r16 = 2JR.A03;
                1S9 r11 = 1S9.A05(3.0f);
                1Rt r10 = 2Jv.A03(Fv4.A0S(1Rt.A02, 2J6.A0W()));
                1Rz r3 = Fv3.A0a();
                r3.A00(A03(ewzVarA00, 6.0f, iFZ9));
                r3.A00(A03(ewzVarA01, 10.0f, iFZ9));
                return new 2JV(r10, r11, (1S9) null, (1S9) null, (2JS) null, r15, r16, (5tT) null, (String) null, Fv3.A10(A03(ewzVarA02, 6.0f, iFZ9), r3), false);
            } catch (Throwable th) {
                r22.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r22.A07();
            throw th2;
        }
    }
}
