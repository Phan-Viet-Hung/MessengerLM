package X;

import com.facebook.msys.mca.MailboxCallback;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KU4 implements MailboxCallback {
    public static final KU4 A00 = new KU4();

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (001.A1V(obj)) {
            return;
        }
        0sS.A0E("QuicksnapNotificationController", "Quicksnap Notification Setting failed to update on server");
    }
}
