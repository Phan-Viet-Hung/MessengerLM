package X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Los, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3178Los extends 1NX {
    public int A00;
    public int A01;
    public 9S6 A02;
    public FbUserSession A03;
    public 62i A04;
    public C2372Lav A05;
    public InterfaceC6738NTg A06;
    public C5112MhC A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function1 A0C;
    public fum A0D;
    public 1X3 A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;

    public 1Jx render(2Gk r24) {
        MEF mef;
        2KB r2;
        C3238Lpq c3238Lpq;
        GJQ gjq;
        Function0 function0;
        csz.A0q(r24, 0);
        int i = this.A00;
        if (i != 1) {
            mef = i != 2 ? MEF.A02 : MEF.A03;
        } else {
            mef = MEF.A04;
        }
        r24.A09(-2120814032, 0);
        try {
            int iA03 = Fv8.A03(r24, C6569NMr.A03(r24, this, 122), new Object[0]);
            if (mef == MEF.A02 || mef == MEF.A03) {
                2KG r1 = 2KB.A04(r24.A0D);
                r1.A25(iA03);
                r1.A0f(80.0f);
                r1.A0S(80.0f);
                r1.A0B();
                r2 = r1.A00;
            } else {
                r2 = null;
            }
            boolean z = this.A0F;
            C5112MhC c5112MhC = this.A07;
            if (!z) {
                c3238Lpq = null;
                if (mef == MEF.A03) {
                    if (!this.A0H || (function0 = this.A0B) == null) {
                        C2372Lav c2372Lav = this.A05;
                        if (c2372Lav != null && this.A0C != null) {
                            String str = c2372Lav.A01;
                            C1629L7w c1629L7wA03 = C1629L7w.A03(this, 149);
                            1Rt r0 = 2QR.A04(1Rt.A02, C6614NOl.A03(this, 161));
                            csz.A0q(str, 0);
                            gjq = new GJQ();
                            gjq.A01 = str;
                            gjq.A02 = c1629L7wA03;
                            gjq.A00 = r0;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    } else {
                        gjq = new GGL();
                        ((GGL) gjq).A00 = function0;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                }
                return Fv3.A0Y(new C3248Lq0(MEJ.Default, new NMU(4, c3238Lpq, mef, r2, c5112MhC, gjq, this)), 02y.A01(7HR.class, 1Y8.A0A("IMPLEMENTATION")), (02y[]) null);
            }
            c5112MhC = new C5112MhC(c5112MhC.A00, QJa.A00);
            FbUserSession fbUserSession = this.A03;
            20X r13 = 1Rt.A02;
            long jA0G = 2J6.A0G();
            1Rt r3 = 2H1.A0x(r13, (1S9) null, (1S9) null, (1S9) null, 1S9.A06(jA0G), 1S9.A06(2J6.A07()), 1S9.A06(jA0G), (1S9) null);
            csz.A0q(fbUserSession, 0);
            c3238Lpq = new C3238Lpq();
            c3238Lpq.A00 = fbUserSession;
            c3238Lpq.A01 = r3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            gjq = null;
            return Fv3.A0Y(new C3248Lq0(MEJ.Default, new NMU(4, c3238Lpq, mef, r2, c5112MhC, gjq, this)), 02y.A01(7HR.class, 1Y8.A0A("IMPLEMENTATION")), (02y[]) null);
        } catch (Throwable th) {
            r24.A07();
            throw th;
        }
    }
}
