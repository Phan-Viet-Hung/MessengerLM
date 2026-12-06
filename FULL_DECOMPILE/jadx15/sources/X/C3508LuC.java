package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LuC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3508LuC extends 1NX {
    public static final long A03 = 2J6.A0J();
    public String A00;
    public List A01;
    public java.util.Map A02;

    public C3508LuC(String str, List list, java.util.Map map) {
        18m.A1A(str, list, map);
        this.A00 = str;
        this.A01 = list;
        this.A02 = map;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r37) throws 0S4 {
        2JS r30 = Fv3.A0r(r37, 0);
        20X r3 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        List list = this.A01;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            Fqo fqoA03 = 8f3.A03((Uri) obj, this.A02);
            ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
            1Rt r1 = Fv4.A0S(r3, A03);
            if (i > 0) {
                r1 = 2H1.A0I(r1, Fv6.A0u(-4));
            }
            arrayListA0z.add(new GZk((ColorFilter) null, (Drawable) null, scaleType, (InterfaceC6733NTb) null, (8f6) null, fqoA03, (1Jx) null, r1, (MC9) null, (CharSequence) null, (Object) null, "MetaAIConnectorCardHeader", (Function1) null, 0, true, false, true, false, false));
            i = i2;
        }
        String str = this.A00;
        MGV mgv = MGV.A03;
        MGY mgy = MGY.A2d;
        Float fA0d = 7Bs.A0d();
        1Rt r8 = 2QL.A0Q(r3, (1S9) null, fA0d, fA0d, (Float) null);
        if (!list.isEmpty()) {
            r8 = 2H1.A0T(r8, Fv5.A0t());
        }
        arrayListA0z.add(new C3489Ltt(null, null, r8, 1QN.A07, null, 1RT.A03, mgy, mgv, GqK.A00, str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        return new 2JV(r3, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r30, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
