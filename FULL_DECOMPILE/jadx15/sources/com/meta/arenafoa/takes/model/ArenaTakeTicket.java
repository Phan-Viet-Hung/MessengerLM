package com.meta.arenafoa.takes.model;

import X.001;
import X.002;
import X.18l;
import X.18n;
import X.4HX;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaTakeTicket implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(52);
    public Integer A00;
    public Integer A01;
    public Integer A02;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "WON";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "LOST";
            case 3:
                return "BACKED_OUT";
            case 4:
                return "VOIDED";
            case 5:
                return "UNKNOWN";
            default:
                return "ACTIVE";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaTakeTicket) {
                ArenaTakeTicket arenaTakeTicket = (ArenaTakeTicket) obj;
                if (this.A02 != arenaTakeTicket.A02 || !csz.areEqual(this.A00, arenaTakeTicket.A00) || !csz.areEqual(this.A01, arenaTakeTicket.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A02;
        return (((4HX.A06(num, A00(num)) * 31) + 002.A04(this.A00)) * 31) + 18l.A04(this.A01);
    }

    public String toString() {
        Integer num = this.A02;
        Integer num2 = this.A00;
        Integer num3 = this.A01;
        StringBuilder sbA0v = 001.A0v("ArenaTakeTicket(status=");
        sbA0v.append(num != null ? A00(num) : "null");
        sbA0v.append(", pointsDelta=");
        sbA0v.append(num2);
        return 18n.A0U(num3, ", returnedPoints=", sbA0v);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(A00(this.A02));
        18n.A0o(parcel, this.A00);
        Integer num = this.A01;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            4HX.A17(parcel, num, 1);
        }
    }
}
