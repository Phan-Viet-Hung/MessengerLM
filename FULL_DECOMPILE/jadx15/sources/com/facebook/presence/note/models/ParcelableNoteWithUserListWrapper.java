package com.facebook.presence.note.models;

import X.7Bt;
import X.AbstractC1604L6x;
import X.YpL;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ParcelableNoteWithUserListWrapper extends DataClassSuper implements Parcelable {
    public static final Parcelable.Creator CREATOR = new YpL(58);
    public List A00;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ParcelableNoteWithUserListWrapper) && csz.areEqual(this.A00, ((ParcelableNoteWithUserListWrapper) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        Iterator itA11 = 7Bt.A11(parcel, this.A00);
        while (itA11.hasNext()) {
            AbstractC1604L6x.A0n(parcel, itA11, i);
        }
    }
}
