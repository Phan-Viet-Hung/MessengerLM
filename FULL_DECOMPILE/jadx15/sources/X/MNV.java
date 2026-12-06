package X;

import com.meta.metaai.imagine.service.model.SpotlightItem;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNV {
    public SpotlightItem A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MNV) {
                MNV mnv = (MNV) obj;
                if (!this.A00.equals(mnv.A00) || !this.A01.equals(mnv.A01)) {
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
        return 18n.A0U(this.A01, ", images=", 001.A0t(this.A00, "ImagineTopicalGenerateResponse(spotlightItem="));
    }
}
