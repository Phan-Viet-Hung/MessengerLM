package X;

import com.facebook.fds.text.FDSText;
import com.facebook.presence.status.data.activity.model.StatusActivityModel;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LrQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3336LrQ extends 1NX {
    public StatusActivityModel A00;
    public Function1 A01;
    public boolean A02;
    public boolean A03;
    public static final 5Hc A05 = 5Hc.A0M;
    public static final 5Hc A04 = 5Hc.A09;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r41) throws 0Up {
        csz.A0q(r41, 0);
        9A6 r0 = null;
        if (this.A03) {
            1PS r5 = r41.A0D;
            float fA03 = r5.A0E.A03(4MF.A01(r5).A08(4MH.A08));
            r0 = 9A6.A00();
            AbstractC5343Mmn.A0H(r0, 1js.A1A, r5);
            r0.setCornerRadius(fA03);
        }
        1PS r2 = r41.A0D;
        int iA08 = 4MF.A01(r2).A08(4MH.A08);
        boolean z = this.A02;
        float f = 12.0f;
        float f2 = 89.0f;
        if (z) {
            f = 8.0f;
            f2 = 60.0f;
        }
        StatusActivityModel statusActivityModel = this.A00;
        String str = statusActivityModel.A01;
        5Hc r34 = A05;
        1js r32 = 1js.A1h;
        2Qs r21 = 2Qs.A02;
        C2496Ld7 c2496Ld7 = new C2496Ld7(null, null, r21, null, null, null, 1, 516031, 0L, false, false);
        L79 l79 = L78.A00;
        1S9 r8 = 1S9.A06(2J6.A0T());
        FDSText fDSText = new FDSText(r32, z ? (L78) AbstractC1610L7d.A09(l79, r8) : (L78) AbstractC1610L7d.A08(l79, r8), r34, null, c2496Ld7, str);
        int i = statusActivityModel.A00;
        FDSText fDSText2 = new FDSText(r32, null, A04, null, new C2496Ld7(null, null, r21, null, null, null, 1, 516031, 0L, false, false), 2ZT.A0I(r41, i));
        20X r10 = 1Rt.A02;
        9A6 r14 = 9A6.A00();
        AbstractC5343Mmn.A0H(r14, 1js.A0M, r2);
        1PW r9 = r2.A0E;
        r14.setCornerRadius(r9.A03(iA08));
        r14.setStroke(r9.A03(1.0f), Fv5.A01(1js.A0I, r2));
        1Rt r3 = 20Y.A02(r14, r10);
        long jA03 = Fv3.A03(f);
        1Rt r19 = 2QL.A0Q(Fv6.A0X(r3, jA03), (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
        2JS r24 = 2JS.A04;
        2JR r25 = 2JR.A03;
        List listA10 = Fv3.A10(fDSText2, AbstractC1601L6u.A0a(fDSText));
        2JV r18 = z ? new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r24, r25, (5tT) null, (String) null, listA10, false) : new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, r24, r25, (5tT) null, (String) null, listA10, false);
        C5087Mgl c5087Mgl = new C5087Mgl(0SF.A0o(str, ", ", 2ZT.A0I(r41, i)), C6611NOi.A03(this, 42));
        long jA04 = Fv3.A04(iA08);
        C5621Msr c5621Msr = new C5621Msr(jA04);
        C5208Mjk c5208Mjk = new C5208Mjk(EnumC4092MBm.NON_MEDIA);
        C5622Mss c5622Mss = new C5622Mss();
        c5622Mss.A00 = jA04;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        1Jx r6 = AbstractC4864Mcv.A00(null, c5208Mjk, c5087Mgl, c5621Msr, new C5022MfV(c5622Mss, null), r18, r41, "android.widget.Button", QJa.A00, null, false);
        1S9 r23 = 1S9.A06(jA03);
        1S9 r26 = 1S9.A06(jA03);
        long jA0O = 2J6.A0O();
        1Rt r4 = Fv6.A0J(2H1.A0z(r10, (1S9) null, (1S9) null, (1S9) null, (1S9) null, r23, (1S9) null, r26, 1S9.A06(jA0O), 1S9.A06(jA0O)), f2);
        if (!z) {
            r4 = 2H1.A0D(r4, 2J6.A0c(108.0f));
        }
        1Rz r7 = AbstractC1601L6u.A0a(r6);
        if (r0 != null) {
            r7.A00(new 2IP(20Y.A0K(20Y.A02(r0, 2QL.A0O(2QL.A06(r10), 1S9.A06(jA0O), 1S9.A06(jA03), 1S9.A06(jA0O), 1S9.A06(jA03))), 2J6.A0c(5.0f)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A0a().A00, false));
        }
        return new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r7.A00, false);
    }
}
