package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lbs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2431Lbs extends DataClassSuper {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2431Lbs) {
                C2431Lbs c2431Lbs = (C2431Lbs) obj;
                if (!csz.areEqual(this.A00, c2431Lbs.A00) || !csz.areEqual(this.A03, c2431Lbs.A03) || !csz.areEqual(this.A04, c2431Lbs.A04) || !csz.areEqual(this.A01, c2431Lbs.A01) || !csz.areEqual(this.A02, c2431Lbs.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((18o.A03(this.A00) * 31) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A02);
    }
}
