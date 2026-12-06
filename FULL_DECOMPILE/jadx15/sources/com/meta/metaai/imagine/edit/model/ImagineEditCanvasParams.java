package com.meta.metaai.imagine.edit.model;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18o;
import X.2n6;
import X.4HW;
import X.4HX;
import X.4So;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.MEJ;
import X.NR7;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineEditCanvasParams implements Parcelable, NR7 {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(85);
    public final 4So A00;
    public final MEJ A01;
    public final EditCanvasMediaParams A02;
    public final ImagineSource A03;
    public final MetaAILoggingParams A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;

    public ImagineEditCanvasParams(4So r2, MEJ mej, EditCanvasMediaParams editCanvasMediaParams, ImagineSource imagineSource, MetaAILoggingParams metaAILoggingParams, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        4HX.A1O(imagineSource, str2, str3);
        csz.A0j(metaAILoggingParams);
        csz.A0k(editCanvasMediaParams);
        csz.A0q(mej, 18);
        this.A03 = imagineSource;
        this.A0E = str;
        this.A06 = str2;
        this.A0F = str3;
        this.A05 = str4;
        this.A00 = r2;
        this.A04 = metaAILoggingParams;
        this.A02 = editCanvasMediaParams;
        this.A0G = str5;
        this.A0O = z;
        this.A0P = z2;
        this.A0K = z3;
        this.A0I = z4;
        this.A07 = str6;
        this.A0N = z5;
        this.A0A = str7;
        this.A0Q = z6;
        this.A0J = z7;
        this.A01 = mej;
        this.A0M = z8;
        this.A0H = z9;
        this.A09 = str8;
        this.A08 = str9;
        this.A0L = z10;
        this.A0C = str10;
        this.A0B = str11;
        this.A0D = str12;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineEditCanvasParams) {
                ImagineEditCanvasParams imagineEditCanvasParams = (ImagineEditCanvasParams) obj;
                if (this.A03 != imagineEditCanvasParams.A03 || !csz.areEqual(this.A0E, imagineEditCanvasParams.A0E) || !this.A06.equals(imagineEditCanvasParams.A06) || !this.A0F.equals(imagineEditCanvasParams.A0F) || !csz.areEqual(this.A05, imagineEditCanvasParams.A05) || this.A00 != imagineEditCanvasParams.A00 || !this.A04.equals(imagineEditCanvasParams.A04) || !this.A02.equals(imagineEditCanvasParams.A02) || !csz.areEqual(this.A0G, imagineEditCanvasParams.A0G) || this.A0O != imagineEditCanvasParams.A0O || this.A0P != imagineEditCanvasParams.A0P || this.A0K != imagineEditCanvasParams.A0K || this.A0I != imagineEditCanvasParams.A0I || !csz.areEqual(this.A07, imagineEditCanvasParams.A07) || this.A0N != imagineEditCanvasParams.A0N || !csz.areEqual(this.A0A, imagineEditCanvasParams.A0A) || this.A0Q != imagineEditCanvasParams.A0Q || this.A0J != imagineEditCanvasParams.A0J || this.A01 != imagineEditCanvasParams.A01 || this.A0M != imagineEditCanvasParams.A0M || this.A0H != imagineEditCanvasParams.A0H || !csz.areEqual(this.A09, imagineEditCanvasParams.A09) || !csz.areEqual(this.A08, imagineEditCanvasParams.A08) || this.A0L != imagineEditCanvasParams.A0L || !csz.areEqual(this.A0C, imagineEditCanvasParams.A0C) || !csz.areEqual(this.A0B, imagineEditCanvasParams.A0B) || !csz.areEqual(this.A0D, imagineEditCanvasParams.A0D)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((2n6.A03(this.A0L, (((2n6.A03(this.A0H, 2n6.A03(this.A0M, 002.A05(this.A01, 2n6.A03(this.A0J, 2n6.A03(this.A0Q, (2n6.A03(this.A0N, (2n6.A03(this.A0I, 2n6.A03(this.A0K, 2n6.A03(this.A0P, 2n6.A03(this.A0O, (002.A05(this.A02, 002.A05(this.A04, (((002.A06(this.A0F, 002.A06(this.A06, (18k.A07(this.A03) + 18o.A03(this.A0E)) * 31)) + 18o.A03(this.A05)) * 31) + 002.A04(this.A00)) * 31)) + 18o.A03(this.A0G)) * 31)))) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A0A)) * 31))))) + 18o.A03(this.A09)) * 31) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A0C)) * 31) + 18o.A03(this.A0B)) * 31) + 4HW.A07(this.A0D);
    }

    public String toString() {
        ImagineSource imagineSource = this.A03;
        String str = this.A0E;
        String str2 = this.A06;
        String str3 = this.A0F;
        String str4 = this.A05;
        4So r0 = this.A00;
        MetaAILoggingParams metaAILoggingParams = this.A04;
        EditCanvasMediaParams editCanvasMediaParams = this.A02;
        String str5 = this.A0G;
        boolean z = this.A0O;
        boolean z2 = this.A0P;
        boolean z3 = this.A0K;
        boolean z4 = this.A0I;
        String str6 = this.A07;
        boolean z5 = this.A0N;
        String str7 = this.A0A;
        boolean z6 = this.A0Q;
        boolean z7 = this.A0J;
        MEJ mej = this.A01;
        boolean z8 = this.A0M;
        boolean z9 = this.A0H;
        String str8 = this.A09;
        String str9 = this.A08;
        boolean z10 = this.A0L;
        String str10 = this.A0C;
        String str11 = this.A0B;
        String str12 = this.A0D;
        StringBuilder sbA0t = 001.A0t(imagineSource, "ImagineEditCanvasParams(source=");
        AbstractC1604L6x.A1A(", sourceStringOverride=", str, str2, sbA0t);
        AbstractC1604L6x.A1E(str3, str4, sbA0t);
        AbstractC1604L6x.A12(r0, metaAILoggingParams, ", lsThreadType=", sbA0t);
        sbA0t.append(", editCanvasMediaParams=");
        sbA0t.append(editCanvasMediaParams);
        AbstractC1604L6x.A1P(sbA0t, str5);
        AbstractC1604L6x.A1W(sbA0t, z, z2);
        sbA0t.append(", isLaunchedFromCanvasFlow=");
        sbA0t.append(z3);
        AbstractC1604L6x.A1F(", isAnimateEnabled=", str6, sbA0t, z4);
        sbA0t.append(", launchWithinContainer=");
        sbA0t.append(z5);
        sbA0t.append(", promptId=");
        sbA0t.append(str7);
        sbA0t.append(", shouldEditInPlace=");
        sbA0t.append(z6);
        sbA0t.append(", isImageToVideoExperience=");
        sbA0t.append(z7);
        sbA0t.append(", darkModeConfig=");
        sbA0t.append(mej);
        sbA0t.append(", keepBottomSheetOpenOnSuccess=");
        sbA0t.append(z8);
        sbA0t.append(", disableContainerTransition=");
        sbA0t.append(z9);
        sbA0t.append(", postId=");
        sbA0t.append(str8);
        sbA0t.append(", photoId=");
        sbA0t.append(str9);
        AbstractC1604L6x.A1H(str10, str11, sbA0t, z10);
        return 4HX.A0l(", socialAICreationSubEntrypoint=", str12, sbA0t);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A06);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A05);
        4So r1 = this.A00;
        if (r1 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            18l.A10(parcel, r1);
        }
        parcel.writeParcelable(this.A04, i);
        this.A02.writeToParcel(parcel, i);
        parcel.writeString(this.A0G);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeString(this.A07);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeString(this.A0A);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        18l.A10(parcel, this.A01);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeString(this.A09);
        parcel.writeString(this.A08);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0D);
    }
}
