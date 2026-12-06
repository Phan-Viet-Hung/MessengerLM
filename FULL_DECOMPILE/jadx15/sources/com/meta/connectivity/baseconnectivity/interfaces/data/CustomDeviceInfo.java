package com.meta.connectivity.baseconnectivity.interfaces.data;

import X.001;
import X.0Rv;
import X.0V3;
import X.18k;
import X.4pr;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.C6567NMp;
import X.HqF;
import X.csz;
import X.ieb;
import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.Serializable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Serializable
public abstract class CustomDeviceInfo implements Parcelable {
    public static final Companion Companion = new Companion();
    public static final 0V3 A00 = C6567NMp.A07(0Rv.A01, 9);

    public final class Companion {
        public final 4pr serializer() {
            return (4pr) CustomDeviceInfo.A00.getValue();
        }
    }

    @Serializable
    public final class MockDevice extends CustomDeviceInfo {
        public static final MockDevice A00 = new MockDevice();
        public static final /* synthetic */ 0V3 A01 = C6567NMp.A07(0Rv.A01, 10);
        public static final Parcelable.Creator CREATOR = C5409Mnt.A02(55);

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public String toString() {
            return "MockDevice";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            HqF.A0a(parcel);
        }
    }

    @Serializable
    public final class WiredDevice extends CustomDeviceInfo {
        public int A00;
        public int A01;
        public int A02;
        public int A03;
        public String A04;
        public static final Companion Companion = new Companion();
        public static final Parcelable.Creator CREATOR = C5409Mnt.A02(56);

        public final class Companion {
            public final 4pr serializer() {
                return ieb.A00;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof WiredDevice) {
                    WiredDevice wiredDevice = (WiredDevice) obj;
                    if (!csz.areEqual(this.A04, wiredDevice.A04) || this.A02 != wiredDevice.A02 || this.A00 != wiredDevice.A00 || this.A01 != wiredDevice.A01 || this.A03 != wiredDevice.A03) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            return ((((((18k.A0A(this.A04) + this.A02) * 31) + this.A00) * 31) + this.A01) * 31) + this.A03;
        }

        public String toString() {
            String str = this.A04;
            int i = this.A02;
            int i2 = this.A00;
            int i3 = this.A01;
            int i4 = this.A03;
            StringBuilder sbA0w = 001.A0w("WiredDevice(address=", str);
            sbA0w.append(", port=");
            sbA0w.append(i);
            sbA0w.append(", blePort=");
            sbA0w.append(i2);
            sbA0w.append(", btcPort=");
            sbA0w.append(i3);
            return AbstractC1604L6x.A0j(", wifiPort=", sbA0w, i4);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            csz.A0n(parcel);
            parcel.writeString(this.A04);
            parcel.writeInt(this.A02);
            parcel.writeInt(this.A00);
            parcel.writeInt(this.A01);
            parcel.writeInt(this.A03);
        }
    }
}
