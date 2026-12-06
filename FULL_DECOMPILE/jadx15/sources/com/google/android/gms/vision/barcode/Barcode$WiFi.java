package com.google.android.gms.vision.barcode;

import X.2dv;
import X.C5409Mnt;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Barcode$WiFi extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(5);
    public int A00;
    public String A01;
    public String A02;

    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = 2dv.A00(parcel);
        2dv.A0A(parcel, this.A02);
        2dv.A0B(parcel, this.A01, 3);
        2dv.A06(parcel, 4, this.A00);
        2dv.A05(parcel, iA00);
    }
}
