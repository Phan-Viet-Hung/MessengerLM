package com.meta.metaai.imagine.video.model;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18n;
import X.18o;
import X.2n6;
import X.4HX;
import X.7Bt;
import X.ANQ;
import X.AbstractC1604L6x;
import X.C5408Mns;
import X.EnumC4229MHe;
import X.MEJ;
import X.NR7;
import X.csz;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.wearable.companion.silverstone.gallery.aieditor.common.GenAIWearableMediaInfo;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineVideoParams implements Parcelable, NR7 {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(15);
    public final GenAIWearableMediaInfo A00;
    public final MEJ A01;
    public final ImagineSource A02;
    public final StartingAsset A03;
    public final Integer A04;
    public final Integer A05;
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
    public final String A0H;
    public final String A0I;
    public final List A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final String A0S;

    public interface StartingAsset extends Parcelable {

        public final class UserImage implements StartingAsset {
            public static final Parcelable.Creator CREATOR = C5408Mns.A00(16);
            public Uri A00;

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                return this == obj || ((obj instanceof UserImage) && csz.areEqual(this.A00, ((UserImage) obj).A00));
            }

            public int hashCode() {
                return this.A00.hashCode();
            }

            public String toString() {
                return 18n.A0V("UserImage(imageUrl=", this.A00);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                csz.A0n(parcel);
                parcel.writeParcelable(this.A00, i);
            }
        }

        public final class UserVideo implements StartingAsset {
            public static final Parcelable.Creator CREATOR = C5408Mns.A00(17);
            public Uri A00;

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                return this == obj || ((obj instanceof UserVideo) && csz.areEqual(this.A00, ((UserVideo) obj).A00));
            }

            public int hashCode() {
                return this.A00.hashCode();
            }

            public String toString() {
                return 18n.A0V("UserVideo(untrimmedVideo=", this.A00);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                csz.A0n(parcel);
                parcel.writeParcelable(this.A00, i);
            }
        }

        public final class VideoGenEnt implements StartingAsset {
            public static final Parcelable.Creator CREATOR = C5408Mns.A00(18);
            public String A00;

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                return this == obj || ((obj instanceof VideoGenEnt) && csz.areEqual(this.A00, ((VideoGenEnt) obj).A00));
            }

            public int hashCode() {
                return this.A00.hashCode();
            }

            public String toString() {
                return 18k.A0x("VideoGenEnt(id=", this.A00);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                csz.A0n(parcel);
                parcel.writeString(this.A00);
            }
        }
    }

    public ImagineVideoParams(GenAIWearableMediaInfo genAIWearableMediaInfo, MEJ mej, ImagineSource imagineSource, StartingAsset startingAsset, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, List list, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        4HX.A1O(imagineSource, str2, str3);
        csz.A0i(startingAsset);
        csz.A0e(str10);
        csz.A0q(mej, 15);
        this.A02 = imagineSource;
        this.A0F = str;
        this.A06 = str2;
        this.A0G = str3;
        this.A0S = str4;
        this.A03 = startingAsset;
        this.A0C = str5;
        this.A0B = str6;
        this.A08 = str7;
        this.A0D = str8;
        this.A07 = str9;
        this.A09 = str10;
        this.A0E = str11;
        this.A0I = str12;
        this.A0M = z;
        this.A01 = mej;
        this.A0O = z2;
        this.A0A = str13;
        this.A04 = num;
        this.A05 = num2;
        this.A0R = z3;
        this.A0P = z4;
        this.A0Q = z5;
        this.A0K = z6;
        this.A0J = list;
        this.A0L = z7;
        this.A0H = str14;
        this.A00 = genAIWearableMediaInfo;
        this.A0N = z8;
        new MetaAILoggingParams(EnumC4229MHe.MISC, null, null, str2, str3, str4, null, null, null, null, null, null, null, null);
        if (imagineSource == ImagineSource.A02 && str == null) {
            throw 001.A0O("sourceStringOverride must be set if source is BLOKS");
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImagineVideoParams) {
                ImagineVideoParams imagineVideoParams = (ImagineVideoParams) obj;
                if (this.A02 != imagineVideoParams.A02 || !csz.areEqual(this.A0F, imagineVideoParams.A0F) || !this.A06.equals(imagineVideoParams.A06) || !this.A0G.equals(imagineVideoParams.A0G) || !csz.areEqual(this.A0S, imagineVideoParams.A0S) || !this.A03.equals(imagineVideoParams.A03) || !csz.areEqual(this.A0C, imagineVideoParams.A0C) || !csz.areEqual(this.A0B, imagineVideoParams.A0B) || !csz.areEqual(this.A08, imagineVideoParams.A08) || !csz.areEqual(this.A0D, imagineVideoParams.A0D) || !csz.areEqual(this.A07, imagineVideoParams.A07) || !this.A09.equals(imagineVideoParams.A09) || !csz.areEqual(this.A0E, imagineVideoParams.A0E) || !csz.areEqual(this.A0I, imagineVideoParams.A0I) || this.A0M != imagineVideoParams.A0M || this.A01 != imagineVideoParams.A01 || this.A0O != imagineVideoParams.A0O || !csz.areEqual(this.A0A, imagineVideoParams.A0A) || !csz.areEqual(this.A04, imagineVideoParams.A04) || !csz.areEqual(this.A05, imagineVideoParams.A05) || this.A0R != imagineVideoParams.A0R || this.A0P != imagineVideoParams.A0P || this.A0Q != imagineVideoParams.A0Q || this.A0K != imagineVideoParams.A0K || !this.A0J.equals(imagineVideoParams.A0J) || this.A0L != imagineVideoParams.A0L || !csz.areEqual(this.A0H, imagineVideoParams.A0H) || !csz.areEqual(this.A00, imagineVideoParams.A00) || this.A0N != imagineVideoParams.A0N) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A0N, (((2n6.A03(this.A0L, 002.A05(this.A0J, 2n6.A03(this.A0K, 2n6.A03(this.A0Q, 2n6.A03(this.A0P, 2n6.A03(this.A0R, (((((2n6.A03(this.A0O, 002.A05(this.A01, 2n6.A03(this.A0M, (((002.A06(this.A09, (((((((((002.A05(this.A03, (002.A06(this.A0G, 002.A06(this.A06, (18k.A07(this.A02) + 18o.A03(this.A0F)) * 31)) + 18o.A03(this.A0S)) * 31) + 18o.A03(this.A0C)) * 31) + 18o.A03(this.A0B)) * 31) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A0D)) * 31) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A0E)) * 31) + 18o.A03(this.A0I)) * 31))) + 18o.A03(this.A0A)) * 31) + 002.A04(this.A04)) * 31) + 002.A04(this.A05)) * 31)))))) + 18o.A03(this.A0H)) * 31) + 18l.A04(this.A00)) * 31);
    }

    public String toString() {
        ImagineSource imagineSource = this.A02;
        String str = this.A0F;
        String str2 = this.A06;
        String str3 = this.A0G;
        String str4 = this.A0S;
        StartingAsset startingAsset = this.A03;
        String str5 = this.A0C;
        String str6 = this.A0B;
        String str7 = this.A08;
        String str8 = this.A0D;
        String str9 = this.A07;
        String str10 = this.A09;
        String str11 = this.A0E;
        String str12 = this.A0I;
        boolean z = this.A0M;
        MEJ mej = this.A01;
        boolean z2 = this.A0O;
        String str13 = this.A0A;
        Integer num = this.A04;
        Integer num2 = this.A05;
        boolean z3 = this.A0R;
        boolean z4 = this.A0P;
        boolean z5 = this.A0Q;
        boolean z6 = this.A0K;
        List list = this.A0J;
        boolean z7 = this.A0L;
        String str14 = this.A0H;
        GenAIWearableMediaInfo genAIWearableMediaInfo = this.A00;
        boolean z8 = this.A0N;
        StringBuilder sbA0t = 001.A0t(imagineSource, "ImagineVideoParams(source=");
        AbstractC1604L6x.A1A(", sourceStringOverride=", str, str2, sbA0t);
        AbstractC1604L6x.A1E(str3, str4, sbA0t);
        sbA0t.append(", startingAsset=");
        sbA0t.append(startingAsset);
        sbA0t.append(", preselectedPromptPieceId=");
        sbA0t.append(str5);
        sbA0t.append(", prefilledPrompt=");
        sbA0t.append(str6);
        sbA0t.append(", deeplinkEntrypoint=");
        sbA0t.append(str7);
        sbA0t.append(", sceneId=");
        sbA0t.append(str8);
        sbA0t.append(", conversationId=");
        sbA0t.append(str9);
        sbA0t.append(", externalConversationId=");
        sbA0t.append(str10);
        sbA0t.append(", sourceRemixPostId=");
        sbA0t.append(str11);
        sbA0t.append(ANQ.A00(190));
        sbA0t.append(str12);
        sbA0t.append(", isAudioPassthrough=");
        sbA0t.append(z);
        sbA0t.append(", darkModeConfig=");
        sbA0t.append(mej);
        sbA0t.append(", isLaunchedInMetaAiThread=");
        sbA0t.append(z2);
        sbA0t.append(", navChain=");
        sbA0t.append(str13);
        sbA0t.append(", mediaHeight=");
        sbA0t.append(num);
        sbA0t.append(", mediaWidth=");
        sbA0t.append(num2);
        sbA0t.append(", selectPromptPieceOnly=");
        sbA0t.append(z3);
        AbstractC1604L6x.A1W(sbA0t, z4, z5);
        sbA0t.append(", disableContainerTransition=");
        sbA0t.append(z6);
        sbA0t.append(", historyVideoGenerations=");
        sbA0t.append(list);
        sbA0t.append(", enableOptimisticGeneration=");
        sbA0t.append(z7);
        sbA0t.append(", threadSessionId=");
        sbA0t.append(str14);
        sbA0t.append(", wearableMediaInfo=");
        sbA0t.append(genAIWearableMediaInfo);
        return 7Bt.A0w(", isEdgeToEdge=", sbA0t, z8);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A06);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A0S);
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A08);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A07);
        parcel.writeString(this.A09);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0I);
        parcel.writeInt(this.A0M ? 1 : 0);
        18l.A10(parcel, this.A01);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeString(this.A0A);
        18n.A0o(parcel, this.A04);
        18n.A0o(parcel, this.A05);
        parcel.writeInt(this.A0R ? 1 : 0);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        Iterator itA11 = 7Bt.A11(parcel, this.A0J);
        while (itA11.hasNext()) {
            AbstractC1604L6x.A0n(parcel, itA11, i);
        }
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeString(this.A0H);
        parcel.writeParcelable(this.A00, i);
        parcel.writeInt(this.A0N ? 1 : 0);
    }
}
