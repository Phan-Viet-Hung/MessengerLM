package X;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Intent;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.analytics.MenuRedesignLogger;
import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment;
import com.facebook.messaging.qrcode.ui.UserQrCodeViewModel;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KNV implements InterfaceC0798Kpn {
    public final /* synthetic */ QrCodeFragment A00;

    public KNV(QrCodeFragment qrCodeFragment) {
        this.A00 = qrCodeFragment;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0798Kpn
    public void EUD() throws 0S4 {
        Set set = QrCodeFragment.A0E;
        QrCodeFragment qrCodeFragment = this.A00;
        if (set.contains(qrCodeFragment.A03)) {
            MenuRedesignLogger menuRedesignLogger = (MenuRedesignLogger) 19I.A0F(qrCodeFragment.A08);
            FbUserSession fbUserSession = qrCodeFragment.A00;
            if (fbUserSession == null) {
                18k.A1I();
                throw 0S4.createAndThrow();
            }
            menuRedesignLogger.A07(fbUserSession, 0Rv.A04, true);
        }
        QrCodeFragment.A02(qrCodeFragment);
    }

    @Override // X.InterfaceC0798Kpn
    public void F1W() {
        7lj r1 = Fv7.A0p();
        Object objA03 = 190.A03(114706);
        QrCodeFragment qrCodeFragment = this.A00;
        HvU hvUA05 = r1.A05(qrCodeFragment.requireContext());
        HqB.A0q(7Bs.A0A(qrCodeFragment), hvUA05, 2132035862);
        HqB.A0p(7Bs.A0A(qrCodeFragment), hvUA05, 2132035864);
        hvUA05.A02();
        K8A.A02(hvUA05, 7Bs.A0A(qrCodeFragment).getString(2132035865), qrCodeFragment, 77);
        hvUA05.A0H(K7y.A00, 7Bs.A0A(qrCodeFragment).getString(2132035863));
        Vw9 vw9A0K = hvUA05.A0K();
        vw9A0K.setOnShowListener(new K8F(objA03, vw9A0K, 7));
        vw9A0K.show();
    }

    @Override // X.InterfaceC0798Kpn
    public void F3D() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0798Kpn
    public void F3I() throws 0S4 {
        QrCodeFragment qrCodeFragment = this.A00;
        Iqg iqg = (Iqg) ((UserQrCodeViewModel) qrCodeFragment.A0C.getValue()).A01.getValue();
        String str = iqg != null ? iqg.A05 : null;
        19I.A0H(qrCodeFragment.A09);
        FbUserSession fbUserSession = qrCodeFragment.A00;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        String str2 = qrCodeFragment.A03;
        String str3 = str == null ? "" : str;
        csz.A0o(str2);
        0K2 r1 = 1Nf.A00(fbUserSession).A5Z(18j.A00(1658));
        if (r1.isSampled()) {
            r1.A9w("qr_unique_id", str3);
            HqC.A1F(r1, str2);
        }
        qrCodeFragment.A1j(str);
    }

    @Override // X.InterfaceC0798Kpn
    public void F5Y() {
        QrCodeFragment qrCodeFragment = this.A00;
        Intent intentA0K = 18k.A0K(qrCodeFragment.requireContext(), QrCodeFragment.Companion.ShareReceiver.class);
        UserQrCodeViewModel userQrCodeViewModel = (UserQrCodeViewModel) qrCodeFragment.A0C.getValue();
        MutableLiveData mutableLiveData = userQrCodeViewModel.A02;
        Iqg iqg = (Iqg) mutableLiveData.getValue();
        Intent intentA05 = HqE.A05(((K3Q) 19I.A0F(userQrCodeViewModel.A07)).A02(iqg != null ? iqg.A05 : null, "qr_link_share"));
        Iqg iqg2 = (Iqg) mutableLiveData.getValue();
        intentA0K.putExtra("hash", iqg2 != null ? iqg2.A05 : null);
        07I r2 = new 07I();
        Application application = userQrCodeViewModel.A00;
        r2.A0D(intentA0K, application.getApplicationContext().getClassLoader());
        r2.A08();
        PendingIntent pendingIntentA02 = r2.A02(application.getApplicationContext(), 0, 1342177280);
        0dH r3 = Dhh.A0V();
        Iqg iqg3 = (Iqg) mutableLiveData.getValue();
        r3.A0A(application.getApplicationContext(), Intent.createChooser(intentA05, iqg3 != null ? iqg3.A07 : null, pendingIntentA02 != null ? pendingIntentA02.getIntentSender() : null));
    }
}
