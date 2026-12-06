package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Ln7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3069Ln7 extends 1NX {
    public Context A00;
    public FbUserSession A01;
    public 19I A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public 1Jx render(2Gk r24) {
        csz.A0q(r24, 0);
        String str = this.A06;
        MWL mwlA00 = null;
        if (str.length() != 0) {
            String str2 = this.A04;
            if (str2.length() != 0) {
                r24.A09(1309494215, 0);
                try {
                    C6566NMo c6566NMoA07 = C6566NMo.A07(61);
                    Object[] objArr = 1OA.A00;
                    2Vu r13 = Fv5.A0I(r24, c6566NMoA07, objArr);
                    r24.A09(1309494216, 0);
                    2Vu r11 = C6566NMo.A04(r24, objArr, 60);
                    r24.A09(1309494217, 0);
                    2Vu r15 = 2Vk.A01(r24, C6566NMo.A07(62), objArr);
                    r24.A07();
                    r24.A09(1309494218, 0);
                    2Vu r14 = C6566NMo.A03(r24, objArr, 63);
                    0UG r5 = 0Uz.A01(C6557NMf.A02(this, 63));
                    C5999Mz7 c5999Mz7 = new C5999Mz7(0, r11, this, r13, r14, r15, r5);
                    r24.A09(1309494219, 0);
                    2Vw.A00(r24, C6571NMt.A02(r5, c5999Mz7, this, 3), new Object[]{001.A0V()});
                    20X r7 = Fv3.A0R(r24);
                    ArrayList arrayListA0z = 001.A0z();
                    1PS r8 = r24.A0D;
                    LGM lgmA0C = AbstractC5347Mmr.A0C(r8);
                    lgmA0C.A0Y(str);
                    String str3 = this.A03;
                    String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Expected\n- %s: %s", str2, this.A07);
                    csz.A0a(strLocaleSafe);
                    lgmA0C.A0X(AbstractC4860Mcr.A01(r24, str3, strLocaleSafe));
                    lgmA0C.A0Z(4HX.A1X(r15) ? null : StringFormatUtil.formatStrLocaleSafe("Current\n- %s: %s", r13.getValue(), r11.getValue()));
                    AbstractC5347Mmr.A0Q(4HX.A1X(r15) ? ady.A5i : ady.A78, lgmA0C, 4HX.A1X(r15) ? 1js.A1Q : 1js.A18, r8);
                    if (!4HX.A1X(r15)) {
                        LGI lgiA0B = AbstractC5347Mmr.A0B(r8);
                        lgiA0B.A0a(4HX.A1X(r14) ? "Overriding" : "Override");
                        lgiA0B.A0B = !4HX.A1X(r14);
                        lgiA0B.A07 = new 2LP((1PS) null, (Function0) null, new NNX(2, r11, r13, r24, this, r15, r14));
                        mwlA00 = MWL.A00(lgiA0B);
                    }
                    ((AbstractC1830LGw) lgmA0C).A03 = mwlA00;
                    LH3.A09(AbstractC4560MUl.A00, lgmA0C, arrayListA0z);
                    return Fv5.A0d(r7, arrayListA0z, false);
                } catch (Throwable th) {
                    r24.A07();
                    throw th;
                }
            }
        }
        return null;
    }
}
