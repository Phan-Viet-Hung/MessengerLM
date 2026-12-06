package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M4I extends MYH {
    public C4799Mbq A00;
    public Yod A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M4I) {
                M4I m4i = (M4I) obj;
                if (!csz.areEqual(this.A00, m4i.A00) || !csz.areEqual(this.A01, m4i.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        return 18n.A0U(this.A01, ", personas=", 001.A0t(this.A00, "AiHomeFullSectionHeroItem(sectionMetadata="));
    }
}
