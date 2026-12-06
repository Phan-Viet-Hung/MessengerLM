package com.meta.metaai.imagine.creation.model;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18o;
import X.2n6;
import X.4So;
import X.7Bt;
import X.AbstractC1603L6w;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.EnumC4100MBu;
import X.EnumC4132MDb;
import X.NR7;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.model.PopoverParams;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.shared.model.MetaAILoggingParams;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineCreateParams implements Parcelable, NR7 {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(80);
    public final int A00;
    public final 4So A01;
    public final EntrypointContextParams A02;
    public final MEmuClientInteractionParams A03;
    public final ImageAspectRatio A04;
    public final EnumC4100MBu A05;
    public final ImagineFeature A06;
    public final ImagineSource A07;
    public final MediaEditParams A08;
    public final PopoverParams A09;
    public final PromptParams A0A;
    public final MetaAILoggingParams A0B;
    public final EnumC4132MDb A0C;
    public final CharSequence A0D;
    public final Integer A0E;
    public final Integer A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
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

    public ImagineCreateParams(4So r3, EntrypointContextParams entrypointContextParams, MEmuClientInteractionParams mEmuClientInteractionParams, ImageAspectRatio imageAspectRatio, EnumC4100MBu enumC4100MBu, ImagineFeature imagineFeature, ImagineSource imagineSource, MediaEditParams mediaEditParams, PopoverParams popoverParams, PromptParams promptParams, MetaAILoggingParams metaAILoggingParams, EnumC4132MDb enumC4132MDb, CharSequence charSequence, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
        csz.A0n(imagineSource);
        csz.A0l(enumC4100MBu);
        csz.A0m(imageAspectRatio);
        csz.A0d(imagineFeature);
        csz.A0q(str4, 13);
        csz.A0q(metaAILoggingParams, 19);
        this.A07 = imagineSource;
        this.A0L = str;
        this.A0A = promptParams;
        this.A0U = z;
        this.A0R = z2;
        this.A0X = z3;
        this.A0W = z4;
        this.A0S = z5;
        this.A05 = enumC4100MBu;
        this.A04 = imageAspectRatio;
        this.A06 = imagineFeature;
        this.A0G = str2;
        this.A0M = str3;
        this.A0H = str4;
        this.A0T = z6;
        this.A0K = str5;
        this.A0J = str6;
        this.A0I = str7;
        this.A01 = r3;
        this.A0B = metaAILoggingParams;
        this.A0V = z7;
        this.A0P = z8;
        this.A0Z = z9;
        this.A09 = popoverParams;
        this.A00 = i;
        this.A08 = mediaEditParams;
        this.A0c = z10;
        this.A0d = z11;
        this.A0Y = z12;
        this.A0b = z13;
        this.A0N = str8;
        this.A0F = num;
        this.A0D = charSequence;
        this.A0O = z14;
        this.A0E = num2;
        this.A0Q = z15;
        this.A03 = mEmuClientInteractionParams;
        this.A02 = entrypointContextParams;
        this.A0C = enumC4132MDb;
        this.A0e = z16;
        this.A0a = z17;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "MEmu";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "MEmuCleared";
            default:
                return "Never";
        }
    }

    public static String A01(Integer num) {
        return 1 - num.intValue() != 0 ? "None" : "MEmuPregen";
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineCreateParams) {
                ImagineCreateParams imagineCreateParams = (ImagineCreateParams) obj;
                if (this.A07 != imagineCreateParams.A07 || !csz.areEqual(this.A0L, imagineCreateParams.A0L) || !csz.areEqual(this.A0A, imagineCreateParams.A0A) || this.A0U != imagineCreateParams.A0U || this.A0R != imagineCreateParams.A0R || this.A0X != imagineCreateParams.A0X || this.A0W != imagineCreateParams.A0W || this.A0S != imagineCreateParams.A0S || this.A05 != imagineCreateParams.A05 || this.A04 != imagineCreateParams.A04 || this.A06 != imagineCreateParams.A06 || !csz.areEqual(this.A0G, imagineCreateParams.A0G) || !csz.areEqual(this.A0M, imagineCreateParams.A0M) || !this.A0H.equals(imagineCreateParams.A0H) || this.A0T != imagineCreateParams.A0T || !csz.areEqual(this.A0K, imagineCreateParams.A0K) || !csz.areEqual(this.A0J, imagineCreateParams.A0J) || !csz.areEqual(this.A0I, imagineCreateParams.A0I) || this.A01 != imagineCreateParams.A01 || !this.A0B.equals(imagineCreateParams.A0B) || this.A0V != imagineCreateParams.A0V || this.A0P != imagineCreateParams.A0P || this.A0Z != imagineCreateParams.A0Z || !csz.areEqual(this.A09, imagineCreateParams.A09) || this.A00 != imagineCreateParams.A00 || !csz.areEqual(this.A08, imagineCreateParams.A08) || this.A0c != imagineCreateParams.A0c || this.A0d != imagineCreateParams.A0d || this.A0Y != imagineCreateParams.A0Y || this.A0b != imagineCreateParams.A0b || !csz.areEqual(this.A0N, imagineCreateParams.A0N) || this.A0F != imagineCreateParams.A0F || !csz.areEqual(this.A0D, imagineCreateParams.A0D) || this.A0O != imagineCreateParams.A0O || this.A0E != imagineCreateParams.A0E || this.A0Q != imagineCreateParams.A0Q || !csz.areEqual(this.A03, imagineCreateParams.A03) || !csz.areEqual(this.A02, imagineCreateParams.A02) || this.A0C != imagineCreateParams.A0C || this.A0e != imagineCreateParams.A0e || this.A0a != imagineCreateParams.A0a) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (2n6.A03(this.A0b, 2n6.A03(this.A0Y, 2n6.A03(this.A0d, 2n6.A03(this.A0c, (((((2n6.A03(this.A0Z, 2n6.A03(this.A0P, 2n6.A03(this.A0V, 002.A05(this.A0B, (((((((2n6.A03(this.A0T, 002.A06(this.A0H, (((002.A05(this.A06, 002.A05(this.A04, 002.A05(this.A05, 2n6.A03(this.A0S, 2n6.A03(this.A0W, 2n6.A03(this.A0X, 2n6.A03(this.A0R, 2n6.A03(this.A0U, (((18k.A07(this.A07) + 18o.A03(this.A0L)) * 31) + 002.A04(this.A0A)) * 31)))))))) + 18o.A03(this.A0G)) * 31) + 18o.A03(this.A0M)) * 31)) + 18o.A03(this.A0K)) * 31) + 18o.A03(this.A0J)) * 31) + 18o.A03(this.A0I)) * 31) + 002.A04(this.A01)) * 31)))) + 002.A04(this.A09)) * 31) + this.A00) * 31) + 002.A04(this.A08)) * 31)))) + 18o.A03(this.A0N)) * 31;
        Integer num = this.A0F;
        int iA04 = 2n6.A03(this.A0O, (AbstractC1603L6w.A05(num, A01(num), iA03) + 002.A04(this.A0D)) * 31);
        Integer num2 = this.A0E;
        return 2n6.A02(this.A0a, 2n6.A03(this.A0e, (((((2n6.A03(this.A0Q, AbstractC1603L6w.A05(num2, A00(num2), iA04)) + 002.A04(this.A03)) * 31) + 002.A04(this.A02)) * 31) + 18l.A04(this.A0C)) * 31));
    }

    public String toString() {
        ImagineSource imagineSource = this.A07;
        String str = this.A0L;
        PromptParams promptParams = this.A0A;
        boolean z = this.A0U;
        boolean z2 = this.A0R;
        boolean z3 = this.A0X;
        boolean z4 = this.A0W;
        boolean z5 = this.A0S;
        EnumC4100MBu enumC4100MBu = this.A05;
        ImageAspectRatio imageAspectRatio = this.A04;
        ImagineFeature imagineFeature = this.A06;
        String str2 = this.A0G;
        String str3 = this.A0M;
        String str4 = this.A0H;
        boolean z6 = this.A0T;
        String str5 = this.A0K;
        String str6 = this.A0J;
        String str7 = this.A0I;
        4So r0 = this.A01;
        MetaAILoggingParams metaAILoggingParams = this.A0B;
        boolean z7 = this.A0V;
        boolean z8 = this.A0P;
        boolean z9 = this.A0Z;
        PopoverParams popoverParams = this.A09;
        int i = this.A00;
        MediaEditParams mediaEditParams = this.A08;
        boolean z10 = this.A0c;
        boolean z11 = this.A0d;
        boolean z12 = this.A0Y;
        boolean z13 = this.A0b;
        String str8 = this.A0N;
        Integer num = this.A0F;
        CharSequence charSequence = this.A0D;
        boolean z14 = this.A0O;
        Integer num2 = this.A0E;
        boolean z15 = this.A0Q;
        MEmuClientInteractionParams mEmuClientInteractionParams = this.A03;
        EntrypointContextParams entrypointContextParams = this.A02;
        EnumC4132MDb enumC4132MDb = this.A0C;
        boolean z16 = this.A0e;
        boolean z17 = this.A0a;
        StringBuilder sbA0t = 001.A0t(imagineSource, "ImagineCreateParams(source=");
        sbA0t.append(", sourceStringOverride=");
        sbA0t.append(str);
        sbA0t.append(", promptParams=");
        sbA0t.append(promptParams);
        sbA0t.append(", isEditingEnabled=");
        sbA0t.append(z);
        sbA0t.append(", isAnimateEnabled=");
        sbA0t.append(z2);
        sbA0t.append(", isMEmuEnabled=");
        sbA0t.append(z3);
        sbA0t.append(", isIgPersonalizationEnabled=");
        sbA0t.append(z4);
        sbA0t.append(", isDarkModeForced=");
        sbA0t.append(z5);
        sbA0t.append(", actionButtonText=");
        sbA0t.append(enumC4100MBu);
        sbA0t.append(", imageAspectRatio=");
        sbA0t.append(imageAspectRatio);
        sbA0t.append(", launchWithFeature=");
        sbA0t.append(imagineFeature);
        sbA0t.append(", appSessionId=");
        sbA0t.append(str2);
        AbstractC1604L6x.A1A(", surfaceSessionId=", str3, str4, sbA0t);
        AbstractC1604L6x.A1V(sbA0t, z6);
        sbA0t.append(", igCameraEntryPoint=");
        sbA0t.append(str5);
        sbA0t.append(", igCameraDestination=");
        sbA0t.append(str6);
        sbA0t.append(", entrypointForAppContextLog=");
        sbA0t.append(str7);
        AbstractC1604L6x.A12(r0, metaAILoggingParams, ", lsThreadType=", sbA0t);
        sbA0t.append(", isEmuEditEnabled=");
        sbA0t.append(z7);
        sbA0t.append(", appendResults=");
        sbA0t.append(z8);
        sbA0t.append(", isTapToSelectEnabled=");
        sbA0t.append(z9);
        sbA0t.append(", popoverParams=");
        sbA0t.append(popoverParams);
        sbA0t.append(", numberOfImagesToGenerate=");
        sbA0t.append(i);
        sbA0t.append(", mediaEditParams=");
        sbA0t.append(mediaEditParams);
        AbstractC1604L6x.A1W(sbA0t, z10, z11);
        sbA0t.append(", isMEmuOnlyCreation=");
        sbA0t.append(z12);
        sbA0t.append(", keepBottomSheetOpenOnSuccess=");
        sbA0t.append(z13);
        sbA0t.append(", textInputPlaceholderText=");
        sbA0t.append(str8);
        sbA0t.append(", suggestionToResultPassthrough=");
        sbA0t.append(A01(num));
        sbA0t.append(", headerSubtitleText=");
        sbA0t.append((Object) charSequence);
        sbA0t.append(", allowBackNavWhenResultsIsInitialScreen=");
        sbA0t.append(z14);
        sbA0t.append(", promptSummarizationStrategy=");
        sbA0t.append(A00(num2));
        sbA0t.append(", forceLaunchMEmuOnboarding=");
        sbA0t.append(z15);
        sbA0t.append(", memuClientInteractionParams=");
        sbA0t.append(mEmuClientInteractionParams);
        sbA0t.append(", entrypointContextParams=");
        sbA0t.append(entrypointContextParams);
        sbA0t.append(", nuxIntentTypeOverride=");
        sbA0t.append(enumC4132MDb);
        sbA0t.append(", shouldSkipNux=");
        sbA0t.append(z16);
        return 7Bt.A0w(", isV2VEnabled=", sbA0t, z17);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeParcelable(this.A07, i);
        parcel.writeString(this.A0L);
        parcel.writeParcelable(this.A0A, i);
        parcel.writeInt(this.A0U ? 1 : 0);
        parcel.writeInt(this.A0R ? 1 : 0);
        parcel.writeInt(this.A0X ? 1 : 0);
        parcel.writeInt(this.A0W ? 1 : 0);
        parcel.writeInt(this.A0S ? 1 : 0);
        18l.A10(parcel, this.A05);
        parcel.writeParcelable(this.A04, i);
        parcel.writeParcelable(this.A06, i);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A0M);
        parcel.writeString(this.A0H);
        parcel.writeInt(this.A0T ? 1 : 0);
        parcel.writeString(this.A0K);
        parcel.writeString(this.A0J);
        parcel.writeString(this.A0I);
        AbstractC1603L6w.A12(parcel, this.A01);
        parcel.writeParcelable(this.A0B, i);
        parcel.writeInt(this.A0V ? 1 : 0);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0Z ? 1 : 0);
        parcel.writeParcelable(this.A09, i);
        parcel.writeInt(this.A00);
        parcel.writeParcelable(this.A08, i);
        parcel.writeInt(this.A0c ? 1 : 0);
        parcel.writeInt(this.A0d ? 1 : 0);
        parcel.writeInt(this.A0Y ? 1 : 0);
        parcel.writeInt(this.A0b ? 1 : 0);
        parcel.writeString(this.A0N);
        parcel.writeString(A01(this.A0F));
        TextUtils.writeToParcel(this.A0D, parcel, i);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeString(A00(this.A0E));
        parcel.writeInt(this.A0Q ? 1 : 0);
        MEmuClientInteractionParams mEmuClientInteractionParams = this.A03;
        if (mEmuClientInteractionParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mEmuClientInteractionParams.writeToParcel(parcel, i);
        }
        EntrypointContextParams entrypointContextParams = this.A02;
        if (entrypointContextParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            entrypointContextParams.writeToParcel(parcel, i);
        }
        AbstractC1603L6w.A12(parcel, this.A0C);
        parcel.writeInt(this.A0e ? 1 : 0);
        parcel.writeInt(this.A0a ? 1 : 0);
    }
}
