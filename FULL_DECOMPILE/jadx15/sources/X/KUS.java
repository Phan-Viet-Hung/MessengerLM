package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import com.facebook.simplejni.NativeHolder;
import com.facebook.threadsubscriptions.mca.MailboxThreadSubscriptionsJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KUS implements MailboxCallback {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public KUS(MailboxFutureImpl mailboxFutureImpl, MailboxFutureImpl mailboxFutureImpl2, J6M j6m, String str, int i, long j) {
        this.$t = i;
        this.A03 = mailboxFutureImpl;
        this.A02 = mailboxFutureImpl2;
        this.A00 = j;
        this.A04 = str;
        this.A01 = j6m;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        NotificationScope notificationScopeA0Z;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        HvD hvD;
        String str;
        Object obj2;
        switch (this.$t) {
            case 0:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable == null || (obj2 = mailboxNullable.value) == null) {
                    return;
                }
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                String str2 = this.A04;
                JH5 jh5 = (JH5) this.A03;
                long j = this.A00;
                JGw jGw = (JGw) this.A02;
                0K2 r4 = 1Nf.A00(fbUserSession).A5Z(18j.A00(191));
                if (r4.isSampled()) {
                    r4.A9w("picker_location", str2);
                    r4.A9w("picker_type", "chat_colors_picker");
                    r4.A9w("thread_key", obj2.toString());
                    r4.A7o(jh5, "theme_type");
                    r4.A9w("new_theme_color", String.valueOf(j));
                    r4.A7o(jGw, "prompt_type");
                    r4.EAs();
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = HqA.A0Z(J6L.A00, mailbox, this.A03);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                hvD = new HvD(this, this.A04, 7, this.A00);
                str = "OptimisticallyRemovePinnedThread";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = HqA.A0Z(J6M.A00, mailbox, this.A03);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                hvD = new HvD(this, this.A04, 9, this.A00);
                str = "JoinPublicChatViaThreadID";
                break;
            case 3:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = HqA.A0Z(J6M.A00, mailbox, this.A03);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                hvD = new HvD(this, this.A04, 10, this.A00);
                str = "ShowBroadcastChannelInPersonalInbox";
                break;
            default:
                long j2 = this.A00;
                String str3 = this.A04;
                6Df r2 = (6Df) this.A03;
                Fv4.A1X(r2, (NativeHolder) MailboxThreadSubscriptionsJNI.dispatchOJOOO(2, j2, obj, str3, HqT.A01(this, r2, 122)), this.A02);
                return;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, notificationScopeA0Z, str, hvD);
    }

    public KUS(Object obj, Object obj2, Object obj3, String str, int i, long j) {
        this.$t = i;
        this.A01 = obj3;
        this.A04 = str;
        this.A03 = obj2;
        this.A00 = j;
        this.A02 = obj;
    }
}
