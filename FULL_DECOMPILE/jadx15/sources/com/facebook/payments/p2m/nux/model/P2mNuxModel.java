package com.facebook.payments.p2m.nux.model;

import X.2nh;
import X.C5407Mnr;
import X.DPY;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class P2mNuxModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C5407Mnr(7);
    public int A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P2mNuxModel) {
                P2mNuxModel p2mNuxModel = (P2mNuxModel) obj;
                if (!csz.areEqual(this.A02, p2mNuxModel.A02) || !csz.areEqual(this.A03, p2mNuxModel.A03) || this.A00 != p2mNuxModel.A00 || !csz.areEqual(this.A04, p2mNuxModel.A04) || !csz.areEqual(this.A05, p2mNuxModel.A05) || !csz.areEqual(this.A01, p2mNuxModel.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2nh.A04(this.A01, 2nh.A04(this.A05, 2nh.A04(this.A04, (2nh.A04(this.A03, 2nh.A03(this.A02)) * 31) + this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        ImmutableList immutableList = this.A01;
        parcel.writeInt(immutableList.size());
        DPY it = immutableList.iterator();
        while (it.hasNext()) {
            parcel.writeParcelable((P2mNuxValuePropModel) it.next(), i);
        }
    }
}
