package com.facebook.messaging.games.extension.discovery.models;

import X.csz;
import X.eCS;
import X.eoT;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class GamesDiscoveryExtensionParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new eoT(70);
    public final ThreadKey A00;
    public final Integer A01;
    public final String A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    public GamesDiscoveryExtensionParams(ThreadKey threadKey, Integer num, String str, boolean z, boolean z2, boolean z3) {
        csz.A0h(num);
        this.A00 = threadKey;
        this.A03 = z;
        this.A05 = z2;
        this.A04 = z3;
        this.A01 = num;
        this.A02 = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeParcelable(this.A00, i);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeString(eCS.A00(this.A01));
        parcel.writeString(this.A02);
    }
}
