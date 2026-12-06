package com.meta.foa.screens;

import X.C5409Mnt;
import X.HqF;
import X.NR7;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EmptyArgs implements Parcelable, NR7 {
    public static final EmptyArgs A00 = new EmptyArgs();
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(69);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        HqF.A0a(parcel);
    }
}
