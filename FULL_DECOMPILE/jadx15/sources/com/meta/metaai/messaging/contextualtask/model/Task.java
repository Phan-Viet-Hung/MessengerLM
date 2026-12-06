package com.meta.metaai.messaging.contextualtask.model;

import X.18k;
import X.C5408Mns;
import X.HqF;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class Task implements Parcelable {
    public String A00;

    public final class AnalyzeMessages extends Task {
        public static final AnalyzeMessages A00 = new AnalyzeMessages();
        public static final Parcelable.Creator CREATOR = C5408Mns.A00(26);

        public AnalyzeMessages() {
            this.A00 = "Analyze Messages";
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            HqF.A0a(parcel);
        }
    }

    public final class MetaAI extends Task {
        public static final Parcelable.Creator CREATOR = C5408Mns.A00(27);
        public String A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof MetaAI) && csz.areEqual(this.A00, ((MetaAI) obj).A00));
        }

        public int hashCode() {
            return this.A00.hashCode();
        }

        public String toString() {
            return 18k.A0x("MetaAI(prompt=", this.A00);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            csz.A0n(parcel);
            parcel.writeString(this.A00);
        }
    }
}
