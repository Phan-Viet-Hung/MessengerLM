package X;

import android.app.Application;
import android.text.SpannableString;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* JADX INFO: renamed from: X.LCl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1740LCl extends AndroidViewModel {
    public Application A00;
    public FbUserSession A01;
    public 0MK A02;
    public MM7 A03;
    public MigColorScheme A04;
    public Yoq A05;
    public Yoq A06;

    public static final void A00(C1740LCl c1740LCl) {
        18l.A1N(c1740LCl.A02);
    }

    public final void A01() {
        Object value;
        C2442Lc9 c2442Lc9;
        MM7 mm7 = this.A03;
        mm7.A02.A03();
        mm7.A01.A00 = null;
        Yoq yoq = this.A06;
        do {
            value = yoq.getValue();
            C2442Lc9 c2442Lc10 = (C2442Lc9) value;
            QJa qJa = QJa.A00;
            String str = c2442Lc10.A02;
            String str2 = c2442Lc10.A01;
            boolean z = c2442Lc10.A08;
            boolean z2 = c2442Lc10.A07;
            boolean z3 = c2442Lc10.A0B;
            boolean z4 = c2442Lc10.A0A;
            boolean z5 = c2442Lc10.A09;
            SpannableString spannableString = c2442Lc10.A00;
            boolean z6 = c2442Lc10.A04;
            boolean z7 = c2442Lc10.A06;
            csz.A0q(str, 0);
            csz.A0o(str2);
            c2442Lc9 = new C2442Lc9();
            c2442Lc9.A02 = str;
            c2442Lc9.A01 = str2;
            c2442Lc9.A08 = z;
            c2442Lc9.A07 = z2;
            c2442Lc9.A0B = z3;
            c2442Lc9.A0A = z4;
            c2442Lc9.A09 = z5;
            c2442Lc9.A00 = spannableString;
            c2442Lc9.A05 = false;
            c2442Lc9.A04 = z6;
            c2442Lc9.A06 = z7;
            c2442Lc9.A03 = qJa;
        } while (!AbstractC1600L6t.A1a(value, c2442Lc9, yoq));
    }

    public final void A02(LifecycleOwner lifecycleOwner) {
        Object value;
        C2442Lc9 c2442Lc9;
        Yoq yoq = this.A06;
        do {
            value = yoq.getValue();
            C2442Lc9 c2442Lc10 = (C2442Lc9) value;
            String str = c2442Lc10.A02;
            String str2 = c2442Lc10.A01;
            boolean z = c2442Lc10.A08;
            boolean z2 = c2442Lc10.A07;
            boolean z3 = c2442Lc10.A0B;
            boolean z4 = c2442Lc10.A0A;
            boolean z5 = c2442Lc10.A09;
            SpannableString spannableString = c2442Lc10.A00;
            boolean z6 = c2442Lc10.A04;
            boolean z7 = c2442Lc10.A06;
            List list = c2442Lc10.A03;
            csz.A0n(str);
            csz.A0q(str2, 1);
            csz.A0e(list);
            c2442Lc9 = new C2442Lc9();
            c2442Lc9.A02 = str;
            c2442Lc9.A01 = str2;
            c2442Lc9.A08 = z;
            c2442Lc9.A07 = z2;
            c2442Lc9.A0B = z3;
            c2442Lc9.A0A = z4;
            c2442Lc9.A09 = z5;
            c2442Lc9.A00 = spannableString;
            c2442Lc9.A05 = true;
            c2442Lc9.A04 = z6;
            c2442Lc9.A06 = z7;
            c2442Lc9.A03 = list;
        } while (!AbstractC1600L6t.A1a(value, c2442Lc9, yoq));
        1G9.A07(new NI9(lifecycleOwner, this, null, 3), ViewModelKt.getViewModelScope(this));
    }
}
