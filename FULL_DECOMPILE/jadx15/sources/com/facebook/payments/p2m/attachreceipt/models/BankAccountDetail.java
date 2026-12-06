package com.facebook.payments.p2m.attachreceipt.models;

import X.18n;
import X.2nh;
import X.C5407Mnr;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class BankAccountDetail implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C5407Mnr(2);
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;

    public BankAccountDetail(String str, String str2, String str3, String str4, String str5) {
        this.A00 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A03 = str4;
        this.A04 = str5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BankAccountDetail) {
                BankAccountDetail bankAccountDetail = (BankAccountDetail) obj;
                if (!csz.areEqual(this.A00, bankAccountDetail.A00) || !this.A01.equals(bankAccountDetail.A01) || !csz.areEqual(this.A02, bankAccountDetail.A02) || !this.A03.equals(bankAccountDetail.A03) || !this.A04.equals(bankAccountDetail.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2nh.A04(this.A04, 2nh.A04(this.A03, 2nh.A04(this.A02, 2nh.A04(this.A01, 2nh.A03(this.A00)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        18n.A0q(parcel, this.A00);
        parcel.writeString(this.A01);
        18n.A0q(parcel, this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
    }
}
