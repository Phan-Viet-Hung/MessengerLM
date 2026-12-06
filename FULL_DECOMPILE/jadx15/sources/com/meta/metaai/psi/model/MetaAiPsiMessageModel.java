package com.meta.metaai.psi.model;

import X.002;
import X.0SF;
import X.18k;
import X.4HW;
import X.C5408Mns;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAiPsiMessageModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(30);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiPsiMessageModel) {
                MetaAiPsiMessageModel metaAiPsiMessageModel = (MetaAiPsiMessageModel) obj;
                if (!this.A01.equals(metaAiPsiMessageModel.A01) || !this.A02.equals(metaAiPsiMessageModel.A02) || !this.A00.equals(metaAiPsiMessageModel.A00) || !this.A03.equals(metaAiPsiMessageModel.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A03, 002.A06(this.A00, 002.A06(this.A02, 18k.A0A(this.A01))));
    }

    public String toString() {
        return 0SF.A1H("MetaAiPsiMessageModel(senderName=", this.A01, ", senderProfilePicUrl=", this.A02, ", messageText=", this.A00, ", timeStamp=", this.A03, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
        parcel.writeString(this.A03);
    }
}
