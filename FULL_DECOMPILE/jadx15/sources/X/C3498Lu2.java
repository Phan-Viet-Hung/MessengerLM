package X;

import android.graphics.drawable.ShapeDrawable;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3498Lu2 extends 1NX {
    public static final CallerContext A00 = CallerContext.A0A("ConsentPromptLoadingComponent");

    public 1Jx render(2Gk r27) {
        1PS r5 = Fv3.A0N(r27);
        int iA01 = Fv5.A01(1js.A0M, r5);
        r27.A09(-2098105909, 0);
        try {
            ShapeDrawable shapeDrawable = (ShapeDrawable) NMB.A00(r27, new Object[]{Integer.valueOf(iA01)}, iA01, 13);
            r27.A07();
            02y[] r3 = Fv9.A1b();
            2JR r11 = 2JR.A03;
            2JS r10 = 2JS.A04;
            20X r4 = 1Rt.A02;
            1Rt r16 = 2QL.A0Q(r4, (1S9) null, 7Bs.A0d(), ANR.A0i(), (Float) null);
            ArrayList arrayListA0z = 001.A0z();
            1Rt r6 = 20Y.A0K(AbstractC1602L6v.A0Z(shapeDrawable, 2QL.A0R(r4, r10), 2J6.A0Q()), 2J6.A0a());
            ArrayList arrayListA0z2 = 001.A0z();
            C1821LGn c1821LGnA0G = AbstractC5347Mmr.A0G(r5);
            c1821LGnA0G.A01 = EnumC4155MDz.A03;
            LH3.A09(A00, c1821LGnA0G, arrayListA0z2);
            arrayListA0z.add(new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, r10, r11, (5tT) null, (String) null, arrayListA0z2, false));
            return Fv3.A0Y(new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, r10, r11, (5tT) null, (String) null, arrayListA0z, false), (02y[]) null, r3);
        } catch (Throwable th) {
            r27.A07();
            throw th;
        }
    }
}
