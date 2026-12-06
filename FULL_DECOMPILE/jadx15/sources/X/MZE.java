package X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZE {
    public void A00(View view, View view2, Function1 function1) {
        int i;
        csz.A0q(view2, 1);
        Integer num = 0Rv.A00;
        N0A n0a = N0A.A00;
        C5314MmH c5314MmH = new C5314MmH();
        c5314MmH.A03 = null;
        c5314MmH.A04 = null;
        c5314MmH.A00 = null;
        c5314MmH.A02 = null;
        c5314MmH.A06 = null;
        c5314MmH.A05 = num;
        c5314MmH.A01 = n0a;
        function1.invoke(c5314MmH);
        7lk r5 = (7lk) 190.A04(18l.A08(view2), 82039);
        18w r3 = 18w.A00(114706);
        NR5 nr5 = c5314MmH.A01;
        if (csz.areEqual(nr5, N09.A00)) {
            i = -2;
        } else if (csz.areEqual(nr5, N0B.A00)) {
            i = -1;
        } else if (csz.areEqual(nr5, n0a)) {
            i = 0;
        } else {
            if (!(nr5 instanceof N08)) {
                throw 18k.A1A();
            }
            i = ((N08) nr5).A00;
        }
        MigColorScheme migColorScheme = (MigColorScheme) r3.get();
        CharSequence charSequence = c5314MmH.A03;
        if (charSequence == null) {
            charSequence = "";
        }
        r5.A00(new ViewOnClickListenerC5443Mpy(c5314MmH, 36), view2, view, migColorScheme, (X1x) null, charSequence, c5314MmH.A02, i, 1, false);
    }
}
