package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import app.hushmessenger.extension.MaterialYouTheme;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MSJ {
    public static final void A00(InterfaceC6752NTz interfaceC6752NTz, 5Pd r36, 1PS r37, boolean z) {
        2IP r0;
        Context context = r37.A0B;
        Drawable drawableAt8 = interfaceC6752NTz.At8(context, ady.A5r, EnumC4248MHx.SIZE_20, EnumC4250MHz.OUTLINE);
        2pS r2 = z ? new 2pS(r37, (String) null, 0) : new 5T1(r37, (String) null);
        Fv3.A1N(r2);
        r2.A1m(r37.A0M(2132026600));
        r2.A1I(r37.A0B(C3769LyS.class, "InstantGameArcadeNavBarComponent", -1047175806));
        int color = MaterialYouTheme.getColor(context, 2132344972);
        float fA00 = 0AL.A00(context, 2.1324105E9f);
        2JS r12 = 2JS.A04;
        ((2Ik) r2).A03 = r12;
        2JR r9 = 2JR.A03;
        ((2Ik) r2).A04 = r9;
        r2.A1D(MSI.A00(fA00, color));
        r2.A1A(2132410373);
        r2.A1e(2J8.A0A, 2132410373);
        r2.A1W(2mH.A02);
        r2.A1s("continue_transition_key");
        Float fA0d = 7Bs.A0d();
        2JR r31 = 2JR.A08;
        20X r4 = 1Rt.A02;
        long jA01 = 8sO.A01(r37, 2132410373);
        if (z) {
            1Rt r10 = Fv6.A0b(r4, 1S9.A06(jA01), 8sO.A01(r37, 2132410373));
            long jA0c = 2J6.A0c(120.0f);
            1Rt r24 = 2H1.A0D(2H1.A0C(r10, jA0c), jA0c);
            ArrayList arrayListA0z = 001.A0z();
            1Rt r14 = 20Y.A0D(2QL.A0Q(r4, (1S9) null, fA0d, (Float) null, (Float) null), 270.0f);
            ArrayList arrayListA0z2 = 001.A0z();
            2RU r1 = 1Rq.A04(r37, 0);
            r1.A2E(2132026600);
            r1.A2C(Fv5.A01(1js.A1j, r37));
            r1.A2G(2132410439);
            r1.A2H(C3769LyS.A0E);
            Fv3.A1S(r1, arrayListA0z2);
            arrayListA0z.add(new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, r12, r9, (5tT) null, (String) null, arrayListA0z2, false));
            r2.A24(new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, r12, r31, (5tT) null, (String) null, arrayListA0z, false));
            1Rt r15 = 20Y.A0D(Fv6.A0M(r4, 8sO.A01(r37, 2132410373)), 270.0f);
            ArrayList arrayListA0z3 = 001.A0z();
            2KG r3 = AbstractC1601L6u.A0I(drawableAt8, r37);
            r3.A24(2132344866);
            Fv7.A1H(r3, arrayListA0z3);
            r0 = new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, r12, r9, (5tT) null, (String) null, arrayListA0z3, false);
        } else {
            1Rt r25 = 2H1.A0C(2H1.A0D(Fv6.A0L(r4, jA01), 2J6.A0c(120.0f)), 2J6.A0R());
            ArrayList arrayListA0z4 = 001.A0z();
            2KG r8 = AbstractC1601L6u.A0I(drawableAt8, r37);
            r8.A24(2132344866);
            Fv7.A1H(r8, arrayListA0z4);
            1Rt r16 = 2QL.A0Q(r4, (1S9) null, fA0d, (Float) null, (Float) null);
            ArrayList arrayListA0z5 = 001.A0z();
            2RU r7 = 1Rq.A04(r37, 0);
            r7.A2B(1);
            r7.A2E(2132026600);
            r7.A2C(Fv5.A01(1js.A1j, r37));
            r7.A2G(2132410439);
            r7.A2H(C3769LyS.A0E);
            Fv3.A1S(r7, arrayListA0z5);
            arrayListA0z4.add(new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r12, r9, (5tT) null, (String) null, arrayListA0z5, false));
            r0 = new 2JV(r25, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r12, r31, (5tT) null, (String) null, arrayListA0z4, false);
        }
        r2.A24(r0);
        r36.A24(r2.A22());
    }
}
