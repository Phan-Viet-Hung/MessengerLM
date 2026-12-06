package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LnD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3075LnD extends 1NX {
    public FbUserSession A00;
    public 1Rt A01;
    public C4606MWf A02;
    public MigColorScheme A03;
    public McomThreadIds A04;
    public ImmutableList A05;
    public String A06;
    public boolean A07;

    public 1Jx render(2Gk r36) {
        int i;
        csz.A0q(r36, 0);
        r36.A09(-1281024377, 0);
        try {
            L75 l75A04 = L75.A04(41);
            Object[] objArr = 1OA.A00;
            Object value = ANR.A0U(r36, l75A04, objArr).getValue();
            r36.A09(-1281024376, 0);
            2Vu r17 = Fv5.A0I(r36, C1629L7w.A03(value, 137), objArr);
            r36.A09(-1281024375, 0);
            2Vu r2 = Fv5.A0I(r36, C1629L7w.A03(value, 135), objArr);
            r36.A09(-1281024374, 0);
            2Vu r15 = Fv5.A0I(r36, C1629L7w.A03(value, 138), objArr);
            r36.A09(-1281024373, 0);
            2Vu r29 = Fv5.A0I(r36, C1629L7w.A03(value, 136), objArr);
            FbUserSession fbUserSession = this.A00;
            boolean zA1Y = 18k.A1Y(1B2.A09(), 36310834640521267L);
            MobileConfigUnsafeContext mobileConfigUnsafeContextA0N = 18l.A0N(fbUserSession, 0);
            if (mobileConfigUnsafeContextA0N.BA3(36310834640521267L)) {
                String strD9z = mobileConfigUnsafeContextA0N.D9z(36873784594923768L);
                csz.A0a(strD9z);
                i = 2132027901;
                if (strD9z.equals("mark_as_shipped")) {
                    i = 2132037909;
                }
            } else {
                i = 2132027878;
            }
            1Rt r0 = this.A01;
            ArrayList arrayListA0z = 001.A0z();
            MigColorScheme migColorScheme = this.A03;
            C4606MWf c4606MWf = this.A02;
            SxY sxYA04 = 8zu.A04(r36.A0D);
            sxYA04.A2H(false);
            sxYA04.A28(migColorScheme);
            sxYA04.A27(i);
            sxYA04.A24();
            sxYA04.A2A(new C5797Mvh(c4606MWf, 0));
            sxYA04.A0d(0.0f);
            arrayListA0z.add(sxYA04.A23());
            1Rt r19 = 2QL.A0Q(1Rt.A02, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            2LP r1 = new 2LP((1PS) null, (Function0) null, L89.A00(r36, this, r15, 39));
            csz.A0q(fbUserSession, 0);
            csz.A0f(migColorScheme);
            GJE gje = new GJE();
            gje.A00 = fbUserSession;
            gje.A01 = r1;
            gje.A02 = migColorScheme;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(gje);
            Integer num = (Integer) r17.getValue();
            ImmutableList immutableList = this.A05;
            boolean zA1X = 4HX.A1X(r2);
            2LP r3 = new 2LP((1PS) null, (Function0) null, L8U.A00(r2, r17, this, r36, 20));
            McomThreadIds mcomThreadIds = this.A04;
            csz.A0f(immutableList);
            csz.A0h(mcomThreadIds);
            IwQ iwQ = new IwQ();
            iwQ.A00 = fbUserSession;
            iwQ.A05 = num;
            iwQ.A04 = immutableList;
            iwQ.A06 = zA1X;
            iwQ.A03 = mcomThreadIds;
            iwQ.A02 = migColorScheme;
            iwQ.A01 = r3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(iwQ);
            arrayListA0z.add(new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            2LP r4 = new 2LP((1PS) null, (Function0) null, new C6606NOd(8, r29, r17, this, r36, r15));
            boolean z = !4HX.A1X(r29);
            String strA0J = zA1Y ? 2ZT.A0J(r36, this.A06, 2132027803) : 2ZT.A0J(r36, this.A06, 2132027807);
            if (4HX.A1X(r29)) {
                i = 2132027810;
            }
            C2994Llu c2994Llu = new C2994Llu();
            c2994Llu.A01 = fbUserSession;
            c2994Llu.A05 = z;
            c2994Llu.A04 = strA0J;
            c2994Llu.A00 = i;
            c2994Llu.A03 = migColorScheme;
            c2994Llu.A02 = r4;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2994Llu);
            return new 2IP(r0, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r36.A07();
            throw th;
        }
    }
}
