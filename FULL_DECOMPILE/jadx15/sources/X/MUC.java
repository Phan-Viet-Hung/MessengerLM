package X;

import android.app.Application;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MUC {
    public static final void A00(Application application, LifecycleOwner lifecycleOwner, InterfaceC6707NSb interfaceC6707NSb, EnumC4132MDb enumC4132MDb, Function1 function1) {
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner);
        MetaAINuxRepository metaAINuxRepository = new MetaAINuxRepository(application, interfaceC6707NSb);
        MLR mlr = new MLR();
        mlr.A00 = application;
        mlr.A01 = interfaceC6707NSb;
        mlr.A04 = lifecycleScope;
        mlr.A03 = enumC4132MDb;
        mlr.A02 = metaAINuxRepository;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C3916M4g c3916M4g = C3916M4g.A00;
        if (metaAINuxRepository.A00.getSharedPreferences("MetaAINuxImpressionCache", 0).getBoolean(MetaAINuxRepository.A01(enumC4132MDb), false)) {
            18l.A1V(false, function1);
        } else {
            1G9.A07(new SUB(mlr, (5Bx) null, function1, false), mlr.A04);
        }
    }
}
