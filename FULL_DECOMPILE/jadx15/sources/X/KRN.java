package X;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRN implements HnX {
    public final /* synthetic */ InterfaceC0805Kpv A00;
    public final /* synthetic */ Function0 A01;

    public KRN(InterfaceC0805Kpv interfaceC0805Kpv, Function0 function0) {
        this.A00 = interfaceC0805Kpv;
        this.A01 = function0;
    }

    public void EZm(View view) {
        this.A01.invoke();
    }

    public void ExP(View view) {
        if (view != null) {
            this.A00.onClick(view);
        }
    }

    public void F3z(View view) {
    }
}
