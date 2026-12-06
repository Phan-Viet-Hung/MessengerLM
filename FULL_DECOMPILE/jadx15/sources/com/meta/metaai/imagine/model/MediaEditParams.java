package com.meta.metaai.imagine.model;

import X.001;
import X.002;
import X.18k;
import X.18m;
import X.18n;
import X.18o;
import X.2n6;
import X.4HW;
import X.4HX;
import X.AbstractC1603L6w;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import app.hushmessenger.extension.TonePalette;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MediaEditParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(94);
    public final MediaEditE2eeParams A00;
    public final Boolean A01;
    public final Integer A02;
    public final Integer A03;
    public final Integer A04;
    public final Integer A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final List A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;

    public MediaEditParams(MediaEditE2eeParams mediaEditE2eeParams, Boolean bool, Integer num, Integer num2, Integer num3, Integer num4, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List list, boolean z, boolean z2) {
        18m.A1A(str, str2, list);
        this.A06 = str;
        this.A07 = str2;
        this.A0C = list;
        this.A0E = z;
        this.A08 = str3;
        this.A01 = bool;
        this.A0G = str4;
        this.A05 = num;
        this.A04 = num2;
        this.A03 = num3;
        this.A02 = num4;
        this.A0D = z2;
        this.A00 = mediaEditE2eeParams;
        this.A09 = str5;
        this.A0A = str6;
        this.A0B = str7;
        this.A0F = str8;
        this.A0H = str9;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "IMAGINE";
            case TonePalette.NEUTRAL /* 1 */:
                return "MEMU";
            default:
                return "OTHER";
        }
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "EDIT_BACKDROP_PREGEN_IMAGE";
            case TonePalette.NEUTRAL /* 1 */:
                return "EDIT_BACKDROP_INITIAL_PROMPT";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "V2V";
            default:
                return "OTHER";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaEditParams) {
                MediaEditParams mediaEditParams = (MediaEditParams) obj;
                if (!this.A06.equals(mediaEditParams.A06) || !this.A07.equals(mediaEditParams.A07) || !this.A0C.equals(mediaEditParams.A0C) || this.A0E != mediaEditParams.A0E || !csz.areEqual(this.A08, mediaEditParams.A08) || !csz.areEqual(this.A01, mediaEditParams.A01) || !csz.areEqual(this.A0G, mediaEditParams.A0G) || !csz.areEqual(this.A05, mediaEditParams.A05) || !csz.areEqual(this.A04, mediaEditParams.A04) || this.A03 != mediaEditParams.A03 || this.A02 != mediaEditParams.A02 || this.A0D != mediaEditParams.A0D || !csz.areEqual(this.A00, mediaEditParams.A00) || !csz.areEqual(this.A09, mediaEditParams.A09) || !csz.areEqual(this.A0A, mediaEditParams.A0A) || !csz.areEqual(this.A0B, mediaEditParams.A0B) || !csz.areEqual(this.A0F, mediaEditParams.A0F) || !csz.areEqual(this.A0H, mediaEditParams.A0H)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (((((((((2n6.A03(this.A0E, 002.A05(this.A0C, 002.A06(this.A07, 18k.A0A(this.A06)))) + 18o.A03(this.A08)) * 31) + 002.A04(this.A01)) * 31) + 18o.A03(this.A0G)) * 31) + 002.A04(this.A05)) * 31) + 002.A04(this.A04)) * 31;
        Integer num = this.A03;
        int iA05 = AbstractC1603L6w.A05(num, A01(num), iA03);
        Integer num2 = this.A02;
        return ((((((((((2n6.A03(this.A0D, AbstractC1603L6w.A05(num2, A00(num2), iA05)) + 002.A04(this.A00)) * 31) + 18o.A03(this.A09)) * 31) + 18o.A03(this.A0A)) * 31) + 18o.A03(this.A0B)) * 31) + 18o.A03(this.A0F)) * 31) + 4HW.A07(this.A0H);
    }

    public String toString() {
        String str = this.A06;
        String str2 = this.A07;
        List list = this.A0C;
        boolean z = this.A0E;
        String str3 = this.A08;
        Boolean bool = this.A01;
        String str4 = this.A0G;
        Integer num = this.A05;
        Integer num2 = this.A04;
        Integer num3 = this.A03;
        Integer num4 = this.A02;
        boolean z2 = this.A0D;
        MediaEditE2eeParams mediaEditE2eeParams = this.A00;
        String str5 = this.A09;
        String str6 = this.A0A;
        String str7 = this.A0B;
        String str8 = this.A0F;
        String str9 = this.A0H;
        StringBuilder sbA0w = 001.A0w("MediaEditParams(imagineMediaId=", str);
        sbA0w.append(", mediaUrl=");
        sbA0w.append(str2);
        sbA0w.append(", historyMediaUrls=");
        sbA0w.append(list);
        sbA0w.append(", primaryActionIsSave=");
        sbA0w.append(z);
        AbstractC1604L6x.A1N(sbA0w, str3);
        sbA0w.append(", isAnimatable=");
        sbA0w.append(bool);
        sbA0w.append(", mediaEverstoreHandle=");
        sbA0w.append(str4);
        sbA0w.append(", mediaWidth=");
        sbA0w.append(num);
        sbA0w.append(", mediaHeight=");
        sbA0w.append(num2);
        sbA0w.append(", editType=");
        sbA0w.append(A01(num3));
        sbA0w.append(", editImageType=");
        sbA0w.append(A00(num4));
        sbA0w.append(", isSuggestionsEnabled=");
        sbA0w.append(z2);
        sbA0w.append(", editE2eeParams=");
        sbA0w.append(mediaEditE2eeParams);
        AbstractC1604L6x.A17(", promptId=", str5, str6, sbA0w);
        AbstractC1604L6x.A1S(sbA0w, str7);
        sbA0w.append(", feedbackId=");
        sbA0w.append(str8);
        return 4HX.A0l(", sourceMediaEntityId=", str9, sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeStringList(this.A0C);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeString(this.A08);
        18n.A0m(parcel, this.A01);
        parcel.writeString(this.A0G);
        18n.A0o(parcel, this.A05);
        18n.A0o(parcel, this.A04);
        parcel.writeString(A01(this.A03));
        parcel.writeString(A00(this.A02));
        parcel.writeInt(this.A0D ? 1 : 0);
        MediaEditE2eeParams mediaEditE2eeParams = this.A00;
        if (mediaEditE2eeParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaEditE2eeParams.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A09);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0H);
    }
}
