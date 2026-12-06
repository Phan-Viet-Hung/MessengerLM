package X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSButton;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lqt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3303Lqt extends 1NX {
    public static final CallerContext A03 = CallerContext.A0A(1X1.A01(C3303Lqt.class));
    public static final java.util.Map A04 = 39C.A04("comments_sticker_nux", 4HX.A0v(2132023596, 2132023594), 02y.A00("stories_stickers_picker", 4HX.A0v(2132023595, 2132023593)));
    public FbUserSession A00;
    public String A01;
    public Function0 A02;

    public 1Jx render(2Gk r36) {
        csz.A0q(r36, 0);
        java.util.Map map = A04;
        String str = this.A01;
        02y r0 = (02y) map.get(str);
        int iA0E = r0 != null ? AbstractC1602L6v.A0E(r0) : 2132023595;
        02y r1 = (02y) map.get(str);
        int iA0D = r1 != null ? AbstractC1602L6v.A0D(r1) : 2132023593;
        boolean zA1Y = 18k.A1Y(1B2.A06(), 72339588705750197L);
        2JS r28 = 2JS.A04;
        2JR r30 = 2JR.A03;
        20X r2 = 1Rt.A02;
        1Rt r25 = 2H1.A0L(r2, Fv5.A0m());
        ArrayList arrayListA0z = 001.A0z();
        Fv5.A19(2ZT.A0F(r36, zA1Y ? 2132672525 : 2132476009), ImageView.ScaleType.FIT_CENTER, 2H1.A08(2QL.A0Q(r2, (1S9) null, (Float) null, 7Bs.A0d(), (Float) null), 60.0f), arrayListA0z, true);
        1PS r10 = r36.A0D;
        C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r10);
        AbstractC5347Mmr.A0b(c1826LGsA0I, 2ZT.A0I(r36, iA0E));
        c1826LGsA0I.A0U(4nZ.A00(r10.A0B));
        LH3.A08(c1826LGsA0I).A0R(0.0f);
        2J8 r7 = 2J8.A02;
        c1826LGsA0I.A0X(r7, 6.0f);
        LH3.A08(c1826LGsA0I).A0g(100.0f);
        C5174MiE c5174MiEA00 = C5174MiE.A00();
        C5224Mk3.A00(c5174MiEA00, Fv5.A01(1js.A1h, r10));
        MDF mdf = MDF.A02;
        AbstractC5347Mmr.A0a(c1826LGsA0I, c5174MiEA00, mdf);
        CallerContext callerContext = A03;
        LH3.A09(callerContext, c1826LGsA0I, arrayListA0z);
        C1826LGs c1826LGs = new C1826LGs(r10);
        c1826LGs.A06 = 2ZT.A0I(r36, iA0D);
        c1826LGs.A03 = MEL.BODY4;
        LH3.A08(c1826LGs).A0R(0.0f);
        c1826LGs.A0X(r7, 6.0f);
        LH3.A08(c1826LGs).A0g(100.0f);
        C5174MiE c5174MiEA01 = C5174MiE.A00();
        C5224Mk3.A00(c5174MiEA01, Fv5.A01(1js.A2C, r10));
        AbstractC5347Mmr.A0a(c1826LGs, c5174MiEA01, mdf);
        LH3.A09(callerContext, c1826LGs, arrayListA0z);
        String strA0I = 2ZT.A0I(r36, 2132023607);
        Integer num = 0Rv.A00;
        arrayListA0z.add(new FDSButton(null, (C1836LHj) AbstractC1610L7d.A07(C1836LHj.A00, Fv5.A0r()), num, 0Rv.A01, num, strA0I, C6611NOi.A03(this, 164), false, true, false));
        return new 2IP(r25, (1S9) null, (1S9) null, r28, r28, r30, (5tT) null, (String) null, arrayListA0z, false);
    }
}
