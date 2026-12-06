package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messagerequestssdk.mca.MailboxMessageRequestsSDKJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSR implements MailboxCallback {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public KSR(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.$t = i;
        this.A03 = obj3;
        this.A00 = obj;
        this.A04 = str;
        this.A01 = obj4;
        this.A02 = obj2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        switch (this.$t) {
            case 0:
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                Pid pid = new Pid(this, this.A01, this.A03, this.A04, 1);
                Nc9 nc9 = 30y.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, (NotificationScope) null, "QueryChatTemplatesFromCommunityCategory", pid);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                Mailbox mailbox = (Mailbox) obj;
                Nc9 nc10 = J6J.A00;
                MailboxMessageRequestsSDKJNI.dispatchVOOOOOO(0, mailbox, this.A03, this.A04, (Object) null, Hrn.A00((MailboxFutureImpl) this.A01, mailbox.getSessionedNotificationCenterCallbackManager(), this, 18k.A0v(nc10, 0), 11), HqA.A0Z(nc10, mailbox, this.A02));
                break;
            default:
                990 r4 = (990) obj;
                int i = r4.A00;
                if (i != 0) {
                    ((3Bl) this.A01).set(new J1D(i == 1 ? 18n.A0W(":", r4.A02, 18m.A0m(r4.A01)) : "Fetch info failed", (String) null, (String) null, (Integer) null));
                } else {
                    ((J6I) ANS.A0j(this.A02)).A01(HqT.A01(this.A00, this.A01, 59), this.A04);
                }
                break;
        }
    }
}
