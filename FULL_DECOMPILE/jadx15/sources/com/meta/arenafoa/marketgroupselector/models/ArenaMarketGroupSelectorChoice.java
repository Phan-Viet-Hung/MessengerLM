package com.meta.arenafoa.marketgroupselector.models;

import X.001;
import X.18k;
import X.18n;
import X.18o;
import X.7Bq;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaMarketGroupSelectorChoice implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(38);
    public ArenaMarketGroupSelection A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaMarketGroupSelectorChoice) {
                ArenaMarketGroupSelectorChoice arenaMarketGroupSelectorChoice = (ArenaMarketGroupSelectorChoice) obj;
                if (!csz.areEqual(this.A01, arenaMarketGroupSelectorChoice.A01) || !csz.areEqual(this.A02, arenaMarketGroupSelectorChoice.A02) || !csz.areEqual(this.A00, arenaMarketGroupSelectorChoice.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, (18k.A0A(this.A01) + 18o.A03(this.A02)) * 31);
    }

    public String toString() {
        String str = this.A01;
        String str2 = this.A02;
        ArenaMarketGroupSelection arenaMarketGroupSelection = this.A00;
        StringBuilder sbA0w = 001.A0w("ArenaMarketGroupSelectorChoice(marketId=", str);
        sbA0w.append(", outcomeId=");
        sbA0w.append(str2);
        return 18n.A0U(arenaMarketGroupSelection, 7Bq.A00(71), sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        this.A00.writeToParcel(parcel, i);
    }
}
