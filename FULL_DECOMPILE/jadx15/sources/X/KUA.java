package X;

import com.facebook.msys.mca.MailboxCallback;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KUA implements MailboxCallback {
    public static final KUA A00 = new KUA();

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (001.A1V(obj)) {
            return;
        }
        0sS.A0F("UnsendBannerCTAHandlerImplementation", "failed to send sender banner disable action");
    }
}
