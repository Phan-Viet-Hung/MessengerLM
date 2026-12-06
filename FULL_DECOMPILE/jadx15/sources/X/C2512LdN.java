package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.LdN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2512LdN extends DataClassSuper {
    public final int A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final List A04;
    public final boolean A05;
    public final boolean A06;

    public C2512LdN(String str, String str2, String str3, List list, int i, boolean z, boolean z2) {
        this.A05 = z;
        this.A03 = str;
        this.A02 = str2;
        this.A00 = i;
        this.A01 = str3;
        this.A04 = list;
        this.A06 = z2;
    }

    public static boolean A00(C2512LdN c2512LdN, Object obj, Yoq yoq, boolean z) {
        boolean z2 = c2512LdN.A05;
        return yoq.AYl(obj, new C2512LdN(c2512LdN.A03, c2512LdN.A02, c2512LdN.A01, c2512LdN.A04, c2512LdN.A00, z2, z));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2512LdN) {
                C2512LdN c2512LdN = (C2512LdN) obj;
                if (this.A05 != c2512LdN.A05 || !csz.areEqual(this.A03, c2512LdN.A03) || !csz.areEqual(this.A02, c2512LdN.A02) || this.A00 != c2512LdN.A00 || !csz.areEqual(this.A01, c2512LdN.A01) || !csz.areEqual(this.A04, c2512LdN.A04) || this.A06 != c2512LdN.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A06, (((((((((4HW.A0A(this.A05) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A02)) * 31) + this.A00) * 31) + 18o.A03(this.A01)) * 31) + 18l.A04(this.A04)) * 31);
    }
}
