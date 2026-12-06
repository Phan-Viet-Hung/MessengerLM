package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.FDSButton;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lgv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2685Lgv extends 1NX {
    public FbUserSession A00;
    public Function0 A01;

    public 1Jx render(2Gk r33) {
        Configuration configuration;
        csz.A0q(r33, 0);
        190.A03(131353);
        int i = PDD.A00(this.A00) ? 2132479014 : 2132476009;
        2JS r25 = 2JS.A04;
        2JR r27 = 2JR.A03;
        20X r5 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        1PS r8 = r33.A0D;
        Context context = r8.A0B;
        Resources resources = context.getResources();
        Context contextA06 = (resources == null || (configuration = resources.getConfiguration()) == null || 32 != (configuration.uiMode & 48)) ? 1k7.A02.A06(context) : 1k7.A02(context);
        Fv5.A19(2ZT.A0F(r33, i), ImageView.ScaleType.FIT_CENTER, 2H1.A08(2QL.A0Q(r5, (1S9) null, (Float) null, 7Bs.A0d(), (Float) null), 60.0f), arrayListA0z, true);
        C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r8);
        c1826LGsA0I.A06 = 2ZT.A0I(r33, 2132023608);
        c1826LGsA0I.A03 = MEL.BODY4;
        LH3.A08(c1826LGsA0I).A0R(0.0f);
        c1826LGsA0I.A0X(2J8.A02, 6.0f);
        LH3.A08(c1826LGsA0I).A0g(60.0f);
        C5174MiE c5174MiEA00 = C5174MiE.A00();
        C5224Mk3.A00(c5174MiEA00, Fv3.A01(contextA06, 1js.A2C));
        AbstractC5347Mmr.A0a(c1826LGsA0I, c5174MiEA00, MDF.A02);
        LH3.A09(MVJ.A00, c1826LGsA0I, arrayListA0z);
        String strA0I = 2ZT.A0I(r33, 2132023607);
        Integer num = 0Rv.A00;
        C6611NOi c6611NOiA03 = C6611NOi.A03(this, 165);
        Integer num2 = 0Rv.A01;
        arrayListA0z.add(new FDSButton(null, (C1836LHj) AbstractC1610L7d.A07(C1836LHj.A00, Fv5.A0r()), num, num2, num2, strA0I, c6611NOiA03, false, true, false));
        return new 2IP(r5, (1S9) null, (1S9) null, r25, r25, r27, (5tT) null, (String) null, arrayListA0z, false);
    }
}
