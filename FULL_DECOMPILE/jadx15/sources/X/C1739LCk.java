package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;

/* JADX INFO: renamed from: X.LCk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1739LCk extends AndroidViewModel {
    public Application A00;
    public C5335Mmf A01;
    public AiStudioHomeParams A02;
    public MLE A03;
    public Yoq A04;
    public Fuk A05;

    public static final void A00(C1739LCk c1739LCk, String str, String str2, boolean z) {
        1G9.A07(new Hfw(c1739LCk, str, str2, (5Bx) null, 5, z), ViewModelKt.getViewModelScope(c1739LCk));
    }

    public final int A01() {
        int iOrdinal = this.A02.A04.ordinal();
        if (iOrdinal != 1) {
            return iOrdinal != 3 ? 6 : 3;
        }
        return 10;
    }
}
