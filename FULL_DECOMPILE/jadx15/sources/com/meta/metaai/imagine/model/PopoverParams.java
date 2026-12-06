package com.meta.metaai.imagine.model;

import X.18k;
import X.18l;
import X.18n;
import X.4HW;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableString;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class PopoverParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(95);
    public SpannableString A00;
    public boolean A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PopoverParams) {
                PopoverParams popoverParams = (PopoverParams) obj;
                if (this.A01 != popoverParams.A01 || !csz.areEqual(this.A00, popoverParams.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 4HW.A0A(this.A01));
    }

    public String toString() {
        return 18n.A0U(this.A00, ", content=", 18l.A0u("PopoverParams(showPopupOnImpression=", this.A01));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeValue(this.A00);
    }
}
