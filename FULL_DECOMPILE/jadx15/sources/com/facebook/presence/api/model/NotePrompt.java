package com.facebook.presence.api.model;

import X.002;
import X.18l;
import X.2n6;
import X.7Bt;
import X.YpL;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.user.model.User;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotePrompt extends DataClassSuper implements Parcelable {
    public static final Parcelable.Creator CREATOR = new YpL(52);
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final NotePromptResponse A04;
    public final NotePromptResponse A05;
    public final User A06;
    public final Double A07;
    public final String A08;
    public final List A09;
    public final boolean A0A;

    public NotePrompt(NotePromptResponse notePromptResponse, NotePromptResponse notePromptResponse2, User user, Double d, String str, List list, int i, long j, long j2, long j3, boolean z) {
        csz.A0o(user);
        csz.A0f(str);
        this.A03 = j;
        this.A06 = user;
        this.A08 = str;
        this.A01 = j2;
        this.A02 = j3;
        this.A00 = i;
        this.A04 = notePromptResponse;
        this.A05 = notePromptResponse2;
        this.A09 = list;
        this.A0A = z;
        this.A07 = d;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NotePrompt) {
                NotePrompt notePrompt = (NotePrompt) obj;
                if (this.A03 != notePrompt.A03 || !csz.areEqual(this.A06, notePrompt.A06) || !csz.areEqual(this.A08, notePrompt.A08) || this.A01 != notePrompt.A01 || this.A02 != notePrompt.A02 || this.A00 != notePrompt.A00 || !csz.areEqual(this.A04, notePrompt.A04) || !csz.areEqual(this.A05, notePrompt.A05) || !csz.areEqual(this.A09, notePrompt.A09) || this.A0A != notePrompt.A0A || !csz.areEqual(this.A07, notePrompt.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A0A, (((((((002.A02(this.A02, 002.A02(this.A01, 002.A06(this.A08, 002.A05(this.A06, 002.A01(this.A03))))) + this.A00) * 31) + 002.A04(this.A04)) * 31) + 002.A04(this.A05)) * 31) + 002.A04(this.A09)) * 31) + 18l.A04(this.A07);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeLong(this.A03);
        parcel.writeParcelable(this.A06, i);
        parcel.writeString(this.A08);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A02);
        parcel.writeInt(this.A00);
        NotePromptResponse notePromptResponse = this.A04;
        if (notePromptResponse == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            notePromptResponse.writeToParcel(parcel, i);
        }
        NotePromptResponse notePromptResponse2 = this.A05;
        if (notePromptResponse2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            notePromptResponse2.writeToParcel(parcel, i);
        }
        List list = this.A09;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            Iterator itA11 = 7Bt.A11(parcel, list);
            while (itA11.hasNext()) {
                ((NotePromptResponse) itA11.next()).writeToParcel(parcel, i);
            }
        }
        parcel.writeInt(this.A0A ? 1 : 0);
        Double d = this.A07;
        if (d == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d.doubleValue());
        }
    }
}
