package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KSw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0146KSw implements MailboxCallback {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public C0146KSw(Object obj, Object obj2, Object obj3, Object obj4, String str, int i, long j) {
        this.$t = i;
        this.A01 = obj3;
        this.A00 = j;
        this.A03 = obj2;
        this.A04 = obj4;
        this.A05 = str;
        this.A02 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        VFk c0199KUx;
        NotificationScope notificationScopeA0Z;
        String str;
        int i2;
        Object obj2;
        switch (this.$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                c0199KUx = new C0199KUx(this, this.A03, this.A04, this.A05, 0, this.A00);
                notificationScopeA0Z = null;
                str = "SendChatLevelInviteWithOneToOneMessage";
                i2 = 1;
                Nc9 nc9 = 30y.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, str, c0199KUx);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                i2 = 1;
                c0199KUx = new C0199KUx(this, this.A03, this.A04, this.A05, 1, this.A00);
                notificationScopeA0Z = null;
                str = "SendCommunityChannelDirectInvite";
                Nc9 nc10 = 30y.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, str, c0199KUx);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                c0199KUx = new C0199KUx(this, this.A03, this.A04, this.A05, 2, this.A00);
                notificationScopeA0Z = null;
                str = "SendCommunityLevelInviteWithOneToOneMessage";
                i2 = 1;
                Nc9 nc11 = 30y.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, str, c0199KUx);
                break;
            case 3:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                c0199KUx = new C0199KUx(this, this.A03, this.A04, this.A05, 4, this.A00);
                notificationScopeA0Z = null;
                str = "OptimisticSetThreadMagicWords";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, str, c0199KUx);
                break;
            case 4:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable != null && (obj2 = mailboxNullable.value) != null) {
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    long j = this.A00;
                    JH5 jh5 = (JH5) this.A03;
                    ThreadKey threadKey = (ThreadKey) this.A04;
                    String str2 = this.A05;
                    JGw jGw = (JGw) this.A02;
                    0K2 r2 = 1Nf.A00(fbUserSession).A5Z(18j.A00(895));
                    if (r2.isSampled()) {
                        r2.A9w("new_theme_color", String.valueOf(j));
                        r2.A9w("picker_type", "chat_colors_picker");
                        r2.A7o(jh5, "theme_type");
                        Fv6.A1A(r2, threadKey.A1G());
                        r2.A9w("thread_key", obj2.toString());
                        r2.A9w("picker_location", str2);
                        r2.A7o(jGw, "prompt_type");
                        r2.EAs();
                    }
                    break;
                }
                break;
            case 5:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                csz.A0q(mailboxNullable2, 0);
                6BW r3 = (6BW) mailboxNullable2.value;
                if (r3 != null && 18k.A04(r3) > 0) {
                    Object obj3 = this.A04;
                    String str3 = this.A05;
                    ThreadSummary threadSummary = (ThreadSummary) this.A03;
                    long j2 = this.A00;
                    Object obj4 = this.A01;
                    InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A02;
                    if (r3.resultSet.getInteger(0, 2) == 2) {
                        ((9Iu) 1DJ.A06(interfaceC6707NSb, 99784)).A05(Long.valueOf(j2), str3, 2).A9g(new NkD(threadSummary, obj3, obj4, interfaceC6707NSb, 4HW.A10(18k.A0S(threadSummary)), 2));
                    }
                    break;
                }
                break;
            default:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = HqA.A0Z(Tuw.A00, mailbox, this.A04);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                c0199KUx = new VFk(this, this.A03, this.A05, 3, this.A00);
                str = "IssuePollCreationForThreadTask";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, str, c0199KUx);
                break;
        }
    }
}
