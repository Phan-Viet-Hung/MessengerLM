package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mqp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5496Mqp implements ViewModelProvider.Factory {
    public Application A00;
    public C5335Mmf A01;
    public AiStudioHomeParams A02;

    public ViewModel create(Class cls) {
        Application application = this.A00;
        AiStudioHomeParams aiStudioHomeParams = this.A02;
        C5335Mmf c5335Mmf = this.A01;
        Fv6.A1X(application, aiStudioHomeParams, c5335Mmf);
        C1737LCi c1737LCi = new C1737LCi(application);
        c1737LCi.A00 = application;
        c1737LCi.A02 = aiStudioHomeParams;
        c1737LCi.A01 = c5335Mmf;
        c1737LCi.A03 = 4HW.A18();
        1Rt r4 = Fv6.A0R(1Rt.A02, 2J6.A0H());
        MEK mek = MEK.Initial;
        huj hujVar = huj.A01;
        C4808Mc0 c4808Mc0 = new C4808Mc0();
        c4808Mc0.A02 = mek;
        c4808Mc0.A04 = hujVar;
        c4808Mc0.A03 = hujVar;
        c4808Mc0.A00 = 0;
        c4808Mc0.A05 = true;
        c4808Mc0.A01 = r4;
        3Bf r0 = Dhh.A0y(c4808Mc0);
        c1737LCi.A04 = r0;
        c1737LCi.A05 = Dhg.A10((5Jf) null, r0);
        5zU viewModelScope = ViewModelKt.getViewModelScope(c1737LCi);
        NIE nieA04 = NIE.A04(c1737LCi, null, 14);
        1Eu r2 = 1Eu.A00;
        1G9.A06(r2, nieA04, viewModelScope);
        NIE.A06(c1737LCi, null, r2, ViewModelKt.getViewModelScope(c1737LCi), 15);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1737LCi;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
