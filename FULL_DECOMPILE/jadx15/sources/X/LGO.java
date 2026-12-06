package X;

import android.util.LruCache;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LGO extends AbstractC5347Mmr {
    public C5036Mfn A00;
    public EnumC4056MAb A01;
    public MDT A02;
    public Integer A03;
    public float[] A04 = {0.0f, 0.0f, 0.0f, 0.0f};
    public final 1PS A05;

    public LGO(MDT mdt, 1PS r3) {
        this.A05 = r3;
        this.A02 = mdt;
        this.A03 = 1k7.A03(r3.A0B) ? 0Rv.A01 : 0Rv.A00;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c5 A[PHI: r3
      0x00c5: PHI (r3v4 X.9A6) = (r3v1 X.9A6), (r3v7 X.9A6) binds: [B:36:0x00bc, B:23:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c9 A[PHI: r0 r3 r6
      0x00c9: PHI (r0v6 X.1js) = (r0v2 X.1js), (r0v13 X.1js) binds: [B:34:0x00b6, B:21:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x00c9: PHI (r3v3 X.9A6) = (r3v1 X.9A6), (r3v7 X.9A6) binds: [B:34:0x00b6, B:21:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x00c9: PHI (r6v1 X.1PS) = (r6v0 X.1PS), (r6v2 X.1PS) binds: [B:34:0x00b6, B:21:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    public final 9A6 A00() {
        1PS r6;
        9A6 r3;
        1js r0;
        int iA01;
        EnumC4056MAb enumC4056MAb = this.A01;
        if (enumC4056MAb == null) {
            throw 001.A0P();
        }
        int iOrdinal = enumC4056MAb.ordinal();
        if (iOrdinal == 1) {
            MDT mdt = this.A02;
            switch (mdt.ordinal()) {
                case 0:
                case TonePalette.NEUTRAL /* 1 */:
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                case 3:
                case 5:
                    r6 = this.A05;
                    float[] fArr = this.A04;
                    Integer num = this.A03;
                    LruCache lruCache = AbstractC4966Mea.A00;
                    4HX.A0z(0, 1, r6, fArr, num);
                    r3 = AbstractC4966Mea.A00(r6, fArr);
                    r3.setAlpha(0);
                    r0 = mdt.overlayColor;
                    if (r0 != null) {
                        iA01 = Fv5.A01(r0, r6);
                    } else {
                        int iIntValue = num.intValue();
                        if (iIntValue == 0) {
                            iA01 = -12171189;
                        } else {
                            if (iIntValue != 1) {
                                throw 18k.A1A();
                            }
                            iA01 = -1;
                        }
                    }
                    break;
                case 4:
                    1PS r4 = this.A05;
                    float[] fArr2 = this.A04;
                    Integer num2 = this.A03;
                    LruCache lruCache2 = AbstractC4966Mea.A00;
                    4HX.A0z(0, 1, r4, fArr2, num2);
                    9A6 r1 = AbstractC4966Mea.A00(r4, fArr2);
                    r1.setColor(AbstractC4472MQx.A00(num2));
                    r1.setAlpha(0);
                    return r1;
                default:
                    throw 18k.A1A();
            }
        } else {
            if (iOrdinal != 0) {
                if (iOrdinal != 2) {
                    throw 18n.A0L(enumC4056MAb, "Unknown OverlayShape: ");
                }
                throw new UnsupportedOperationException(001.A0j(".overlayType", 001.A0t(this, "Custom Drawable is not yet supported: ")));
            }
            MDT mdt2 = this.A02;
            switch (mdt2.ordinal()) {
                case 0:
                case TonePalette.NEUTRAL /* 1 */:
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                case 3:
                case 5:
                    r6 = this.A05;
                    Integer num3 = this.A03;
                    LruCache lruCache3 = AbstractC4966Mea.A00;
                    csz.A0q(r6, 0);
                    csz.A0f(num3);
                    r3 = Fv6.A0j();
                    r3.setShape(1);
                    r3.setAlpha(0);
                    r0 = mdt2.overlayColor;
                    if (r0 != null) {
                        iA01 = Fv5.A01(r0, r6);
                    } else {
                        int iIntValue2 = num3.intValue();
                        if (iIntValue2 == 0) {
                            iA01 = -12171189;
                        } else {
                            if (iIntValue2 != 1) {
                                throw 18k.A1A();
                            }
                            iA01 = -1;
                        }
                    }
                    break;
                case 4:
                    Integer num4 = this.A03;
                    LruCache lruCache4 = AbstractC4966Mea.A00;
                    csz.A0q(num4, 1);
                    9A6 r2 = Fv6.A0j();
                    r2.setShape(1);
                    r2.setColor(AbstractC4472MQx.A00(num4));
                    r2.setAlpha(0);
                    return r2;
                default:
                    throw 18k.A1A();
            }
        }
        r3.setColor(iA01);
        return r3;
    }

    public void A01(float f) {
        float[] fArr = new float[4];
        Fv8.A1S(fArr, f);
        this.A04 = fArr;
    }
}
