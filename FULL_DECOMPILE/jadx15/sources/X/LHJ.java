package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHJ extends AbstractC3495Ltz {
    public final MXV A00;
    public final MLK A01;
    public final C5072MgU A02;
    public final C5078Mgb A03;
    public final Integer A04;
    public final Integer A05;
    public final boolean A06;

    public LHJ(MXV mxv, MLK mlk, C5072MgU c5072MgU, C5078Mgb c5078Mgb, Integer num, Integer num2) {
        super("FDSNullState");
        this.A05 = num;
        this.A03 = c5078Mgb;
        this.A02 = c5072MgU;
        this.A06 = true;
        this.A04 = num2;
        this.A00 = mxv;
        this.A01 = mlk;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r8, MM5 mm5) throws 0Up {
        EnumC4152MDv enumC4152MDv;
        MEC mec;
        1PS r6 = Fv3.A0N(r8);
        C1811LGd c1811LGd = new C1811LGd(r6);
        EnumC4140MDj enumC4140MDj = EnumC4140MDj.A02;
        c1811LGd.A03 = enumC4140MDj;
        c1811LGd.A07 = 0Rv.A00;
        EnumC4145MDo enumC4145MDo = EnumC4145MDo.A03;
        c1811LGd.A01 = enumC4145MDo;
        switch (this.A05.intValue()) {
            case 0:
                enumC4152MDv = EnumC4152MDv.A03;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                enumC4152MDv = EnumC4152MDv.A0A;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                enumC4152MDv = EnumC4152MDv.A08;
                break;
            case 3:
                enumC4152MDv = EnumC4152MDv.A0D;
                break;
            case 4:
                enumC4152MDv = EnumC4152MDv.A07;
                break;
            case 5:
                enumC4152MDv = EnumC4152MDv.A06;
                break;
            case 6:
                enumC4152MDv = EnumC4152MDv.A0B;
                break;
            case 7:
                enumC4152MDv = EnumC4152MDv.A0E;
                break;
            case 8:
                enumC4152MDv = EnumC4152MDv.A02;
                break;
            case 9:
                enumC4152MDv = EnumC4152MDv.A09;
                break;
            case 10:
                enumC4152MDv = EnumC4152MDv.A0C;
                break;
            case 11:
                enumC4152MDv = EnumC4152MDv.A05;
                break;
            case 12:
                enumC4152MDv = EnumC4152MDv.A04;
                break;
            default:
                throw 18k.A1A();
        }
        c1811LGd.A02 = enumC4152MDv;
        C5078Mgb c5078Mgb = this.A03;
        if (c5078Mgb != null) {
            LI5 li5A01 = c5078Mgb.A01();
            c1811LGd.A06 = li5A01;
            c1811LGd.A07 = li5A01.A00;
        }
        C5072MgU c5072MgU = this.A02;
        C4279MJc c4279MJc = null;
        if (c5072MgU != null) {
            c1811LGd.A05 = c5072MgU.A01();
        }
        if (!this.A06) {
            enumC4140MDj = EnumC4140MDj.A03;
        }
        c1811LGd.A03 = enumC4140MDj;
        int iIntValue = this.A04.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                enumC4145MDo = EnumC4145MDo.A05;
            } else if (iIntValue == 2) {
                enumC4145MDo = EnumC4145MDo.A02;
            } else {
                if (iIntValue != 3) {
                    throw 18k.A1A();
                }
                enumC4145MDo = EnumC4145MDo.A04;
            }
        }
        c1811LGd.A01 = enumC4145MDo;
        MLK mlk = this.A01;
        if (mlk != null) {
            c1811LGd.A00 = mlk;
        }
        MXV mxv = this.A00;
        if (mxv != null) {
            LGK lgk = new LGK(r6);
            lgk.A0a(mxv.A00);
            lgk.A07 = new 2LP((1PS) null, (Function0) null, mxv.A01);
            lgk.A0P("");
            if (mlk != null && (mec = mlk.A00) != null) {
                lgk.A05 = mec;
            }
            lgk.A04 = MDy.A02;
            lgk.A06 = EnumC4139MDi.A02;
            c4279MJc = new C4279MJc();
            c4279MJc.A00 = lgk;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c1811LGd.A04 = c4279MJc;
        return c1811LGd.A0D(CallerContext.A08);
    }
}
