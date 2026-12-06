package com.facebook.fds.profilephoto;

import X.0Up;
import X.18k;
import X.18n;
import X.1Jx;
import X.1PS;
import X.1js;
import X.1kA;
import X.2Gk;
import X.2J6;
import X.2LP;
import X.AbstractC1831LGx;
import X.AbstractC3495Ltz;
import X.C1836LHj;
import X.C2455LcM;
import X.C5224Mk3;
import X.C5629Msz;
import X.EnumC4057MAc;
import X.EnumC4133MDc;
import X.EnumC4154MDx;
import X.L89;
import X.LI1;
import X.MDL;
import X.MI2;
import X.MM5;
import X.NSA;
import X.NSB;
import X.NTL;
import X.csz;
import android.graphics.drawable.Drawable;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FDSProfilePhoto extends AbstractC3495Ltz {
    public final String A00;
    public final Drawable A01;
    public final CallerContext A02;
    public final 1js A03;
    public final C1836LHj A04;
    public final C2455LcM A05;
    public final NSA A06;
    public final EnumC4057MAc A07;
    public final NSB A08;
    public final Integer A09;
    public final String A0A;
    public final Function1 A0B;
    public final boolean A0C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FDSProfilePhoto(Drawable drawable, CallerContext callerContext, 1js r4, C1836LHj c1836LHj, C2455LcM c2455LcM, NSA nsa, EnumC4057MAc enumC4057MAc, NSB nsb, Integer num, String str, String str2, Function1 function1, boolean z) {
        super("FDSProfilePhoto");
        18n.A1B(str, callerContext, nsa, enumC4057MAc);
        csz.A0h(str2);
        csz.A0k(r4);
        this.A00 = str;
        this.A02 = callerContext;
        this.A06 = nsa;
        this.A07 = enumC4057MAc;
        this.A0A = str2;
        this.A0B = function1;
        this.A08 = nsb;
        this.A03 = r4;
        this.A01 = drawable;
        this.A0C = z;
        this.A04 = c1836LHj;
        this.A09 = num;
        this.A05 = c2455LcM;
    }

    public static final MDL A03(Integer num) {
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 3) {
            return MDL.A03;
        }
        if (iIntValue == 0) {
            return MDL.A04;
        }
        if (iIntValue == 2) {
            return MDL.A02;
        }
        if (iIntValue == 1) {
            return MDL.A05;
        }
        return null;
    }

    public static final EnumC4133MDc A04(NSA nsa) {
        csz.A0n(nsa);
        if (nsa == MI2.SIZE_16) {
            return EnumC4133MDc.SIZE_16;
        }
        if (nsa == MI2.SIZE_20) {
            return EnumC4133MDc.SIZE_20;
        }
        if (nsa != MI2.SIZE_24) {
            if (nsa == MI2.SIZE_28) {
                return EnumC4133MDc.SIZE_28;
            }
            if (nsa == MI2.SIZE_32) {
                return EnumC4133MDc.SIZE_32;
            }
            if (nsa == MI2.SIZE_40) {
                return EnumC4133MDc.SIZE_40;
            }
            if (nsa == MI2.SIZE_52) {
                return EnumC4133MDc.SIZE_52;
            }
            if (nsa == MI2.SIZE_54) {
                return EnumC4133MDc.SIZE_54;
            }
            if (nsa == MI2.SIZE_60) {
                return EnumC4133MDc.SIZE_60;
            }
            if (nsa == MI2.SIZE_72) {
                return EnumC4133MDc.SIZE_72;
            }
            if (nsa == MI2.SIZE_96) {
                return EnumC4133MDc.SIZE_96;
            }
            if (nsa == MI2.SIZE_132) {
                return EnumC4133MDc.SIZE_132;
            }
            if (nsa == MI2.SIZE_172) {
                return EnumC4133MDc.SIZE_172;
            }
        }
        return EnumC4133MDc.SIZE_24;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final LI1 A05(1PS r8) throws 0Up {
        EnumC4154MDx enumC4154MDx;
        EnumC4154MDx enumC4154MDx2;
        NSA nsa = this.A06;
        boolean z = nsa instanceof C5629Msz;
        LI1 li1 = new LI1(r8);
        li1.A0V(this.A00);
        if (!z) {
            ((AbstractC1831LGx) li1).A02 = A04(nsa).sizeDip;
            int iOrdinal = this.A07.ordinal();
            if (iOrdinal == 0) {
                enumC4154MDx = EnumC4154MDx.A03;
            } else {
                if (iOrdinal != 1) {
                    throw 18k.A1A();
                }
                enumC4154MDx = EnumC4154MDx.A02;
            }
            csz.A0n(enumC4154MDx);
            li1.A09 = enumC4154MDx;
            li1.A0P(this.A0A);
            Function1 function1 = this.A0B;
            li1.A0D = function1 == null ? null : new 2LP((1PS) null, (Function0) null, function1);
            NSB nsb = this.A08;
            li1.A0A = nsb != null ? nsb.AQv(r8) : null;
            1js r1 = this.A03;
            csz.A0q(r1, 0);
            li1.A06 = new C5224Mk3(r1);
            ((AbstractC1831LGx) li1).A03 = this.A01;
            li1.A0E = Boolean.valueOf(this.A0C);
            li1.A08 = A03(this.A09);
            C2455LcM c2455LcM = this.A05;
            li1.A0B = c2455LcM != null ? c2455LcM.A00 : null;
            CallerContext callerContext = this.A02;
            csz.A0q(callerContext, 0);
            li1.A05 = callerContext;
            C1836LHj c1836LHj = this.A04;
            li1.A0J(c1836LHj != null ? c1836LHj.A01 : null);
            return li1;
        }
        int iOrdinal2 = this.A07.ordinal();
        if (iOrdinal2 == 0) {
            enumC4154MDx2 = EnumC4154MDx.A03;
        } else {
            if (iOrdinal2 != 1) {
                throw 18k.A1A();
            }
            enumC4154MDx2 = EnumC4154MDx.A02;
        }
        csz.A0n(enumC4154MDx2);
        li1.A09 = enumC4154MDx2;
        li1.A0P(this.A0A);
        Function1 function2 = this.A0B;
        li1.A0D = function2 == null ? null : new 2LP((1PS) null, (Function0) null, function2);
        NSB nsb2 = this.A08;
        li1.A0A = nsb2 != null ? nsb2.AQv(r8) : null;
        1js r5 = this.A03;
        csz.A0q(r5, 0);
        li1.A06 = new C5224Mk3(r5);
        ((AbstractC1831LGx) li1).A03 = this.A01;
        li1.A0E = Boolean.valueOf(this.A0C);
        li1.A08 = A03(this.A09);
        C2455LcM c2455LcM2 = this.A05;
        li1.A0B = c2455LcM2 != null ? c2455LcM2.A00 : null;
        CallerContext callerContext2 = this.A02;
        csz.A0q(callerContext2, 0);
        li1.A05 = callerContext2;
        C1836LHj c1836LHj2 = this.A04;
        li1.A0J(c1836LHj2 != null ? c1836LHj2.A01 : null);
        long j = ((C5629Msz) nsa).A00;
        int i = 48;
        if (j != 2J6.A0d(48)) {
            i = 90;
            if (j != 2J6.A0d(90)) {
                i = 112;
                if (j != 2J6.A0d(112)) {
                    i = 24;
                }
            }
        }
        ((AbstractC1831LGx) li1).A01 = i;
        ((AbstractC1831LGx) li1).A02 = i;
        return li1;
    }

    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r5, MM5 mm5) {
        csz.A0q(r5, 0);
        1kA r2 = 1kA.A00();
        NTL ntl = r2.A00;
        return (1Jx) (ntl.E2A() ? A05(r5.A0D).A0D(CallerContext.A08) : ntl.G0H("FDSProfilePhotoKComponent", L89.A00(r5, r2, this, 11)));
    }
}
