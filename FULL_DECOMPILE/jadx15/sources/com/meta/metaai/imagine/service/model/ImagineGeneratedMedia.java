package com.meta.metaai.imagine.service.model;

import X.001;
import X.002;
import X.02y;
import X.18k;
import X.18l;
import X.18m;
import X.18n;
import X.18o;
import X.2n6;
import X.4HW;
import X.4HX;
import X.7Bt;
import X.ANS;
import X.AbstractC1602L6v;
import X.AbstractC1604L6x;
import X.C5408Mns;
import X.MCF;
import X.MGL;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineGeneratedMedia implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(9);
    public final MCF A00;
    public final MGL A01;
    public final PromptSummaryData A02;
    public final MediaEditE2eeParams A03;
    public final SuggestionsPromptMetadata A04;
    public final Boolean A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final List A0J;
    public final 02y A0K;
    public final boolean A0L;
    public final boolean A0M;

    public ImagineGeneratedMedia(MCF mcf, MGL mgl, PromptSummaryData promptSummaryData, MediaEditE2eeParams mediaEditE2eeParams, SuggestionsPromptMetadata suggestionsPromptMetadata, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, List list, 02y r22, boolean z, boolean z2) {
        18m.A1A(str, str2, str3);
        ANS.A1H(mcf, r22, mgl);
        this.A0G = str;
        this.A08 = str2;
        this.A09 = str3;
        this.A07 = str4;
        this.A0D = str5;
        this.A0C = str6;
        this.A00 = mcf;
        this.A0K = r22;
        this.A01 = mgl;
        this.A0F = str7;
        this.A0H = str8;
        this.A02 = promptSummaryData;
        this.A04 = suggestionsPromptMetadata;
        this.A0M = z;
        this.A0I = str9;
        this.A06 = str10;
        this.A05 = bool;
        this.A0J = list;
        this.A0L = z2;
        this.A03 = mediaEditE2eeParams;
        this.A0B = str11;
        this.A0A = str12;
        this.A0E = str13;
    }

    public static /* synthetic */ ImagineGeneratedMedia A00(PromptSummaryData promptSummaryData, ImagineGeneratedMedia imagineGeneratedMedia, SuggestionsPromptMetadata suggestionsPromptMetadata, String str, String str2, List list, 02y r46, int i) {
        SuggestionsPromptMetadata suggestionsPromptMetadata2 = suggestionsPromptMetadata;
        String str3 = str;
        String str4 = str2;
        List list2 = list;
        02y r3 = r46;
        if ((i & 1) != 0) {
            str3 = imagineGeneratedMedia.A0G;
        }
        if ((i & 2) != 0) {
            str4 = imagineGeneratedMedia.A08;
        }
        String str5 = imagineGeneratedMedia.A09;
        String str6 = imagineGeneratedMedia.A07;
        String str7 = imagineGeneratedMedia.A0D;
        String str8 = imagineGeneratedMedia.A0C;
        MCF mcf = imagineGeneratedMedia.A00;
        if ((i & 128) != 0) {
            r3 = imagineGeneratedMedia.A0K;
        }
        MGL mgl = imagineGeneratedMedia.A01;
        String str9 = imagineGeneratedMedia.A0F;
        String str10 = imagineGeneratedMedia.A0H;
        if ((i & 2048) != 0) {
            promptSummaryData = imagineGeneratedMedia.A02;
        }
        if ((i & 4096) != 0) {
            suggestionsPromptMetadata2 = imagineGeneratedMedia.A04;
        }
        boolean z = imagineGeneratedMedia.A0M;
        String str11 = imagineGeneratedMedia.A0I;
        String str12 = imagineGeneratedMedia.A06;
        Boolean bool = imagineGeneratedMedia.A05;
        if ((i & 131072) != 0) {
            list2 = imagineGeneratedMedia.A0J;
        }
        boolean z2 = imagineGeneratedMedia.A0L;
        MediaEditE2eeParams mediaEditE2eeParams = imagineGeneratedMedia.A03;
        String str13 = imagineGeneratedMedia.A0B;
        String str14 = imagineGeneratedMedia.A0A;
        String str15 = imagineGeneratedMedia.A0E;
        AbstractC1602L6v.A1S(str3, str4, r3);
        csz.A0q(list2, 17);
        return new ImagineGeneratedMedia(mcf, mgl, promptSummaryData, mediaEditE2eeParams, suggestionsPromptMetadata2, bool, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, list2, r3, z, z2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineGeneratedMedia) {
                ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) obj;
                if (!this.A0G.equals(imagineGeneratedMedia.A0G) || !this.A08.equals(imagineGeneratedMedia.A08) || !this.A09.equals(imagineGeneratedMedia.A09) || !csz.areEqual(this.A07, imagineGeneratedMedia.A07) || !csz.areEqual(this.A0D, imagineGeneratedMedia.A0D) || !csz.areEqual(this.A0C, imagineGeneratedMedia.A0C) || this.A00 != imagineGeneratedMedia.A00 || !this.A0K.equals(imagineGeneratedMedia.A0K) || this.A01 != imagineGeneratedMedia.A01 || !csz.areEqual(this.A0F, imagineGeneratedMedia.A0F) || !csz.areEqual(this.A0H, imagineGeneratedMedia.A0H) || !csz.areEqual(this.A02, imagineGeneratedMedia.A02) || !csz.areEqual(this.A04, imagineGeneratedMedia.A04) || this.A0M != imagineGeneratedMedia.A0M || !csz.areEqual(this.A0I, imagineGeneratedMedia.A0I) || !csz.areEqual(this.A06, imagineGeneratedMedia.A06) || !csz.areEqual(this.A05, imagineGeneratedMedia.A05) || !this.A0J.equals(imagineGeneratedMedia.A0J) || this.A0L != imagineGeneratedMedia.A0L || !csz.areEqual(this.A03, imagineGeneratedMedia.A03) || !csz.areEqual(this.A0B, imagineGeneratedMedia.A0B) || !csz.areEqual(this.A0A, imagineGeneratedMedia.A0A) || !csz.areEqual(this.A0E, imagineGeneratedMedia.A0E)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((2n6.A03(this.A0L, 002.A05(this.A0J, (((((2n6.A03(this.A0M, (((((((002.A05(this.A01, 002.A05(this.A0K, 002.A05(this.A00, (((((002.A06(this.A09, 002.A06(this.A08, 18k.A0A(this.A0G))) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A0D)) * 31) + 18o.A03(this.A0C)) * 31))) + 18o.A03(this.A0F)) * 31) + 18o.A03(this.A0H)) * 31) + 002.A04(this.A02)) * 31) + 002.A04(this.A04)) * 31) + 18o.A03(this.A0I)) * 31) + 18o.A03(this.A06)) * 31) + 002.A04(this.A05)) * 31)) + 002.A04(this.A03)) * 31) + 18o.A03(this.A0B)) * 31) + 18o.A03(this.A0A)) * 31) + 4HW.A07(this.A0E);
    }

    public String toString() {
        String str = this.A0G;
        String str2 = this.A08;
        String str3 = this.A09;
        String str4 = this.A07;
        String str5 = this.A0D;
        String str6 = this.A0C;
        MCF mcf = this.A00;
        02y r0 = this.A0K;
        MGL mgl = this.A01;
        String str7 = this.A0F;
        String str8 = this.A0H;
        PromptSummaryData promptSummaryData = this.A02;
        SuggestionsPromptMetadata suggestionsPromptMetadata = this.A04;
        boolean z = this.A0M;
        String str9 = this.A0I;
        String str10 = this.A06;
        Boolean bool = this.A05;
        List list = this.A0J;
        boolean z2 = this.A0L;
        MediaEditE2eeParams mediaEditE2eeParams = this.A03;
        String str11 = this.A0B;
        String str12 = this.A0A;
        String str13 = this.A0E;
        StringBuilder sbA0w = 001.A0w("ImagineGeneratedMedia(uri=", str);
        AbstractC1604L6x.A13(", id=", str2, str3, sbA0w);
        sbA0w.append(", displayPrompt=");
        sbA0w.append(str4);
        AbstractC1604L6x.A17(", responseId=", str5, str6, sbA0w);
        sbA0w.append(", mediaType=");
        sbA0w.append(mcf);
        AbstractC1604L6x.A11(r0, mgl, ", mediaResolution=", sbA0w);
        AbstractC1604L6x.A1T(sbA0w, str7);
        sbA0w.append(", userInteractionInfoId=");
        sbA0w.append(str8);
        sbA0w.append(", promptSummaryData=");
        sbA0w.append(promptSummaryData);
        sbA0w.append(", suggestionsPromptMetadata=");
        sbA0w.append(suggestionsPromptMetadata);
        sbA0w.append(", isMediaPersonalized=");
        sbA0w.append(z);
        sbA0w.append(", userVisibleMessage=");
        sbA0w.append(str9);
        sbA0w.append(", backgroundId=");
        sbA0w.append(str10);
        sbA0w.append(", isFinalStreamingImage=");
        sbA0w.append(bool);
        sbA0w.append(", editSuggestions=");
        sbA0w.append(list);
        sbA0w.append(", isExistingMedia=");
        sbA0w.append(z2);
        sbA0w.append(", editE2eeParams=");
        sbA0w.append(mediaEditE2eeParams);
        AbstractC1604L6x.A16(", promptSubmissionEventId=", str11, str12, sbA0w);
        return 4HX.A0l(", temporaryPhotoId=", str13, sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        parcel.writeString(this.A07);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0C);
        18l.A10(parcel, this.A00);
        parcel.writeSerializable(this.A0K);
        18l.A10(parcel, this.A01);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0H);
        parcel.writeParcelable(this.A02, i);
        SuggestionsPromptMetadata suggestionsPromptMetadata = this.A04;
        if (suggestionsPromptMetadata == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            suggestionsPromptMetadata.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A06);
        18n.A0m(parcel, this.A05);
        Iterator itA11 = 7Bt.A11(parcel, this.A0J);
        while (itA11.hasNext()) {
            AbstractC1604L6x.A0n(parcel, itA11, i);
        }
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0E);
    }
}
