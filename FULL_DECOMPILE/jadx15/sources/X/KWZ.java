package X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KWZ implements 1L3 {
    public final AFL A00;
    public volatile String A04;
    public final AtomicBoolean A03 = 4HW.A1B(false);
    public final String A01 = 7iR.A02;
    public final String A02 = 7iR.A01;

    @NeverInline
    public KWZ(AFL afl) {
        this.A00 = afl;
        7iR.A02 = null;
        7iR.A01 = null;
    }

    public String DKz() {
        return "OpenRepliesDeeplinkOrcaEventHandler";
    }

    public void DtC(5JK r6, String str) {
        String str2;
        boolean zA1S = 18m.A1S(r6, str);
        if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
            ThreadKey threadKey = ((OnThreadOpened) r6).A01;
            if (threadKey.A1X()) {
                this.A04 = 18m.A0j(threadKey);
                return;
            }
            return;
        }
        if (!str.equals(4HV.A00(47))) {
            throw 18n.A0M(str);
        }
        String str3 = this.A01;
        if (str3 == null || (str2 = this.A04) == null || !this.A03.compareAndSet(false, zA1S) || !7iR.A00.compareAndSet(false, zA1S)) {
            return;
        }
        RunnableC0371Kbs runnableC0371Kbs = new RunnableC0371Kbs(this, str2, str3);
        if (18n.A1L()) {
            runnableC0371Kbs.run();
        } else {
            001.A07().post(runnableC0371Kbs);
        }
    }
}
