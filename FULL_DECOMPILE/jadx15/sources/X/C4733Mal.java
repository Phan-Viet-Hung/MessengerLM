package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mal, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4733Mal {
    public boolean A00 = false;

    public C4733Mal() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4733Mal) && this.A00 == ((C4733Mal) obj).A00);
    }

    public int hashCode() {
        return 2n6.A01(this.A00);
    }

    public String toString() {
        return ANR.A0v("ResponseComposerState(isEnabled=", this.A00);
    }
}
