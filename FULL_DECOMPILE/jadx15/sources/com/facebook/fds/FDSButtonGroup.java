package com.facebook.fds;

import X.001;
import X.0Rv;
import X.0Up;
import X.18k;
import X.1Jx;
import X.1PS;
import X.1Rt;
import X.1S9;
import X.20X;
import X.2Gk;
import X.2H1;
import X.2J8;
import X.69D;
import X.AbstractC1600L6t;
import X.AbstractC1602L6v;
import X.AbstractC3495Ltz;
import X.AbstractC4861Mcs;
import X.C1815LGh;
import X.C1836LHj;
import X.C2497Ld8;
import X.C4562MUn;
import X.C4691MZy;
import X.Fv3;
import X.Fv4;
import X.LGL;
import X.LH3;
import X.MM5;
import com.facebook.common.callercontext.CallerContext;
import java.util.Iterator;
import java.util.Map;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FDSButtonGroup extends AbstractC3495Ltz {
    public final C2497Ld8 A00;
    public final C2497Ld8 A01;
    public final C1836LHj A02;
    public final Integer A03;
    public final Integer A04;
    public final Integer A05;

    public FDSButtonGroup(C2497Ld8 c2497Ld8, C2497Ld8 c2497Ld9, C1836LHj c1836LHj, Integer num, Integer num2, Integer num3) {
        super("FDSButtonGroup");
        this.A00 = c2497Ld8;
        this.A01 = c2497Ld9;
        this.A03 = num;
        this.A04 = num2;
        this.A05 = num3;
        this.A02 = c1836LHj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:51:0x00ec  */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r12, MM5 mm5) throws 0Up {
        Integer num;
        20X r0;
        Integer num2;
        1PS r10 = Fv3.A0N(r12);
        C1815LGh c1815LGh = new C1815LGh(r10);
        c1815LGh.A04 = C4562MUn.A00;
        Integer num3 = 0Rv.A00;
        c1815LGh.A07 = num3;
        C2497Ld8 c2497Ld8 = this.A00;
        if (c2497Ld8 == null) {
            throw 18k.A1A();
        }
        C4691MZy c4691MZy = c2497Ld8.A00;
        Integer num4 = this.A03;
        int iIntValue = num4.intValue();
        if (iIntValue == 0) {
            num = 0Rv.A0C;
        } else if (iIntValue == 1) {
            num = num3;
        } else {
            if (iIntValue != 2) {
                throw 18k.A1A();
            }
            num = 0Rv.A01;
        }
        Integer num5 = this.A04;
        Integer num6 = 0Rv.A01;
        Integer num7 = num3;
        if (num5 == num6) {
            num7 = num6;
        }
        LGL lglA00 = c4691MZy.A00(r10, num, num7);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1815LGh.A05 = lglA00;
        C2497Ld8 c2497Ld9 = this.A01;
        if (c2497Ld9 != null) {
            C4691MZy c4691MZy2 = c2497Ld9.A00;
            int iIntValue2 = num4.intValue();
            if (iIntValue2 == 0) {
                num2 = 0Rv.A0C;
            } else if (iIntValue2 == 1) {
                num2 = num3;
            } else {
                if (iIntValue2 != 2) {
                    throw 18k.A1A();
                }
                num2 = num6;
            }
            Integer num8 = num3;
            if (num5 == 0Rv.A0C) {
                num8 = num6;
            }
            LGL lglA01 = c4691MZy2.A00(r10, num2, num8);
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1815LGh.A06 = lglA01;
        }
        C1836LHj c1836LHj = this.A02;
        1Rt r1 = null;
        if (c1836LHj != null) {
            Map map = c1836LHj.A00.A06;
            if (map != null) {
                Iterator itA17 = 001.A17(map);
                while (itA17.hasNext()) {
                    Map.Entry entryA1A = 001.A1A(itA17);
                    c1815LGh.A0M((2J8) entryA1A.getKey(), AbstractC1602L6v.A0B(r10, ((1S9) entryA1A.getValue()).A00));
                }
                if (map.isEmpty()) {
                    r1 = c1836LHj.A01;
                } else {
                    1Rt r8 = c1836LHj.A01;
                    if (c1815LGh.A06 == null) {
                        r0 = 1Rt.A02;
                    } else {
                        int iA03 = ((LH3) c1815LGh).A03.A03(AbstractC4861Mcs.A00(69D.A0G, ((LH3) c1815LGh).A02) / 2.0f);
                        r0 = 2H1.A0v(1Rt.A02, AbstractC1600L6t.A0Z(c1815LGh.A02 - iA03), Fv4.A0d(c1815LGh.A03 - iA03), Fv4.A0d(c1815LGh.A01 - iA03), Fv4.A0d(c1815LGh.A00 - iA03));
                    }
                    r1 = r8.A00(r0);
                }
            } else {
                r1 = c1836LHj.A01;
            }
        }
        c1815LGh.A0J(r1);
        int iIntValue3 = this.A05.intValue();
        if (iIntValue3 == 1) {
            num3 = num6;
        } else if (iIntValue3 != 0) {
            throw 18k.A1A();
        }
        c1815LGh.A07 = num3;
        return c1815LGh.A0D(CallerContext.A08);
    }
}
