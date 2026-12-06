package com.meta.metaai.messaging.contextualtask.model;

import X.7Bt;
import X.C5408Mns;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ContextualTaskParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(24);
    public int A00;
    public long A01;
    public long A02;
    public Task A03;
    public Integer A04;
    public String A05;
    public List A06;
    public boolean A07;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeParcelable(this.A03, i);
        parcel.writeLong(this.A01);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeLong(this.A02);
        parcel.writeInt(this.A00);
        Iterator itA11 = 7Bt.A11(parcel, this.A06);
        while (itA11.hasNext()) {
            ((Message) itA11.next()).writeToParcel(parcel, i);
        }
        parcel.writeString(this.A05);
    }
}
