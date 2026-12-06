package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOZ {
    public EnumC4085MBf A00;
    public MP9 A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOZ) {
                MOZ moz = (MOZ) obj;
                if (!csz.areEqual(this.A02, moz.A02) || this.A00 != moz.A00 || !csz.areEqual(this.A01, moz.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((18k.A0A(this.A02) + 002.A04(this.A00)) * 31) + 18l.A04(this.A01);
    }

    public String toString() {
        String str = this.A02;
        EnumC4085MBf enumC4085MBf = this.A00;
        MP9 mp9 = this.A01;
        StringBuilder sbA0w = 001.A0w("NuxVideoData(videoUrl=", str);
        sbA0w.append(", artwork=");
        sbA0w.append(enumC4085MBf);
        return 18n.A0U(mp9, ", corners=", sbA0w);
    }
}
