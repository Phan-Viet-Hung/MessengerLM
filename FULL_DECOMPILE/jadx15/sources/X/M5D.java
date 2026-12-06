package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M5D extends AbstractC4270MIt {
    public String A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof M5D) && csz.areEqual(this.A00, ((M5D) obj).A00));
    }

    public int hashCode() {
        String str = this.A00;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return 18k.A0x("CanvasEdit(imageUrl=", this.A00);
    }
}
