package com.facebook.payments.p2m.logging;

import X.18n;
import X.2nh;
import X.C5407Mnr;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class McomThreadIds implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C5407Mnr(6);
    public final int A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;

    public McomThreadIds(String str, String str2, String str3, int i, String str4, String str5, String str6) {
        this.A01 = str;
        this.A00 = i;
        this.A02 = str2;
        this.A03 = str3;
        this.A04 = str4;
        this.A05 = str5;
        this.A06 = str6;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof McomThreadIds) {
                McomThreadIds mcomThreadIds = (McomThreadIds) obj;
                if (!csz.areEqual(this.A01, mcomThreadIds.A01) || this.A00 != mcomThreadIds.A00 || !this.A02.equals(mcomThreadIds.A02) || !csz.areEqual(this.A03, mcomThreadIds.A03) || !this.A04.equals(mcomThreadIds.A04) || !csz.areEqual(this.A05, mcomThreadIds.A05) || !this.A06.equals(mcomThreadIds.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2nh.A04(this.A06, 2nh.A04(this.A05, 2nh.A04(this.A04, 2nh.A04(this.A03, 2nh.A04(this.A02, (2nh.A03(this.A01) * 31) + this.A00)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        18n.A0q(parcel, this.A01);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        18n.A0q(parcel, this.A05);
        parcel.writeString(this.A06);
    }
}
