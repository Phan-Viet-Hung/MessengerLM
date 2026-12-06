package com.meta.arenafoa.takes.model;

import X.0SF;
import X.18k;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaAttachedPhoto implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(45);
    public int A00;
    public int A01;
    public String A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaAttachedPhoto) {
                ArenaAttachedPhoto arenaAttachedPhoto = (ArenaAttachedPhoto) obj;
                if (!csz.areEqual(this.A02, arenaAttachedPhoto.A02) || this.A01 != arenaAttachedPhoto.A01 || this.A00 != arenaAttachedPhoto.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((18k.A0A(this.A02) + this.A01) * 31) + this.A00;
    }

    public String toString() {
        return 0SF.A19("ArenaAttachedPhoto(uri=", this.A02, ", width=", ", height=", ")", this.A01, this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
    }
}
