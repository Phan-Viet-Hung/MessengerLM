package com.facebook.xapp.messaging.aibot.psi.model;

import X.002;
import X.18k;
import X.2n6;
import X.4HX;
import X.7cm;
import X.Dhl;
import X.VyP;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class PsiSearchMessage extends DataClassSuper implements Parcelable {
    public static final Parcelable.Creator CREATOR = new VyP(49);
    public final double A00;
    public final long A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final boolean A07;

    public PsiSearchMessage(String str, String str2, String str3, String str4, String str5, double d, long j, boolean z) {
        4HX.A1O(str, str2, str3);
        csz.A0i(str4);
        csz.A0j(str5);
        this.A06 = str;
        this.A01 = j;
        this.A03 = str2;
        this.A02 = str3;
        this.A07 = z;
        this.A05 = str4;
        this.A04 = str5;
        this.A00 = d;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PsiSearchMessage) {
                PsiSearchMessage psiSearchMessage = (PsiSearchMessage) obj;
                if (!csz.areEqual(this.A06, psiSearchMessage.A06) || this.A01 != psiSearchMessage.A01 || !csz.areEqual(this.A03, psiSearchMessage.A03) || !csz.areEqual(this.A02, psiSearchMessage.A02) || this.A07 != psiSearchMessage.A07 || !csz.areEqual(this.A05, psiSearchMessage.A05) || !csz.areEqual(this.A04, psiSearchMessage.A04) || Double.compare(this.A00, psiSearchMessage.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.A04, 002.A06(this.A05, 2n6.A03(this.A07, 002.A06(this.A02, 002.A06(this.A03, Dhl.A03(this.A01, 18k.A0A(this.A06))))))) + 7cm.A00(this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A06);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        parcel.writeDouble(this.A00);
    }
}
