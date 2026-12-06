package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mae, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4726Mae {
    public final AbstractC4513MSq A00;

    public C4726Mae() {
        M3f m3f = new M3f();
        m3f.A00 = 70;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = m3f;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4726Mae) && this.A00.equals(((C4726Mae) obj).A00) && csz.A11());
    }

    public int hashCode() {
        return 18k.A07(this.A00);
    }

    public String toString() {
        return 18n.A0U((Object) null, ", headerData=", 001.A0t(this.A00, "Open(expandBehavior="));
    }
}
