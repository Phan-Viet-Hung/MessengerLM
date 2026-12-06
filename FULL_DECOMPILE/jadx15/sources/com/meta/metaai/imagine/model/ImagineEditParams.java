package com.meta.metaai.imagine.model;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18o;
import X.2n6;
import X.4So;
import X.7Bs;
import X.7Bt;
import X.AbstractC1603L6w;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.Dhl;
import X.EnumC4100MBu;
import X.EnumC4132MDb;
import X.NR7;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.meta.metaai.shared.model.MetaAILoggingParams;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineEditParams implements Parcelable, NR7 {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(89);
    public final 4So A00;
    public final ImageAspectRatio A01;
    public final EnumC4100MBu A02;
    public final ImagineFeature A03;
    public final ImagineSource A04;
    public final MediaEditParams A05;
    public final PopoverParams A06;
    public final PromptParams A07;
    public final MetaAILoggingParams A08;
    public final EnumC4132MDb A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;

    public ImagineEditParams(4So r2, ImageAspectRatio imageAspectRatio, EnumC4100MBu enumC4100MBu, ImagineFeature imagineFeature, ImagineSource imagineSource, MediaEditParams mediaEditParams, PopoverParams popoverParams, PromptParams promptParams, MetaAILoggingParams metaAILoggingParams, EnumC4132MDb enumC4132MDb, String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        7Bs.A1N(imagineSource, imageAspectRatio, imagineFeature);
        csz.A0q(str4, 13);
        Dhl.A1G(metaAILoggingParams, enumC4100MBu);
        this.A04 = imagineSource;
        this.A05 = mediaEditParams;
        this.A0C = str;
        this.A01 = imageAspectRatio;
        this.A03 = imagineFeature;
        this.A07 = promptParams;
        this.A06 = popoverParams;
        this.A0E = z;
        this.A0G = z2;
        this.A0J = z3;
        this.A0K = z4;
        this.A0A = str2;
        this.A0D = str3;
        this.A0B = str4;
        this.A00 = r2;
        this.A08 = metaAILoggingParams;
        this.A02 = enumC4100MBu;
        this.A0F = z5;
        this.A0I = z6;
        this.A09 = enumC4132MDb;
        this.A0H = z7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineEditParams) {
                ImagineEditParams imagineEditParams = (ImagineEditParams) obj;
                if (this.A04 != imagineEditParams.A04 || !csz.areEqual(this.A05, imagineEditParams.A05) || !csz.areEqual(this.A0C, imagineEditParams.A0C) || this.A01 != imagineEditParams.A01 || this.A03 != imagineEditParams.A03 || !csz.areEqual(this.A07, imagineEditParams.A07) || !csz.areEqual(this.A06, imagineEditParams.A06) || this.A0E != imagineEditParams.A0E || this.A0G != imagineEditParams.A0G || this.A0J != imagineEditParams.A0J || this.A0K != imagineEditParams.A0K || !csz.areEqual(this.A0A, imagineEditParams.A0A) || !csz.areEqual(this.A0D, imagineEditParams.A0D) || !this.A0B.equals(imagineEditParams.A0B) || this.A00 != imagineEditParams.A00 || !this.A08.equals(imagineEditParams.A08) || this.A02 != imagineEditParams.A02 || this.A0F != imagineEditParams.A0F || this.A0I != imagineEditParams.A0I || this.A09 != imagineEditParams.A09 || this.A0H != imagineEditParams.A0H) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A0H, (2n6.A03(this.A0I, 2n6.A03(this.A0F, 002.A05(this.A02, 002.A05(this.A08, (002.A06(this.A0B, (((2n6.A03(this.A0K, 2n6.A03(this.A0J, 2n6.A03(this.A0G, 2n6.A03(this.A0E, (((002.A05(this.A03, 002.A05(this.A01, (((18k.A07(this.A04) + 002.A04(this.A05)) * 31) + 18o.A03(this.A0C)) * 31)) + 002.A04(this.A07)) * 31) + 002.A04(this.A06)) * 31)))) + 18o.A03(this.A0A)) * 31) + 18o.A03(this.A0D)) * 31) + 002.A04(this.A00)) * 31)))) + 18l.A04(this.A09)) * 31);
    }

    public String toString() {
        ImagineSource imagineSource = this.A04;
        MediaEditParams mediaEditParams = this.A05;
        String str = this.A0C;
        ImageAspectRatio imageAspectRatio = this.A01;
        ImagineFeature imagineFeature = this.A03;
        PromptParams promptParams = this.A07;
        PopoverParams popoverParams = this.A06;
        boolean z = this.A0E;
        boolean z2 = this.A0G;
        boolean z3 = this.A0J;
        boolean z4 = this.A0K;
        String str2 = this.A0A;
        String str3 = this.A0D;
        String str4 = this.A0B;
        4So r8 = this.A00;
        MetaAILoggingParams metaAILoggingParams = this.A08;
        EnumC4100MBu enumC4100MBu = this.A02;
        boolean z5 = this.A0F;
        boolean z6 = this.A0I;
        EnumC4132MDb enumC4132MDb = this.A09;
        boolean z7 = this.A0H;
        StringBuilder sbA0t = 001.A0t(imagineSource, "ImagineEditParams(source=");
        sbA0t.append(", mediaEditParams=");
        sbA0t.append(mediaEditParams);
        sbA0t.append(", sourceStringOverride=");
        sbA0t.append(str);
        sbA0t.append(", imageAspectRatio=");
        sbA0t.append(imageAspectRatio);
        sbA0t.append(", launchWithFeature=");
        sbA0t.append(imagineFeature);
        sbA0t.append(", promptParams=");
        sbA0t.append(promptParams);
        sbA0t.append(", popoverParams=");
        sbA0t.append(popoverParams);
        sbA0t.append(", isAnimateEnabled=");
        sbA0t.append(z);
        sbA0t.append(", isEmuEditEnabled=");
        sbA0t.append(z2);
        AbstractC1604L6x.A1W(sbA0t, z3, z4);
        sbA0t.append(", appSessionId=");
        sbA0t.append(str2);
        AbstractC1604L6x.A1A(", surfaceSessionId=", str3, str4, sbA0t);
        AbstractC1604L6x.A12(r8, metaAILoggingParams, ", lsThreadType=", sbA0t);
        sbA0t.append(", actionButtonText=");
        sbA0t.append(enumC4100MBu);
        sbA0t.append(", isDarkModeForced=");
        sbA0t.append(z5);
        sbA0t.append(", launchImagineLightBox=");
        sbA0t.append(z6);
        sbA0t.append(", nuxIntentTypeOverride=");
        sbA0t.append(enumC4132MDb);
        return 7Bt.A0w(", keepBottomSheetOpen=", sbA0t, z7);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        this.A04.writeToParcel(parcel, i);
        MediaEditParams mediaEditParams = this.A05;
        if (mediaEditParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaEditParams.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A0C);
        this.A01.writeToParcel(parcel, i);
        this.A03.writeToParcel(parcel, i);
        PromptParams promptParams = this.A07;
        if (promptParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            promptParams.writeToParcel(parcel, i);
        }
        PopoverParams popoverParams = this.A06;
        if (popoverParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            popoverParams.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0B);
        AbstractC1603L6w.A12(parcel, this.A00);
        parcel.writeParcelable(this.A08, i);
        18l.A10(parcel, this.A02);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0I ? 1 : 0);
        AbstractC1603L6w.A12(parcel, this.A09);
        parcel.writeInt(this.A0H ? 1 : 0);
    }
}
