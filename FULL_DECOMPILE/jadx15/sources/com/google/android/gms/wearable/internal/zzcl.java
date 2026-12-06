package com.google.android.gms.wearable.internal;

import X.001;
import X.2dv;
import X.ANS;
import X.C5409Mnt;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class zzcl extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(16);
    public int A00;
    public List A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof zzcl) {
                zzcl zzclVar = (zzcl) obj;
                if (this.A00 == zzclVar.A00 && this.A02 == zzclVar.A02 && this.A03 == zzclVar.A03 && this.A04 == zzclVar.A04 && this.A05 == zzclVar.A05) {
                    List list = zzclVar.A01;
                    List list2 = this.A01;
                    if (list2 == null ? list2 != list : list == null || !list2.containsAll(list) || list2.size() != list.size()) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A00), Boolean.valueOf(this.A02), Boolean.valueOf(this.A03), Boolean.valueOf(this.A04), Boolean.valueOf(this.A05), this.A01});
    }

    public final String toString() {
        int i = this.A00;
        boolean z = this.A02;
        boolean z2 = this.A03;
        boolean z3 = this.A04;
        boolean z4 = this.A05;
        String strValueOf = String.valueOf(this.A01);
        StringBuilder sbA0s = 001.A0s(i, "ConsentResponse {statusCode =");
        sbA0s.append(", hasTosConsent =");
        sbA0s.append(z);
        sbA0s.append(", hasLoggingConsent =");
        sbA0s.append(z2);
        sbA0s.append(", hasCloudSyncConsent =");
        sbA0s.append(z3);
        sbA0s.append(", hasLocationConsent =");
        sbA0s.append(z4);
        sbA0s.append(", accountConsentRecords =");
        return ANS.A0s(strValueOf, sbA0s);
    }

    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = 2dv.A00(parcel);
        2dv.A06(parcel, 1, this.A00);
        2dv.A08(parcel, 2, this.A02);
        2dv.A08(parcel, 3, this.A03);
        2dv.A08(parcel, 4, this.A04);
        2dv.A08(parcel, 5, this.A05);
        2dv.A0C(parcel, this.A01, 6);
        2dv.A05(parcel, iA00);
    }
}
