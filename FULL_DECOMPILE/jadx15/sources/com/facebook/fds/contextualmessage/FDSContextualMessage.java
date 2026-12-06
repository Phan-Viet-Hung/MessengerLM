package com.facebook.fds.contextualmessage;

import X.0Rv;
import X.0Up;
import X.18k;
import X.18m;
import X.1Jx;
import X.1PS;
import X.1Rt;
import X.1S9;
import X.2Gk;
import X.2H1;
import X.2IP;
import X.2JR;
import X.2JS;
import X.2LP;
import X.5tT;
import X.69D;
import X.ANS;
import X.AbstractC1833LGz;
import X.AbstractC3495Ltz;
import X.AbstractC5343Mmn;
import X.C1812LGe;
import X.C2434Lbv;
import X.C4300MJx;
import X.C4565MUq;
import X.C5072MgU;
import X.C5078Mgb;
import X.EnumC4139MDi;
import X.Fv5;
import X.LGI;
import X.LI7;
import X.LI8;
import X.MD2;
import X.MEA;
import X.MM5;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FDSContextualMessage extends AbstractC3495Ltz {
    public CallerContext A00;
    public C2434Lbv A01;
    public C5072MgU A02;
    public C5078Mgb A03;
    public Integer A04;
    public Integer A05;
    public Integer A06;
    public Function1 A07;
    public boolean A08;
    public boolean A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FDSContextualMessage() {
        super("FDSContextualMessage");
        Integer num = 0Rv.A00;
        Integer num2 = 0Rv.A01;
        CallerContext callerContext = CallerContext.A08;
        this.A03 = null;
        this.A02 = null;
        this.A05 = num;
        this.A04 = num2;
        this.A06 = num;
        this.A09 = false;
        this.A07 = null;
        this.A01 = null;
        this.A00 = callerContext;
        this.A08 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r22, MM5 mm5) throws 0Up {
        C4300MJx c4300MJx;
        boolean zA1Q = 18m.A1Q(r22, mm5);
        r22.A09(1927916611, 0);
        try {
            69D r0 = 69D.A0f;
            1PS r8 = r22.A0D;
            long jA0B = AbstractC5343Mmn.A0B(r0, r8, r22);
            C1812LGe c1812LGe = new C1812LGe(r8);
            MEA mea = MEA.A03;
            c1812LGe.A01 = mea;
            c1812LGe.A00 = C4565MUq.A00;
            MD2 md2 = MD2.A02;
            c1812LGe.A02 = md2;
            c1812LGe.A05 = LI8.A01;
            c1812LGe.A04 = LI7.A00;
            c1812LGe.A07 = true;
            C5078Mgb c5078Mgb = this.A03;
            if (c5078Mgb != null) {
                c1812LGe.A05 = new LI8(c5078Mgb.A01());
            }
            C5072MgU c5072MgU = this.A02;
            if (c5072MgU != null) {
                c1812LGe.A04 = new LI7(c5072MgU.A01());
            }
            int iIntValue = this.A05.intValue();
            if (iIntValue != 0) {
                if (iIntValue != zA1Q) {
                    throw 18k.A1A();
                }
                md2 = MD2.A03;
            }
            c1812LGe.A02 = md2;
            int iIntValue2 = this.A04.intValue();
            if (iIntValue2 == 0) {
                mea = MEA.A06;
            } else if (iIntValue2 != zA1Q) {
                if (iIntValue2 == 2) {
                    mea = MEA.A02;
                } else if (iIntValue2 == 3) {
                    mea = MEA.A05;
                } else {
                    if (iIntValue2 != 4) {
                        throw 18k.A1A();
                    }
                    mea = MEA.A04;
                }
            }
            c1812LGe.A01 = mea;
            c1812LGe.A08 = this.A09;
            Function1 function1 = this.A07;
            c1812LGe.A06 = function1 == null ? null : new 2LP((1PS) null, (Function0) null, function1);
            C2434Lbv c2434Lbv = this.A01;
            if (c2434Lbv != null) {
                LGI lgi = new LGI(r8);
                lgi.A0a(c2434Lbv.A03);
                lgi.A0A = false;
                lgi.A0X(c2434Lbv.A01);
                Function1 function2 = c2434Lbv.A04;
                lgi.A07 = function2 == null ? null : new 2LP((1PS) null, (Function0) null, function2);
                lgi.A0P(c2434Lbv.A03);
                lgi.A0B = c2434Lbv.A05;
                ((AbstractC1833LGz) lgi).A03 = null;
                ((AbstractC1833LGz) lgi).A00 = lgi.A0A(null);
                lgi.A0W(c2434Lbv.A00);
                lgi.A0Y(c2434Lbv.A02);
                2JS r2 = lgi.A06 == EnumC4139MDi.A02 ? 2JS.A07 : 2JS.A0C;
                c4300MJx = new C4300MJx();
                c4300MJx.A01 = 2JS.A0C;
                c4300MJx.A00 = lgi;
                c4300MJx.A01 = r2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                c4300MJx = null;
            }
            c1812LGe.A03 = c4300MJx;
            c1812LGe.A07 = this.A08;
            1Jx r3 = c1812LGe.A0D(this.A00);
            int iIntValue3 = this.A06.intValue();
            if (iIntValue3 == 0) {
                return r3;
            }
            if (iIntValue3 == zA1Q) {
                return new 2IP(2H1.A0m(1Rt.A02, 1S9.A06(jA0B), Fv5.A0t()), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, ANS.A0v(r3), false);
            }
            throw 18k.A1A();
        } catch (Throwable th) {
            r22.A07();
            throw th;
        }
    }
}
