package X;

import android.content.Intent;
import android.view.View;
import com.facebook.messaging.messengerprefs.advancedcrypto.securityalerts.SecurityAlertsActivity;

/* JADX INFO: renamed from: X.KPl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0058KPl implements InterfaceC0805Kpv {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Intent A01;
    public final /* synthetic */ 19I A02;
    public final /* synthetic */ String A03;

    public C0058KPl(Intent intent, 19I r2, String str, int i) {
        this.A01 = intent;
        this.A00 = i;
        this.A03 = str;
        this.A02 = r2;
    }

    @Override // X.InterfaceC0805Kpv
    public final void onClick(View view) {
        csz.A0n(view);
        7Bt.A0g(this.A02).A0A(view.getContext(), this.A01);
        JyL.A00(SecurityAlertsActivity.A02, 18k.A0k(this.A00), this.A03, 7L);
    }
}
