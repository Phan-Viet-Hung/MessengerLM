package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.L7r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1624L7r extends DataClassSuper {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;

    public C1624L7r(int i, int i2, int i3, int i4) {
        this.A01 = i;
        this.A03 = i2;
        this.A02 = i3;
        this.A00 = i4;
    }

    public final float A00(C1624L7r c1624L7r) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = c1624L7r.A02;
        int i6 = c1624L7r.A01;
        if (i5 - i6 != 0) {
            int i7 = c1624L7r.A00;
            int i8 = c1624L7r.A03;
            if (i7 - i8 != 0 && (i = this.A01) < i5 && i6 < (i2 = this.A02) && (i3 = this.A03) < i7 && i8 < (i4 = this.A00)) {
                if (i < i6) {
                    i = i6;
                }
                if (i3 < i8) {
                    i3 = i8;
                }
                if (i2 <= i5) {
                    i5 = i2;
                }
                if (i4 <= i7) {
                    i7 = i4;
                }
                return ((i5 - i) * (i7 - i3)) / ((i2 - i) * (i4 - i3));
            }
        }
        return 0.0f;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1624L7r) {
                C1624L7r c1624L7r = (C1624L7r) obj;
                if (this.A01 != c1624L7r.A01 || this.A03 != c1624L7r.A03 || this.A02 != c1624L7r.A02 || this.A00 != c1624L7r.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((this.A01 * 31) + this.A03) * 31) + this.A02) * 31) + this.A00;
    }

    public String toString() {
        return 0SF.A1A("ImmutableRect(left=", ", top=", ", right=", ", bottom=", ")", this.A01, this.A03, this.A02, this.A00);
    }
}
