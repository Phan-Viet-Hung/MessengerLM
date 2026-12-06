package com.meta.arenafoa.models;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18n;
import X.18o;
import X.4HX;
import X.ANQ;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.css;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaFriendPosition implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(41);
    public int A00;
    public Integer A01;
    public Long A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaFriendPosition) {
                ArenaFriendPosition arenaFriendPosition = (ArenaFriendPosition) obj;
                if (!csz.areEqual(this.A03, arenaFriendPosition.A03) || !csz.areEqual(this.A07, arenaFriendPosition.A07) || !csz.areEqual(this.A04, arenaFriendPosition.A04) || !csz.areEqual(this.A06, arenaFriendPosition.A06) || this.A00 != arenaFriendPosition.A00 || !csz.areEqual(this.A05, arenaFriendPosition.A05) || !csz.areEqual(this.A01, arenaFriendPosition.A01) || !csz.areEqual(this.A02, arenaFriendPosition.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A06(this.A05, (((002.A06(this.A04, 002.A06(this.A07, 18k.A0A(this.A03))) + 18o.A03(this.A06)) * 31) + this.A00) * 31) + 002.A04(this.A01)) * 31) + 18l.A04(this.A02);
    }

    public String toString() {
        String str = this.A03;
        String str2 = this.A07;
        String str3 = this.A04;
        String str4 = this.A06;
        int i = this.A00;
        String str5 = this.A05;
        Integer num = this.A01;
        Long l = this.A02;
        StringBuilder sbA0w = 001.A0w("ArenaFriendPosition(id=", str);
        sbA0w.append(css.A00(41));
        AbstractC1604L6x.A1C(str2, str3, sbA0w);
        sbA0w.append(ANQ.A00(91));
        sbA0w.append(str4);
        sbA0w.append(", sharesHeld=");
        sbA0w.append(i);
        sbA0w.append(", outcomeId=");
        sbA0w.append(str5);
        sbA0w.append(", currentValue=");
        sbA0w.append(num);
        return 18n.A0U(l, ", createdAtSeconds=", sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A07);
        parcel.writeString(this.A04);
        parcel.writeString(this.A06);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A05);
        18n.A0o(parcel, this.A01);
        Long l = this.A02;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            4HX.A16(parcel, l, 1);
        }
    }
}
