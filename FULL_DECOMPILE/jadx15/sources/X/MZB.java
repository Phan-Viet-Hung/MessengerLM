package X;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZB {
    public final void A00(Context context, String str) {
        String path;
        csz.A0o(str);
        Uri uri = Uri.parse(str);
        if (!"file".equals(uri.getScheme()) || (path = uri.getPath()) == null) {
            return;
        }
        File file = new File(path);
        try {
            if (csz.areEqual(file.getCanonicalFile().getParentFile(), new File(context.getFilesDir(), "status_audio").getCanonicalFile())) {
                file.delete();
                C5066MgM.A00.A00(str);
            }
        } catch (IOException unused) {
        }
    }
}
