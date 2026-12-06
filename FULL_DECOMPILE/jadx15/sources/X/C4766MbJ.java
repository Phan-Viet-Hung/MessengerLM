package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MbJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4766MbJ {
    public C4449MPz A00 = null;
    public List A01 = null;

    public C4766MbJ() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4766MbJ) {
                C4766MbJ c4766MbJ = (C4766MbJ) obj;
                if (!csz.areEqual(this.A00, c4766MbJ.A00) || !csz.areEqual(this.A01, c4766MbJ.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (002.A04(this.A00) * 31) + 18l.A04(this.A01);
    }

    public String toString() {
        return 18n.A0U(this.A01, ", voiceOptions=", 001.A0t(this.A00, "MetaAIVoiceSettings(selectedVoice="));
    }
}
