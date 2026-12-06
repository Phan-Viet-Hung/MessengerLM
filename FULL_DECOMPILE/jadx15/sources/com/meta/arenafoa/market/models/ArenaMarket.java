package com.meta.arenafoa.market.models;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18n;
import X.18o;
import X.2n6;
import X.4HV;
import X.4HW;
import X.4HX;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.Dhl;
import X.MCH;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.meta.arenafoa.feedback.models.ArenaFeedback;
import com.meta.arenafoa.upvotes.ArenaUpvoteState;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaMarket implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(30);
    public int A00;
    public long A01;
    public ArenaFeedback A02;
    public ArenaEvent A03;
    public ArenaMarketGroup A04;
    public MCH A05;
    public ArenaUpvoteState A06;
    public Boolean A07;
    public Float A08;
    public Float A09;
    public Integer A0A;
    public Long A0B;
    public Long A0C;
    public Long A0D;
    public Long A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public String A0R;
    public String A0S;
    public String A0T;
    public String A0U;
    public String A0V;
    public String A0W;
    public String A0X;
    public boolean A0Y;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaMarket) {
                ArenaMarket arenaMarket = (ArenaMarket) obj;
                if (!csz.areEqual(this.A0M, arenaMarket.A0M) || !csz.areEqual(this.A0I, arenaMarket.A0I) || !csz.areEqual(this.A0G, arenaMarket.A0G) || !csz.areEqual(this.A0H, arenaMarket.A0H) || !csz.areEqual(this.A0O, arenaMarket.A0O) || !csz.areEqual(this.A0P, arenaMarket.A0P) || !csz.areEqual(this.A0F, arenaMarket.A0F) || !csz.areEqual(this.A0W, arenaMarket.A0W) || !csz.areEqual(this.A0T, arenaMarket.A0T) || !csz.areEqual(this.A0S, arenaMarket.A0S) || !csz.areEqual(this.A0R, arenaMarket.A0R) || !csz.areEqual(this.A0Q, arenaMarket.A0Q) || !csz.areEqual(this.A04, arenaMarket.A04) || !csz.areEqual(this.A0J, arenaMarket.A0J) || !csz.areEqual(this.A0N, arenaMarket.A0N) || !csz.areEqual(this.A08, arenaMarket.A08) || !csz.areEqual(this.A09, arenaMarket.A09) || !csz.areEqual(this.A0L, arenaMarket.A0L) || this.A05 != arenaMarket.A05 || this.A01 != arenaMarket.A01 || this.A00 != arenaMarket.A00 || !csz.areEqual(this.A0A, arenaMarket.A0A) || !csz.areEqual(this.A0E, arenaMarket.A0E) || this.A0Y != arenaMarket.A0Y || !csz.areEqual(this.A0B, arenaMarket.A0B) || !csz.areEqual(this.A0C, arenaMarket.A0C) || !csz.areEqual(this.A0D, arenaMarket.A0D) || !csz.areEqual(this.A07, arenaMarket.A07) || !csz.areEqual(this.A02, arenaMarket.A02) || !csz.areEqual(this.A06, arenaMarket.A06) || !csz.areEqual(this.A0K, arenaMarket.A0K) || !csz.areEqual(this.A03, arenaMarket.A03) || !csz.areEqual(this.A0U, arenaMarket.A0U) || !csz.areEqual(this.A0X, arenaMarket.A0X) || !csz.areEqual(this.A0V, arenaMarket.A0V)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((((((2n6.A03(this.A0Y, (((((Dhl.A03(this.A01, 002.A05(this.A05, (((((((((((((((((((002.A06(this.A0W, (((((((002.A06(this.A0G, 002.A06(this.A0I, 18k.A0A(this.A0M))) + 18o.A03(this.A0H)) * 31) + 18o.A03(this.A0O)) * 31) + 18o.A03(this.A0P)) * 31) + 18o.A03(this.A0F)) * 31) + 18o.A03(this.A0T)) * 31) + 18o.A03(this.A0S)) * 31) + 18o.A03(this.A0R)) * 31) + 18o.A03(this.A0Q)) * 31) + 002.A04(this.A04)) * 31) + 18o.A03(this.A0J)) * 31) + 18o.A03(this.A0N)) * 31) + 002.A04(this.A08)) * 31) + 002.A04(this.A09)) * 31) + 18o.A03(this.A0L)) * 31)) + this.A00) * 31) + 002.A04(this.A0A)) * 31) + 002.A04(this.A0E)) * 31) + 002.A04(this.A0B)) * 31) + 002.A04(this.A0C)) * 31) + 002.A04(this.A0D)) * 31) + 002.A04(this.A07)) * 31) + 002.A04(this.A02)) * 31) + 002.A04(this.A06)) * 31) + 18o.A03(this.A0K)) * 31) + 002.A04(this.A03)) * 31) + 18o.A03(this.A0U)) * 31) + 18o.A03(this.A0X)) * 31) + 4HW.A07(this.A0V);
    }

    public String toString() {
        String str = this.A0M;
        String str2 = this.A0I;
        String str3 = this.A0G;
        String str4 = this.A0H;
        String str5 = this.A0O;
        String str6 = this.A0P;
        String str7 = this.A0F;
        String str8 = this.A0W;
        String str9 = this.A0T;
        String str10 = this.A0S;
        String str11 = this.A0R;
        String str12 = this.A0Q;
        ArenaMarketGroup arenaMarketGroup = this.A04;
        String str13 = this.A0J;
        String str14 = this.A0N;
        Float f = this.A08;
        Float f2 = this.A09;
        String str15 = this.A0L;
        MCH mch = this.A05;
        long j = this.A01;
        int i = this.A00;
        Integer num = this.A0A;
        Long l = this.A0E;
        boolean z = this.A0Y;
        Long l2 = this.A0B;
        Long l3 = this.A0C;
        Long l4 = this.A0D;
        Boolean bool = this.A07;
        ArenaFeedback arenaFeedback = this.A02;
        ArenaUpvoteState arenaUpvoteState = this.A06;
        String str16 = this.A0K;
        ArenaEvent arenaEvent = this.A03;
        String str17 = this.A0U;
        String str18 = this.A0X;
        String str19 = this.A0V;
        StringBuilder sbA0w = 001.A0w("ArenaMarket(id=", str);
        sbA0w.append(", contentUrl=");
        sbA0w.append(str2);
        sbA0w.append(", categoryId=");
        sbA0w.append(str3);
        sbA0w.append(", categoryName=");
        sbA0w.append(str4);
        sbA0w.append(", parentCategoryId=");
        sbA0w.append(str5);
        sbA0w.append(", parentCategoryName=");
        sbA0w.append(str6);
        sbA0w.append(", categoryIconUrl=");
        AbstractC1604L6x.A1D(str7, str8, sbA0w);
        sbA0w.append(", presentationTitle=");
        sbA0w.append(str9);
        sbA0w.append(", presentationContextLabel=");
        sbA0w.append(str10);
        sbA0w.append(", presentationContextDetail=");
        sbA0w.append(str11);
        sbA0w.append(", presentationContentId=");
        sbA0w.append(str12);
        sbA0w.append(", presentationGroup=");
        sbA0w.append(arenaMarketGroup);
        AbstractC1604L6x.A14(", description=", str13, str14, sbA0w);
        sbA0w.append(", imageFocusX=");
        sbA0w.append(f);
        sbA0w.append(", imageFocusY=");
        sbA0w.append(f2);
        sbA0w.append(", gifUrl=");
        sbA0w.append(str15);
        sbA0w.append(", status=");
        sbA0w.append(mch);
        sbA0w.append(", volume=");
        sbA0w.append(j);
        sbA0w.append(", takesCount=");
        sbA0w.append(i);
        sbA0w.append(", picksCount=");
        sbA0w.append(num);
        sbA0w.append(", startTime=");
        sbA0w.append(l);
        sbA0w.append(", isEventLive=");
        sbA0w.append(z);
        sbA0w.append(", closeTime=");
        sbA0w.append(l2);
        sbA0w.append(", creationTimeSeconds=");
        sbA0w.append(l3);
        sbA0w.append(", resolutionTimeSeconds=");
        sbA0w.append(l4);
        sbA0w.append(", isVoided=");
        sbA0w.append(bool);
        sbA0w.append(", feedback=");
        sbA0w.append(arenaFeedback);
        sbA0w.append(", upvotes=");
        sbA0w.append(arenaUpvoteState);
        sbA0w.append(", externalProvider=");
        sbA0w.append(str16);
        sbA0w.append(4HV.A00(414));
        sbA0w.append(arenaEvent);
        sbA0w.append(", resolutionNote=");
        sbA0w.append(str17);
        sbA0w.append(", topLevelCategorySlug=");
        sbA0w.append(str18);
        return 4HX.A0l(", rootCategoryName=", str19, sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A0M);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0O);
        parcel.writeString(this.A0P);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0W);
        parcel.writeString(this.A0T);
        parcel.writeString(this.A0S);
        parcel.writeString(this.A0R);
        parcel.writeString(this.A0Q);
        ArenaMarketGroup arenaMarketGroup = this.A04;
        if (arenaMarketGroup == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            arenaMarketGroup.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A0J);
        parcel.writeString(this.A0N);
        AbstractC1604L6x.A0m(parcel, this.A08);
        AbstractC1604L6x.A0m(parcel, this.A09);
        parcel.writeString(this.A0L);
        18l.A10(parcel, this.A05);
        parcel.writeLong(this.A01);
        parcel.writeInt(this.A00);
        18n.A0o(parcel, this.A0A);
        18n.A0p(parcel, this.A0E);
        parcel.writeInt(this.A0Y ? 1 : 0);
        18n.A0p(parcel, this.A0B);
        18n.A0p(parcel, this.A0C);
        18n.A0p(parcel, this.A0D);
        18n.A0m(parcel, this.A07);
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A06, i);
        parcel.writeString(this.A0K);
        ArenaEvent arenaEvent = this.A03;
        if (arenaEvent == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            arenaEvent.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A0U);
        parcel.writeString(this.A0X);
        parcel.writeString(this.A0V);
    }
}
