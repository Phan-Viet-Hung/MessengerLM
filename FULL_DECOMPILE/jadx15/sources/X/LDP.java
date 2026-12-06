package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummarySingletonRepository;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LDP extends ViewModel {
    public static final java.util.Map A0S = 18k.A13();
    public static final java.util.Map A0T = 18k.A13();
    public int A00;
    public long A01;
    public Application A02;
    public FbUserSession A03;
    public 0MK A04;
    public 0MK A05;
    public 0MK A06;
    public ThreadKey A07;
    public MMa A08;
    public MetaAiThreadSummarySingletonRepository A09;
    public String A0A;
    public Set A0B;
    public 0V3 A0C;
    public 0V3 A0D;
    public 0V3 A0E;
    public Function0 A0F;
    public Scg A0G;
    public Fuj A0H;
    public Yoq A0I;
    public Yoq A0J;
    public Yoq A0K;
    public Fuk A0L;
    public Fuk A0M;
    public Fuk A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;

    public static final void A00(LDP ldp) {
        5ru r0 = (5ru) 18k.A0q(ldp.A0D);
        r0.A00.A01(0Rv.A0N, (Long) null, (Long) null, ldp.A0A, (List) null, 4L, 22L);
    }

    public final void A01(String str) {
        csz.A0n(str);
        if (!this.A0R) {
            this.A08.A01(null);
            this.A0R = true;
        }
        if (this.A0B.add(str)) {
            this.A08.A01(str);
        }
    }

    public final boolean A02() {
        return ((5ra) this.A05.DRE()).A00() == 0Rv.A0C;
    }
}
