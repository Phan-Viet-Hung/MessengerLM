package com.meta.arenafoa.marketgroupselector.models;

import X.001;
import X.002;
import X.18k;
import X.18n;
import X.7Bt;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaMarketGroupSelectorDimension implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(39);
    public String A00;
    public String A01;
    public List A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaMarketGroupSelectorDimension) {
                ArenaMarketGroupSelectorDimension arenaMarketGroupSelectorDimension = (ArenaMarketGroupSelectorDimension) obj;
                if (!csz.areEqual(this.A00, arenaMarketGroupSelectorDimension.A00) || !csz.areEqual(this.A01, arenaMarketGroupSelectorDimension.A01) || !csz.areEqual(this.A02, arenaMarketGroupSelectorDimension.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 002.A06(this.A01, 18k.A0A(this.A00)));
    }

    public String toString() {
        String str = this.A00;
        String str2 = this.A01;
        List list = this.A02;
        StringBuilder sbA0w = 001.A0w("ArenaMarketGroupSelectorDimension(key=", str);
        AbstractC1604L6x.A1M(sbA0w, str2);
        return 18n.A0U(list, ", options=", sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        Iterator itA11 = 7Bt.A11(parcel, this.A02);
        while (itA11.hasNext()) {
            ((ArenaMarketGroupSelectorOption) itA11.next()).writeToParcel(parcel, i);
        }
    }
}
