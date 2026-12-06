package X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NBp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6340NBp implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverToastUtils$showCustomUpdateSentToast$ctaAction$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ Function0 A03;
    public final /* synthetic */ boolean A04;

    public RunnableC6340NBp(FbUserSession fbUserSession, String str, String str2, Function0 function0, boolean z) {
        this.A00 = fbUserSession;
        this.A01 = str;
        this.A02 = str2;
        this.A04 = z;
        this.A03 = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC5252Mke.A03(this.A00, "custom_update_sent_toast_cta_click", this.A01, this.A02, this.A04);
        this.A03.invoke();
    }
}
