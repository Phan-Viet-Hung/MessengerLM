package com.facebook.xapp.messaging.aibot.psi.model;

import X.002;
import X.18k;
import X.18n;
import X.7Bt;
import X.VyP;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class PsiSearchThread extends DataClassSuper implements Parcelable {
    public static final Parcelable.Creator CREATOR = new VyP(50);
    public final String A00;
    public final String A01;
    public final List A02;
    public final List A03;

    public PsiSearchThread(String str, String str2, List list, List list2) {
        18n.A1B(str, str2, list, list2);
        this.A01 = str;
        this.A00 = str2;
        this.A03 = list;
        this.A02 = list2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PsiSearchThread) {
                PsiSearchThread psiSearchThread = (PsiSearchThread) obj;
                if (!csz.areEqual(this.A01, psiSearchThread.A01) || !csz.areEqual(this.A00, psiSearchThread.A00) || !csz.areEqual(this.A03, psiSearchThread.A03) || !csz.areEqual(this.A02, psiSearchThread.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 002.A05(this.A03, 002.A06(this.A00, 18k.A0A(this.A01))));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
        parcel.writeStringList(this.A03);
        Iterator itA11 = 7Bt.A11(parcel, this.A02);
        while (itA11.hasNext()) {
            ((PsiSearchMessage) itA11.next()).writeToParcel(parcel, i);
        }
    }
}
