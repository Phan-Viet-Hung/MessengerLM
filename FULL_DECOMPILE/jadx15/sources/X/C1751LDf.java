package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.imagine.memu.impl.service.MEmuNetworkService;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LDf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1751LDf extends ViewModelProvider.AndroidViewModelFactory {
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
        HqD.A1P(application, interfaceC6707NSb, mm8, imagineMEmuParams);
        csz.A0i(c4801Mbs);
        M6T m6t = new M6T(application, mm8);
        m6t.A01 = application;
        m6t.A03 = interfaceC6707NSb;
        m6t.A0M = z;
        m6t.A0A = imagineMEmuParams;
        m6t.A06 = c4801Mbs;
        m6t.A0B = imagineMEmuParams.A0A;
        m6t.A0C = imagineMEmuParams.A0B;
        m6t.A0N = imagineMEmuParams.A0K;
        b0N b0n = MEmuNetworkService.A05;
        MEmuNetworkService mEmuNetworkService = new MEmuNetworkService(Dhg.A08(application), interfaceC6707NSb);
        m6t.A07 = mEmuNetworkService;
        MEmuDataRepository mEmuDataRepository = new MEmuDataRepository();
        mEmuDataRepository.A00 = mEmuNetworkService;
        QJa qJa = QJa.A00;
        mEmuDataRepository.A02 = qJa;
        mEmuDataRepository.A01 = qJa;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        m6t.A04 = mEmuDataRepository;
        m6t.A05 = new C5316MmJ(null, null, null, null, null, null, 31);
        m6t.A0L = Dhg.A10((5Jf) null, ((AbstractC1742LCp) m6t).A02);
        3Bf r0 = 3Bd.A00(C5100Mh0.A00);
        m6t.A0J = r0;
        m6t.A0K = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return m6t;
    }
}
