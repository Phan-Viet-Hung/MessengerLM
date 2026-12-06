package X;

/* JADX INFO: renamed from: X.M7h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3984M7h extends AbstractC4347MLs {
    public final C4834McQ A00;
    public final String A01;

    public C3984M7h(C4834McQ c4834McQ, String str) {
        this.A00 = c4834McQ;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3984M7h) {
                C3984M7h c3984M7h = (C3984M7h) obj;
                if (!csz.areEqual(this.A00, c3984M7h.A00) || !csz.areEqual(this.A01, c3984M7h.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        return 4HX.A0l(", key=", this.A01, 001.A0t(this.A00, "LatexEntity(latex="));
    }
}
