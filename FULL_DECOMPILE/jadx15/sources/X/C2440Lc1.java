package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.Lc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2440Lc1 extends DataClassSuper {
    public HkZ A00;
    public C2495Ld6 A01;
    public NQU A02;
    public ThreadKey A03;
    public C5338Mmi A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2440Lc1) {
                C2440Lc1 c2440Lc1 = (C2440Lc1) obj;
                if (!csz.areEqual(this.A03, c2440Lc1.A03) || !csz.areEqual(this.A02, c2440Lc1.A02) || !csz.areEqual(this.A01, c2440Lc1.A01) || !csz.areEqual(this.A00, c2440Lc1.A00) || this.A07 != c2440Lc1.A07 || !csz.areEqual(this.A04, c2440Lc1.A04) || !csz.areEqual(this.A05, c2440Lc1.A05) || this.A08 != c2440Lc1.A08 || this.A06 != c2440Lc1.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A06, 2n6.A03(this.A08, (002.A05(this.A04, 2n6.A03(this.A07, 002.A05(this.A00, (002.A05(this.A02, 18k.A07(this.A03)) + 002.A04(this.A01)) * 31))) + 4HW.A07(this.A05)) * 31));
    }
}
