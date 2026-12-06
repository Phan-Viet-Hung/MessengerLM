package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIAskMetaAiViewModel;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8Y extends AbstractC3907M3x {
    public static final String __redex_internal_original_name = "DeterministicThreadAskMetaAiFragment";
    public final 0V3 A00;

    public M8Y() {
        C6563NMl c6563NMlA03 = C6563NMl.A03(this, 43);
        0V3 r3 = C6563NMl.A01(0Rv.A0C, C6563NMl.A03(this, 40), 41);
        this.A00 = AbstractC1602L6v.A0R(r3, C6563NMl.A03(r3, 42), c6563NMlA03, 18k.A1D(DeterministicThreadAIAskMetaAiViewModel.class), 10);
    }

    public static final M8Y A01(Fragment fragment) {
        M8Y m8y;
        csz.A0n(fragment);
        Fragment fragment2 = fragment.mParentFragment;
        if (!(fragment2 instanceof M8Y) || (m8y = (M8Y) fragment2) == null) {
            throw 001.A0Q("Parent fragment must be DeterministicThreadAskMetaAiFragment");
        }
        return m8y;
    }

    @Override // X.AbstractC1735LCe
    public void onDestroy() {
        int iA02 = 05s.A02(1974780772);
        C5278Ml5.A02(((DeterministicThreadAIAskMetaAiViewModel) this.A00.getValue()).A02, (short) 477);
        super.onDestroy();
        05s.A08(-391378068, iA02);
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        AbstractC5296Mlq.A02(null, this, C3993M7q.class, true);
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        NIF nif = new NIF(this, null, 34);
        1Eu r6 = 1Eu.A00;
        1G9.A06(r6, nif, lifecycleScope);
        DeterministicThreadAIAskMetaAiViewModel deterministicThreadAIAskMetaAiViewModel = (DeterministicThreadAIAskMetaAiViewModel) this.A00.getValue();
        C5278Ml5 c5278Ml5 = deterministicThreadAIAskMetaAiViewModel.A02;
        M9D m9d = deterministicThreadAIAskMetaAiViewModel.A05;
        boolean z = m9d.A0A;
        String str = m9d.A07;
        String str2 = m9d.A04;
        Integer num = m9d.A01;
        csz.A0q(str, 1);
        csz.A0f(str2);
        csz.A0g(num);
        int iA00 = 0QM.A00();
        c5278Ml5.A00 = iA00;
        QuickPerformanceLogger quickPerformanceLogger = c5278Ml5.A03;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerStart(814298364, iA00);
        }
        c5278Ml5.A02 = true;
        c5278Ml5.A01 = false;
        C5278Ml5.A01(c5278Ml5, "is_e2ee", String.valueOf(z));
        C5278Ml5.A01(c5278Ml5, "thread_session_id", str);
        C5278Ml5.A01(c5278Ml5, "creation_session_id", str2);
        C5278Ml5.A01(c5278Ml5, "entrypoint", 4HW.A15(iOQ.A00(num)));
        NIF.A06(deterministicThreadAIAskMetaAiViewModel, r6, ViewModelKt.getViewModelScope(deterministicThreadAIAskMetaAiViewModel), 43);
    }
}
