package X;

import android.graphics.Color;
import android.graphics.PointF;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LsY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3406LsY extends 1NX {
    public static final CallerContext A07 = CallerContext.A0A("MontageProfileComposeComponent");
    public int A00;
    public int A01;
    public FbUserSession A02;
    public 1Rt A03;
    public MigColorScheme A04;
    public Integer A05;
    public String A06;

    /* JADX WARN: Code duplicated, block: B:35:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:41:0x0121  */
    /* JADX WARN: Code duplicated, block: B:43:0x0125  */
    /* JADX WARN: Code duplicated, block: B:48:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:51:0x01e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:55:0x0204  */
    /* JADX WARN: Code duplicated, block: B:56:0x0209  */
    /* JADX WARN: Code duplicated, block: B:62:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public 1Jx render(2Gk r31) {
        int iBEe;
        8f0 r0;
        Integer num;
        float f;
        int iC41;
        Uri uriA04;
        float f2;
        csz.A0q(r31, 0);
        r31.A09(-1439975066, 0);
        try {
            2Vu r17 = 2Vk.A01(r31, L75.A04(22), 1OA.A00);
            r31.A07();
            r31.A09(-1439975065, 0);
            String str = this.A06;
            1Qc r4 = 1QY.A07("background");
            61W r1 = 2ae.A00;
            r4.A04(r1);
            if (str != null) {
                2mN r2 = 1QY.A07("preview_image");
                r2.A04(r1);
                Fv3.A1F(7Ic.A00, r2, 150);
                r4 = 1QY.A01(new 2mN[]{r2, r4});
            }
            2mc.A00(r31, r4);
            r31.A07();
            Integer num2 = this.A05;
            if (num2 == null) {
                num2 = 0Rv.A00;
            }
            20X r16 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            MigColorScheme migColorScheme = this.A04;
            2ZX r7 = 2ZX.A02;
            1Rt r3 = 2QL.A0E(2QL.A0U(r16, r7), 1S9.A06(9221401712017801216L));
            int iIntValue = num2.intValue();
            if (iIntValue != 1) {
                iBEe = iIntValue != 4 ? migColorScheme.BEe() : migColorScheme.B7M();
            } else {
                iBEe = -1;
            }
            arrayListA0z.add(new 2IP(20Y.A0G(r3, iBEe), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            r17.getValue();
            Uri uriA05 = null;
            if (str != null) {
                try {
                    uriA05 = 09E.A04(str);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
            }
            1PS r5 = r31.A0D;
            8f2 r14 = Fv4.A0D(uriA05, r5);
            CallerContext callerContext = A07;
            r14.A28(callerContext);
            r14.A0R(0.0f);
            r14.A0g(100.0f);
            r14.A25(new L8A(r17, 5));
            r14.A0T(100.0f);
            if (iIntValue != 1 && iIntValue != 4) {
                if (iIntValue != 3) {
                    f2 = iIntValue == 2 ? 90.0f : 75.0f;
                } else {
                    2Qr r6 = new 2Qr(2Qp.A0i);
                    C2345LaU c2345LaU = new C2345LaU();
                    c2345LaU.A03 = 70;
                    c2345LaU.A00 = 1.0f;
                    c2345LaU.A01 = 1.0f;
                    c2345LaU.A02 = 3;
                    c2345LaU.A04 = 0;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r6.A0R = c2345LaU;
                    ANS.A1A(r14, r6);
                }
                Fv7.A1I(r14, arrayListA0z);
                if (num2 == 0Rv.A0C) {
                    if (num2 == 0Rv.A00) {
                        L8F l8fA04 = L8E.A04(r5);
                        l8fA04.A24(new int[]{Color.argb(34, 0, 0, 0), 111, 239});
                        PointF pointF = new PointF(0.0f, 1.0f);
                        L8E l8e = l8fA04.A00;
                        l8e.A01 = pointF;
                        l8e.A00 = new PointF(0.0f, 0.0f);
                        l8fA04.A1k(r7);
                        l8fA04.A0K();
                        r0 = l8fA04.A22();
                    }
                    2IP r8 = new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    Fzm fzmA04 = Fzl.A04(r5);
                    fzmA04.A29(r8);
                    num = 0Rv.A0Y;
                    if (num2 == num) {
                        f = 0.0f;
                    } else {
                        f = this.A00;
                    }
                    fzmA04.A25(f);
                    if (num2 != 0Rv.A01 || num2 == num) {
                        iC41 = migColorScheme.C41();
                    } else {
                        iC41 = migColorScheme.DCs();
                    }
                    fzmA04.A00.A00 = iC41;
                    fzmA04.A27(migColorScheme.DCs());
                    fzmA04.A26(this.A01);
                    fzmA04.A24();
                    2Ii.A00(fzmA04, this.A03);
                    return fzmA04.A23();
                }
                uriA04 = null;
                if (str != null) {
                    try {
                        uriA04 = 09E.A04(str);
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                    }
                }
                8f2 r9 = 8f0.A05(r5);
                2Ii.A00(r9, 2QL.A08(2QL.A0U(r16, r7), Fv8.A0o()));
                r9.A24(uriA04);
                r9.A28(callerContext);
                r9.A0R(0.0f);
                r9.A0g(100.0f);
                r9.A25(new L8A(r17, 5));
                r9.A0T(50.0f);
                2Qr r10 = new 2Qr(2Qp.A0i);
                C2345LaU c2345LaU2 = new C2345LaU();
                c2345LaU2.A03 = 40;
                c2345LaU2.A00 = 3.0f;
                c2345LaU2.A01 = 0.7f;
                c2345LaU2.A02 = 3;
                c2345LaU2.A04 = 0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r10.A0R = c2345LaU2;
                ANS.A1A(r9, r10);
                r9.A0B();
                r0 = r9.A00;
                csz.A0a(r0);
                arrayListA0z.add(r0);
                2IP r11 = new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                Fzm fzmA05 = Fzl.A04(r5);
                fzmA05.A29(r11);
                num = 0Rv.A0Y;
                if (num2 == num) {
                    f = 0.0f;
                } else {
                    f = this.A00;
                }
                fzmA05.A25(f);
                if (num2 != 0Rv.A01) {
                    iC41 = migColorScheme.C41();
                } else {
                    iC41 = migColorScheme.C41();
                }
                fzmA05.A00.A00 = iC41;
                fzmA05.A27(migColorScheme.DCs());
                fzmA05.A26(this.A01);
                fzmA05.A24();
                2Ii.A00(fzmA05, this.A03);
                return fzmA05.A23();
            }
            r14.A0T(f2);
            Fv7.A1I(r14, arrayListA0z);
            if (num2 == 0Rv.A0C) {
                if (num2 == 0Rv.A00) {
                    L8F l8fA05 = L8E.A04(r5);
                    l8fA05.A24(new int[]{Color.argb(34, 0, 0, 0), 111, 239});
                    PointF pointF2 = new PointF(0.0f, 1.0f);
                    L8E l8e2 = l8fA05.A00;
                    l8e2.A01 = pointF2;
                    l8e2.A00 = new PointF(0.0f, 0.0f);
                    l8fA05.A1k(r7);
                    l8fA05.A0K();
                    r0 = l8fA05.A22();
                }
                2IP r12 = new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                Fzm fzmA06 = Fzl.A04(r5);
                fzmA06.A29(r12);
                num = 0Rv.A0Y;
                if (num2 == num) {
                    f = 0.0f;
                } else {
                    f = this.A00;
                }
                fzmA06.A25(f);
                if (num2 != 0Rv.A01) {
                    iC41 = migColorScheme.C41();
                } else {
                    iC41 = migColorScheme.C41();
                }
                fzmA06.A00.A00 = iC41;
                fzmA06.A27(migColorScheme.DCs());
                fzmA06.A26(this.A01);
                fzmA06.A24();
                2Ii.A00(fzmA06, this.A03);
                return fzmA06.A23();
            }
            uriA04 = null;
            if (str != null) {
                uriA04 = 09E.A04(str);
            }
            8f2 r13 = 8f0.A05(r5);
            2Ii.A00(r13, 2QL.A08(2QL.A0U(r16, r7), Fv8.A0o()));
            r13.A24(uriA04);
            r13.A28(callerContext);
            r13.A0R(0.0f);
            r13.A0g(100.0f);
            r13.A25(new L8A(r17, 5));
            r13.A0T(50.0f);
            2Qr r15 = new 2Qr(2Qp.A0i);
            C2345LaU c2345LaU3 = new C2345LaU();
            c2345LaU3.A03 = 40;
            c2345LaU3.A00 = 3.0f;
            c2345LaU3.A01 = 0.7f;
            c2345LaU3.A02 = 3;
            c2345LaU3.A04 = 0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r15.A0R = c2345LaU3;
            ANS.A1A(r13, r15);
            r13.A0B();
            r0 = r13.A00;
            csz.A0a(r0);
            arrayListA0z.add(r0);
            2IP r18 = new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            Fzm fzmA07 = Fzl.A04(r5);
            fzmA07.A29(r18);
            num = 0Rv.A0Y;
            if (num2 == num) {
                f = 0.0f;
            } else {
                f = this.A00;
            }
            fzmA07.A25(f);
            if (num2 != 0Rv.A01) {
                iC41 = migColorScheme.C41();
            } else {
                iC41 = migColorScheme.C41();
            }
            fzmA07.A00.A00 = iC41;
            fzmA07.A27(migColorScheme.DCs());
            fzmA07.A26(this.A01);
            fzmA07.A24();
            2Ii.A00(fzmA07, this.A03);
            return fzmA07.A23();
        } catch (Throwable th) {
            r31.A07();
            throw th;
        }
    }
}
