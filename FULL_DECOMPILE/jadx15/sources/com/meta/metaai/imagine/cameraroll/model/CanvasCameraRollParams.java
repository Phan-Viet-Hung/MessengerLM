package com.meta.metaai.imagine.cameraroll.model;

import X.001;
import X.002;
import X.18l;
import X.18o;
import X.2n6;
import X.7Bt;
import X.C5409Mnt;
import X.MBT;
import X.NR7;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class CanvasCameraRollParams implements Parcelable, NR7 {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(76);
    public final int A00;
    public final MBT A01;
    public final String A02;
    public final boolean A03;

    public CanvasCameraRollParams(MBT mbt, String str, int i, boolean z) {
        csz.A0o(mbt);
        this.A00 = i;
        this.A01 = mbt;
        this.A02 = str;
        this.A03 = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CanvasCameraRollParams) {
                CanvasCameraRollParams canvasCameraRollParams = (CanvasCameraRollParams) obj;
                if (this.A00 != canvasCameraRollParams.A00 || this.A01 != canvasCameraRollParams.A01 || !csz.areEqual(this.A02, canvasCameraRollParams.A02) || this.A03 != canvasCameraRollParams.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, (002.A05(this.A01, this.A00 * 31) + 18o.A03(this.A02)) * 31);
    }

    public String toString() {
        int i = this.A00;
        MBT mbt = this.A01;
        String str = this.A02;
        boolean z = this.A03;
        StringBuilder sbA0s = 001.A0s(i, "CanvasCameraRollParams(maxNumberOfImagesSelected=");
        sbA0s.append(", mediaPickerType=");
        sbA0s.append(mbt);
        sbA0s.append(", mediaPickerSubtitle=");
        sbA0s.append(str);
        return 7Bt.A0w(", shouldShowAlbumPicker=", sbA0s, z);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeInt(this.A00);
        18l.A10(parcel, this.A01);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A03 ? 1 : 0);
    }

    public CanvasCameraRollParams() {
        this(MBT.ImageOnly, null, 1, false);
    }
}
