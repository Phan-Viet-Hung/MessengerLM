package X;

import androidx.lifecycle.ViewModel;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LDF extends ViewModel {
    public FbUserSession A00;
    public 19I A01;
    public Yoq A02;
    public Fuk A03;

    public final void A00() {
        Object value;
        C2494Ld2 c2494Ld2;
        Yoq yoq = this.A02;
        do {
            value = yoq.getValue();
            List list = ((C2494Ld2) value).A01;
            csz.A0n(list);
            c2494Ld2 = new C2494Ld2();
            c2494Ld2.A01 = list;
            c2494Ld2.A00 = null;
        } while (!AbstractC1600L6t.A1a(value, c2494Ld2, yoq));
    }

    public final void A01(String str) {
        Object value;
        C2494Ld2 c2494Ld2;
        csz.A0n(str);
        Yoq yoq = this.A02;
        do {
            value = yoq.getValue();
            List list = ((C2494Ld2) value).A01;
            csz.A0n(list);
            c2494Ld2 = new C2494Ld2();
            c2494Ld2.A01 = list;
            c2494Ld2.A00 = str;
        } while (!AbstractC1600L6t.A1a(value, c2494Ld2, yoq));
    }
}
