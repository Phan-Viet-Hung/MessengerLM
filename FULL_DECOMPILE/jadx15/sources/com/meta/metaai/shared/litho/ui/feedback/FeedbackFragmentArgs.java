package com.meta.metaai.shared.litho.ui.feedback;

import X.001;
import X.002;
import X.18k;
import X.18l;
import X.18n;
import X.4HY;
import X.7Bt;
import X.AbstractC1603L6w;
import X.AbstractC1604L6x;
import X.C5408Mns;
import X.InterfaceC6707NSb;
import X.Jcb;
import X.NR7;
import X.csz;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FeedbackFragmentArgs implements Parcelable, NR7 {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(34);
    public final InterfaceC6707NSb A00;
    public final FeedbackSuggestionPreviewState A01;
    public final Integer A02;
    public final Integer A03;
    public final List A04;

    public FeedbackFragmentArgs(InterfaceC6707NSb interfaceC6707NSb, FeedbackSuggestionPreviewState feedbackSuggestionPreviewState, Integer num, Integer num2, List list) {
        csz.A0n(interfaceC6707NSb);
        csz.A0g(list);
        this.A00 = interfaceC6707NSb;
        this.A03 = num;
        this.A01 = feedbackSuggestionPreviewState;
        this.A04 = list;
        this.A02 = num2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FeedbackFragmentArgs) {
                FeedbackFragmentArgs feedbackFragmentArgs = (FeedbackFragmentArgs) obj;
                if (!this.A00.equals(feedbackFragmentArgs.A00) || this.A03 != feedbackFragmentArgs.A03 || !csz.areEqual(this.A01, feedbackFragmentArgs.A01) || !this.A04.equals(feedbackFragmentArgs.A04) || !csz.areEqual(this.A02, feedbackFragmentArgs.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA07 = 18k.A07(this.A00);
        Integer num = this.A03;
        return 002.A05(this.A04, (AbstractC1603L6w.A05(num, num.intValue() != 0 ? "FEEDBACK" : "REASON", iA07) + 002.A04(this.A01)) * 31) + 18l.A04(this.A02);
    }

    public String toString() {
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        Integer num = this.A03;
        FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = this.A01;
        List list = this.A04;
        Integer num2 = this.A02;
        StringBuilder sbA0t = 001.A0t(interfaceC6707NSb, "FeedbackFragmentArgs(foaUserSession=");
        sbA0t.append(AbstractC1603L6w.A06(num, ", type=", sbA0t) != 0 ? "FEEDBACK" : "REASON");
        sbA0t.append(", suggestionPreviewState=");
        sbA0t.append(feedbackSuggestionPreviewState);
        sbA0t.append(", feedbackBadOptions=");
        sbA0t.append(list);
        return 18n.A0U(num2, ", disclaimerTextResId=", sbA0t);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        Bundle bundleA06 = 001.A06();
        Jcb.A00(bundleA06, interfaceC6707NSb);
        parcel.writeBundle(bundleA06);
        parcel.writeString(this.A03.intValue() != 0 ? "FEEDBACK" : "REASON");
        parcel.writeParcelable(this.A01, i);
        Iterator itA11 = 7Bt.A11(parcel, this.A04);
        while (itA11.hasNext()) {
            AbstractC1604L6x.A0n(parcel, itA11, i);
        }
        parcel.writeInt(4HY.A00(parcel, this.A02));
    }
}
