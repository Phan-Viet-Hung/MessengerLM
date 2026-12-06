package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOY {
    public int A00;
    public int A01;
    public int A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOY) {
                MOY moy = (MOY) obj;
                if (this.A00 != moy.A00 || this.A01 != moy.A01 || this.A02 != moy.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A00 * 31) + this.A01) * 31) + this.A02;
    }

    public String toString() {
        return 0SF.A12("PageSelectedEvent(selectedPageIndex=", ", swipeOffsetX=", ", swipeOffsetY=", ")", this.A00, this.A01, this.A02);
    }
}
