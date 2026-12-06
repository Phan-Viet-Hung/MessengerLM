package com.meta.arenafoa.models;

import X.002;
import X.0SF;
import X.18k;
import X.18o;
import X.ANQ;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaUserIdentity implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(42);
    public String A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaUserIdentity) {
                ArenaUserIdentity arenaUserIdentity = (ArenaUserIdentity) obj;
                if (!csz.areEqual(this.A00, arenaUserIdentity.A00) || !csz.areEqual(this.A01, arenaUserIdentity.A01) || !csz.areEqual(this.A02, arenaUserIdentity.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.A01, 18k.A0A(this.A00)) + 18o.A03(this.A02);
    }

    public String toString() {
        return 0SF.A1E("ArenaUserIdentity(id=", this.A00, ", name=", this.A01, ANQ.A00(91), this.A02, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
