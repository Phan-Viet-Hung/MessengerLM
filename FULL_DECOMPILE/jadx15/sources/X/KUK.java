package X;

import android.os.Handler;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aiagent.plugins.core.threadsettings.videoavatar.HatchVideoAvatarThreadSettingsSecondaryDataImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.plugins.threadlist.invites.threaditemcta.BroadcastChannelInviteThreadItemCTA;
import com.facebook.messaging.publicchats.plugins.threadview.threadpreviewhintcard.PublicChannelsThreadPreviewHintCardImplementation;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KUK implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    public KUK(int i, int i2, Object obj, Object obj2) {
        this.$t = i2;
        this.A02 = obj2;
        this.A00 = i;
        this.A01 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a0  */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        HqY hqY;
        NotificationScope notificationScope;
        String str;
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        try {
            switch (this.$t) {
                case 0:
                    mailbox = (Mailbox) obj;
                    mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                    i = 0;
                    z = false;
                    hqY = new HqY(this, this.A00, 0);
                    notificationScope = null;
                    str = "SecureMessageUpdatePeerDeviceChangeAdminMessageIsConfirmedForPeerDevice";
                    i2 = 1;
                    Nc9 nc9 = 1nq.A00;
                    MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, hqY);
                case TonePalette.NEUTRAL /* 1 */:
                    mailbox = (Mailbox) obj;
                    mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                    i = 0;
                    z = false;
                    hqY = new HqY(this, this.A00, 2);
                    notificationScope = null;
                    str = "UpdateColorFilterSettings";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, Fv3.A0l((Object) null), 0, 0, (NotificationScope) null, "TrendingCommunities", new HqY(this, this.A00, 3));
                    return;
                case 3:
                    5Vl r5 = 5Vl.A00((J6s) ((MailboxNullable) obj).value);
                    HatchVideoAvatarThreadSettingsSecondaryDataImplementation hatchVideoAvatarThreadSettingsSecondaryDataImplementation = (HatchVideoAvatarThreadSettingsSecondaryDataImplementation) this.A02;
                    Object obj2 = hatchVideoAvatarThreadSettingsSecondaryDataImplementation.A07;
                    int i3 = this.A00;
                    Object obj3 = this.A01;
                    synchronized (obj2) {
                        if (hatchVideoAvatarThreadSettingsSecondaryDataImplementation.A08 && i3 == hatchVideoAvatarThreadSettingsSecondaryDataImplementation.A00 && hatchVideoAvatarThreadSettingsSecondaryDataImplementation.A02 == obj3) {
                            hatchVideoAvatarThreadSettingsSecondaryDataImplementation.A04 = r5;
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (z4) {
                        HatchVideoAvatarThreadSettingsSecondaryDataImplementation.A00(hatchVideoAvatarThreadSettingsSecondaryDataImplementation);
                        return;
                    }
                    return;
                case 4:
                    MailboxNullable mailboxNullable = (MailboxNullable) obj;
                    gPv gpv = (gPv) this.A02;
                    Object obj4 = this.A01;
                    int i4 = this.A00;
                    synchronized (gpv.A06) {
                        if (!gpv.A02 && i4 == gpv.A00) {
                            z3 = gpv.A01 == obj4;
                        }
                    }
                    if (z3) {
                        gpv.A0E(5Vl.A00((J6s) mailboxNullable.value));
                        return;
                    }
                    return;
                case 5:
                    J3s j3s = (J3s) this.A02;
                    ((Handler) 19I.A0F(j3s.A04)).post(new KcR((ThreadKey) this.A01, j3s, (Boolean) obj, this.A00));
                    return;
                case 6:
                    int i5 = ((990) obj).A00;
                    7Yi r2 = (7Yi) this.A01;
                    int i6 = this.A00;
                    if (i5 == 0) {
                        r2.A04(i6);
                        Bx2 bx2 = Bx2.A00;
                        BroadcastChannelInviteThreadItemCTA broadcastChannelInviteThreadItemCTA = (BroadcastChannelInviteThreadItemCTA) this.A02;
                        bx2.A0V(broadcastChannelInviteThreadItemCTA.A02, "messenger_inbox:thread_list", (String) null, (String) null, broadcastChannelInviteThreadItemCTA.A06.A03.A0e.A04);
                        return;
                    }
                    r2.A05(i6, (Throwable) null);
                    Bx2 bx3 = Bx2.A00;
                    BroadcastChannelInviteThreadItemCTA broadcastChannelInviteThreadItemCTA2 = (BroadcastChannelInviteThreadItemCTA) this.A02;
                    bx3.A0H(broadcastChannelInviteThreadItemCTA2.A02, broadcastChannelInviteThreadItemCTA2.A06.A03.A0e.A04);
                    return;
                case 7:
                    990 r6 = (990) obj;
                    PublicChannelsThreadPreviewHintCardImplementation publicChannelsThreadPreviewHintCardImplementation = (PublicChannelsThreadPreviewHintCardImplementation) this.A02;
                    Bpk bpkA00 = PublicChannelsThreadPreviewHintCardImplementation.A00(publicChannelsThreadPreviewHintCardImplementation);
                    FbUserSession fbUserSession = publicChannelsThreadPreviewHintCardImplementation.A02;
                    ThreadSummary threadSummary = publicChannelsThreadPreviewHintCardImplementation.A0A;
                    ThreadKey threadKeyA0S = 18k.A0S(threadSummary);
                    bpkA00.A0D(threadKeyA0S, css.A00(374));
                    7ih r0 = publicChannelsThreadPreviewHintCardImplementation.A0E;
                    if (r0 != null) {
                        r0.A00.A00 = false;
                    }
                    if (r6.A00 != 0) {
                        ((7Yi) this.A01).A05(this.A00, (Throwable) null);
                        PublicChannelsThreadPreviewHintCardImplementation.A00(publicChannelsThreadPreviewHintCardImplementation).A03();
                        Bpk bpkA01 = PublicChannelsThreadPreviewHintCardImplementation.A00(publicChannelsThreadPreviewHintCardImplementation);
                        String strA0N = r6.A02;
                        if (strA0N == null) {
                            strA0N = 002.A0N(css.A00(484), r6.A01);
                        }
                        bpkA01.A0J(false, strA0N);
                        PublicChannelsThreadPreviewHintCardImplementation.A05(publicChannelsThreadPreviewHintCardImplementation);
                        return;
                    }
                    PublicChannelsThreadPreviewHintCardImplementation.A00(publicChannelsThreadPreviewHintCardImplementation).A06();
                    ((7Yi) this.A01).A04(this.A00);
                    if (2mY.A08(threadSummary)) {
                        Bx2.A00.A0V(fbUserSession, PublicChannelsThreadPreviewHintCardImplementation.A02(publicChannelsThreadPreviewHintCardImplementation), publicChannelsThreadPreviewHintCardImplementation.A0B.loggingValue, (String) null, threadKeyA0S.A04);
                    }
                    19I.A0G(publicChannelsThreadPreviewHintCardImplementation.A09).execute(new KZX(publicChannelsThreadPreviewHintCardImplementation));
                    Bpk bpkA02 = PublicChannelsThreadPreviewHintCardImplementation.A00(publicChannelsThreadPreviewHintCardImplementation);
                    csz.A0a(threadKeyA0S);
                    bpkA02.A0D(threadKeyA0S, css.A00(473));
                    PublicChannelsThreadPreviewHintCardImplementation.A00(publicChannelsThreadPreviewHintCardImplementation).A0J(true, (String) null);
                    PublicChannelsThreadPreviewHintCardImplementation.A04(publicChannelsThreadPreviewHintCardImplementation);
                    PublicChannelsThreadPreviewHintCardImplementation.A03(threadKeyA0S, publicChannelsThreadPreviewHintCardImplementation);
                    return;
                case 8:
                    Tv3 tv3 = (Tv3) obj;
                    K5x k5x = (K5x) this.A01;
                    int i7 = this.A00;
                    if (!K5x.A06(k5x, i7)) {
                        tv3.G1t();
                        return;
                    } else {
                        k5x.A04 = tv3;
                        tv3.addResultCallback(hMd.A00((hMd) this.A02), new C0107KRj(k5x, i7, 7));
                        return;
                    }
                case 9:
                    Mailbox mailbox2 = (Mailbox) obj;
                    HtQ htQ = (HtQ) this.A02;
                    boolean z5 = false;
                    if (HtQ.A04(htQ, htQ.A0G)) {
                        int i8 = this.A00;
                        60H r3 = (60H) this.A01;
                        synchronized (htQ) {
                            if (HtQ.A03(htQ, i8)) {
                                z2 = htQ.A02 == r3;
                            }
                        }
                        if (z2) {
                            mailbox2.addStoredProcedureChangedListener(r3);
                            if (HtQ.A04(htQ, htQ.A0G)) {
                                synchronized (htQ) {
                                    if (HtQ.A03(htQ, i8) && htQ.A02 == r3) {
                                        z5 = true;
                                    }
                                }
                                if (z5) {
                                    return;
                                }
                            }
                            mailbox2.removeStoredProcedureChangedListener(r3);
                            return;
                        }
                        return;
                    }
                    return;
                case 10:
                    mailbox = (Mailbox) obj;
                    mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                    i = 0;
                    z = false;
                    hqY = new HqY(this, this.A00, 9);
                    notificationScope = null;
                    str = "OptimisticallyUpdateMessagingPrivacySettingsWithLog";
                    i2 = 1;
                    Nc9 nc10 = BpQ.A00;
                    MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, hqY);
                case 11:
                    int i9 = this.A00;
                    4VB.A06(i9);
                    MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                    MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
                    HqY hqY2 = new HqY(this, i9, 10);
                    Nc9 nc11 = 269.A00;
                    MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl2, mailboxNullableA0l, 0, 0, (NotificationScope) null, "OrcaClientMessagesTextPayLoad", hqY2);
                    return;
                case 12:
                    mailbox = (Mailbox) obj;
                    mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                    i = 0;
                    z = false;
                    hqY = new HqY(this, this.A00, 11);
                    notificationScope = null;
                    str = "OptimisticallyUpdateAppSelectorSetting";
                    break;
                case 13:
                    int i10 = this.A00;
                    4VB.A06(i10);
                    MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                    MailboxNullable mailboxNullableA0l2 = Fv3.A0l((Object) null);
                    HqY hqY3 = new HqY(this, i10, 16);
                    Nc9 nc12 = 26A.A00;
                    MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl3, mailboxNullableA0l2, 0, 0, (NotificationScope) null, "TamClientRecentThreadsProfilePictureMetadata", hqY3);
                    return;
                default:
                    mailbox = (Mailbox) obj;
                    int i11 = this.A00;
                    4VB.A06(i11);
                    mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                    i = 0;
                    z = false;
                    hqY = new HqY(this, i11, 21);
                    notificationScope = null;
                    str = "TamClientThreadBannerMigrateToMessageRequestExplicitAccept";
                    i2 = 1;
                    Nc9 nc13 = 26A.A00;
                    MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, hqY);
            }
            i2 = 1;
            MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, hqY);
        } catch (Throwable th) {
            throw th;
        }
    }

    public KUK(37V r1, 26A r2, int i, int i2) {
        this.$t = i2;
        this.A00 = i;
        this.A02 = r1;
        this.A01 = r2;
    }
}
