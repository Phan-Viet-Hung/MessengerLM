package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: renamed from: X.KVt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0219KVt implements 13M {
    public boolean E8G(Context context, Uri uri) {
        csz.A0n(uri);
        csz.A0o(context);
        Bundle bundleA06 = 001.A06();
        bundleA06.putString("extra_mdotme_source", "messenger_link_handler");
        return new 12a(new 13V("android.intent.action.VIEW", 0, bundleA06)).E8G(context, uri);
    }
}
