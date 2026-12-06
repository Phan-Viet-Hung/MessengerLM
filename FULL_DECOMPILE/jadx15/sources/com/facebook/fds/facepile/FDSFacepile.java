package com.facebook.fds.facepile;

import X.0Up;
import X.18k;
import X.1Jx;
import X.1PS;
import X.2Gk;
import X.39B;
import X.ANR;
import X.AbstractC1600L6t;
import X.AbstractC1831LGx;
import X.AbstractC3495Ltz;
import X.AbstractC5347Mmr;
import X.C1827LGt;
import X.C1836LHj;
import X.C2529LeD;
import X.C4278MJb;
import X.C4742Mau;
import X.C5072MgU;
import X.C5224Mk3;
import X.C5600MsW;
import X.EnumC4090MBk;
import X.Fv3;
import X.LI0;
import X.LI4;
import X.MD3;
import X.MD4;
import X.ME4;
import X.MM5;
import X.MWM;
import X.NQL;
import X.csz;
import com.facebook.common.callercontext.CallerContext;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FDSFacepile extends AbstractC3495Ltz {
    public int A00;
    public int A01;
    public CallerContext A02;
    public C1836LHj A03;
    public NQL A04;
    public C4742Mau A05;
    public C5072MgU A06;
    public Integer A07;
    public Integer A08;
    public Integer A09;
    public Integer A0A;
    public Iterable A0B;
    public boolean A0C;

    public static final FDSFacepile A03(CallerContext callerContext, C1836LHj c1836LHj, NQL nql, C4742Mau c4742Mau, C5072MgU c5072MgU, Integer num, Integer num2, Integer num3, Integer num4, Iterable iterable, int i, int i2) {
        csz.A0q(iterable, 1);
        csz.A0d(nql);
        FDSFacepile fDSFacepile = new FDSFacepile("FDSFacepile");
        fDSFacepile.A08 = num;
        fDSFacepile.A0B = iterable;
        fDSFacepile.A0C = true;
        fDSFacepile.A00 = i;
        fDSFacepile.A01 = i2;
        fDSFacepile.A02 = callerContext;
        fDSFacepile.A09 = num2;
        fDSFacepile.A06 = c5072MgU;
        fDSFacepile.A07 = num3;
        fDSFacepile.A0A = num4;
        fDSFacepile.A05 = c4742Mau;
        fDSFacepile.A04 = nql;
        fDSFacepile.A03 = c1836LHj;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fDSFacepile;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r13, MM5 mm5) throws 0Up {
        ME4 me4;
        EnumC4090MBk enumC4090MBk;
        C5224Mk3 c5224Mk3;
        1PS r10 = Fv3.A0N(r13);
        C1827LGt c1827LGt = new C1827LGt(r10);
        MD3 md3 = MD3.A03;
        c1827LGt.A04 = md3;
        c1827LGt.A06 = new LI4();
        EnumC4090MBk enumC4090MBk2 = EnumC4090MBk.LEVEL_3;
        c1827LGt.A02 = enumC4090MBk2;
        MD4 md4 = MD4.A02;
        c1827LGt.A05 = md4;
        int iA09 = AbstractC1600L6t.A09(this.A08);
        if (iA09 == 0) {
            me4 = ME4.A02;
        } else if (iA09 == 1) {
            me4 = ME4.A03;
        } else if (iA09 == 2) {
            me4 = ME4.A04;
        } else if (iA09 == 3) {
            me4 = ME4.A05;
        } else {
            if (iA09 != 4) {
                throw 18k.A1A();
            }
            me4 = ME4.A06;
        }
        c1827LGt.A03 = me4;
        c1827LGt.A0B = this.A0C;
        Iterable<MWM> iterable = this.A0B;
        csz.A0q(iterable, 1);
        ArrayList arrayListA02 = 39B.A02(iterable);
        for (MWM mwm : iterable) {
            LI0 li0 = new LI0(r10);
            li0.A0V(mwm.A00);
            ((AbstractC1831LGx) li0).A03 = null;
            li0.A0E = false;
            C4278MJb c4278MJb = new C4278MJb();
            c4278MJb.A00 = li0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA02.add(c4278MJb);
        }
        c1827LGt.A08 = ImmutableList.copyOf(arrayListA02);
        int i = this.A00;
        if (i < 0) {
            ((AbstractC5347Mmr) c1827LGt).A00 = true;
        }
        c1827LGt.A0A = Integer.valueOf(i);
        int i2 = this.A01;
        if (i2 < 0) {
            ((AbstractC5347Mmr) c1827LGt).A00 = true;
        }
        c1827LGt.A00 = i2;
        int iA010 = AbstractC1600L6t.A09(this.A09);
        if (iA010 != 0) {
            if (iA010 != 1) {
                throw 18k.A1A();
            }
            md3 = MD3.A02;
        }
        c1827LGt.A04 = md3;
        C5072MgU c5072MgU = this.A06;
        if (c5072MgU != null) {
            c1827LGt.A06 = c5072MgU.A01();
        }
        int iA011 = AbstractC1600L6t.A09(this.A07);
        if (iA011 == 0) {
            enumC4090MBk = enumC4090MBk2;
        } else {
            if (iA011 != 1) {
                throw 18k.A1A();
            }
            enumC4090MBk = EnumC4090MBk.LEVEL_4;
        }
        c1827LGt.A02 = enumC4090MBk;
        if (enumC4090MBk != enumC4090MBk2 && enumC4090MBk != EnumC4090MBk.LEVEL_4) {
            ((AbstractC5347Mmr) c1827LGt).A00 = true;
        }
        int iA012 = AbstractC1600L6t.A09(this.A0A);
        if (iA012 != 0) {
            if (iA012 != 1) {
                throw 18k.A1A();
            }
            md4 = MD4.A03;
        }
        c1827LGt.A05 = md4;
        C4742Mau c4742Mau = this.A05;
        c1827LGt.A07 = c4742Mau != null ? ANR.A0T(c4742Mau.A01) : null;
        c1827LGt.A09 = c4742Mau != null ? c4742Mau.A00 : null;
        NQL nql = this.A04;
        if (nql instanceof C2529LeD) {
            C2529LeD c2529LeD = (C2529LeD) nql;
            c5224Mk3 = new C5224Mk3(c2529LeD.A01, c2529LeD.A00);
        } else {
            if (!(nql instanceof C5600MsW)) {
                throw 18k.A1A();
            }
            c5224Mk3 = new C5224Mk3(((C5600MsW) nql).A00);
        }
        c1827LGt.A01 = c5224Mk3;
        C1836LHj c1836LHj = this.A03;
        c1827LGt.A0J(c1836LHj != null ? c1836LHj.A01 : null);
        return c1827LGt.A0D(this.A02);
    }
}
