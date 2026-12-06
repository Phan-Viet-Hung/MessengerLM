package com.meta.connectivity.baseconnectivity.interfaces.data;

import X.001;
import X.002;
import X.0Rv;
import X.0Uz;
import X.0V3;
import X.18k;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.C6567NMp;
import X.csz;
import X.ctM;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.pairingmanager.api.SimplePairedStateData;
import java.util.List;
import kotlinx.serialization.Serializable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Serializable
public final class DeviceRecord implements Parcelable {
    public static final 0V3[] A09;
    public int A00;
    public int A01;
    public SimplePairedStateData A02;
    public CustomDeviceInfo A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;
    public boolean A08;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(57);

    static {
        Integer num = 0Rv.A01;
        A09 = new 0V3[]{null, null, null, 0Uz.A00(num, new ctM(115)), 0Uz.A00(num, new ctM(116)), null, null, C6567NMp.A07(num, 11), null};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !002.A0r(this, obj)) {
            return false;
        }
        DeviceRecord deviceRecord = (DeviceRecord) obj;
        return csz.areEqual(this.A05, deviceRecord.A05) && this.A01 == deviceRecord.A01;
    }

    public int hashCode() {
        return 18k.A0A(this.A05) + this.A01;
    }

    public String toString() {
        String str = this.A05;
        String str2 = this.A06;
        int i = this.A01;
        List list = this.A07;
        SimplePairedStateData simplePairedStateData = this.A02;
        boolean z = this.A08;
        String str3 = this.A04;
        CustomDeviceInfo customDeviceInfo = this.A03;
        int i2 = this.A00;
        StringBuilder sbA0v = 001.A0v("DeviceRecord(identifier=");
        AbstractC1604L6x.A1C(str, str2, sbA0v);
        sbA0v.append(", type=");
        sbA0v.append(i);
        sbA0v.append(", userData=");
        sbA0v.append(list);
        sbA0v.append(", pairedStateData=");
        sbA0v.append(simplePairedStateData);
        sbA0v.append(", observingPresence=");
        sbA0v.append(z);
        sbA0v.append(", customName=");
        sbA0v.append(str3);
        sbA0v.append(", customDeviceInfo=");
        sbA0v.append(customDeviceInfo);
        return AbstractC1604L6x.A0j(", productRegistry=", sbA0v, i2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeInt(this.A01);
        parcel.writeStringList(this.A07);
        parcel.writeParcelable(this.A02, i);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeString(this.A04);
        parcel.writeParcelable(this.A03, i);
        parcel.writeInt(this.A00);
    }
}
