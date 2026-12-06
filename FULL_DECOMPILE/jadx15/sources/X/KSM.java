package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.messagefrankingevidence.mca.MailboxMessageFrankingEvidenceJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.polls.mca.MailboxPollsJNI;
import com.facebook.simplejni.NativeHolder;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSM implements MailboxCallback {
    public final int $t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public KSM(int i, long j, long j2, Object obj, Object obj2, Object obj3) {
        this.$t = i;
        this.A01 = j;
        this.A00 = j2;
        this.A04 = obj;
        this.A03 = obj3;
        this.A02 = obj2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        6Df r2;
        Object objDispatchOJJOO;
        long j;
        long j2;
        int i;
        HqT hqTA01;
        Mailbox mailbox;
        NotificationScope notificationScopeA0Z;
        MailboxFutureImpl mailboxFutureImpl;
        int i2;
        Boolean boolA0l;
        MailboxFeature.DbConnectionResolutionCallback kvu;
        String str;
        int i3;
        switch (this.$t) {
            case 0:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = HqA.A0Z(30y.A00, mailbox, this.A04);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i2 = 0;
                boolA0l = false;
                kvu = new KVU(this, 8, this.A00, this.A01);
                str = "IssueCreateGroupParticipationRequest";
                i3 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, boolA0l, i2, i3, notificationScopeA0Z, str, kvu);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i2 = 0;
                boolA0l = false;
                i3 = 1;
                kvu = new KVR(1, this.A00, this.A01, this, this.A03);
                notificationScopeA0Z = null;
                str = "RemoveCommunityMember";
                Nc9 nc9 = 30y.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, boolA0l, i2, i3, notificationScopeA0Z, str, kvu);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                j = this.A01;
                j2 = this.A00;
                r2 = (6Df) this.A04;
                hqTA01 = HqT.A01(this, r2, 14);
                i = 12;
                objDispatchOJJOO = MailboxCommunityJNI.dispatchOJJOO(i, j, j2, obj, hqTA01);
                Fv4.A1X(r2, (NativeHolder) objDispatchOJJOO, this.A03);
                break;
            case 3:
                j = this.A01;
                j2 = this.A00;
                r2 = (6Df) this.A04;
                i = 16;
                hqTA01 = HqT.A01(this, r2, 16);
                objDispatchOJJOO = MailboxCommunityJNI.dispatchOJJOO(i, j, j2, obj, hqTA01);
                Fv4.A1X(r2, (NativeHolder) objDispatchOJJOO, this.A03);
                break;
            case 4:
                Mailbox mailbox2 = (Mailbox) obj;
                String strA0v = 18k.A0v(J6F.A00, 0);
                1wx sessionedNotificationCenterCallbackManager = mailbox2.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                NotificationScope notificationScopeA03 = sessionedNotificationCenterCallbackManager.A03(new Hqh(this, mailboxFutureImpl2, strA0v, 27), strA0v, 1);
                mailboxFutureImpl2.setNotification(strA0v, notificationScopeA03);
                MailboxMessageFrankingEvidenceJNI.dispatchVJJOOO(1, this.A01, this.A00, mailbox2, this.A04, notificationScopeA03);
                break;
            case 5:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = HqA.A0Z(J6L.A00, mailbox, this.A04);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i2 = 0;
                boolA0l = false;
                kvu = new KVU(this, 17, this.A01, this.A00);
                str = "OptimisticPinThreadForCommunityUser";
                i3 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, boolA0l, i2, i3, notificationScopeA0Z, str, kvu);
                break;
            case 6:
                long j3 = this.A01;
                long j4 = this.A00;
                r2 = (6Df) this.A04;
                objDispatchOJJOO = MailboxPollsJNI.dispatchOJJOO(0, j3, j4, obj, new VFK(this, r2, 40));
                Fv4.A1X(r2, (NativeHolder) objDispatchOJJOO, this.A03);
                break;
            case 7:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i2 = 0;
                boolA0l = false;
                kvu = new KVR(this, (List) this.A03, 3, this.A01, this.A00);
                notificationScopeA0Z = null;
                str = "DeleteSharedAlbumContributions";
                i3 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, boolA0l, i2, i3, notificationScopeA0Z, str, kvu);
                break;
            case 8:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                notificationScopeA0Z = null;
                boolA0l = Fv3.A0l((Object) null);
                kvu = new KVR(4, this.A00, this.A01, this, this.A03);
                str = "OptimisticAddToSharedAlbum";
                i2 = 0;
                i3 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, boolA0l, i2, i3, notificationScopeA0Z, str, kvu);
                break;
            case 9:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                notificationScopeA0Z = null;
                boolA0l = Fv3.A0l((Object) null);
                kvu = new KVR(this, (List) this.A03, 5, this.A00, this.A01);
                str = "SHIMVerifyHybridThreadExists";
                i2 = 0;
                i3 = 1;
                Nc9 nc10 = 95k.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, boolA0l, i2, i3, notificationScopeA0Z, str, kvu);
                break;
            case 10:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = HqA.A0Z(J6H.A00, mailbox, this.A04);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i2 = 0;
                boolA0l = false;
                kvu = new KVU(this, 20, this.A01, this.A00);
                str = "BanUserFromThread";
                i3 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, boolA0l, i2, i3, notificationScopeA0Z, str, kvu);
                break;
            default:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = HqA.A0Z(J6H.A00, mailbox, this.A04);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i2 = 0;
                boolA0l = false;
                kvu = new KVU(this, 21, this.A01, this.A00);
                str = "UnbanUserFromThread";
                i3 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, boolA0l, i2, i3, notificationScopeA0Z, str, kvu);
                break;
        }
    }
}
