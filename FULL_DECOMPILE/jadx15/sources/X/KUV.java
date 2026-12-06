package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KUV implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;

    public KUV(30y r1, MailboxFutureImpl mailboxFutureImpl, int i, int i2, long j) {
        this.$t = i2;
        this.A03 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = j;
        this.A02 = r1;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        Hqu hqu;
        NotificationScope notificationScope;
        String str;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.$t) {
            case 0:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A03, Fv3.A0l((Object) null), 0, 0, (NotificationScope) null, "AIBotProfile", new Hqu(this, this.A00, 0, this.A01));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                hqu = new Hqu(this, this.A00, 2, this.A01);
                notificationScope = null;
                str = "UpdateCommunityNotificationSetting";
                i2 = 1;
                Nc9 nc9 = 30y.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, hqu);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                hqu = new Hqu(this, this.A00, 3, this.A01);
                notificationScope = null;
                str = "UpdateCommunityPrivacyType";
                i2 = 1;
                Nc9 nc10 = 30y.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, hqu);
                break;
            case 3:
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
                Hqu hqu2 = new Hqu(this, this.A00, 5, this.A01);
                Nc9 nc11 = 30y.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, mailboxNullableA0l, 0, 0, (NotificationScope) null, "GetCommunityMember", hqu2);
                break;
            case 4:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                hqu = new Hqu(this, this.A00, 6, this.A01);
                notificationScope = null;
                str = "CqlUpdateCommunityFolderInviteStatus";
                i2 = 1;
                Nc9 nc12 = 30y.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, hqu);
                break;
            case 5:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                hqu = new Hqu(this, this.A00, 7, this.A01);
                notificationScope = null;
                str = "AcceptOrDeclineAdminInvite";
                i2 = 1;
                Nc9 nc13 = 30y.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, hqu);
                break;
            case 6:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                hqu = new Hqu(this, this.A00, 8, this.A01);
                notificationScope = null;
                str = "CqlUpdateCommunityJoinRequestStatus";
                i2 = 1;
                Nc9 nc14 = J6I.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, hqu);
                break;
            case 7:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                hqu = new Hqu(this, this.A00, 9, this.A01);
                notificationScope = null;
                str = "OptimisticallyUpdateContactFriendshipStatus";
                i2 = 1;
                Nc9 nc15 = J6J.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, hqu);
                break;
            case 8:
                int i3 = this.A00;
                4VB.A06(i3);
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A03;
                MailboxNullable mailboxNullableA0l2 = Fv3.A0l((Object) null);
                Hqu hqu3 = new Hqu(this, i3, 11, this.A01);
                Nc9 nc16 = 269.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl3, mailboxNullableA0l2, 0, 0, (NotificationScope) null, "MdcoreE2eeThreadReadWatermark", hqu3);
                break;
            case 9:
                MailboxFutureImpl mailboxFutureImpl4 = (MailboxFutureImpl) this.A03;
                MailboxNullable mailboxNullableA0l3 = Fv3.A0l((Object) null);
                Hqu hqu4 = new Hqu(this, this.A00, 12, this.A01);
                Nc9 nc17 = J6M.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl4, mailboxNullableA0l3, 0, 0, (NotificationScope) null, "PublicChatsMembersList", hqu4);
                break;
            case 10:
                MailboxFutureImpl mailboxFutureImpl5 = (MailboxFutureImpl) this.A03;
                MailboxNullable mailboxNullableA0l4 = Fv3.A0l((Object) null);
                Hqu hqu5 = new Hqu(this, this.A00, 13, this.A01);
                Nc9 nc18 = J6M.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl5, mailboxNullableA0l4, 0, 0, (NotificationScope) null, "PublicChatsMembersListRange", hqu5);
                break;
            case 11:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                hqu = new Hqu(this, this.A00, 14, this.A01);
                notificationScope = null;
                str = "OptimisticChangeThreadGroupNotificationSettings";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, hqu);
                break;
            case 12:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                hqu = new Hqu(this, this.A00, 15, this.A01);
                notificationScope = null;
                str = "RSUpdateContactReachabilityStatusType";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, hqu);
                break;
            case 13:
                int i4 = this.A00;
                String strA0v = 18k.A0v(HqA.A0X(i4), 12);
                1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl6 = (MailboxFutureImpl) this.A03;
                MailboxSDKJNI.dispatchVJOO(114, this.A01, mailbox, 1wx.A00(mailboxFutureImpl6, Hrj.A00(mailboxFutureImpl6, this, strA0v, i4, 15), sessionedNotificationCenterCallbackManager, strA0v));
                break;
            case 14:
                int i5 = this.A00;
                4VB.A06(i5);
                MailboxFutureImpl mailboxFutureImpl7 = (MailboxFutureImpl) this.A03;
                MailboxNullable mailboxNullableA0l5 = Fv3.A0l((Object) null);
                Hqu hqu6 = new Hqu(this, i5, 17, this.A01);
                Nc9 nc19 = 9Iu.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl7, mailboxNullableA0l5, 0, 0, (NotificationScope) null, "GetClientThreadPkForResultId", hqu6);
                break;
            case 15:
                int i6 = this.A00;
                4VB.A06(i6);
                MailboxFutureImpl mailboxFutureImpl8 = (MailboxFutureImpl) this.A03;
                MailboxNullable mailboxNullableA0l6 = Fv3.A0l((Object) null);
                Hqu hqu7 = new Hqu(this, i6, 18, this.A01);
                Nc9 nc20 = 9Iu.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl8, mailboxNullableA0l6, 0, 0, (NotificationScope) null, "GetClientThreadPkForResultIdWithPriority", hqu7);
                break;
            case 16:
                int i7 = this.A00;
                4VB.A06(i7);
                MailboxFutureImpl mailboxFutureImpl9 = (MailboxFutureImpl) this.A03;
                MailboxNullable mailboxNullableA0l7 = Fv3.A0l((Object) null);
                Hqu hqu8 = new Hqu(this, i7, 22, this.A01);
                Nc9 nc21 = 26A.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl9, mailboxNullableA0l7, 0, 0, (NotificationScope) null, "TamClientThreadName", hqu8);
                break;
            case 17:
                int i8 = this.A00;
                4VB.A06(i8);
                MailboxFutureImpl mailboxFutureImpl10 = (MailboxFutureImpl) this.A03;
                MailboxNullable mailboxNullableA0l8 = Fv3.A0l((Object) null);
                Hqu hqu9 = new Hqu(this, i8, 24, this.A01);
                Nc9 nc22 = 26A.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl10, mailboxNullableA0l8, 0, 1, (NotificationScope) null, "TamClientMessageDelete", hqu9);
                break;
            case 18:
                int i9 = this.A00;
                4VB.A06(i9);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                hqu = new Hqu(this, i9, 29, this.A01);
                notificationScope = null;
                str = "TamClientThreadMuteIndefinitely";
                i2 = 1;
                Nc9 nc23 = 26A.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, hqu);
                break;
            case 19:
                int i10 = this.A00;
                4VB.A06(i10);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                hqu = new Hqu(this, i10, 30, this.A01);
                notificationScope = null;
                str = "TamClientThreadUnmute";
                i2 = 1;
                Nc9 nc24 = 26A.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, hqu);
                break;
            case 20:
                int i11 = this.A00;
                4VB.A06(i11);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                hqu = new Hqu(this, i11, 31, this.A01);
                notificationScope = null;
                str = "TamClientThreadBannerRecordImpression";
                i2 = 1;
                Nc9 nc25 = 26A.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, hqu);
                break;
            default:
                int i12 = this.A00;
                4VB.A06(i12);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                hqu = new Hqu(this, i12, 36, this.A01);
                notificationScope = null;
                str = "TamClientThreadSessionNavigateThreadDetails";
                i2 = 1;
                Nc9 nc26 = 26A.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, hqu);
                break;
        }
    }

    public KUV(37V r1, 9Iu r2, int i, int i2, long j) {
        this.$t = i2;
        this.A00 = i;
        this.A03 = r1;
        this.A01 = j;
        this.A02 = r2;
    }

    @NeverInline
    public KUV(37V r1, 26A r2, int i, int i2, long j) {
        this.$t = i2;
        this.A00 = i;
        this.A03 = r1;
        this.A01 = j;
        this.A02 = r2;
    }

    public KUV(int i, int i2, long j, Object obj, Object obj2) {
        this.$t = i2;
        this.A03 = obj2;
        this.A00 = i;
        this.A01 = j;
        this.A02 = obj;
    }
}
