package com.facebook.xapp.messaging.feature.tee.data;

import X.002;
import X.18k;
import X.18o;
import X.Dhl;
import X.VyP;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class TEEMessageForRequest extends DataClassSuper implements Parcelable {
    public static final Parcelable.Creator CREATOR = new VyP(66);
    public final long A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final int A04;

    public TEEMessageForRequest(long j, String str, int i, String str2, String str3) {
        csz.A0n(str);
        csz.A0o(str2);
        this.A03 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A00 = j;
        this.A04 = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TEEMessageForRequest) {
                TEEMessageForRequest tEEMessageForRequest = (TEEMessageForRequest) obj;
                if (!csz.areEqual(this.A03, tEEMessageForRequest.A03) || !csz.areEqual(this.A01, tEEMessageForRequest.A01) || !csz.areEqual(this.A02, tEEMessageForRequest.A02) || this.A00 != tEEMessageForRequest.A00 || this.A04 != tEEMessageForRequest.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhl.A03(this.A00, (002.A06(this.A01, 18k.A0A(this.A03)) + 18o.A03(this.A02)) * 31) + this.A04;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A03);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeLong(this.A00);
        parcel.writeInt(this.A04);
    }
}
