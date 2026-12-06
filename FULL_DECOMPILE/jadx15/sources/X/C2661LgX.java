package X;

import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LgX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2661LgX extends 1NX {
    public String A00;
    public String A01;

    public 1Jx render(2Gk r20) {
        1Rt r8 = 2H1.A0L(Fv3.A0S(r20, 0), Fv5.A0r());
        ArrayList arrayListA0z = 001.A0z();
        1PS r6 = r20.A0D;
        C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r6);
        c1826LGsA0I.A06 = 0SF.A0b(this.A00, ": ");
        c1826LGsA0I.A03 = MEL.BODY4;
        CallerContext callerContext = CallerContext.A08;
        LH3.A09(callerContext, c1826LGsA0I, arrayListA0z);
        String str = this.A01;
        if (str != null) {
            C1826LGs c1826LGsA0I2 = AbstractC5347Mmr.A0I(r6);
            c1826LGsA0I2.A06 = str;
            AbstractC5347Mmr.A0W(1js.A0E, c1826LGsA0I2, AbstractC5347Mmr.A0K(c1826LGsA0I2, MEL.BODY4_LINK));
            LH3.A09(callerContext, c1826LGsA0I2, arrayListA0z);
        }
        return new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
