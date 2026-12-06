package X;

import android.text.Layout;
import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.text.FDSText;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHX extends AbstractC3495Ltz {
    public final Layout.Alignment A00;
    public final 1js A01;
    public final 1js A02;
    public final 1js A03;
    public final L78 A04;
    public final C5072MgU A05;
    public final C5078Mgb A06;
    public final C2454LcL A07;
    public final MBF A08;
    public final C2496Ld7 A09;
    public final C2496Ld7 A0A;
    public final C2496Ld7 A0B;
    public final Integer A0C;
    public final Integer A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;

    public LHX(Layout.Alignment alignment, 1js r4, 1js r5, 1js r6, L78 l78, C5072MgU c5072MgU, C5078Mgb c5078Mgb, C2454LcL c2454LcL, MBF mbf, C2496Ld7 c2496Ld7, C2496Ld7 c2496Ld8, C2496Ld7 c2496Ld9, Integer num, Integer num2, boolean z, boolean z2) {
        super("FDSTextPairing");
        this.A0D = num;
        this.A06 = c5078Mgb;
        this.A02 = r4;
        this.A0A = c2496Ld7;
        this.A0E = z;
        this.A0G = z2;
        this.A05 = c5072MgU;
        this.A01 = r5;
        this.A09 = c2496Ld8;
        this.A07 = c2454LcL;
        this.A03 = r6;
        this.A0B = c2496Ld9;
        this.A00 = alignment;
        this.A08 = mbf;
        this.A0F = true;
        this.A0C = num2;
        this.A04 = l78;
    }

    public static final 1js A03(MCC mcc, boolean z, boolean z2) {
        csz.A0n(mcc);
        if (!z || z2) {
            int iOrdinal = mcc.ordinal();
            if (iOrdinal != 2) {
                return iOrdinal != 1 ? 1js.A1h : 1js.A1i;
            }
            return 1js.A1j;
        }
        int iOrdinal2 = mcc.ordinal();
        if (iOrdinal2 != 2) {
            return iOrdinal2 != 1 ? 1js.A2C : 1js.A2D;
        }
        return 1js.A2E;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r10, MM5 mm5) throws 0Up {
        MCC mcc;
        EnumC4090MBk enumC4090MBk;
        Integer num;
        csz.A0q(r10, 0);
        switch (this.A08.ordinal()) {
            case 0:
                mcc = MCC.ON_SURFACE;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                mcc = MCC.ON_COLOR;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                mcc = MCC.ON_MEDIA;
                break;
            case 3:
                mcc = MCC.ON_OVERLAY;
                break;
            case 4:
                mcc = MCC.ON_OVERLAY_LIGHT;
                break;
            case 5:
                mcc = MCC.ON_OVERLAY_EXTRA_LIGHT;
                break;
            default:
                throw 18k.A1A();
        }
        1PS r5 = r10.A0D;
        csz.A0n(r5);
        C1829LGv c1829LGv = new C1829LGv(r5);
        int iIntValue = this.A0D.intValue();
        if (iIntValue == 0) {
            enumC4090MBk = EnumC4090MBk.LEVEL_1;
        } else if (iIntValue == 1) {
            enumC4090MBk = EnumC4090MBk.LEVEL_2;
        } else if (iIntValue == 2) {
            enumC4090MBk = EnumC4090MBk.LEVEL_3;
        } else {
            if (iIntValue != 3) {
                throw 18k.A1A();
            }
            enumC4090MBk = EnumC4090MBk.LEVEL_4;
        }
        c1829LGv.A00 = enumC4090MBk;
        C5078Mgb c5078Mgb = this.A06;
        c1829LGv.A0X(c5078Mgb != null ? new LI8(c5078Mgb.A01()) : null);
        1PW r6 = r5.A0E;
        1js r2 = this.A02;
        if (r2 == null) {
            int iOrdinal = mcc.ordinal();
            if (iOrdinal != 2) {
                r2 = iOrdinal != 1 ? 1js.A1h : 1js.A1i;
            } else {
                r2 = 1js.A1j;
            }
        }
        c1829LGv.A0a(FDSText.A05(r2, this.A0A, r6));
        LI7 li7 = null;
        C5072MgU c5072MgU = this.A05;
        if (c5072MgU != null) {
            li7 = new LI7(c5072MgU.A01());
        }
        c1829LGv.A0W(li7);
        1js r3 = this.A01;
        if (r3 == null) {
            r3 = A03(mcc, 001.A1T(c5078Mgb), this.A07 != null);
        }
        c1829LGv.A0Z(FDSText.A05(r3, this.A09, r6));
        LI9 li9 = null;
        int iIntValue2 = this.A0C.intValue();
        if (iIntValue2 == 0) {
            num = 0Rv.A00;
        } else {
            if (iIntValue2 != 1) {
                throw 18k.A1A();
            }
            num = 0Rv.A01;
        }
        c1829LGv.A09 = num;
        C2454LcL c2454LcL = this.A07;
        if (c2454LcL != null) {
            li9 = new LI9(c2454LcL.A00());
        }
        c1829LGv.A0Y(li9);
        1js r4 = this.A03;
        if (r4 == null) {
            int iOrdinal2 = mcc.ordinal();
            if (iOrdinal2 != 2) {
                r4 = iOrdinal2 != 1 ? 1js.A2C : 1js.A2D;
            } else {
                r4 = 1js.A2E;
            }
        }
        c1829LGv.A0F.A04(FDSText.A05(r4, this.A0B, r6).A01());
        c1829LGv.A0V(this.A00);
        L78 l78 = this.A04;
        c1829LGv.A0J(l78 != null ? l78.A01 : null);
        c1829LGv.A0B = this.A0E;
        c1829LGv.A0D = this.A0G;
        c1829LGv.A05 = mcc;
        c1829LGv.A0C = this.A0F;
        return c1829LGv.A0D(CallerContext.A08);
    }
}
