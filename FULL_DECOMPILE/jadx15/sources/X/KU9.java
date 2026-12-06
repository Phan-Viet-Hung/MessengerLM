package X;

import com.facebook.msys.mca.MailboxCallback;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KU9 implements MailboxCallback {
    public static final KU9 A00 = new KU9();

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (001.A1V(obj)) {
            return;
        }
        0sS.A0F("UnsendBannerCTAHandlerImplementation", "failed to send receiver banner disable action");
    }
}
