package com.google.android.gms.wearable.internal;

import X.001;
import X.002;
import X.2dv;
import X.C5409Mnt;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class zzhg extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(19);
    public int A00;
    public String A01;
    public String A02;
    public boolean A03;

    public final boolean equals(Object obj) {
        if (obj instanceof zzhg) {
            return ((zzhg) obj).A01.equals(this.A01);
        }
        return false;
    }

    public final int hashCode() {
        return this.A01.hashCode();
    }

    public final String toString() {
        String str = this.A02;
        String str2 = this.A01;
        int i = this.A00;
        boolean z = this.A03;
        StringBuilder sbA0w = 001.A0w("Node{", str);
        sbA0w.append(", id=");
        sbA0w.append(str2);
        sbA0w.append(", hops=");
        sbA0w.append(i);
        sbA0w.append(", isNearby=");
        sbA0w.append(z);
        return 002.A0Q(sbA0w);
    }

    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = 2dv.A00(parcel);
        2dv.A0A(parcel, this.A01);
        2dv.A0B(parcel, this.A02, 3);
        2dv.A06(parcel, 4, this.A00);
        2dv.A08(parcel, 5, this.A03);
        2dv.A05(parcel, iA00);
    }
}
