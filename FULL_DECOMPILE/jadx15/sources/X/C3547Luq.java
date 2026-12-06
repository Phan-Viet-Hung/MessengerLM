package X;

import android.content.Context;
import com.facebook.fds.FDSButton;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Luq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3547Luq extends 1NX {
    public Function0 A00;
    public Function0 A01;
    public Function0 A02;
    public Function0 A03;
    public Function0 A04;
    public Function1 A05;
    public Fuk A06;
    public Fuk A07;

    public static final int A03(int i, float f) {
        ME8 me8 = ME8.RECORDER;
        float f2 = i - 86;
        if (f < 1.0f) {
            f = 1.0f;
        }
        float f3 = me8.barGapDp;
        int i2 = (int) (((f2 - (28.0f * f)) + f3) / (me8.barWidthDp + f3));
        if (i2 < 1) {
            return 1;
        }
        return i2;
    }

    public static final 2IP A04(ady adyVar, EnumC4250MHz enumC4250MHz, 1js r17, CharSequence charSequence, Function0 function0) {
        2JS r6 = 2JS.A04;
        2JR r7 = 2JR.A03;
        1Rt r2 = C6611NOi.A01(Fv7.A0a(20Y.A0O(Fv4.A0S(1Rt.A02, 2J6.A0K()), Fv5.A0t()), charSequence), function0, 96);
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(new C1834LHb(adyVar, EnumC4248MHx.SIZE_24, enumC4250MHz, r17, null, false));
        return new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, r6, r7, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:46:0x020a A[PHI: r2 r6
      0x020a: PHI (r2v9 X.M1V) = (r2v6 X.M1V), (r2v12 X.M1V) binds: [B:43:0x01ea, B:41:0x01e6] A[DONT_GENERATE, DONT_INLINE]
      0x020a: PHI (r6v5 java.util.List) = (r6v3 java.util.List), (r6v6 java.util.List) binds: [B:43:0x01ea, B:41:0x01e6] A[DONT_GENERATE, DONT_INLINE]] */
    public 1Jx render(2Gk r52) {
        boolean z;
        int i;
        M1V m1v;
        long j;
        Object obj;
        M1V m1v2;
        csz.A0q(r52, 0);
        r52.A09(-1088748366, 0);
        try {
            MIU miu = (MIU) 4a9.A01(r52, this.A07);
            r52.A07();
            r52.A09(-1088748365, 0);
            C2504LdF c2504LdF = (C2504LdF) 4a9.A01(r52, this.A06);
            r52.A07();
            M1W m1w = miu instanceof M1W ? (M1W) miu : null;
            if (m1w != null) {
                z = c2504LdF.A01;
            }
            Context context = r52.A0D.A0B;
            int i2 = 18l.A09(context).screenWidthDp - 24;
            float f = 18l.A09(context).fontScale;
            boolean zA1Z = AbstractC1603L6w.A1Z(context, 1);
            20X r10 = 1Rt.A02;
            1Rt r41 = 2H1.A0s(r10, Fv5.A0l(), Fv6.A0u(11), Fv5.A0m());
            ArrayList arrayListA0z = 001.A0z();
            1Rt r31 = 2Jv.A04(r10);
            ArrayList arrayListA0z2 = 001.A0z();
            if (z) {
                i = 2132038509;
            } else {
                i = 2132038511;
                if (m1w != null) {
                    i = 2132038513;
                }
            }
            arrayListA0z2.add(new FDSText(1js.A2C, (L78) AbstractC1610L7d.A08(L78.A00, 1S9.A06(2J6.A0B())), 5Hc.A0R, null, new C2496Ld7(null, null, 2Qs.A02, null, null, null, 0, 516095, 0L, false, false), 2ZT.A0I(r52, i)));
            arrayListA0z.add(new 2IP(r31, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            if (m1w != null) {
                List list = m1w.A02;
                long j2 = m1w.A00;
                int iA03 = A03(i2, f);
                Function0 function0 = this.A02;
                Function1 function1 = this.A05;
                csz.A0q(list, 0);
                csz.A0g(c2504LdF);
                csz.A0i(function0);
                csz.A0j(function1);
                C3046Lmk c3046Lmk = new C3046Lmk();
                c3046Lmk.A03 = list;
                c3046Lmk.A01 = j2;
                c3046Lmk.A00 = iA03;
                c3046Lmk.A02 = c2504LdF;
                c3046Lmk.A06 = zA1Z;
                c3046Lmk.A04 = function0;
                c3046Lmk.A05 = function1;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                obj = c3046Lmk;
            } else {
                if (miu instanceof M1V) {
                    m1v = (M1V) miu;
                    if (m1v != null && (list = m1v.A01) != null) {
                        j = m1v.A00;
                    }
                    int iA04 = A03(i2, f);
                    Function0 function2 = this.A04;
                    csz.A0h(function2);
                    C2946Ll8 c2946Ll8 = new C2946Ll8();
                    c2946Ll8.A02 = list;
                    c2946Ll8.A01 = j;
                    c2946Ll8.A00 = iA04;
                    c2946Ll8.A04 = zA1Z;
                    c2946Ll8.A03 = function2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    obj = c2946Ll8;
                } else {
                    m1v = null;
                }
                List list2 = QJa.A00;
                if (m1v == null) {
                    j = 0;
                } else {
                    j = m1v.A00;
                }
                int iA05 = A03(i2, f);
                Function0 function3 = this.A04;
                csz.A0h(function3);
                C2946Ll8 c2946Ll9 = new C2946Ll8();
                c2946Ll9.A02 = list2;
                c2946Ll9.A01 = j;
                c2946Ll9.A00 = iA05;
                c2946Ll9.A04 = zA1Z;
                c2946Ll9.A03 = function3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                obj = c2946Ll9;
            }
            arrayListA0z.add(obj);
            2JS r24 = 2JS.A04;
            1S9 r20 = Fv6.A0u(9);
            1Rt r19 = Fv6.A0O(ANS.A0P(r10, 2J6.A0J()), 2J6.A07());
            ArrayList arrayListA0z3 = 001.A0z();
            arrayListA0z3.add(A04(ady.ALe, EnumC4250MHz.FILLED, 1js.A18, 2ZT.A0I(r52, 2132038495), this.A01));
            if (m1w != null) {
                arrayListA0z3.add(A04(ady.AHf, EnumC4250MHz.OUTLINE, 1js.A01, 2ZT.A0I(r52, 2132038512), this.A03));
            }
            boolean z2 = false;
            arrayListA0z3.add(new 2IP(2QL.A0Q(r10, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            String strA0I = 2ZT.A0I(r52, 2132038492);
            Integer num = 0Rv.A00;
            Integer num2 = 0Rv.A01;
            if (m1w == null ? !(!(miu instanceof M1V) || (m1v2 = (M1V) miu) == null || m1v2.A00 < 1000) : !z) {
                z2 = true;
            }
            arrayListA0z3.add(new FDSButton(null, null, num, num2, num2, strA0I, C6611NOi.A03(this, 97), false, z2, false));
            arrayListA0z.add(new 2JV(r19, r20, (1S9) null, (1S9) null, (2JS) null, r24, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2IP(r41, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r52.A07();
            throw th;
        }
    }
}
