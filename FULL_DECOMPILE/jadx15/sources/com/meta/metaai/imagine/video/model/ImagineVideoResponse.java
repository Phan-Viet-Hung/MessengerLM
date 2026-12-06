package com.meta.metaai.imagine.video.model;

import X.001;
import X.002;
import X.18k;
import X.18n;
import X.18o;
import X.2n6;
import X.4HW;
import X.4HX;
import X.AbstractC1600L6t;
import X.AbstractC1604L6x;
import X.C5408Mns;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import app.hushmessenger.extension.TonePalette;
import com.facebook.wearable.companion.silverstone.gallery.aieditor.common.GenAIWearableMediaInfo;
import java.util.List;
import kotlin.Deprecated;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public interface ImagineVideoResponse extends Parcelable {

    @Deprecated(message = "Please ask before using this for any new use cases.")
    public final class OptimisticGenerate implements ImagineVideoResponse {
        public static final Parcelable.Creator CREATOR = C5408Mns.A00(20);
        public int A00;
        public int A01;
        public GenAIWearableMediaInfo A02;
        public Integer A03;
        public Integer A04;
        public Integer A05;
        public String A06;
        public String A07;
        public String A08;
        public String A09;
        public String A0A;
        public String A0B;
        public String A0C;
        public String A0D;
        public String A0E;
        public String A0F;
        public String A0G;
        public String A0H;
        public String A0I;
        public String A0J;
        public List A0K;
        public List A0L;
        public boolean A0M;
        public boolean A0N;
        public boolean A0O;

        public static String A00(Integer num) {
            switch (num.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    return "I2V_NO_AUDIO";
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    return "I2V_WITH_AUDIO";
                case 3:
                    return "REMOVE_AUDIO";
                case 4:
                    return "ADD_AUDIO";
                case 5:
                    return "REPLACE_AUDIO";
                case 6:
                    return "EXTEND_VIDEO";
                case 7:
                    return "I2V_WITH_VOICE_OVER";
                case 8:
                    return "I2V_WITH_LIP_SYNC";
                case 9:
                    return "ADD_VOICE_OVER";
                case 10:
                    return "ADD_LIP_SYNC";
                case 11:
                    return "ADD_TEXT_OVERLAY";
                case 12:
                    return "HIGHLIGHT";
                default:
                    return "V2V";
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof OptimisticGenerate) {
                    OptimisticGenerate optimisticGenerate = (OptimisticGenerate) obj;
                    if (this.A05 != optimisticGenerate.A05 || !csz.areEqual(this.A0A, optimisticGenerate.A0A) || !csz.areEqual(this.A07, optimisticGenerate.A07) || !csz.areEqual(this.A0B, optimisticGenerate.A0B) || this.A0N != optimisticGenerate.A0N || !csz.areEqual(this.A0E, optimisticGenerate.A0E) || !csz.areEqual(this.A0K, optimisticGenerate.A0K) || !csz.areEqual(this.A0F, optimisticGenerate.A0F) || !csz.areEqual(this.A06, optimisticGenerate.A06) || !csz.areEqual(this.A0H, optimisticGenerate.A0H) || this.A0M != optimisticGenerate.A0M || !csz.areEqual(this.A0C, optimisticGenerate.A0C) || !csz.areEqual(this.A0D, optimisticGenerate.A0D) || this.A01 != optimisticGenerate.A01 || this.A00 != optimisticGenerate.A00 || !csz.areEqual(this.A0G, optimisticGenerate.A0G) || !csz.areEqual(this.A04, optimisticGenerate.A04) || !csz.areEqual(this.A03, optimisticGenerate.A03) || !csz.areEqual(this.A0I, optimisticGenerate.A0I) || !csz.areEqual(this.A0L, optimisticGenerate.A0L) || !csz.areEqual(this.A08, optimisticGenerate.A08) || !csz.areEqual(this.A0J, optimisticGenerate.A0J) || this.A0O != optimisticGenerate.A0O || !csz.areEqual(this.A02, optimisticGenerate.A02) || !csz.areEqual(this.A09, optimisticGenerate.A09)) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            Integer num = this.A05;
            return ((2n6.A03(this.A0O, (((((((((((((((((((002.A06(this.A0C, 2n6.A03(this.A0M, (002.A06(this.A06, 002.A06(this.A0F, 002.A05(this.A0K, (2n6.A03(this.A0N, 002.A06(this.A0B, (002.A06(this.A0A, 4HX.A06(num, A00(num)) * 31) + 18o.A03(this.A07)) * 31)) + 18o.A03(this.A0E)) * 31))) + 18o.A03(this.A0H)) * 31)) + 18o.A03(this.A0D)) * 31) + this.A01) * 31) + this.A00) * 31) + 18o.A03(this.A0G)) * 31) + 002.A04(this.A04)) * 31) + 002.A04(this.A03)) * 31) + 18o.A03(this.A0I)) * 31) + 002.A04(this.A0L)) * 31) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A0J)) * 31) + 002.A04(this.A02)) * 31) + 4HW.A07(this.A09);
        }

        public String toString() {
            Integer num = this.A05;
            String str = this.A0A;
            String str2 = this.A07;
            String str3 = this.A0B;
            boolean z = this.A0N;
            String str4 = this.A0E;
            List list = this.A0K;
            String str5 = this.A0F;
            String str6 = this.A06;
            String str7 = this.A0H;
            boolean z2 = this.A0M;
            String str8 = this.A0C;
            String str9 = this.A0D;
            int i = this.A01;
            int i2 = this.A00;
            String str10 = this.A0G;
            Integer num2 = this.A04;
            Integer num3 = this.A03;
            String str11 = this.A0I;
            List list2 = this.A0L;
            String str12 = this.A08;
            String str13 = this.A0J;
            boolean z3 = this.A0O;
            GenAIWearableMediaInfo genAIWearableMediaInfo = this.A02;
            String str14 = this.A09;
            StringBuilder sbA0v = 001.A0v("OptimisticGenerate(videoGenerationRequestType=");
            sbA0v.append(num != null ? A00(num) : "null");
            sbA0v.append(", externalConversationId=");
            sbA0v.append(str);
            sbA0v.append(", conversationId=");
            sbA0v.append(str2);
            sbA0v.append(", inputMediaUri=");
            sbA0v.append(str3);
            sbA0v.append(", isInputMediaVideo=");
            sbA0v.append(z);
            AbstractC1604L6x.A1N(sbA0v, str4);
            sbA0v.append(", promptPieceIds=");
            sbA0v.append(list);
            sbA0v.append(", sourceMediaId=");
            sbA0v.append(str5);
            sbA0v.append(", clientMutationId=");
            sbA0v.append(str6);
            sbA0v.append(", sourceRemixPostId=");
            sbA0v.append(str7);
            sbA0v.append(", isAudioPassthrough=");
            sbA0v.append(z2);
            sbA0v.append(", optimisticPresetText=");
            sbA0v.append(str8);
            sbA0v.append(", overlayAudioId=");
            sbA0v.append(str9);
            sbA0v.append(", audioTrimStartMillis=");
            sbA0v.append(i);
            sbA0v.append(", audioTrimEndMillis=");
            sbA0v.append(i2);
            sbA0v.append(", sourceOverlayAudioId=");
            sbA0v.append(str10);
            sbA0v.append(", sourceAudioTrimStartMillis=");
            sbA0v.append(num2);
            sbA0v.append(", sourceAudioTrimEndMillis=");
            sbA0v.append(num3);
            sbA0v.append(", textOverlayHandle=");
            sbA0v.append(str11);
            sbA0v.append(", textOverlayIntegrityItems=");
            sbA0v.append(list2);
            sbA0v.append(", conversationStarterId=");
            sbA0v.append(str12);
            sbA0v.append(", threadSessionId=");
            sbA0v.append(str13);
            sbA0v.append(", isSeamlessLoop=");
            sbA0v.append(z3);
            sbA0v.append(", wearableMediaInfo=");
            sbA0v.append(genAIWearableMediaInfo);
            return 4HX.A0l(", effectName=", str14, sbA0v);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            csz.A0q(parcel, 0);
            parcel.writeString(A00(this.A05));
            parcel.writeString(this.A0A);
            parcel.writeString(this.A07);
            parcel.writeString(this.A0B);
            parcel.writeInt(this.A0N ? 1 : 0);
            parcel.writeString(this.A0E);
            parcel.writeStringList(this.A0K);
            parcel.writeString(this.A0F);
            parcel.writeString(this.A06);
            parcel.writeString(this.A0H);
            parcel.writeInt(this.A0M ? 1 : 0);
            parcel.writeString(this.A0C);
            parcel.writeString(this.A0D);
            parcel.writeInt(this.A01);
            parcel.writeInt(this.A00);
            parcel.writeString(this.A0G);
            18n.A0o(parcel, this.A04);
            18n.A0o(parcel, this.A03);
            parcel.writeString(this.A0I);
            parcel.writeStringList(this.A0L);
            parcel.writeString(this.A08);
            parcel.writeString(this.A0J);
            parcel.writeInt(this.A0O ? 1 : 0);
            parcel.writeParcelable(this.A02, i);
            parcel.writeString(this.A09);
        }
    }

    public final class SelectPromptPieceResult implements ImagineVideoResponse {
        public static final Parcelable.Creator CREATOR = C5408Mns.A00(21);
        public String A00;
        public String A01;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof SelectPromptPieceResult) {
                    SelectPromptPieceResult selectPromptPieceResult = (SelectPromptPieceResult) obj;
                    if (!csz.areEqual(this.A01, selectPromptPieceResult.A01) || !csz.areEqual(this.A00, selectPromptPieceResult.A00)) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 4HW.A08(this.A00, 18k.A0A(this.A01));
        }

        public String toString() {
            return AbstractC1600L6t.A12("SelectPromptPieceResult(promptPieceId=", this.A01, ", promptPieceDisplayName=", this.A00);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            csz.A0n(parcel);
            parcel.writeString(this.A01);
            parcel.writeString(this.A00);
        }
    }

    public final class StartingAsset implements ImagineVideoResponse {
        public static final Parcelable.Creator CREATOR = C5408Mns.A00(22);
        public ImagineVideoParams.StartingAsset A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof StartingAsset) && csz.areEqual(this.A00, ((StartingAsset) obj).A00));
        }

        public int hashCode() {
            return this.A00.hashCode();
        }

        public String toString() {
            return 18n.A0V("StartingAsset(asset=", this.A00);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            csz.A0n(parcel);
            parcel.writeParcelable(this.A00, i);
        }
    }

    public final class Success implements ImagineVideoResponse {
        public static final Parcelable.Creator CREATOR = C5408Mns.A00(23);
        public ImagineVideoGeneration A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof Success) && this.A00.equals(((Success) obj).A00));
        }

        public int hashCode() {
            return this.A00.hashCode();
        }

        public String toString() {
            return 18n.A0V("Success(imagineVideoGeneration=", this.A00);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            csz.A0n(parcel);
            this.A00.writeToParcel(parcel, i);
        }
    }
}
