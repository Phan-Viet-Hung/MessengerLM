package com.meta.arenafoa.feedback.models;

import X.001;
import X.18k;
import X.18o;
import X.2n6;
import X.7Bt;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaFeedback implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(26);
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public boolean A04;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaFeedback) {
                ArenaFeedback arenaFeedback = (ArenaFeedback) obj;
                if (!csz.areEqual(this.A02, arenaFeedback.A02) || this.A00 != arenaFeedback.A00 || this.A01 != arenaFeedback.A01 || !csz.areEqual(this.A03, arenaFeedback.A03) || this.A04 != arenaFeedback.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A04, (((((18k.A0A(this.A02) + this.A00) * 31) + this.A01) * 31) + 18o.A03(this.A03)) * 31);
    }

    public String toString() {
        String str = this.A02;
        int i = this.A00;
        int i2 = this.A01;
        String str2 = this.A03;
        boolean z = this.A04;
        StringBuilder sbA0w = 001.A0w("ArenaFeedback(feedbackId=", str);
        sbA0w.append(", commentCount=");
        sbA0w.append(i);
        sbA0w.append(", reactionCount=");
        sbA0w.append(i2);
        sbA0w.append(", viewerReactionType=");
        sbA0w.append(str2);
        return 7Bt.A0w(", canViewerReact=", sbA0w, z);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A04 ? 1 : 0);
    }
}
