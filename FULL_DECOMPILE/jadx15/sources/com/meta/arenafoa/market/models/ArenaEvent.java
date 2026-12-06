package com.meta.arenafoa.market.models;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18n;
import X.18o;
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
public final class ArenaEvent implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(28);
    public ArenaCategoryRef A00;
    public ArenaEventKind$Ugc A01;
    public ArenaUpvoteState A02;
    public Integer A03;
    public Long A04;
    public Long A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public List A0F;
    public List A0G;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaEvent) {
                ArenaEvent arenaEvent = (ArenaEvent) obj;
                if (!csz.areEqual(this.A0A, arenaEvent.A0A) || !csz.areEqual(this.A0E, arenaEvent.A0E) || !csz.areEqual(this.A01, arenaEvent.A01) || !csz.areEqual(this.A00, arenaEvent.A00) || !csz.areEqual(this.A0D, arenaEvent.A0D) || !csz.areEqual(this.A08, arenaEvent.A08) || !csz.areEqual(this.A0B, arenaEvent.A0B) || !csz.areEqual(this.A05, arenaEvent.A05) || !csz.areEqual(this.A0C, arenaEvent.A0C) || !csz.areEqual(this.A09, arenaEvent.A09) || !csz.areEqual(this.A04, arenaEvent.A04) || !csz.areEqual(this.A0F, arenaEvent.A0F) || !csz.areEqual(this.A03, arenaEvent.A03) || !csz.areEqual(this.A06, arenaEvent.A06) || !csz.areEqual(this.A07, arenaEvent.A07) || !csz.areEqual(this.A0G, arenaEvent.A0G) || !csz.areEqual(this.A02, arenaEvent.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((002.A05(this.A0F, (((((((((((((002.A05(this.A00, 002.A05(this.A01, 002.A06(this.A0E, 18k.A0A(this.A0A)))) + 18o.A03(this.A0D)) * 31) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A0B)) * 31) + 002.A04(this.A05)) * 31) + 18o.A03(this.A0C)) * 31) + 18o.A03(this.A09)) * 31) + 002.A04(this.A04)) * 31) + 002.A04(this.A03)) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A07)) * 31) + 002.A04(this.A0G)) * 31) + 18l.A04(this.A02);
    }

    public String toString() {
        String str = this.A0A;
        String str2 = this.A0E;
        ArenaEventKind$Ugc arenaEventKind$Ugc = this.A01;
        ArenaCategoryRef arenaCategoryRef = this.A00;
        String str3 = this.A0D;
        String str4 = this.A08;
        String str5 = this.A0B;
        Long l = this.A05;
        String str6 = this.A0C;
        String str7 = this.A09;
        Long l2 = this.A04;
        List list = this.A0F;
        Integer num = this.A03;
        String str8 = this.A06;
        String str9 = this.A07;
        List list2 = this.A0G;
        ArenaUpvoteState arenaUpvoteState = this.A02;
        StringBuilder sbA0v = 001.A0v("ArenaEvent(id=");
        AbstractC1604L6x.A1D(str, str2, sbA0v);
        sbA0v.append(", kind=");
        sbA0v.append(arenaEventKind$Ugc);
        sbA0v.append(", category=");
        sbA0v.append(arenaCategoryRef);
        AbstractC1604L6x.A1Q(sbA0v, str3);
        AbstractC1604L6x.A14(", details=", str4, str5, sbA0v);
        sbA0v.append(", startTime=");
        sbA0v.append(l);
        sbA0v.append(", location=");
        sbA0v.append(str6);
        sbA0v.append(", externalProvider=");
        sbA0v.append(str7);
        sbA0v.append(", creationTime=");
        sbA0v.append(l2);
        sbA0v.append(", items=");
        sbA0v.append(list);
        sbA0v.append(", itemCount=");
        sbA0v.append(num);
        sbA0v.append(", aiSummary=");
        sbA0v.append(str8);
        sbA0v.append(", aiSummaryId=");
        sbA0v.append(str9);
        sbA0v.append(", socialInsights=");
        sbA0v.append(list2);
        return 18n.A0U(arenaUpvoteState, ", upvotes=", sbA0v);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0E);
        parcel.writeParcelable(this.A01, i);
        this.A00.writeToParcel(parcel, i);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A08);
        parcel.writeString(this.A0B);
        18n.A0p(parcel, this.A05);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A09);
        18n.A0p(parcel, this.A04);
        Iterator itA11 = 7Bt.A11(parcel, this.A0F);
        while (itA11.hasNext()) {
            AbstractC1604L6x.A0n(parcel, itA11, i);
        }
        18n.A0o(parcel, this.A03);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        List list = this.A0G;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            Iterator itA12 = 7Bt.A11(parcel, list);
            while (itA12.hasNext()) {
                ((ArenaSocialPost) itA12.next()).writeToParcel(parcel, i);
            }
        }
        parcel.writeParcelable(this.A02, i);
    }
}
