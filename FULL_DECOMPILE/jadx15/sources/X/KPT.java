package X;

import com.facebook.messaging.integrity.frx.proactivewarning.model.ProactiveWarningInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.supportinclusion.plugins.proactivewarning.threadviewbanner.ProactiveWarningThreadViewBanner;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPT implements Hlt {
    public final /* synthetic */ ProactiveWarningInfo A00;
    public final /* synthetic */ ThreadSummary A01;
    public final /* synthetic */ ProactiveWarningThreadViewBanner A02;
    public final /* synthetic */ Function0 A03;

    public KPT(ProactiveWarningInfo proactiveWarningInfo, ThreadSummary threadSummary, ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner, Function0 function0) {
        this.A02 = proactiveWarningThreadViewBanner;
        this.A01 = threadSummary;
        this.A00 = proactiveWarningInfo;
        this.A03 = function0;
    }

    public final void onDismiss() {
        ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner = this.A02;
        proactiveWarningThreadViewBanner.A0D.A02(proactiveWarningThreadViewBanner.A06, this.A00, this.A01, proactiveWarningThreadViewBanner.A03, this.A03);
    }
}
