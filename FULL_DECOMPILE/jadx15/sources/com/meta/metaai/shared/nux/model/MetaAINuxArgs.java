package com.meta.metaai.shared.nux.model;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18o;
import X.2n6;
import X.4HW;
import X.4HX;
import X.7Bs;
import X.AbstractC1603L6w;
import X.AbstractC1604L6x;
import X.C5408Mns;
import X.EnumC4132MDb;
import X.MUE;
import X.NR7;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.meta.metaai.shared.model.MetaAILoggingParams;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAINuxArgs implements Parcelable, NR7 {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(36);
    public final MetaAILoggingParams A00;
    public final EnumC4132MDb A01;
    public final MetaAINuxUiConfig A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;

    public MetaAINuxArgs(MetaAILoggingParams metaAILoggingParams, EnumC4132MDb enumC4132MDb, MetaAINuxUiConfig metaAINuxUiConfig, Integer num, String str, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        7Bs.A1N(metaAINuxUiConfig, enumC4132MDb, str);
        csz.A0j(metaAILoggingParams);
        csz.A0k(num);
        this.A02 = metaAINuxUiConfig;
        this.A0A = z;
        this.A07 = z2;
        this.A01 = enumC4132MDb;
        this.A05 = str;
        this.A06 = str2;
        this.A00 = metaAILoggingParams;
        this.A03 = num;
        this.A09 = z3;
        this.A08 = z4;
        this.A0B = z5;
        this.A04 = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAINuxArgs) {
                MetaAINuxArgs metaAINuxArgs = (MetaAINuxArgs) obj;
                if (!this.A02.equals(metaAINuxArgs.A02) || this.A0A != metaAINuxArgs.A0A || this.A07 != metaAINuxArgs.A07 || this.A01 != metaAINuxArgs.A01 || !this.A05.equals(metaAINuxArgs.A05) || !csz.areEqual(this.A06, metaAINuxArgs.A06) || !this.A00.equals(metaAINuxArgs.A00) || this.A03 != metaAINuxArgs.A03 || this.A09 != metaAINuxArgs.A09 || this.A08 != metaAINuxArgs.A08 || this.A0B != metaAINuxArgs.A0B || !csz.areEqual(this.A04, metaAINuxArgs.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = 002.A05(this.A00, (002.A06(this.A05, 002.A05(this.A01, 2n6.A03(this.A07, 2n6.A03(this.A0A, 18k.A07(this.A02))))) + 18o.A03(this.A06)) * 31);
        Integer num = this.A03;
        return 2n6.A03(this.A0B, 2n6.A03(this.A08, 2n6.A03(this.A09, AbstractC1603L6w.A05(num, MUE.A00(num), iA05)))) + 4HW.A07(this.A04);
    }

    public String toString() {
        MetaAINuxUiConfig metaAINuxUiConfig = this.A02;
        boolean z = this.A0A;
        boolean z2 = this.A07;
        EnumC4132MDb enumC4132MDb = this.A01;
        String str = this.A05;
        String str2 = this.A06;
        MetaAILoggingParams metaAILoggingParams = this.A00;
        Integer num = this.A03;
        boolean z3 = this.A09;
        boolean z4 = this.A08;
        boolean z5 = this.A0B;
        String str3 = this.A04;
        StringBuilder sbA0t = 001.A0t(metaAINuxUiConfig, "MetaAINuxArgs(uiConfig=");
        sbA0t.append(", isUsingMMLLM=");
        sbA0t.append(z);
        AbstractC1604L6x.A1V(sbA0t, z2);
        sbA0t.append(", intentType=");
        sbA0t.append(enumC4132MDb);
        sbA0t.append(", surface=");
        sbA0t.append(str);
        sbA0t.append(", surfaceStringOverride=");
        sbA0t.append(str2);
        sbA0t.append(", loggingParams=");
        sbA0t.append(metaAILoggingParams);
        sbA0t.append(", nuxIllustrationType=");
        sbA0t.append(MUE.A00(num));
        sbA0t.append(", isUkNux=");
        sbA0t.append(z3);
        sbA0t.append(", isNuxUKEUBRExpansion=");
        sbA0t.append(z4);
        sbA0t.append(", shouldDisableDismissAnimation=");
        sbA0t.append(z5);
        return 4HX.A0l(", nuxIllustrationUri=", str3, sbA0t);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        this.A02.writeToParcel(parcel, i);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        18l.A10(parcel, this.A01);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(MUE.A00(this.A03));
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeString(this.A04);
    }
}
