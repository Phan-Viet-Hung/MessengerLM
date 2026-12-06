package X;

import com.facebook.msys.mca.MailboxCallback;

/* JADX INFO: renamed from: X.KTu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0170KTu implements MailboxCallback {
    public static final C0170KTu A00 = new C0170KTu();

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        boolean zA1V = 001.A1V(obj);
        String strA00 = 7Bq.A00(319);
        if (zA1V) {
            return;
        }
        0sS.A0E(strA00, "Background Account Notification Setting update failed");
    }
}
