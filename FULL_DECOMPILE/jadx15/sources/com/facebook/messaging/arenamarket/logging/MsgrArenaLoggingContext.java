package com.facebook.messaging.arenamarket.logging;

import X.002;
import X.18l;
import X.4HW;
import X.MHG;
import X.bPp;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MsgrArenaLoggingContext extends DataClassSuper implements Parcelable {
    public static final Parcelable.Creator CREATOR = new bPp(70);
    public final MHG A00;
    public final String A01;

    public MsgrArenaLoggingContext(MHG mhg, String str) {
        this.A00 = mhg;
        this.A01 = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MsgrArenaLoggingContext) {
                MsgrArenaLoggingContext msgrArenaLoggingContext = (MsgrArenaLoggingContext) obj;
                if (this.A00 != msgrArenaLoggingContext.A00 || !csz.areEqual(this.A01, msgrArenaLoggingContext.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (002.A04(this.A00) * 31) + 4HW.A07(this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        MHG mhg = this.A00;
        if (mhg == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            18l.A10(parcel, mhg);
        }
        parcel.writeString(this.A01);
    }

    public MsgrArenaLoggingContext() {
        this(null, null);
    }
}
