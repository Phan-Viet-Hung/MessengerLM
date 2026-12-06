package com.google.android.gms.vision.barcode;

import X.2dv;
import X.C5409Mnt;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Barcode$GeoPoint extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(2);
    public double A00;
    public double A01;

    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = 2dv.A00(parcel);
        double d = this.A00;
        parcel.writeInt(524290);
        parcel.writeDouble(d);
        double d2 = this.A01;
        parcel.writeInt(524291);
        parcel.writeDouble(d2);
        2dv.A05(parcel, iA00);
    }
}
