package com.google.android.gms.wearable.internal;

import X.001;
import X.2dv;
import X.C5409Mnt;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class zzgp extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(17);
    public int A00;
    public String A01;
    public String A02;
    public byte[] A03;

    public final String toString() {
        int i = this.A00;
        String str = this.A01;
        byte[] bArr = this.A03;
        String string = (bArr == null ? "null" : Integer.valueOf(bArr.length)).toString();
        StringBuilder sbA0s = 001.A0s(i, "MessageEventParcelable[");
        sbA0s.append(",");
        sbA0s.append(str);
        sbA0s.append(", size=");
        sbA0s.append(string);
        return 001.A0j("]", sbA0s);
    }

    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = 2dv.A00(parcel);
        2dv.A06(parcel, 2, this.A00);
        2dv.A0B(parcel, this.A01, 3);
        2dv.A0D(parcel, this.A03, 4);
        2dv.A0B(parcel, this.A02, 5);
        2dv.A05(parcel, iA00);
    }
}
