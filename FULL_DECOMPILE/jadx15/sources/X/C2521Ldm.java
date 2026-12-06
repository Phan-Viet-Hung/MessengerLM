package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ldm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2521Ldm extends DataClassSuper {
    public boolean A07 = false;
    public boolean A09 = false;
    public boolean A05 = false;
    public boolean A06 = true;
    public boolean A08 = false;
    public String A02 = null;
    public Long A01 = null;
    public AbstractC4520MSx A00 = null;
    public Fuk A03 = null;
    public boolean A04 = false;

    public C2521Ldm() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static /* synthetic */ C2521Ldm A01(C2521Ldm c2521Ldm, AbstractC4520MSx abstractC4520MSx, Long l, String str, Fuk fuk, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        if ((i & 1) != 0) {
            z = c2521Ldm.A07;
        }
        if ((i & 2) != 0) {
            z2 = c2521Ldm.A09;
        }
        if ((i & 4) != 0) {
            z3 = c2521Ldm.A05;
        }
        if ((i & 8) != 0) {
            z4 = c2521Ldm.A06;
        }
        if ((i & 16) != 0) {
            z5 = c2521Ldm.A08;
        }
        if ((i & 32) != 0) {
            str = c2521Ldm.A02;
        }
        if ((i & 64) != 0) {
            l = c2521Ldm.A01;
        }
        if ((i & 128) != 0) {
            abstractC4520MSx = c2521Ldm.A00;
        }
        if ((i & 256) != 0) {
            fuk = c2521Ldm.A03;
        }
        if ((i & 512) != 0) {
            z6 = c2521Ldm.A04;
        }
        C2521Ldm c2521Ldm2 = new C2521Ldm();
        c2521Ldm2.A07 = z;
        c2521Ldm2.A09 = z2;
        c2521Ldm2.A05 = z3;
        c2521Ldm2.A06 = z4;
        c2521Ldm2.A08 = z5;
        c2521Ldm2.A02 = str;
        c2521Ldm2.A01 = l;
        c2521Ldm2.A00 = abstractC4520MSx;
        c2521Ldm2.A03 = fuk;
        c2521Ldm2.A04 = z6;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2521Ldm2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2521Ldm) {
                C2521Ldm c2521Ldm = (C2521Ldm) obj;
                if (this.A07 != c2521Ldm.A07 || this.A09 != c2521Ldm.A09 || this.A05 != c2521Ldm.A05 || this.A06 != c2521Ldm.A06 || this.A08 != c2521Ldm.A08 || !csz.areEqual(this.A02, c2521Ldm.A02) || !csz.areEqual(this.A01, c2521Ldm.A01) || !csz.areEqual(this.A00, c2521Ldm.A00) || !csz.areEqual(this.A03, c2521Ldm.A03) || this.A04 != c2521Ldm.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A04, (((((((2n6.A03(this.A08, 2n6.A03(this.A06, 2n6.A03(this.A05, 2n6.A03(this.A09, 4HW.A0A(this.A07))))) + 18o.A03(this.A02)) * 31) + 002.A04(this.A01)) * 31) + 002.A04(this.A00)) * 31) + 18l.A04(this.A03)) * 31);
    }
}
