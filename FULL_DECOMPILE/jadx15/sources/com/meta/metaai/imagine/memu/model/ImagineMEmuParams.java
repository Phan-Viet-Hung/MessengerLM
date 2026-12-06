package com.meta.metaai.imagine.memu.model;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18o;
import X.2n6;
import X.4HX;
import X.7Bt;
import X.AbstractC1603L6w;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.EnumC4242MHr;
import X.EnumC4245MHu;
import X.MB2;
import X.NR7;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.model.ImagineSource;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineMEmuParams implements Parcelable, NR7 {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(87);
    public final EnumC4242MHr A00;
    public final EnumC4245MHu A01;
    public final MB2 A02;
    public final ImagineSource A03;
    public final Integer A04;
    public final Integer A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final List A0C;
    public final Map A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;

    public ImagineMEmuParams(EnumC4242MHr enumC4242MHr, EnumC4245MHu enumC4245MHu, MB2 mb2, ImagineSource imagineSource, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, List list, Map map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12) {
        csz.A0n(enumC4242MHr);
        csz.A0f(str2);
        csz.A0q(list, 14);
        csz.A0q(mb2, 19);
        this.A00 = enumC4242MHr;
        this.A07 = str;
        this.A09 = str2;
        this.A06 = str3;
        this.A05 = num;
        this.A0G = z;
        this.A0D = map;
        this.A0A = str4;
        this.A0B = str5;
        this.A0K = z2;
        this.A0P = z3;
        this.A0F = z4;
        this.A01 = enumC4245MHu;
        this.A08 = str6;
        this.A0C = list;
        this.A03 = imagineSource;
        this.A0H = z5;
        this.A0O = z6;
        this.A0N = z7;
        this.A02 = mb2;
        this.A04 = num2;
        this.A0J = z8;
        this.A0L = z9;
        this.A0M = z10;
        this.A0I = z11;
        this.A0E = z12;
    }

    public static String A00(Integer num) {
        return 1 - num.intValue() != 0 ? "DEFAULT" : "IG_LIKENESS_REDESIGN";
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "NONE";
            case TonePalette.NEUTRAL /* 1 */:
                return "CAPTURE_CONSENT";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "LIVE_CAPTURE";
            case 3:
                return "EXTENDED_CAPTURE";
            case 4:
                return "SWAP_ME_CONSENT";
            default:
                return "VOICE_CLONING";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineMEmuParams) {
                ImagineMEmuParams imagineMEmuParams = (ImagineMEmuParams) obj;
                if (this.A00 != imagineMEmuParams.A00 || !csz.areEqual(this.A07, imagineMEmuParams.A07) || !this.A09.equals(imagineMEmuParams.A09) || !csz.areEqual(this.A06, imagineMEmuParams.A06) || this.A05 != imagineMEmuParams.A05 || this.A0G != imagineMEmuParams.A0G || !csz.areEqual(this.A0D, imagineMEmuParams.A0D) || !csz.areEqual(this.A0A, imagineMEmuParams.A0A) || !csz.areEqual(this.A0B, imagineMEmuParams.A0B) || this.A0K != imagineMEmuParams.A0K || this.A0P != imagineMEmuParams.A0P || this.A0F != imagineMEmuParams.A0F || this.A01 != imagineMEmuParams.A01 || !csz.areEqual(this.A08, imagineMEmuParams.A08) || !this.A0C.equals(imagineMEmuParams.A0C) || this.A03 != imagineMEmuParams.A03 || this.A0H != imagineMEmuParams.A0H || this.A0O != imagineMEmuParams.A0O || this.A0N != imagineMEmuParams.A0N || this.A02 != imagineMEmuParams.A02 || this.A04 != imagineMEmuParams.A04 || this.A0J != imagineMEmuParams.A0J || this.A0L != imagineMEmuParams.A0L || this.A0M != imagineMEmuParams.A0M || this.A0I != imagineMEmuParams.A0I || this.A0E != imagineMEmuParams.A0E) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = (002.A06(this.A09, (18k.A07(this.A00) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A06)) * 31;
        Integer num = this.A05;
        int iA05 = 002.A05(this.A02, 2n6.A03(this.A0N, 2n6.A03(this.A0O, 2n6.A03(this.A0H, (002.A05(this.A0C, (((2n6.A03(this.A0F, 2n6.A03(this.A0P, 2n6.A03(this.A0K, (((((2n6.A03(this.A0G, AbstractC1603L6w.A05(num, A01(num), iA06)) + 002.A04(this.A0D)) * 31) + 18o.A03(this.A0A)) * 31) + 18o.A03(this.A0B)) * 31))) + 002.A04(this.A01)) * 31) + 18o.A03(this.A08)) * 31) + 18l.A04(this.A03)) * 31))));
        Integer num2 = this.A04;
        return 2n6.A02(this.A0E, 2n6.A03(this.A0I, 2n6.A03(this.A0M, 2n6.A03(this.A0L, 2n6.A03(this.A0J, AbstractC1603L6w.A05(num2, A00(num2), iA05))))));
    }

    public String toString() {
        EnumC4242MHr enumC4242MHr = this.A00;
        String str = this.A07;
        String str2 = this.A09;
        String str3 = this.A06;
        Integer num = this.A05;
        boolean z = this.A0G;
        Map map = this.A0D;
        String str4 = this.A0A;
        String str5 = this.A0B;
        boolean z2 = this.A0K;
        boolean z3 = this.A0P;
        boolean z4 = this.A0F;
        EnumC4245MHu enumC4245MHu = this.A01;
        String str6 = this.A08;
        List list = this.A0C;
        ImagineSource imagineSource = this.A03;
        boolean z5 = this.A0H;
        boolean z6 = this.A0O;
        boolean z7 = this.A0N;
        MB2 mb2 = this.A02;
        Integer num2 = this.A04;
        boolean z8 = this.A0J;
        boolean z9 = this.A0L;
        boolean z10 = this.A0M;
        boolean z11 = this.A0I;
        boolean z12 = this.A0E;
        StringBuilder sbA0t = 001.A0t(enumC4242MHr, "ImagineMEmuParams(entryPoint=");
        sbA0t.append(", entryPointStringOverride=");
        sbA0t.append(str);
        AbstractC1604L6x.A1A(", surfaceSessionId=", str2, str3, sbA0t);
        sbA0t.append(", skipToScreen=");
        sbA0t.append(A01(num));
        sbA0t.append(", forceDarkMode=");
        sbA0t.append(z);
        sbA0t.append(", appContextData=");
        sbA0t.append(map);
        sbA0t.append(", threadType=");
        sbA0t.append(str4);
        sbA0t.append(", triggerMessageId=");
        sbA0t.append(str5);
        sbA0t.append(", isUploadingAdditionalPhotos=");
        sbA0t.append(z2);
        sbA0t.append(", skipAddMeOnboardingScreens=");
        sbA0t.append(z3);
        sbA0t.append(", closeBottomSheetOnFailure=");
        sbA0t.append(z4);
        sbA0t.append(", metaAIIntentsPlatformSurface=");
        sbA0t.append(enumC4245MHu);
        sbA0t.append(", metaAIIntentsPlatformSurfaceStringOverride=");
        sbA0t.append(str6);
        sbA0t.append(", inputPrompts=");
        sbA0t.append(list);
        sbA0t.append(", imagineSource=");
        sbA0t.append(imagineSource);
        sbA0t.append(", isLaunchedFromAnotherFeature=");
        sbA0t.append(z5);
        sbA0t.append(", shouldShowMetaAiHeaderText=");
        sbA0t.append(z6);
        sbA0t.append(", shouldShowMetaAiDonut=");
        sbA0t.append(z7);
        sbA0t.append(", preferredFeatureOnboardingMode=");
        sbA0t.append(mb2);
        sbA0t.append(", memuUiFlowType=");
        sbA0t.append(A00(num2));
        sbA0t.append(", isSwipePermissionsEnabledForFeature=");
        sbA0t.append(z8);
        sbA0t.append(", isVoiceCloningEnabledForFeature=");
        sbA0t.append(z9);
        sbA0t.append(", navigateToPendingRequestsOnCompletion=");
        sbA0t.append(z10);
        sbA0t.append(", isSelfieRetakeOnly=");
        sbA0t.append(z11);
        return 7Bt.A0w(", allowProfilePicOnboarding=", sbA0t, z12);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        18l.A10(parcel, this.A00);
        parcel.writeString(this.A07);
        parcel.writeString(this.A09);
        parcel.writeString(this.A06);
        parcel.writeString(A01(this.A05));
        parcel.writeInt(this.A0G ? 1 : 0);
        Map map = this.A0D;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            Iterator itA17 = 001.A17(map);
            while (itA17.hasNext()) {
                4HX.A18(parcel, itA17);
            }
        }
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0B);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0F ? 1 : 0);
        AbstractC1603L6w.A12(parcel, this.A01);
        parcel.writeString(this.A08);
        parcel.writeStringList(this.A0C);
        parcel.writeParcelable(this.A03, i);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeInt(this.A0N ? 1 : 0);
        18l.A10(parcel, this.A02);
        parcel.writeString(A00(this.A04));
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
    }
}
