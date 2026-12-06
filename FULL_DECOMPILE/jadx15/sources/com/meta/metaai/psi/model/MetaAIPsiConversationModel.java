package com.meta.metaai.psi.model;

import X.001;
import X.002;
import X.18k;
import X.18n;
import X.7Bq;
import X.7Bt;
import X.C5408Mns;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAIPsiConversationModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(28);
    public String A00;
    public List A01;
    public List A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAIPsiConversationModel) {
                MetaAIPsiConversationModel metaAIPsiConversationModel = (MetaAIPsiConversationModel) obj;
                if (!this.A00.equals(metaAIPsiConversationModel.A00) || !this.A01.equals(metaAIPsiConversationModel.A01) || !this.A02.equals(metaAIPsiConversationModel.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 002.A05(this.A01, 18k.A0A(this.A00)));
    }

    public String toString() {
        String str = this.A00;
        List list = this.A01;
        List list2 = this.A02;
        StringBuilder sbA0w = 001.A0w("MetaAIPsiConversationModel(conversationName=", str);
        sbA0w.append(", conversationPictureUrl=");
        sbA0w.append(list);
        return 18n.A0U(list2, 7Bq.A00(305), sbA0w);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        parcel.writeString(this.A00);
        parcel.writeStringList(this.A01);
        Iterator itA11 = 7Bt.A11(parcel, this.A02);
        while (itA11.hasNext()) {
            ((MetaAiPsiMessageModel) itA11.next()).writeToParcel(parcel, i);
        }
    }
}
