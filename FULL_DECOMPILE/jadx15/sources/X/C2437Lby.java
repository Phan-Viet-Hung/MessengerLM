package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lby, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2437Lby extends DataClassSuper {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2437Lby) {
                C2437Lby c2437Lby = (C2437Lby) obj;
                if (!csz.areEqual(this.A02, c2437Lby.A02) || !csz.areEqual(this.A00, c2437Lby.A00) || this.A06 != c2437Lby.A06 || !csz.areEqual(this.A04, c2437Lby.A04) || !csz.areEqual(this.A05, c2437Lby.A05) || !csz.areEqual(this.A03, c2437Lby.A03) || !csz.areEqual(this.A01, c2437Lby.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 002.A06(this.A03, 002.A06(this.A05, (2n6.A03(this.A06, 002.A06(this.A00, 18k.A0A(this.A02))) + 18o.A03(this.A04)) * 31)));
    }
}
