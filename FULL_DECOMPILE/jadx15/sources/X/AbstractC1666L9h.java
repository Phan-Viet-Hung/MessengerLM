package X;

import android.content.res.TypedArray;

/* JADX INFO: renamed from: X.L9h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1666L9h {
    public final 7eu A00 = new 7eu();

    public 7eu A00() {
        int i;
        7eu r4 = this.A00;
        int i2 = r4.A0C;
        int[] iArr = r4.A0L;
        if (i2 != 1) {
            i = r4.A05;
            iArr[0] = i;
            int i3 = r4.A09;
            iArr[1] = i3;
            iArr[2] = i3;
        } else {
            int i4 = r4.A09;
            iArr[0] = i4;
            iArr[1] = i4;
            i = r4.A05;
            iArr[2] = i;
        }
        iArr[3] = i;
        float[] fArr = r4.A0K;
        if (i2 == 1) {
            fArr[0] = 0.0f;
            float f = r4.A02;
            fArr[1] = Math.min(f, 1.0f);
            fArr[2] = Math.min(f + r4.A00, 1.0f);
            fArr[3] = 1.0f;
            return r4;
        }
        float f2 = r4.A02;
        float f3 = 1.0f - f2;
        float f4 = r4.A00;
        fArr[0] = Math.max((f3 - f4) / 2.0f, 0.0f);
        fArr[1] = Math.max((f3 - 0.001f) / 2.0f, 0.0f);
        float f5 = f2 + 1.0f;
        fArr[2] = Math.min((f5 + 0.001f) / 2.0f, 1.0f);
        fArr[3] = Math.min((f5 + f4) / 2.0f, 1.0f);
        return r4;
    }

    public void A01(float f) {
        int iMin = (int) (Math.min(1.0f, Math.max(0.0f, f)) * 255.0f);
        7eu r3 = this.A00;
        r3.A05 = (iMin << 24) | (r3.A05 & 16777215);
    }

    public void A02(float f) {
        if (f < 0.0f) {
            throw 001.A0O(0SF.A0T("Given invalid dropoff value: ", f));
        }
        this.A00.A00 = f;
    }

    public void A03(float f) {
        int iMin = (int) (Math.min(1.0f, Math.max(0.0f, f)) * 255.0f);
        7eu r3 = this.A00;
        r3.A09 = (iMin << 24) | (r3.A09 & 16777215);
    }

    public void A04(int i) {
        if (i < 0) {
            throw 0SF.A05("Given invalid width: ", i);
        }
        this.A00.A08 = i;
    }

    public void A05(long j) {
        if (j < 0) {
            throw 7Bs.A0e("Given a negative duration: ", j);
        }
        this.A00.A0D = j;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0173 A[PHI: r0
      0x0173: PHI (r0v51 int) = (r0v50 int), (r0v52 int) binds: [B:38:0x00c3, B:40:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    public void A06(TypedArray typedArray) {
        if (typedArray.hasValue(3)) {
            7eu r1 = this.A00;
            r1.A0I = typedArray.getBoolean(3, r1.A0I);
        }
        if (typedArray.hasValue(0)) {
            7eu r2 = this.A00;
            r2.A0H = typedArray.getBoolean(0, r2.A0H);
        }
        if (typedArray.hasValue(1)) {
            A01(typedArray.getFloat(1, 0.3f));
        }
        if (typedArray.hasValue(11)) {
            A03(typedArray.getFloat(11, 1.0f));
        }
        if (typedArray.hasValue(7)) {
            A05(typedArray.getInt(7, (int) this.A00.A0D));
        }
        if (typedArray.hasValue(14)) {
            7eu r3 = this.A00;
            r3.A0A = typedArray.getInt(14, r3.A0A);
        }
        if (typedArray.hasValue(15)) {
            7eu r8 = this.A00;
            long j = typedArray.getInt(15, (int) r8.A0E);
            if (j < 0) {
                throw 7Bs.A0e("Given a negative repeat delay: ", j);
            }
            r8.A0E = j;
        }
        if (typedArray.hasValue(16)) {
            7eu r4 = this.A00;
            r4.A0B = typedArray.getInt(16, r4.A0B);
        }
        if (typedArray.hasValue(18)) {
            7eu r9 = this.A00;
            long j2 = typedArray.getInt(18, (int) r9.A0F);
            if (j2 < 0) {
                throw 7Bs.A0e("Given a negative start delay: ", j2);
            }
            r9.A0F = j2;
        }
        if (typedArray.hasValue(5)) {
            7eu r5 = this.A00;
            int i = typedArray.getInt(5, r5.A06);
            if (i != 1) {
                int i2 = 2;
                if (i != 2) {
                    i2 = 3;
                    if (i != 3) {
                        r5.A06 = 0;
                    } else {
                        r5.A06 = i2;
                    }
                } else {
                    r5.A06 = i2;
                }
            } else {
                r5.A06 = 1;
            }
        }
        if (typedArray.hasValue(17)) {
            7eu r6 = this.A00;
            if (typedArray.getInt(17, r6.A0C) != 1) {
                r6.A0C = 0;
            } else {
                r6.A0C = 1;
            }
        }
        if (typedArray.hasValue(6)) {
            A02(typedArray.getFloat(6, this.A00.A00));
        }
        if (typedArray.hasValue(9)) {
            A04(typedArray.getDimensionPixelSize(9, this.A00.A08));
        }
        if (typedArray.hasValue(8)) {
            7eu r7 = this.A00;
            int dimensionPixelSize = typedArray.getDimensionPixelSize(8, r7.A07);
            if (dimensionPixelSize < 0) {
                throw 0SF.A05("Given invalid height: ", dimensionPixelSize);
            }
            r7.A07 = dimensionPixelSize;
        }
        if (typedArray.hasValue(13)) {
            7eu r10 = this.A00;
            float f = typedArray.getFloat(13, r10.A02);
            if (f < 0.0f) {
                throw 001.A0O(0SF.A0T("Given invalid intensity value: ", f));
            }
            r10.A02 = f;
        }
        if (typedArray.hasValue(20)) {
            7eu r11 = this.A00;
            float f2 = typedArray.getFloat(20, r11.A04);
            if (f2 < 0.0f) {
                throw 001.A0O(0SF.A0T("Given invalid width ratio: ", f2));
            }
            r11.A04 = f2;
        }
        if (typedArray.hasValue(10)) {
            7eu r12 = this.A00;
            float f3 = typedArray.getFloat(10, r12.A01);
            if (f3 < 0.0f) {
                throw 001.A0O(0SF.A0T("Given invalid height ratio: ", f3));
            }
            r12.A01 = f3;
        }
        if (typedArray.hasValue(19)) {
            7eu r13 = this.A00;
            r13.A03 = typedArray.getFloat(19, r13.A03);
        }
    }
}
