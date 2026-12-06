package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LkJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2895LkJ extends 1NX {
    public 1Rt A00;
    public String A01;
    public List A02;
    public java.util.Map A03;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r47) throws 0S4 {
        csz.A0q(r47, 0);
        long jA0J = 2J6.A0J();
        List list = this.A02;
        boolean zIsEmpty = list.isEmpty();
        2JS r40 = 2JS.A04;
        1Rt r6 = this.A00;
        long jA09 = 2J6.A09();
        1Rt r35 = 2H1.A0V(r6, 1S9.A06(jA09));
        ArrayList arrayListA0z = 001.A0z();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            Fqo fqoA03 = 8f3.A03((Uri) obj, this.A03);
            ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
            1Rt r7 = Fv4.A0S(1Rt.A02, jA0J);
            if (i > 0) {
                r7 = 2H1.A0I(r7, Fv6.A0u(-4));
            }
            arrayListA0z.add(new GZk((ColorFilter) null, (Drawable) null, scaleType, (InterfaceC6733NTb) null, (8f6) null, fqoA03, (1Jx) null, r7, (MC9) null, (CharSequence) null, (Object) null, "CalendarHeaderComponent", (Function1) null, 0, true, false, true, false, false));
            i = i2;
        }
        String str = this.A01;
        MGV mgv = MGV.A05;
        MGY mgy = MGY.A2p;
        1Rt r15 = 2QL.A0Q(1Rt.A02, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        if (!zIsEmpty) {
            r15 = Fv6.A0T(r15, jA09);
        }
        arrayListA0z.add(new C3489Ltt(null, null, r15, 1QN.A07, null, 1RT.A03, mgy, mgv, GqK.A00, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        return new 2JV(r35, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r40, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
