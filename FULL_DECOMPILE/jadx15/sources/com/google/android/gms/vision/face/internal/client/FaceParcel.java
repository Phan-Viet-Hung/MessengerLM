package com.google.android.gms.vision.face.internal.client;

import X.2dv;
import X.C5409Mnt;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class FaceParcel extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(8);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A07;
    public float A08;
    public float A09;
    public int A0B;
    public int A0C;
    public LandmarkParcel[] A0D;
    public float A06 = 0.0f;
    public zza[] A0E = new zza[0];
    public float A0A = -1.0f;

    public FaceParcel(int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, LandmarkParcel[] landmarkParcelArr, float f7, float f8, float f9) {
        this.A0C = i;
        this.A0B = i2;
        this.A00 = f;
        this.A01 = f2;
        this.A02 = f3;
        this.A03 = f4;
        this.A04 = f5;
        this.A05 = f6;
        this.A0D = landmarkParcelArr;
        this.A07 = f7;
        this.A08 = f8;
        this.A09 = f9;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [android.os.Parcelable[], com.google.android.gms.vision.face.internal.client.zza[]] */
    /* JADX WARN: Type inference failed for: r1v8, types: [android.os.Parcelable[], com.google.android.gms.vision.face.internal.client.LandmarkParcel[]] */
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = 2dv.A00(parcel);
        2dv.A06(parcel, 1, this.A0C);
        2dv.A06(parcel, 2, this.A0B);
        2dv.A04(parcel, this.A00, 3);
        2dv.A04(parcel, this.A01, 4);
        2dv.A04(parcel, this.A02, 5);
        2dv.A04(parcel, this.A03, 6);
        2dv.A04(parcel, this.A04, 7);
        2dv.A04(parcel, this.A05, 8);
        2dv.A0E(parcel, (Parcelable[]) this.A0D, 9, i);
        2dv.A04(parcel, this.A07, 10);
        2dv.A04(parcel, this.A08, 11);
        2dv.A04(parcel, this.A09, 12);
        2dv.A0E(parcel, (Parcelable[]) this.A0E, 13, i);
        2dv.A04(parcel, this.A06, 14);
        2dv.A04(parcel, this.A0A, 15);
        2dv.A05(parcel, iA00);
    }
}
