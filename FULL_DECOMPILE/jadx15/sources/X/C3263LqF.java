package X;

import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: renamed from: X.LqF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3263LqF extends 1NX {
    public Handler A00;
    public FbUserSession A01;
    public static final CallerContext A03 = CallerContext.A0A("InstantGameArcadeFbIconAnimatedComponent");
    public static final 5lx A02 = new 2mZ(1QY.A00, 300);

    public 1Jx render(2Gk r33) {
        1PS r6;
        1PW r2;
        csz.A0q(r33, 0);
        1Cz r15 = ANS.A0J();
        MigColorScheme migColorScheme = (MigColorScheme) 190.A03(114708);
        18v r19 = 18v.A00(149541);
        BQY bqy = (BQY) 4HW.A0u(this.A01, 1, 99030);
        r33.A09(-311790832, 0);
        try {
            2Vu r27 = L7B.A02(r33, 127);
            boolean zA1W = 001.A1W(r27.getValue(), EnumC4075MAv.EXPANDED);
            float[] fArr = new float[8];
            int i = 0;
            do {
                long jA0G = 2J6.A0G();
                r6 = r33.A0D;
                r2 = r6.A0E;
                fArr[i] = AbstractC1600L6t.A08(r2, 1, jA0G);
                i++;
            } while (i < 8);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
            shapeDrawable.getPaint().setColor(migColorScheme.DYZ());
            shapeDrawable.getPaint().setAlpha(178);
            long j = bqy.A05 * 1000;
            long j2 = bqy.A04 * 1000;
            long j3 = bqy.A03 * 1000;
            r15.A05(new RunnableC6305NAg(r33, this));
            r33.A09(-311790830, 0);
            2Vw.A00(r33, new NMH(6, j, r27, this), new Object[]{Unit.INSTANCE});
            r33.A07();
            r33.A09(-311790829, 0);
            2Vw.A00(r33, new 6Gi(4, j3, j2, this, r27), new Object[]{r27.getValue()});
            20X r3 = Fv3.A0R(r33);
            1Rt r10 = 2H1.A0I(2H1.A09(20Y.A0T(r3, new HuN(49, r33, r19, this)), 2J6.A0K()), Fv6.A0u(8));
            2JS r4 = 2JS.A04;
            ArrayList arrayListA0z = 001.A0z();
            if (zA1W) {
                arrayListA0z.add(new 2JV(4bK.A02(r6, Fv7.A0W(2QL.A06(20Y.A02(shapeDrawable, r3))), "transtion_key_arcade_fb_icon_background"), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            }
            C1843LHw c1843LHwA0F = AbstractC5347Mmr.A0F(r6);
            c1843LHwA0F.A0X(ady.A0k);
            c1843LHwA0F.A0V();
            c1843LHwA0F.A0Y(zA1W ? EnumC4248MHx.SIZE_28 : EnumC4248MHx.SIZE_24);
            c1843LHwA0F.A0a(zA1W ? 1js.A1e : 1js.A09);
            2J8 r5 = 2J8.A08;
            c1843LHwA0F.A0L(r5, zA1W ? 2.0f : 0.0f);
            LH3.A09(A03, c1843LHwA0F, arrayListA0z);
            if (zA1W) {
                2Qm r7 = 2Qk.A04(r6, 0);
                r7.A1Y(r5, 8.0f);
                r7.A0m(14.0f);
                r7.A1X(r4);
                r7.A2S(migColorScheme);
                r7.A2T(r2.A09(2132035931));
                r7.A2Q(2QF.A04);
                r7.A2F();
                r7.A1s("transition_key_arcade_fb_icon_text");
                r7.A1W(2mH.A02);
                7Bt.A1M(r7, arrayListA0z);
            }
            return new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r4, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r33.A07();
            throw th;
        }
    }
}
