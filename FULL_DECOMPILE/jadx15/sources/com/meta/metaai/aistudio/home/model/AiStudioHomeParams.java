package com.meta.metaai.aistudio.home.model;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18o;
import X.2n6;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.EnumC4098MBs;
import X.MBW;
import X.NR7;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class AiStudioHomeParams implements Parcelable, NR7 {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(73);
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public EnumC4098MBs A04;
    public MBW A05;
    public String A06;
    public boolean A07;
    public boolean A08;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AiStudioHomeParams) {
                AiStudioHomeParams aiStudioHomeParams = (AiStudioHomeParams) obj;
                if (this.A05 != aiStudioHomeParams.A05 || !csz.areEqual(this.A06, aiStudioHomeParams.A06) || this.A07 != aiStudioHomeParams.A07 || this.A08 != aiStudioHomeParams.A08 || this.A04 != aiStudioHomeParams.A04 || Float.compare(this.A00, aiStudioHomeParams.A00) != 0 || this.A01 != aiStudioHomeParams.A01 || this.A03 != aiStudioHomeParams.A03 || this.A02 != aiStudioHomeParams.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((18o.A01(002.A05(this.A04, 2n6.A03(this.A08, 2n6.A03(this.A07, (18k.A07(this.A05) + 18o.A03(this.A06)) * 31))), this.A00) + this.A01) * 31) + this.A03) * 31) + this.A02;
    }

    public String toString() {
        MBW mbw = this.A05;
        String str = this.A06;
        boolean z = this.A07;
        boolean z2 = this.A08;
        EnumC4098MBs enumC4098MBs = this.A04;
        float f = this.A00;
        int i = this.A01;
        int i2 = this.A03;
        int i3 = this.A02;
        StringBuilder sbA0t = 001.A0t(mbw, "AiStudioHomeParams(source=");
        sbA0t.append(", entryPoint=");
        sbA0t.append(str);
        sbA0t.append(", forceDarkMode=");
        sbA0t.append(z);
        sbA0t.append(", showHeader=");
        sbA0t.append(z2);
        sbA0t.append(", homeLayout=");
        sbA0t.append(enumC4098MBs);
        sbA0t.append(", profileAspectRatio=");
        sbA0t.append(f);
        sbA0t.append(", bottomPaddingDp=");
        sbA0t.append(i);
        sbA0t.append(", topPaddingDp=");
        sbA0t.append(i2);
        return AbstractC1604L6x.A0j(", featuredFetchCount=", sbA0t, i3);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        18l.A10(parcel, this.A05);
        parcel.writeString(this.A06);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        18l.A10(parcel, this.A04);
        parcel.writeFloat(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A02);
    }
}
