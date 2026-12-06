package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.LdP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2514LdP extends DataClassSuper {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;

    public C2514LdP(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.A00 = i;
        this.A07 = i2;
        this.A02 = i3;
        this.A01 = i4;
        this.A08 = i5;
        this.A05 = i6;
        this.A06 = i7;
        this.A03 = i8;
        this.A04 = i9;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2514LdP) {
                C2514LdP c2514LdP = (C2514LdP) obj;
                if (this.A00 != c2514LdP.A00 || this.A07 != c2514LdP.A07 || this.A02 != c2514LdP.A02 || this.A01 != c2514LdP.A01 || this.A08 != c2514LdP.A08 || this.A05 != c2514LdP.A05 || this.A06 != c2514LdP.A06 || this.A03 != c2514LdP.A03 || this.A04 != c2514LdP.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((((this.A00 * 31) + this.A07) * 31) + this.A02) * 31) + this.A01) * 31) + this.A08) * 31) + this.A05) * 31) + this.A06) * 31) + this.A03) * 31) + this.A04;
    }

    public C2514LdP() {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0);
    }
}
