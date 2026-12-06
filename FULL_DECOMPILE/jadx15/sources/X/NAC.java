package X;

import androidx.fragment.app.FragmentActivity;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAC implements Runnable {
    public static final String __redex_internal_original_name = "RtcRedirectPluginSpec$launchEndCallSurveyBottomSheet$1";
    public final /* synthetic */ FragmentActivity A00;
    public final /* synthetic */ boolean A01;

    @NeverInline
    public NAC(FragmentActivity fragmentActivity, boolean z) {
        this.A00 = fragmentActivity;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentActivity fragmentActivity = this.A00;
        UPa.A00(fragmentActivity, 18k.A0N(fragmentActivity), (Function0) null, this.A01);
    }
}
