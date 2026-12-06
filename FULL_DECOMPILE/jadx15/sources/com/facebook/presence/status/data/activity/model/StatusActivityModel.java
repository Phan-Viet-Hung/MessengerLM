package com.facebook.presence.status.data.activity.model;

import X.002;
import X.0SF;
import X.18k;
import X.YpL;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StatusActivityModel extends DataClassSuper implements Parcelable {
    public static final Parcelable.Creator CREATOR = new YpL(69);
    public final int A00;
    public final String A01;
    public final String A02;

    @NeverInline
    public StatusActivityModel(String str, String str2, int i) {
        csz.A0n(str);
        csz.A0o(str2);
        this.A02 = str;
        this.A01 = str2;
        this.A00 = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StatusActivityModel) {
                StatusActivityModel statusActivityModel = (StatusActivityModel) obj;
                if (!csz.areEqual(this.A02, statusActivityModel.A02) || !csz.areEqual(this.A01, statusActivityModel.A01) || this.A00 != statusActivityModel.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.A01, 18k.A0A(this.A02)) + this.A00;
    }

    public String toString() {
        return 0SF.A1C("StatusActivityModel(id=", this.A02, ", emoji=", this.A01, ", type=", ")", this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A00);
    }
}
