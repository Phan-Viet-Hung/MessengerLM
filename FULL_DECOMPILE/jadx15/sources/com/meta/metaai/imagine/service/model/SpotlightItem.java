package com.meta.metaai.imagine.service.model;

import X.001;
import X.002;
import X.18k;
import X.18n;
import X.18o;
import X.2n6;
import X.4HW;
import X.7Bt;
import X.AbstractC1604L6x;
import X.C5408Mns;
import X.QJb;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class SpotlightItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(11);
    public String A00;
    public String A01;
    public List A02;
    public List A03;
    public boolean A04;

    public SpotlightItem(String str, String str2, List list, List list2, boolean z) {
        this.A01 = str;
        this.A00 = str2;
        this.A04 = z;
        this.A02 = list;
        this.A03 = list2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final boolean A00() {
        List list = this.A02;
        if (list.isEmpty()) {
            return false;
        }
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!csz.areEqual(((ImagineSuggestion) it.next()).A09, ((ImagineSuggestion) QJb.A0x(list)).A09)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SpotlightItem) {
                SpotlightItem spotlightItem = (SpotlightItem) obj;
                if (!csz.areEqual(this.A01, spotlightItem.A01) || !csz.areEqual(this.A00, spotlightItem.A00) || this.A04 != spotlightItem.A04 || !this.A02.equals(spotlightItem.A02) || !this.A03.equals(spotlightItem.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A03, 002.A05(this.A02, 2n6.A03(this.A04, ((18o.A03(this.A01) * 31) + 4HW.A07(this.A00)) * 31)));
    }

    public String toString() {
        String str = this.A01;
        String str2 = this.A00;
        boolean z = this.A04;
        List list = this.A02;
        List list2 = this.A03;
        StringBuilder sbA0w = 001.A0w("SpotlightItem(title=", str);
        AbstractC1604L6x.A1Q(sbA0w, str2);
        sbA0w.append(", showProfilePic=");
        sbA0w.append(z);
        sbA0w.append(", imagineSuggestions=");
        sbA0w.append(list);
        return 18n.A0U(list2, ", supplementalIcebreakers=", sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
        parcel.writeInt(this.A04 ? 1 : 0);
        Iterator itA11 = 7Bt.A11(parcel, this.A02);
        while (itA11.hasNext()) {
            ((ImagineSuggestion) itA11.next()).writeToParcel(parcel, i);
        }
        Iterator itA12 = 7Bt.A11(parcel, this.A03);
        while (itA12.hasNext()) {
            ((ImagineSuggestion) itA12.next()).writeToParcel(parcel, i);
        }
    }
}
