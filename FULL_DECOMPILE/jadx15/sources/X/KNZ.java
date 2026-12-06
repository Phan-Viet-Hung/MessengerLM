package X;

import android.view.View;
import com.facebook.messaging.rtc.plugins.threadviewbutton.calloptions.implementation.CallOptionsButtonImplementation;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KNZ implements InterfaceC0748Koz {
    public final /* synthetic */ View A00;
    public final /* synthetic */ CallOptionsButtonImplementation A01;
    public final /* synthetic */ 78N A02;
    public final /* synthetic */ String A03;

    public KNZ(View view, CallOptionsButtonImplementation callOptionsButtonImplementation, 78N r3, String str) {
        this.A01 = callOptionsButtonImplementation;
        this.A00 = view;
        this.A03 = str;
        this.A02 = r3;
    }

    @Override // X.InterfaceC0748Koz
    public void EOd() {
        this.A01.A00(this.A00, this.A02, this.A03, false);
    }

    @Override // X.InterfaceC0748Koz
    public void FFG() {
        this.A01.A00(this.A00, this.A02, this.A03, true);
    }
}
