package com.meta.metaai.psi.model;

import X.001;
import X.002;
import X.18l;
import X.18n;
import X.18o;
import X.7Bt;
import X.C5408Mns;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAIPsiQueryModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C5408Mns.A00(29);
    public final String A00;
    public final List A01;
    public final List A02;
    public final List A03;

    public MetaAIPsiQueryModel(String str, List list, List list2, List list3) {
        this.A03 = list;
        this.A01 = list2;
        this.A00 = str;
        this.A02 = list3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAIPsiQueryModel) {
                MetaAIPsiQueryModel metaAIPsiQueryModel = (MetaAIPsiQueryModel) obj;
                if (!csz.areEqual(this.A03, metaAIPsiQueryModel.A03) || !csz.areEqual(this.A01, metaAIPsiQueryModel.A01) || !csz.areEqual(this.A00, metaAIPsiQueryModel.A00) || !csz.areEqual(this.A02, metaAIPsiQueryModel.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((002.A04(this.A03) * 31) + 002.A04(this.A01)) * 31) + 18o.A03(this.A00)) * 31) + 18l.A04(this.A02);
    }

    public String toString() {
        List list = this.A03;
        List list2 = this.A01;
        String str = this.A00;
        List list3 = this.A02;
        StringBuilder sbA0t = 001.A0t(list, "MetaAIPsiQueryModel(queries=");
        sbA0t.append(", conversationNames=");
        sbA0t.append(list2);
        sbA0t.append(", userPrompt=");
        sbA0t.append(str);
        return 18n.A0U(list3, ", conversationsQueried=", sbA0t);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0q(parcel, 0);
        parcel.writeStringList(this.A03);
        parcel.writeStringList(this.A01);
        parcel.writeString(this.A00);
        List list = this.A02;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        Iterator itA11 = 7Bt.A11(parcel, list);
        while (itA11.hasNext()) {
            ((MetaAIPsiConversationModel) itA11.next()).writeToParcel(parcel, i);
        }
    }
}
