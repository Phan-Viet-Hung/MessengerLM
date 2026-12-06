package X;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPZ implements InterfaceC0805Kpv {
    public WgL A00;
    public InterfaceC0805Kpv A01;

    @Override // X.InterfaceC0805Kpv
    public void onClick(View view) {
        csz.A0n(view);
        this.A00.dismiss();
        InterfaceC0805Kpv interfaceC0805Kpv = this.A01;
        if (interfaceC0805Kpv != null) {
            interfaceC0805Kpv.onClick(view);
        }
    }
}
