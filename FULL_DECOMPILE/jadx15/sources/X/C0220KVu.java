package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: renamed from: X.KVu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0220KVu implements 13W {
    public String A00;

    public Intent G5H(Context context, Uri uri) {
        csz.A0q(uri, 0);
        Intent intentA05 = 001.A05("com.facebook.orca.notify.SECURE_VIEW");
        intentA05.setData(uri);
        intentA05.setFlags(67108864);
        intentA05.putExtra("prefer_chat_if_possible", false);
        intentA05.putExtra("trigger", 18j.A00(696));
        String str = this.A00;
        if (str != null) {
            intentA05.putExtra("thread_key_string", str);
        }
        return intentA05;
    }
}
