package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MfN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5014MfN {
    public static final float[] A07 = {0.0f, -12.0f, 12.0f};
    public static final float[] A08 = {1.0f, 1.0f, 1.0f};
    public static final float[] A09 = {0.0f, -24.0f, -56.0f};
    public static final float[] A03 = {0.0f, -4.0f, 4.0f};
    public static final float[] A04 = {0.0f, -4.0f, 5.0f};
    public static final float[] A05 = {0.0f, -8.0f, -14.0f};
    public static final float[] A06 = {0.0f, -3.6f, 0.0f};
    public static final float[] A0A = {0.0f, -12.0f, 12.0f};
    public static final float[] A00 = {1.0f, 0.95f, 0.9f};
    public static final float[] A0B = {0.0f, -4.9898806f, 11.643055f};
    public static final float[] A0C = {0.0f, -24.0f, -56.0f};
    public static final float[] A01 = {0.0f, 22.333637f, 46.18954f};
    public static final int[] A02 = {12, 52, 88};

    /* JADX WARN: Code duplicated, block: B:24:0x002c A[DONT_INVERT, PHI: r2 r5
      0x002c: PHI (r2v5 float) = (r2v2 float), (r2v6 float), (r2v6 float) binds: [B:65:0x008f, B:52:0x0072, B:23:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x002c: PHI (r5v3 float) = (r5v0 float), (r5v4 float), (r5v8 float) binds: [B:65:0x008f, B:52:0x0072, B:23:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x002e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0032  */
    /* JADX WARN: Code duplicated, block: B:31:0x0039 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x003b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0057  */
    /* JADX WARN: Code duplicated, block: B:40:0x005a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0064  */
    /* JADX WARN: Code duplicated, block: B:46:0x0066  */
    /* JADX WARN: Code duplicated, block: B:64:0x008e A[PHI: r2
      0x008e: PHI (r2v2 float) = (r2v0 float), (r2v6 float), (r2v6 float), (r2v6 float) binds: [B:63:0x008c, B:16:0x001a, B:49:0x006d, B:51:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0091  */
    /* JADX WARN: Code duplicated, block: B:68:0x0095  */
    /* JADX WARN: Code duplicated, block: B:71:0x009b A[PHI: r2 r5
      0x009b: PHI (r2v3 float) = (r2v2 float), (r2v2 float), (r2v5 float), (r2v5 float) binds: [B:67:0x0093, B:69:0x0096, B:26:0x0030, B:28:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x009b: PHI (r5v1 float) = (r5v0 float), (r5v0 float), (r5v3 float), (r5v3 float) binds: [B:67:0x0093, B:69:0x0096, B:26:0x0030, B:28:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    public static final MLO A00(int i, int i2, boolean z, boolean z2) {
        float[] fArr;
        float f;
        float f2;
        float f3;
        float f4;
        float[] fArr2;
        float[] fArr3;
        if (z) {
            fArr = z2 ? A0A : A03;
        } else {
            fArr = A07;
        }
        float f5 = (i < 0 || i >= 3) ? 0.0f : fArr[i];
        if (!z) {
            float[] fArr4 = A08;
            if (i < 0 || i >= 3) {
                f = 1.0f;
            } else {
                f = fArr4[i];
            }
            f2 = 0.0f;
            if (z) {
                if (z2) {
                    fArr3 = A0C;
                } else {
                    fArr3 = A06;
                }
                if (i >= 0 || i >= 3) {
                    f3 = 0.0f;
                } else {
                    f3 = fArr3[i];
                }
            } else {
                float[] fArr5 = A09;
                if (i >= 0 || i >= 3) {
                    f3 = 0.0f;
                } else {
                    f3 = fArr5[i];
                }
            }
            if (z) {
                if (z2) {
                    fArr2 = A0C;
                } else {
                    fArr2 = A05;
                }
                if (i >= 0 || i >= 3) {
                    f4 = 0.0f;
                } else {
                    f4 = fArr2[i];
                }
            } else {
                float[] fArr6 = A09;
                if (i >= 0 || i >= 3) {
                    f4 = 0.0f;
                } else {
                    f4 = fArr6[i];
                }
            }
            MLO mlo = new MLO();
            mlo.A00 = f5;
            mlo.A01 = f;
            mlo.A03 = f2;
            mlo.A04 = f3;
            mlo.A02 = f4;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return mlo;
        }
        if (z2) {
            f = (i < 0 || i >= 3) ? 1.0f : A00[i];
        } else {
            int i3 = i2;
            if (i2 < 1) {
                i3 = 1;
            }
            f = 185.0f / i3;
        }
        if (z) {
            if (z2) {
                f2 = (((i < 0 || i >= 3) ? 0.0f : A0B[i]) * i2) / 286.0f;
            } else {
                float[] fArr7 = A04;
                if (i < 0 || i >= 3) {
                    f2 = 0.0f;
                    if (z) {
                        float[] fArr8 = A09;
                        if (i >= 0) {
                            f3 = 0.0f;
                        } else {
                            f3 = 0.0f;
                        }
                    }
                } else {
                    f2 = fArr7[i];
                }
            }
            if (z2) {
                fArr3 = A0C;
            } else {
                fArr3 = A06;
            }
            if (i >= 0) {
                f3 = 0.0f;
            } else {
                f3 = 0.0f;
            }
        } else {
            f2 = 0.0f;
            if (z) {
                float[] fArr9 = A09;
                if (i >= 0) {
                    f3 = 0.0f;
                } else {
                    f3 = 0.0f;
                }
            } else {
                if (z2) {
                    fArr3 = A0C;
                } else {
                    fArr3 = A06;
                }
                if (i >= 0) {
                    f3 = 0.0f;
                } else {
                    f3 = 0.0f;
                }
            }
        }
        if (z) {
            if (z2) {
                fArr2 = A0C;
            } else {
                fArr2 = A05;
            }
            if (i >= 0) {
                f4 = 0.0f;
            } else {
                f4 = 0.0f;
            }
        } else {
            float[] fArr10 = A09;
            if (i >= 0) {
                f4 = 0.0f;
            } else {
                f4 = 0.0f;
            }
        }
        MLO mlo2 = new MLO();
        mlo2.A00 = f5;
        mlo2.A01 = f;
        mlo2.A03 = f2;
        mlo2.A04 = f3;
        mlo2.A02 = f4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mlo2;
    }
}
