package X;

import androidx.lifecycle.MutableLiveData;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import com.facebook.orca.mca.MailboxOrcaJNI;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.simplejni.NativeHolder;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.KRy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0122KRy implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C0122KRy(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.$t = i2;
        this.A02 = obj2;
        this.A00 = i;
        this.A03 = obj3;
        this.A01 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00db  */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Boolean boolA0l;
        HqY kvn;
        NotificationScope notificationScopeA0Z;
        String str;
        int i2;
        NativeHolder nativeHolder;
        int i3;
        int i4;
        QuickPerformanceLogger quickPerformanceLogger;
        int i5;
        String string;
        String str2;
        2Ee r1;
        boolean z;
        2Ec r2;
        MutableLiveData mutableLiveData;
        JDi jDi;
        switch (this.$t) {
            case 0:
                Number number = (Number) ((MailboxNullable) obj).value;
                int iIntValue = number != null ? number.intValue() : -1;
                i4 = 1021646615;
                quickPerformanceLogger = (QuickPerformanceLogger) this.A02;
                i5 = this.A00;
                quickPerformanceLogger.markerAnnotate(1021646615, i5, "mailbox_api_status", String.valueOf(iIntValue));
                if (iIntValue == 0) {
                    quickPerformanceLogger.markerPoint(1021646615, i5, "mailbox_api_callback_success");
                    quickPerformanceLogger.markerEnd(i4, i5, (short) 2);
                    r1 = (2Ee) this.A01;
                    z = true;
                    r1.A06(Boolean.valueOf(z));
                    return;
                }
                str2 = "mailbox_api_callback_failure";
                quickPerformanceLogger.markerAnnotate(i4, i5, "failure_reason", str2);
                quickPerformanceLogger.markerEnd(i4, i5, (short) 3);
                r1 = (2Ee) this.A01;
                z = false;
                r1.A06(Boolean.valueOf(z));
                return;
            case TonePalette.NEUTRAL /* 1 */:
                i4 = 1021646615;
                quickPerformanceLogger = (QuickPerformanceLogger) this.A02;
                i5 = this.A00;
                str2 = "mailbox_api_callback_cancelled";
                quickPerformanceLogger.markerAnnotate(i4, i5, "failure_reason", str2);
                quickPerformanceLogger.markerEnd(i4, i5, (short) 3);
                r1 = (2Ee) this.A01;
                z = false;
                r1.A06(Boolean.valueOf(z));
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i4 = 1021655097;
                quickPerformanceLogger = (QuickPerformanceLogger) this.A02;
                i5 = this.A00;
                quickPerformanceLogger.markerPoint(1021655097, i5, "persist_keys_end");
                Number number2 = (Number) ((MailboxNullable) obj).value;
                if (number2 == null) {
                    string = "null";
                } else {
                    if (number2.intValue() == 0) {
                        quickPerformanceLogger.markerAnnotate(1021655097, i5, "persist_result", "success");
                        quickPerformanceLogger.markerEnd(i4, i5, (short) 2);
                        r1 = (2Ee) this.A01;
                        z = true;
                        r1.A06(Boolean.valueOf(z));
                        return;
                    }
                    string = number2.toString();
                    if (string == null) {
                        string = "null";
                    }
                }
                quickPerformanceLogger.markerAnnotate(1021655097, i5, "persist_result", string);
                str2 = "persist_failure";
                quickPerformanceLogger.markerAnnotate(i4, i5, "failure_reason", str2);
                quickPerformanceLogger.markerEnd(i4, i5, (short) 3);
                r1 = (2Ee) this.A01;
                z = false;
                r1.A06(Boolean.valueOf(z));
                return;
            case 3:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = HqA.A0Z(31m.A00, mailbox, this.A03);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                boolA0l = false;
                kvn = new HqY(this, this.A00, 4);
                str = "UpdateContactSharingAudience";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, boolA0l, i, i2, notificationScopeA0Z, str, kvn);
                return;
            case 4:
            case 5:
            default:
                int i6 = ((990) obj).A00;
                7Yi r3 = (7Yi) this.A02;
                int i7 = this.A00;
                if (i6 == 0) {
                    r3.A04(i7);
                    r2 = Fv6.A0E(((Jph) this.A03).A00);
                    mutableLiveData = (MutableLiveData) this.A01;
                    jDi = JDi.A03;
                } else {
                    r3.A05(i7, (Throwable) null);
                    r2 = Fv6.A0E(((Jph) this.A03).A00);
                    mutableLiveData = (MutableLiveData) this.A01;
                    jDi = JDi.A02;
                }
                r2.A00(mutableLiveData, jDi);
                return;
            case 6:
                int i8 = ((990) obj).A00;
                K4q k4q = (K4q) this.A03;
                int i9 = this.A00;
                CommunityMessagingInviteLinkData communityMessagingInviteLinkData = (CommunityMessagingInviteLinkData) this.A02;
                if (i8 == 0) {
                    K4q.A03(k4q, communityMessagingInviteLinkData, (Function0) this.A01, i9);
                    return;
                } else {
                    K4q.A01(k4q, communityMessagingInviteLinkData, (Throwable) null, i9);
                    return;
                }
            case 7:
                Mailbox mailbox2 = (Mailbox) obj;
                HtR htR = (HtR) this.A03;
                Object obj2 = this.A02;
                int i10 = this.A00;
                if (HtR.A02(htR, obj2, i10)) {
                    60H r4 = ((JPF) this.A01).A01;
                    mailbox2.addStoredProcedureChangedListener(r4);
                    if (HtR.A02(htR, obj2, i10)) {
                        return;
                    } else {
                        mailbox2.removeStoredProcedureChangedListener(r4);
                    }
                }
                synchronized (htR) {
                    JPF jpf = htR.A02;
                    if ((jpf != null ? jpf.A02 : null) == obj2) {
                        htR.A02 = null;
                        Runnable runnable = htR.A04;
                        if (runnable != null) {
                            htR.A01.removeCallbacks(runnable);
                        }
                        htR.A04 = null;
                    }
                    break;
                }
                return;
            case 8:
                4VB.A06(this.A00);
                nativeHolder = ((6Df) this.A03).A00;
                i3 = 3;
                MailboxOrcaJNI.dispatchVOO(i3, obj, nativeHolder);
                HqB.A1X(this.A02);
                return;
            case 9:
                mailbox = (Mailbox) obj;
                int i11 = this.A00;
                4VB.A06(i11);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                notificationScopeA0Z = null;
                boolA0l = Fv3.A0l((Object) null);
                kvn = new KVN(i11, 2, this, this.A03);
                str = "OrcaMessagesForSendErrorNotification";
                i = 0;
                Nc9 nc9 = 269.A00;
                i2 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, boolA0l, i, i2, notificationScopeA0Z, str, kvn);
                return;
            case 10:
                4VB.A06(this.A00);
                nativeHolder = ((6Df) this.A03).A00;
                i3 = 1;
                MailboxOrcaJNI.dispatchVOO(i3, obj, nativeHolder);
                HqB.A1X(this.A02);
                return;
            case 11:
                mailbox = (Mailbox) obj;
                int i12 = this.A00;
                4VB.A06(i12);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                boolA0l = false;
                kvn = new KVN(i12, 3, this, this.A03);
                notificationScopeA0Z = null;
                str = "DismissPYMKResults";
                i2 = 1;
                Nc9 nc10 = 9Iu.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, boolA0l, i, i2, notificationScopeA0Z, str, kvn);
                return;
        }
    }
}
