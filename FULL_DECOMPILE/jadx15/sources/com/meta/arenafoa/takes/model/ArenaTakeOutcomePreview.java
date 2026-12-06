package com.meta.arenafoa.takes.model;

import X.001;
import X.002;
import X.18k;
import X.18o;
import X.2n6;
import X.4HX;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaTakeOutcomePreview implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(50);
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaTakeOutcomePreview) {
                ArenaTakeOutcomePreview arenaTakeOutcomePreview = (ArenaTakeOutcomePreview) obj;
                if (!csz.areEqual(this.A02, arenaTakeOutcomePreview.A02) || !csz.areEqual(this.A03, arenaTakeOutcomePreview.A03) || this.A00 != arenaTakeOutcomePreview.A00 || this.A04 != arenaTakeOutcomePreview.A04 || !csz.areEqual(this.A01, arenaTakeOutcomePreview.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A04, (002.A06(this.A03, 18k.A0A(this.A02)) + this.A00) * 31) + 18o.A03(this.A01);
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A03;
        int i = this.A00;
        boolean z = this.A04;
        String str3 = this.A01;
        StringBuilder sbA0w = 001.A0w("ArenaTakeOutcomePreview(id=", str);
        AbstractC1604L6x.A1M(sbA0w, str2);
        sbA0w.append(", currentProbability=");
        sbA0w.append(i);
        sbA0w.append(", isResolved=");
        sbA0w.append(z);
        return 4HX.A0l(", colorHex=", str3, sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeString(this.A01);
    }
}
