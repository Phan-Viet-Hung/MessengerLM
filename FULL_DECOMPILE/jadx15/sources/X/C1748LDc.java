package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LDc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1748LDc extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public FbUserSession A01;
    public MigColorScheme A02;

    /* JADX WARN: Code duplicated, block: B:18:0x00bf  */
    public ViewModel create(Class cls) {
        ViewModel c1741LCm;
        boolean z;
        csz.A0q(cls, 0);
        if (cls.isAssignableFrom(C1740LCl.class)) {
            Application application = this.A00;
            FbUserSession fbUserSession = this.A01;
            MigColorScheme migColorScheme = this.A02;
            csz.A0q(application, 0);
            csz.A0o(fbUserSession);
            c1741LCm = new C1740LCl(application);
            c1741LCm.A00 = application;
            c1741LCm.A01 = fbUserSession;
            c1741LCm.A04 = migColorScheme;
            c1741LCm.A03 = (MM7) 1DJ.A06(fbUserSession, 82243);
            c1741LCm.A02 = 18v.A00(98868);
            String string = application.getString(2132039901);
            String string2 = application.getString(2132018426);
            C1740LCl.A00(c1741LCm);
            boolean zA1X = 18k.A1Y(1B2.A06(), 72339696080064172L) ? HqD.A1X(1B2.A06(), 72339696079867563L) : false;
            C1740LCl.A00(c1741LCm);
            C1740LCl.A00(c1741LCm);
            C1740LCl.A00(c1741LCm);
            boolean zA1X2 = false;
            if (!1y8.A0C(fbUserSession)) {
                C1740LCl.A00(c1741LCm);
                if (18k.A1Y(1B2.A06(), 72340035382285127L)) {
                    zA1X2 = HqD.A1X(1B2.A06(), 72340035382350664L);
                }
            }
            C1740LCl.A00(c1741LCm);
            if (!1y8.A0C(fbUserSession)) {
                C1740LCl.A00(c1741LCm);
                if (18k.A1Y(1B2.A06(), 72340035382285127L)) {
                    z = 18k.A1Y(1B2.A06(), 72340035383202635L);
                }
            }
            if (migColorScheme != null) {
                6ha.A00();
            }
            QJa qJa = QJa.A00;
            C2442Lc9 c2442Lc9 = new C2442Lc9();
            c2442Lc9.A02 = string;
            c2442Lc9.A01 = string2;
            c2442Lc9.A08 = zA1X;
            c2442Lc9.A07 = false;
            c2442Lc9.A0B = false;
            c2442Lc9.A0A = zA1X2;
            c2442Lc9.A09 = z;
            c2442Lc9.A00 = null;
            c2442Lc9.A05 = false;
            c2442Lc9.A04 = false;
            c2442Lc9.A06 = false;
            c2442Lc9.A03 = qJa;
            c1741LCm.A06 = Dhh.A0y(c2442Lc9);
            c1741LCm.A05 = 3Bd.A00(qJa);
        } else if (cls.isAssignableFrom(LCg.class)) {
            Application application2 = this.A00;
            FbUserSession fbUserSession2 = this.A01;
            csz.A0q(application2, 0);
            csz.A0o(fbUserSession2);
            c1741LCm = new LCg(application2);
            c1741LCm.A00 = application2;
            c1741LCm.A01 = fbUserSession2;
            c1741LCm.A03 = (MM7) 1DJ.A06(fbUserSession2, 82243);
            18v r0 = 18v.A00(98868);
            c1741LCm.A02 = r0;
            csz.A0a(r0.get());
            QJa qJa2 = QJa.A00;
            C2506LdH c2506LdH = new C2506LdH();
            c2506LdH.A02 = false;
            c2506LdH.A01 = false;
            c2506LdH.A03 = false;
            c2506LdH.A00 = qJa2;
            c1741LCm.A04 = Dhh.A0y(c2506LdH);
        } else {
            if (!cls.isAssignableFrom(C1741LCm.class)) {
                throw 18n.A0L(cls, "Unknown ViewModel class: ");
            }
            Application application3 = this.A00;
            FbUserSession fbUserSession3 = this.A01;
            csz.A0q(application3, 0);
            csz.A0o(fbUserSession3);
            c1741LCm = new C1741LCm(application3);
            c1741LCm.A00 = application3;
            c1741LCm.A01 = fbUserSession3;
            c1741LCm.A02 = 18v.A00(98868);
            c1741LCm.A03 = (MM7) 1DJ.A06(fbUserSession3, 82243);
            18l.A1N(c1741LCm.A02);
            QJa qJa3 = QJa.A00;
            c1741LCm.A08 = Dhg.A11(new C2510LdL(null, qJa3, false, false, false));
            c1741LCm.A07 = Dhg.A11(new C2509LdK(null, qJa3, qJa3, false, false));
            C2399LbM c2399LbM = new C2399LbM();
            c2399LbM.A00 = "";
            c2399LbM.A01 = "";
            c2399LbM.A02 = "";
            c1741LCm.A06 = Dhh.A0y(c2399LbM);
            c1741LCm.A05 = "";
            ECt eCt = ECt.A00;
            EYm eYm = new EYm();
            eYm.A00 = eCt;
            eYm.A01 = 7Br.A1A();
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1741LCm.A04 = eYm;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1741LCm;
    }
}
