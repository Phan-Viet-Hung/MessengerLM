package com.meta.metaai.imagine.unifiedintent;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18n;
import X.18o;
import X.2n6;
import X.4HW;
import X.4HX;
import X.AbstractC1603L6w;
import X.AbstractC1604L6x;
import X.C5408Mns;
import X.MC5;
import X.MEJ;
import X.NR7;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.model.ImagineSource;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class UnifiedIntentParams implements Parcelable, NR7 {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(13);
    public MEJ A00;
    public EditCanvasMediaParams A01;
    public ImagineSource A02;
    public MC5 A03;
    public Integer A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public boolean A0D;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UnifiedIntentParams) {
                UnifiedIntentParams unifiedIntentParams = (UnifiedIntentParams) obj;
                if (this.A02 != unifiedIntentParams.A02 || !csz.areEqual(this.A0C, unifiedIntentParams.A0C) || !csz.areEqual(this.A05, unifiedIntentParams.A05) || !csz.areEqual(this.A01, unifiedIntentParams.A01) || this.A0D != unifiedIntentParams.A0D || !csz.areEqual(this.A0A, unifiedIntentParams.A0A) || !csz.areEqual(this.A09, unifiedIntentParams.A09) || !csz.areEqual(this.A08, unifiedIntentParams.A08) || this.A03 != unifiedIntentParams.A03 || this.A00 != unifiedIntentParams.A00 || !csz.areEqual(this.A04, unifiedIntentParams.A04) || !csz.areEqual(this.A0B, unifiedIntentParams.A0B) || !csz.areEqual(this.A07, unifiedIntentParams.A07) || !csz.areEqual(this.A06, unifiedIntentParams.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((002.A05(this.A00, (((((((2n6.A03(this.A0D, 002.A05(this.A01, 002.A06(this.A05, 002.A06(this.A0C, 18k.A07(this.A02))))) + 18o.A03(this.A0A)) * 31) + 18o.A03(this.A09)) * 31) + 18o.A03(this.A08)) * 31) + 002.A04(this.A03)) * 31) + 002.A04(this.A04)) * 31) + 18o.A03(this.A0B)) * 31) + 18o.A03(this.A07)) * 31) + 4HW.A07(this.A06);
    }

    public String toString() {
        ImagineSource imagineSource = this.A02;
        String str = this.A0C;
        String str2 = this.A05;
        EditCanvasMediaParams editCanvasMediaParams = this.A01;
        boolean z = this.A0D;
        String str3 = this.A0A;
        String str4 = this.A09;
        String str5 = this.A08;
        MC5 mc5 = this.A03;
        MEJ mej = this.A00;
        Integer num = this.A04;
        String str6 = this.A0B;
        String str7 = this.A07;
        String str8 = this.A06;
        StringBuilder sbA0t = 001.A0t(imagineSource, "UnifiedIntentParams(source=");
        AbstractC1604L6x.A1A(", surfaceSessionId=", str, str2, sbA0t);
        sbA0t.append(", editCanvasMediaParams=");
        sbA0t.append(editCanvasMediaParams);
        AbstractC1604L6x.A1H(str3, str4, sbA0t, z);
        sbA0t.append(", postId=");
        sbA0t.append(str5);
        sbA0t.append(", initialDisplayMode=");
        sbA0t.append(mc5);
        sbA0t.append(", darkModeConfig=");
        sbA0t.append(mej);
        sbA0t.append(", headerStringRes=");
        sbA0t.append(num);
        sbA0t.append(", sourceStringOverride=");
        sbA0t.append(str6);
        sbA0t.append(", photoId=");
        sbA0t.append(str7);
        return 4HX.A0l(", initialEffectEntId=", str8, sbA0t);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A05);
        parcel.writeParcelable(this.A01, i);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A09);
        parcel.writeString(this.A08);
        AbstractC1603L6w.A12(parcel, this.A03);
        18l.A10(parcel, this.A00);
        18n.A0o(parcel, this.A04);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A07);
        parcel.writeString(this.A06);
    }
}
