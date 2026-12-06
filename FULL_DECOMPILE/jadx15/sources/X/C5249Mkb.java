package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mkb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5249Mkb {
    public C2521Ldm A00;
    public 5db A01;

    public C5249Mkb() {
        C2521Ldm c2521Ldm = new C2521Ldm();
        c2521Ldm.A07 = false;
        c2521Ldm.A09 = false;
        c2521Ldm.A05 = false;
        c2521Ldm.A06 = true;
        c2521Ldm.A08 = false;
        c2521Ldm.A02 = null;
        c2521Ldm.A01 = null;
        c2521Ldm.A00 = null;
        c2521Ldm.A03 = null;
        c2521Ldm.A04 = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c2521Ldm;
    }

    public static void A00(C5985Mym c5985Mym, boolean z) {
        C5985Mym.A01(c5985Mym).A08(z);
        C5985Mym.A01(c5985Mym).A0A(z);
    }

    public static void A01(C5984Myl c5984Myl, boolean z) {
        ((C5249Mkb) c5984Myl.A0M.getValue()).A08(z);
        C5984Myl.A00(c5984Myl).A05(z);
    }

    public final void A02(Long l) {
        C2521Ldm c2521LdmA01 = C2521Ldm.A01(this.A00, null, l, null, null, 959, false, false, false, false, false, false);
        this.A00 = c2521LdmA01;
        5db r0 = this.A01;
        if (r0 != null) {
            r0.A00(c2521LdmA01);
        }
    }

    public final void A03(String str) {
        C2521Ldm c2521LdmA01 = C2521Ldm.A01(this.A00, null, null, str, null, 991, false, false, false, false, false, false);
        this.A00 = c2521LdmA01;
        5db r0 = this.A01;
        if (r0 != null) {
            r0.A00(c2521LdmA01);
        }
    }

    public final void A04(Fuk fuk) {
        C2521Ldm c2521LdmA01 = C2521Ldm.A01(this.A00, null, null, null, fuk, 767, false, false, false, false, false, false);
        this.A00 = c2521LdmA01;
        5db r0 = this.A01;
        if (r0 != null) {
            r0.A00(c2521LdmA01);
        }
    }

    public final void A05(boolean z) {
        C2521Ldm c2521LdmA01 = C2521Ldm.A01(this.A00, null, null, null, null, 511, false, false, false, false, false, z);
        this.A00 = c2521LdmA01;
        5db r0 = this.A01;
        if (r0 != null) {
            r0.A00(c2521LdmA01);
        }
    }

    public final void A06(boolean z) {
        C2521Ldm c2521LdmA01 = C2521Ldm.A01(this.A00, null, null, null, null, 1019, false, false, z, false, false, false);
        this.A00 = c2521LdmA01;
        5db r0 = this.A01;
        if (r0 != null) {
            r0.A00(c2521LdmA01);
        }
    }

    public final void A07(boolean z) {
        C2521Ldm c2521LdmA01 = C2521Ldm.A01(this.A00, null, null, null, null, 1015, false, false, false, z, false, false);
        this.A00 = c2521LdmA01;
        5db r0 = this.A01;
        if (r0 != null) {
            r0.A00(c2521LdmA01);
        }
    }

    public final void A08(boolean z) {
        C2521Ldm c2521LdmA01 = C2521Ldm.A01(this.A00, null, null, null, null, 1022, z, false, false, false, false, false);
        this.A00 = c2521LdmA01;
        5db r0 = this.A01;
        if (r0 != null) {
            r0.A00(c2521LdmA01);
        }
    }

    public final void A09(boolean z) {
        C2521Ldm c2521LdmA01 = C2521Ldm.A01(this.A00, null, null, null, null, 1007, false, false, false, false, z, false);
        this.A00 = c2521LdmA01;
        5db r0 = this.A01;
        if (r0 != null) {
            r0.A00(c2521LdmA01);
        }
    }

    public final void A0A(boolean z) {
        C2521Ldm c2521LdmA01 = C2521Ldm.A01(this.A00, null, null, null, null, 1021, false, z, false, false, false, false);
        this.A00 = c2521LdmA01;
        5db r0 = this.A01;
        if (r0 != null) {
            r0.A00(c2521LdmA01);
        }
    }
}
