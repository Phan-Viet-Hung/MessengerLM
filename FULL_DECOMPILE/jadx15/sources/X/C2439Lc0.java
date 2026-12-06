package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.Lc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2439Lc0 extends DataClassSuper {
    public int A00;
    public Long A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public List A06;
    public boolean A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2439Lc0) {
                C2439Lc0 c2439Lc0 = (C2439Lc0) obj;
                if (!csz.areEqual(this.A02, c2439Lc0.A02) || !csz.areEqual(this.A03, c2439Lc0.A03) || !csz.areEqual(this.A04, c2439Lc0.A04) || !csz.areEqual(this.A01, c2439Lc0.A01) || !csz.areEqual(this.A06, c2439Lc0.A06) || this.A07 != c2439Lc0.A07 || this.A00 != c2439Lc0.A00 || !csz.areEqual(this.A05, c2439Lc0.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((2n6.A03(this.A07, 002.A05(this.A06, (((002.A06(this.A03, 18k.A0A(this.A02)) + 18o.A03(this.A04)) * 31) + 002.A04(this.A01)) * 31)) + this.A00) * 31) + 4HW.A07(this.A05);
    }
}
