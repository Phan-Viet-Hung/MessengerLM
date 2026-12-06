package com.google.android.gms.vision.face.internal.client;

import X.2dv;
import X.C5409Mnt;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class zza extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(7);
    public int A00;
    public PointF[] A01;

    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = 2dv.A00(parcel);
        2dv.A0E(parcel, this.A01, 2, i);
        2dv.A06(parcel, 3, this.A00);
        2dv.A05(parcel, iA00);
    }
}
