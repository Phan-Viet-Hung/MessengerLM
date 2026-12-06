package com.meta.metaai.imagine.video.model;

import X.001;
import X.002;
import X.18k;
import X.18o;
import X.2n6;
import X.4HW;
import X.7Bt;
import X.AbstractC1604L6x;
import X.C5408Mns;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineVideoPromptPiece implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(19);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineVideoPromptPiece) {
                ImagineVideoPromptPiece imagineVideoPromptPiece = (ImagineVideoPromptPiece) obj;
                if (!csz.areEqual(this.A02, imagineVideoPromptPiece.A02) || !csz.areEqual(this.A01, imagineVideoPromptPiece.A01) || !csz.areEqual(this.A04, imagineVideoPromptPiece.A04) || !csz.areEqual(this.A00, imagineVideoPromptPiece.A00) || !csz.areEqual(this.A03, imagineVideoPromptPiece.A03) || !csz.areEqual(this.A05, imagineVideoPromptPiece.A05) || this.A07 != imagineVideoPromptPiece.A07 || this.A06 != imagineVideoPromptPiece.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A06, 2n6.A03(this.A07, (((002.A06(this.A00, 002.A06(this.A04, 002.A06(this.A01, 18k.A0A(this.A02)))) + 18o.A03(this.A03)) * 31) + 4HW.A07(this.A05)) * 31));
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A01;
        String str3 = this.A04;
        String str4 = this.A00;
        String str5 = this.A03;
        String str6 = this.A05;
        boolean z = this.A07;
        boolean z2 = this.A06;
        StringBuilder sbA0w = 001.A0w("ImagineVideoPromptPiece(id=", str);
        sbA0w.append(", displayName=");
        sbA0w.append(str2);
        sbA0w.append(", longPrompt=");
        sbA0w.append(str3);
        AbstractC1604L6x.A14(", description=", str4, str5, sbA0w);
        sbA0w.append(", videoUrl=");
        sbA0w.append(str6);
        sbA0w.append(", isExclusiveSelection=");
        sbA0w.append(z);
        return 7Bt.A0w(", allowMultiSelect=", sbA0w, z2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeString(this.A04);
        parcel.writeString(this.A00);
        parcel.writeString(this.A03);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
    }
}
