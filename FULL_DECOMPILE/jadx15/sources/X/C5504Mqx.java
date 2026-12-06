package X;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.messaging.contextualtask.model.ContextualTaskParams;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mqx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5504Mqx implements ViewModelProvider.Factory {
    public Context A00;
    public LifecycleCoroutineScope A01;
    public InterfaceC6707NSb A02;
    public ContextualTaskParams A03;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public ViewModel create(Class cls) throws 0Up {
        ContextualTaskParams contextualTaskParams = this.A03;
        LifecycleCoroutineScope lifecycleCoroutineScope = this.A01;
        Context context = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A02;
        csz.A0q(contextualTaskParams, 0);
        7Bs.A17(1, lifecycleCoroutineScope, context, interfaceC6707NSb);
        LDL ldl = new LDL();
        ldl.A02 = interfaceC6707NSb;
        ldl.A03 = contextualTaskParams;
        ldl.A01 = lifecycleCoroutineScope;
        ldl.A00 = context;
        ldl.A04 = "IMPLEMENTATION";
        String str = contextualTaskParams.A05;
        C4733Mal c4733Mal = new C4733Mal();
        c4733Mal.A00 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        3Bf r0 = Dhg.A11(new C5141Mhg(C4991Mf0.A00, C6157N4k.A00, c4733Mal, str, null, 0));
        ldl.A06 = r0;
        ldl.A07 = r0;
        LDL.A01(contextualTaskParams.A03, ldl);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ldl;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
