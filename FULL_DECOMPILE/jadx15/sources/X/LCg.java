package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LCg extends AndroidViewModel {
    public Application A00;
    public FbUserSession A01;
    public 0MK A02;
    public MM7 A03;
    public Yoq A04;

    public final void A00(LifecycleOwner lifecycleOwner, String str) {
        Object value;
        C2506LdH c2506LdH;
        Yoq yoq = this.A04;
        do {
            value = yoq.getValue();
            c2506LdH = (C2506LdH) value;
        } while (!yoq.AYl(value, C2506LdH.A00(c2506LdH.A00, true, c2506LdH.A01, c2506LdH.A03)));
        1G9.A07(new C6451NHy(lifecycleOwner, this, str, null, 1), ViewModelKt.getViewModelScope(this));
    }
}
