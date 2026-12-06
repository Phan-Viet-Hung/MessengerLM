package com.meta.metaai.shared.feedback.optionsprovider;

import X.001;
import X.18k;
import X.18l;
import X.18n;
import X.C5408Mns;
import X.MCP;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FeedbackBadOption implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(33);
    public final int A00;
    public final MCP A01;

    public FeedbackBadOption(MCP mcp, int i) {
        csz.A0o(mcp);
        this.A00 = i;
        this.A01 = mcp;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FeedbackBadOption) {
                FeedbackBadOption feedbackBadOption = (FeedbackBadOption) obj;
                if (this.A00 != feedbackBadOption.A00 || this.A01 != feedbackBadOption.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, this.A00 * 31);
    }

    public String toString() {
        return 18n.A0U(this.A01, ", feedbackSource=", 001.A0s(this.A00, "FeedbackBadOption(titleResId="));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeInt(this.A00);
        18l.A10(parcel, this.A01);
    }
}
