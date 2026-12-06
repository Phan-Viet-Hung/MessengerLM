package X;

import android.content.Intent;
import android.net.Uri;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M0N extends C1709LAz {
    public String A00;

    @Override // X.C1709LAz, android.text.style.ClickableSpan
    public void onClick(View view) {
        csz.A0n(view);
        super.onClick(view);
        0e7.A0A(view.getContext(), new Intent(Fv2.A00(4), Uri.parse(0SF.A0b("tel:", this.A00))));
    }
}
