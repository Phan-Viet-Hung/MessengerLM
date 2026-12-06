package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lhs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2744Lhs extends 1NX {
    public FbUserSession A00;
    public String A01;
    public Function1 A02;

    public 1Jx render(2Gk r20) {
        csz.A0q(r20, 0);
        r20.A09(-751430772, 0);
        try {
            2Vu r5 = AbstractC1602L6v.A0X(r20, C6566NMo.A07(53));
            20X r9 = 1Rt.A02;
            1Rz r3 = Fv3.A0a();
            1PS r8 = r20.A0D;
            C1814LGg c1814LGgA00 = AbstractC4458MQj.A00(r8);
            String str = this.A01;
            csz.A0n(str);
            c1814LGgA00.A03.A02 = str;
            c1814LGgA00.A09 = true;
            c1814LGgA00.A05 = false;
            LGG lgg = new LGG(r8);
            lgg.A0V(4HX.A1X(r5) ? ady.A5p : ady.A5v);
            lgg.A0P(4HX.A1X(r5) ? "Open" : "Close");
            lgg.A06 = new 2LP((1PS) null, (Function0) null, C6610NOh.A03(r5, 78));
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            ((AbstractC1824LGq) lgg).A02 = EnumC4149MDs.A02;
            2J8 r1 = 2J8.A0A;
            EnumC4248MHx enumC4248MHx = EnumC4149MDs.A07.iconSize;
            csz.A0q(enumC4248MHx, 0);
            lgg.A0L(r1, (-enumC4248MHx.mSizeDp) / 2);
            MXR mxr = new MXR();
            mxr.A01 = lgg;
            mxr.A00 = 33.333336f;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1814LGgA00.A00 = mxr;
            c1814LGgA00.A0L(2J8.A03, 8.0f);
            r3.A00(c1814LGgA00.A0D(CallerContext.A0A("CollapsableColumn")));
            if (!4HX.A1X(r5)) {
                this.A02.invoke(r3);
            }
            return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r3.A00, false);
        } catch (Throwable th) {
            r20.A07();
            throw th;
        }
    }
}
