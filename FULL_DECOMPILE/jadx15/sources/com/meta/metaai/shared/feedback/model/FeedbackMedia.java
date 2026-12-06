package com.meta.metaai.shared.feedback.model;

import X.001;
import X.002;
import X.18k;
import X.18o;
import X.4HX;
import X.AbstractC1602L6v;
import X.AbstractC1604L6x;
import X.C5408Mns;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FeedbackMedia implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(31);
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public static String A00(Integer num) {
        return 1 - num.intValue() != 0 ? "PORTRAIT" : "SQUARE";
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FeedbackMedia) {
                FeedbackMedia feedbackMedia = (FeedbackMedia) obj;
                if (!this.A02.equals(feedbackMedia.A02) || !this.A01.equals(feedbackMedia.A01) || !csz.areEqual(this.A03, feedbackMedia.A03) || !csz.areEqual(this.A04, feedbackMedia.A04) || this.A00 != feedbackMedia.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = (((002.A06(this.A01, 18k.A0A(this.A02)) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A04)) * 31;
        Integer num = this.A00;
        return iA06 + (num != null ? 4HX.A06(num, A00(num)) : 0);
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A01;
        String str3 = this.A03;
        String str4 = this.A04;
        Integer num = this.A00;
        StringBuilder sbA0w = 001.A0w("FeedbackMedia(mediaUrl=", str);
        AbstractC1604L6x.A17(", mediaId=", str2, str3, sbA0w);
        AbstractC1604L6x.A1S(sbA0w, str4);
        sbA0w.append(", aspectRatio=");
        return AbstractC1602L6v.A16(num != null ? A00(num) : "null", sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        Integer num = this.A00;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(A00(num));
        }
    }
}
