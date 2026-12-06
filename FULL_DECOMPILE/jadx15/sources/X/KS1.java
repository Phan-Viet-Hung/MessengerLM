package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.simplejni.NativeHolder;
import com.facebook.threadlist.mca.MailboxThreadListJNI;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KS1 implements MailboxCallback {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public KS1(Object obj, Object obj2, Object obj3, String str, int i) {
        this.$t = i;
        this.A02 = obj3;
        this.A00 = obj;
        this.A03 = str;
        this.A01 = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0198  */
    /* JADX WARN: Code duplicated, block: B:57:0x01b2 A[PHI: r2
      0x01b2: PHI (r2v11 java.lang.Object) = (r2v1 java.lang.Object), (r2v5 java.lang.Object), (r2v14 java.lang.Object) binds: [B:56:0x01ac, B:52:0x0196, B:30:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Function0 function0;
        Object objA0n;
        boolean zA1V;
        0MK r0;
        Object obj2;
        AccountSession accountSession;
        NotificationScope notificationScopeA00;
        Object obj3;
        String str;
        int i;
        Number number;
        switch (this.$t) {
            case 0:
                accountSession = (AccountSession) obj;
                notificationScopeA00 = Hqh.A00((MailboxFutureImpl) this.A02, accountSession.getSessionedNotificationCenterCallbackManager(), this, 18k.A0v(20L.A00, 41), 18);
                obj3 = this.A01;
                str = this.A03;
                i = 10;
                MailboxCoreJNI.dispatchVOOOO(i, accountSession, obj3, str, notificationScopeA00);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                accountSession = (AccountSession) obj;
                notificationScopeA00 = Hqh.A00((MailboxFutureImpl) this.A02, accountSession.getSessionedNotificationCenterCallbackManager(), this, 18k.A0v(20L.A00, 42), 19);
                obj3 = this.A01;
                str = this.A03;
                i = 11;
                MailboxCoreJNI.dispatchVOOOO(i, accountSession, obj3, str, notificationScopeA00);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Boolean bool = (Boolean) obj;
                if (bool != null && bool.booleanValue()) {
                    JoR.A00((FbUserSession) this.A00, (Jpl) this.A01, (JoR) this.A02, this.A03, true);
                } else {
                    ((JoR) this.A02).A09 = true;
                    0sS.A0E("RealTimeSearchResource", "Error issuing search query");
                }
                break;
            case 3:
                if (!001.A1V(obj)) {
                    C0413Kdi c0413Kdi = new C0413Kdi();
                    ((AGv) 19I.A0F(((e7A) this.A02).A01)).FLQ(this.A03, "mailbox_sdk_dispatch", c0413Kdi, new cuE(10));
                    ANR.A1M(this.A00, c0413Kdi);
                } else {
                    objA0n = 19I.A0F(((e7A) this.A02).A01);
                    ((AGv) objA0n).FLS(this.A03, "mailbox_sdk_dispatch");
                    obj2 = this.A01;
                    function0 = (Function0) obj2;
                    function0.invoke();
                }
                break;
            case 4:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable == null || (number = (Number) mailboxNullable.value) == null || number.longValue() <= 0) {
                    K3m.A01((K3m) this.A02, (JEw) this.A00, this.A03, (Throwable) null);
                }
                break;
            case 5:
                String str2 = this.A03;
                6Df r2 = (6Df) this.A01;
                Fv4.A1X(r2, (NativeHolder) MailboxThreadListJNI.dispatchOOOO(4, obj, str2, HqT.A01(this, r2, 113)), this.A02);
                break;
            case 6:
                Boolean bool2 = (Boolean) obj;
                625 r3 = (625) this.A02;
                FbUserSession fbUserSession = r3.A00;
                csz.A0p(bool2);
                625.A03(fbUserSession, (77L) this.A00, r3, this.A03, (AtomicBoolean) this.A01, bool2.booleanValue());
                break;
            case 7:
                boolean zA1V2 = 001.A1V(obj);
                JUJ juj = (JUJ) this.A02;
                if (zA1V2) {
                    objA0n = 18k.A0n(juj.A01);
                    ((AGv) objA0n).FLS(this.A03, "mailbox_sdk_dispatch");
                    obj2 = this.A01;
                    function0 = (Function0) obj2;
                } else {
                    String str3 = this.A03;
                    function0 = (Function0) this.A00;
                    ((AGv) 18k.A0n(juj.A01)).FLQ(str3, "mailbox_sdk_dispatch", (Throwable) null, new cuE(10));
                }
                function0.invoke();
                break;
            case 8:
                zA1V = 001.A1V(obj);
                r0 = ((JNk) this.A02).A01;
                objA0n = 18k.A0n(r0);
                if (zA1V) {
                    ((AGv) objA0n).FLS(this.A03, "mailbox_sdk_dispatch");
                    obj2 = this.A01;
                } else {
                    HqE.A1I((AGv) objA0n, this.A03);
                    obj2 = this.A00;
                }
                function0 = (Function0) obj2;
                function0.invoke();
                break;
            case 9:
            case 10:
            default:
                boolean zA1V3 = 001.A1V(obj);
                JUT jut = (JUT) this.A02;
                String str4 = this.A03;
                Function0 function1 = (Function0) this.A01;
                function0 = (Function0) this.A00;
                AGv aGv = (AGv) 18k.A0n(jut.A01);
                if (!zA1V3) {
                    HqE.A1I(aGv, str4);
                    function0.invoke();
                } else {
                    aGv.FLS(str4, "mailbox_sdk_dispatch");
                    function1.invoke();
                }
                break;
            case 11:
                boolean zA1V4 = 001.A1V(obj);
                String str5 = this.A03;
                if (zA1V4) {
                    if (str5 != null) {
                        ((AGv) 18k.A0n(((JTx) this.A02).A01)).FLS(str5, "mailbox_sdk_dispatch");
                    }
                    obj2 = this.A01;
                } else {
                    if (str5 != null) {
                        HqE.A1I((AGv) 18k.A0n(((JTx) this.A02).A01), str5);
                    }
                    P9k p9k = (P9k) 1DD.A00(482).orNull();
                    if (p9k != null) {
                        p9k.A00("NicknameSender", "updateNickname");
                    }
                    obj2 = this.A00;
                }
                function0 = (Function0) obj2;
                function0.invoke();
                break;
            case 12:
                zA1V = 001.A1V(obj);
                r0 = ((JTy) this.A02).A01;
                objA0n = 18k.A0n(r0);
                if (zA1V) {
                    HqE.A1I((AGv) objA0n, this.A03);
                    obj2 = this.A00;
                } else {
                    ((AGv) objA0n).FLS(this.A03, "mailbox_sdk_dispatch");
                    obj2 = this.A01;
                }
                function0 = (Function0) obj2;
                function0.invoke();
                break;
            case 13:
                zA1V = 001.A1V(obj);
                r0 = ((JTz) this.A02).A01;
                objA0n = 18k.A0n(r0);
                if (zA1V) {
                    HqE.A1I((AGv) objA0n, this.A03);
                    obj2 = this.A00;
                } else {
                    ((AGv) objA0n).FLS(this.A03, "mailbox_sdk_dispatch");
                    obj2 = this.A01;
                }
                function0 = (Function0) obj2;
                function0.invoke();
                break;
        }
    }
}
