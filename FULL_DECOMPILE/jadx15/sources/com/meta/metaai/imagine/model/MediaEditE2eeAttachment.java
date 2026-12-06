package com.meta.metaai.imagine.model;

import X.001;
import X.002;
import X.18l;
import X.18o;
import X.4HW;
import X.4HX;
import X.C5409Mnt;
import X.Dhl;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MediaEditE2eeAttachment implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(92);
    public final int A00;
    public final long A01;
    public final Long A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;

    public MediaEditE2eeAttachment(Long l, String str, String str2, String str3, String str4, String str5, int i, long j) {
        csz.A0g(str2);
        csz.A0h(str3);
        csz.A0i(str4);
        csz.A0k(str5);
        this.A03 = str;
        this.A02 = l;
        this.A00 = i;
        this.A04 = str2;
        this.A05 = str3;
        this.A06 = str4;
        this.A01 = j;
        this.A07 = str5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaEditE2eeAttachment) {
                MediaEditE2eeAttachment mediaEditE2eeAttachment = (MediaEditE2eeAttachment) obj;
                if (!csz.areEqual(this.A03, mediaEditE2eeAttachment.A03) || !csz.areEqual(this.A02, mediaEditE2eeAttachment.A02) || this.A00 != mediaEditE2eeAttachment.A00 || !this.A04.equals(mediaEditE2eeAttachment.A04) || !this.A05.equals(mediaEditE2eeAttachment.A05) || !this.A06.equals(mediaEditE2eeAttachment.A06) || this.A01 != mediaEditE2eeAttachment.A01 || !this.A07.equals(mediaEditE2eeAttachment.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A07, Dhl.A03(this.A01, 002.A06(this.A06, 002.A06(this.A05, 002.A06(this.A04, ((((18o.A03(this.A03) * 31) + 18l.A04(this.A02)) * 31) + this.A00) * 31)))));
    }

    public String toString() {
        String str = this.A03;
        Long l = this.A02;
        int i = this.A00;
        String str2 = this.A04;
        String str3 = this.A05;
        String str4 = this.A06;
        long j = this.A01;
        String str5 = this.A07;
        StringBuilder sbA0w = 001.A0w("MediaEditE2eeAttachment(attachmentMessageOtid=", str);
        sbA0w.append(", attachmentMessageTimestamp=");
        sbA0w.append(l);
        sbA0w.append(", contentType=");
        sbA0w.append(i);
        sbA0w.append(", directPath=");
        sbA0w.append(str2);
        sbA0w.append(", encryptedHash=");
        sbA0w.append(str3);
        sbA0w.append(", mediaKey=");
        sbA0w.append(str4);
        sbA0w.append(", mediaKeyTimestamp=");
        sbA0w.append(j);
        return 4HX.A0l(", plaintextHash=", str5, sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A03);
        Long l = this.A02;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            4HX.A16(parcel, l, 1);
        }
        parcel.writeInt(this.A00);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A07);
    }
}
