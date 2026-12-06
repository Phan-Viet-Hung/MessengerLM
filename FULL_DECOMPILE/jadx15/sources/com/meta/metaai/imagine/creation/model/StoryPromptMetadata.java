package com.meta.metaai.imagine.creation.model;

import X.001;
import X.002;
import X.18k;
import X.18o;
import X.2n6;
import X.4HW;
import X.4HX;
import X.C5409Mnt;
import X.Dhl;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StoryPromptMetadata implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(83);
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StoryPromptMetadata) {
                StoryPromptMetadata storyPromptMetadata = (StoryPromptMetadata) obj;
                if (!csz.areEqual(this.A03, storyPromptMetadata.A03) || this.A00 != storyPromptMetadata.A00 || !csz.areEqual(this.A01, storyPromptMetadata.A01) || !csz.areEqual(this.A04, storyPromptMetadata.A04) || this.A05 != storyPromptMetadata.A05 || !csz.areEqual(this.A02, storyPromptMetadata.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A05, (002.A06(this.A01, Dhl.A03(this.A00, 18k.A0A(this.A03))) + 18o.A03(this.A04)) * 31) + 4HW.A07(this.A02);
    }

    public String toString() {
        String str = this.A03;
        long j = this.A00;
        String str2 = this.A01;
        String str3 = this.A04;
        boolean z = this.A05;
        String str4 = this.A02;
        StringBuilder sbA0w = 001.A0w("StoryPromptMetadata(id=", str);
        sbA0w.append(", participantCount=");
        sbA0w.append(j);
        sbA0w.append(", attributionUserId=");
        sbA0w.append(str2);
        sbA0w.append(", promptSummaryText=");
        sbA0w.append(str3);
        sbA0w.append(", attributionUserIsVerified=");
        sbA0w.append(z);
        return 4HX.A0l(", attributionUserProfilePicUri=", str4, sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A03);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeString(this.A02);
    }
}
