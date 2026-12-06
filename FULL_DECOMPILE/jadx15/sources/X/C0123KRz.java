package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.advancedcryptotransportdiskmanager.mca.MailboxAdvancedCryptoTransportDiskManagerJNI;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.simplejni.NativeHolder;
import com.facebook.threadbans.mca.MailboxThreadBansJNI;
import com.facebook.threadlist.mca.MailboxThreadListJNI;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;

/* JADX INFO: renamed from: X.KRz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0123KRz implements MailboxCallback {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C0123KRz(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.$t = i;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A03 = obj4;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Jg9 jg9;
        KVO kvo;
        NotificationScope notificationScope;
        String str;
        int i2;
        3Bl r1;
        boolean z;
        boolean zValueOf;
        6Df r3;
        Object objDispatchOOOO;
        switch (this.$t) {
            case 0:
                AccountSession accountSession = (AccountSession) obj;
                String strA0v = 18k.A0v(8DU.A00, 13);
                MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchVOOOO(16, accountSession, this.A02, this.A03, Hqh.A00((MailboxFutureImpl) this.A01, accountSession.getSessionedNotificationCenterCallbackManager(), this, strA0v, 9));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                Object obj2 = this.A01;
                r3 = (6Df) this.A03;
                objDispatchOOOO = MailboxCommunityJNI.dispatchOOOO(26, obj, obj2, HqT.A01(this, r3, 17));
                Fv4.A1X(r3, (NativeHolder) objDispatchOOOO, this.A02);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                jg9 = new Jg9();
                kvo = new KVO(this, (List) this.A03, (List) this.A01, 2);
                notificationScope = null;
                str = "CUKClientThreadInsertOptimistic";
                i = 0;
                i2 = 1;
                Nc9 nc9 = Gjn.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, jg9, i, i2, notificationScope, str, kvo);
                break;
            case 3:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                z = false;
                csz.A0q(mailboxNullable, 0);
                6BW r2 = (6BW) mailboxNullable.value;
                if (r2 == null || 18k.A04(r2) <= 0 || r2.resultSet.getBoolean(0, 3)) {
                    ((3Bl) this.A01).set(001.A0M());
                    AOH aoh = (AOH) this.A03;
                    ThreadKey threadKey = (ThreadKey) this.A02;
                    Object obj3 = this.A00;
                    20L r5 = (20L) 19I.A0F(aoh.A01);
                    long jA13 = threadKey.A13();
                    r5.A03(new Hr9(33, obj3, threadKey, aoh), Integer.valueOf(ThreadKey.A00(threadKey.A07)), jA13);
                } else {
                    r1 = (3Bl) this.A01;
                    zValueOf = Boolean.valueOf(z);
                    r1.set(zValueOf);
                }
                break;
            case 4:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                csz.A0q(mailboxNullable2, 0);
                6BW r4 = (6BW) mailboxNullable2.value;
                if (r4 == null || 18k.A04(r4) <= 0 || r4.resultSet.getBoolean(0, 3)) {
                    try {
                        ((JQ9) this.A03).A03.A00((MailboxCallback) this.A00, 0, ((ThreadKey) this.A02).A13());
                        ((SettableFuture) this.A01).set(001.A0M());
                    } catch (RuntimeException e) {
                        ((3Bl) this.A01).setException(e);
                        return;
                    }
                } else {
                    r1 = (3Bl) this.A01;
                    zValueOf = false;
                    r1.set(zValueOf);
                }
                break;
            case 5:
                if (!001.A1V(obj)) {
                    r1 = (3Bl) this.A01;
                    z = false;
                    zValueOf = Boolean.valueOf(z);
                    r1.set(zValueOf);
                } else {
                    JQ9 jq9 = (JQ9) this.A03;
                    B56 b56 = jq9.A00;
                    ThreadKey threadKey2 = (ThreadKey) this.A02;
                    b56.A00(new C0123KRz(4, this.A00, this.A01, threadKey2, jq9), threadKey2.A13());
                }
                break;
            case 6:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                6BW r6 = (6BW) mailboxNullable3.value;
                if (r6 != null) {
                    if (r6.resultSet.getInteger(0, 1) != 0 || HqC.A01(r6, 0) != -1) {
                        ((3Bl) this.A01).set(mailboxNullable3.value);
                        ((2Fw) HqA.A0f(this.A00, 114726)).A01((C0100KRc) this.A03);
                    }
                }
                break;
            case 7:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                jg9 = false;
                kvo = new KVO(this, (List) this.A01, (List) this.A03, 4);
                notificationScope = null;
                str = "StoryParticipantSettingsUpdateRequest";
                i2 = 1;
                Nc9 nc10 = 2jp.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, jg9, i, i2, notificationScope, str, kvo);
                break;
            case 8:
                Object obj4 = this.A01;
                r3 = (6Df) this.A03;
                objDispatchOOOO = MailboxThreadBansJNI.dispatchOOOO(0, obj, obj4, HqT.A01(this, r3, 112));
                Fv4.A1X(r3, (NativeHolder) objDispatchOOOO, this.A02);
                break;
            default:
                Object obj5 = this.A01;
                r3 = (6Df) this.A03;
                objDispatchOOOO = MailboxThreadListJNI.dispatchOOOOO(12, obj, obj5, (Object) null, HqT.A01(this, r3, 118));
                Fv4.A1X(r3, (NativeHolder) objDispatchOOOO, this.A02);
                break;
        }
    }
}
