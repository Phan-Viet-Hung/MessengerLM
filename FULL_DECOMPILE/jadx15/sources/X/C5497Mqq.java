package X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.promptsheet.creation.impl.data.ThreadPromptSheetAIRepository;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIAskMetaAiViewModel;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mqq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5497Mqq implements ViewModelProvider.Factory {
    public Context A00;
    public InterfaceC6707NSb A01;
    public M9D A02;

    public ViewModel create(Class cls) {
        Context context = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        M9D m9d = this.A02;
        C5328MmY c5328MmY = new C5328MmY(interfaceC6707NSb, m9d.A07, m9d.A04, m9d.A03, m9d.A0A);
        ThreadPromptSheetAIRepository threadPromptSheetAIRepository = new ThreadPromptSheetAIRepository(interfaceC6707NSb);
        C5278Ml5 c5278Ml5 = new C5278Ml5();
        csz.A0n(context);
        DeterministicThreadAIAskMetaAiViewModel deterministicThreadAIAskMetaAiViewModel = new DeterministicThreadAIAskMetaAiViewModel();
        deterministicThreadAIAskMetaAiViewModel.A00 = context;
        deterministicThreadAIAskMetaAiViewModel.A01 = interfaceC6707NSb;
        deterministicThreadAIAskMetaAiViewModel.A05 = m9d;
        deterministicThreadAIAskMetaAiViewModel.A03 = c5328MmY;
        deterministicThreadAIAskMetaAiViewModel.A04 = threadPromptSheetAIRepository;
        deterministicThreadAIAskMetaAiViewModel.A02 = c5278Ml5;
        String str = m9d.A06;
        csz.A0n(str);
        M76 m76 = new M76();
        m76.A00 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C4754Mb6 c4754Mb6 = new C4754Mb6();
        c4754Mb6.A01 = str;
        c4754Mb6.A00 = m76;
        3Bf r0 = Dhh.A0y(c4754Mb6);
        deterministicThreadAIAskMetaAiViewModel.A06 = r0;
        deterministicThreadAIAskMetaAiViewModel.A07 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return deterministicThreadAIAskMetaAiViewModel;
    }

    public /* synthetic */ ViewModel create(5wd r2, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, r2, r3);
    }

    public /* synthetic */ ViewModel create(Class cls, 3CR r3) {
        return ViewModelProvider.Factory.-CC.$default$create(this, cls, r3);
    }
}
