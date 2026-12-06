package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mz7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5999Mz7 implements 655 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public C5999Mz7(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.$t = i;
        this.A00 = obj;
        this.A03 = obj5;
        this.A01 = obj3;
        this.A04 = obj4;
        this.A05 = obj2;
        this.A02 = obj6;
    }

    public void Edf(Throwable th) {
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        String strBf8;
        C3069Ln7 c3069Ln7;
        NU3 nu3DTw;
        NU2 nu2Aw1;
        NU1 nu1AJK;
        NYO nyoCmT;
        NU4 nu4;
        NU3 nu3DTw2;
        NU2 nu2Aw2;
        NU1 nu1AJK2;
        NYO nyoCmT2;
        if (this.$t != 0) {
            ThreadKey threadKey = (ThreadKey) obj;
            if (threadKey != null) {
                Context context = (Context) this.A00;
                6Bf r8 = (6Bf) this.A03;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                String str = ((User) this.A04).A0b.displayName;
                View view = (View) this.A05;
                Function1 function1 = (Function1) this.A02;
                if (str != null) {
                    String strA0o = HqD.A0o(context.getResources(), str, 2132037576);
                    1xf r10 = new 1xf();
                    M39 m39 = new M39(fbUserSession, threadKey, r8, function1, r10);
                    C5248MkY c5248MkYA01 = C5248MkY.A01(view, strA0o, 0);
                    c5248MkYA01.A06(m39);
                    c5248MkYA01.A04(AbstractC4934Me4.A00(0Rv.A01));
                    c5248MkYA01.A05(AbstractC4934Me4.A00(0Rv.A0d));
                    Dhk.A0D(((XcF) c5248MkYA01.A02).A0C, 2131431807).setTextColor(AbstractC4934Me4.A00(0Rv.A0G));
                    c5248MkYA01.A02.A0D(new ViewOnClickListenerC5443Mpy(r10, 9), c5248MkYA01.A00.getString(2132037575));
                    W39 w39 = ((XcF) c5248MkYA01.A02).A0C;
                    csz.A0a(w39);
                    w39.setElevation(Float.MAX_VALUE);
                    W39 w310 = ((XcF) c5248MkYA01.A02).A0C;
                    csz.A0a(w310);
                    w310.setTranslationY(context.getResources().getDimension(2132410595));
                    c5248MkYA01.A03();
                    return;
                }
                return;
            }
            return;
        }
        5BA r7 = (5BA) obj;
        String strBKE = null;
        if (r7 == null || (nu4 = (NU4) r7.A03) == null || (nu3DTw2 = nu4.DTw()) == null || (nu2Aw2 = nu3DTw2.Aw1()) == null || (nu1AJK2 = nu2Aw2.AJK()) == null || (nyoCmT2 = nu1AJK2.CmT()) == null) {
            strBf8 = null;
            if (r7 != null) {
            }
            NOJ.A00((2Vu) this.A01, strBf8, 0);
            NOJ.A00((2Vu) this.A00, strBKE, 1);
            2Vu r1 = (2Vu) this.A03;
            c3069Ln7 = (C3069Ln7) this.A05;
            r1.A04(new NND(strBf8, strBKE, 1, c3069Ln7));
            if (csz.areEqual(strBf8, c3069Ln7.A04) || !csz.areEqual(strBKE, c3069Ln7.A07)) {
            }
            Fv3.A1X(this.A04);
            ((3ET) ((0V3) this.A02).getValue()).A0C(c3069Ln7.A05);
            return;
        }
        strBf8 = nyoCmT2.Bf8();
        NU4 nu5 = (NU4) r7.A03;
        if (nu5 != null && (nu3DTw = nu5.DTw()) != null && (nu2Aw1 = nu3DTw.Aw1()) != null && (nu1AJK = nu2Aw1.AJK()) != null && (nyoCmT = nu1AJK.CmT()) != null) {
            strBKE = nyoCmT.BKE();
        }
        NOJ.A00((2Vu) this.A01, strBf8, 0);
        NOJ.A00((2Vu) this.A00, strBKE, 1);
        2Vu r2 = (2Vu) this.A03;
        c3069Ln7 = (C3069Ln7) this.A05;
        r2.A04(new NND(strBf8, strBKE, 1, c3069Ln7));
        if (csz.areEqual(strBf8, c3069Ln7.A04)) {
        }
    }
}
