package com.meta.arenafoa.takes.model;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18n;
import X.18o;
import X.4HW;
import X.7Bt;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.MCH;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaTakeMarketContext implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(49);
    public MCH A00;
    public Float A01;
    public Float A02;
    public Long A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public List A0A;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaTakeMarketContext) {
                ArenaTakeMarketContext arenaTakeMarketContext = (ArenaTakeMarketContext) obj;
                if (!csz.areEqual(this.A07, arenaTakeMarketContext.A07) || !csz.areEqual(this.A09, arenaTakeMarketContext.A09) || this.A00 != arenaTakeMarketContext.A00 || !csz.areEqual(this.A03, arenaTakeMarketContext.A03) || !csz.areEqual(this.A06, arenaTakeMarketContext.A06) || !csz.areEqual(this.A01, arenaTakeMarketContext.A01) || !csz.areEqual(this.A02, arenaTakeMarketContext.A02) || !csz.areEqual(this.A05, arenaTakeMarketContext.A05) || !csz.areEqual(this.A08, arenaTakeMarketContext.A08) || !csz.areEqual(this.A04, arenaTakeMarketContext.A04) || !csz.areEqual(this.A0A, arenaTakeMarketContext.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A0A, (((((((((((((002.A05(this.A00, 002.A06(this.A09, 18k.A0A(this.A07))) + 002.A04(this.A03)) * 31) + 18o.A03(this.A06)) * 31) + 002.A04(this.A01)) * 31) + 002.A04(this.A02)) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A08)) * 31) + 4HW.A07(this.A04)) * 31);
    }

    public String toString() {
        String str = this.A07;
        String str2 = this.A09;
        MCH mch = this.A00;
        Long l = this.A03;
        String str3 = this.A06;
        Float f = this.A01;
        Float f2 = this.A02;
        String str4 = this.A05;
        String str5 = this.A08;
        String str6 = this.A04;
        List list = this.A0A;
        StringBuilder sbA0v = 001.A0v("ArenaTakeMarketContext(marketId=");
        AbstractC1604L6x.A1D(str, str2, sbA0v);
        sbA0v.append(", status=");
        sbA0v.append(mch);
        sbA0v.append(", closeTime=");
        sbA0v.append(l);
        AbstractC1604L6x.A1O(sbA0v, str3);
        sbA0v.append(", imageFocusX=");
        sbA0v.append(f);
        sbA0v.append(", imageFocusY=");
        sbA0v.append(f2);
        sbA0v.append(", categoryName=");
        sbA0v.append(str4);
        sbA0v.append(", parentCategoryName=");
        sbA0v.append(str5);
        sbA0v.append(", categoryIconUrl=");
        sbA0v.append(str6);
        return 18n.A0U(list, ", outcomes=", sbA0v);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A07);
        parcel.writeString(this.A09);
        18l.A10(parcel, this.A00);
        18n.A0p(parcel, this.A03);
        parcel.writeString(this.A06);
        AbstractC1604L6x.A0m(parcel, this.A01);
        AbstractC1604L6x.A0m(parcel, this.A02);
        parcel.writeString(this.A05);
        parcel.writeString(this.A08);
        parcel.writeString(this.A04);
        Iterator itA11 = 7Bt.A11(parcel, this.A0A);
        while (itA11.hasNext()) {
            ((ArenaTakeOutcomePreview) itA11.next()).writeToParcel(parcel, i);
        }
    }
}
