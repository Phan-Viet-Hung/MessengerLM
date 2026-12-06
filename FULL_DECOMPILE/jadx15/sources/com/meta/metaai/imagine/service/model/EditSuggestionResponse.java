package com.meta.metaai.imagine.service.model;

import X.18k;
import X.18n;
import X.C5408Mns;
import X.C5409Mnt;
import X.HqF;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class EditSuggestionResponse implements Parcelable {

    public final class Failure extends EditSuggestionResponse {
        public static final Parcelable.Creator CREATOR = C5409Mnt.A02(99);
        public ImagineError A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof Failure) && csz.areEqual(this.A00, ((Failure) obj).A00));
        }

        public int hashCode() {
            return this.A00.hashCode();
        }

        public String toString() {
            return 18n.A0V("Failure(error=", this.A00);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            csz.A0n(parcel);
            parcel.writeParcelable(this.A00, i);
        }
    }

    public final class Loading extends EditSuggestionResponse {
        public static final Loading A00 = new Loading();
        public static final Parcelable.Creator CREATOR = C5408Mns.A00(0);

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Loading);
        }

        public int hashCode() {
            return -1732074568;
        }

        public String toString() {
            return "Loading";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            HqF.A0a(parcel);
        }
    }

    public final class Success extends EditSuggestionResponse {
        public static final Parcelable.Creator CREATOR = C5408Mns.A00(1);
        public String A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof Success) && csz.areEqual(this.A00, ((Success) obj).A00));
        }

        public int hashCode() {
            return this.A00.hashCode();
        }

        public String toString() {
            return 18k.A0x("Success(suggestionPrompt=", this.A00);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            csz.A0n(parcel);
            parcel.writeString(this.A00);
        }
    }
}
