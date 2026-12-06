package com.google.android.gms.wearable.internal;

import X.0SF;
import X.18o;
import X.2dv;
import X.C5409Mnt;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class zzas extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(11);
    public String A00;
    public List A01;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                zzas zzasVar = (zzas) obj;
                String str = this.A00;
                String str2 = zzasVar.A00;
                if (str != null) {
                    if (str.equals(str2)) {
                    }
                } else if (str2 != null) {
                    return false;
                }
                List list = this.A01;
                List list2 = zzasVar.A01;
                if (list != null) {
                    if (!list.equals(list2)) {
                    }
                } else if (list2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iA04 = 18o.A04(this.A00);
        List list = this.A01;
        return ((iA04 + 31) * 31) + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return 0SF.A15("CapabilityInfo{", this.A00, ", ", String.valueOf(this.A01), "}");
    }

    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = 2dv.A00(parcel);
        2dv.A0A(parcel, this.A00);
        2dv.A0C(parcel, this.A01, 3);
        2dv.A05(parcel, iA00);
    }
}
