package com.meta.metaai.imagine.service.model;

import X.001;
import X.002;
import X.18k;
import X.18o;
import X.2n6;
import X.7Bt;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class CreatorAttribution implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(98);
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CreatorAttribution) {
                CreatorAttribution creatorAttribution = (CreatorAttribution) obj;
                if (!csz.areEqual(this.A00, creatorAttribution.A00) || !csz.areEqual(this.A01, creatorAttribution.A01) || !csz.areEqual(this.A02, creatorAttribution.A02) || this.A03 != creatorAttribution.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, (002.A06(this.A01, 18k.A0A(this.A00)) + 18o.A03(this.A02)) * 31);
    }

    public String toString() {
        String str = this.A00;
        String str2 = this.A01;
        String str3 = this.A02;
        boolean z = this.A03;
        StringBuilder sbA0v = 001.A0v("CreatorAttribution(id=");
        AbstractC1604L6x.A1C(str, str2, sbA0v);
        sbA0v.append(", profilePicUri=");
        sbA0v.append(str3);
        return 7Bt.A0w(", isVerified=", sbA0v, z);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A03 ? 1 : 0);
    }
}
