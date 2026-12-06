package com.meta.arenafoa.marketgroupselector.models;

import X.18k;
import X.4HW;
import X.AbstractC1600L6t;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaMarketGroupSelectorOption implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(40);
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaMarketGroupSelectorOption) {
                ArenaMarketGroupSelectorOption arenaMarketGroupSelectorOption = (ArenaMarketGroupSelectorOption) obj;
                if (!csz.areEqual(this.A00, arenaMarketGroupSelectorOption.A00) || !csz.areEqual(this.A01, arenaMarketGroupSelectorOption.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 18k.A0A(this.A00));
    }

    public String toString() {
        return AbstractC1600L6t.A12("ArenaMarketGroupSelectorOption(key=", this.A00, ", label=", this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
