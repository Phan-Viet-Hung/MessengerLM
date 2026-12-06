package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lj9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2823Lj9 extends 1NX {
    public 7HS A00;
    public CharSequence A01;
    public CharSequence A02;

    public 1Jx render(2Gk r43) {
        csz.A0q(r43, 0);
        InterfaceC7005Nba interfaceC7005NbaA01 = AbstractC5253Mkf.A01(r43);
        r43.A09(-710700817, 0);
        try {
            Drawable drawableA00 = AbstractC5189MiZ.A00(r43, C6568NMq.A01(r43, this, 57), new Object[]{this.A00});
            20X r6 = 1Rt.A02;
            1Rt r30 = 2H1.A0d(r6, Fv7.A0w(interfaceC7005NbaA01.FvB(MGX.A1P)), 1S9.A06(2J6.A09()));
            ArrayList arrayListA0z = 001.A0z();
            AbstractC1601L6u.A1E(drawableA00, ImageView.ScaleType.CENTER_INSIDE, Fv4.A0S(r6, 2J6.A0K()), arrayListA0z);
            1Rt r32 = 2QL.A04(2H1.A0J(r6, Fv5.A0l()));
            ArrayList arrayListA0z2 = 001.A0z();
            CharSequence charSequence = this.A02;
            if (charSequence != null) {
                MGV mgv = MGV.A0d;
                arrayListA0z2.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A09, mgv, C4035M9g.A00(2J6.A07()), charSequence, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            }
            CharSequence charSequence2 = this.A01;
            MGV mgv2 = MGV.A0A;
            arrayListA0z2.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A09, mgv2, C4035M9g.A00(2J6.A07()), charSequence2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            arrayListA0z.add(new 2IP(r32, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2JV(r30, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r43.A07();
            throw th;
        }
    }
}
