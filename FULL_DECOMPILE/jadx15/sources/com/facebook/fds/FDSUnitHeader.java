package com.facebook.fds;

import X.0Rv;
import X.0Up;
import X.18k;
import X.1Jx;
import X.1PS;
import X.2Gk;
import X.AbstractC3495Ltz;
import X.AbstractC4458MQj;
import X.C1814LGg;
import X.C5072MgU;
import X.C5078Mgb;
import X.Fv3;
import X.MD1;
import X.MM5;
import X.NS6;
import com.facebook.common.callercontext.CallerContext;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FDSUnitHeader extends AbstractC3495Ltz {
    public final CallerContext A00;
    public final NS6 A01;
    public final C5072MgU A02;
    public final C5078Mgb A03;
    public final Integer A04;
    public final Integer A05;
    public final Integer A06;
    public final boolean A07;

    public FDSUnitHeader(CallerContext callerContext, NS6 ns6, C5072MgU c5072MgU, C5078Mgb c5078Mgb, Integer num, Integer num2, Integer num3, boolean z) {
        super("FDSUnitHeader");
        this.A03 = c5078Mgb;
        this.A02 = c5072MgU;
        this.A04 = num;
        this.A01 = ns6;
        this.A07 = z;
        this.A06 = num2;
        this.A05 = num3;
        this.A00 = callerContext;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r6, MM5 mm5) throws 0Up {
        MD1 md1;
        Integer num;
        Integer num2;
        1PS r4 = Fv3.A0N(r6);
        C1814LGg c1814LGgA00 = AbstractC4458MQj.A00(r4);
        c1814LGgA00.A03 = this.A03.A01();
        C5072MgU c5072MgU = this.A02;
        if (c5072MgU != null) {
            c1814LGgA00.A02 = c5072MgU.A01();
        }
        int iIntValue = this.A04.intValue();
        if (iIntValue == 0) {
            md1 = MD1.A02;
        } else {
            if (iIntValue != 1) {
                throw 18k.A1A();
            }
            md1 = MD1.A03;
        }
        c1814LGgA00.A01 = md1;
        NS6 ns6 = this.A01;
        if (ns6 != null) {
            c1814LGgA00.A00 = ns6.DqP(r4);
        }
        c1814LGgA00.A05 = Boolean.valueOf(this.A07);
        int iIntValue2 = this.A06.intValue();
        if (iIntValue2 == 0) {
            num = 0Rv.A00;
        } else {
            if (iIntValue2 != 1) {
                throw 18k.A1A();
            }
            num = 0Rv.A01;
        }
        c1814LGgA00.A07 = num;
        int iIntValue3 = this.A05.intValue();
        if (iIntValue3 == 0) {
            num2 = 0Rv.A00;
        } else {
            if (iIntValue3 != 1) {
                throw 18k.A1A();
            }
            num2 = 0Rv.A01;
        }
        c1814LGgA00.A06 = num2;
        return c1814LGgA00.A0D(this.A00);
    }
}
