package X;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MWA {
    public static final 1QY A00;
    public static final 1QY A01;
    public static final 1QY A02;
    public static final 1QY A03;
    public static final 1QY A04;
    public static final 1QY A05;
    public static final 5lx A06;
    public static final 5lx A07;
    public static final 2mN A08;
    public static final 2mN A09;

    static {
        Interpolator interpolator = 7YF.A06.value;
        Interpolator interpolator2 = 1QY.A00;
        2mZ r2 = new 2mZ(interpolator, 200);
        A06 = r2;
        2mZ r3 = new 2mZ(7YF.A07.value, 150);
        A07 = r3;
        2mN r7 = 1QY.A07("FDSContextualMessageRootTransitionKey");
        61W r15 = 2ae.A01;
        r7.A04(r15);
        A08 = r7;
        2mN r6 = 1QY.A07("FDSContextualMessageRootTransitionKey");
        r6.A04(r15);
        7YF r10 = 7YF.A0A;
        Fv3.A1F(r10.value, r6, 280);
        A09 = r6;
        2mH r11 = 1QY.A04;
        2mN r1 = 1QY.A05(r11, "FDSContextualMessageTransitionKey");
        61W r9 = 2ae.A05;
        r1.A04(r9);
        ((3DM) r1).A02 = r3;
        r1.A02(0.95f);
        61W r4 = 2ae.A00;
        r1.A04(r4);
        ((3DM) r1).A02 = r3;
        r1.A02(0.0f);
        2mN r0 = 1QY.A07("FDSContextualMessageRootTransitionKey");
        r0.A04(r15);
        A00 = AbstractC1601L6u.A0Q(r1, r0);
        2mN r5 = AbstractC1603L6w.A0P(r11, r9, "FDSContextualMessageTransitionKey");
        ((3DM) r5).A02 = r2;
        r5.A01(0.95f);
        r5.A04(r4);
        ((3DM) r5).A02 = r2;
        r5.A01(0.0f);
        A01 = AbstractC1601L6u.A0Q(r5, r7);
        2mN r14 = AbstractC1603L6w.A0P(r11, r9, "FDSContextualMessageTransitionKey");
        7YF r13 = 7YF.A0B;
        Fv3.A1F(r13.value, r14, 200);
        r14.A02(0.95f);
        r14.A04(r4);
        Fv3.A1F(r13.value, r14, 200);
        r14.A02(0.0f);
        2mN r8 = 1QY.A07("FDSContextualMessageRootTransitionKey");
        r8.A04(r15);
        Fv3.A1F(r13.value, r8, 200);
        r8.A02(0.0f);
        A03 = new 1Qa(AbstractC1601L6u.A0Q(r14, r8), 200);
        2mN r12 = AbstractC1603L6w.A0P(r11, r9, "FDSContextualMessageTransitionKey");
        Fv3.A1F(r10.value, r12, 280);
        r12.A01(0.95f);
        r12.A04(r4);
        Fv3.A1F(r10.value, r12, 280);
        r12.A01(0.0f);
        A04 = new 1Qa(AbstractC1601L6u.A0Q(r12, r6), 280);
        A02 = r7;
        A05 = r6;
    }
}
