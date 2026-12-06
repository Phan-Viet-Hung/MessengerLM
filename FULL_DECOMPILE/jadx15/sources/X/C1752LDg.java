package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.imagine.memu.impl.service.MEmuNetworkService;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LDg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1752LDg extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public InterfaceC6707NSb A01;
    public Mm8 A02;
    public C4801Mbs A03;
    public ImagineMEmuParams A04;
    public boolean A05;

    public ViewModel create(Class cls) {
        Application application = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        Mm8 mm8 = this.A02;
        boolean z = this.A05;
        ImagineMEmuParams imagineMEmuParams = this.A04;
        C4801Mbs c4801Mbs = this.A03;
        Fv6.A1X(application, interfaceC6707NSb, mm8);
        csz.A0h(imagineMEmuParams);
        csz.A0i(c4801Mbs);
        M6U m6u = new M6U(application, mm8);
        m6u.A01 = application;
        m6u.A03 = interfaceC6707NSb;
        m6u.A0X = z;
        m6u.A0B = imagineMEmuParams;
        m6u.A07 = c4801Mbs;
        m6u.A0C = imagineMEmuParams.A0A;
        m6u.A0D = imagineMEmuParams.A0B;
        m6u.A0Z = imagineMEmuParams.A0K;
        m6u.A0Y = imagineMEmuParams.A0I;
        b0N b0n = MEmuNetworkService.A05;
        MEmuNetworkService mEmuNetworkService = new MEmuNetworkService(Dhg.A08(application), interfaceC6707NSb);
        m6u.A08 = mEmuNetworkService;
        MEmuDataRepository mEmuDataRepository = new MEmuDataRepository();
        mEmuDataRepository.A00 = mEmuNetworkService;
        QJa qJa = QJa.A00;
        mEmuDataRepository.A02 = qJa;
        mEmuDataRepository.A01 = qJa;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        m6u.A04 = mEmuDataRepository;
        m6u.A06 = new C5316MmJ(null, null, null, null, null, null, 31);
        m6u.A0E = C6558NMg.A01(m6u, 89);
        m6u.A0T = Dhg.A10((5Jf) null, ((AbstractC1742LCp) m6u).A02);
        3Bf r0 = 3Bd.A00(C5100Mh0.A00);
        m6u.A0M = r0;
        m6u.A0R = r0;
        3Bf r1 = Dhg.A11(false);
        m6u.A0P = r1;
        m6u.A0V = Dhg.A10((5Jf) null, r1);
        3Bf r2 = Dhg.A11(false);
        m6u.A0O = r2;
        m6u.A0U = Dhg.A10((5Jf) null, r2);
        3Bf r3 = 3Bd.A00((Object) null);
        m6u.A0N = r3;
        m6u.A0S = Dhg.A10((5Jf) null, r3);
        ArrayList arrayListA10 = 001.A10(23);
        int i = 0;
        do {
            arrayListA10.add(ANR.A0i());
            i++;
        } while (i < 23);
        C5151Mhq c5151Mhq = new C5151Mhq();
        c5151Mhq.A00 = null;
        c5151Mhq.A01 = null;
        c5151Mhq.A02 = null;
        c5151Mhq.A06 = true;
        c5151Mhq.A07 = false;
        c5151Mhq.A05 = false;
        c5151Mhq.A03 = arrayListA10;
        c5151Mhq.A04 = false;
        3Bf r4 = Dhh.A0y(c5151Mhq);
        m6u.A0Q = r4;
        m6u.A0W = Dhg.A10((5Jf) null, r4);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return m6u;
    }
}
