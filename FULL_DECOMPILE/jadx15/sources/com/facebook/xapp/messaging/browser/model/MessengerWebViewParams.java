package com.facebook.xapp.messaging.browser.model;

import X.001;
import X.18o;
import X.2n6;
import X.4HW;
import X.7Bt;
import X.7cm;
import X.VyP;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MessengerWebViewParams extends DataClassSuper implements Parcelable {
    public static final Parcelable.Creator CREATOR = new VyP(52);
    public double A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessengerWebViewParams) {
                MessengerWebViewParams messengerWebViewParams = (MessengerWebViewParams) obj;
                if (Double.compare(this.A00, messengerWebViewParams.A00) != 0 || !csz.areEqual(this.A02, messengerWebViewParams.A02) || !csz.areEqual(this.A01, messengerWebViewParams.A01) || this.A04 != messengerWebViewParams.A04 || this.A03 != messengerWebViewParams.A03 || this.A09 != messengerWebViewParams.A09 || this.A06 != messengerWebViewParams.A06 || this.A08 != messengerWebViewParams.A08 || this.A07 != messengerWebViewParams.A07 || this.A05 != messengerWebViewParams.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A05, 2n6.A03(this.A07, 2n6.A03(this.A08, 2n6.A03(this.A06, 2n6.A03(this.A09, 2n6.A03(this.A03, 2n6.A03(this.A04, ((((7cm.A00(this.A00) * 31) + 18o.A03(this.A02)) * 31) + 4HW.A07(this.A01)) * 31)))))));
    }

    public String toString() {
        double d = this.A00;
        String str = this.A02;
        String str2 = this.A01;
        boolean z = this.A04;
        boolean z2 = this.A03;
        boolean z3 = this.A09;
        boolean z4 = this.A06;
        boolean z5 = this.A08;
        boolean z6 = this.A07;
        boolean z7 = this.A05;
        StringBuilder sbA0v = 001.A0v("MessengerWebViewParams(browserDisplayHeightRatio=");
        sbA0v.append(d);
        sbA0v.append(", extraUserAgent=");
        sbA0v.append(str);
        sbA0v.append(", checkpointFlowId=");
        sbA0v.append(str2);
        sbA0v.append(", shouldAddCheckpointExtension=");
        sbA0v.append(z);
        sbA0v.append(", shouldAddAccountSettingsExtension=");
        sbA0v.append(z2);
        sbA0v.append(", shouldHideWebviewShareButton=");
        sbA0v.append(z3);
        sbA0v.append(", shouldHideOpenWithButton=");
        sbA0v.append(z4);
        sbA0v.append(", shouldHideTitle=");
        sbA0v.append(z5);
        sbA0v.append(", shouldHideSubtitle=");
        sbA0v.append(z6);
        return 7Bt.A0w(", shouldDisallowUserAgentOverride=", sbA0v, z7);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeDouble(this.A00);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
    }
}
