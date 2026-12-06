package com.meta.metaai.imagine.edit.model;

import X.001;
import X.002;
import X.18n;
import X.18o;
import X.4HW;
import X.4HX;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EditCanvasMediaParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(84);
    public final ImageAspectRatio A00;
    public final MediaEditE2eeParams A01;
    public final Integer A02;
    public final Integer A03;
    public final Integer A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final List A0C;

    public EditCanvasMediaParams(ImageAspectRatio imageAspectRatio, MediaEditE2eeParams mediaEditE2eeParams, Integer num, Integer num2, Integer num3, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list) {
        csz.A0o(str);
        csz.A0d(list);
        this.A03 = num;
        this.A07 = str;
        this.A06 = str2;
        this.A08 = str3;
        this.A04 = num2;
        this.A02 = num3;
        this.A00 = imageAspectRatio;
        this.A0A = str4;
        this.A09 = str5;
        this.A01 = mediaEditE2eeParams;
        this.A0C = list;
        this.A05 = str6;
        this.A0B = str7;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "CANVAS_IMAGE";
            case TonePalette.NEUTRAL /* 1 */:
                return "CANVAS_IMAGE_MEMU";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "META_AI_SENT_IMAGE";
            case 3:
                return "META_AI_SENT_MEMU_IMAGE";
            case 4:
                return "USER_SENT_IMAGE_IN_CHAT_THREAD";
            default:
                return "USER_SELECTED_LOCAL_IMAGE";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EditCanvasMediaParams) {
                EditCanvasMediaParams editCanvasMediaParams = (EditCanvasMediaParams) obj;
                if (this.A03 != editCanvasMediaParams.A03 || !this.A07.equals(editCanvasMediaParams.A07) || !csz.areEqual(this.A06, editCanvasMediaParams.A06) || !csz.areEqual(this.A08, editCanvasMediaParams.A08) || !csz.areEqual(this.A04, editCanvasMediaParams.A04) || !csz.areEqual(this.A02, editCanvasMediaParams.A02) || this.A00 != editCanvasMediaParams.A00 || !csz.areEqual(this.A0A, editCanvasMediaParams.A0A) || !csz.areEqual(this.A09, editCanvasMediaParams.A09) || !csz.areEqual(this.A01, editCanvasMediaParams.A01) || !this.A0C.equals(editCanvasMediaParams.A0C) || !csz.areEqual(this.A05, editCanvasMediaParams.A05) || !csz.areEqual(this.A0B, editCanvasMediaParams.A0B)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A03;
        return ((002.A05(this.A0C, (((((((((((((((002.A06(this.A07, 4HX.A06(num, A00(num)) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A08)) * 31) + 002.A04(this.A04)) * 31) + 002.A04(this.A02)) * 31) + 002.A04(this.A00)) * 31) + 18o.A03(this.A0A)) * 31) + 18o.A03(this.A09)) * 31) + 002.A04(this.A01)) * 31) + 18o.A03(this.A05)) * 31) + 4HW.A07(this.A0B);
    }

    public String toString() {
        Integer num = this.A03;
        String str = this.A07;
        String str2 = this.A06;
        String str3 = this.A08;
        Integer num2 = this.A04;
        Integer num3 = this.A02;
        ImageAspectRatio imageAspectRatio = this.A00;
        String str4 = this.A0A;
        String str5 = this.A09;
        MediaEditE2eeParams mediaEditE2eeParams = this.A01;
        List list = this.A0C;
        String str6 = this.A05;
        String str7 = this.A0B;
        StringBuilder sbA0v = 001.A0v("EditCanvasMediaParams(mediaType=");
        sbA0v.append(A00(num));
        sbA0v.append(", mediaUrl=");
        sbA0v.append(str);
        AbstractC1604L6x.A13(", imagineMediaId=", str2, str3, sbA0v);
        sbA0v.append(", mediaWidth=");
        sbA0v.append(num2);
        sbA0v.append(", mediaHeight=");
        sbA0v.append(num3);
        AbstractC1604L6x.A1K(sbA0v, imageAspectRatio);
        AbstractC1604L6x.A17(", responseId=", str4, str5, sbA0v);
        sbA0v.append(", editE2eeParams=");
        sbA0v.append(mediaEditE2eeParams);
        sbA0v.append(", historyMediaUrls=");
        sbA0v.append(list);
        sbA0v.append(", feedbackId=");
        sbA0v.append(str6);
        return 4HX.A0l(", sourceMediaEntityId=", str7, sbA0v);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(A00(this.A03));
        parcel.writeString(this.A07);
        parcel.writeString(this.A06);
        parcel.writeString(this.A08);
        18n.A0o(parcel, this.A04);
        18n.A0o(parcel, this.A02);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A09);
        parcel.writeParcelable(this.A01, i);
        parcel.writeStringList(this.A0C);
        parcel.writeString(this.A05);
        parcel.writeString(this.A0B);
    }
}
