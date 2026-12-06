package X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LrF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3325LrF extends 1NX {
    public static final CallerContext A04 = CallerContext.A0A("CloseFriendsFeedCommentAttachment");
    public 1Rt A00;
    public C2428Lbp A01;
    public MigColorScheme A02;
    public Float A03;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r15) throws 0Up {
        Float fA0t;
        Float fValueOf;
        int i;
        int iIntValue;
        int iIntValue2;
        float fA02;
        csz.A0q(r15, 0);
        r15.A09(1671685415, 0);
        try {
            C2428Lbp c2428Lbp = this.A01;
            Fqo fqo = (Fqo) C1629L7w.A01(r15, this, new Object[]{c2428Lbp.A03, c2428Lbp.A04}, 36);
            r15.A07();
            1PS r5 = r15.A0D;
            float fA03 = r5.A0E.A03(12.0f);
            int iFZ9 = this.A02.FZ9(1gz.A07);
            r15.A09(1671685416, 0);
            2Qp r4 = (2Qp) 2Gp.A00(r15, new C6513NKn(fA03, iFZ9, 3), new Object[]{Float.valueOf(fA03), Integer.valueOf(iFZ9)});
            r15.A07();
            if (fqo == null) {
                return null;
            }
            Integer num = c2428Lbp.A02;
            Integer num2 = c2428Lbp.A00;
            Float f = this.A03;
            2Qp r0 = UUF.A00;
            if (num == null || num2 == null || (iIntValue = num.intValue()) <= 0 || (iIntValue2 = num2.intValue()) <= 0) {
                float fFloatValue = f != null ? f.floatValue() : 160.0f;
                fA0t = AbstractC1600L6t.A0t(1.0f, fFloatValue);
                fValueOf = Float.valueOf(fFloatValue);
            } else {
                if (f == null) {
                    float f2 = iIntValue;
                    float fMin = Math.min(f2, 160.0f);
                    fA0t = Float.valueOf(fMin);
                    fA02 = (fMin * iIntValue2) / f2;
                } else {
                    float f3 = iIntValue;
                    float f4 = iIntValue2;
                    float fMin2 = Math.min(1.0f, Math.min(160.0f / f3, f.floatValue() / f4));
                    float fA04 = Dhg.A02(f3, fMin2);
                    if (fA04 < 1.0f) {
                        fA04 = 1.0f;
                    }
                    fA0t = Float.valueOf(fA04);
                    fA02 = Dhg.A02(f4, fMin2);
                }
                if (fA02 < 1.0f) {
                    fA02 = 1.0f;
                }
                fValueOf = Float.valueOf(fA02);
            }
            float fFloatValue2 = fA0t.floatValue();
            float fFloatValue3 = fFloatValue2 / fValueOf.floatValue();
            int iIntValue3 = c2428Lbp.A01.intValue();
            if (iIntValue3 == 0) {
                i = 2132020798;
            } else if (iIntValue3 == 1) {
                i = 2132020803;
            } else {
                if (iIntValue3 != 2) {
                    throw 18k.A1A();
                }
                i = 2132020799;
            }
            1Rt r3 = 20Y.A0f(2Jv.A02(2Jv.A09(2Jv.A07(this.A00, 2ZT.A0I(r15, i)), "android.widget.ImageView")), true);
            ArrayList arrayListA0z = 001.A0z();
            8f2 r1 = Fv9.A0J(r4, fqo, r5);
            r1.A28(A04);
            r1.A0f(fFloatValue2);
            r1.A0X(100.0f);
            r1.A0O(fFloatValue3);
            r1.A23(fFloatValue3);
            r1.A0D();
            ANS.A1B(r1, arrayListA0z);
            return Fv5.A0d(r3, arrayListA0z, false);
        } catch (Throwable th) {
            r15.A07();
            throw th;
        }
    }
}
