package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M4L extends MYH {
    public String A00;
    public String A01;
    public Yod A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M4L) {
                M4L m4l = (M4L) obj;
                if (!csz.areEqual(this.A00, m4l.A00) || !csz.areEqual(this.A01, m4l.A01) || !csz.areEqual(this.A02, m4l.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 002.A06(this.A01, 18k.A0A(this.A00)));
    }

    public String toString() {
        String str = this.A00;
        String str2 = this.A01;
        Yod yod = this.A02;
        StringBuilder sbA0w = 001.A0w("AiHomeSectionHScrollItem(listId=", str);
        AbstractC1604L6x.A1R(sbA0w, str2);
        return 18n.A0U(yod, ", personas=", sbA0w);
    }
}
