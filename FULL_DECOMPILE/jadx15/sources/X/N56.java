package X;

import androidx.lifecycle.ViewModelKt;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N56 implements NT7 {
    public final /* synthetic */ M8G A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public N56(M8G m8g, String str, String str2) {
        this.A00 = m8g;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // X.NT7
    public void Edf(Throwable th) {
    }

    @Override // X.NT7
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        CanvasIcebreakersViewModel canvasIcebreakersViewModel = (CanvasIcebreakersViewModel) this.A00.A01.getValue();
        String str = this.A01;
        String str2 = this.A02;
        csz.A0n(str);
        csz.A0o(str2);
        canvasIcebreakersViewModel.A05 = EnumC4081MBb.CREATED;
        1G9.A06(canvasIcebreakersViewModel.A0B, new C6441NGm(canvasIcebreakersViewModel, str2, str, null, 4), ViewModelKt.getViewModelScope(canvasIcebreakersViewModel));
    }
}
