package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.viewer.activenowmidcard.component.ActiveNowFooterColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LoS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3152LoS extends 1NX {
    public int A00;
    public FbUserSession A01;
    public 1Rt A02;
    public MigColorScheme A03;
    public List A04;
    public Function0 A05;
    public Function1 A06;
    public Function1 A07;
    public Function1 A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    public 1Jx render(2Gk r46) {
        csz.A0q(r46, 0);
        r46.A09(1973919614, 0);
        try {
            MigColorScheme migColorScheme = this.A03;
            ActiveNowFooterColorScheme activeNowFooterColorScheme = (ActiveNowFooterColorScheme) C1629L7w.A01(r46, this, new Object[]{migColorScheme}, 147);
            r46.A07();
            r46.A09(1973919615, 0);
            Function1 function1A02 = C6614NOl.A02(r46, this, 154);
            r46.A09(1973919616, 0);
            Function1 function1A03 = C6614NOl.A02(r46, this, 155);
            r46.A09(1973919617, 0);
            Function1 function1A04 = C6614NOl.A02(r46, this, 156);
            1Rt r35 = Fv5.A0X(this.A02, migColorScheme);
            ArrayList arrayListA0z = 001.A0z();
            20X r3 = 1Rt.A02;
            Float fA0d = 7Bs.A0d();
            1Rt r12 = 20Y.A0W(20Y.A0c(20Y.A0G(2QL.A0Q(r3, (1S9) null, fA0d, fA0d, (Float) null), migColorScheme.BZv()), true), function1A04);
            NPZ npz = new NPZ(this, 0);
            C6616NOn c6616NOnA02 = C6616NOn.A02(function1A02, this, 82);
            long jA07 = ANS.A07();
            arrayListA0z.add(AbstractC5327MmX.A00(r46, r12, null, null, c6616NOnA02, null, null, npz, 2, jA07, jA07, false, true, false, false, true, false));
            if (this.A09) {
                1Rt r8 = 2H1.A0s(Fv5.A0X(r3, migColorScheme), Fv5.A0m(), Fv5.A0l(), Fv5.A0t());
                ArrayList arrayListA0z2 = 001.A0z();
                String strA0I = 2ZT.A0I(r46, 2132030334);
                FbUserSession fbUserSession = this.A01;
                EnumC1667L9i enumC1667L9i = EnumC1667L9i.MEDIA;
                arrayListA0z2.add(new G1v(fbUserSession, (1i4) null, new 2LP((1PS) null, (Function0) null, function1A03), 2H1.A02(r3), 9A8.A03, 8fq.A02, enumC1667L9i, activeNowFooterColorScheme, strA0I, (CharSequence) null, Integer.MIN_VALUE, true));
                arrayListA0z.add(new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            }
            return new 2IP(r35, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r46.A07();
            throw th;
        }
    }
}
