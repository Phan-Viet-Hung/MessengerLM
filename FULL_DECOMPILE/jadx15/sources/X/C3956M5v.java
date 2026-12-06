package X;

import com.meta.metaai.imagine.service.model.ImagineSuggestion;

/* JADX INFO: renamed from: X.M5v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3956M5v extends AbstractC4273MIw {
    public int A00;
    public ImagineSuggestion A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3956M5v) {
                C3956M5v c3956M5v = (C3956M5v) obj;
                if (!csz.areEqual(this.A01, c3956M5v.A01) || this.A00 != c3956M5v.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC1602L6v.A08(18k.A07(this.A01), this.A00);
    }

    public String toString() {
        ImagineSuggestion imagineSuggestion = this.A01;
        int i = this.A00;
        StringBuilder sbA0t = 001.A0t(imagineSuggestion, "Suggestion(suggestion=");
        AbstractC1603L6w.A1U(sbA0t, i);
        return 7Bt.A0w(", isStartingWithMemuOnboarding=", sbA0t, false);
    }
}
