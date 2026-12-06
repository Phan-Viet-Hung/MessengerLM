package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: X.KWc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0226KWc implements 1L3 {
    public LiveData A00;
    public Observer A01;
    public 5Jf A02;
    public final Context A03;
    public final LifecycleOwner A04;
    public final FbUserSession A05;
    public final 19I A06;
    public final 19I A07 = 19H.A00(247144);
    public final 19I A08;
    public final ThreadKey A09;
    public final 5Os A0A;

    public C0226KWc(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, ThreadKey threadKey, 5Os r6) {
        this.A05 = fbUserSession;
        this.A03 = context;
        this.A09 = threadKey;
        this.A0A = r6;
        this.A04 = lifecycleOwner;
        this.A06 = 1DJ.A01(fbUserSession, 115345);
        this.A08 = 1EB.A00(context, 49334);
    }

    private final void A00() {
        5Jf r0 = this.A02;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        this.A02 = null;
        0MK r1 = this.A06.A00;
        ((K10) r1.get()).A02();
        ((K10) r1.get()).A07 = null;
        LiveData liveData = this.A00;
        Observer observer = this.A01;
        if (liveData != null && observer != null) {
            liveData.removeObserver(observer);
        }
        this.A00 = null;
        this.A01 = null;
    }

    public String DKz() {
        return "OpaliteEventHandler";
    }

    public void DtC(5JK r4, String str) {
        csz.A0n(r4);
        csz.A0o(str);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
            if (!str.equals(18j.A00(54))) {
                throw 18n.A0M(str);
            }
            A00();
            return;
        }
        A00();
        ((K10) 19I.A0F(this.A06)).A07 = HqA.A0z(this, 65);
        FbUserSession fbUserSession = this.A05;
        LiveData liveDataApj = ((Q6D) 1DJ.A06(fbUserSession, 65627)).Apj(fbUserSession, ((OnThreadOpened) r4).A01);
        Hqa hqaA00 = Hqa.A00(this, 119);
        this.A00 = liveDataApj;
        this.A01 = hqaA00;
        liveDataApj.observe(this.A04, hqaA00);
    }
}
