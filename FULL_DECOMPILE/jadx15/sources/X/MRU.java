package X;

import android.net.Uri;
import com.facebook.ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.composer.gallery.event.SendRemoteMediaEvent;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MRU {
    public static final void A00(5Hh r3, String str) {
        Uri uriA04 = null;
        try {
            uriA04 = 09E.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        if (uriA04 != null) {
            Comparator comparator = MediaResource.A1K;
            AOU aou = new AOU();
            aou.A0H = uriA04;
            aou.A0R = 8Ie.A0F;
            r3.Amc(new SendRemoteMediaEvent(new MediaResource(aou)));
        }
    }
}
