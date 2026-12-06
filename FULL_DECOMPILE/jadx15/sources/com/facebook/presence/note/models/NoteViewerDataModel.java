package com.facebook.presence.note.models;

import X.002;
import X.18k;
import X.18l;
import X.1zm;
import X.2n6;
import X.4HX;
import X.6WD;
import X.8eU;
import X.AbstractC1603L6w;
import X.UAF;
import X.YpL;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.messaging.send.trigger.NavigationTrigger;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NoteViewerDataModel extends DataClassSuper implements Parcelable {
    public static final Parcelable.Creator CREATOR = new YpL(57);
    public final int A00;
    public final 6WD A01;
    public final 8eU A02;
    public final UAF A03;
    public final NavigationTrigger A04;
    public final 1zm A05;
    public final boolean A06;

    public NoteViewerDataModel(6WD r1, 8eU r2, UAF uaf, NavigationTrigger navigationTrigger, 1zm r5, int i, boolean z) {
        4HX.A1O(r2, r5, navigationTrigger);
        this.A02 = r2;
        this.A03 = uaf;
        this.A05 = r5;
        this.A04 = navigationTrigger;
        this.A06 = z;
        this.A00 = i;
        this.A01 = r1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NoteViewerDataModel) {
                NoteViewerDataModel noteViewerDataModel = (NoteViewerDataModel) obj;
                if (this.A02 != noteViewerDataModel.A02 || this.A03 != noteViewerDataModel.A03 || this.A05 != noteViewerDataModel.A05 || !csz.areEqual(this.A04, noteViewerDataModel.A04) || this.A06 != noteViewerDataModel.A06 || this.A00 != noteViewerDataModel.A00 || this.A01 != noteViewerDataModel.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((2n6.A03(this.A06, 002.A05(this.A04, 002.A05(this.A05, (18k.A07(this.A02) + 002.A04(this.A03)) * 31))) + this.A00) * 31) + 18l.A04(this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        18l.A10(parcel, this.A02);
        AbstractC1603L6w.A12(parcel, this.A03);
        18l.A10(parcel, this.A05);
        parcel.writeParcelable(this.A04, i);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A00);
        6WD r0 = this.A01;
        if (r0 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            18l.A10(parcel, r0);
        }
    }
}
