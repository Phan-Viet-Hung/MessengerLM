package X;

import android.widget.ImageView;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LH2 extends LH3 implements InterfaceC6722NSq {
    public CharSequence A00;
    public Integer A01;

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        return null;
    }

    @Override // X.LH3
    public void A0P(CharSequence charSequence) {
        this.A00 = charSequence;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0107  */
    @Override // X.InterfaceC6722NSq
    public 2Ib ASp(C4439MPo c4439MPo, int i) {
        EnumC4248MHx enumC4248MHx;
        float f;
        csz.A0q(c4439MPo, 1);
        if (i <= 24) {
            enumC4248MHx = EnumC4248MHx.SIZE_10;
            f = 12.0f;
        } else if (i <= 32) {
            enumC4248MHx = EnumC4248MHx.SIZE_12;
            f = 16.0f;
        } else {
            enumC4248MHx = EnumC4248MHx.SIZE_16;
            f = 20.0f;
        }
        1PS r4 = this.A02;
        2Ib r2 = 2IW.A00(r4);
        1PW r1 = r4.A0E;
        1k7 r0 = c4439MPo.A03;
        boolean zA07 = r0 != null ? 1k7.A02.A07(r0.A00) : 1k7.A03(c4439MPo.A05.A0B);
        Integer num = this.A01;
        int i2 = 0;
        switch (num == null ? -1 : num.intValue()) {
            case 0:
                int iOrdinal = enumC4248MHx.ordinal();
                if (iOrdinal == 1) {
                    i2 = 2132541747;
                } else {
                    i2 = 2132541748;
                    if (iOrdinal != 2) {
                        i2 = 2132541749;
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                int iOrdinal2 = enumC4248MHx.ordinal();
                if (iOrdinal2 == 1) {
                    i2 = 2132541750;
                } else {
                    i2 = 2132541751;
                    if (iOrdinal2 != 2) {
                        i2 = 2132541752;
                    }
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                int iOrdinal3 = enumC4248MHx.ordinal();
                if (iOrdinal3 == 1) {
                    i2 = 2132541753;
                    if (zA07) {
                        i2 = 2132476109;
                    }
                } else {
                    i2 = 2132541754;
                    if (iOrdinal3 != 2) {
                        i2 = 2132541755;
                    }
                }
                break;
            case 3:
                int iOrdinal4 = enumC4248MHx.ordinal();
                if (iOrdinal4 == 1) {
                    i2 = 2132541756;
                } else {
                    i2 = 2132541757;
                    if (iOrdinal4 != 2) {
                        i2 = 2132541758;
                    }
                }
                break;
            case 4:
                int iOrdinal5 = enumC4248MHx.ordinal();
                if (iOrdinal5 == 1) {
                    i2 = 2132541759;
                } else {
                    i2 = 2132541760;
                    if (iOrdinal5 != 2) {
                        i2 = 2132541761;
                    }
                }
                break;
            case 5:
                int iOrdinal6 = enumC4248MHx.ordinal();
                if (iOrdinal6 == 1) {
                    i2 = 2132541762;
                } else {
                    i2 = 2132541763;
                    if (iOrdinal6 != 2) {
                        i2 = 2132541764;
                    }
                }
                break;
            case 6:
                int iOrdinal7 = enumC4248MHx.ordinal();
                if (iOrdinal7 == 1) {
                    i2 = 2132541765;
                } else {
                    i2 = 2132541766;
                    if (iOrdinal7 != 2) {
                        i2 = 2132541767;
                    }
                }
                break;
            case 7:
                int iOrdinal8 = enumC4248MHx.ordinal();
                if (iOrdinal8 == 1) {
                    i2 = 2132541768;
                } else {
                    i2 = 2132541769;
                    if (iOrdinal8 == 2) {
                        i2 = 2132541768;
                    }
                }
                break;
        }
        AbstractC1602L6v.A1B(r1.A08(i2), ImageView.ScaleType.CENTER, r2, true);
        r2.A0R(0.0f);
        r2.A0Q(0.0f);
        r2.A0f(f);
        r2.A0S(f);
        int iA01 = c4439MPo.A01(c4439MPo.A01);
        int iA00 = 0AL.A00(r4.A0B, 1.0f);
        9A6 r3 = Fv3.A0Z();
        r3.setShape(1);
        r3.setColor(iA01);
        r3.setStroke(iA00, c4439MPo.A01(c4439MPo.A01));
        r2.A1D(r3);
        r2.A1m(this.A00);
        return r2;
    }

    @Override // X.InterfaceC6722NSq
    public Float DYl(int i) {
        EnumC4248MHx enumC4248MHx;
        if (i <= 24) {
            enumC4248MHx = EnumC4248MHx.SIZE_10;
        } else {
            enumC4248MHx = i <= 32 ? EnumC4248MHx.SIZE_12 : EnumC4248MHx.SIZE_16;
        }
        return Float.valueOf(enumC4248MHx.mSizeDp + 1.0f);
    }
}
