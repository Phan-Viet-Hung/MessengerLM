package com.meta.metaai.imagine.creation.model;

import X.001;
import X.002;
import X.4HW;
import X.4HX;
import X.4So;
import X.AbstractC1603L6w;
import X.C5409Mnt;
import X.MHM;
import X.adW;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MEmuClientInteractionParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(81);
    public adW A01 = null;
    public MHM A02 = null;
    public 4So A00 = null;
    public String A03 = null;

    public MEmuClientInteractionParams() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MEmuClientInteractionParams) {
                MEmuClientInteractionParams mEmuClientInteractionParams = (MEmuClientInteractionParams) obj;
                if (this.A01 != mEmuClientInteractionParams.A01 || this.A02 != mEmuClientInteractionParams.A02 || this.A00 != mEmuClientInteractionParams.A00 || !csz.areEqual(this.A03, mEmuClientInteractionParams.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((002.A04(this.A01) * 31) + 002.A04(this.A02)) * 31) + 002.A04(this.A00)) * 31) + 4HW.A07(this.A03);
    }

    public String toString() {
        adW adw = this.A01;
        MHM mhm = this.A02;
        4So r3 = this.A00;
        String str = this.A03;
        StringBuilder sbA0t = 001.A0t(adw, "MEmuClientInteractionParams(memuClientInteractionEntrypoint=");
        sbA0t.append(", threadType=");
        sbA0t.append(mhm);
        sbA0t.append(", lsThreadType=");
        sbA0t.append(r3);
        return 4HX.A0l(", threadId=", str, sbA0t);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        AbstractC1603L6w.A12(parcel, this.A01);
        AbstractC1603L6w.A12(parcel, this.A02);
        AbstractC1603L6w.A12(parcel, this.A00);
        parcel.writeString(this.A03);
    }
}
