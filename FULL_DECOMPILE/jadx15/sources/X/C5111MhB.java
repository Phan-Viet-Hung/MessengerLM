package X;

/* JADX INFO: renamed from: X.MhB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5111MhB {
    public final MJE A00;
    public final Boolean A01;

    public C5111MhB(MJE mje, Boolean bool) {
        this.A00 = mje;
        this.A01 = bool;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5111MhB) {
                C5111MhB c5111MhB = (C5111MhB) obj;
                if (!csz.areEqual(this.A00, c5111MhB.A00) || !csz.areEqual(this.A01, c5111MhB.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (002.A04(this.A00) * 31) + 18l.A04(this.A01);
    }

    public String toString() {
        return 18n.A0U(this.A01, ", voiceSetting=", 001.A0t(this.A00, "UIState(nuxState="));
    }

    public C5111MhB() {
        this(null, null);
    }
}
