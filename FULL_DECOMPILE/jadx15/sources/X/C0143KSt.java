package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.simplejni.NativeHolder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.KSt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0143KSt implements MailboxCallback {
    public final int $t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public C0143KSt(int i, long j, long j2, Object obj, Object obj2, Object obj3, Object obj4) {
        this.$t = i;
        this.A05 = obj2;
        this.A00 = j;
        this.A01 = j2;
        this.A03 = obj3;
        this.A04 = obj4;
        this.A02 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        NotificationScope notificationScopeA0Z;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        RUm rUm;
        S6X kvr;
        String str;
        int i2;
        switch (this.$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A05;
                rUm = new RUm();
                i = 0;
                kvr = new S6X(0, this.A01, this.A00, this, this.A03, this.A04);
                notificationScopeA0Z = null;
                str = "CallBackReminderTwoWaySuppression";
                i2 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, rUm, i, i2, notificationScopeA0Z, str, kvr);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = HqA.A0Z(30y.A00, mailbox, this.A04);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                rUm = false;
                kvr = new KVR(0, this.A00, this.A01, this, this.A05);
                str = "RejectSinglePendingMemberRequest";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, rUm, i, i2, notificationScopeA0Z, str, kvr);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                long j = this.A01;
                long j2 = this.A00;
                Object obj2 = this.A04;
                6Df r2 = (6Df) this.A05;
                Fv4.A1X(r2, (NativeHolder) MailboxCommunityJNI.dispatchOJJOOO(14, j, j2, obj, obj2, HqT.A01(this, r2, 15)), this.A03);
                break;
            case 3:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = HqA.A0Z(30y.A00, mailbox, this.A04);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                rUm = false;
                kvr = new KVR(2, this.A00, this.A01, this, this.A05);
                str = "AcceptSinglePendingMemberRequest";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, rUm, i, i2, notificationScopeA0Z, str, kvr);
                break;
            default:
                990 r6 = (990) obj;
                int i3 = r6.A00;
                K4q k4q = (K4q) this.A05;
                if (i3 != 0) {
                    K4q.A02(k4q, (CommunityMessagingInviteLinkData) this.A03, (Function0) this.A04);
                } else {
                    long j3 = this.A01;
                    long j4 = this.A00;
                    CommunityMessagingInviteLinkData communityMessagingInviteLinkData = (CommunityMessagingInviteLinkData) this.A03;
                    String str2 = communityMessagingInviteLinkData.A0G;
                    Long lA0Z = str2 != null ? 18l.A0Z(str2) : null;
                    Function1 function1 = k4q.A0D;
                    Kl2 kl2 = new Kl2(k4q, communityMessagingInviteLinkData, r6, (Function0) this.A02, j4, j3);
                    csz.A0g(function1);
                    K5I k5i = (K5I) 19I.A0F(k4q.A04);
                    k5i.A00 = 19I.A01(k5i.A03);
                    30y r20 = (30y) 1DJ.A06(k4q.A03, 65579);
                    r20.A0D(new HuL(3, kl2, lA0Z, r20, k4q, function1), j3, j4);
                }
                break;
        }
    }
}
