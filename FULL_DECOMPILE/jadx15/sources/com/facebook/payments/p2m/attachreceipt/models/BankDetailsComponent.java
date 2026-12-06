package com.facebook.payments.p2m.attachreceipt.models;

import X.2nh;
import X.C5407Mnr;
import X.DPY;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class BankDetailsComponent implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C5407Mnr(3);
    public ImmutableList A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BankDetailsComponent) {
                BankDetailsComponent bankDetailsComponent = (BankDetailsComponent) obj;
                if (!csz.areEqual(this.A00, bankDetailsComponent.A00) || !csz.areEqual(this.A01, bankDetailsComponent.A01) || !csz.areEqual(this.A02, bankDetailsComponent.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2nh.A04(this.A02, 2nh.A04(this.A01, 2nh.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A00;
        parcel.writeInt(immutableList.size());
        DPY it = immutableList.iterator();
        while (it.hasNext()) {
            parcel.writeParcelable((BankAccountDetail) it.next(), i);
        }
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
