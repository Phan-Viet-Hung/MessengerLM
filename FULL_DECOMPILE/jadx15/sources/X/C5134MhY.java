package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MhY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5134MhY {
    public AbstractC4269MIs A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    public static final C5134MhY A00(AbstractC4269MIs abstractC4269MIs, String str, boolean z, boolean z2, boolean z3) {
        csz.A0o(abstractC4269MIs);
        csz.A0g(str);
        C5134MhY c5134MhY = new C5134MhY();
        c5134MhY.A04 = z;
        c5134MhY.A00 = abstractC4269MIs;
        c5134MhY.A02 = z2;
        c5134MhY.A01 = str;
        c5134MhY.A03 = z3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5134MhY;
    }

    public static boolean A01(C5134MhY c5134MhY, Object obj, Yoq yoq, boolean z) {
        return yoq.AYl(obj, A00(c5134MhY.A00, c5134MhY.A01, c5134MhY.A04, z, c5134MhY.A03));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5134MhY) {
                C5134MhY c5134MhY = (C5134MhY) obj;
                if (this.A04 != c5134MhY.A04 || !csz.areEqual(this.A00, c5134MhY.A00) || this.A02 != c5134MhY.A02 || !csz.areEqual(this.A01, c5134MhY.A01) || this.A03 != c5134MhY.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, 002.A06(this.A01, 2n6.A03(this.A02, 002.A05(this.A00, 4HW.A0A(this.A04)))));
    }

    public String toString() {
        boolean z = this.A04;
        AbstractC4269MIs abstractC4269MIs = this.A00;
        boolean z2 = this.A02;
        String str = this.A01;
        boolean z3 = this.A03;
        StringBuilder sbA0u = 18l.A0u("InspirationUiState(isKeyboardVisible=", z);
        sbA0u.append(", contentState=");
        sbA0u.append(abstractC4269MIs);
        sbA0u.append(", disableInput=");
        sbA0u.append(z2);
        sbA0u.append(", placeholderText=");
        sbA0u.append(str);
        return 7Bt.A0w(", isImagineUpsellBannerVisible=", sbA0u, z3);
    }
}
