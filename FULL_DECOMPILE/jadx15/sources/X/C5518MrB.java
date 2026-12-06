package X;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.task.core.data.TaskRepository;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.metaai.task.service.TaskNetworkService;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MrB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5518MrB implements ViewModelProvider.Factory {
    public Context A00;
    public LifecycleCoroutineScope A01;
    public InterfaceC6707NSb A02;
    public C5175MiF A03;

    public static C5308Mm6 A00() {
        C5287MlS c5287MlS = new C5287MlS(null, null, new C1655L8w(54), new C1655L8w(55));
        C5308Mm6 c5308Mm6 = new C5308Mm6();
        c5308Mm6.A05 = null;
        c5308Mm6.A02 = null;
        c5308Mm6.A01 = null;
        c5308Mm6.A07 = null;
        c5308Mm6.A06 = null;
        c5308Mm6.A03 = null;
        c5308Mm6.A04 = null;
        c5308Mm6.A00 = c5287MlS;
        c5308Mm6.A09 = false;
        c5308Mm6.A08 = false;
        return c5308Mm6;
    }

    public ViewModel create(Class cls) {
        InterfaceC6707NSb interfaceC6707NSb = this.A02;
        C5175MiF c5175MiF = this.A03;
        LifecycleCoroutineScope lifecycleCoroutineScope = this.A01;
        if (TaskViewModel.A0D == null) {
            TaskViewModel.A0D = Dhh.A0y(A00());
        }
        if (TaskViewModel.A0C == null) {
            TaskViewModel.A0C = 3Bd.A00(N7I.A00);
        }
        3Bf r4 = TaskViewModel.A0D;
        if (r4 == null) {
            r4 = Dhh.A0y(A00());
        }
        3Bf r8 = TaskViewModel.A0C;
        if (r8 == null) {
            r8 = 3Bd.A00(N7I.A00);
        }
        TaskNetworkService taskNetworkService = new TaskNetworkService(interfaceC6707NSb);
        TaskRepository taskRepository = new TaskRepository();
        taskRepository.A00 = interfaceC6707NSb;
        taskRepository.A01 = taskNetworkService;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        0Iz r1 = 4ac.A00(interfaceC6707NSb);
        C4756Mb8 c4756Mb8A00 = AbstractC4530MTh.A00(interfaceC6707NSb, c5175MiF.A01);
        C5030Mfh c5030Mfh = new C5030Mfh();
        c5030Mfh.A02 = c5175MiF;
        c5030Mfh.A00 = r1;
        c5030Mfh.A01 = c4756Mb8A00;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        iQX iqx = new iQX();
        csz.A0g(r4);
        csz.A0h(r8);
        TaskViewModel taskViewModel = new TaskViewModel();
        taskViewModel.A01 = interfaceC6707NSb;
        taskViewModel.A04 = c5175MiF;
        taskViewModel.A00 = lifecycleCoroutineScope;
        taskViewModel.A07 = r4;
        taskViewModel.A06 = r8;
        taskViewModel.A03 = taskRepository;
        taskViewModel.A02 = c5030Mfh;
        taskViewModel.A05 = iqx;
        taskViewModel.A09 = r4;
        taskViewModel.A08 = r8;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return taskViewModel;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
