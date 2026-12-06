package com.meta.metaai.imagine.creation.model;

import X.0SF;
import X.18o;
import X.4HW;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EntrypointContextParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(77);
    public Integer A00 = null;
    public String A01 = null;
    public String A02 = null;

    public EntrypointContextParams() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EntrypointContextParams) {
                EntrypointContextParams entrypointContextParams = (EntrypointContextParams) obj;
                if (this.A00 != entrypointContextParams.A00 || !csz.areEqual(this.A01, entrypointContextParams.A01) || !csz.areEqual(this.A02, entrypointContextParams.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A00;
        return ((((num == null ? 0 : (-319531453) + num.intValue()) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A02);
    }

    public String toString() {
        Integer num = this.A00;
        return 0SF.A1E("EntrypointContextParams(contextType=", num != null ? "FB_POST" : "null", ", contextId=", this.A01, ", feedbackContextId=", this.A02, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        if (this.A00 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString("FB_POST");
        }
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
