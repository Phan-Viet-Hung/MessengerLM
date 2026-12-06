package X;

import com.facebook.messaging.privacyframework.cmcd.messenger.plugins.cmcddbsource.cmcdperiodicdataloading.CMCDPeriodicDataUpdateImplementation;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;

/* JADX INFO: renamed from: X.Kao, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0341Kao implements Runnable {
    public static final String __redex_internal_original_name = "CMCDPeriodicDataUpdateImplementation$loadMessageRunnable$1";
    public final MailboxCallback A00 = 6ov.A00;
    public final /* synthetic */ CMCDPeriodicDataUpdateImplementation A01;

    public RunnableC0341Kao(CMCDPeriodicDataUpdateImplementation cMCDPeriodicDataUpdateImplementation) {
        this.A01 = cMCDPeriodicDataUpdateImplementation;
    }

    @Override // java.lang.Runnable
    public void run() {
        CMCDPeriodicDataUpdateImplementation cMCDPeriodicDataUpdateImplementation = this.A01;
        if (((1HE) 19I.A0F(cMCDPeriodicDataUpdateImplementation.A02)).A01()) {
            MailboxFeature mailboxFeatureA0r = HqC.A0r(cMCDPeriodicDataUpdateImplementation.A01);
            MailboxCallback mailboxCallback = this.A00;
            5He r4 = mailboxFeatureA0r.mMailboxApiHandleMetaProvider.Amp(0);
            37V r3 = 390.A06(r4);
            int iA00 = 390.A00(mailboxCallback, r3, "loadOrcaClientMessagesTextPayLoad");
            18k.A1T(18m.A1L(r3, r4, new KUK(iA00, 11, mailboxFeatureA0r, r3)), iA00);
        }
        cMCDPeriodicDataUpdateImplementation.A00.postDelayed(this, 300000L);
    }
}
