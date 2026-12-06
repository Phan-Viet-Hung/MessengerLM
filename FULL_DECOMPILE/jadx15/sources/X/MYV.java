package X;

import android.net.Uri;
import com.facebook.ui.media.attachments.model.MediaResource;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MYV {
    public C4665MYn A00;
    public Integer A01;
    public Function0 A02;
    public boolean A03;

    public static final boolean A00(MediaResource mediaResource) {
        String host;
        String str = mediaResource.A0x;
        String strA00 = 18j.A00(839);
        if (str != null && str.equalsIgnoreCase(strA00)) {
            Uri uri = mediaResource.A0H;
            if (Dhi.A1N(uri) && (host = uri.getHost()) != null && host.length() != 0) {
                return true;
            }
        }
        return false;
    }
}
