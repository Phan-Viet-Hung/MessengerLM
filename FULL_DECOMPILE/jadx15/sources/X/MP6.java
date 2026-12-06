package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MP6 {
    public float A00;
    public int A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MP6) {
                MP6 mp6 = (MP6) obj;
                if (!csz.areEqual(this.A02, mp6.A02) || this.A03 != mp6.A03 || this.A01 != mp6.A01 || Float.compare(this.A00, mp6.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03((2n6.A03(this.A03, 18k.A0A(this.A02)) + this.A01) * 31, this.A00);
    }

    public String toString() {
        String str = this.A02;
        boolean z = this.A03;
        int i = this.A01;
        float f = this.A00;
        StringBuilder sbA0w = 001.A0w("CacheKey(url=", str);
        sbA0w.append(", isSelected=");
        sbA0w.append(z);
        sbA0w.append(", borderColor=");
        sbA0w.append(i);
        sbA0w.append(", scaleFactor=");
        sbA0w.append(f);
        return 002.A0P(sbA0w);
    }
}
