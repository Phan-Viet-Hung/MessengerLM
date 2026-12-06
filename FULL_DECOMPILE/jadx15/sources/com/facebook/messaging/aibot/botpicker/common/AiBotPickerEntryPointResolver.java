package com.facebook.messaging.aibot.botpicker.common;

import X.18l;
import X.7HZ;
import X.AbstractC1603L6w;
import X.JEa;
import X.bPp;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class AiBotPickerEntryPointResolver implements Parcelable {
    public static final Parcelable.Creator CREATOR = new bPp(52);
    public final 7HZ A00;
    public final 7HZ A01;
    public final JEa A02;

    public AiBotPickerEntryPointResolver(7HZ r2, JEa jEa) {
        this.A00 = r2;
        this.A02 = jEa;
        this.A01 = jEa == JEa.A0E ? 7HZ.A0c : r2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        AbstractC1603L6w.A12(parcel, this.A00);
        JEa jEa = this.A02;
        if (jEa == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            18l.A10(parcel, jEa);
        }
    }

    public AiBotPickerEntryPointResolver() {
        this(null, null);
    }
}
