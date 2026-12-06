package X;

import android.content.Context;

/* JADX INFO: renamed from: X.Mzk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6036Mzk implements InterfaceC6996NbP {
    public Integer A00;
    public Integer A01;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.NSW
    public /* bridge */ /* synthetic */ Object FZM(Context context, NS1 ns1) throws 0Up {
        3IL r4;
        Integer num;
        int i;
        int i2;
        boolean zA1Q = 18m.A1Q(context, ns1);
        int iIntValue = this.A00.intValue();
        if (iIntValue == 0) {
            r4 = 3IL.A0W;
        } else {
            if (iIntValue != zA1Q) {
                throw 18k.A1A();
            }
            r4 = 3IL.A09;
        }
        int iIntValue2 = this.A01.intValue();
        if (iIntValue2 == zA1Q) {
            num = 0Rv.A1P;
        } else {
            if (iIntValue2 != 0) {
                throw 18k.A1A();
            }
            num = 0Rv.A15;
        }
        C6045Mzt c6045Mzt = new C6045Mzt(r4, num);
        Integer num2 = 0Rv.A00;
        int iIntValue3 = this.A01.intValue();
        if (iIntValue3 == zA1Q) {
            i = 32;
        } else {
            if (iIntValue3 != 0) {
                throw 18k.A1A();
            }
            i = 36;
        }
        M3Q m3q = M3Q.A00;
        if (iIntValue3 == zA1Q) {
            i2 = 6;
        } else {
            if (iIntValue3 != 0) {
                throw 18k.A1A();
            }
            i2 = 4;
        }
        Integer num3 = 0Rv.A01;
        Y8J y8j = new Y8J(num2, num3, num3);
        int iIntValue4 = this.A01.intValue();
        if (iIntValue4 != zA1Q) {
            if (iIntValue4 != 0) {
                throw 18k.A1A();
            }
            num3 = 0Rv.A0C;
        }
        return new C4841McY(new C6034Mzi(r4, num3), m3q, null, y8j, c6045Mzt, 6, 8, null, null, null, null, 0.5f, i, 0, 0, 16, 16, i2);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6036Mzk) {
                C6036Mzk c6036Mzk = (C6036Mzk) obj;
                if (this.A00 != c6036Mzk.A00 || this.A01 != c6036Mzk.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iIntValue = this.A00.intValue();
        int iA08 = Dhk.A08(1 != iIntValue ? "DEFAULT" : "EMPHASIZED", iIntValue);
        int iIntValue2 = this.A01.intValue();
        return 4HW.A09(1 != iIntValue2 ? "LARGE" : "MEDIUM", iIntValue2, iA08);
    }

    public String toString() {
        String str;
        String str2;
        Integer num = this.A00;
        Integer num2 = this.A01;
        if (num != null) {
            str = 1 - num.intValue() != 0 ? "DEFAULT" : "EMPHASIZED";
        } else {
            str = "null";
        }
        if (num2 != null) {
            str2 = 1 - num2.intValue() != 0 ? "LARGE" : "MEDIUM";
        } else {
            str2 = "null";
        }
        return AbstractC1600L6t.A12("CdsTextButtonVariant(color=", str, ", size=", str2);
    }
}
