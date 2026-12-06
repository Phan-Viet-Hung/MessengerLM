package X;

import android.graphics.Typeface;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lgl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2675Lgl extends 1NX {
    public MigColorScheme A00;
    public String A01;

    public 1Jx render(2Gk r17) {
        1Rt r6 = 2H1.A0m(Fv3.A0S(r17, 0), 1S9.A06(2J6.A0Y()), Fv6.A0t());
        ArrayList arrayListA0z = 001.A0z();
        String str = this.A01;
        long jA0W = 2J6.A0W();
        4Zh r4 = C5053Mg6.A00.A00(this.A00);
        Typeface typeface = Typeface.DEFAULT_BOLD;
        csz.A0b(typeface);
        csz.A0q(str, 0);
        C3656Lwc c3656Lwc = new C3656Lwc();
        c3656Lwc.A03 = str;
        c3656Lwc.A00 = jA0W;
        c3656Lwc.A01 = typeface;
        c3656Lwc.A02 = r4;
        c3656Lwc.A04 = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3656Lwc);
        return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
