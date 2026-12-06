package com.google.android.gms.vision.face.internal.client;

import X.2dv;
import X.C5409Mnt;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class zzf extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(9);
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public boolean A04;
    public boolean A05;

    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = 2dv.A00(parcel);
        2dv.A06(parcel, 2, this.A01);
        2dv.A06(parcel, 3, this.A02);
        2dv.A06(parcel, 4, this.A03);
        2dv.A08(parcel, 5, this.A04);
        2dv.A08(parcel, 6, this.A05);
        2dv.A04(parcel, this.A00, 7);
        2dv.A05(parcel, iA00);
    }
}
