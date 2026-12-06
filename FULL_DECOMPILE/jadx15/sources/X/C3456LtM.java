package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSButtonGroup;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LtM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3456LtM extends 1NX {
    public static final CallerContext A0B = CallerContext.A0A("MarketplaceBannerMarkAsShippedInterstitialBottomSheetComponent");
    public View.OnClickListener A00;
    public 0YG A01;
    public FbUserSession A02;
    public 37K A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;

    public 1Jx render(2Gk r21) {
        20X r10 = Fv3.A0S(r21, 0);
        ArrayList arrayListA0z = 001.A0z();
        1PS r0 = r21.A0D;
        C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r0);
        String strA0y = 4HW.A0y(r0.A04(), this.A05, 2132027876);
        if (strA0y == null) {
            ((AbstractC5347Mmr) c1826LGsA0I).A00 = true;
        }
        c1826LGsA0I.A06 = strA0y;
        C5174MiE c5174MiEA0K = AbstractC5347Mmr.A0K(c1826LGsA0I, MEL.BODY3);
        c5174MiEA0K.A02(1js.A2C);
        AbstractC5347Mmr.A0a(c1826LGsA0I, c5174MiEA0K, MDF.A02);
        2J8 r1 = 2J8.A02;
        2QH r9 = 2QH.A03;
        c1826LGsA0I.A0X(r1, ANR.A01(r9));
        LH3.A09(A0B, c1826LGsA0I, arrayListA0z);
        String strA0I = 2ZT.A0I(r21, 2132027875);
        Integer num = 0Rv.A00;
        arrayListA0z.add(new FDSButtonGroup(C2497Ld8.A00(num, strA0I, C6616NOn.A02(r21, this, 74), true, false), C2497Ld8.A00(0Rv.A0Y, 2ZT.A0I(r21, 2132027874), C6616NOn.A02(r21, this, 75), true, false), (C1836LHj) AbstractC1610L7d.A0B(C1836LHj.A00, 1S9.A08(r9), 1S9.A08(r9), 1S9.A08(2QH.A06)), 0Rv.A0C, num, num));
        return new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
