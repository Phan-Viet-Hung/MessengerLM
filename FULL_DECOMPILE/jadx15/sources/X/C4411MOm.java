package X;

/* JADX INFO: renamed from: X.MOm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4411MOm {
    public int A00;
    public int A01;
    public int A02;
    public int A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4411MOm) {
                C4411MOm c4411MOm = (C4411MOm) obj;
                if (this.A02 != c4411MOm.A02 || this.A01 != c4411MOm.A01 || this.A00 != c4411MOm.A00 || this.A03 != c4411MOm.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((this.A02 * 31) + this.A01) * 31) + this.A00) * 31) + this.A03;
    }

    public String toString() {
        return 0SF.A1A("ArenaSheetViewerPick(pointsInPlay=", ", payoutIfRight=", ", currentValue=", ", sharesHeld=", ")", this.A02, this.A01, this.A00, this.A03);
    }
}
