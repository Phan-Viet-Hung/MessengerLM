package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.aistudio.home.data.AiStudioSearchDataRepository;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mqw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5503Mqw implements ViewModelProvider.Factory {
    public C5335Mmf A00;
    public AiStudioSearchDataRepository A01;
    public MBW A02;
    public MLE A03;

    public ViewModel create(Class cls) {
        MBW mbw = this.A02;
        C5335Mmf c5335Mmf = this.A00;
        AiStudioSearchDataRepository aiStudioSearchDataRepository = this.A01;
        MLE mle = this.A03;
        csz.A0f(mbw);
        4HX.A1N(c5335Mmf, aiStudioSearchDataRepository, mle);
        LDG ldg = new LDG();
        ldg.A00 = c5335Mmf;
        ldg.A01 = aiStudioSearchDataRepository;
        ldg.A02 = mle;
        C4832McO c4832McO = mle.A02;
        boolean z = c4832McO.A09;
        boolean z2 = c4832McO.A08;
        C4365MMr c4365MMr = c4832McO.A01;
        String str = c4832McO.A04;
        Integer num = c4832McO.A03;
        C4366MMs c4366MMs = c4832McO.A02;
        Yod yod = c4832McO.A07;
        boolean z3 = c4832McO.A0A;
        csz.A0f(c4365MMr);
        csz.A0g(str);
        csz.A0j(yod);
        C4832McO c4832McO2 = new C4832McO();
        c4832McO2.A09 = z;
        c4832McO2.A08 = z2;
        c4832McO2.A01 = c4365MMr;
        c4832McO2.A04 = str;
        c4832McO2.A03 = num;
        c4832McO2.A02 = c4366MMs;
        c4832McO2.A07 = yod;
        c4832McO2.A0A = z3;
        c4832McO2.A05 = null;
        c4832McO2.A06 = null;
        c4832McO2.A00 = null;
        3Bf r0 = Dhh.A0y(c4832McO2);
        ldg.A03 = r0;
        ldg.A04 = Dhg.A10((5Jf) null, r0);
        5zU viewModelScope = ViewModelKt.getViewModelScope(ldg);
        NIA nia = new NIA(ldg, null, 19);
        1Eu r2 = 1Eu.A00;
        1G9.A06(r2, nia, viewModelScope);
        NIE.A06(ldg, null, r2, ViewModelKt.getViewModelScope(ldg), 18);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ldg;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
