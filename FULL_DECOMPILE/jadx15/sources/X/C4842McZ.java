package X;

import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.creation.model.StoryPromptMetadata;

/* JADX INFO: renamed from: X.McZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4842McZ {
    public final int A00;
    public final int A01;
    public final MCF A02;
    public final MGL A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final boolean A08;
    public final PromptSummaryData A09;
    public final StoryPromptMetadata A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final boolean A0I;

    public C4842McZ(MCF mcf, MGL mgl, PromptSummaryData promptSummaryData, StoryPromptMetadata storyPromptMetadata, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, int i2, boolean z, boolean z2) {
        this.A04 = str;
        this.A06 = str2;
        this.A05 = str3;
        this.A07 = str4;
        this.A0E = str5;
        this.A0F = str6;
        this.A02 = mcf;
        this.A01 = i;
        this.A00 = i2;
        this.A03 = mgl;
        this.A0C = str7;
        this.A0G = str8;
        this.A0H = str9;
        this.A08 = z;
        this.A0I = z2;
        this.A09 = promptSummaryData;
        this.A0A = storyPromptMetadata;
        this.A0D = str10;
        this.A0B = str11;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4842McZ) {
                C4842McZ c4842McZ = (C4842McZ) obj;
                if (!this.A04.equals(c4842McZ.A04) || !this.A06.equals(c4842McZ.A06) || !this.A05.equals(c4842McZ.A05) || !this.A07.equals(c4842McZ.A07) || !csz.areEqual(this.A0E, c4842McZ.A0E) || !csz.areEqual(this.A0F, c4842McZ.A0F) || this.A02 != c4842McZ.A02 || this.A01 != c4842McZ.A01 || this.A00 != c4842McZ.A00 || this.A03 != c4842McZ.A03 || !this.A0C.equals(c4842McZ.A0C) || !csz.areEqual(this.A0G, c4842McZ.A0G) || !csz.areEqual(this.A0H, c4842McZ.A0H) || this.A08 != c4842McZ.A08 || this.A0I != c4842McZ.A0I || !csz.areEqual(this.A09, c4842McZ.A09) || !csz.areEqual(this.A0A, c4842McZ.A0A) || !csz.areEqual(this.A0D, c4842McZ.A0D) || !csz.A11() || !csz.areEqual(this.A0B, c4842McZ.A0B)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC1600L6t.A06((((2n6.A03(this.A0I, 2n6.A03(this.A08, (((002.A06(this.A0C, 002.A05(this.A03, (((002.A05(this.A02, (((002.A06(this.A07, 002.A06(this.A05, 002.A06(this.A06, 18k.A0A(this.A04)))) + 18o.A03(this.A0E)) * 31) + 18o.A03(this.A0F)) * 31) + this.A01) * 31) + this.A00) * 31)) + 18o.A03(this.A0G)) * 31) + 18o.A03(this.A0H)) * 31)) + 002.A04(this.A09)) * 31) + 002.A04(this.A0A)) * 31, 18o.A03(this.A0D)) + 4HW.A07(this.A0B);
    }

    public String toString() {
        String str = this.A04;
        String str2 = this.A06;
        String str3 = this.A05;
        String str4 = this.A07;
        String str5 = this.A0E;
        String str6 = this.A0F;
        MCF mcf = this.A02;
        int i = this.A01;
        int i2 = this.A00;
        MGL mgl = this.A03;
        String str7 = this.A0C;
        String str8 = this.A0G;
        String str9 = this.A0H;
        boolean z = this.A08;
        boolean z2 = this.A0I;
        PromptSummaryData promptSummaryData = this.A09;
        StoryPromptMetadata storyPromptMetadata = this.A0A;
        String str10 = this.A0D;
        String str11 = this.A0B;
        StringBuilder sbA0w = 001.A0w("ImagineCreateImage(imageId=", str);
        AbstractC1604L6x.A1O(sbA0w, str2);
        AbstractC1604L6x.A13(", imageRemoteUrl=", str3, str4, sbA0w);
        sbA0w.append(", requestId=");
        sbA0w.append(str5);
        AbstractC1604L6x.A1S(sbA0w, str6);
        sbA0w.append(", mediaType=");
        sbA0w.append(mcf);
        sbA0w.append(", mediaWidth=");
        sbA0w.append(i);
        sbA0w.append(", mediaHeight=");
        sbA0w.append(i2);
        sbA0w.append(", imagineType=");
        sbA0w.append(mgl);
        sbA0w.append(", bottomsheetSessionId=");
        sbA0w.append(str7);
        AbstractC1604L6x.A1T(sbA0w, str8);
        sbA0w.append(", userInteractionInfoId=");
        sbA0w.append(str9);
        sbA0w.append(", hasBeenEdited=");
        sbA0w.append(z);
        sbA0w.append(", hasBeenRegenerated=");
        sbA0w.append(z2);
        sbA0w.append(", promptSummaryData=");
        sbA0w.append(promptSummaryData);
        sbA0w.append(", storyPromptMetadata=");
        sbA0w.append(storyPromptMetadata);
        sbA0w.append(", recipeCaption=");
        sbA0w.append(str10);
        sbA0w.append(", ifyContentId=");
        sbA0w.append((String) null);
        return 4HX.A0l(", backgroundId=", str11, sbA0w);
    }
}
