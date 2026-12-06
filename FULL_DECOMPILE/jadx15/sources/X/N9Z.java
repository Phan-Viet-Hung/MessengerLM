package X;

import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N9Z implements Runnable {
    public static final String __redex_internal_original_name = "DeterministicThreadFragment$onViewCreated$3";
    public final /* synthetic */ C4015M8m A00;

    public N9Z(C4015M8m c4015M8m) {
        this.A00 = c4015M8m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4015M8m c4015M8m = this.A00;
        if (!c4015M8m.isAdded() || DeterministicThreadAIViewModel.A01(c4015M8m.A05).A03) {
            return;
        }
        C4015M8m.A06(c4015M8m, false);
    }
}
