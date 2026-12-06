package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M1h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3874M1h extends AbstractC4334MLf {
    public Function0 A00;
    public Function1 A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public C3874M1h() {
        L7B l7bA06 = L7B.A06(129);
        71o r1 = new 71o(5, (5Bx) null);
        super.A04 = false;
        super.A02 = false;
        super.A03 = false;
        super.A06 = false;
        super.A01 = false;
        super.A00 = false;
        super.A05 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A07 = false;
        this.A06 = false;
        this.A09 = false;
        this.A08 = true;
        this.A03 = false;
        this.A04 = false;
        this.A05 = false;
        this.A00 = l7bA06;
        this.A01 = r1;
        this.A02 = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3874M1h) {
                C3874M1h c3874M1h = (C3874M1h) obj;
                if (this.A07 != c3874M1h.A07 || this.A06 != c3874M1h.A06 || this.A09 != c3874M1h.A09 || this.A08 != c3874M1h.A08 || this.A03 != c3874M1h.A03 || this.A04 != c3874M1h.A04 || this.A05 != c3874M1h.A05 || !csz.areEqual(this.A00, c3874M1h.A00) || !csz.areEqual(this.A01, c3874M1h.A01) || this.A02 != c3874M1h.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = 2n6.A03(this.A09, 2n6.A03(this.A06, 4HW.A0A(this.A07)));
        int iA00 = 2n6.A00();
        return 2n6.A03(this.A02, 002.A05(this.A01, 002.A05(this.A00, 2n6.A03(this.A05, 2n6.A03(this.A04, 2n6.A03(this.A03, 2n6.A03(this.A08, (iA03 + iA00) * 31))))))) + iA00;
    }
}
