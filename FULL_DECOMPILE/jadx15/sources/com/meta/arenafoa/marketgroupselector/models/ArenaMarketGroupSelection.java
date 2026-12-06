package com.meta.arenafoa.marketgroupselector.models;

import X.001;
import X.18n;
import X.4HX;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaMarketGroupSelection implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(36);
    public Map A00;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ArenaMarketGroupSelection) && csz.areEqual(this.A00, ((ArenaMarketGroupSelection) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("ArenaMarketGroupSelection(optionKeys=", this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        Map map = this.A00;
        parcel.writeInt(map.size());
        Iterator itA17 = 001.A17(map);
        while (itA17.hasNext()) {
            4HX.A18(parcel, itA17);
        }
    }
}
