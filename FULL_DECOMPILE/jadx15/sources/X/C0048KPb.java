package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.KPb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0048KPb implements InterfaceC0805Kpv {
    public Context A00;
    public Uri A01;
    public FbUserSession A02;
    public 9F4 A03;

    @Override // X.InterfaceC0805Kpv
    public void onClick(View view) {
        this.A03.A0I(this.A00, this.A01, this.A02, "MessengerThreadSettingsCommerceInfoRows.getRows");
    }
}
