package com.meta.arenafoa.takes.model;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18n;
import X.4HX;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaTakeTrade implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(53);
    public Integer A00;
    public Integer A01;
    public Integer A02;
    public String A03;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaTakeTrade) {
                ArenaTakeTrade arenaTakeTrade = (ArenaTakeTrade) obj;
                if (!csz.areEqual(this.A03, arenaTakeTrade.A03) || !csz.areEqual(this.A01, arenaTakeTrade.A01) || !csz.areEqual(this.A00, arenaTakeTrade.A00) || !csz.areEqual(this.A02, arenaTakeTrade.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((18k.A0A(this.A03) + 002.A04(this.A01)) * 31) + 002.A04(this.A00)) * 31) + 18l.A04(this.A02);
    }

    public String toString() {
        String str = this.A03;
        Integer num = this.A01;
        Integer num2 = this.A00;
        Integer num3 = this.A02;
        StringBuilder sbA0w = 001.A0w("ArenaTakeTrade(id=", str);
        sbA0w.append(", totalCost=");
        sbA0w.append(num);
        sbA0w.append(", priceAtTrade=");
        sbA0w.append(num2);
        return 18n.A0U(num3, ", winPayoutPoints=", sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A03);
        18n.A0o(parcel, this.A01);
        18n.A0o(parcel, this.A00);
        Integer num = this.A02;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            4HX.A17(parcel, num, 1);
        }
    }
}
