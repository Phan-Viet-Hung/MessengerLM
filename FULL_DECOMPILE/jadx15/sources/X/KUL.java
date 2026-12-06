package X;

import androidx.lifecycle.MutableLiveData;
import app.hushmessenger.extension.TonePalette;
import com.facebook.advancedcryptotransport.mca.MailboxAdvancedCryptoTransportJNI;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.reportingsdk.mca.MailboxReportingSDKJNI;
import com.google.common.base.Optional;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KUL implements MailboxCallback {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    @NeverInline
    public KUL(K5A k5a, JS9 js9, String str, int i) {
        this.$t = i;
        this.A01 = k5a;
        if (7 - i != 0) {
            this.A02 = str;
            this.A00 = js9;
        } else {
            this.A00 = js9;
            this.A02 = str;
        }
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        K0H k0h;
        String str;
        switch (this.$t) {
            case 0:
                AccountSession accountSession = (AccountSession) obj;
                String strA0v = 18k.A0v(1nq.A00, 10);
                MailboxAdvancedCryptoTransportJNI.dispatchVOOO(12, accountSession, this.A02, Hrn.A00((MailboxFutureImpl) this.A01, accountSession.getSessionedNotificationCenterCallbackManager(), this, strA0v, 4));
                return;
            case TonePalette.NEUTRAL /* 1 */:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, Fv3.A0l((Object) null), 0, 0, (NotificationScope) null, "CutoverFetchMessagePkFromOpenMessageId", new KVM(this, this.A02, 0));
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, Fv3.A0l((Object) null), 0, 0, (NotificationScope) null, "ShareWithYouGetXmaPreview", new KVM(this, this.A02, 1));
                return;
            case 3:
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
                KVM kvm = new KVM(this, this.A02, 2);
                Nc9 nc9 = J6I.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0l, 0, 0, (NotificationScope) null, "PendingInvitationQuery", kvm);
                return;
            case 4:
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                KVM kvm2 = new KVM(this, this.A02, 4);
                Nc9 nc10 = SoH.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl2, false, 0, 1, (NotificationScope) null, "MediaReceiverFetchTransportDeleteStatus", kvm2);
                return;
            case 5:
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A01;
                KVM kvm3 = new KVM(this, this.A02, 5);
                Nc9 nc11 = SoH.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl3, false, 0, 1, (NotificationScope) null, "MediaReceiverFetchTransportInsertPendingDownload", kvm3);
                return;
            case 6:
                MailboxFutureImpl mailboxFutureImpl4 = (MailboxFutureImpl) this.A01;
                KVM kvm4 = new KVM(this, this.A02, 6);
                Nc9 nc12 = J6J.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl4, false, 0, 1, (NotificationScope) null, "InviteModelOptimisticSetInvitedStatus", kvm4);
                return;
            case 7:
                K5A k5a = (K5A) this.A01;
                ((K0H) 19I.A0F(k5a.A02)).A00("thread_type_mutation_get_channel");
                Object obj2 = ((MailboxNullable) obj).value;
                csz.A0t(obj2, "null cannot be cast to non-null type com.facebook.messengercommunitycqljava.GetCommunityJoinedChannel");
                6BW r1 = (6BW) obj2;
                if (18k.A04(r1) > 0 && HqC.A01(r1, 0) > 0) {
                    JS9 js9 = (JS9) this.A00;
                    if (js9 != null && !K5A.A04(k5a, js9, "joined_channel_row")) {
                        synchronized (js9) {
                            if (!js9.A06 && !js9.A05) {
                                js9.A06 = true;
                                CommunityMessagingLoggerModel communityMessagingLoggerModelA00 = K5A.A00(k5a, js9, "join_observed_at_listener", true);
                                19I.A0H(k5a.A03);
                                FbUserSession fbUserSession = k5a.A01;
                                csz.A0n(fbUserSession);
                                K3q.A01(fbUserSession, communityMessagingLoggerModelA00, (String) null);
                            }
                        }
                    }
                    2Ec r5 = Fv6.A0E(k5a.A04);
                    MutableLiveData mutableLiveData = k5a.A00;
                    Jnk jnk = new Jnk();
                    jnk.A06 = true;
                    jnk.A05 = false;
                    jnk.A04 = this.A02;
                    HqB.A0t(mutableLiveData, r5, jnk);
                    K5A.A03(k5a, js9);
                    K5A.A02(k5a);
                    k0h = (K0H) 19I.A0F(k5a.A02);
                    str = "thread_type_mutation_success";
                } else {
                    k0h = (K0H) 19I.A0F(k5a.A02);
                    str = "thread_type_mutation_fail";
                }
                break;
            case 8:
                K5A k5a2 = (K5A) this.A01;
                ((K0H) 19I.A0F(k5a2.A02)).A00("join_listener_load_community");
                Object obj3 = ((MailboxNullable) obj).value;
                csz.A0t(obj3, "null cannot be cast to non-null type com.facebook.messengercommunitycqljava.GetCommunityFolder");
                6BW r3 = (6BW) obj3;
                if (18k.A04(r3) == 0) {
                    k0h = (K0H) 19I.A0F(k5a2.A02);
                    str = "join_listener_empty_community";
                } else {
                    Integer nullableInteger = r3.resultSet.getNullableInteger(0, 18);
                    if (nullableInteger == null) {
                        return;
                    }
                    Long nullableLong = r3.resultSet.getNullableLong(0, 7);
                    Long nullableLong2 = r3.resultSet.getNullableLong(0, 8);
                    if (nullableLong == null) {
                        String str2 = this.A02;
                        long j = Long.parseLong(str2);
                        if (nullableLong2 == null || j != nullableLong2.longValue()) {
                            ((K0H) 19I.A0F(k5a2.A02)).A00("join_listener_success");
                            JS9 js10 = (JS9) this.A00;
                            K5A.A04(k5a2, js10, "server_join_error");
                            2Ec r2 = Fv6.A0E(k5a2.A04);
                            MutableLiveData mutableLiveData2 = k5a2.A00;
                            Jnk jnk2 = new Jnk();
                            jnk2.A06 = false;
                            jnk2.A05 = false;
                            jnk2.A02 = "server_join_error";
                            jnk2.A00 = nullableInteger;
                            jnk2.A04 = str2;
                            HqB.A0t(mutableLiveData2, r2, jnk2);
                            K5A.A03(k5a2, js10);
                            K5A.A02(k5a2);
                            return;
                        }
                    }
                    k0h = (K0H) 19I.A0F(k5a2.A02);
                    str = "join_listener_fail";
                }
                break;
            case 9:
                JTD jtd = (JTD) this.A01;
                jtd.A07.A03("report_completed");
                ((FeedbackReportFragment) this.A00).A1q();
                K67 k67 = jtd.A03;
                FbUserSession fbUserSession2 = jtd.A01;
                ThreadKey threadKey = jtd.A0A;
                String str3 = this.A02;
                FRXParams fRXParams = jtd.A05;
                AOx aOx = fRXParams.A01;
                csz.A0a(aOx);
                AOv aOv = fRXParams.A0A;
                csz.A0a(aOv);
                k67.A0C(fbUserSession2, aOx, threadKey, aOv, str3, (String) null);
                return;
            case 10:
            case 12:
                boolean zA1V = 001.A1V(obj);
                Object objA0F = 19I.A0F(((KOV) this.A01).A01);
                if (zA1V) {
                    ((AGv) objA0F).FLS(this.A02, "mailbox_sdk_dispatch");
                    return;
                }
                String str4 = this.A02;
                HqE.A1I((AGv) objA0F, str4);
                fpi fpiVar = (fpi) ((Optional) this.A00).orNull();
                if (fpiVar != null) {
                    fpiVar.AUs(str4);
                    return;
                }
                return;
            case 11:
            case 13:
            default:
                boolean z = true;
                if (((990) obj).A00 != 0) {
                    z = false;
                    fpi fpiVar2 = (fpi) ((Optional) this.A00).orNull();
                    if (fpiVar2 != null) {
                        fpiVar2.AUs(this.A02);
                    }
                }
                18l.A1V(z, (Function1) this.A01);
                return;
            case 14:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, Fv3.A0l((Object) null), 0, 0, (NotificationScope) null, "EvaluateUrl", new KVM(this, this.A02, 7));
                return;
            case 15:
                MailboxFutureImpl mailboxFutureImpl5 = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullableA0l2 = Fv3.A0l((Object) null);
                KVM kvm5 = new KVM(this, this.A02, 8);
                Nc9 nc13 = J6K.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl5, mailboxNullableA0l2, 0, 0, (NotificationScope) null, "PaymentsGetServerRequestResponse", kvm5);
                return;
            case 16:
                Mailbox mailbox = (Mailbox) obj;
                String strA0v2 = 18k.A0v(J6G.A00, 10);
                MailboxReportingSDKJNI.dispatchVOOO(8, mailbox, this.A02, Hqh.A00((MailboxFutureImpl) this.A01, mailbox.getSessionedNotificationCenterCallbackManager(), this, strA0v2, 31));
                return;
            case 17:
                Mailbox mailbox2 = (Mailbox) obj;
                String strA0v3 = 18k.A0v(J6G.A00, 9);
                MailboxReportingSDKJNI.dispatchVOOO(2, mailbox2, this.A02, Hqh.A00((MailboxFutureImpl) this.A01, mailbox2.getSessionedNotificationCenterCallbackManager(), this, strA0v3, 33));
                return;
            case 18:
                Mailbox mailbox3 = (Mailbox) obj;
                String strA0v4 = 18k.A0v(J6G.A00, 0);
                MailboxReportingSDKJNI.dispatchVOOO(3, mailbox3, this.A02, Hqh.A00((MailboxFutureImpl) this.A01, mailbox3.getSessionedNotificationCenterCallbackManager(), this, strA0v4, 34));
                return;
            case 19:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, Fv3.A0l((Object) null), 0, 0, (NotificationScope) null, "MessageWithContactForId", new KVM(this, this.A02, 9));
                return;
            case 20:
                MailboxFutureImpl mailboxFutureImpl6 = (MailboxFutureImpl) this.A01;
                Jlu jlu = new Jlu();
                KVM kvm6 = new KVM(this, this.A02, 10);
                Nc9 nc14 = 95k.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl6, jlu, 0, 0, (NotificationScope) null, "SHIMThreadsGetThreadPkAndTypeFromThreadJId", kvm6);
                return;
            case 21:
                Boolean bool = (Boolean) obj;
                625 r4 = (625) this.A01;
                FbUserSession fbUserSession3 = r4.A00;
                csz.A0p(bool);
                boolean zBooleanValue = bool.booleanValue();
                625.A03(fbUserSession3, (77L) this.A00, r4, this.A02, (AtomicBoolean) null, zBooleanValue);
                return;
            case 22:
                Boolean bool2 = (Boolean) obj;
                String str5 = this.A02;
                if (str5 != null) {
                    JUL jul = (JUL) this.A01;
                    boolean zBooleanValue2 = bool2.booleanValue();
                    AGv aGv = (AGv) 18k.A0n(jul.A01);
                    if (zBooleanValue2) {
                        aGv.FLS(str5, "mailbox_sdk_dispatch");
                    } else {
                        HqE.A1I(aGv, str5);
                    }
                }
                Function1 function1 = (Function1) this.A00;
                csz.A0p(bool2);
                function1.invoke(bool2);
                return;
        }
        k0h.A00(str);
    }

    public KUL(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A02 = str;
        this.A00 = obj;
    }
}
