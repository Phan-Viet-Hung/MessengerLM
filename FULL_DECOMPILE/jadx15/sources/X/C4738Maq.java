package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Maq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4738Maq {
    public String A00 = "";

    public C4738Maq() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4738Maq) && csz.areEqual(this.A00, ((C4738Maq) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18k.A0x("V4StreamingTextState(displayedText=", this.A00);
    }
}
