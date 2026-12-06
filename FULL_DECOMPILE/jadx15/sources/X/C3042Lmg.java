package X;

import android.graphics.drawable.GradientDrawable;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lmg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3042Lmg extends 1NX {
    public LifecycleCoroutineScope A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public Note A03;
    public GDF A04;
    public Hn7 A05;
    public boolean A06;

    public 1Jx render(2Gk r44) {
        csz.A0q(r44, 0);
        r44.A09(452462647, 0);
        try {
            2Vu r1 = L75.A01(r44, 149);
            r44.A09(452462648, 0);
            2mN r2 = Fv3.A0X("fade_transition");
            float fA01 = Fv6.A01(r2, 2ae.A00);
            AbstractC1601L6u.A1S(r2, 500);
            2mc.A00(r44, r2);
            20X r5 = Fv3.A0R(r44);
            1Rt r3 = 2QL.A06(r5);
            long jA07 = ANS.A07();
            1Rt r33 = 2H1.A02(2QL.A08(r3, 1S9.A06(jA07)));
            2JS r37 = 2JS.A04;
            ArrayList arrayListA0z = 001.A0z();
            if (this.A06) {
                boolean z = Fv7.A02(r1) > fA01;
                L8W l8wA03 = L8W.A03(r1, 139);
                1Rt r23 = 2H1.A09(2H1.A02(2QL.A08(2QL.A06(r5), 1S9.A06(jA07))), 2J6.A0Q());
                ArrayList arrayListA0z2 = 001.A0z();
                if (z) {
                    int iDCs = this.A02.DCs();
                    1Rt r11 = 2H1.A02(2QL.A06(4bK.A01(r44.A0D, r5, "fade_transition")));
                    long jA0Y = 2J6.A0Y();
                    1Rt r12 = 2QL.A0M(r11, (1S9) null, 1S9.A06(1S9.A04(jA0Y, -1)), 1S9.A06(9221401712017801216L));
                    ArrayList arrayListA0z3 = 001.A0z();
                    arrayListA0z3.add(new 2IP(2H1.A09(2H1.A02(20Y.A02(Fv6.A08(GradientDrawable.Orientation.TOP_BOTTOM, 0, iDCs), r5)), jA0Y), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    1Rt r4 = 2H1.A02(20Y.A0G(r5, iDCs));
                    Float fA0d = 7Bs.A0d();
                    arrayListA0z3.add(new 2IP(2QL.A0Q(r4, (1S9) null, fA0d, fA0d, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    arrayListA0z2.add(new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                }
                MigColorScheme migColorScheme = this.A02;
                FbUserSession fbUserSession = this.A01;
                LifecycleCoroutineScope lifecycleCoroutineScope = this.A00;
                Note note = this.A03;
                GDF gdf = this.A04;
                Hn7 hn7 = this.A05;
                Fv6.A17(0, migColorScheme, fbUserSession, note);
                csz.A0h(gdf);
                GR1 gr1 = new GR1();
                gr1.A02 = migColorScheme;
                gr1.A01 = fbUserSession;
                gr1.A00 = lifecycleCoroutineScope;
                gr1.A03 = note;
                gr1.A04 = gdf;
                gr1.A05 = hn7;
                gr1.A06 = l8wA03;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(gr1);
                arrayListA0z.add(new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            }
            return new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, r37, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r44.A07();
            throw th;
        }
    }
}
