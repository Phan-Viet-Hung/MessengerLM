package com.meta.metaai.imagine.creation.model;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18o;
import X.2n6;
import X.4HW;
import X.4HX;
import X.7Bs;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.MCF;
import X.MGL;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineCanvasImage implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(78);
    public final int A00;
    public final int A01;
    public final MCF A02;
    public final MGL A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final boolean A0E;

    public ImagineCanvasImage(MCF mcf, MGL mgl, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, int i2, boolean z) {
        7Bs.A1O(str, str2, mcf);
        csz.A0i(mgl);
        this.A04 = str;
        this.A05 = str2;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = mcf;
        this.A03 = mgl;
        this.A09 = str3;
        this.A0A = str4;
        this.A06 = str5;
        this.A08 = str6;
        this.A07 = str7;
        this.A0B = str8;
        this.A0E = z;
        this.A0C = str9;
        this.A0D = str10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineCanvasImage) {
                ImagineCanvasImage imagineCanvasImage = (ImagineCanvasImage) obj;
                if (!this.A04.equals(imagineCanvasImage.A04) || !this.A05.equals(imagineCanvasImage.A05) || this.A01 != imagineCanvasImage.A01 || this.A00 != imagineCanvasImage.A00 || this.A02 != imagineCanvasImage.A02 || this.A03 != imagineCanvasImage.A03 || !csz.areEqual(this.A09, imagineCanvasImage.A09) || !csz.areEqual(this.A0A, imagineCanvasImage.A0A) || !csz.areEqual(this.A06, imagineCanvasImage.A06) || !csz.areEqual(this.A08, imagineCanvasImage.A08) || !csz.areEqual(this.A07, imagineCanvasImage.A07) || !csz.areEqual(this.A0B, imagineCanvasImage.A0B) || this.A0E != imagineCanvasImage.A0E || !csz.areEqual(this.A0C, imagineCanvasImage.A0C) || !csz.areEqual(this.A0D, imagineCanvasImage.A0D)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((2n6.A03(this.A0E, (((((((((((002.A05(this.A03, 002.A05(this.A02, (((002.A06(this.A05, 18k.A0A(this.A04)) + this.A01) * 31) + this.A00) * 31)) + 18o.A03(this.A09)) * 31) + 18o.A03(this.A0A)) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A0B)) * 31) + 18o.A03(this.A0C)) * 31) + 4HW.A07(this.A0D);
    }

    public String toString() {
        String str = this.A04;
        String str2 = this.A05;
        int i = this.A01;
        int i2 = this.A00;
        MCF mcf = this.A02;
        MGL mgl = this.A03;
        String str3 = this.A09;
        String str4 = this.A0A;
        String str5 = this.A06;
        String str6 = this.A08;
        String str7 = this.A07;
        String str8 = this.A0B;
        boolean z = this.A0E;
        String str9 = this.A0C;
        String str10 = this.A0D;
        StringBuilder sbA0w = 001.A0w("ImagineCanvasImage(imageId=", str);
        AbstractC1604L6x.A1O(sbA0w, str2);
        sbA0w.append(", mediaWidth=");
        sbA0w.append(i);
        sbA0w.append(", mediaHeight=");
        sbA0w.append(i2);
        AbstractC1604L6x.A11(mcf, mgl, ", mediaType=", sbA0w);
        sbA0w.append(", requestId=");
        sbA0w.append(str3);
        AbstractC1604L6x.A13(", responseId=", str4, str5, sbA0w);
        AbstractC1604L6x.A16(", promptSubmissionEventId=", str6, str7, sbA0w);
        sbA0w.append(", imageRemoteUrl=");
        sbA0w.append(str8);
        sbA0w.append(", hasBeenEdited=");
        sbA0w.append(z);
        AbstractC1604L6x.A1T(sbA0w, str9);
        return 4HX.A0l(", userInteractionInfoId=", str10, sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        18l.A10(parcel, this.A02);
        18l.A10(parcel, this.A03);
        parcel.writeString(this.A09);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A06);
        parcel.writeString(this.A08);
        parcel.writeString(this.A07);
        parcel.writeString(this.A0B);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0D);
    }
}
