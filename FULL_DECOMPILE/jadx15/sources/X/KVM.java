package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.cutover.mca.MailboxCutoverJNI;
import com.facebook.fbmessagingsharewithyou.mca.MailboxFBMessagingShareWithYouJNI;
import com.facebook.grouplinks.mca.MailboxGroupLinksJNI;
import com.facebook.mediacdnurlmapping.mca.MailboxMediaCdnUrlMappingJNI;
import com.facebook.mediareceiverfetch.mca.MailboxMediaReceiverFetchJNI;
import com.facebook.messagerequestssdk.mca.MailboxMessageRequestsSDKJNI;
import com.facebook.messengersafebrowsing.mca.MailboxMessengerSafeBrowsingJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.payments.mca.MailboxPaymentsJNI;
import com.facebook.scheduledsend.mca.MailboxScheduledSendJNI;
import com.facebook.shim.mca.MailboxShimJNI;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KVM implements MailboxFeature.DbConnectionResolutionCallback {
    public final int $t;
    public final Object A00;
    public final String A01;

    public KVM(6oh r2, String str) {
        this.$t = 3;
        this.A01 = str;
        this.A00 = r2;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a2  */
    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        Object j8l;
        int i;
        switch (this.$t) {
            case 0:
                j8l = MailboxCutoverJNI.dispatchCqlOOO(8, this.A01, sqliteHolder);
                return Fv3.A0l(j8l);
            case TonePalette.NEUTRAL /* 1 */:
                j8l = MailboxFBMessagingShareWithYouJNI.dispatchCqlOOO(9, this.A01, sqliteHolder);
                return Fv3.A0l(j8l);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxGroupLinksJNI.dispatchCqlOOO(1, this.A01, sqliteHolder);
                if (cQLResultSet != null) {
                    j8l = new J7c(cQLResultSet);
                } else {
                    j8l = null;
                }
                return Fv3.A0l(j8l);
            case 3:
                CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxMediaCdnUrlMappingJNI.dispatchCqlOOO(0, this.A01, sqliteHolder);
                if (cQLResultSet2 != null) {
                    j8l = new J6r(cQLResultSet2);
                } else {
                    j8l = null;
                }
                return Fv3.A0l(j8l);
            case 4:
                i = 5;
                return MailboxMediaReceiverFetchJNI.dispatchCqlOOO(i, this.A01, sqliteHolder);
            case 5:
                i = 7;
                return MailboxMediaReceiverFetchJNI.dispatchCqlOOO(i, this.A01, sqliteHolder);
            case 6:
                return MailboxMessageRequestsSDKJNI.dispatchCqlOOOZ(0, this.A01, sqliteHolder, true);
            case 7:
                j8l = MailboxMessengerSafeBrowsingJNI.dispatchCqlOOO(0, this.A01, sqliteHolder);
                return Fv3.A0l(j8l);
            case 8:
                CQLResultSet cQLResultSet3 = (CQLResultSet) MailboxPaymentsJNI.dispatchCqlOOO(1, this.A01, sqliteHolder);
                if (cQLResultSet3 != null) {
                    j8l = new dQW(cQLResultSet3);
                } else {
                    j8l = null;
                }
                return Fv3.A0l(j8l);
            case 9:
                CQLResultSet cQLResultSet4 = (CQLResultSet) MailboxScheduledSendJNI.dispatchCqlOOO(1, this.A01, sqliteHolder);
                if (cQLResultSet4 != null) {
                    j8l = new J8l(cQLResultSet4);
                } else {
                    j8l = null;
                }
                return Fv3.A0l(j8l);
            default:
                Object[] objArr = (Object[]) MailboxShimJNI.dispatchCqlOOO(106, this.A01, sqliteHolder);
                Number number = (Number) objArr[0];
                Number number2 = (Number) objArr[1];
                Number number3 = (Number) objArr[2];
                Jlu jlu = new Jlu();
                jlu.A01 = number;
                jlu.A02 = number2;
                jlu.A00 = number3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return jlu;
        }
    }

    public KVM(KUL kul, String str, int i) {
        this.$t = i;
        this.A01 = str;
        this.A00 = kul;
    }
}
