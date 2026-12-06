package com.meta.metaai.messaging.contextualtask.model;

import X.001;
import X.002;
import X.18k;
import X.C5408Mns;
import X.Dhl;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Message implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(25);
    public long A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Message) {
                Message message = (Message) obj;
                if (!csz.areEqual(this.A02, message.A02) || !csz.areEqual(this.A01, message.A01) || this.A00 != message.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhl.A02(this.A00, 002.A06(this.A01, 18k.A0A(this.A02)));
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A01;
        long j = this.A00;
        StringBuilder sbA0w = 001.A0w("Message(messageText=", str);
        sbA0w.append(", messageAuthorFullName=");
        sbA0w.append(str2);
        sbA0w.append(", timeStampMs=");
        sbA0w.append(j);
        return 002.A0P(sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeLong(this.A00);
    }
}
