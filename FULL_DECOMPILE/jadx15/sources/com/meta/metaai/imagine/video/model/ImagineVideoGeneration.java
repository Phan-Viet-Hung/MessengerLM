package com.meta.metaai.imagine.video.model;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18n;
import X.18o;
import X.AbstractC1603L6w;
import X.C5408Mns;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineVideoGeneration implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(14);
    public final long A00;
    public final long A01;
    public final ImagineVideoPromptPiece A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;

    public ImagineVideoGeneration(ImagineVideoPromptPiece imagineVideoPromptPiece, Integer num, String str, String str2, String str3, String str4, String str5, String str6, long j, long j2) {
        csz.A0n(str);
        csz.A0i(str5);
        this.A06 = str;
        this.A04 = str2;
        this.A08 = str3;
        this.A03 = num;
        this.A05 = str4;
        this.A09 = str5;
        this.A01 = j;
        this.A00 = j2;
        this.A07 = str6;
        this.A02 = imagineVideoPromptPiece;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "Failed";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "FailedIntegrity";
            case 3:
                return "Pending";
            case 4:
                return "Running";
            case 5:
                return "AwaitingEnqueue";
            case 6:
                return "FailedRateLimit";
            case 7:
                return "Unknown";
            default:
                return "Complete";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineVideoGeneration) {
                ImagineVideoGeneration imagineVideoGeneration = (ImagineVideoGeneration) obj;
                if (!this.A06.equals(imagineVideoGeneration.A06) || !csz.areEqual(this.A04, imagineVideoGeneration.A04) || !csz.areEqual(this.A08, imagineVideoGeneration.A08) || this.A03 != imagineVideoGeneration.A03 || !csz.areEqual(this.A05, imagineVideoGeneration.A05) || !this.A09.equals(imagineVideoGeneration.A09) || this.A01 != imagineVideoGeneration.A01 || this.A00 != imagineVideoGeneration.A00 || !csz.areEqual(this.A07, imagineVideoGeneration.A07) || !csz.areEqual(this.A02, imagineVideoGeneration.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0A = (((18k.A0A(this.A06) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A08)) * 31;
        Integer num = this.A03;
        return ((002.A02(this.A00, 002.A02(this.A01, 002.A06(this.A09, (AbstractC1603L6w.A05(num, A00(num), iA0A) + 18o.A03(this.A05)) * 31))) + 18o.A03(this.A07)) * 31) + 18l.A04(this.A02);
    }

    public String toString() {
        String str = this.A06;
        String str2 = this.A04;
        String str3 = this.A08;
        Integer num = this.A03;
        String str4 = this.A05;
        String str5 = this.A09;
        long j = this.A01;
        long j2 = this.A00;
        String str6 = this.A07;
        ImagineVideoPromptPiece imagineVideoPromptPiece = this.A02;
        StringBuilder sbA0w = 001.A0w("ImagineVideoGeneration(id=", str);
        sbA0w.append(", conversationId=");
        sbA0w.append(str2);
        sbA0w.append(", sceneId=");
        sbA0w.append(str3);
        sbA0w.append(", status=");
        sbA0w.append(A00(num));
        sbA0w.append(", generatedVideoUrl=");
        sbA0w.append(str4);
        sbA0w.append(", userPrompt=");
        sbA0w.append(str5);
        sbA0w.append(", estimatedCompletionTime=");
        sbA0w.append(j);
        sbA0w.append(", creationTime=");
        sbA0w.append(j2);
        sbA0w.append(", localVideoUrl=");
        sbA0w.append(str6);
        return 18n.A0U(imagineVideoPromptPiece, ", promptPiece=", sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A06);
        parcel.writeString(this.A04);
        parcel.writeString(this.A08);
        parcel.writeString(A00(this.A03));
        parcel.writeString(this.A05);
        parcel.writeString(this.A09);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A07);
        ImagineVideoPromptPiece imagineVideoPromptPiece = this.A02;
        if (imagineVideoPromptPiece == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            imagineVideoPromptPiece.writeToParcel(parcel, i);
        }
    }
}
