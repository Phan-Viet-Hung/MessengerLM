package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lht, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2745Lht extends 1NX {
    public long A00;
    public FbUserSession A01;
    public String A02;

    public 1Jx render(2Gk r21) {
        1Rt r9 = 2H1.A0N(Fv3.A0S(r21, 0), Fv5.A0r());
        ArrayList arrayListA0z = 001.A0z();
        1PS r8 = r21.A0D;
        C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r8);
        c1826LGsA0I.A06 = String.format("%6s: ", Dhh.A1b(iNY.A00(this.A00), 1));
        c1826LGsA0I.A03 = MEL.META4;
        LH3.A08(c1826LGsA0I).A0R(0.0f);
        AbstractC5347Mmr.A0W(1js.A2C, c1826LGsA0I, C5174MiE.A00());
        CallerContext callerContext = CallerContext.A08;
        LH3.A09(callerContext, c1826LGsA0I, arrayListA0z);
        C1826LGs c1826LGsA0I2 = AbstractC5347Mmr.A0I(r8);
        String str = this.A02;
        if (str == null) {
            ((AbstractC5347Mmr) c1826LGsA0I2).A00 = true;
        }
        c1826LGsA0I2.A06 = str;
        c1826LGsA0I2.A03 = MEL.BODY4;
        LH3.A09(callerContext, c1826LGsA0I2, arrayListA0z);
        return new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
