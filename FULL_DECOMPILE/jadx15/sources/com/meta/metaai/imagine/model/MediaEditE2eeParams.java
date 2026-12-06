package com.meta.metaai.imagine.model;

import X.001;
import X.002;
import X.18k;
import X.18n;
import X.4HX;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MediaEditE2eeParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(93);
    public MediaEditE2eeAttachment A00;
    public Long A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaEditE2eeParams) {
                MediaEditE2eeParams mediaEditE2eeParams = (MediaEditE2eeParams) obj;
                if (!csz.areEqual(this.A01, mediaEditE2eeParams.A01) || !csz.areEqual(this.A00, mediaEditE2eeParams.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 002.A04(this.A01) * 31);
    }

    public String toString() {
        return 18n.A0U(this.A00, ", editE2eeAttachment=", 001.A0t(this.A01, "MediaEditE2eeParams(serverThreadKey="));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        Long l = this.A01;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            4HX.A16(parcel, l, 1);
        }
        this.A00.writeToParcel(parcel, i);
    }
}
