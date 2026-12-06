package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mqv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5502Mqv implements ViewModelProvider.Factory {
    public Application A00;
    public C5335Mmf A01;
    public AiStudioHomeParams A02;
    public MLE A03;

    public ViewModel create(Class cls) {
        Application application = this.A00;
        AiStudioHomeParams aiStudioHomeParams = this.A02;
        C5335Mmf c5335Mmf = this.A01;
        MLE mle = this.A03;
        Fv7.A1X(application, aiStudioHomeParams, c5335Mmf, mle);
        C1739LCk c1739LCk = new C1739LCk(application);
        c1739LCk.A00 = application;
        c1739LCk.A02 = aiStudioHomeParams;
        c1739LCk.A01 = c5335Mmf;
        c1739LCk.A03 = mle;
        3Bf r0 = 3Bd.A00(C5153Mhs.A00(mle.A01, null, 0, 0, 0, 0, 479, 001.A1W(aiStudioHomeParams.A04, EnumC4098MBs.HYBRID)));
        c1739LCk.A04 = r0;
        c1739LCk.A05 = Dhg.A10((5Jf) null, r0);
        1Eu r3 = NIE.A03(c1739LCk, ViewModelKt.getViewModelScope(c1739LCk), 12);
        NIE.A06(c1739LCk, null, r3, ViewModelKt.getViewModelScope(c1739LCk), 13);
        1G9.A06(r3, new NHW(c1739LCk, null, 7, false), ViewModelKt.getViewModelScope(c1739LCk));
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1739LCk;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
