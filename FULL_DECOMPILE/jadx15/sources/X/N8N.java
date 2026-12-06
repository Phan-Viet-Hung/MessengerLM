package X;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N8N implements Runnable {
    public static final String __redex_internal_original_name = "M4aSubscribedToastUtil$maybeShow$1";
    public final /* synthetic */ Context A00;

    public N8N(Context context) {
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.A00;
        1PS r8 = new 1PS(context, (1uG) null, (1Pk) null);
        C1822LGo c1822LGo = new C1822LGo(r8);
        String strA0M = AbstractC5347Mmr.A0M(c1822LGo, 2132027306);
        if (strA0M != null) {
            LI4 li4 = c1822LGo.A04;
            li4.A02 = strA0M;
            li4.A03 = true;
            c1822LGo.A04 = li4;
        }
        C1845LHy c1845LHy = new C1845LHy(r8);
        c1845LHy.A00 = EnumC4114MCj.A02;
        c1845LHy.A0X(ady.A81);
        c1822LGo.A02 = C5210Mjm.A01(c1845LHy);
        LGD lgd = new LGD(r8);
        String strA0M2 = AbstractC5347Mmr.A0M(lgd, 2132027305);
        if (strA0M2 == null) {
            ((AbstractC5347Mmr) lgd).A00 = true;
            strA0M2 = null;
        }
        lgd.A05 = strA0M2;
        lgd.A0I(2132027305);
        AbstractC5347Mmr.A0Y(lgd, c1822LGo, new 2LP((1PS) null, (Function0) null, new FzH(context, 154)));
        AbstractC4862Mct.A00(AbstractC4968Mec.A00, MXK.A01, c1822LGo, null, null, r8, null).A01();
    }
}
