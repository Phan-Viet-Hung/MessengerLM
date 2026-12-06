package X;

import android.content.Context;
import android.graphics.Typeface;
import app.hushmessenger.extension.MaterialYouTheme;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LvV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3588LvV extends 1NX {
    public InterfaceC6743NTl A00;
    public List A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    private final 1Jx A03(FbUserSession fbUserSession, 65P r6, 2Vu r7) {
        if (!4HX.A1X(r7)) {
            return new C3316Lr6(fbUserSession, ady.A1v, ANR.A0T(C6616NOn.A02(r7, this, 166)), 2ZT.A0I(r6, 2132035944));
        }
        B67 b67A04 = B66.A04(r6.BMg());
        b67A04.A0B();
        B66 b66 = b67A04.A01;
        csz.A0a(b66);
        return b66;
    }

    private final 1NX A04(FbUserSession fbUserSession, 65P r12) {
        if (8M6.A04()) {
            return new GXo(new 2LP((1PS) null, (Function0) null, C6611NOi.A03(this, 139)), Fv4.A0V(1Rt.A02, r12, 2132035944), (Integer) null, 2132477785, 48, 32);
        }
        return new C3316Lr6(fbUserSession, ady.AIW, ANR.A0T(C6611NOi.A03(this, 140)), 2ZT.A0I(r12, 2132035944));
    }

    private final 2JV A05(65P r31, boolean z) {
        1PS r4 = r31.BMg();
        Context context = r4.A0B;
        int color = MaterialYouTheme.getColor(context, 2132345154);
        float fA00 = 0AL.A00(context, 2.1324105E9f);
        2JS r13 = 2JS.A04;
        2JR r14 = 2JR.A03;
        20X r5 = 1Rt.A02;
        1Rt r19 = AbstractC1603L6w.A0M(Fv4.A0V(Fv3.A0U(20Y.A02(MSI.A00(fA00, color), 2H1.A0B(2H1.A0C(C6611NOi.A01(2QL.A0Q(r5, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), this, 137), 2J6.A0A()), Fv3.A04(z ? 32 : 1000)))), r31, 2132026601), 2ZT.A08(r31), 2ZT.A08(r31));
        ArrayList arrayListA0z = 001.A0z();
        1Rt r8 = 2H1.A0D(20Y.A0D(r5, z ? 270 : 0), 2J6.A0c(145.0f));
        ArrayList arrayListA0z2 = 001.A0z();
        2RU r6 = 1Rq.A04(r4, 0);
        r6.A2E(2132026601);
        r6.A2C(Fv5.A01(1js.A1Y, r4));
        r6.A2G(2132410439);
        r6.A2H(Typeface.create("sans-serif-medium", 0));
        Fv3.A1S(r6, arrayListA0z2);
        arrayListA0z.add(new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r13, r14, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r13, r14, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r34) {
        Object obj;
        csz.A0q(r34, 0);
        8M6 r5 = (8M6) 195.A02(99001);
        1BX r2 = 18m.A0F();
        Context context = r34.A0D.A0B;
        FbUserSession fbUserSessionA08 = 392.A08(context, r2);
        r34.A09(-2106817167, 0);
        try {
            2Vu r7 = L7B.A02(r34, 128);
            boolean z = this.A03;
            C2411LbY c2411LbYA00 = MSK.A00(r5, this.A01);
            if (z) {
                2JS r16 = 2JS.A04;
                2JR r27 = 2JR.A08;
                20X r10 = 1Rt.A02;
                1Rt r22 = 2H1.A00(20Y.A0G(r10, MaterialYouTheme.getColor(context, 2132345574)));
                ArrayList arrayListA0z = 001.A0z();
                1Rt r12 = 2QL.A0Q(r10, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
                ArrayList arrayListA0z2 = 001.A0z();
                arrayListA0z2.add(A05(r34, true));
                if (!this.A04) {
                    arrayListA0z2.add(A04(fbUserSessionA08, r34));
                } else if (this.A02) {
                    arrayListA0z2.add(A03(fbUserSessionA08, r34, r7));
                }
                arrayListA0z.add(new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, r16, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                if (c2411LbYA00 != null) {
                    long jA0G = 2J6.A0G();
                    L7G l7gA03 = L7G.A03(this, 14);
                    L7G l7gA04 = L7G.A03(this, 15);
                    C3002Lm2 c3002Lm2 = new C3002Lm2();
                    c3002Lm2.A02 = c2411LbYA00;
                    c3002Lm2.A05 = true;
                    c3002Lm2.A01 = fbUserSessionA08;
                    c3002Lm2.A00 = jA0G;
                    c3002Lm2.A04 = l7gA03;
                    c3002Lm2.A03 = l7gA04;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3002Lm2);
                } else {
                    1Rt r0 = 2H1.A0F(r10, Fv5.A0t());
                    C3259LqB c3259LqB = new C3259LqB();
                    c3259LqB.A01 = r0;
                    c3259LqB.A00 = fbUserSessionA08;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3259LqB);
                }
                return new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, r16, r27, (5tT) null, (String) null, arrayListA0z, false);
            }
            2JS r28 = 2JS.A04;
            2JR r29 = 2JR.A08;
            20X r8 = 1Rt.A02;
            1Rt r23 = 20Y.A0G(r8, MaterialYouTheme.getColor(context, 2132345574));
            ArrayList arrayListA0z3 = 001.A0z();
            if (c2411LbYA00 != null) {
                long jA0G2 = 2J6.A0G();
                L7G l7gA05 = L7G.A03(this, 16);
                L7G l7gA06 = L7G.A03(this, 17);
                C3002Lm2 c3002Lm3 = new C3002Lm2();
                c3002Lm3.A02 = c2411LbYA00;
                c3002Lm3.A05 = false;
                c3002Lm3.A01 = fbUserSessionA08;
                c3002Lm3.A00 = jA0G2;
                c3002Lm3.A04 = l7gA05;
                c3002Lm3.A03 = l7gA06;
                obj = c3002Lm3;
            } else {
                1Rt r3 = 2H1.A0H(r8, Fv5.A0t());
                C3259LqB c3259LqB2 = new C3259LqB();
                c3259LqB2.A01 = r3;
                c3259LqB2.A00 = fbUserSessionA08;
                obj = c3259LqB2;
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z3.add(obj);
            1Rt r11 = 2H1.A0H(r8, 1S9.A06(2ZT.A03(r34)));
            ArrayList arrayListA0z4 = 001.A0z();
            boolean z2 = this.A04;
            if (z2 && this.A02) {
                arrayListA0z4.add(A03(fbUserSessionA08, r34, r7));
            }
            if (!z2) {
                arrayListA0z4.add(A04(fbUserSessionA08, r34));
            }
            195.A02(147714);
            arrayListA0z4.add(new GXo(new 2LP((1PS) null, (Function0) null, C6611NOi.A03(this, 138)), 2H1.A0F(Fv4.A0V(r8, r34, 2132035902), Fv5.A0l()), (Integer) null, 2132476507, 24, 24));
            arrayListA0z4.add(A05(r34, false));
            arrayListA0z3.add(new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            return new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r28, r29, (5tT) null, (String) null, arrayListA0z3, false);
        } catch (Throwable th) {
            r34.A07();
            throw th;
        }
    }
}
