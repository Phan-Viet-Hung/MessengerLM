package com.meta.arenafoa.market.models;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18n;
import X.18o;
import X.2n6;
import X.7Bt;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.meta.arenafoa.upvotes.ArenaUpvoteState;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaMarketGroup implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(31);
    public ArenaMarketGroupSelectorContent A00;
    public ArenaUpvoteState A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;
    public boolean A08;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaMarketGroup) {
                ArenaMarketGroup arenaMarketGroup = (ArenaMarketGroup) obj;
                if (!csz.areEqual(this.A04, arenaMarketGroup.A04) || !csz.areEqual(this.A03, arenaMarketGroup.A03) || !csz.areEqual(this.A06, arenaMarketGroup.A06) || !csz.areEqual(this.A07, arenaMarketGroup.A07) || !csz.areEqual(this.A01, arenaMarketGroup.A01) || !csz.areEqual(this.A02, arenaMarketGroup.A02) || this.A08 != arenaMarketGroup.A08 || !csz.areEqual(this.A05, arenaMarketGroup.A05) || !csz.areEqual(this.A00, arenaMarketGroup.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((2n6.A03(this.A08, (((002.A05(this.A07, 002.A06(this.A06, 002.A06(this.A03, 18k.A0A(this.A04)))) + 002.A04(this.A01)) * 31) + 002.A04(this.A02)) * 31) + 18o.A03(this.A05)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        String str = this.A04;
        String str2 = this.A03;
        String str3 = this.A06;
        List list = this.A07;
        ArenaUpvoteState arenaUpvoteState = this.A01;
        Integer num = this.A02;
        boolean z = this.A08;
        String str4 = this.A05;
        ArenaMarketGroupSelectorContent arenaMarketGroupSelectorContent = this.A00;
        StringBuilder sbA0w = 001.A0w("ArenaMarketGroup(id=", str);
        sbA0w.append(", eventId=");
        AbstractC1604L6x.A1D(str2, str3, sbA0w);
        sbA0w.append(", markets=");
        sbA0w.append(list);
        sbA0w.append(", upvotes=");
        sbA0w.append(arenaUpvoteState);
        sbA0w.append(", marketCount=");
        sbA0w.append(num);
        sbA0w.append(", hasMoreMarkets=");
        sbA0w.append(z);
        sbA0w.append(", marketsEndCursor=");
        sbA0w.append(str4);
        return 18n.A0U(arenaMarketGroupSelectorContent, ", selectorContent=", sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        parcel.writeString(this.A06);
        Iterator itA11 = 7Bt.A11(parcel, this.A07);
        while (itA11.hasNext()) {
            ((ArenaMarket) itA11.next()).writeToParcel(parcel, i);
        }
        parcel.writeParcelable(this.A01, i);
        18n.A0o(parcel, this.A02);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeString(this.A05);
        ArenaMarketGroupSelectorContent arenaMarketGroupSelectorContent = this.A00;
        if (arenaMarketGroupSelectorContent == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            arenaMarketGroupSelectorContent.writeToParcel(parcel, i);
        }
    }
}
