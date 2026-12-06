package com.meta.metaai.imagine.service.model;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18o;
import X.2n6;
import X.4HW;
import X.4HX;
import X.AbstractC1603L6w;
import X.AbstractC1604L6x;
import X.C5408Mns;
import X.EnumC4205MFx;
import X.MC4;
import X.MCF;
import X.NRY;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineSuggestion implements Parcelable, NRY {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(10);
    public EnumC4205MFx A00;
    public MCF A01;
    public CreatorAttribution A02;
    public MC4 A03;
    public SuggestionsPromptMetadata A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public boolean A0D;
    public boolean A0E;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineSuggestion) {
                ImagineSuggestion imagineSuggestion = (ImagineSuggestion) obj;
                if (!csz.areEqual(this.A09, imagineSuggestion.A09) || !csz.areEqual(this.A05, imagineSuggestion.A05) || !csz.areEqual(this.A08, imagineSuggestion.A08) || this.A03 != imagineSuggestion.A03 || this.A01 != imagineSuggestion.A01 || this.A0E != imagineSuggestion.A0E || !csz.areEqual(this.A0B, imagineSuggestion.A0B) || !csz.areEqual(this.A0C, imagineSuggestion.A0C) || !csz.areEqual(this.A02, imagineSuggestion.A02) || !csz.areEqual(this.A04, imagineSuggestion.A04) || this.A0D != imagineSuggestion.A0D || !csz.areEqual(this.A07, imagineSuggestion.A07) || this.A00 != imagineSuggestion.A00 || !csz.areEqual(this.A0A, imagineSuggestion.A0A) || !csz.areEqual(this.A06, imagineSuggestion.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A05(this.A00, 002.A06(this.A07, 2n6.A03(this.A0D, (((((((2n6.A03(this.A0E, (002.A05(this.A03, (002.A06(this.A05, 18k.A0A(this.A09)) + 18o.A03(this.A08)) * 31) + 002.A04(this.A01)) * 31) + 18o.A03(this.A0B)) * 31) + 18o.A03(this.A0C)) * 31) + 002.A04(this.A02)) * 31) + 002.A04(this.A04)) * 31))) + 18o.A03(this.A0A)) * 31) + 4HW.A07(this.A06);
    }

    public String toString() {
        String str = this.A09;
        String str2 = this.A05;
        String str3 = this.A08;
        MC4 mc4 = this.A03;
        MCF mcf = this.A01;
        boolean z = this.A0E;
        String str4 = this.A0B;
        String str5 = this.A0C;
        CreatorAttribution creatorAttribution = this.A02;
        SuggestionsPromptMetadata suggestionsPromptMetadata = this.A04;
        boolean z2 = this.A0D;
        String str6 = this.A07;
        EnumC4205MFx enumC4205MFx = this.A00;
        String str7 = this.A0A;
        String str8 = this.A06;
        StringBuilder sbA0w = 001.A0w("ImagineSuggestion(prompt=", str);
        sbA0w.append(", displayPrompt=");
        sbA0w.append(str2);
        sbA0w.append(", imageUri=");
        sbA0w.append(str3);
        sbA0w.append(", intent=");
        sbA0w.append(mc4);
        sbA0w.append(", mediaType=");
        sbA0w.append(mcf);
        sbA0w.append(", isMediaPersonalized=");
        sbA0w.append(z);
        sbA0w.append(", requestId=");
        sbA0w.append(str4);
        AbstractC1604L6x.A1S(sbA0w, str5);
        sbA0w.append(", creatorAttribution=");
        sbA0w.append(creatorAttribution);
        sbA0w.append(", suggestionsPromptMetadata=");
        sbA0w.append(suggestionsPromptMetadata);
        sbA0w.append(", disablePromptEdit=");
        sbA0w.append(z2);
        sbA0w.append(", id=");
        sbA0w.append(str6);
        sbA0w.append(", promptSource=");
        sbA0w.append(enumC4205MFx);
        sbA0w.append(", promptId=");
        sbA0w.append(str7);
        return 4HX.A0l(", effectType=", str8, sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A09);
        parcel.writeString(this.A05);
        parcel.writeString(this.A08);
        18l.A10(parcel, this.A03);
        AbstractC1603L6w.A12(parcel, this.A01);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0C);
        CreatorAttribution creatorAttribution = this.A02;
        if (creatorAttribution == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            creatorAttribution.writeToParcel(parcel, i);
        }
        SuggestionsPromptMetadata suggestionsPromptMetadata = this.A04;
        if (suggestionsPromptMetadata == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            suggestionsPromptMetadata.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeString(this.A07);
        18l.A10(parcel, this.A00);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A06);
    }
}
