package X;

/* JADX INFO: renamed from: X.Mac, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4724Mac {
    public final boolean A00;

    public C4724Mac(boolean z) {
        this.A00 = z;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4724Mac) && this.A00 == ((C4724Mac) obj).A00);
    }

    public int hashCode() {
        return 2n6.A01(this.A00);
    }

    public String toString() {
        return ANR.A0v("DragHandleHiddenUpdate(dragHandleHidden=", this.A00);
    }
}
