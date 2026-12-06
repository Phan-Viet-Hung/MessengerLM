package com.facebook.payments.ui.countdowntimer.model;

import X.2nh;
import X.C5407Mnr;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class PaymentsCountdownTimerParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C5407Mnr(9);
    public long A00 = 0;
    public boolean A05 = false;
    public boolean A06 = false;
    public String A02 = "%02d:%02d";
    public long A01 = 600000;
    public String A03 = null;
    public String A04 = "[[countdown_timer]]";

    public PaymentsCountdownTimerParams() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PaymentsCountdownTimerParams) {
                PaymentsCountdownTimerParams paymentsCountdownTimerParams = (PaymentsCountdownTimerParams) obj;
                if (this.A00 != paymentsCountdownTimerParams.A00 || this.A05 != paymentsCountdownTimerParams.A05 || this.A06 != paymentsCountdownTimerParams.A06 || !this.A02.equals(paymentsCountdownTimerParams.A02) || this.A01 != paymentsCountdownTimerParams.A01 || !csz.areEqual(this.A03, paymentsCountdownTimerParams.A03) || !this.A04.equals(paymentsCountdownTimerParams.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A00;
        return 2nh.A04(this.A04, 2nh.A04(this.A03, 2nh.A01(2nh.A04(this.A02, 2nh.A02(2nh.A02(((int) (j ^ (j >>> 32))) + 31, this.A05), this.A06)), this.A01)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeLong(this.A00);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeString(this.A02);
        parcel.writeLong(this.A01);
        String str = this.A03;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
        parcel.writeString(this.A04);
    }
}
