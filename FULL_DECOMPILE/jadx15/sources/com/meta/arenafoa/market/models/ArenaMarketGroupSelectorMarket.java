package com.meta.arenafoa.market.models;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18n;
import X.7Bt;
import X.C5409Mnt;
import X.MCH;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaMarketGroupSelectorMarket implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(33);
    public MCH A00;
    public String A01;
    public List A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaMarketGroupSelectorMarket) {
                ArenaMarketGroupSelectorMarket arenaMarketGroupSelectorMarket = (ArenaMarketGroupSelectorMarket) obj;
                if (!csz.areEqual(this.A01, arenaMarketGroupSelectorMarket.A01) || this.A00 != arenaMarketGroupSelectorMarket.A00 || !csz.areEqual(this.A02, arenaMarketGroupSelectorMarket.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 002.A05(this.A00, 18k.A0A(this.A01)));
    }

    public String toString() {
        String str = this.A01;
        MCH mch = this.A00;
        List list = this.A02;
        StringBuilder sbA0w = 001.A0w("ArenaMarketGroupSelectorMarket(id=", str);
        sbA0w.append(", status=");
        sbA0w.append(mch);
        return 18n.A0U(list, ", outcomes=", sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A01);
        18l.A10(parcel, this.A00);
        Iterator itA11 = 7Bt.A11(parcel, this.A02);
        while (itA11.hasNext()) {
            ((ArenaMarketOutcome) itA11.next()).writeToParcel(parcel, i);
        }
    }
}
