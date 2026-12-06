package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LgE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2642LgE extends 1NX {
    public MMy A00;

    public 1Jx render(2Gk r42) {
        csz.A0q(r42, 0);
        InterfaceC7005Nba interfaceC7005NbaA01 = AbstractC5253Mkf.A01(r42);
        int i = 0;
        r42.A09(1488870855, 0);
        try {
            MMy mMy = this.A00;
            Drawable drawableA02 = AbstractC5189MiZ.A02(r42, C6570NMs.A00(r42, this, 159), new Object[]{null});
            20X r5 = Fv3.A0R(r42);
            1Rt r30 = 2H1.A0H(r5, Fv7.A0w(interfaceC7005NbaA01.FvB(MGX.A1P)));
            ArrayList arrayListA0z = 001.A0z();
            if (drawableA02 != null) {
                AbstractC1601L6u.A1E(drawableA02, ImageView.ScaleType.CENTER_INSIDE, 2QL.A05(2H1.A0E(r5, 2J6.A0K())), arrayListA0z);
                i = 12;
            }
            long jA04 = Fv3.A04(i);
            1QN r11 = drawableA02 == null ? 1QN.A01 : 1QN.A07;
            1Rt r6 = 2QL.A04(2H1.A0J(r5, 1S9.A06(jA04)));
            ArrayList arrayListA0z2 = 001.A0z();
            String str = mMy.A00;
            arrayListA0z2.add(new C3489Ltt(null, null, null, r11, null, 1RT.A03, MGY.A09, MGV.A0A, GqK.A00, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            arrayListA0z.add(new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2JV(r30, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r42.A07();
            throw th;
        }
    }
}
