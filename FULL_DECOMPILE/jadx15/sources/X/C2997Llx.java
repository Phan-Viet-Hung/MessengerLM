package X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Llx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2997Llx extends 1NX {
    public FbUserSession A00;
    public MLU A01;
    public MigColorScheme A02;
    public Function0 A03;
    public Function1 A04;
    public boolean A05;

    public 1Jx render(2Gk r30) {
        List listSingletonList;
        csz.A0q(r30, 0);
        1PS r7 = r30.A0D;
        5op r6 = 5aS.A04(r7);
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        r6.A24(interfaceC6707NSb);
        r6.A28(new C5797Mvh(this, 3));
        MigColorScheme migColorScheme = this.A02;
        r6.A26(migColorScheme);
        r6.A27(1i2.A06);
        r6.A0M();
        5aS r0 = r6.A01;
        r0.A0E = false;
        r6.A2B(false);
        r0.A0H = true;
        2JS r23 = 2JS.A04;
        20X r13 = 1Rt.A02;
        1Rz r2 = Fv3.A0a();
        r2.A00(2ZU.A00(C5176MiH.A01.A04(r7.A0B, interfaceC6707NSb, MCR.RingBold, null), ImageView.ScaleType.FIT_XY, Fv6.A0Q(2H1.A09(2H1.A0E(r13, 2ZT.A06(r30)), 2ZT.A06(r30)), 2ZT.A07(r30)), true));
        2Qm r1 = Fv3.A0h(r7, migColorScheme, 0);
        Fv4.A1T(r1, r30, 2132039647);
        r1.A29();
        r1.A2U(true);
        r1.A1z(true);
        r1.A27();
        Fv5.A1W(r2, r1);
        r6.A25(new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r23, (2JR) null, (5tT) null, (String) null, r2.A00, false));
        if (this.A05) {
            int i = 4zs.A00;
            55h r3 = new 55h(2ZT.A0I(r30, 2132023806));
            r3.A00 = ((1zx) 195.A02(98841)).A04(1i4.A2d);
            r3.A00(migColorScheme);
            r3.A06 = new C5792Mvc(this, 3);
            listSingletonList = Collections.singletonList(new 4sW(r3));
        } else {
            listSingletonList = QJa.A00;
        }
        r6.A2A(listSingletonList);
        return r6.A23();
    }
}
