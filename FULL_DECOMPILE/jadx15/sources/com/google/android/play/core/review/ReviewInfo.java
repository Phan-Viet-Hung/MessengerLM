package com.google.android.play.core.review;

import X.C5409Mnt;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class ReviewInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(23);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        zza zzaVar = (zza) this;
        parcel.writeParcelable(zzaVar.A00, 0);
        parcel.writeInt(zzaVar.A01 ? 1 : 0);
    }
}
