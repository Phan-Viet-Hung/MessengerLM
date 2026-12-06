package com.meta.arenafoa.market.models;

import X.001;
import X.18o;
import X.2n6;
import X.4HW;
import X.7Bt;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaEventKind$Ugc implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(29);
    public String A00 = null;
    public String A01 = null;
    public String A02 = null;
    public String A03 = null;
    public boolean A04 = false;

    public ArenaEventKind$Ugc() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaEventKind$Ugc) {
                ArenaEventKind$Ugc arenaEventKind$Ugc = (ArenaEventKind$Ugc) obj;
                if (!csz.areEqual(this.A00, arenaEventKind$Ugc.A00) || !csz.areEqual(this.A01, arenaEventKind$Ugc.A01) || !csz.areEqual(this.A02, arenaEventKind$Ugc.A02) || !csz.areEqual(this.A03, arenaEventKind$Ugc.A03) || this.A04 != arenaEventKind$Ugc.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A04, ((((((18o.A03(this.A00) * 31) + 18o.A03(this.A01)) * 31) + 18o.A03(this.A02)) * 31) + 4HW.A07(this.A03)) * 31);
    }

    public String toString() {
        String str = this.A00;
        String str2 = this.A01;
        String str3 = this.A02;
        String str4 = this.A03;
        boolean z = this.A04;
        StringBuilder sbA0w = 001.A0w("Ugc(ownerId=", str);
        sbA0w.append(", ownerName=");
        sbA0w.append(str2);
        sbA0w.append(", ownerPicUri=");
        sbA0w.append(str3);
        sbA0w.append(", ownerProfileId=");
        sbA0w.append(str4);
        return 7Bt.A0w(", isInviteOnly=", sbA0w, z);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A04 ? 1 : 0);
    }
}
