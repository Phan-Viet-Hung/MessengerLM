package X;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBD implements Runnable {
    public static final String __redex_internal_original_name = "MsgrQuicksnapUnicardViewContainer$loadImageInternal$1$onFinalImageSet$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Drawable A01;
    public final /* synthetic */ Qx9 A02;

    public NBD(Drawable drawable, Qx9 qx9, int i) {
        this.A00 = i;
        this.A02 = qx9;
        this.A01 = drawable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.A00;
        Qx9 qx9 = this.A02;
        int i2 = Qx9.A0u;
        if (i == qx9.A05) {
            Qx9.A0C(this.A01, qx9);
        }
    }
}
