package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lcy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2490Lcy extends DataClassSuper {
    public boolean A0C = false;
    public boolean A08 = false;
    public boolean A0B = false;
    public boolean A0E = false;
    public boolean A0D = false;
    public boolean A09 = false;
    public boolean A0A = false;
    public Integer A03 = null;
    public Integer A04 = null;
    public Boolean A00 = null;
    public Boolean A01 = null;
    public Boolean A02 = null;
    public String A07 = null;
    public String A06 = null;
    public Integer A05 = null;

    public C2490Lcy() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2490Lcy) {
                C2490Lcy c2490Lcy = (C2490Lcy) obj;
                if (this.A0C != c2490Lcy.A0C || this.A08 != c2490Lcy.A08 || this.A0B != c2490Lcy.A0B || this.A0E != c2490Lcy.A0E || this.A0D != c2490Lcy.A0D || this.A09 != c2490Lcy.A09 || this.A0A != c2490Lcy.A0A || !csz.areEqual(this.A03, c2490Lcy.A03) || !csz.areEqual(this.A04, c2490Lcy.A04) || !csz.areEqual(this.A00, c2490Lcy.A00) || !csz.areEqual(this.A01, c2490Lcy.A01) || !csz.areEqual(this.A02, c2490Lcy.A02) || !csz.areEqual(this.A07, c2490Lcy.A07) || !csz.areEqual(this.A06, c2490Lcy.A06) || !csz.areEqual(this.A05, c2490Lcy.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((2n6.A03(this.A0A, 2n6.A03(this.A09, 2n6.A03(this.A0D, 2n6.A03(this.A0E, 2n6.A03(this.A0B, 2n6.A03(this.A08, 4HW.A0A(this.A0C))))))) + 2n6.A00()) * 31) + 002.A04(this.A03)) * 31) + 002.A04(this.A04)) * 31) + 002.A04(this.A00)) * 31) + 002.A04(this.A01)) * 31) + 002.A04(this.A02)) * 31) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A06)) * 31) + 18l.A04(this.A05);
    }
}
