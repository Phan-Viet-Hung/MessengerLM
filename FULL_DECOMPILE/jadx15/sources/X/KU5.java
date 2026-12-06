package X;

import com.facebook.msys.mca.MailboxCallback;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KU5 implements MailboxCallback {
    public static final KU5 A00 = new KU5();

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (!001.A1V(obj)) {
            throw 001.A0X("Failed to add participants using SDK");
        }
    }
}
