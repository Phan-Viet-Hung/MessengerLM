package com.facebook.presence.note.ui.nux.model;

import X.18l;
import X.18o;
import X.2n6;
import X.4HY;
import X.YpL;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NuxStatus extends DataClassSuper implements Parcelable {
    public static final Parcelable.Creator CREATOR = new YpL(67);
    public final String A00;
    public final boolean A01;
    public final Integer A02;

    public NuxStatus(boolean z, String str, Integer num) {
        this.A00 = str;
        this.A01 = z;
        this.A02 = num;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NuxStatus) {
                NuxStatus nuxStatus = (NuxStatus) obj;
                if (!csz.areEqual(this.A00, nuxStatus.A00) || this.A01 != nuxStatus.A01 || !csz.areEqual(this.A02, nuxStatus.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A01, 18o.A03(this.A00) * 31) + 18l.A04(this.A02);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A00);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(4HY.A00(parcel, this.A02));
    }
}
