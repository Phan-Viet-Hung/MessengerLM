package com.facebook.presence.note.models.shared;

import X.002;
import X.18k;
import X.18n;
import X.4pr;
import X.AbstractC1601L6u;
import X.Skh;
import X.YpL;
import X.csz;
import X.fUz;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import kotlinx.serialization.Serializable;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Serializable
public final class MentionData extends DataClassSuper implements Parcelable {
    public int A00;
    public long A01;
    public long A02;
    public String A03;
    public String A04;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = new YpL(59);

    public final class Companion {
        public static final MentionData A00(CharSequence charSequence, String str, long j, long j2) {
            csz.A0o(charSequence);
            if (j < 0 || j2 <= 0 || j > ((long) charSequence.length()) - j2) {
                return null;
            }
            int i = (int) j;
            return new MentionData(str, AbstractC1601L6u.A12(charSequence, i, (int) (j + j2)), i);
        }

        public final 4pr serializer() {
            return fUz.A00;
        }
    }

    public MentionData(String str, String str2, int i) {
        csz.A0n(str);
        csz.A0o(str2);
        this.A04 = str;
        this.A03 = str2;
        this.A00 = i;
        this.A01 = str2.length();
        this.A02 = 18n.A05(Skh.A1S(str));
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MentionData) {
                MentionData mentionData = (MentionData) obj;
                if (!csz.areEqual(this.A04, mentionData.A04) || !csz.areEqual(this.A03, mentionData.A03) || this.A00 != mentionData.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.A03, 18k.A0A(this.A04)) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A00);
    }
}
