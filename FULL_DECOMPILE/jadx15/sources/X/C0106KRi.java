package X;

import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingTeeHandshakeHandler;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;

/* JADX INFO: renamed from: X.KRi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0106KRi implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ AdvancedSafeBrowsingTeeHandshakeHandler A02;

    public C0106KRi(AdvancedSafeBrowsingTeeHandshakeHandler advancedSafeBrowsingTeeHandshakeHandler, long j, long j2) {
        this.A00 = j;
        this.A01 = j2;
        this.A02 = advancedSafeBrowsingTeeHandshakeHandler;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Number number;
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        if (this.A00 - ((mailboxNullable == null || (number = (Number) mailboxNullable.value) == null) ? 0L : number.longValue()) > this.A01) {
            this.A02.A0F((String) null, (fum) null);
        }
    }
}
