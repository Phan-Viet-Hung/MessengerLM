package X;

import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lhy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2750Lhy extends 1NX {
    public CallerContext A00;
    public CharSequence A01;
    public boolean A02;

    public 1Jx render(2Gk r8) {
        20X r4 = Fv3.A0S(r8, 0);
        ArrayList arrayListA0z = 001.A0z();
        CharSequence charSequence = this.A01;
        if (charSequence != null) {
            C1814LGg c1814LGgA00 = AbstractC4458MQj.A00(r8.A0D);
            csz.A0n(charSequence);
            c1814LGgA00.A03.A02 = charSequence;
            c1814LGgA00.A01 = MD1.A03;
            c1814LGgA00.A08 = true;
            AbstractC5347Mmr.A0U(c1814LGgA00, ((LH3) c1814LGgA00).A03, 2J8.A03, 12.0f);
            if (this.A02) {
                AbstractC5347Mmr.A0U(c1814LGgA00, ((LH3) c1814LGgA00).A03, 2J8.A09, 3.0f);
            }
            LH3.A09(this.A00, c1814LGgA00, arrayListA0z);
        }
        return Fv5.A0d(r4, arrayListA0z, false);
    }
}
