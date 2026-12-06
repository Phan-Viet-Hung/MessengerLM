package X;

import android.content.res.ColorStateList;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.composer.search.event.ActivateSearchEvent;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lp2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3188Lp2 extends 1NX {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public ColorStateList A04;
    public ColorStateList A05;
    public FbUserSession A06;
    public MigColorScheme A07;
    public FvK A08;
    public 5Hh A09;
    public 77w A0A;
    public Hnp A0B;
    public ImmutableList A0C;
    public String A0D;
    public List A0E;
    public Function1 A0F;
    public fum A0G;
    public fum A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;

    /* JADX WARN: Code duplicated, block: B:16:0x007b  */
    public 1Jx render(2Gk r42) {
        C3048Lmm c3048Lmm;
        long jA07;
        Object objInvoke;
        boolean z;
        csz.A0q(r42, 0);
        r42.A09(-159135503, 0);
        try {
            2Vu r1 = L7B.A02(r42, 157);
            r42.A09(-159135502, 0);
            List list = this.A0E;
            boolean z2 = this.A0J;
            Boolean boolValueOf = Boolean.valueOf(z2);
            boolean z3 = this.A0K;
            Boolean boolValueOf2 = Boolean.valueOf(z3);
            GD7 gd7 = (GD7) L7G.A01(r42, this, new Object[]{list, boolValueOf, boolValueOf2}, 54);
            r42.A07();
            r42.A09(-159135501, 0);
            List listA13 = Fv7.A13(r42, L7G.A03(this, 55), new Object[]{list, boolValueOf, boolValueOf2});
            C6643NPo c6643NPo = new C6643NPo(r1, this, 2);
            2JS r28 = null;
            if (z3) {
                r42.A09(-159135500, 0);
                int i = this.A03;
                1Ng r10 = r42.A05(Integer.valueOf(i));
                try {
                    MigColorScheme migColorScheme = this.A07;
                    if (!4HX.A1X(r1)) {
                        z = this.A0D.length() > 0;
                    }
                    fum fumVar = this.A0G;
                    Function1 function1 = this.A0F;
                    AbstractC1602L6v.A19(1, 2, list, migColorScheme, fumVar);
                    csz.A0j(function1);
                    c3048Lmm = new C3048Lmm();
                    c3048Lmm.A05 = c6643NPo;
                    c3048Lmm.A02 = list;
                    c3048Lmm.A01 = migColorScheme;
                    c3048Lmm.A00 = i;
                    c3048Lmm.A06 = z;
                    c3048Lmm.A04 = fumVar;
                    c3048Lmm.A03 = function1;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r42.A0A(r10, true);
                    r42.A07();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        r42.A0A(r10, false);
                        throw th2;
                    }
                }
            } else {
                c3048Lmm = null;
            }
            20X r2 = 1Rt.A02;
            int i2 = this.A01;
            1Rt r21 = 20Y.A0G(r2, i2);
            ArrayList arrayListA0z = 001.A0z();
            if (c3048Lmm == null) {
                if (z2) {
                    r28 = 2JS.A04;
                    jA07 = 2J6.A0T();
                } else {
                    jA07 = ANS.A07();
                }
                1S9 r24 = 1S9.A06(jA07);
                1Rt r23 = Fv6.A0h(2QL.A0Q(r2, (1S9) null, (Float) null, ANR.A0i(), (Float) null), 4HX.A0R(16.0d), 1S9.A06(z2 ? 2J6.A0S() : Double.doubleToRawLongBits(4.0d)), z2 ? 2J6.A0S() : Double.doubleToRawLongBits(4.0d));
                ArrayList arrayListA0z2 = 001.A0z();
                if (z2) {
                    Float fA0d = 7Bs.A0d();
                    1Rt r30 = 2QL.A0Q(r2, (1S9) null, fA0d, fA0d, (Float) null);
                    ArrayList arrayListA0z3 = 001.A0z();
                    arrayListA0z3.add(c6643NPo.invoke(r2, null, null, null, 0));
                    objInvoke = new 2IP(r30, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
                } else {
                    objInvoke = c6643NPo.invoke(r2, null, null, null, 0);
                }
                arrayListA0z2.add(objInvoke);
                if (z2) {
                    if (gd7 != null) {
                        MigColorScheme migColorScheme2 = this.A07;
                        fum fumVar2 = this.A0G;
                        csz.A0q(migColorScheme2, 0);
                        csz.A0q(fumVar2, 2);
                        GK7 gk7 = new GK7();
                        gk7.A00 = migColorScheme2;
                        gk7.A01 = gd7;
                        gk7.A02 = fumVar2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z2.add(gk7);
                    }
                    if (!listA13.isEmpty()) {
                        MigColorScheme migColorScheme3 = this.A07;
                        fum fumVar3 = this.A0G;
                        csz.A0q(migColorScheme3, 0);
                        csz.A0q(fumVar3, 2);
                        GK8 gk8 = new GK8();
                        gk8.A00 = migColorScheme3;
                        gk8.A01 = listA13;
                        gk8.A02 = fumVar3;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z2.add(gk8);
                    }
                }
                c3048Lmm = new 2JV(r23, r24, (1S9) null, (1S9) null, (2JS) null, r28, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            }
            arrayListA0z.add(c3048Lmm);
            if (this.A0I) {
                Integer num = 0Rv.A00;
                1Rt r25 = 2H1.A0U(r2, 4HX.A0R(16.0d));
                ArrayList arrayListA0z4 = 001.A0z();
                ImmutableList immutableList = this.A0C;
                int i3 = this.A00;
                FvK fvK = this.A08;
                int iFZA = fvK.FZA(0Rv.A0M);
                int iFZA2 = fvK.FZA(0Rv.A0u);
                int iFZA3 = fvK.FZA(0Rv.A0S);
                5Hh r13 = this.A09;
                boolean zA1Y = 18k.A1Y(1B2.A09(), 36320322221260568L);
                boolean zA1Y2 = 18k.A1Y(1B2.A06(), 72340293082158864L);
                fu1 fu1Var = C3491Ltv.A0N;
                long jA0D = 2J6.A0D();
                long jA0E = 2J6.A0E();
                long jA0d = 2J6.A0d(53);
                long jA0d2 = 2J6.A0d(28);
                ActivateSearchEvent activateSearchEvent = new ActivateSearchEvent(num);
                csz.A0m(immutableList);
                csz.A0q(r13, 16);
                C3491Ltv c3491Ltv = new C3491Ltv();
                c3491Ltv.A02 = i3;
                c3491Ltv.A01 = iFZA;
                c3491Ltv.A03 = iFZA2;
                c3491Ltv.A09 = jA0D;
                c3491Ltv.A04 = i2;
                c3491Ltv.A0H = zA1Y;
                c3491Ltv.A0I = zA1Y2;
                c3491Ltv.A05 = iFZA3;
                c3491Ltv.A06 = i2;
                c3491Ltv.A0G = immutableList;
                c3491Ltv.A07 = 0;
                c3491Ltv.A0A = jA0E;
                c3491Ltv.A08 = 0;
                c3491Ltv.A0B = jA0E;
                c3491Ltv.A0C = jA0d;
                c3491Ltv.A0D = jA0d2;
                c3491Ltv.A0E = r13;
                c3491Ltv.A0F = activateSearchEvent;
                c3491Ltv.A0J = false;
                c3491Ltv.A0K = false;
                c3491Ltv.A00 = 100.0f;
                c3491Ltv.A0L = false;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z4.add(c3491Ltv);
                arrayListA0z.add(new 2JV(r25, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            }
            return Fv5.A0d(r21, arrayListA0z, false);
        } catch (Throwable th3) {
            r42.A07();
            throw th3;
        }
    }
}
