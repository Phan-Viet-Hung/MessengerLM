package com.meta.metaai.shared.nux.model;

import X.18l;
import X.18o;
import X.2n6;
import X.4HW;
import X.7Bt;
import X.C5408Mns;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAINuxUiConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(37);
    public final String A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;

    public MetaAINuxUiConfig(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A01 = z;
        this.A00 = str;
        this.A04 = z2;
        this.A02 = z3;
        this.A03 = z4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAINuxUiConfig) {
                MetaAINuxUiConfig metaAINuxUiConfig = (MetaAINuxUiConfig) obj;
                if (this.A01 != metaAINuxUiConfig.A01 || !csz.areEqual(this.A00, metaAINuxUiConfig.A00) || this.A04 != metaAINuxUiConfig.A04 || this.A02 != metaAINuxUiConfig.A02 || this.A03 != metaAINuxUiConfig.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, 2n6.A03(this.A02, 2n6.A03(this.A04, (4HW.A0A(this.A01) + 18o.A03(this.A00)) * 31)));
    }

    public String toString() {
        boolean z = this.A01;
        String str = this.A00;
        boolean z2 = this.A04;
        boolean z3 = this.A02;
        boolean z4 = this.A03;
        StringBuilder sbA0u = 18l.A0u("MetaAINuxUiConfig(forceDarkMode=", z);
        sbA0u.append(", nuxHeader=");
        sbA0u.append(str);
        sbA0u.append(", shouldShowHeader=");
        sbA0u.append(z2);
        sbA0u.append(", isEdgeToEdge=");
        sbA0u.append(z3);
        return 7Bt.A0w(", shouldShowFooterText=", sbA0u, z4);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeString(this.A00);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
    }

    public MetaAINuxUiConfig() {
        this(null, false, true, false, true);
    }
}
