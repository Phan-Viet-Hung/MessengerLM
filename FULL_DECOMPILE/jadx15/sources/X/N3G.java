package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N3G implements NRN {
    public MQ2 A00;
    public EnumC4208MGa A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N3G) {
                N3G n3g = (N3G) obj;
                if (this.A01 != n3g.A01 || !csz.areEqual(this.A00, n3g.A00) || !csz.areEqual(this.A02, n3g.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A02, 002.A05(this.A00, 18k.A07(this.A01)));
    }

    public String toString() {
        EnumC4208MGa enumC4208MGa = this.A01;
        MQ2 mq2 = this.A00;
        String str = this.A02;
        StringBuilder sbA0t = 001.A0t(enumC4208MGa, "SuggestionItemClicked(type=");
        sbA0t.append(", item=");
        sbA0t.append(mq2);
        return 4HX.A0l(", itemIndex=", str, sbA0t);
    }
}
