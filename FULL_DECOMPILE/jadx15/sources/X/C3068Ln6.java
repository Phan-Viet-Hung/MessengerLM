package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Ln6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3068Ln6 extends 1NX {
    public Context A00;
    public FbUserSession A01;
    public 19I A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;

    /* JADX WARN: Code duplicated, block: B:27:0x0095  */
    public 1Jx render(2Gk r15) {
        String strA06;
        csz.A0q(r15, 0);
        String str = this.A05;
        MWL mwlA00 = null;
        if (str.length() != 0) {
            String str2 = this.A04;
            if (str2.length() != 0) {
                19I r7 = 19h.A00(165364);
                1G5 r11 = 7Br.A1D();
                r11.element = "";
                1G5 r6 = 7Br.A1D();
                for (RcF rcF : this.A07) {
                    if (rcF.A04.equals(str) && rcF.A06.equals(str2)) {
                        r6.element = rcF;
                        long jA00 = rcF.A00();
                        int i = (int) ((jA00 >>> 48) & 63);
                        if (i == 0) {
                            strA06 = ((3mt) 19I.A0F(r7)).A06(jA00);
                            csz.A0a(strA06);
                        } else if (i == 1) {
                            strA06 = String.valueOf(((3mt) 19I.A0F(r7)).A08(jA00));
                        } else if (i == 2) {
                            strA06 = String.valueOf(((3mt) 19I.A0F(r7)).A04(jA00));
                        } else if (i == 3 || i != 4) {
                            strA06 = ((3mt) 19I.A0F(r7)).A06(jA00);
                            csz.A0a(strA06);
                        } else {
                            strA06 = String.valueOf(((3mt) 19I.A0F(r7)).A02(jA00));
                        }
                        r11.element = strA06;
                    }
                }
                r15.A09(449082953, 0);
                try {
                    C6557NMf c6557NMfA02 = C6557NMf.A02(r6, 62);
                    Object[] objArr = 1OA.A00;
                    2Vu r13 = ANR.A0U(r15, c6557NMfA02, objArr);
                    r15.A09(449082954, 0);
                    2Vu r10 = ANR.A0U(r15, C6569NMr.A03(r11, this, 12), objArr);
                    20X r9 = 1Rt.A02;
                    ArrayList arrayListA0z = 001.A0z();
                    1PS r3 = r15.A0D;
                    LGM lgmA0C = AbstractC5347Mmr.A0C(r3);
                    lgmA0C.A0Y(str2);
                    lgmA0C.A0X(AbstractC4860Mcr.A01(r15, this.A03, 0SF.A0b("Expected: ", this.A06)));
                    lgmA0C.A0Z(4HX.A1X(r10) ? null : !4HX.A1X(r13) ? "Unknown MC" : 002.A0N("Current: ", r11.element));
                    AbstractC5347Mmr.A0Q(4HX.A1X(r13) ? 4HX.A1X(r10) ? ady.A5i : ady.A78 : ady.A5d, lgmA0C, 4HX.A1X(r13) ? 4HX.A1X(r10) ? 1js.A1Q : 1js.A18 : 1js.A2i, r3);
                    if (4HX.A1X(r13) && !4HX.A1X(r10)) {
                        LGI lgiA0B = AbstractC5347Mmr.A0B(r3);
                        lgiA0B.A0a("Override");
                        lgiA0B.A07 = new 2LP((1PS) null, (Function0) null, L8U.A00(r6, r10, this, r7, 0));
                        mwlA00 = MWL.A00(lgiA0B);
                    }
                    ((AbstractC1830LGw) lgmA0C).A03 = mwlA00;
                    LH3.A09(AbstractC4559MUk.A00, lgmA0C, arrayListA0z);
                    return Fv5.A0d(r9, arrayListA0z, false);
                } catch (Throwable th) {
                    r15.A07();
                    throw th;
                }
            }
        }
        return null;
    }
}
