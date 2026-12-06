package X;

import com.facebook.advancedcryptotransport.mca.MailboxAdvancedCryptoTransportJNI;
import com.facebook.advancedcryptotransportdiskmanager.mca.MailboxAdvancedCryptoTransportDiskManagerJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.AccountSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTP implements MailboxCallback {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final boolean A07;

    public KTP(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, boolean z) {
        this.$t = i;
        this.A06 = obj3;
        this.A04 = obj4;
        this.A01 = obj5;
        this.A05 = obj6;
        this.A03 = obj7;
        this.A07 = z;
        this.A02 = obj2;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.$t == 0) {
            ((MailboxObservableImpl) this.A02).setResult(MailboxAdvancedCryptoTransportJNI.dispatchOOOOOOOZ(28, obj, this.A06, this.A04, this.A01, this.A05, this.A03, this.A07));
            return;
        }
        AccountSession accountSession = (AccountSession) obj;
        String strA0v = 18k.A0v(8DU.A00, 48);
        MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchVOOOOOOOZ(0, accountSession, this.A06, this.A03, this.A04, this.A05, this.A02, Hqh.A00((MailboxFutureImpl) this.A01, accountSession.getSessionedNotificationCenterCallbackManager(), this, strA0v, 11), this.A07);
    }
}
