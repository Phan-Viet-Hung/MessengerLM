package com.meta.metaai.shared.feedback.model;

import X.001;
import X.18l;
import X.18n;
import X.18o;
import X.4HX;
import X.C5408Mns;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FeedbackSuggestionPreviewState implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(32);
    public final FeedbackMedia A00;
    public final Integer A01;
    public final String A02;

    public FeedbackSuggestionPreviewState(FeedbackMedia feedbackMedia, Integer num, String str) {
        this.A01 = num;
        this.A02 = str;
        this.A00 = feedbackMedia;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "IMAGE";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "VIDEO";
            default:
                return "TEXT";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FeedbackSuggestionPreviewState) {
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = (FeedbackSuggestionPreviewState) obj;
                if (this.A01 != feedbackSuggestionPreviewState.A01 || !csz.areEqual(this.A02, feedbackSuggestionPreviewState.A02) || !csz.areEqual(this.A00, feedbackSuggestionPreviewState.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A01;
        return (((4HX.A06(num, A00(num)) * 31) + 18o.A03(this.A02)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        Integer num = this.A01;
        String str = this.A02;
        FeedbackMedia feedbackMedia = this.A00;
        StringBuilder sbA0v = 001.A0v("FeedbackSuggestionPreviewState(previewType=");
        sbA0v.append(A00(num));
        sbA0v.append(", previewText=");
        sbA0v.append(str);
        return 18n.A0U(feedbackMedia, ", generatedMedia=", sbA0v);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(A00(this.A01));
        parcel.writeString(this.A02);
        FeedbackMedia feedbackMedia = this.A00;
        if (feedbackMedia == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            feedbackMedia.writeToParcel(parcel, i);
        }
    }
}
