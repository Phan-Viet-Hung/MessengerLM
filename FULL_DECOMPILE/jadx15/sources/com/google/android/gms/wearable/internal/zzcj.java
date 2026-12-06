package com.google.android.gms.wearable.internal;

import X.0SF;
import X.18j;
import X.2dv;
import X.C5409Mnt;
import android.os.Parcel;
import android.os.Parcelable;
import app.hushmessenger.extension.TonePalette;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class zzcj extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(15);
    public int A00;
    public String A01;

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (this != obj) {
            if (obj instanceof zzcj) {
                zzcj zzcjVar = (zzcj) obj;
                if (this.A00 != zzcjVar.A00 || ((str = this.A01) != (str2 = zzcjVar.A01) && (str == null || !str.equals(str2)))) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A00), this.A01});
    }

    public final String toString() {
        String strA00;
        int i = this.A00;
        switch (i) {
            case -9:
                strA00 = "Migration was cancelled";
                break;
            case -8:
                strA00 = "Another migration is already in progress";
                break;
            case -7:
                strA00 = "Connect message malformed";
                break;
            case -6:
                strA00 = "Migration status mismatch between watch and phone";
                break;
            case -5:
                strA00 = "Phone switching feature disabled";
                break;
            case -4:
                strA00 = "Did not receive connect msg";
                break;
            case -3:
                strA00 = "No bluetooth connection";
                break;
            case -2:
                strA00 = "Accounts mismatch";
                break;
            case -1:
                strA00 = "Unknown failure";
                break;
            case 0:
                strA00 = 18j.A00(144);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                strA00 = "Connection handshake in progress";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                strA00 = "Connection handshake complete";
                break;
            case 3:
                strA00 = "Sync with old node suspended";
                break;
            case 4:
                strA00 = "Control plane transport connected";
                break;
            case 5:
                strA00 = "Accounts Matched";
                break;
            case 6:
                strA00 = "Association to watch terminated";
                break;
            default:
                strA00 = 0SF.A0V("Unrecognized state value: ", i);
                break;
        }
        return String.format("ConnectionStateEvent: address: %s, state: %s", this.A01, strA00);
    }

    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = 2dv.A00(parcel);
        2dv.A06(parcel, 1, this.A00);
        2dv.A0A(parcel, this.A01);
        2dv.A05(parcel, iA00);
    }
}
