package X;

import android.content.Context;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSButton;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lgd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2667Lgd extends 1NX {
    public FbUserSession A00;
    public Function0 A01;

    public 1Jx render(2Gk r44) {
        Context contextA06;
        2JS r16 = Fv3.A0r(r44, 0);
        2JR r38 = 2JR.A03;
        20X r5 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        FbUserSession fbUserSession = this.A00;
        MM0 mm0 = (MM0) 1DJ.A06(fbUserSession, 131352);
        boolean zA00 = ((1bz) 1DJ.A06(fbUserSession, 81967)).A00();
        1PS r1 = r44.A0D;
        Context context = r1.A0B;
        if (zA00) {
            contextA06 = 1k7.A02(context);
        } else {
            csz.A0q(context, 0);
            contextA06 = 1k7.A02.A06(context);
        }
        Fv5.A19(2ZT.A0F(r44, mm0.A00()), ImageView.ScaleType.FIT_CENTER, 2H1.A08(2QL.A0Q(r5, (1S9) null, (Float) null, 7Bs.A0d(), (Float) null), 60.0f), arrayListA0z, true);
        C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r1);
        c1826LGsA0I.A06 = 2ZT.A0I(r44, 2132019524);
        c1826LGsA0I.A03 = MEL.HEADLINE3;
        c1826LGsA0I.A0T(true);
        2J8 r14 = 2J8.A02;
        c1826LGsA0I.A0X(r14, 8.0f);
        C5174MiE c5174MiEA00 = C5174MiE.A00();
        1js r9 = 1js.A1h;
        1k9 r12 = 1k7.A02;
        C5224Mk3.A00(c5174MiEA00, r12.A04(contextA06, r9));
        MDF mdf = MDF.A02;
        AbstractC5347Mmr.A0a(c1826LGsA0I, c5174MiEA00, mdf);
        CallerContext callerContext = MV0.A00;
        LH3.A09(callerContext, c1826LGsA0I, arrayListA0z);
        C1826LGs c1826LGsA0I2 = AbstractC5347Mmr.A0I(r1);
        c1826LGsA0I2.A06 = 2ZT.A0I(r44, 2132019523);
        c1826LGsA0I2.A03 = MEL.BODY4;
        LH3.A08(c1826LGsA0I2).A0g(70.0f);
        c1826LGsA0I2.A0X(r14, 6.0f);
        C5174MiE c5174MiEA01 = C5174MiE.A00();
        C5224Mk3.A00(c5174MiEA01, r12.A04(contextA06, 1js.A2C));
        AbstractC5347Mmr.A0a(c1826LGsA0I2, c5174MiEA01, mdf);
        LH3.A09(callerContext, c1826LGsA0I2, arrayListA0z);
        1Rt r28 = 2QL.A0R(2H1.A0D(2H1.A0G(r5, 1S9.A05(8.0f)), 2J6.A0c(120.0f)), r16);
        ArrayList arrayListA0z2 = 001.A0z();
        String strA0I = 2ZT.A0I(r44, 2132019525);
        C6614NOl c6614NOlA03 = C6614NOl.A03(this, 7);
        Integer num = 0Rv.A00;
        arrayListA0z2.add(new FDSButton(null, null, num, 0Rv.A01, num, strA0I, c6614NOlA03, false, true, false));
        arrayListA0z.add(new 2IP(r28, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r5, (1S9) null, (1S9) null, r16, r16, r38, (5tT) null, (String) null, arrayListA0z, false);
    }
}
