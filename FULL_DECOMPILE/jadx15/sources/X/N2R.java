package X;

import com.meta.metaai.imagine.service.model.ImagineSuggestion;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N2R implements NRK {
    public int A00;
    public ImagineSuggestion A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N2R) {
                N2R n2r = (N2R) obj;
                if (!csz.areEqual(this.A01, n2r.A01) || this.A00 != n2r.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A01) + this.A00;
    }

    public String toString() {
        ImagineSuggestion imagineSuggestion = this.A01;
        return AbstractC1604L6x.A0j(", itemIndex=", 001.A0t(imagineSuggestion, "SuggestionClicked(imagineSuggestion="), this.A00);
    }
}
