package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lt4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3438Lt4 extends 1NX {
    public static final 60O A09;
    public static final 60O A0A;
    public static final 5jK A0B;
    public static final 5jK A0C;
    public static final fu1 A0D;
    public static final fu1 A0E;
    public 1Jx A00;
    public 1Jx A01;
    public 1Rt A02;
    public String A03;
    public String A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public boolean A08;

    static {
        long jA00 = 1MO.A00(280);
        C5013MfM c5013MfM = Yh4.A00;
        Yh4 yh4 = C5013MfM.A03;
        Xz7 xz7 = new Xz7(yh4, jA00, 0L);
        A0D = xz7;
        Xz7 xz8 = new Xz7(yh4, 1MO.A00(200), 0L);
        A0E = xz8;
        A09 = 4xw.A01(xz7).A00(4xw.A02(xz7, C6608NOf.A01(145)));
        A0B = 4xw.A05(xz8).A00(4xw.A06(xz8, C6608NOf.A01(146)));
        A0A = 4xw.A01(xz7).A00(4xw.A02(xz7, C6608NOf.A01(147)));
        A0C = 4xw.A05(xz8).A00(4xw.A06(xz8, C6608NOf.A01(148)));
    }

    public 1Jx render(2Gk r14) {
        csz.A0q(r14, 0);
        r14.A09(-245999746, 0);
        try {
            1Ng r3 = r14.A05(this.A04);
            try {
                r14.A08(-245999753);
                try {
                    L75 l75A04 = L75.A04(98);
                    Object[] objArr = 1OA.A00;
                    2Vu r12 = 2Vk.A01(r14, l75A04, objArr);
                    r14.A07();
                    r14.A08(-245999752);
                    2Vu r2 = 2Vk.A01(r14, L75.A04(99), objArr);
                    r14.A07();
                    r14.A08(-245999751);
                    Function1 function1A01 = 2Vi.A01(r14, C6616NOn.A02(r12, this, 95));
                    r14.A07();
                    r14.A08(-245999750);
                    Function1 function1A02 = 2Vi.A01(r14, L8W.A03(r2, 62));
                    r14.A07();
                    r14.A08(-245999749);
                    Function1 function1A03 = 2Vi.A01(r14, L8W.A03(r2, 61));
                    r14.A07();
                    r14.A08(-245999748);
                    2Vw.A00(r14, C6571NMt.A02(r14, r12, r2, 49), new Object[]{r2.getValue(), r12.getValue()});
                    r14.A07();
                    r14.A08(-245999747);
                    try {
                        C6569NMr.A04(r14, r2, this, new Object[]{r2.getValue()}, 164);
                        r14.A07();
                        2IM r0 = new 2IM(1Rt.A02, (2JS) null, (2JR) null, new C6606NOd(10, function1A03, function1A02, this, function1A01, r12));
                        r14.A0A(r3, true);
                        return r0;
                    } finally {
                        r14.A07();
                    }
                } catch (Throwable th) {
                    r14.A07();
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    r14.A0A(r3, false);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            r14.A07();
            throw th4;
        }
    }
}
