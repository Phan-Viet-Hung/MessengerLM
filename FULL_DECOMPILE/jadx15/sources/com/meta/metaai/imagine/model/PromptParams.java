package com.meta.metaai.imagine.model;

import X.001;
import X.18o;
import X.2n6;
import X.4HW;
import X.7Bt;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class PromptParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(96);
    public final String A00;
    public final String A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    public PromptParams(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A01 = str;
        this.A03 = z;
        this.A02 = z2;
        this.A00 = str2;
        this.A04 = z3;
        this.A05 = z4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PromptParams) {
                PromptParams promptParams = (PromptParams) obj;
                if (!csz.areEqual(this.A01, promptParams.A01) || this.A03 != promptParams.A03 || this.A02 != promptParams.A02 || !csz.areEqual(this.A00, promptParams.A00) || this.A04 != promptParams.A04 || this.A05 != promptParams.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A05, 2n6.A03(this.A04, (2n6.A03(this.A02, 2n6.A03(this.A03, 18o.A03(this.A01) * 31)) + 4HW.A07(this.A00)) * 31));
    }

    public String toString() {
        String str = this.A01;
        boolean z = this.A03;
        boolean z2 = this.A02;
        String str2 = this.A00;
        boolean z3 = this.A04;
        boolean z4 = this.A05;
        StringBuilder sbA0w = 001.A0w("PromptParams(inputPrompt=", str);
        sbA0w.append(", isTextInputDisabled=");
        sbA0w.append(z);
        sbA0w.append(", alwaysShowAddOn=");
        sbA0w.append(z2);
        sbA0w.append(", displayPrompt=");
        sbA0w.append(str2);
        sbA0w.append(", shouldAutoFocusTextInput=");
        sbA0w.append(z3);
        return 7Bt.A0w(", shouldClearTextOnFocus=", sbA0w, z4);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeString(this.A00);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
    }

    public PromptParams() {
        this(null, null, false, false, true, true);
    }
}
