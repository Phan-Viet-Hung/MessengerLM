package com.facebook.wearable.companion.silverstone.gallery.aieditor.common;

import X.002;
import X.18k;
import X.18o;
import X.4HW;
import X.VyP;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class GenAIWearableMediaInfo extends DataClassSuper implements Parcelable {
    public static final Parcelable.Creator CREATOR = new VyP(39);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GenAIWearableMediaInfo) {
                GenAIWearableMediaInfo genAIWearableMediaInfo = (GenAIWearableMediaInfo) obj;
                if (!csz.areEqual(this.A02, genAIWearableMediaInfo.A02) || !csz.areEqual(this.A03, genAIWearableMediaInfo.A03) || !csz.areEqual(this.A00, genAIWearableMediaInfo.A00) || !csz.areEqual(this.A01, genAIWearableMediaInfo.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A06(this.A03, 18k.A0A(this.A02)) + 18o.A03(this.A00)) * 31) + 4HW.A07(this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
