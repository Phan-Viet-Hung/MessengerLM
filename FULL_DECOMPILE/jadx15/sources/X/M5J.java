package X;

import android.graphics.Bitmap;
import android.util.LruCache;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M5J extends ComponentCallbacks2C5363Mn9 {
    public M5J() {
        this.A00 = new LruCache(5);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Bitmap A00(String str) {
        csz.A0n(str);
        Bitmap bitmap = (Bitmap) this.A00.get(str);
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                return bitmap;
            }
            this.A00.remove(str);
        }
        return null;
    }
}
