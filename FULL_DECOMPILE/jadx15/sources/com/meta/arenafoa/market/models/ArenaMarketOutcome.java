package com.meta.arenafoa.market.models;

import X.001;
import X.002;
import X.18k;
import X.18n;
import X.18o;
import X.2n6;
import X.4HX;
import X.ANQ;
import X.AbstractC1603L6w;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.Dhl;
import X.MBQ;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaMarketOutcome implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(34);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public MBQ A05;
    public MBQ A06;
    public Integer A07;
    public Integer A08;
    public Integer A09;
    public Long A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaMarketOutcome) {
                ArenaMarketOutcome arenaMarketOutcome = (ArenaMarketOutcome) obj;
                if (!csz.areEqual(this.A0F, arenaMarketOutcome.A0F) || !csz.areEqual(this.A0H, arenaMarketOutcome.A0H) || !csz.areEqual(this.A0G, arenaMarketOutcome.A0G) || this.A00 != arenaMarketOutcome.A00 || this.A04 != arenaMarketOutcome.A04 || this.A0L != arenaMarketOutcome.A0L || this.A0M != arenaMarketOutcome.A0M || !csz.areEqual(this.A07, arenaMarketOutcome.A07) || this.A02 != arenaMarketOutcome.A02 || this.A0K != arenaMarketOutcome.A0K || !csz.areEqual(this.A0J, arenaMarketOutcome.A0J) || this.A03 != arenaMarketOutcome.A03 || this.A01 != arenaMarketOutcome.A01 || !csz.areEqual(this.A08, arenaMarketOutcome.A08) || !csz.areEqual(this.A0A, arenaMarketOutcome.A0A) || this.A06 != arenaMarketOutcome.A06 || this.A05 != arenaMarketOutcome.A05 || !csz.areEqual(this.A0B, arenaMarketOutcome.A0B) || !csz.areEqual(this.A0E, arenaMarketOutcome.A0E) || !csz.areEqual(this.A0D, arenaMarketOutcome.A0D) || !csz.areEqual(this.A0C, arenaMarketOutcome.A0C) || !csz.areEqual(this.A0I, arenaMarketOutcome.A0I) || !csz.areEqual(this.A09, arenaMarketOutcome.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((2n6.A03(this.A0K, (((2n6.A03(this.A0M, 2n6.A03(this.A0L, Dhl.A03(this.A04, (002.A06(this.A0G, 002.A06(this.A0H, 18k.A0A(this.A0F))) + this.A00) * 31))) + 002.A04(this.A07)) * 31) + this.A02) * 31) + 18o.A03(this.A0J)) * 31) + this.A03) * 31) + this.A01) * 31) + 002.A04(this.A08)) * 31) + 002.A04(this.A0A)) * 31) + 002.A04(this.A06)) * 31) + 002.A04(this.A05)) * 31) + 18o.A03(this.A0B)) * 31) + 18o.A03(this.A0E)) * 31) + 18o.A03(this.A0D)) * 31) + 18o.A03(this.A0C)) * 31) + 18o.A03(this.A0I)) * 31) + 002.A04(this.A09)) * 31;
    }

    public String toString() {
        String str = this.A0F;
        String str2 = this.A0H;
        String str3 = this.A0G;
        int i = this.A00;
        long j = this.A04;
        boolean z = this.A0L;
        boolean z2 = this.A0M;
        Integer num = this.A07;
        int i2 = this.A02;
        boolean z3 = this.A0K;
        String str4 = this.A0J;
        int i3 = this.A03;
        int i4 = this.A01;
        Integer num2 = this.A08;
        Long l = this.A0A;
        MBQ mbq = this.A06;
        MBQ mbq2 = this.A05;
        String str5 = this.A0B;
        String str6 = this.A0E;
        String str7 = this.A0D;
        String str8 = this.A0C;
        String str9 = this.A0I;
        Integer num3 = this.A09;
        StringBuilder sbA0w = 001.A0w("ArenaMarketOutcome(id=", str);
        sbA0w.append(", marketId=");
        sbA0w.append(str2);
        AbstractC1604L6x.A1M(sbA0w, str3);
        sbA0w.append(", currentProbability=");
        sbA0w.append(i);
        sbA0w.append(", volume=");
        sbA0w.append(j);
        sbA0w.append(", isResolved=");
        sbA0w.append(z);
        sbA0w.append(", isSelected=");
        sbA0w.append(z2);
        sbA0w.append(", buyCost=");
        sbA0w.append(num);
        sbA0w.append(", sharesHeld=");
        sbA0w.append(i2);
        sbA0w.append(", hasLivePosition=");
        sbA0w.append(z3);
        sbA0w.append(", viewerPositionId=");
        sbA0w.append(str4);
        sbA0w.append(", winPayoutPts=");
        sbA0w.append(i3);
        sbA0w.append(", currentValuePts=");
        sbA0w.append(i4);
        sbA0w.append(", costPaid=");
        sbA0w.append(num2);
        sbA0w.append(", createdAtSeconds=");
        sbA0w.append(l);
        sbA0w.append(", viewerResult=");
        sbA0w.append(mbq);
        sbA0w.append(", result=");
        sbA0w.append(mbq2);
        sbA0w.append(", colorHex=");
        sbA0w.append(str5);
        sbA0w.append(", iconUrl=");
        sbA0w.append(str6);
        sbA0w.append(ANQ.A00(48));
        sbA0w.append(str7);
        sbA0w.append(", competitorId=");
        sbA0w.append(str8);
        sbA0w.append(", sportingEventCompetitorId=");
        sbA0w.append(str9);
        sbA0w.append(", sportingEventScore=");
        sbA0w.append(num3);
        return 18n.A0U((Object) null, ", receiptValues=", sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0G);
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A04);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        18n.A0o(parcel, this.A07);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeString(this.A0J);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A01);
        18n.A0o(parcel, this.A08);
        18n.A0p(parcel, this.A0A);
        AbstractC1603L6w.A12(parcel, this.A06);
        AbstractC1603L6w.A12(parcel, this.A05);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0I);
        Integer num = this.A09;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            4HX.A17(parcel, num, 1);
        }
    }
}
