package X;

import android.content.Context;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;

/* JADX INFO: renamed from: X.Kbv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0374Kbv implements Runnable {
    public static final String __redex_internal_original_name = "SharedAlbumAdditionCallToActionHandlerImpl$handleCTAClicked$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ 0YG A01;
    public final /* synthetic */ SharedAlbumArgs A02;

    public RunnableC0374Kbv(Context context, 0YG r2, SharedAlbumArgs sharedAlbumArgs) {
        this.A00 = context;
        this.A02 = sharedAlbumArgs;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        URJ.A00(this.A01, this.A02, false, false);
    }
}
