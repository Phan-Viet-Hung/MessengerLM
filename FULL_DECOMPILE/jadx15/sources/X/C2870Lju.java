package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lju, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2870Lju extends 1NX {
    public C1747LDa A00;
    public String A01;
    public String A02;
    public Function1 A03;

    public 1Jx render(2Gk r25) {
        Lifecycle lifecycle;
        csz.A0q(r25, 0);
        4z0 r5 = 20y.A00;
        Object objA0y = AbstractC1601L6u.A0y(r25, r5);
        if (objA0y == null) {
            throw 001.A0P();
        }
        Lifecycle lifecycle2 = ((LifecycleOwner) objA0y).getLifecycle();
        r25.A09(-1740530211, 0);
        try {
            C1747LDa c1747LDa = this.A00;
            C1664L9f.A04(r25, lifecycle2, this, new Object[]{c1747LDa, lifecycle2}, 115);
            r25.A07();
            r25.A09(-1740530210, 0);
            Fuk fuk = c1747LDa.A0P;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            csz.A0q(fuk, 1);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) AbstractC1601L6u.A0y(r25, r5);
            if (lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
                throw 001.A0Q("No LifecycleOwner found");
            }
            r25.A09(-2145349904, 0);
            try {
                Object objA00 = 2nN.A00(r25, C6557NMf.A02(fuk, 106), new DiR(lifecycle, fuk, state, (5Bx) null, 2), new Object[]{fuk, state});
                r25.A07();
                C5333Mmd c5333Mmd = (C5333Mmd) objA00;
                1Rt r22 = 2QR.A06(2QR.A07(Fv3.A0R(r25), C1612L7f.A03(this, 45), 0.0f, 0.0f), C1612L7f.A03(this, 46), 0.0f, 0.0f);
                String str = this.A01;
                String str2 = this.A02;
                NIY niyA13 = AbstractC1600L6t.A13(c1747LDa, 39);
                NIY niyA14 = AbstractC1600L6t.A13(c1747LDa, 40);
                NIU niuA14 = AbstractC1600L6t.A14(c1747LDa, 78);
                NIY niyA15 = AbstractC1600L6t.A13(c1747LDa, 41);
                NIU niuA15 = AbstractC1600L6t.A14(c1747LDa, 79);
                NIY niyA16 = AbstractC1600L6t.A13(c1747LDa, 42);
                NIY niyA17 = AbstractC1600L6t.A13(c1747LDa, 37);
                NIU niuA16 = AbstractC1600L6t.A14(c1747LDa, 72);
                NIU niuA17 = AbstractC1600L6t.A14(c1747LDa, 73);
                NIU niuA18 = AbstractC1600L6t.A14(c1747LDa, 74);
                NIU niuA19 = AbstractC1600L6t.A14(c1747LDa, 75);
                NIU niuA110 = AbstractC1600L6t.A14(c1747LDa, 76);
                Function1 function1 = this.A03;
                NIY niyA18 = AbstractC1600L6t.A13(c1747LDa, 38);
                NIU niuA111 = AbstractC1600L6t.A14(c1747LDa, 77);
                L7G l7gA03 = L7G.A03(this, 120);
                L7G l7gA04 = L7G.A03(this, 121);
                csz.A0q(str, 0);
                csz.A0q(c5333Mmd, 1);
                csz.A0q(function1, 13);
                C3189Lp3 c3189Lp3 = new C3189Lp3();
                c3189Lp3.A02 = str;
                c3189Lp3.A01 = c5333Mmd;
                c3189Lp3.A03 = str2;
                c3189Lp3.A0B = niuA19;
                c3189Lp3.A0E = niyA13;
                c3189Lp3.A0J = niyA14;
                c3189Lp3.A0A = niuA14;
                c3189Lp3.A0F = niyA16;
                c3189Lp3.A0K = niyA17;
                c3189Lp3.A0C = niuA16;
                c3189Lp3.A09 = niuA17;
                c3189Lp3.A0D = niuA18;
                c3189Lp3.A07 = l7gA03;
                c3189Lp3.A0H = function1;
                c3189Lp3.A0I = niyA18;
                c3189Lp3.A08 = niuA111;
                c3189Lp3.A0G = niyA15;
                c3189Lp3.A06 = niuA15;
                c3189Lp3.A05 = l7gA04;
                c3189Lp3.A04 = niuA110;
                c3189Lp3.A00 = r22;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3189Lp3;
            } catch (Throwable th) {
                r25.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r25.A07();
            throw th2;
        }
    }
}
