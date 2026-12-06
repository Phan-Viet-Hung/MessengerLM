package X;

import android.app.Application;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.shared.modelselection.data.ModelSelectionRepository;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mqz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5506Mqz implements ViewModelProvider.Factory {
    public long A00;
    public Application A01;
    public LifecycleCoroutineScope A02;
    public InterfaceC6707NSb A03;

    public ViewModel create(Class cls) {
        Object value;
        C4763MbF c4763MbF;
        LifecycleCoroutineScope lifecycleCoroutineScope = this.A02;
        ModelSelectionRepository modelSelectionRepository = new ModelSelectionRepository(this.A03, ModelSelectionRepository.A01(this.A01));
        Long lValueOf = Long.valueOf(this.A00);
        csz.A0n(lifecycleCoroutineScope);
        LD7 ld7 = new LD7();
        ld7.A00 = lifecycleCoroutineScope;
        ld7.A01 = modelSelectionRepository;
        QJa qJa = QJa.A00;
        C4763MbF c4763MbF2 = new C4763MbF();
        c4763MbF2.A01 = qJa;
        c4763MbF2.A00 = lValueOf;
        3Bf r4 = Dhh.A0y(c4763MbF2);
        ld7.A02 = r4;
        ld7.A03 = r4;
        do {
            value = r4.getValue();
            List listA04 = ld7.A01.A04();
            Long l = ((C4763MbF) value).A00;
            c4763MbF = new C4763MbF();
            c4763MbF.A01 = listA04;
            c4763MbF.A00 = l;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } while (!r4.AYl(value, c4763MbF));
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ld7;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
