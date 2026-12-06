package com.meta.arenafoa.takes.model;

import X.001;
import X.002;
import X.18l;
import X.18n;
import X.4HX;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaTakePositionTotals implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(51);
    public Integer A00;
    public Integer A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaTakePositionTotals) {
                ArenaTakePositionTotals arenaTakePositionTotals = (ArenaTakePositionTotals) obj;
                if (!csz.areEqual(this.A00, arenaTakePositionTotals.A00) || !csz.areEqual(this.A01, arenaTakePositionTotals.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (002.A04(this.A00) * 31) + 18l.A04(this.A01);
    }

    public String toString() {
        return 18n.A0U(this.A01, ", winPayoutPts=", 001.A0t(this.A00, "ArenaTakePositionTotals(stakePts="));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        18n.A0o(parcel, this.A00);
        Integer num = this.A01;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            4HX.A17(parcel, num, 1);
        }
    }
}
