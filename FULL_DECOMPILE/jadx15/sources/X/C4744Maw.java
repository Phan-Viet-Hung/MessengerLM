package X;

/* JADX INFO: renamed from: X.Maw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4744Maw {
    public final int A00;
    public final int A01;

    public C4744Maw(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4744Maw) {
                C4744Maw c4744Maw = (C4744Maw) obj;
                if (this.A01 != c4744Maw.A01 || this.A00 != c4744Maw.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }

    public String toString() {
        return 0SF.A0q("ArenaXmdsIcon(outlineRes=", ", filledRes=", ")", this.A01, this.A00);
    }
}
