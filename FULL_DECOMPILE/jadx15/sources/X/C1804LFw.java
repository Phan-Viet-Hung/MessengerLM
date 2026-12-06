package X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LFw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1804LFw extends eUa {
    public Context A00;

    public void A04(String str, 02y r12, Function0 function0, Function0 function1, Function1 function2) {
        csz.A0o(str);
        Context context = this.A00;
        MWO mwoA00 = null;
        if (context != null) {
            1PS r8 = new 1PS(context, (1uG) null, (1Pk) null);
            MXK mxk = MXK.A01;
            C1822LGo c1822LGoA0D = AbstractC5347Mmr.A0D(r8, str);
            if (r12 != null) {
                String str2 = (String) r12.first;
                Object obj = r12.second;
                LGD lgd = new LGD(r8);
                csz.A0n(str2);
                lgd.A0X(str2);
                lgd.A0W(str2);
                ((AbstractC1825LGr) lgd).A03 = new 2LP((1PS) null, (Function0) null, C6610NOh.A03(obj, 65));
                mwoA00 = MWO.A00(lgd);
            }
            c1822LGoA0D.A03 = mwoA00;
            MMk mMkA00 = AbstractC4862Mct.A00(CallerContext.A0A("FBAutofillToastLauncher"), mxk, c1822LGoA0D, null, new C5628Msy(function1, 0), r8, null);
            if (function2 != null) {
                function2.invoke(mMkA00);
            }
            if (function0 != null) {
                function0.invoke();
            }
            mMkA00.A01();
        }
    }
}
