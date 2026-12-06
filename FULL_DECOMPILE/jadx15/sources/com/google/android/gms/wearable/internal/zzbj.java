package com.google.android.gms.wearable.internal;

import X.0SF;
import X.18j;
import X.2dv;
import X.4HV;
import X.C5409Mnt;
import X.NTP;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class zzbj extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(12);
    public int A00;
    public int A01;
    public int A02;
    public zzbu A03;

    public final void A00(NTP ntp) {
        int i = this.A00;
        if (i == 1) {
            ntp.ESn(this.A03);
            return;
        }
        if (i == 2) {
            ntp.ESl(this.A03);
            return;
        }
        if (i == 3) {
            ntp.EjL(this.A03);
        } else if (i != 4) {
            Log.w("ChannelEventParcelable", 0SF.A0V(4HV.A00(483), i));
        } else {
            ntp.EtZ(this.A03);
        }
    }

    public final String toString() {
        String strA00;
        String string;
        String strValueOf = String.valueOf(this.A03);
        int i = this.A00;
        if (i == 1) {
            strA00 = "CHANNEL_OPENED";
        } else if (i == 2) {
            strA00 = 18j.A00(539);
        } else if (i != 3) {
            strA00 = i != 4 ? Integer.toString(i) : "OUTPUT_CLOSED";
        } else {
            strA00 = "INPUT_CLOSED";
        }
        int i2 = this.A01;
        if (i2 == 0) {
            string = "CLOSE_REASON_NORMAL";
        } else if (i2 == 1) {
            string = "CLOSE_REASON_DISCONNECTED";
        } else if (i2 != 2) {
            string = i2 != 3 ? Integer.toString(i2) : "CLOSE_REASON_LOCAL_CLOSE";
        } else {
            string = "CLOSE_REASON_REMOTE_CLOSE";
        }
        return 0SF.A1G("ChannelEventParcelable[, channel=", strValueOf, ", type=", strA00, ", closeReason=", string, ", appErrorCode=", "]", this.A02);
    }

    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = 2dv.A00(parcel);
        2dv.A09(parcel, this.A03, 2, i);
        2dv.A06(parcel, 3, this.A00);
        2dv.A06(parcel, 4, this.A01);
        2dv.A06(parcel, 5, this.A02);
        2dv.A05(parcel, iA00);
    }
}
