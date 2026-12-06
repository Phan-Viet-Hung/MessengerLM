package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LoK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3144LoK extends 1NX {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public FbUserSession A04;
    public C4335MLg A05;
    public MigColorScheme A06;
    public String A07;
    public String A08;
    public Function1 A09;
    public boolean A0A;
    public boolean A0B;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r15) throws 0Up {
        02y r0;
        float f;
        float fA00;
        int i;
        csz.A0q(r15, 0);
        int i2 = 0;
        r15.A09(-1561777124, 0);
        try {
            String str = this.A07;
            C4335MLg c4335MLg = this.A05;
            2Vu r5 = ANR.A0U(r15, L75.A04(15), new Object[]{str, c4335MLg != null ? c4335MLg.A00 : null});
            r15.A09(-1561777123, 0);
            Function0 function0A11 = Fv3.A11(r15, C1629L7w.A03(r5, 92));
            if (c4335MLg != null) {
                int iA07 = 7Br.A07(c4335MLg.A00, 0);
                if (iA07 == 0) {
                    i = 0;
                } else if (iA07 == 1 || iA07 == 2 || iA07 == 3) {
                    i = 1;
                } else {
                    if (iA07 != 4) {
                        throw 18k.A1A();
                    }
                    i = 2;
                }
                int iA04 = (2 - i) - Fv7.A04(r5);
                if (iA04 >= 0) {
                    i2 = iA04;
                }
            }
            if (this.A0B) {
                int i3 = this.A03;
                int i4 = this.A01;
                int i5 = this.A00;
                int i6 = this.A02 + i2;
                if (i6 > 3) {
                    i6 = 3;
                }
                if (this.A0A) {
                    float[] fArr = AbstractC5014MfN.A01;
                    int i7 = i6 - 1;
                    if (i7 < 0) {
                        i7 = 0;
                    } else {
                        if (i7 >= 3) {
                            fA00 = 18r.A00(fArr);
                        }
                        f = (fA00 * i3) / 286.0f;
                    }
                    fA00 = fArr[i7];
                    f = (fA00 * i3) / 286.0f;
                } else {
                    f = 0.0f;
                }
                float f2 = ((i5 + i4) + f) / 2.0f;
                Float fValueOf = Float.valueOf(f2);
                float f3 = i4 - f2;
                if (f3 < 0.0f) {
                    f3 = 0.0f;
                }
                r0 = 02y.A00(fValueOf, Float.valueOf(f3));
            } else {
                r0 = 02y.A00(Float.valueOf(this.A01), ANR.A0i());
            }
            return new 2IM(2QL.A04(2H1.A0a(Fv7.A0X(1Rt.A02, this.A03), Fv7.A0w(18k.A02(r0.first)), Fv7.A0w(18k.A02(r0.second)))), (2JS) null, (2JR) null, new C6606NOd(6, AbstractC1601L6u.A10(this.A09, i2), c4335MLg, this, c4335MLg != null ? ((RXb) 4HW.A0u(this.A04, 1, 165643)).A03.getValue() : null, function0A11));
        } catch (Throwable th) {
            r15.A07();
            throw th;
        }
    }
}
