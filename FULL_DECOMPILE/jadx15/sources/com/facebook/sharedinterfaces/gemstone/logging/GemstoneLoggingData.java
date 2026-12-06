package com.facebook.sharedinterfaces.gemstone.logging;

import X.2nh;
import X.C5407Mnr;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class GemstoneLoggingData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C5407Mnr(10);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GemstoneLoggingData) {
                GemstoneLoggingData gemstoneLoggingData = (GemstoneLoggingData) obj;
                if (!csz.areEqual(this.A00, gemstoneLoggingData.A00) || !csz.areEqual(this.A01, gemstoneLoggingData.A01) || !this.A02.equals(gemstoneLoggingData.A02) || !csz.areEqual(this.A03, gemstoneLoggingData.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2nh.A04(this.A03, 2nh.A04(this.A02, 2nh.A04(this.A01, 2nh.A03(this.A00))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A00);
        String str = this.A01;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
    }
}
