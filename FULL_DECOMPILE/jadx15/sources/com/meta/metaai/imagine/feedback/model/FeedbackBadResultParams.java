package com.meta.metaai.imagine.feedback.model;

import X.001;
import X.002;
import X.18k;
import X.18o;
import X.2n6;
import X.7Bt;
import X.C5409Mnt;
import X.NR7;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FeedbackBadResultParams implements Parcelable, NR7 {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(86);
    public final float A00;
    public final ImagineSource A01;
    public final ImagineGeneratedMedia A02;
    public final boolean A03;

    public FeedbackBadResultParams(ImagineSource imagineSource, ImagineGeneratedMedia imagineGeneratedMedia, float f, boolean z) {
        csz.A0n(imagineGeneratedMedia);
        csz.A0f(imagineSource);
        this.A02 = imagineGeneratedMedia;
        this.A00 = f;
        this.A01 = imagineSource;
        this.A03 = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FeedbackBadResultParams) {
                FeedbackBadResultParams feedbackBadResultParams = (FeedbackBadResultParams) obj;
                if (!this.A02.equals(feedbackBadResultParams.A02) || Float.compare(this.A00, feedbackBadResultParams.A00) != 0 || this.A01 != feedbackBadResultParams.A01 || this.A03 != feedbackBadResultParams.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, 002.A05(this.A01, 18o.A01(18k.A07(this.A02), this.A00)));
    }

    public String toString() {
        ImagineGeneratedMedia imagineGeneratedMedia = this.A02;
        float f = this.A00;
        ImagineSource imagineSource = this.A01;
        boolean z = this.A03;
        StringBuilder sbA0t = 001.A0t(imagineGeneratedMedia, "FeedbackBadResultParams(media=");
        sbA0t.append(", aspectRatio=");
        sbA0t.append(f);
        sbA0t.append(", source=");
        sbA0t.append(imagineSource);
        return 7Bt.A0w(", isDarkModeForced=", sbA0t, z);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeParcelable(this.A02, i);
        parcel.writeFloat(this.A00);
        parcel.writeParcelable(this.A01, i);
        parcel.writeInt(this.A03 ? 1 : 0);
    }
}
