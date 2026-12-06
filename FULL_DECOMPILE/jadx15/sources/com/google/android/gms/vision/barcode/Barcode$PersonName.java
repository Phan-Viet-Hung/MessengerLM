package com.google.android.gms.vision.barcode;

import X.2dv;
import X.C5409Mnt;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Barcode$PersonName extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(1);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = 2dv.A00(parcel);
        2dv.A0A(parcel, this.A01);
        2dv.A0B(parcel, this.A05, 3);
        2dv.A0B(parcel, this.A04, 4);
        2dv.A0B(parcel, this.A00, 5);
        2dv.A0B(parcel, this.A03, 6);
        2dv.A0B(parcel, this.A02, 7);
        2dv.A0B(parcel, this.A06, 8);
        2dv.A05(parcel, iA00);
    }
}
