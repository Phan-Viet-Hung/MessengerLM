package X;

import android.net.Uri;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZa {
    public 02y A00;

    public final boolean A00(String str) {
        Uri uri;
        String str2;
        Uri uri2;
        02y r1 = this.A00;
        if (!csz.areEqual((r1 == null || (str2 = (String) r1.second) == null || (uri2 = Uri.parse(str2)) == null) ? null : uri2.getPath(), (str == null || (uri = Uri.parse(str)) == null) ? null : uri.getPath())) {
            return false;
        }
        02y r2 = this.A00;
        Number number = r2 != null ? (Number) r2.first : null;
        return number != null && 002.A08() - number.longValue() < 900;
    }
}
