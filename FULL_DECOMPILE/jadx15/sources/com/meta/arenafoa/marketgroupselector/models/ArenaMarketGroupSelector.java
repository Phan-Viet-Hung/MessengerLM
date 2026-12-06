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
public final class ArenaMarketGroupSelector implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(37);
    public List A00;
    public List A01;
    public List A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaMarketGroupSelector) {
                ArenaMarketGroupSelector arenaMarketGroupSelector = (ArenaMarketGroupSelector) obj;
                if (!csz.areEqual(this.A02, arenaMarketGroupSelector.A02) || !csz.areEqual(this.A01, arenaMarketGroupSelector.A01) || !csz.areEqual(this.A00, arenaMarketGroupSelector.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 002.A05(this.A01, 18k.A07(this.A02)));
    }

    public String toString() {
        List list = this.A02;
        List list2 = this.A01;
        List list3 = this.A00;
        StringBuilder sbA0t = 001.A0t(list, "ArenaMarketGroupSelector(prompt=");
        sbA0t.append(", dimensions=");
        sbA0t.append(list2);
        return 18n.A0U(list3, ", choices=", sbA0t);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        Iterator itA11 = 7Bt.A11(parcel, this.A02);
        while (itA11.hasNext()) {
            AbstractC1604L6x.A0n(parcel, itA11, i);
        }
        Iterator itA12 = 7Bt.A11(parcel, this.A01);
        while (itA12.hasNext()) {
            ((ArenaMarketGroupSelectorDimension) itA12.next()).writeToParcel(parcel, i);
        }
        Iterator itA13 = 7Bt.A11(parcel, this.A00);
        while (itA13.hasNext()) {
            ((ArenaMarketGroupSelectorChoice) itA13.next()).writeToParcel(parcel, i);
        }
    }
}
