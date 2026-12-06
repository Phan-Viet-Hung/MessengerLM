package X;

import java.util.List;

/* JADX INFO: renamed from: X.MhX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5133MhX {
    public final List A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;

    public C5133MhX(List list, boolean z, boolean z2, boolean z3) {
        this.A03 = z;
        this.A02 = z2;
        this.A01 = z3;
        this.A00 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5133MhX) {
                C5133MhX c5133MhX = (C5133MhX) obj;
                if (this.A03 != c5133MhX.A03 || this.A02 != c5133MhX.A02 || this.A01 != c5133MhX.A01 || !this.A00.equals(c5133MhX.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 2n6.A03(this.A01, 2n6.A03(this.A02, 4HW.A0A(this.A03))));
    }

    public String toString() {
        boolean z = this.A03;
        boolean z2 = this.A02;
        boolean z3 = this.A01;
        List list = this.A00;
        StringBuilder sbA0u = 18l.A0u("WritePromptsState(isVisible=", z);
        sbA0u.append(", isLoading=");
        sbA0u.append(z2);
        sbA0u.append(", isDisabled=");
        sbA0u.append(z3);
        return 18n.A0U(list, ", prompts=", sbA0u);
    }

    public C5133MhX() {
        this(QJa.A00, true, true, true);
    }
}
