package X;

/* JADX INFO: renamed from: X.N7p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6236N7p implements Comparable {
    public int A00;
    public int A01;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C6236N7p c6236N7p = (C6236N7p) obj;
        csz.A0n(c6236N7p);
        int i = this.A01;
        int i2 = c6236N7p.A01;
        if (i == i2) {
            i = this.A00;
            i2 = c6236N7p.A00;
        }
        return csz.A00(i, i2);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6236N7p) {
                C6236N7p c6236N7p = (C6236N7p) obj;
                if (this.A01 != c6236N7p.A01 || this.A00 != c6236N7p.A00) {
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
        return 0SF.A0q("GridPosition(sectionIndex=", ", itemIndex=", ")", this.A01, this.A00);
    }
}
