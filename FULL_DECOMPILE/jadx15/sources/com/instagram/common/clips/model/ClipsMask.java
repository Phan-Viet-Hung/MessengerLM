package com.instagram.common.clips.model;

import X.001;
import X.002;
import X.0SF;
import X.18k;
import X.18l;
import X.18n;
import X.18o;
import X.2n6;
import X.4HX;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.EVQ;
import X.Yor;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ClipsMask implements Parcelable {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final Float A04;
    public final Float A05;
    public final Float A06;
    public final String A07;
    public final boolean A08;
    public final Float A09;
    public final Integer A0A;
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(25);
    public static final ClipsMask A0B = new ClipsMask(null, null, null, null, null, "UNKNOWN", 0.0f, 0.0f, 0.0f, 0.0f, false);

    public ClipsMask(Float f, Float f2, Float f3, Float f4, Integer num, String str, float f5, float f6, float f7, float f8, boolean z) {
        csz.A0n(str);
        this.A07 = str;
        this.A00 = f5;
        this.A01 = f6;
        this.A03 = f7;
        this.A02 = f8;
        this.A08 = z;
        this.A06 = f;
        this.A05 = f2;
        this.A04 = f3;
        this.A09 = f4;
        this.A0A = num;
        if (!EVQ.A00.contains(str)) {
            throw 0SF.A06("Invalid shapeType: ", str);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ClipsMask) {
                ClipsMask clipsMask = (ClipsMask) obj;
                if (!this.A07.equals(clipsMask.A07) || Float.compare(this.A00, clipsMask.A00) != 0 || Float.compare(this.A01, clipsMask.A01) != 0 || Float.compare(this.A03, clipsMask.A03) != 0 || Float.compare(this.A02, clipsMask.A02) != 0 || this.A08 != clipsMask.A08 || !csz.areEqual(this.A06, clipsMask.A06) || !csz.areEqual(this.A05, clipsMask.A05) || !csz.areEqual(this.A04, clipsMask.A04) || !csz.areEqual(this.A09, clipsMask.A09) || !csz.areEqual(this.A0A, clipsMask.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((2n6.A03(this.A08, 18o.A01(18o.A01(18o.A01(18o.A01(18k.A0A(this.A07), this.A00), this.A01), this.A03), this.A02)) + 002.A04(this.A06)) * 31) + 002.A04(this.A05)) * 31) + 002.A04(this.A04)) * 31) + 002.A04(this.A09)) * 31) + 18l.A04(this.A0A);
    }

    public String toString() {
        String str = this.A07;
        float f = this.A00;
        float f2 = this.A01;
        float f3 = this.A03;
        float f4 = this.A02;
        boolean z = this.A08;
        Float f5 = this.A06;
        Float f6 = this.A05;
        Float f7 = this.A04;
        Float f8 = this.A09;
        Integer num = this.A0A;
        StringBuilder sbA0w = 001.A0w("ClipsMask(shapeType=", str);
        sbA0w.append(", centerX=");
        sbA0w.append(f);
        sbA0w.append(", centerY=");
        sbA0w.append(f2);
        sbA0w.append(Yor.A00(222));
        sbA0w.append(f3);
        sbA0w.append(", featherAlpha=");
        sbA0w.append(f4);
        sbA0w.append(", inverted=");
        sbA0w.append(z);
        sbA0w.append(", widthPercentage=");
        sbA0w.append(f5);
        sbA0w.append(", heightPercentage=");
        sbA0w.append(f6);
        sbA0w.append(", cornerRadius=");
        sbA0w.append(f7);
        sbA0w.append(", borderWidth=");
        sbA0w.append(f8);
        return 18n.A0U(num, ", borderColor=", sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A07);
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A03);
        parcel.writeFloat(this.A02);
        parcel.writeInt(this.A08 ? 1 : 0);
        AbstractC1604L6x.A0m(parcel, this.A06);
        AbstractC1604L6x.A0m(parcel, this.A05);
        AbstractC1604L6x.A0m(parcel, this.A04);
        AbstractC1604L6x.A0m(parcel, this.A09);
        Integer num = this.A0A;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            4HX.A17(parcel, num, 1);
        }
    }

    public ClipsMask() {
        this(null, null, null, null, null, "UNKNOWN", 0.0f, 0.0f, 0.0f, 0.0f, false);
    }
}
