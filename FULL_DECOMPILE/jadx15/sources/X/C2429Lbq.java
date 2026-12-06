package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.Lbq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2429Lbq extends DataClassSuper {
    public CharSequence A00;
    public String A01;
    public String A02;
    public String A03;
    public List A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2429Lbq) {
                C2429Lbq c2429Lbq = (C2429Lbq) obj;
                if (!csz.areEqual(this.A02, c2429Lbq.A02) || !csz.areEqual(this.A03, c2429Lbq.A03) || !csz.areEqual(this.A00, c2429Lbq.A00) || !csz.areEqual(this.A04, c2429Lbq.A04) || !csz.areEqual(this.A01, c2429Lbq.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A04, ((((18o.A03(this.A02) * 31) + 18o.A03(this.A03)) * 31) + 002.A04(this.A00)) * 31) + 4HW.A07(this.A01);
    }
}
