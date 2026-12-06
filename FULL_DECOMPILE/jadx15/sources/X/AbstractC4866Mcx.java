package X;

import android.graphics.drawable.Drawable;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.Mcx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4866Mcx {
    public static final FDSText A00(1js r5, String str, boolean z) {
        return new FDSText(r5, null, z ? 5Hc.A07 : 5Hc.A06, null, null, str);
    }

    public static final 2JV A01(4MF r16, 1kA r17, EnumC4092MBm enumC4092MBm, C2396LbJ c2396LbJ, C2397LbK c2397LbK, 65P r21, 2Vu r22, 9A6 r23, String str, Function0 function0, Function0 function1, Function1 function2, fum fumVar, fum fumVar2, Function3 function3, boolean z, boolean z2) {
        Object objG0G;
        Fv6.A17(0, r21, c2397LbK, c2396LbJ);
        csz.A0h(r23);
        csz.A0j(r16);
        csz.A0m(r17);
        csz.A0d(r22);
        NTL ntl = r17.A00;
        if (ntl.E2A()) {
            1Rt r12 = 2Jv.A09(2Jv.A07(20Y.A0T(20Y.A0g(20Y.A02(fumVar2 != null ? (Drawable) fumVar2.invoke(r23, enumC4092MBm) : null, 2H1.A0V(2H1.A0U(1Rt.A02, AbstractC1603L6w.A0W(r16, 69D.A10)), AbstractC1603L6w.A0W(r16, 69D.A19))), z), c2397LbK.A02), str), "android.widget.TabWidget");
            if (z2) {
                r12 = 2H1.A0I(r12, AbstractC1603L6w.A0W(r16, 69D.A0X));
            }
            2JS r18 = 2JS.A04;
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(A00(c2396LbJ.A02, c2397LbK.A01, z));
            objG0G = new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } else {
            objG0G = ntl.G0G("sub_navigation_bar_create_tab_with_stateful_background", new fbw(r16, r17, enumC4092MBm, c2396LbJ, c2397LbK, r21, r22, r23, function0, function1, function2, fumVar2, fumVar, function3, str, 0, z, z2));
        }
        return (2JV) objG0G;
    }
}
