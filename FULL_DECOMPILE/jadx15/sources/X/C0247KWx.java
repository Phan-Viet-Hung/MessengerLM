package X;

import android.view.View;
import com.facebook.messaging.rtc.plugins.threadviewbutton.calloptions.implementation.CallOptionsButtonImplementation;

/* JADX INFO: renamed from: X.KWx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0247KWx implements 78N {
    public final /* synthetic */ CallOptionsButtonImplementation A00;
    public final /* synthetic */ 78N A01;
    public final /* synthetic */ boolean A02;

    public C0247KWx(CallOptionsButtonImplementation callOptionsButtonImplementation, 78N r2, boolean z) {
        this.A00 = callOptionsButtonImplementation;
        this.A01 = r2;
        this.A02 = z;
    }

    public void EQv(View view, String str, int i) {
        csz.A0o(view);
        CallOptionsButtonImplementation callOptionsButtonImplementation = this.A00;
        78N r0 = this.A01;
        new Jo4(view, callOptionsButtonImplementation.A01, new KNZ(view, callOptionsButtonImplementation, r0, str), 18m.A0H(), this.A02).A00.A01();
    }

    public /* synthetic */ void EQw() {
    }

    public /* synthetic */ void ERB(View view, String str, String str2, int i) {
        csz.A0f(view);
        EQv(view, str, i);
    }

    public void EnI(View view, int i) {
    }
}
