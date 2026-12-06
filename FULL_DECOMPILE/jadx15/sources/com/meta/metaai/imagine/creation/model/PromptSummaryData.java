package com.meta.metaai.imagine.creation.model;

import X.002;
import X.0SF;
import X.18o;
import X.4HW;
import X.4HX;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class PromptSummaryData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(82);
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "CREATOR";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "GENERIC";
            default:
                return "GENERATED";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PromptSummaryData) {
                PromptSummaryData promptSummaryData = (PromptSummaryData) obj;
                if (this.A00 != promptSummaryData.A00 || !csz.areEqual(this.A03, promptSummaryData.A03) || !csz.areEqual(this.A01, promptSummaryData.A01) || !csz.areEqual(this.A02, promptSummaryData.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A00;
        return ((002.A06(this.A03, 4HX.A06(num, A00(num)) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A02);
    }

    public String toString() {
        Integer num = this.A00;
        return 0SF.A1H("PromptSummaryData(summaryType=", num != null ? A00(num) : "null", ", summaryText=", this.A03, ", requestId=", this.A01, ", responseId=", this.A02, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(A00(this.A00));
        parcel.writeString(this.A03);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
