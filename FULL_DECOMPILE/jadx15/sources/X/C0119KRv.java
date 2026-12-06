package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.orcaslim.mca.MailboxOrcaSlimJNI;
import com.facebook.tam.mca.MailboxTamJNI;

/* JADX INFO: renamed from: X.KRv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0119KRv implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C0119KRv(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.$t = i2;
        this.A02 = obj2;
        this.A00 = i;
        this.A03 = obj3;
        this.A01 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        switch (this.$t) {
            case 0:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, Fv3.A0l((Object) null), 0, 0, (NotificationScope) null, "FacebookThreadListRemoteRange", new KVN(this.A00, 0, this, this.A03));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                MailboxOrcaSlimJNI.dispatchVIOO(6, this.A00, obj, ((6Df) this.A03).A00);
                HqB.A1X(this.A02);
                break;
            default:
                4VB.A06(this.A00);
                ((MailboxObservableImpl) this.A03).setResult(MailboxTamJNI.dispatchOOO(7, obj, this.A02));
                break;
        }
    }
}
