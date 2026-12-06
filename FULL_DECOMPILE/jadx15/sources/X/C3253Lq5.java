package X;

import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lq5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3253Lq5 extends 1NX {
    public static final CallerContext A02 = CallerContext.A0A("NTFDSButtonGroupComponentSpec");
    public Vln A00;
    public 9Ae A01;

    public 1Jx render(2Gk r11) {
        1PS r9 = Fv3.A0N(r11);
        LGL lgl = new LGL(r9);
        Vln vln = this.A00;
        Vln vlnCIu = vln.CIu(43);
        if (vlnCIu != null) {
            AbstractC4459MQk.A00(lgl, r9, vlnCIu, this.A01);
        }
        Vln vlnCIu2 = vln.CIu(54);
        C1832LGy c1832LGyA00 = vlnCIu2 != null ? iNb.A00(r9, vlnCIu2, this.A01) : null;
        Vln vlnCIu3 = vln.CIu(55);
        C1832LGy c1832LGyA01 = vlnCIu3 != null ? iNb.A00(r9, vlnCIu3, this.A01) : null;
        LGL lgl2 = new LGL(r9);
        Vln vlnCIu4 = vln.CIu(44);
        if (vlnCIu4 != null) {
            AbstractC4459MQk.A00(lgl2, r9, vlnCIu4, this.A01);
        }
        NU0 nu0 = lgl;
        if (c1832LGyA00 != null) {
            nu0 = c1832LGyA00;
        }
        NU0 nu1 = nu0;
        NU0 nu2 = lgl2;
        if (c1832LGyA01 != null) {
            nu2 = c1832LGyA01;
        }
        NU0 nu3 = nu2;
        EnumC4139MDi enumC4139MDiDYn = nu1.DYn();
        EnumC4139MDi enumC4139MDi = EnumC4139MDi.A02;
        if (enumC4139MDiDYn == enumC4139MDi && nu3.DYn() == enumC4139MDi) {
            EnumC4139MDi enumC4139MDi2 = EnumC4139MDi.A03;
            if (c1832LGyA01 != null) {
                c1832LGyA01.A04 = enumC4139MDi2;
            } else {
                lgl2.A06 = enumC4139MDi2;
            }
        }
        20X r3 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        C1815LGh c1815LGh = new C1815LGh(r9);
        c1815LGh.A04 = C4562MUn.A00;
        c1815LGh.A07 = 0Rv.A00;
        if (c1832LGyA00 == null) {
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1815LGh.A05 = lgl;
        } else {
            c1815LGh.A05 = c1832LGyA00;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1815LGh.A06 = lgl2;
        if (c1832LGyA01 != null) {
            c1815LGh.A06 = c1832LGyA01;
        }
        LH3.A09(A02, c1815LGh, arrayListA0z);
        return Fv5.A0d(r3, arrayListA0z, false);
    }
}
