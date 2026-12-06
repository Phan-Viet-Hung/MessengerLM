package com.meta.arenafoa.market.models;

import X.001;
import X.18k;
import X.18n;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.meta.arenafoa.marketgroupselector.models.ArenaMarketGroupSelector;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaMarketGroupSelectorContent implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(32);
    public ArenaMarketGroupSelector A00;
    public Map A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaMarketGroupSelectorContent) {
                ArenaMarketGroupSelectorContent arenaMarketGroupSelectorContent = (ArenaMarketGroupSelectorContent) obj;
                if (!csz.areEqual(this.A00, arenaMarketGroupSelectorContent.A00) || !csz.areEqual(this.A01, arenaMarketGroupSelectorContent.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        return 18n.A0U(this.A01, ", marketsById=", 001.A0t(this.A00, "ArenaMarketGroupSelectorContent(selector="));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeParcelable(this.A00, i);
        Map map = this.A01;
        parcel.writeInt(map.size());
        Iterator itA17 = 001.A17(map);
        while (itA17.hasNext()) {
            Map.Entry entryA1A = 001.A1A(itA17);
            parcel.writeString(001.A0p(entryA1A));
            ((ArenaMarketGroupSelectorMarket) entryA1A.getValue()).writeToParcel(parcel, i);
        }
    }
}
