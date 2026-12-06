package X;

import com.facebook.msys.mca.MailboxCallback;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KU6 implements MailboxCallback {
    public static final KU6 A00 = new KU6();

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (!001.A1V(obj)) {
            throw 001.A0X("Failed to remove participants using SDK");
        }
    }
}
