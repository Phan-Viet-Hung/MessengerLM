package com.meta.arenafoa.upvotes;

import X.001;
import X.18k;
import X.2n6;
import X.4HW;
import X.4HX;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaUpvoteState implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(54);
    public int A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaUpvoteState) {
                ArenaUpvoteState arenaUpvoteState = (ArenaUpvoteState) obj;
                if (!csz.areEqual(this.A02, arenaUpvoteState.A02) || this.A00 != arenaUpvoteState.A00 || this.A05 != arenaUpvoteState.A05 || this.A03 != arenaUpvoteState.A03 || this.A04 != arenaUpvoteState.A04 || !csz.areEqual(this.A01, arenaUpvoteState.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 2n6.A03(this.A04, 2n6.A03(this.A03, 2n6.A03(this.A05, (18k.A0A(this.A02) + this.A00) * 31))));
    }

    public String toString() {
        String str = this.A02;
        int i = this.A00;
        boolean z = this.A05;
        boolean z2 = this.A03;
        boolean z3 = this.A04;
        String str2 = this.A01;
        StringBuilder sbA0w = 001.A0w("ArenaUpvoteState(upvotableId=", str);
        sbA0w.append(", upvoteCount=");
        sbA0w.append(i);
        sbA0w.append(", viewerHasUpvoted=");
        sbA0w.append(z);
        sbA0w.append(", canViewerUpvote=");
        sbA0w.append(z2);
        sbA0w.append(", isPending=");
        sbA0w.append(z3);
        return 4HX.A0l(", targetKind=", str2, sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeString(this.A01);
    }
}
