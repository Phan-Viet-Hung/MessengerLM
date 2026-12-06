package com.meta.metaai.imagine.creation.model;

import X.001;
import X.002;
import X.18k;
import X.18o;
import X.2n6;
import X.4HW;
import X.4HX;
import X.4So;
import X.7Bt;
import X.AbstractC1603L6w;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.EnumC4081MBb;
import X.EnumC4100MBu;
import X.NR7;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineCanvasParams implements Parcelable, NR7 {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(79);
    public final float A00;
    public final int A01;
    public final 4So A02;
    public final ImageAspectRatio A03;
    public final ImageAspectRatio A04;
    public final EnumC4100MBu A05;
    public final ImagineSource A06;
    public final EnumC4081MBb A07;
    public final MetaAILoggingParams A08;
    public final Integer A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final String A0P;
    public final List A0Q;
    public final List A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final boolean A0X;
    public final boolean A0Y;
    public final boolean A0Z;
    public final boolean A0a;
    public final boolean A0b;
    public final boolean A0c;
    public final boolean A0d;
    public final boolean A0e;
    public final boolean A0f;
    public final boolean A0g;
    public final boolean A0h;

    public ImagineCanvasParams(4So r3, ImageAspectRatio imageAspectRatio, ImageAspectRatio imageAspectRatio2, EnumC4100MBu enumC4100MBu, ImagineSource imagineSource, EnumC4081MBb enumC4081MBb, MetaAILoggingParams metaAILoggingParams, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, List list, List list2, float f, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        4HX.A1O(imagineSource, str2, str3);
        csz.A0j(metaAILoggingParams);
        csz.A0q(imageAspectRatio, 17);
        csz.A0q(imageAspectRatio2, 18);
        csz.A0q(list2, 38);
        this.A06 = imagineSource;
        this.A0M = str;
        this.A0B = str2;
        this.A0N = str3;
        this.A0A = str4;
        this.A02 = r3;
        this.A08 = metaAILoggingParams;
        this.A0X = z;
        this.A0W = z2;
        this.A0O = str5;
        this.A0H = str6;
        this.A07 = enumC4081MBb;
        this.A0c = z3;
        this.A0Q = list;
        this.A0U = z4;
        this.A09 = num;
        this.A0D = str7;
        this.A04 = imageAspectRatio;
        this.A03 = imageAspectRatio2;
        this.A05 = enumC4100MBu;
        this.A0d = z5;
        this.A0e = z6;
        this.A0S = z7;
        this.A0Z = z8;
        this.A0a = z9;
        this.A0T = z10;
        this.A0E = str8;
        this.A0b = z11;
        this.A0F = str9;
        this.A0f = z12;
        this.A0g = z13;
        this.A00 = f;
        this.A0G = str10;
        this.A0Y = z14;
        this.A0K = str11;
        this.A0J = str12;
        this.A0L = str13;
        this.A0I = str14;
        this.A0R = list2;
        this.A0h = z15;
        this.A01 = i;
        this.A0P = str15;
        this.A0C = str16;
        this.A0V = z16;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineCanvasParams) {
                ImagineCanvasParams imagineCanvasParams = (ImagineCanvasParams) obj;
                if (this.A06 != imagineCanvasParams.A06 || !csz.areEqual(this.A0M, imagineCanvasParams.A0M) || !this.A0B.equals(imagineCanvasParams.A0B) || !this.A0N.equals(imagineCanvasParams.A0N) || !csz.areEqual(this.A0A, imagineCanvasParams.A0A) || this.A02 != imagineCanvasParams.A02 || !this.A08.equals(imagineCanvasParams.A08) || this.A0X != imagineCanvasParams.A0X || this.A0W != imagineCanvasParams.A0W || !csz.areEqual(this.A0O, imagineCanvasParams.A0O) || !csz.areEqual(this.A0H, imagineCanvasParams.A0H) || this.A07 != imagineCanvasParams.A07 || this.A0c != imagineCanvasParams.A0c || !csz.areEqual(this.A0Q, imagineCanvasParams.A0Q) || this.A0U != imagineCanvasParams.A0U || this.A09 != imagineCanvasParams.A09 || !csz.areEqual(this.A0D, imagineCanvasParams.A0D) || this.A04 != imagineCanvasParams.A04 || this.A03 != imagineCanvasParams.A03 || this.A05 != imagineCanvasParams.A05 || this.A0d != imagineCanvasParams.A0d || this.A0e != imagineCanvasParams.A0e || this.A0S != imagineCanvasParams.A0S || this.A0Z != imagineCanvasParams.A0Z || this.A0a != imagineCanvasParams.A0a || this.A0T != imagineCanvasParams.A0T || !csz.areEqual(this.A0E, imagineCanvasParams.A0E) || this.A0b != imagineCanvasParams.A0b || !csz.areEqual(this.A0F, imagineCanvasParams.A0F) || this.A0f != imagineCanvasParams.A0f || this.A0g != imagineCanvasParams.A0g || Float.compare(this.A00, imagineCanvasParams.A00) != 0 || !csz.areEqual(this.A0G, imagineCanvasParams.A0G) || this.A0Y != imagineCanvasParams.A0Y || !csz.areEqual(this.A0K, imagineCanvasParams.A0K) || !csz.areEqual(this.A0J, imagineCanvasParams.A0J) || !csz.areEqual(this.A0L, imagineCanvasParams.A0L) || !csz.areEqual(this.A0I, imagineCanvasParams.A0I) || !this.A0R.equals(imagineCanvasParams.A0R) || this.A0h != imagineCanvasParams.A0h || this.A01 != imagineCanvasParams.A01 || !csz.areEqual(this.A0P, imagineCanvasParams.A0P) || !csz.areEqual(this.A0C, imagineCanvasParams.A0C) || this.A0V != imagineCanvasParams.A0V) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = 2n6.A03(this.A0U, (2n6.A03(this.A0c, (((((2n6.A03(this.A0W, 2n6.A03(this.A0X, 002.A05(this.A08, (((002.A06(this.A0N, 002.A06(this.A0B, (18k.A07(this.A06) + 18o.A03(this.A0M)) * 31)) + 18o.A03(this.A0A)) * 31) + 002.A04(this.A02)) * 31))) + 18o.A03(this.A0O)) * 31) + 18o.A03(this.A0H)) * 31) + 002.A04(this.A07)) * 31) + 002.A04(this.A0Q)) * 31);
        Integer num = this.A09;
        return 2n6.A02(this.A0V, (((((2n6.A03(this.A0h, 002.A05(this.A0R, (((((((2n6.A03(this.A0Y, (18o.A01(2n6.A03(this.A0g, 2n6.A03(this.A0f, (2n6.A03(this.A0b, (2n6.A03(this.A0T, 2n6.A03(this.A0a, 2n6.A03(this.A0Z, 2n6.A03(this.A0S, 2n6.A03(this.A0e, 2n6.A03(this.A0d, (002.A05(this.A03, 002.A05(this.A04, (((iA03 + (num == null ? 0 : (-1209050217) + num.intValue())) * 31) + 18o.A03(this.A0D)) * 31)) + 002.A04(this.A05)) * 31)))))) + 18o.A03(this.A0E)) * 31) + 18o.A03(this.A0F)) * 31)), this.A00) + 18o.A03(this.A0G)) * 31) + 18o.A03(this.A0K)) * 31) + 18o.A03(this.A0J)) * 31) + 18o.A03(this.A0L)) * 31) + 18o.A03(this.A0I)) * 31)) + this.A01) * 31) + 18o.A03(this.A0P)) * 31) + 4HW.A07(this.A0C)) * 31);
    }

    public String toString() {
        ImagineSource imagineSource = this.A06;
        String str = this.A0M;
        String str2 = this.A0B;
        String str3 = this.A0N;
        String str4 = this.A0A;
        4So r0 = this.A02;
        MetaAILoggingParams metaAILoggingParams = this.A08;
        boolean z = this.A0X;
        boolean z2 = this.A0W;
        String str5 = this.A0O;
        String str6 = this.A0H;
        EnumC4081MBb enumC4081MBb = this.A07;
        boolean z3 = this.A0c;
        List list = this.A0Q;
        boolean z4 = this.A0U;
        Integer num = this.A09;
        String str7 = this.A0D;
        ImageAspectRatio imageAspectRatio = this.A04;
        ImageAspectRatio imageAspectRatio2 = this.A03;
        EnumC4100MBu enumC4100MBu = this.A05;
        boolean z5 = this.A0d;
        boolean z6 = this.A0e;
        boolean z7 = this.A0S;
        boolean z8 = this.A0Z;
        boolean z9 = this.A0a;
        boolean z10 = this.A0T;
        String str8 = this.A0E;
        boolean z11 = this.A0b;
        String str9 = this.A0F;
        boolean z12 = this.A0f;
        boolean z13 = this.A0g;
        float f = this.A00;
        String str10 = this.A0G;
        boolean z14 = this.A0Y;
        String str11 = this.A0K;
        String str12 = this.A0J;
        String str13 = this.A0L;
        String str14 = this.A0I;
        List list2 = this.A0R;
        boolean z15 = this.A0h;
        int i = this.A01;
        String str15 = this.A0P;
        String str16 = this.A0C;
        boolean z16 = this.A0V;
        StringBuilder sbA0t = 001.A0t(imagineSource, "ImagineCanvasParams(source=");
        AbstractC1604L6x.A1A(", sourceStringOverride=", str, str2, sbA0t);
        AbstractC1604L6x.A1E(str3, str4, sbA0t);
        AbstractC1604L6x.A12(r0, metaAILoggingParams, ", lsThreadType=", sbA0t);
        sbA0t.append(", isMEmuOnboardingEnabled=");
        sbA0t.append(z);
        AbstractC1604L6x.A1V(sbA0t, z2);
        AbstractC1604L6x.A13(", threadId=", str5, str6, sbA0t);
        sbA0t.append(", memuProfileStatus=");
        sbA0t.append(enumC4081MBb);
        sbA0t.append(", launchWithinContainer=");
        sbA0t.append(z3);
        sbA0t.append(", existingMedia=");
        sbA0t.append(list);
        sbA0t.append(", isAnimateEnabled=");
        sbA0t.append(z4);
        sbA0t.append(", mediaType=");
        sbA0t.append(num != null ? "USER_SELECTED_LOCAL_IMAGE" : "null");
        sbA0t.append(", mediaUrl=");
        sbA0t.append(str7);
        sbA0t.append(", imageAspectRatio=");
        sbA0t.append(imageAspectRatio);
        sbA0t.append(", icebreakerAspectRatio=");
        sbA0t.append(imageAspectRatio2);
        sbA0t.append(", actionButtonText=");
        sbA0t.append(enumC4100MBu);
        AbstractC1604L6x.A1W(sbA0t, z5, z6);
        sbA0t.append(", forceAnimateMode=");
        sbA0t.append(z7);
        sbA0t.append(", isTapToSelectEnabled=");
        sbA0t.append(z8);
        sbA0t.append(", isV2VEnabled=");
        sbA0t.append(z9);
        sbA0t.append(", forceMEmuMode=");
        sbA0t.append(z10);
        sbA0t.append(", navChain=");
        sbA0t.append(str8);
        sbA0t.append(", keepBottomSheetOpenOnSuccess=");
        sbA0t.append(z11);
        sbA0t.append(", placeholderText=");
        sbA0t.append(str9);
        sbA0t.append(", shouldHideMEmuOptions=");
        sbA0t.append(z12);
        sbA0t.append(", skipNux=");
        sbA0t.append(z13);
        sbA0t.append(", bottomSheetHeightFraction=");
        sbA0t.append(f);
        sbA0t.append(", postId=");
        sbA0t.append(str10);
        AbstractC1604L6x.A1H(str11, str12, sbA0t, z14);
        sbA0t.append(", socialAICreationSubEntrypoint=");
        sbA0t.append(str13);
        sbA0t.append(", pttAudioFilePath=");
        sbA0t.append(str14);
        sbA0t.append(", spotlightPrompts=");
        sbA0t.append(list2);
        sbA0t.append(", wa3pModelEnabled=");
        sbA0t.append(z15);
        sbA0t.append(", numberOfImagesToGenerate=");
        sbA0t.append(i);
        sbA0t.append(", trigger=");
        sbA0t.append(str15);
        sbA0t.append(", intentsVersionOverride=");
        sbA0t.append(str16);
        return 7Bt.A0w(", isCanonicalChatPromotionAllowed=", sbA0t, z16);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeParcelable(this.A06, i);
        parcel.writeString(this.A0M);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0N);
        parcel.writeString(this.A0A);
        AbstractC1603L6w.A12(parcel, this.A02);
        parcel.writeParcelable(this.A08, i);
        parcel.writeInt(this.A0X ? 1 : 0);
        parcel.writeInt(this.A0W ? 1 : 0);
        parcel.writeString(this.A0O);
        parcel.writeString(this.A0H);
        AbstractC1603L6w.A12(parcel, this.A07);
        parcel.writeInt(this.A0c ? 1 : 0);
        List list = this.A0Q;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            Iterator itA11 = 7Bt.A11(parcel, list);
            while (itA11.hasNext()) {
                ((ImagineCanvasImage) itA11.next()).writeToParcel(parcel, i);
            }
        }
        parcel.writeInt(this.A0U ? 1 : 0);
        if (this.A09 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString("USER_SELECTED_LOCAL_IMAGE");
        }
        parcel.writeString(this.A0D);
        parcel.writeParcelable(this.A04, i);
        parcel.writeParcelable(this.A03, i);
        AbstractC1603L6w.A12(parcel, this.A05);
        parcel.writeInt(this.A0d ? 1 : 0);
        parcel.writeInt(this.A0e ? 1 : 0);
        parcel.writeInt(this.A0S ? 1 : 0);
        parcel.writeInt(this.A0Z ? 1 : 0);
        parcel.writeInt(this.A0a ? 1 : 0);
        parcel.writeInt(this.A0T ? 1 : 0);
        parcel.writeString(this.A0E);
        parcel.writeInt(this.A0b ? 1 : 0);
        parcel.writeString(this.A0F);
        parcel.writeInt(this.A0f ? 1 : 0);
        parcel.writeInt(this.A0g ? 1 : 0);
        parcel.writeFloat(this.A00);
        parcel.writeString(this.A0G);
        parcel.writeInt(this.A0Y ? 1 : 0);
        parcel.writeString(this.A0K);
        parcel.writeString(this.A0J);
        parcel.writeString(this.A0L);
        parcel.writeString(this.A0I);
        parcel.writeStringList(this.A0R);
        parcel.writeInt(this.A0h ? 1 : 0);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A0P);
        parcel.writeString(this.A0C);
        parcel.writeInt(this.A0V ? 1 : 0);
    }
}
