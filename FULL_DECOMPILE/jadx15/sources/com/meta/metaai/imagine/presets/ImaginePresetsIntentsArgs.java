package com.meta.metaai.imagine.presets;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18o;
import X.2n6;
import X.4HW;
import X.4So;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.Dhl;
import X.NR7;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.meta.metaai.imagine.model.ImagineSource;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImaginePresetsIntentsArgs implements Parcelable, NR7 {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(97);
    public long A00;
    public 4So A01;
    public ImagineSource A02;
    public String A03;
    public String A04;
    public boolean A05;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImaginePresetsIntentsArgs) {
                ImaginePresetsIntentsArgs imaginePresetsIntentsArgs = (ImaginePresetsIntentsArgs) obj;
                if (this.A02 != imaginePresetsIntentsArgs.A02 || !csz.areEqual(this.A03, imaginePresetsIntentsArgs.A03) || this.A01 != imaginePresetsIntentsArgs.A01 || this.A05 != imaginePresetsIntentsArgs.A05 || !csz.areEqual(this.A04, imaginePresetsIntentsArgs.A04) || this.A00 != imaginePresetsIntentsArgs.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhl.A02(this.A00, (2n6.A03(this.A05, (((18k.A07(this.A02) + 18o.A03(this.A03)) * 31) + 002.A04(this.A01)) * 31) + 4HW.A07(this.A04)) * 31);
    }

    public String toString() {
        ImagineSource imagineSource = this.A02;
        String str = this.A03;
        4So r6 = this.A01;
        boolean z = this.A05;
        String str2 = this.A04;
        long j = this.A00;
        StringBuilder sbA0t = 001.A0t(imagineSource, "ImaginePresetsIntentsArgs(source=");
        sbA0t.append(", surfaceSessionId=");
        sbA0t.append(str);
        sbA0t.append(", lsThreadType=");
        sbA0t.append(r6);
        AbstractC1604L6x.A1V(sbA0t, z);
        AbstractC1604L6x.A1P(sbA0t, str2);
        sbA0t.append(", presetsQueryFreshCacheTtlHours=");
        sbA0t.append(j);
        return 002.A0P(sbA0t);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A03);
        4So r1 = this.A01;
        if (r1 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            18l.A10(parcel, r1);
        }
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeString(this.A04);
        parcel.writeLong(this.A00);
    }
}
