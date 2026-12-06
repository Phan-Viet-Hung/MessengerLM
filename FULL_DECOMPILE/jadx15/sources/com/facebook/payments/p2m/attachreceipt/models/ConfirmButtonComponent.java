package com.facebook.payments.p2m.attachreceipt.models;

import X.2nh;
import X.C5407Mnr;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ConfirmButtonComponent implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C5407Mnr(4);
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ConfirmButtonComponent) {
                ConfirmButtonComponent confirmButtonComponent = (ConfirmButtonComponent) obj;
                if (!csz.areEqual(this.A00, confirmButtonComponent.A00) || !csz.areEqual(this.A01, confirmButtonComponent.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2nh.A04(this.A01, 2nh.A03(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
