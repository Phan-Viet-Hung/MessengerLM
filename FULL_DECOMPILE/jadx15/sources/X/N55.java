package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N55 implements NT7 {
    public final int $t;
    public final Object A00;
    public final String A01;

    public N55(String str, Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // X.NT7
    public void Edf(Throwable th) {
    }

    @Override // X.NT7
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Object value;
        switch (this.$t) {
            case 0:
                Fragment fragment = (Fragment) this.A00;
                String str = this.A01;
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment);
                3CK r0 = 1GE.A00;
                1G9.A06(1vc.A00, new NHX(fragment, str, null, 25), lifecycleScope);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                InspirationViewModel inspirationViewModel = (InspirationViewModel) ((M8H) this.A00).A01.getValue();
                String str2 = this.A01;
                csz.A0n(str2);
                inspirationViewModel.A06 = EnumC4081MBb.CREATED;
                Yoq yoq = inspirationViewModel.A0F;
                do {
                    value = yoq.getValue();
                } while (!C5134MhY.A01((C5134MhY) value, value, yoq, true));
                1G9.A06(1GE.A00, new NHX(inspirationViewModel, str2, null, 24), ViewModelKt.getViewModelScope(inspirationViewModel));
                break;
            default:
                Fragment fragment2 = (Fragment) this.A00;
                String str3 = this.A01;
                LifecycleCoroutineScope lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(fragment2);
                3CK r1 = 1GE.A00;
                1G9.A06(1vc.A00, new NHX(fragment2, str3, null, 26), lifecycleScope2);
                break;
        }
    }
}
