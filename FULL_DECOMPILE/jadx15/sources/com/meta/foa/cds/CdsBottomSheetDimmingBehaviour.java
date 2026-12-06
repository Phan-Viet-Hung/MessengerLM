package com.meta.foa.cds;

import X.0SF;
import X.AbstractC5336Mmg;
import X.C5409Mnt;
import X.HqF;
import X.NSY;
import X.T1o;
import X.U9o;
import X.VNK;
import X.csz;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class CdsBottomSheetDimmingBehaviour implements Parcelable {

    public final class Default extends CdsBottomSheetDimmingBehaviour {
        public static final Default A00 = new Default();
        public static final Parcelable.Creator CREATOR = C5409Mnt.A02(64);

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Default);
        }

        public int hashCode() {
            return -1522220413;
        }

        public String toString() {
            return "Default";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            HqF.A0a(parcel);
        }
    }

    public final class FixedAlpha extends CdsBottomSheetDimmingBehaviour {
        public static final Parcelable.Creator CREATOR = C5409Mnt.A02(65);
        public float A00 = 0.5f;

        public FixedAlpha() {
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof FixedAlpha) && Float.compare(this.A00, ((FixedAlpha) obj).A00) == 0);
        }

        public int hashCode() {
            return Float.floatToIntBits(this.A00);
        }

        public String toString() {
            return 0SF.A0h("FixedAlpha(alpha=", ")", this.A00);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            csz.A0n(parcel);
            parcel.writeFloat(this.A00);
        }
    }

    public static NSY A00(Context context, float f) {
        VNK vnk = new VNK(f, false);
        U9o u9o = T1o.A0e;
        return AbstractC5336Mmg.A09(Default.A00, T1o.A0b, AbstractC5336Mmg.A00(context), AbstractC5336Mmg.A01(context), T1o.A0d, u9o, vnk);
    }
}
