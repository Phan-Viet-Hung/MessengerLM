package X;

import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;

/* JADX INFO: renamed from: X.M5z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3960M5z extends AbstractC4273MIw {
    public final String A00;
    public final String A01;
    public final boolean A02;
    public final SuggestionsPromptMetadata A03;

    public C3960M5z(SuggestionsPromptMetadata suggestionsPromptMetadata, String str, String str2, boolean z) {
        csz.A0n(str);
        this.A01 = str;
        this.A00 = str2;
        this.A03 = suggestionsPromptMetadata;
        this.A02 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3960M5z) {
                C3960M5z c3960M5z = (C3960M5z) obj;
                if (!csz.areEqual(this.A01, c3960M5z.A01) || !csz.areEqual(this.A00, c3960M5z.A00) || !csz.areEqual(this.A03, c3960M5z.A03) || this.A02 != c3960M5z.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A02, (((18k.A0A(this.A01) + 18o.A03(this.A00)) * 31) + 18l.A04(this.A03)) * 31);
    }

    public String toString() {
        String str = this.A01;
        String str2 = this.A00;
        SuggestionsPromptMetadata suggestionsPromptMetadata = this.A03;
        boolean z = this.A02;
        StringBuilder sbA0w = 001.A0w("Prompt(prompt=", str);
        sbA0w.append(", displayPrompt=");
        sbA0w.append(str2);
        sbA0w.append(", suggestionsPromptMetadata=");
        sbA0w.append(suggestionsPromptMetadata);
        return 7Bt.A0w(", isStartingWithMemuOnboarding=", sbA0w, z);
    }
}
