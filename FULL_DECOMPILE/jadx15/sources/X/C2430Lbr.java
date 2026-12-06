package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.Lbr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2430Lbr extends DataClassSuper {
    public CharSequence A00;
    public String A01;
    public String A02;
    public String A03;
    public List A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2430Lbr) {
                C2430Lbr c2430Lbr = (C2430Lbr) obj;
                if (!csz.areEqual(this.A02, c2430Lbr.A02) || !csz.areEqual(this.A03, c2430Lbr.A03) || !csz.areEqual(this.A00, c2430Lbr.A00) || !csz.areEqual(this.A01, c2430Lbr.A01) || !csz.areEqual(this.A04, c2430Lbr.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A04, (002.A05(this.A00, ((18o.A03(this.A02) * 31) + 18o.A03(this.A03)) * 31) + 4HW.A07(this.A01)) * 31);
    }
}
