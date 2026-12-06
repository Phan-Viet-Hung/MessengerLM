package com.facebook.presence.status.creation.composer.fragment;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18n;
import X.18o;
import X.2lG;
import X.2n6;
import X.4HW;
import X.4HX;
import X.8eU;
import X.AbstractC1603L6w;
import X.YpL;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.facebook.presence.api.model.Note;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StatusComposerFragmentConfig extends DataClassSuper implements Parcelable {
    public static final Parcelable.Creator CREATOR = new YpL(68);
    public final 2lG A00;
    public final 8eU A01;
    public final MsgrNoteEntryPoint A02;
    public final Note A03;
    public final Integer A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final List A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;

    public StatusComposerFragmentConfig(2lG r1, 8eU r2, MsgrNoteEntryPoint msgrNoteEntryPoint, Note note, Integer num, String str, String str2, String str3, List list, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        csz.A0n(msgrNoteEntryPoint);
        this.A02 = msgrNoteEntryPoint;
        this.A01 = r2;
        this.A00 = r1;
        this.A03 = note;
        this.A0D = z;
        this.A09 = z2;
        this.A05 = str;
        this.A08 = list;
        this.A04 = num;
        this.A0C = z3;
        this.A0A = z4;
        this.A0B = z5;
        this.A07 = str2;
        this.A06 = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StatusComposerFragmentConfig) {
                StatusComposerFragmentConfig statusComposerFragmentConfig = (StatusComposerFragmentConfig) obj;
                if (this.A02 != statusComposerFragmentConfig.A02 || this.A01 != statusComposerFragmentConfig.A01 || this.A00 != statusComposerFragmentConfig.A00 || !csz.areEqual(this.A03, statusComposerFragmentConfig.A03) || this.A0D != statusComposerFragmentConfig.A0D || this.A09 != statusComposerFragmentConfig.A09 || !csz.areEqual(this.A05, statusComposerFragmentConfig.A05) || !csz.areEqual(this.A08, statusComposerFragmentConfig.A08) || !csz.areEqual(this.A04, statusComposerFragmentConfig.A04) || this.A0C != statusComposerFragmentConfig.A0C || this.A0A != statusComposerFragmentConfig.A0A || this.A0B != statusComposerFragmentConfig.A0B || !csz.areEqual(this.A07, statusComposerFragmentConfig.A07) || !csz.areEqual(this.A06, statusComposerFragmentConfig.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((2n6.A03(this.A0B, 2n6.A03(this.A0A, 2n6.A03(this.A0C, (((((2n6.A03(this.A09, 2n6.A03(this.A0D, (((((18k.A07(this.A02) + 002.A04(this.A01)) * 31) + 002.A04(this.A00)) * 31) + 002.A04(this.A03)) * 31)) + 18o.A03(this.A05)) * 31) + 002.A04(this.A08)) * 31) + 002.A04(this.A04)) * 31))) + 18o.A03(this.A07)) * 31) + 4HW.A07(this.A06);
    }

    public String toString() {
        MsgrNoteEntryPoint msgrNoteEntryPoint = this.A02;
        8eU r14 = this.A01;
        2lG r13 = this.A00;
        Note note = this.A03;
        boolean z = this.A0D;
        boolean z2 = this.A09;
        String str = this.A05;
        List list = this.A08;
        Integer num = this.A04;
        boolean z3 = this.A0C;
        boolean z4 = this.A0A;
        boolean z5 = this.A0B;
        String str2 = this.A07;
        String str3 = this.A06;
        StringBuilder sbA0t = 001.A0t(msgrNoteEntryPoint, "StatusComposerFragmentConfig(entrypoint=");
        sbA0t.append(", originalEntrypoint=");
        sbA0t.append(r14);
        sbA0t.append(", actionContextButtonEntrypoint=");
        sbA0t.append(r13);
        sbA0t.append(", copiedNote=");
        sbA0t.append(note);
        sbA0t.append(", shouldOpenMoodNoteCreation=");
        sbA0t.append(z);
        sbA0t.append(", finishActivityOnExit=");
        sbA0t.append(z2);
        sbA0t.append(", creationEntryPoint=");
        sbA0t.append(str);
        sbA0t.append(", prefilledPhotoUris=");
        sbA0t.append(list);
        sbA0t.append(", initialPlaceholderTextResId=");
        sbA0t.append(num);
        sbA0t.append(", suppressInitialTextFocus=");
        sbA0t.append(z3);
        sbA0t.append(", hostControlsVisibility=");
        sbA0t.append(z4);
        sbA0t.append(", isSocialMessengerCreationHost=");
        sbA0t.append(z5);
        sbA0t.append(", initialPlaceholderPromptKey=");
        sbA0t.append(str2);
        return 4HX.A0l(", creationSessionId=", str3, sbA0t);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        18l.A10(parcel, this.A02);
        AbstractC1603L6w.A12(parcel, this.A01);
        AbstractC1603L6w.A12(parcel, this.A00);
        parcel.writeParcelable(this.A03, i);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeString(this.A05);
        parcel.writeStringList(this.A08);
        18n.A0o(parcel, this.A04);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeString(this.A07);
        parcel.writeString(this.A06);
    }
}
