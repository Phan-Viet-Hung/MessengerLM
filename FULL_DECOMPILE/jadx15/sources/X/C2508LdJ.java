package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.List;

/* JADX INFO: renamed from: X.LdJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2508LdJ extends DataClassSuper {
    public boolean A00;
    public boolean A01;
    public final List A02;
    public final java.util.Map A03;
    public final boolean A04;

    public C2508LdJ(List list, java.util.Map map, boolean z, boolean z2, boolean z3) {
        this.A03 = map;
        this.A02 = list;
        this.A01 = z;
        this.A00 = z2;
        this.A04 = z3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2508LdJ) {
                C2508LdJ c2508LdJ = (C2508LdJ) obj;
                if (!csz.areEqual(this.A03, c2508LdJ.A03) || !csz.areEqual(this.A02, c2508LdJ.A02) || this.A01 != c2508LdJ.A01 || this.A00 != c2508LdJ.A00 || this.A04 != c2508LdJ.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A04, 2n6.A03(this.A00, 2n6.A03(this.A01, 002.A05(this.A02, 18k.A07(this.A03)))));
    }

    public C2508LdJ() {
        this(QJa.A00, 4NS.A0N(), false, false, false);
    }
}
