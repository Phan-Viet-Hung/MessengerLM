package com.meta.arenafoa.takes.model;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18n;
import X.18o;
import X.4HX;
import X.AbstractC1604L6x;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaGifAttachment implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(46);
    public Integer A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaGifAttachment) {
                ArenaGifAttachment arenaGifAttachment = (ArenaGifAttachment) obj;
                if (!csz.areEqual(this.A03, arenaGifAttachment.A03) || !csz.areEqual(this.A04, arenaGifAttachment.A04) || !csz.areEqual(this.A02, arenaGifAttachment.A02) || !csz.areEqual(this.A01, arenaGifAttachment.A01) || !csz.areEqual(this.A00, arenaGifAttachment.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((002.A06(this.A04, 18k.A0A(this.A03)) + 18o.A03(this.A02)) * 31) + 002.A04(this.A01)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        String str = this.A03;
        String str2 = this.A04;
        String str3 = this.A02;
        Integer num = this.A01;
        Integer num2 = this.A00;
        StringBuilder sbA0w = 001.A0w("ArenaGifAttachment(id=", str);
        sbA0w.append(", url=");
        sbA0w.append(str2);
        AbstractC1604L6x.A1U(sbA0w, str3);
        sbA0w.append(", width=");
        sbA0w.append(num);
        return 18n.A0U(num2, ", height=", sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A02);
        18n.A0o(parcel, this.A01);
        Integer num = this.A00;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            4HX.A17(parcel, num, 1);
        }
    }
}
