package X;

import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Luz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3556Luz extends 1NX {
    public static final CallerContext A09 = CallerContext.A0A("CloseFriendsFeedTextBackgroundPost");
    public static final 20V A0A = 20V.A07;
    public int A00;
    public C2480Lco A01;
    public C5228Mk7 A02;
    public C4681MZi A03;
    public MigColorScheme A04;
    public String A05;
    public List A06;
    public Function1 A07;
    public boolean A08;

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        if (r1 != 8) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Integer A03(java.lang.String r5) {
        /*
            r4 = 0
            if (r5 == 0) goto L2a
            java.lang.String r1 = X.4HW.A12(r5)
            if (r1 == 0) goto L2a
            java.lang.String r0 = "#"
            java.lang.String r2 = X.QJX.A0e(r0, r1)
            if (r2 == 0) goto L2a
            int r1 = r2.length()
            if (r1 == 0) goto L2a
            r0 = 16
            java.lang.Long r0 = X.Skh.A1T(r2, r0)
            if (r0 == 0) goto L2a
            long r2 = r0.longValue()
            r0 = 6
            if (r1 == r0) goto L2b
            r0 = 8
            if (r1 == r0) goto L31
        L2a:
            return r4
        L2b:
            r0 = 4278190080(0xff000000, double:2.113706745E-314)
            long r2 = r2 | r0
        L31:
            int r0 = (int) r2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C3556Luz.A03(java.lang.String):java.lang.Integer");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r21) throws 0Up {
        float f;
        csz.A0q(r21, 0);
        1PS r7 = r21.A0D;
        4MF r0 = 4MF.A01(r7);
        4MH r6 = 4MH.A08;
        float fA09 = r0.A09(r6, r7);
        r21.A09(-658803886, 0);
        try {
            C2480Lco c2480Lco = this.A01;
            GradientDrawable gradientDrawableA09 = Fv6.A09(r21, new C6552NMa(this, fA09, 4), new Object[]{c2480Lco, this.A04, Float.valueOf(fA09)});
            String str = c2480Lco.A03;
            Uri uriA04 = null;
            if (str != null) {
                try {
                    uriA04 = 09E.A04(str);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
            }
            int iA05 = 4HX.A05(A03(c2480Lco.A04));
            r21.A09(-658803885, 0);
            Function1 function1A02 = C6614NOl.A02(r21, this, 31);
            r21.A09(-658803884, 0);
            CharSequence charSequence = (CharSequence) 2Gp.A00(r21, new NMI(iA05, 8, function1A02, this), new Object[]{this.A05, this.A06, Integer.valueOf(iA05), function1A02, Boolean.valueOf(001.A1T(this.A07))});
            r21.A07();
            r21.A09(-658803883, 0);
            4Yc r15 = (4Yc) C1629L7w.A01(r21, this, new Object[]{this.A03}, 47);
            r21.A07();
            float f2 = this.A08 ? 48.0f : 24.0f;
            1PW r2 = r7.A0E;
            int iA03 = r2.A03(f2);
            2RE r9 = 3su.A00.G1K(2R4.A06(A0A));
            2RC r1 = r9.A02;
            if (r1 instanceof 2RC) {
                f = r1.A00;
            } else {
                if (!(r1 instanceof C1662L9d)) {
                    throw 18k.A1A();
                }
                f = ((C1662L9d) r1).A00 * r9.A00;
            }
            int iA04 = r2.A04(f);
            int i = ((int) (this.A00 / 1.3333334f)) - (iA03 * 2);
            if (i < 0) {
                i = 0;
            }
            int i2 = i / iA04;
            if (i2 < 1) {
                i2 = 1;
            } else if (i2 > 10) {
                i2 = 10;
            }
            1Rt r5 = 20Y.A0d(2QL.A07(ANS.A0P(Fv3.A0T(), 2J6.A0T()), 1.3333334f), true);
            AU4 au4 = AU3.A00;
            return new 2IM(AbstractC5183MiS.A00(Fv6.A0U(r5, AbstractC1602L6v.A0F(4MF.A01(r7), r6)), this.A02), (2JS) null, (2JR) null, new C6579NNc(gradientDrawableA09, uriA04, this, r15, charSequence, iA05, iA04, i2));
        } catch (Throwable th) {
            r21.A07();
            throw th;
        }
    }
}
