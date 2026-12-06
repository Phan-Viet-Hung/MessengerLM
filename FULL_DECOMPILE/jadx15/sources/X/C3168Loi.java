package X;

import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Loi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3168Loi extends 1NX {
    public FbUserSession A00;
    public NQZ A01;
    public InterfaceC6655NQa A02;
    public MigColorScheme A03;
    public VuZ A04;
    public VuZ A05;
    public CharSequence A06;
    public CharSequence A07;
    public CharSequence A08;
    public String A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function1 A0D;
    public boolean A0E;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    /* JADX WARN: Code duplicated, block: B:46:0x0315  */
    /* JADX WARN: Code duplicated, block: B:57:0x04a7  */
    public 1Jx render(2Gk r126) throws 0Up {
        boolean z;
        2JS r5;
        2sa c3452LtI;
        1i4 r30;
        int i;
        C2540LeO c2540LeO;
        csz.A0q(r126, 0);
        r126.A09(-58252023, 0);
        try {
            List listA13 = Fv7.A13(r126, L75.A04(26), new Object[]{Unit.INSTANCE});
            QIw qIw = this.A02;
            Integer numValueOf = null;
            if ((qIw instanceof C2540LeO) && (c2540LeO = (C2540LeO) qIw) != null) {
                numValueOf = Integer.valueOf(c2540LeO.A00);
            }
            OJw oJw = this.A01;
            csz.A0q(oJw, 0);
            boolean z2 = oJw instanceof OJw;
            if (z2) {
                z = oJw.A03;
            }
            r126.A09(-58252022, 0);
            Function1 function1A02 = C6614NOl.A02(r126, this, 115);
            20X r14 = 1Rt.A02;
            Float fValueOf = Float.valueOf(1.0f);
            1Rt r1 = 2QL.A0Q(r14, (1S9) null, fValueOf, (Float) null, (Float) null);
            MigColorScheme migColorScheme = this.A03;
            1Rt r115 = Fv5.A0X(r1, migColorScheme);
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(new GUJ(migColorScheme, this.A0A));
            CharSequence charSequence = this.A08;
            20V r72 = 20V.A07;
            2QF r70 = 2QF.A0B;
            2Qs r68 = 2Qs.A04;
            Float fValueOf2 = Float.valueOf(0.0f);
            1Rt r6 = 2QL.A0Q(r14, (1S9) null, fValueOf2, fValueOf2, (Float) null);
            CharSequence charSequence2 = this.A07;
            1Rt r7 = Fv6.A0M(r6, charSequence2 == null ? 2J6.A0K() : ANS.A07());
            long jA0J = 2J6.A0J();
            1Rt r67 = Fv6.A0O(r7, jA0J);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            5dD r65 = 1VA.A03;
            2QN r69 = 2QN.A04;
            arrayListA0z.add(new 2QO(alignment, truncateAt, r65, (5nA) null, r67, r68, r69, r70, (5Dq) null, r72, migColorScheme, (4Yd) null, (4Yc) null, charSequence, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            if (charSequence2 != null) {
                arrayListA0z.add(new 2QO(alignment, truncateAt, r65, (5nA) null, Fv6.A0O(Fv6.A0c(2QL.A0Q(r14, (1S9) null, fValueOf2, fValueOf2, (Float) null), Fv5.A0m(), 2J6.A0K()), jA0J), r68, r69, 2QF.A0D, (5Dq) null, 20V.A02, migColorScheme, (4Yd) null, (4Yc) null, charSequence2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            }
            VuZ vuZ = this.A05;
            VuZ vuZ2 = this.A04;
            FbUserSessionImpl fbUserSessionImpl = this.A00;
            if (csz.areEqual(qIw, C5769MvF.A00)) {
                2sW r32 = 2sV.A00;
                r5 = 2JS.A04;
                1Rt r31 = 2QL.A04(r14);
                2sY r35 = 2sY.A05;
                2sZ r33 = 2sZ.A02;
                c3452LtI = new 2sa(fbUserSessionImpl, (5nA) null, r31, r32, r33, r33, r35, migColorScheme, vuZ, (ImmutableList) null, (CharSequence) null, (String) null, "HomebaseChatConfirmationComponent", false);
            } else if (csz.areEqual(qIw, C5768MvE.A00)) {
                2sW r34 = 2sV.A00;
                r5 = 2JS.A04;
                1Rt r36 = 2QL.A04(r14);
                2sY r37 = 2sY.A05;
                2sZ r38 = 2sZ.A02;
                c3452LtI = new 2sa(fbUserSessionImpl, (5nA) null, r36, r34, r38, r38, r37, migColorScheme, vuZ2, (ImmutableList) null, (CharSequence) null, (String) null, "HomebaseChatConfirmationComponent", false);
            } else if (qIw instanceof C2540LeO) {
                List list = eY0.A00;
                int i2 = ((C2540LeO) qIw).A00;
                C2403LbQ c2403LbQ = (C2403LbQ) QJb.A13(list, i2);
                if (c2403LbQ != null) {
                    20V r39 = 20V.A06;
                    r5 = 2JS.A04;
                    c3452LtI = new C3452LtI(2QL.A04(r14), r39, c2403LbQ, migColorScheme, null, 100, 100, i2, 12, 7, false);
                } else {
                    2sW r310 = 2sV.A00;
                    r5 = 2JS.A04;
                    1Rt r311 = 2QL.A04(r14);
                    2sY r312 = 2sY.A05;
                    2sZ r313 = 2sZ.A02;
                    c3452LtI = new 2sa(fbUserSessionImpl, (5nA) null, r311, r310, r313, r313, r312, migColorScheme, vuZ2, (ImmutableList) null, (CharSequence) null, (String) null, "HomebaseChatConfirmationComponent", false);
                }
            } else {
                if (!(qIw instanceof QIw)) {
                    throw 18k.A1A();
                }
                2sW r314 = 2sV.A00;
                List listSingletonList = Collections.singletonList(qIw.CBW().A0H);
                r5 = 2JS.A04;
                1Rt r29 = 2QL.A04(r14);
                2qm r315 = 2qm.A09;
                2sZ r316 = 2sZ.A02;
                c3452LtI = new 3OH(r29, r314, r316, r316, r315, r315, migColorScheme, "HomebaseChatConfirmationComponent", listSingletonList);
            }
            arrayListA0z.add(c3452LtI);
            String str = this.A09;
            2Qs r317 = 2Qs.A02;
            1Rt r2 = 2QL.A0Q(r14, (1S9) null, fValueOf2, fValueOf2, (Float) null);
            long jA09 = 2J6.A09();
            1Rt r3 = ANS.A0P(r2, jA09);
            long jA0G = 2J6.A0G();
            1Rt r318 = Fv6.A0O(r3, jA0G);
            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
            arrayListA0z.add(new 2QO(alignment, truncateAt, r65, (5nA) null, r318, r317, r69, r70, (5Dq) null, r72, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 2, 0, -1, true, false, true, false, false, false, false));
            if (MRT.A00(oJw)) {
                arrayListA0z.add(new 2QO(alignment2, truncateAt, r65, (5nA) null, C6614NOl.A00(Fv6.A0X(2QL.A0R(2QL.A0Q(r14, (1S9) null, fValueOf2, fValueOf2, (Float) null), r5), 2J6.A08()), this, 113), r317, r69, 2QF.A09, (5Dq) null, 20V.A03, migColorScheme, (4Yd) null, (4Yc) null, 2ZT.A0I(r126, oJw instanceof C2539LeN ? 2132025852 : 2132025856), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            }
            if (z2) {
                arrayListA0z.add(new IyY((View.OnClickListener) null, 1VA.A04, 2QL.A0Q(r14, (1S9) null, fValueOf2, fValueOf2, (Float) null), migColorScheme, this.A06, (CharSequence) null, (CharSequence) null, 1, false));
                1Rt r0 = 2QL.A0Q(r14, (1S9) null, fValueOf, fValueOf, (Float) null);
                long jA07 = ANS.A07();
                1Rt r319 = 2H1.A09(r0, jA07);
                6C6 r210 = 8et.A0U;
                1PS r4 = r126.A0D;
                04s r8 = r4.A03.A01;
                XTE xte = r8.A06;
                boolean z3 = r8.A0O;
                boolean z4 = r8.A0g;
                Integer num = 0Rv.A00;
                8ek r9 = Fv3.A0b(r4);
                String str2 = fbUserSessionImpl.A02;
                List list2 = oJw.A02;
                ArrayList arrayListA0z2 = 001.A0z();
                for (Object obj : list2) {
                    AbstractC1602L6v.A1T(((GCq) obj).A01, obj, str2, arrayListA0z2);
                }
                8ek.A05(r9, arrayListA0z2, C6608NOf.A01(96), L7H.A02(this, 18));
                r30 = null;
                arrayListA0z.add(new 8er(r210, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r319, (2rI) null, (5pK) null, 9Pv.A0A(r4, xte, AbstractC1601L6u.A03(r4, 1, jA07), z3, z4), r9.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
            } else {
                if (!(oJw instanceof C2539LeN)) {
                    throw 18k.A1A();
                }
                1Rt r10 = 2QL.A0Q(r14, (1S9) null, fValueOf, fValueOf, (Float) null);
                long jA08 = ANS.A07();
                1Rt r320 = Fv6.A0Z(2H1.A09(r10, jA08), 1S9.A06(jA0J), 2J6.A0H());
                6C6 r211 = 8et.A0U;
                1PS r11 = r126.A0D;
                04s r12 = r11.A03.A01;
                XTE xte2 = r12.A06;
                boolean z5 = r12.A0O;
                boolean z6 = r12.A0g;
                Integer num2 = 0Rv.A00;
                8ek r13 = Fv3.A0b(r11);
                8ek.A05(r13, listA13, C6608NOf.A01(95), new L95(6, migColorScheme, function1A02, numValueOf));
                r30 = null;
                arrayListA0z.add(new 8er(r211, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r320, (2rI) null, (5pK) null, 9Pv.A0A(r11, xte2, AbstractC1601L6u.A03(r11, 1, jA08), z5, z6), r13.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num2, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
            }
            if (z) {
                arrayListA0z.add(new 2QO(alignment2, truncateAt, r65, (5nA) null, Fv6.A0O(ANS.A0P(2QL.A0Q(r14, (1S9) null, fValueOf2, fValueOf2, (Float) null), jA09), jA0G), r68, r69, 2QF.A0D, (5Dq) null, 20V.A04, migColorScheme, (4Yd) null, (4Yc) null, 2ZT.A0I(r126, 2132025855), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            }
            if (z2) {
                i = !oJw.A03 ? 2132025854 : 2132025862;
            }
            arrayListA0z.add(new GZB(fbUserSessionImpl, r30, new 2LP((1PS) null, (Function0) null, C6614NOl.A03(this, 114)), 2H1.A0n(2QL.A0Q(r14, (1S9) null, fValueOf2, fValueOf2, (Float) null), 1S9.A06(jA0G), Fv7.A0x(z ? 16 : 8), 1S9.A06(jA09)), 9A8.A03, 8fq.A02, migColorScheme, 2ZT.A0I(r126, i), (CharSequence) null, !this.A0E));
            return new 2IP(r115, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r126.A07();
            throw th;
        }
    }
}
