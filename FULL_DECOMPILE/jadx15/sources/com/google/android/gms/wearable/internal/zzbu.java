package com.google.android.gms.wearable.internal;

import X.0SF;
import X.2dv;
import X.9CK;
import X.C5409Mnt;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.wearable.Channel;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class zzbu extends AbstractSafeParcelable implements Parcelable, Channel {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(13);
    public String A00;
    public String A01;
    public String A02;

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof zzbu) {
                zzbu zzbuVar = (zzbu) obj;
                if (!this.A00.equals(zzbuVar.A00) || !9CK.A01(zzbuVar.A01, this.A01) || !9CK.A01(zzbuVar.A02, this.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.A00.hashCode();
    }

    public final String toString() {
        String str = this.A00;
        int i = 0;
        for (char c : str.toCharArray()) {
            i += c;
        }
        String strTrim = str.trim();
        int length = strTrim.length();
        if (length > 25) {
            strTrim = 0SF.A0L(i, strTrim.substring(0, 10), "...", strTrim.substring(length - 10, length), "::");
        }
        return 0SF.A1E("Channel{token=", strTrim, ", nodeId=", this.A01, ", path=", this.A02, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = 2dv.A00(parcel);
        2dv.A0A(parcel, this.A00);
        2dv.A0B(parcel, this.A01, 3);
        2dv.A0B(parcel, this.A02, 4);
        2dv.A05(parcel, iA00);
    }
}
