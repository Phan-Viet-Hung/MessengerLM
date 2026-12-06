package X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* JADX INFO: renamed from: X.KRm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0110KRm implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ SoH A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public C0110KRm(SoH soH, String str, String str2, int i) {
        this.A01 = soH;
        this.A03 = str;
        this.A02 = str2;
        this.A00 = i;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        boolean z;
        5He r0;
        MailboxFutureImpl mailboxFutureImplA03;
        KSL ksl;
        6BW r1 = Fv3.A0m(obj);
        if (r1 == null || 18k.A04(r1) == 0) {
            SoH soH = this.A01;
            String str = this.A03;
            String str2 = this.A02;
            int i = this.A00;
            z = false;
            r0 = ((MailboxFeature) soH).mMailboxApiHandleMetaProvider.Amp(0);
            mailboxFutureImplA03 = 390.A03(r0);
            ksl = new KSL(soH, mailboxFutureImplA03, str, str2, i, 0);
        } else {
            SoH soH2 = this.A01;
            String str3 = this.A03;
            String str4 = this.A02;
            int i2 = this.A00;
            z = false;
            r0 = ((MailboxFeature) soH2).mMailboxApiHandleMetaProvider.Amp(0);
            mailboxFutureImplA03 = 390.A03(r0);
            ksl = new KSL(soH2, mailboxFutureImplA03, str3, str4, i2, 1);
        }
        if (r0.Faj(ksl)) {
            return;
        }
        mailboxFutureImplA03.cancel(z);
    }
}
