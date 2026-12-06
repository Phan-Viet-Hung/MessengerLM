package X;

import com.facebook.msys.mca.MailboxCallback;

/* JADX INFO: renamed from: X.KTn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0163KTn implements MailboxCallback {
    public static final C0163KTn A00 = new C0163KTn();

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (001.A1V(obj)) {
            return;
        }
        0sS.A0E("AdminActionsMsysApi", "Bulk delete not successfully submitted");
    }
}
