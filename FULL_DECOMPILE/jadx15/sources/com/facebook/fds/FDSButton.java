package com.facebook.fds;

import X.0Up;
import X.18k;
import X.1Jx;
import X.1PS;
import X.2Gk;
import X.2LP;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1833LGz;
import X.AbstractC3495Ltz;
import X.C1836LHj;
import X.EnumC4139MDi;
import X.Fv3;
import X.LGI;
import X.MDy;
import X.MEC;
import X.MM5;
import X.ady;
import X.csz;
import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FDSButton extends AbstractC3495Ltz {
    public final ady A00;
    public final C1836LHj A01;
    public final Integer A02;
    public final Integer A03;
    public final Integer A04;
    public final String A05;
    public final Function1 A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FDSButton(ady adyVar, C1836LHj c1836LHj, Integer num, Integer num2, Integer num3, String str, Function1 function1, boolean z, boolean z2, boolean z3) {
        super("FDSButton");
        csz.A0n(str);
        csz.A0f(num);
        this.A05 = str;
        this.A09 = z;
        this.A03 = num;
        this.A06 = function1;
        this.A08 = z2;
        this.A00 = adyVar;
        this.A02 = num2;
        this.A04 = num3;
        this.A01 = c1836LHj;
        this.A07 = z3;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final MEC A03(Integer num) throws 0Up {
        switch (AbstractC1601L6u.A06(num)) {
            case 0:
                return MEC.A02;
            case TonePalette.NEUTRAL /* 1 */:
                return MEC.A03;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return MEC.A05;
            case 3:
                return MEC.A04;
            case 4:
                return MEC.A06;
            case 5:
                return MEC.A08;
            case 6:
                return MEC.A07;
            default:
                throw 18k.A1A();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r6, MM5 mm5) throws 0Up {
        MDy mDy;
        EnumC4139MDi enumC4139MDi;
        LGI lgi = new LGI(Fv3.A0N(r6));
        lgi.A0a(this.A09 ? null : this.A05);
        lgi.A0A = this.A07;
        lgi.A0X(A03(this.A03));
        Function1 function1 = this.A06;
        lgi.A07 = function1 == null ? null : new 2LP((1PS) null, (Function0) null, function1);
        lgi.A0P(this.A05);
        lgi.A0B = this.A08;
        ((AbstractC1833LGz) lgi).A03 = null;
        ((AbstractC1833LGz) lgi).A00 = lgi.A0A(this.A00);
        int iA09 = AbstractC1600L6t.A09(this.A02);
        if (iA09 == 0) {
            mDy = MDy.A02;
        } else if (iA09 == 1) {
            mDy = MDy.A03;
        } else {
            if (iA09 != 2) {
                throw 18k.A1A();
            }
            mDy = MDy.A04;
        }
        lgi.A04 = mDy;
        int iA010 = AbstractC1600L6t.A09(this.A04);
        if (iA010 == 0) {
            enumC4139MDi = EnumC4139MDi.A03;
        } else {
            if (iA010 != 1) {
                throw 18k.A1A();
            }
            enumC4139MDi = EnumC4139MDi.A02;
        }
        lgi.A06 = enumC4139MDi;
        C1836LHj c1836LHj = this.A01;
        lgi.A0J(c1836LHj != null ? c1836LHj.A01 : null);
        return lgi.A0D(CallerContext.A08);
    }
}
