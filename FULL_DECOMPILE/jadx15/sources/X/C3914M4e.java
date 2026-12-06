package X;

/* JADX INFO: renamed from: X.M4e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3914M4e extends AbstractC4520MSx {
    public final boolean A00;
    public final boolean A01;
    public final String A02;
    public final boolean A03;
    public final boolean A04;

    public C3914M4e(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A01 = z;
        this.A04 = z2;
        this.A03 = z3;
        this.A02 = str;
        this.A00 = z4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3914M4e) {
                C3914M4e c3914M4e = (C3914M4e) obj;
                if (this.A01 != c3914M4e.A01 || this.A04 != c3914M4e.A04 || this.A03 != c3914M4e.A03 || !csz.areEqual(this.A02, c3914M4e.A02) || this.A00 != c3914M4e.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A00, (2n6.A03(this.A03, 2n6.A03(this.A04, 4HW.A0A(this.A01))) + 18o.A03(this.A02)) * 31);
    }

    public String toString() {
        boolean z = this.A01;
        boolean z2 = this.A04;
        boolean z3 = this.A03;
        String str = this.A02;
        boolean z4 = this.A00;
        StringBuilder sbA0u = 18l.A0u("ENDED(endedByUser=", z);
        sbA0u.append(", isSessionTimeout=");
        sbA0u.append(z2);
        sbA0u.append(", isCallTimeout=");
        sbA0u.append(z3);
        sbA0u.append(", endReason=");
        sbA0u.append(str);
        return 7Bt.A0w(", connectionDropped=", sbA0u, z4);
    }

    public C3914M4e() {
        this(null, false, false, false, false);
    }
}
