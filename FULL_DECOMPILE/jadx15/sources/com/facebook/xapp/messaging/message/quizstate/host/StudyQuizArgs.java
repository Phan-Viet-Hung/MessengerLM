package com.facebook.xapp.messaging.message.quizstate.host;

import X.002;
import X.18k;
import X.2n6;
import X.Dhl;
import X.NR7;
import X.VyP;
import X.csz;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StudyQuizArgs extends DataClassSuper implements Parcelable, NR7 {
    public static final Parcelable.Creator CREATOR = new VyP(67);
    public int A00;
    public long A01;
    public Bundle A02;
    public ThreadKey A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StudyQuizArgs) {
                StudyQuizArgs studyQuizArgs = (StudyQuizArgs) obj;
                if (!csz.areEqual(this.A04, studyQuizArgs.A04) || !csz.areEqual(this.A03, studyQuizArgs.A03) || !csz.areEqual(this.A05, studyQuizArgs.A05) || !csz.areEqual(this.A06, studyQuizArgs.A06) || !csz.areEqual(this.A07, studyQuizArgs.A07) || this.A00 != studyQuizArgs.A00 || this.A01 != studyQuizArgs.A01 || !csz.areEqual(this.A02, studyQuizArgs.A02) || this.A08 != studyQuizArgs.A08 || this.A09 != studyQuizArgs.A09 || this.A0A != studyQuizArgs.A0A) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A0A, 2n6.A03(this.A09, 2n6.A03(this.A08, 002.A05(this.A02, Dhl.A03(this.A01, (002.A06(this.A07, 002.A06(this.A06, 002.A06(this.A05, 002.A05(this.A03, 18k.A0A(this.A04))))) + this.A00) * 31)))));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A04);
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A01);
        parcel.writeBundle(this.A02);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
    }
}
