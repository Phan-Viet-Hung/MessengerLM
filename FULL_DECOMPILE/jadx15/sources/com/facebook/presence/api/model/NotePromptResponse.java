package com.facebook.presence.api.model;

import X.002;
import X.18k;
import X.18o;
import X.YpL;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.user.model.User;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotePromptResponse extends DataClassSuper implements Parcelable {
    public static final Parcelable.Creator CREATOR = new YpL(54);
    public final long A00;
    public final long A01;
    public final NotePrompt A02;
    public final User A03;
    public final String A04;

    public NotePromptResponse(NotePrompt notePrompt, User user, String str, long j, long j2) {
        csz.A0o(user);
        csz.A0h(notePrompt);
        this.A01 = j;
        this.A03 = user;
        this.A04 = str;
        this.A00 = j2;
        this.A02 = notePrompt;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NotePromptResponse) {
                NotePromptResponse notePromptResponse = (NotePromptResponse) obj;
                if (this.A01 != notePromptResponse.A01 || !csz.areEqual(this.A03, notePromptResponse.A03) || !csz.areEqual(this.A04, notePromptResponse.A04) || this.A00 != notePromptResponse.A00 || !csz.areEqual(this.A02, notePromptResponse.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 002.A02(this.A00, (002.A05(this.A03, 002.A01(this.A01)) + 18o.A03(this.A04)) * 31));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeLong(this.A01);
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A04);
        parcel.writeLong(this.A00);
        this.A02.writeToParcel(parcel, i);
    }
}
