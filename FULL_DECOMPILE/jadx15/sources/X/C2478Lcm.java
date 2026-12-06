package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lcm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2478Lcm extends DataClassSuper {
    public abZ A01 = abZ.A02;
    public MGI A00 = null;
    public String A03 = null;
    public String A02 = null;
    public String A04 = null;

    public C2478Lcm() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2478Lcm) {
                C2478Lcm c2478Lcm = (C2478Lcm) obj;
                if (this.A01 != c2478Lcm.A01 || this.A00 != c2478Lcm.A00 || !csz.areEqual(this.A03, c2478Lcm.A03) || !csz.areEqual(this.A02, c2478Lcm.A02) || !csz.areEqual(this.A04, c2478Lcm.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AbstractC1602L6v.A08((((18k.A07(this.A01) + 002.A04(this.A00)) * 31) + 18o.A03(this.A03)) * 31, 18o.A03(this.A02)) * 31) + 4HW.A07(this.A04);
    }
}
