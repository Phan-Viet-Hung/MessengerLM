package X;

import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;

/* JADX INFO: renamed from: X.McK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4828McK {
    public final int A00;
    public final MGL A01;
    public final SuggestionsPromptMetadata A02;
    public final String A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    public C4828McK(MGL mgl, SuggestionsPromptMetadata suggestionsPromptMetadata, String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        csz.A0n(str);
        this.A04 = str;
        this.A03 = str2;
        this.A01 = mgl;
        this.A07 = z;
        this.A08 = z2;
        this.A06 = z3;
        this.A00 = i;
        this.A02 = suggestionsPromptMetadata;
        this.A05 = z4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4828McK) {
                C4828McK c4828McK = (C4828McK) obj;
                if (!this.A04.equals(c4828McK.A04) || !csz.areEqual(this.A03, c4828McK.A03) || this.A01 != c4828McK.A01 || this.A07 != c4828McK.A07 || this.A08 != c4828McK.A08 || this.A06 != c4828McK.A06 || this.A00 != c4828McK.A00 || !csz.areEqual(this.A02, c4828McK.A02) || this.A05 != c4828McK.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A05, (((2n6.A03(this.A06, 2n6.A03(this.A08, 2n6.A03(this.A07, 002.A05(this.A01, (18k.A0A(this.A04) + 18o.A03(this.A03)) * 31)))) + this.A00) * 31) + 18l.A04(this.A02)) * 31);
    }

    public String toString() {
        String str = this.A04;
        String str2 = this.A03;
        MGL mgl = this.A01;
        boolean z = this.A07;
        boolean z2 = this.A08;
        boolean z3 = this.A06;
        int i = this.A00;
        SuggestionsPromptMetadata suggestionsPromptMetadata = this.A02;
        boolean z4 = this.A05;
        StringBuilder sbA0w = 001.A0w("ImagineGenerationRequest(prompt=", str);
        sbA0w.append(", displayPrompt=");
        sbA0w.append(str2);
        sbA0w.append(", imagineType=");
        sbA0w.append(mgl);
        sbA0w.append(", isSuggestionPrompt=");
        sbA0w.append(z);
        sbA0w.append(", needsPromptSummarization=");
        sbA0w.append(z2);
        sbA0w.append(", isRegeneratingImage=");
        sbA0w.append(z3);
        sbA0w.append(", requestIndex=");
        sbA0w.append(i);
        sbA0w.append(", suggestionsPromptMetadata=");
        sbA0w.append(suggestionsPromptMetadata);
        return 7Bt.A0w(", isInitialRequest=", sbA0w, z4);
    }
}
