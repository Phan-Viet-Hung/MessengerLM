package com.meta.arenafoa.takes.model;

import X.001;
import X.002;
import X.7cm;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaTakeAuthorRep implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(48);
    public double A00;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ArenaTakeAuthorRep) && Double.compare(this.A00, ((ArenaTakeAuthorRep) obj).A00) == 0);
    }

    public int hashCode() {
        return 7cm.A00(this.A00);
    }

    public String toString() {
        double d = this.A00;
        StringBuilder sbA0v = 001.A0v("ArenaTakeAuthorRep(score=");
        sbA0v.append(d);
        return 002.A0P(sbA0v);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeDouble(this.A00);
    }
}
