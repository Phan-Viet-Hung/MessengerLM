package com.meta.arenafoa.market.models;

import X.001;
import X.18k;
import X.18l;
import X.18n;
import X.18o;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaCategoryRef implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(27);
    public ArenaCategoryRef A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaCategoryRef) {
                ArenaCategoryRef arenaCategoryRef = (ArenaCategoryRef) obj;
                if (!this.A02.equals(arenaCategoryRef.A02) || !csz.areEqual(this.A03, arenaCategoryRef.A03) || !csz.areEqual(this.A01, arenaCategoryRef.A01) || !csz.areEqual(this.A00, arenaCategoryRef.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((18k.A0A(this.A02) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A01)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A03;
        String str3 = this.A01;
        ArenaCategoryRef arenaCategoryRef = this.A00;
        StringBuilder sbA0v = 001.A0v("ArenaCategoryRef(id=");
        AbstractC1604L6x.A1C(str, str2, sbA0v);
        sbA0v.append(", iconUrl=");
        sbA0v.append(str3);
        return 18n.A0U(arenaCategoryRef, ", parent=", sbA0v);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A01);
        ArenaCategoryRef arenaCategoryRef = this.A00;
        if (arenaCategoryRef == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            arenaCategoryRef.writeToParcel(parcel, i);
        }
    }
}
