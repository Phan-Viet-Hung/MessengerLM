package X;

import android.content.Context;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KWP implements InterfaceC0710KoN {
    public final InterfaceC0808Kpy A00;
    public final Jzf A01;
    public final String A02;

    public KWP(InterfaceC0808Kpy interfaceC0808Kpy, Jzf jzf, String str) {
        this.A01 = jzf;
        this.A02 = str;
        this.A00 = interfaceC0808Kpy;
    }

    public static void A00(InterfaceC0808Kpy interfaceC0808Kpy, Jzf jzf, K1M k1m, String str) {
        k1m.A02(new KWP(interfaceC0808Kpy, jzf, str));
    }

    public IsJ A01(Iqh iqh) {
        K5F k5f;
        ThreadThemeInfo threadThemeInfoA00;
        csz.A0q(iqh, 0);
        CompositeThreadThemeInfo compositeThreadThemeInfo = iqh.A09.A01;
        long j = (compositeThreadThemeInfo == null || (threadThemeInfoA00 = compositeThreadThemeInfo.A00()) == null) ? -1L : threadThemeInfoA00.A0S;
        String str = this.A02;
        Jzf jzf = this.A01;
        Context context = jzf.A00;
        ThreadKey threadKey = jzf.A0C.A01;
        0YG r1 = jzf.A02;
        User user = iqh.A04;
        Ca6 ca6 = Ca6.A02;
        Capabilities capabilities = iqh.A07;
        ThreadSummary threadSummary = iqh.A00;
        1nH r14 = iqh.A08;
        InterfaceC0751Kp2 interfaceC0751Kp2 = jzf.A06;
        InterfaceC0808Kpy interfaceC0808Kpy = this.A00;
        InterfaceC0753Kp4 interfaceC0753Kp4 = jzf.A09;
        FbUserSessionImpl fbUserSessionImpl = jzf.A03;
        Object[] objArr = {context, threadKey, r1, user, ca6, capabilities, threadSummary, r14, interfaceC0751Kp2, interfaceC0808Kpy, interfaceC0753Kp4, fbUserSessionImpl.A00, fbUserSessionImpl, jzf.A07, Long.valueOf(j), compositeThreadThemeInfo, jzf.A01};
        String strA00 = 18j.A00(1930);
        csz.A0o(str);
        Jfr jfr = (Jfr) 1c4.A00(strA00, str, objArr);
        JLD jld = new JLD();
        jld.A00 = jfr;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        String[] strArrCLw = jfr.A00.CLw();
        ArrayList arrayListA0w = ANS.A0w(strArrCLw);
        for (String str2 : strArrCLw) {
            IpN ipNDZo = jld.A00.A00.DZo(str2);
            if (ipNDZo != null) {
                3zC r10 = ipNDZo.A03;
                if (!(r10 instanceof 3zC)) {
                    throw 001.A0N();
                }
                k5f = new K5F();
                k5f.A04(new KAX(jld, ipNDZo, this, str2, 4));
                K5F.A01(r10.A00, k5f);
                K5F.A02(ipNDZo.A02, k5f);
                k5f.A00 = ipNDZo.A00;
                k5f.A01 = ipNDZo.A01;
                k5f.A08 = ipNDZo.A07;
                k5f.A06 = ipNDZo.A05;
                k5f.A0A = false;
            } else {
                Jtv jtvAul = jld.A00.A00.Aul(str2);
                if (jtvAul != null) {
                    k5f = new K5F();
                    k5f.A06 = jtvAul.A06;
                    k5f.A03 = jtvAul.A03;
                    k5f.A00 = jtvAul.A00;
                    k5f.A02 = jtvAul.A02;
                    k5f.A09 = jtvAul.A09;
                    k5f.A0A = jtvAul.A0A;
                    k5f.A04 = jtvAul.A04;
                    k5f.A07 = jtvAul.A07;
                    k5f.A0B = jtvAul.A0B;
                    k5f.A01 = jtvAul.A01;
                    k5f.A08 = jtvAul.A08;
                    k5f.A05 = jtvAul.A05;
                    k5f.A03 = KAv.A00(jtvAul, this, 56);
                }
            }
            arrayListA0w.add(new Jtv(k5f));
        }
        if (arrayListA0w.isEmpty()) {
            return null;
        }
        IsJ isJ = new IsJ();
        isJ.A01 = arrayListA0w;
        isJ.A00 = "ActionButtons";
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return isJ;
    }

    @Override // X.InterfaceC0710KoN
    public /* bridge */ /* synthetic */ Object A6e(Object obj, Object obj2) {
        return A01((Iqh) obj);
    }
}
