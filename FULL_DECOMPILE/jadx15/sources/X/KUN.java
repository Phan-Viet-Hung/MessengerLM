package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KUN implements MailboxCallback {
    public final int $t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;

    public KUN(30y r1, MailboxFutureImpl mailboxFutureImpl, int i, long j, long j2) {
        this.$t = i;
        this.A03 = mailboxFutureImpl;
        if (7 - i != 0) {
            this.A00 = j;
            this.A01 = j2;
        } else {
            this.A01 = j;
            this.A00 = j2;
        }
        this.A02 = r1;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i;
        boolean z;
        KVU kvu;
        NotificationScope notificationScope;
        String str;
        int i2 = this.$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
        switch (i2) {
            case 0:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, 1, (NotificationScope) null, "OptimisticAddThreadToMetaAiFolder", new KVU(this, 0, this.A00, this.A01));
                return;
            case TonePalette.NEUTRAL /* 1 */:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, 1, (NotificationScope) null, "OptimisticRemoveThreadFromMetaAiFolder", new KVU(this, 1, this.A00, this.A01));
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, 1, (NotificationScope) null, "UpdateBusinessCallingBlockState", new KVU(this, 2, this.A00, this.A01));
                return;
            case 3:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, Fv3.A0l((Object) null), 0, 0, (NotificationScope) null, "RecentMessageContacts", new KVU(this, 3, this.A01, this.A00));
                return;
            case 4:
                i = 0;
                z = false;
                kvu = new KVU(this, 4, this.A00, this.A01);
                notificationScope = null;
                str = "CancelAdminInvite";
                break;
            case 5:
                i = 0;
                z = false;
                kvu = new KVU(this, 5, this.A00, this.A01);
                notificationScope = null;
                str = "CancelAdmodInvite";
                break;
            case 6:
                i = 0;
                z = false;
                kvu = new KVU(this, 7, this.A00, this.A01);
                notificationScope = null;
                str = "IssueCommunityDirectInvitePresetFetch";
                break;
            case 7:
                i = 0;
                z = false;
                kvu = new KVU(this, 10, this.A01, this.A00);
                notificationScope = null;
                str = "LocalOptimisticDeleteCommunityChannelCategory";
                break;
            case 8:
                i = 0;
                z = false;
                kvu = new KVU(this, 11, this.A00, this.A01);
                notificationScope = null;
                str = "UpdateCommunityCoverPhoto";
                break;
            case 9:
                i = 0;
                z = false;
                kvu = new KVU(this, 12, this.A00, this.A01);
                notificationScope = null;
                str = "UpdateCommunityMuteSetting";
                break;
            case 10:
                MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
                KVU kvu2 = new KVU(this, 13, this.A00, this.A01);
                Nc9 nc9 = 30y.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0l, 0, 0, (NotificationScope) null, "GetCommunityContextualProfileByContactId", kvu2);
                return;
            case 11:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, Fv3.A0l((Object) null), 0, 0, (NotificationScope) null, "ParticipantBirthdays", new KVU(this, 18, this.A00, this.A01));
                return;
            case 12:
                MailboxNullable mailboxNullableA0l2 = Fv3.A0l((Object) null);
                KVU kvu3 = new KVU(this, 19, this.A01, this.A00);
                Nc9 nc10 = 95k.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0l2, 0, 0, (NotificationScope) null, "SHIMParticipantsGetExistingE2EEOneToOneThreadPk", kvu3);
                return;
            case 13:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, new b1Q(), 0, 0, (NotificationScope) null, "GetSocialCueLatestViewerMessageTimestamp", new bia(this.A01, 3, this.A00, this));
                return;
            default:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, Fv3.A0l((Object) null), 0, 1, (NotificationScope) null, "MsgrThreadSubsDispatchOptimisticAdd", new KVU(this, 23, this.A01, this.A00));
                return;
        }
        Nc9 nc11 = 30y.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, notificationScope, str, kvu);
    }

    public KUN(int i, long j, long j2, Object obj, Object obj2) {
        this.$t = i;
        this.A03 = obj2;
        this.A00 = j;
        this.A01 = j2;
        this.A02 = obj;
    }
}
