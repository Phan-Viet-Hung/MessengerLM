package com.meta.metaai.imagine.service.model;

import X.001;
import X.002;
import X.18m;
import X.18n;
import X.18o;
import X.2n6;
import X.4HW;
import X.4HX;
import X.C5408Mns;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.meta.metaai.imagine.creation.model.StoryPromptMetadata;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class SuggestionsPromptMetadata implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(12);
    public Long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;

    public SuggestionsPromptMetadata() {
        Long lA0b = 18m.A0b();
        this.A04 = null;
        this.A00 = lA0b;
        this.A02 = null;
        this.A05 = null;
        this.A01 = null;
        this.A06 = false;
        this.A03 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final StoryPromptMetadata A00() {
        String str;
        String str2 = this.A04;
        if (str2 == null || (str = this.A02) == null) {
            return null;
        }
        String str3 = this.A01;
        long jA05 = 18n.A05(this.A00);
        boolean z = this.A06;
        String str4 = this.A03;
        StoryPromptMetadata storyPromptMetadata = new StoryPromptMetadata();
        storyPromptMetadata.A03 = str2;
        storyPromptMetadata.A00 = jA05;
        storyPromptMetadata.A01 = str;
        storyPromptMetadata.A04 = str3;
        storyPromptMetadata.A05 = z;
        storyPromptMetadata.A02 = str4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return storyPromptMetadata;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SuggestionsPromptMetadata) {
                SuggestionsPromptMetadata suggestionsPromptMetadata = (SuggestionsPromptMetadata) obj;
                if (!csz.areEqual(this.A04, suggestionsPromptMetadata.A04) || !csz.areEqual(this.A00, suggestionsPromptMetadata.A00) || !csz.areEqual(this.A02, suggestionsPromptMetadata.A02) || !csz.areEqual(this.A05, suggestionsPromptMetadata.A05) || !csz.areEqual(this.A01, suggestionsPromptMetadata.A01) || this.A06 != suggestionsPromptMetadata.A06 || !csz.areEqual(this.A03, suggestionsPromptMetadata.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A06, ((((((((18o.A03(this.A04) * 31) + 002.A04(this.A00)) * 31) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A03);
    }

    public String toString() {
        String str = this.A04;
        Long l = this.A00;
        String str2 = this.A02;
        String str3 = this.A05;
        String str4 = this.A01;
        boolean z = this.A06;
        String str5 = this.A03;
        StringBuilder sbA0w = 001.A0w("SuggestionsPromptMetadata(id=", str);
        sbA0w.append(", participantCount=");
        sbA0w.append(l);
        sbA0w.append(", attributionUserId=");
        sbA0w.append(str2);
        sbA0w.append(", suggestionPromptSummary=");
        sbA0w.append(str3);
        sbA0w.append(", attributionPromptSummaryText=");
        sbA0w.append(str4);
        sbA0w.append(", attributionUserIsVerified=");
        sbA0w.append(z);
        return 4HX.A0l(", attributionUserProfilePicUri=", str5, sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A04);
        Long l = this.A00;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            4HX.A16(parcel, l, 1);
        }
        parcel.writeString(this.A02);
        parcel.writeString(this.A05);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeString(this.A03);
    }
}
