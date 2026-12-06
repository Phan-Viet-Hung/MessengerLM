package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lkg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2918Lkg extends 1NX {
    public Context A00;
    public FbUserSession A01;
    public iN0 A02;
    public 19I A03;
    public Integer A04;

    public 1Jx render(2Gk r11) {
        ady adyVar;
        1js r0;
        MWL mwlA00;
        csz.A0q(r11, 0);
        195.A02(114858);
        String strA00 = 000.A00(35);
        String str = this.A02.A02;
        boolean z = true;
        if (str != null && str.length() != 0 && new 5bf().A00(str, strA00) > 0) {
            z = false;
        }
        20X r6 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        1PS r7 = r11.A0D;
        LGM lgmA0C = AbstractC5347Mmr.A0C(r7);
        lgmA0C.A0Y("Mobile App");
        CallerContext callerContext = AbstractC4556MUh.A00;
        LH3.A09(callerContext, lgmA0C, arrayListA0z);
        LGM lgmA0C2 = AbstractC5347Mmr.A0C(r7);
        lgmA0C2.A0X(StringFormatUtil.formatStrLocaleSafe("Current: %s", strA00));
        if (str == null || str.length() == 0) {
            str = "None";
        }
        lgmA0C2.A0Z(StringFormatUtil.formatStrLocaleSafe("Minimum: %s", str));
        if (z) {
            adyVar = ady.A5i;
            r0 = 1js.A1Q;
        } else {
            adyVar = ady.A78;
            r0 = 1js.A18;
        }
        AbstractC5347Mmr.A0Q(adyVar, lgmA0C2, r0, r7);
        if (z) {
            mwlA00 = null;
        } else {
            LGI lgiA0B = AbstractC5347Mmr.A0B(r7);
            lgiA0B.A0a("Update");
            lgiA0B.A07 = ANR.A0T(C6616NOn.A02(r11, this, 14));
            mwlA00 = MWL.A00(lgiA0B);
        }
        ((AbstractC1830LGw) lgmA0C2).A03 = mwlA00;
        LH3.A09(callerContext, lgmA0C2, arrayListA0z);
        return Fv5.A0d(r6, arrayListA0z, false);
    }
}
