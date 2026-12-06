package X;

import android.app.Application;
import android.net.Uri;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: X.LCm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1741LCm extends AndroidViewModel {
    public Application A00;
    public FbUserSession A01;
    public 0MK A02;
    public MM7 A03;
    public EYm A04;
    public String A05;
    public Yoq A06;
    public Yoq A07;
    public Yoq A08;
    public 5Jf A09;

    public static final List A00(C1741LCm c1741LCm, List list) {
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2487Lcv c2487Lcv = (C2487Lcv) it.next();
            long j = c2487Lcv.A01;
            String str = c2487Lcv.A0A;
            Uri uri = c2487Lcv.A02;
            String str2 = c2487Lcv.A09;
            String str3 = c2487Lcv.A0B;
            String str4 = c2487Lcv.A06;
            Integer numValueOf = Integer.valueOf(c2487Lcv.A00);
            Integer num = c2487Lcv.A04;
            boolean z = c2487Lcv.A0E;
            18l.A1N(c1741LCm.A02);
            csz.A0n(c1741LCm.A01);
            arrayListA0z.add(new C2488Lcw(uri, c2487Lcv.A03, numValueOf, num, str, str2, str3, str4, null, c2487Lcv.A05, c2487Lcv.A0D, c2487Lcv.A0C, c2487Lcv.A08, j, z));
        }
        return arrayListA0z;
    }

    public final void A01(LifecycleOwner lifecycleOwner) {
        Object value;
        boolean z;
        String str;
        List list;
        List list2;
        Yoq yoq = this.A07;
        do {
            value = yoq.getValue();
            C2509LdK c2509LdK = (C2509LdK) value;
            z = c2509LdK.A04;
            str = c2509LdK.A00;
            list = c2509LdK.A01;
            list2 = c2509LdK.A02;
            csz.A0g(list);
            csz.A0h(list2);
        } while (!yoq.AYl(value, new C2509LdK(str, list, list2, true, z)));
        1G9.A06(1EX.A00(), new NI9(lifecycleOwner, this, null, 4), ViewModelKt.getViewModelScope(this));
    }

    public final void A02(LifecycleOwner lifecycleOwner, String str) {
        Object value;
        boolean z;
        boolean z2;
        String str2;
        List list;
        csz.A0n(str);
        String strA12 = 4HW.A12(str);
        if (strA12.length() <= 0 || strA12.equals(this.A05)) {
            return;
        }
        this.A05 = 4HW.A12(str);
        5Jf r0 = this.A09;
        if (r0 != null && r0.Dta()) {
            5Jf r1 = this.A09;
            if (r1 != null) {
                r1.AUe((CancellationException) null);
            }
            this.A09 = null;
        }
        L8B l8b = L8B.A05;
        String str3 = this.A05;
        String str4 = L8B.A00;
        if (!(str3 == null ? "" : str3).equals(str4)) {
            l8b.A04(0Rv.A0C, str4);
            L8B.A00 = str3;
            L8B.A00(283779930);
        }
        Yoq yoq = this.A08;
        do {
            value = yoq.getValue();
            C2510LdL c2510LdL = (C2510LdL) value;
            z = c2510LdL.A03;
            z2 = c2510LdL.A04;
            str2 = c2510LdL.A00;
            list = c2510LdL.A01;
            csz.A0h(list);
        } while (!yoq.AYl(value, new C2510LdL(str2, list, true, z, z2)));
        this.A09 = 1G9.A04(1EX.A00(), new Fak(lifecycleOwner, this, str, (5Bx) null, 0), ViewModelKt.getViewModelScope(this));
    }
}
