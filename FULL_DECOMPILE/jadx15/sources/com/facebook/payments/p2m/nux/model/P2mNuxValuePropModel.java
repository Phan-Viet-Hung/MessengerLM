package com.facebook.payments.p2m.nux.model;

import X.1i4;
import X.2nh;
import X.C5407Mnr;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class P2mNuxValuePropModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C5407Mnr(8);
    public final int A00;
    public final 1i4 A01;
    public final String A02;
    public final String A03;

    public P2mNuxValuePropModel(1i4 r1, String str, String str2, int i) {
        this.A00 = i;
        this.A01 = r1;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P2mNuxValuePropModel) {
                P2mNuxValuePropModel p2mNuxValuePropModel = (P2mNuxValuePropModel) obj;
                if (this.A00 != p2mNuxValuePropModel.A00 || this.A01 != p2mNuxValuePropModel.A01 || !csz.areEqual(this.A02, p2mNuxValuePropModel.A02) || !csz.areEqual(this.A03, p2mNuxValuePropModel.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2nh.A04(this.A03, 2nh.A04(this.A02, ((this.A00 + 31) * 31) + this.A01.ordinal()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01.ordinal());
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
    }
}
