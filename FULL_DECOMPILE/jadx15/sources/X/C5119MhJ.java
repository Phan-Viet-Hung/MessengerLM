package X;

/* JADX INFO: renamed from: X.MhJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5119MhJ {
    public final float A00;
    public final int A01;
    public final Integer A02;

    public C5119MhJ(Integer num, float f, int i) {
        this.A01 = i;
        this.A00 = f;
        this.A02 = num;
    }

    public static 02y A00(Integer num, Object obj, float f, int i) {
        return new 02y(obj, new C5119MhJ(num, f, i));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5119MhJ) {
                C5119MhJ c5119MhJ = (C5119MhJ) obj;
                if (this.A01 != c5119MhJ.A01 || Float.compare(this.A00, c5119MhJ.A00) != 0 || !csz.areEqual(this.A02, c5119MhJ.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18o.A01(this.A01 * 31, this.A00) + 002.A04(this.A02);
    }

    public String toString() {
        int i = this.A01;
        float f = this.A00;
        Integer num = this.A02;
        StringBuilder sbA0s = 001.A0s(i, "HeaderStyle(fontWeight=");
        sbA0s.append(", fontSizeSp=");
        sbA0s.append(f);
        return 18n.A0U(num, ", lineHeight=", sbA0s);
    }
}
