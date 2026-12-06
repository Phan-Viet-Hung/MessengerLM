package com.meta.arenafoa.market.models;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18n;
import X.18o;
import X.2n6;
import X.4HX;
import X.AbstractC1603L6w;
import X.C5409Mnt;
import X.Dhl;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaSocialPost implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(35);
    public long A00;
    public Integer A01;
    public Long A02;
    public Long A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;

    public static String A00(Integer num) {
        return 1 - num.intValue() != 0 ? "THREADS" : "FACEBOOK";
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaSocialPost) {
                ArenaSocialPost arenaSocialPost = (ArenaSocialPost) obj;
                if (!csz.areEqual(this.A07, arenaSocialPost.A07) || this.A01 != arenaSocialPost.A01 || !csz.areEqual(this.A06, arenaSocialPost.A06) || !csz.areEqual(this.A05, arenaSocialPost.A05) || !csz.areEqual(this.A04, arenaSocialPost.A04) || this.A0A != arenaSocialPost.A0A || !csz.areEqual(this.A09, arenaSocialPost.A09) || this.A00 != arenaSocialPost.A00 || !csz.areEqual(this.A08, arenaSocialPost.A08) || !csz.areEqual(this.A03, arenaSocialPost.A03) || !csz.areEqual(this.A02, arenaSocialPost.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0A = 18k.A0A(this.A07);
        Integer num = this.A01;
        return ((002.A06(this.A08, Dhl.A03(this.A00, 002.A06(this.A09, 2n6.A03(this.A0A, (002.A06(this.A05, 002.A06(this.A06, AbstractC1603L6w.A05(num, A00(num), iA0A))) + 18o.A03(this.A04)) * 31)))) + 002.A04(this.A03)) * 31) + 18l.A04(this.A02);
    }

    public String toString() {
        String str = this.A07;
        Integer num = this.A01;
        String str2 = this.A06;
        String str3 = this.A05;
        String str4 = this.A04;
        boolean z = this.A0A;
        String str5 = this.A09;
        long j = this.A00;
        String str6 = this.A08;
        Long l = this.A03;
        Long l2 = this.A02;
        StringBuilder sbA0w = 001.A0w("ArenaSocialPost(id=", str);
        sbA0w.append(", source=");
        sbA0w.append(num != null ? A00(num) : "null");
        sbA0w.append(", authorName=");
        sbA0w.append(str2);
        sbA0w.append(", authorDisplayName=");
        sbA0w.append(str3);
        sbA0w.append(", authorAvatarUrl=");
        sbA0w.append(str4);
        sbA0w.append(", isAuthorVerified=");
        sbA0w.append(z);
        sbA0w.append(", text=");
        sbA0w.append(str5);
        sbA0w.append(", createdTimeSeconds=");
        sbA0w.append(j);
        sbA0w.append(", permalink=");
        sbA0w.append(str6);
        sbA0w.append(", reactionCount=");
        sbA0w.append(l);
        return 18n.A0U(l2, ", commentCount=", sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A07);
        parcel.writeString(A00(this.A01));
        parcel.writeString(this.A06);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeString(this.A09);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A08);
        18n.A0p(parcel, this.A03);
        Long l = this.A02;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            4HX.A16(parcel, l, 1);
        }
    }
}
