package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LhA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2700LhA extends 1NX {
    public M4M A00;
    public Function1 A01;

    public 1Jx render(2Gk r50) {
        String strA12;
        csz.A0q(r50, 0);
        r50.A09(-2145500722, 0);
        try {
            Drawable drawableA00 = AbstractC5189MiZ.A00(r50, C1618L7l.A04(r50, 79), new Object[]{Unit.INSTANCE});
            r50.A09(-2145500721, 0);
            M4M m4m = this.A00;
            String str = m4m.A04;
            Fqo fqo = (Fqo) C1618L7l.A01(r50, this, new Object[]{str}, 78);
            r50.A07();
            2JR r37 = 2JR.A03;
            20X r11 = 1Rt.A02;
            1Rt r31 = C1612L7f.A00(2H1.A0U(Fv5.A0U(2H1.A02(r11), 56), Fv5.A0n()), this, 104);
            ArrayList arrayListA0z = 001.A0z();
            if (str != null) {
                arrayListA0z.add(new TlG((ColorFilter) null, drawableA00, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, 8f6.A05, fqo, (5Tr) null, 2QL.A0Q(Fv5.A0W(r11, 2J6.A0B()), (1S9) null, (Float) null, ANR.A0i(), (Float) null), "RecentChatItemComponent", 0, false, true, false, false));
            }
            Float fA0d = 7Bs.A0d();
            1Rt r39 = Fv6.A0V(2QL.A0Q(r11, (1S9) null, fA0d, (Float) null, (Float) null), 2J6.A0M());
            ArrayList arrayListA0z2 = 001.A0z();
            String str2 = m4m.A02;
            MGV mgv = MGV.A02;
            MGY mgy = MGY.A2d;
            1QN r12 = 1QN.A07;
            1RT r14 = 1RT.A03;
            GqK gqK = GqK.A00;
            arrayListA0z2.add(new C3489Ltt(null, null, r11, r12, null, r14, mgy, mgv, gqK, str2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            String str3 = m4m.A01;
            if (str3 == null || (strA12 = 4HW.A12(str3)) == null) {
                strA12 = "";
            }
            arrayListA0z2.add(new 2IP(AbstractC5346Mmq.A0H(r50, 2QL.A0Q(2H1.A02(Fv5.A0U(2H1.A0T(2QL.A08(AbstractC1601L6u.A0X(r11, new C3489Ltt(null, null, r11, r12, null, r14, MGY.A2p, MGV.A05, gqK, strA12, null, null, null, null, null, 1, 0, 0, false, false, false, false), arrayListA0z2), Fv5.A0t()), Fv6.A0u(50)), 1)), (1S9) null, fA0d, (Float) null, (Float) null), MGY.A05, null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            arrayListA0z.add(new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2JV(r31, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r37, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r50.A07();
            throw th;
        }
    }
}
