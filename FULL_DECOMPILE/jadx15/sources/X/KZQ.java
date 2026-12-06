package X;

import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KZQ implements Runnable {
    public static final String __redex_internal_original_name = "OmniPickerFragment$getSuggestionsSectionBuilder$1$omnipickerSection$15";
    public final /* synthetic */ Nsq A00;

    public KZQ(Nsq nsq) {
        this.A00 = nsq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Nsq nsq = this.A00;
        FbUserSession fbUserSession = nsq.A07;
        if (fbUserSession != null) {
            19I.A0H(nsq.A1A);
            K3R.A00(JHF.A01, (JH4) null, JGr.A01, JH7.A06, (JH7) null, fbUserSession, (Long) null, (java.util.Map) null);
        }
    }
}
