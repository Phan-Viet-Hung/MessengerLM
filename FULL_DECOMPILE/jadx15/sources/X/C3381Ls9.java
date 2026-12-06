package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSButtonGroup;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ls9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3381Ls9 extends 1NX {
    public static final CallerContext A06 = CallerContext.A0A("MarketplaceBannerMarkAsPaidInterstitialBottomSheetComponent");
    public View.OnClickListener A00;
    public FbUserSession A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public 1Jx render(2Gk r25) {
        csz.A0q(r25, 0);
        r25.A09(-1146952982, 0);
        try {
            L75 l75A04 = L75.A04(40);
            Object[] objArr = 1OA.A00;
            Object value = ANR.A0U(r25, l75A04, objArr).getValue();
            r25.A09(-1146952981, 0);
            2Vu r7 = ANR.A0U(r25, C1629L7w.A03(value, 134), objArr);
            20X r10 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            1PS r0 = r25.A0D;
            C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r0);
            String strA0y = 4HW.A0y(r0.A04(), this.A02, 2132027867);
            if (strA0y == null) {
                ((AbstractC5347Mmr) c1826LGsA0I).A00 = true;
            }
            c1826LGsA0I.A06 = strA0y;
            C5174MiE c5174MiEA0K = AbstractC5347Mmr.A0K(c1826LGsA0I, MEL.BODY3);
            c5174MiEA0K.A02(1js.A2C);
            AbstractC5347Mmr.A0a(c1826LGsA0I, c5174MiEA0K, MDF.A02);
            2J8 r5 = 2J8.A02;
            2QH r8 = 2QH.A03;
            c1826LGsA0I.A0X(r5, ANR.A01(r8));
            LH3.A09(A06, c1826LGsA0I, arrayListA0z);
            String strA0I = 2ZT.A0I(r25, 2132027866);
            Integer num = 0Rv.A00;
            C4691MZy c4691MZy = new C4691MZy(num, strA0I, L89.A00(r7, this, r25, 38), true, true);
            C2497Ld8 c2497Ld8 = new C2497Ld8();
            c2497Ld8.A00 = c4691MZy;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            C4691MZy c4691MZy2 = new C4691MZy(0Rv.A0Y, 2ZT.A0I(r25, 2132027865), C6616NOn.A02(r25, this, 73), true, true);
            C2497Ld8 c2497Ld9 = new C2497Ld8();
            c2497Ld9.A00 = c4691MZy2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(new FDSButtonGroup(c2497Ld8, c2497Ld9, (C1836LHj) AbstractC1610L7d.A0B(C1836LHj.A00, 1S9.A08(r8), 1S9.A08(r8), 1S9.A08(2QH.A06)), 0Rv.A0C, num, num));
            return new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r25.A07();
            throw th;
        }
    }
}
