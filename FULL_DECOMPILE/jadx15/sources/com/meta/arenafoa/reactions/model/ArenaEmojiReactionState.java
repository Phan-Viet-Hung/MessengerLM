package com.meta.arenafoa.reactions.model;

import X.001;
import X.002;
import X.18k;
import X.2n6;
import X.7Bt;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaEmojiReactionState implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(44);
    public int A00;
    public String A01;
    public List A02;
    public Set A03;
    public boolean A04;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ArenaEmojiReactionState) {
                ArenaEmojiReactionState arenaEmojiReactionState = (ArenaEmojiReactionState) obj;
                if (!csz.areEqual(this.A01, arenaEmojiReactionState.A01) || this.A00 != arenaEmojiReactionState.A00 || !csz.areEqual(this.A02, arenaEmojiReactionState.A02) || !csz.areEqual(this.A03, arenaEmojiReactionState.A03) || this.A04 != arenaEmojiReactionState.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A04, 002.A05(this.A03, 002.A05(this.A02, (18k.A0A(this.A01) + this.A00) * 31)));
    }

    public String toString() {
        String str = this.A01;
        int i = this.A00;
        List list = this.A02;
        Set set = this.A03;
        boolean z = this.A04;
        StringBuilder sbA0w = 001.A0w("ArenaEmojiReactionState(reactableId=", str);
        sbA0w.append(", reactionCount=");
        sbA0w.append(i);
        sbA0w.append(", reactionCounts=");
        sbA0w.append(list);
        sbA0w.append(", viewerReactions=");
        sbA0w.append(set);
        return 7Bt.A0w(", canViewerReact=", sbA0w, z);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A00);
        Iterator itA11 = 7Bt.A11(parcel, this.A02);
        while (itA11.hasNext()) {
            ((ArenaEmojiReactionCount) itA11.next()).writeToParcel(parcel, i);
        }
        Set set = this.A03;
        parcel.writeInt(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            parcel.writeString(001.A0n(it));
        }
        parcel.writeInt(this.A04 ? 1 : 0);
    }
}
