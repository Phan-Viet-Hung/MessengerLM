package com.meta.arenafoa.reactions.model;

import X.0SF;
import X.18k;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaEmojiReactionCount implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(43);
    public int A00;
    public String A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaEmojiReactionCount) {
                ArenaEmojiReactionCount arenaEmojiReactionCount = (ArenaEmojiReactionCount) obj;
                if (!csz.areEqual(this.A01, arenaEmojiReactionCount.A01) || this.A00 != arenaEmojiReactionCount.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A0A(this.A01) + this.A00;
    }

    public String toString() {
        return 0SF.A0K(this.A00, "ArenaEmojiReactionCount(emoji=", this.A01, ", count=", ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A00);
    }
}
