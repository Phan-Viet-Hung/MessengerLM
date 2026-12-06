package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mzf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6031Mzf implements InterfaceC7002NbV {
    public C6031Mzf() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // X.NT1
    public Integer DXL() {
        return 0Rv.A0N;
    }

    @Override // X.NT1
    public /* bridge */ /* synthetic */ Object DYe(NT0 nt0) {
        csz.A0f(nt0);
        C2630Lg1 c2630Lg1 = new C2630Lg1();
        c2630Lg1.A00 = nt0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2630Lg1;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6031Mzf) && csz.A11());
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0t = 001.A0t((Object) null, "CdsTogglePasswordVisibilityTextInputAddOn(onClick=");
        sbA0t.append(", showPasswordAccessibilityLabel=");
        sbA0t.append((String) null);
        return 4HX.A0l(", hidePasswordAccessibilityLabel=", (String) null, sbA0t);
    }
}
