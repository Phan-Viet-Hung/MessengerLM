package com.meta.metaai.shared.model;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18n;
import X.18o;
import X.4HW;
import X.4HX;
import X.4So;
import X.7Bq;
import X.AbstractC1603L6w;
import X.AbstractC1604L6x;
import X.C5408Mns;
import X.EnumC4229MHe;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAILoggingParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(35);
    public final EnumC4229MHe A00;
    public final 4So A01;
    public final Integer A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;

    @NeverInline
    public MetaAILoggingParams(EnumC4229MHe enumC4229MHe, 4So r2, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        csz.A0n(str);
        csz.A0l(enumC4229MHe);
        this.A06 = str;
        this.A0C = str2;
        this.A04 = str3;
        this.A09 = str4;
        this.A08 = str5;
        this.A07 = str6;
        this.A01 = r2;
        this.A05 = str7;
        this.A00 = enumC4229MHe;
        this.A0D = str8;
        this.A0B = str9;
        this.A02 = num;
        this.A03 = str10;
        this.A0A = str11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAILoggingParams) {
                MetaAILoggingParams metaAILoggingParams = (MetaAILoggingParams) obj;
                if (!this.A06.equals(metaAILoggingParams.A06) || !csz.areEqual(this.A0C, metaAILoggingParams.A0C) || !csz.areEqual(this.A04, metaAILoggingParams.A04) || !csz.areEqual(this.A09, metaAILoggingParams.A09) || !csz.areEqual(this.A08, metaAILoggingParams.A08) || !csz.areEqual(this.A07, metaAILoggingParams.A07) || this.A01 != metaAILoggingParams.A01 || !csz.areEqual(this.A05, metaAILoggingParams.A05) || this.A00 != metaAILoggingParams.A00 || !csz.areEqual(this.A0D, metaAILoggingParams.A0D) || !csz.areEqual(this.A0B, metaAILoggingParams.A0B) || !csz.areEqual(this.A02, metaAILoggingParams.A02) || !csz.areEqual(this.A03, metaAILoggingParams.A03) || !csz.areEqual(this.A0A, metaAILoggingParams.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((002.A05(this.A00, (((((((((((((18k.A0A(this.A06) + 18o.A03(this.A0C)) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A09)) * 31) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A07)) * 31) + 002.A04(this.A01)) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A0D)) * 31) + 18o.A03(this.A0B)) * 31) + 002.A04(this.A02)) * 31) + 18o.A03(this.A03)) * 31) + 4HW.A07(this.A0A);
    }

    public String toString() {
        String str = this.A06;
        String str2 = this.A0C;
        String str3 = this.A04;
        String str4 = this.A09;
        String str5 = this.A08;
        String str6 = this.A07;
        4So r9 = this.A01;
        String str7 = this.A05;
        EnumC4229MHe enumC4229MHe = this.A00;
        String str8 = this.A0D;
        String str9 = this.A0B;
        Integer num = this.A02;
        String str10 = this.A03;
        String str11 = this.A0A;
        StringBuilder sbA0w = 001.A0w("MetaAILoggingParams(bottomSheetSessionId=", str);
        AbstractC1604L6x.A1E(str2, str3, sbA0w);
        sbA0w.append(", entrypoint=");
        sbA0w.append(str4);
        sbA0w.append(", cameraEntrypoint=");
        sbA0w.append(str5);
        sbA0w.append(", cameraDestination=");
        sbA0w.append(str6);
        sbA0w.append(", lsThreadType=");
        sbA0w.append(r9);
        sbA0w.append(", botResponseId=");
        sbA0w.append(str7);
        sbA0w.append(", destinationName=");
        sbA0w.append(enumC4229MHe);
        sbA0w.append(7Bq.A00(306));
        sbA0w.append(str8);
        sbA0w.append(", intentPlatformEntrypoint=");
        sbA0w.append(str9);
        sbA0w.append(", turnIndex=");
        sbA0w.append(num);
        sbA0w.append(", appContext=");
        sbA0w.append(str10);
        return 4HX.A0l(", igNuxEntrySurface=", str11, sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A06);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A04);
        parcel.writeString(this.A09);
        parcel.writeString(this.A08);
        parcel.writeString(this.A07);
        AbstractC1603L6w.A12(parcel, this.A01);
        parcel.writeString(this.A05);
        18l.A10(parcel, this.A00);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0B);
        18n.A0o(parcel, this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A0A);
    }
}
