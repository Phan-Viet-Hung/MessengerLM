package com.facebook.presence.status.data.model;

import X.001;
import X.002;
import X.0Rv;
import X.0Uz;
import X.0V3;
import X.18k;
import X.18l;
import X.18o;
import X.4HV;
import X.4HW;
import X.4HX;
import X.4pr;
import X.7Bt;
import X.L7B;
import X.QJa;
import X.YpL;
import X.csz;
import X.ctM;
import X.fV4;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.Serializable;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Serializable
public final class StatusElementModel$StatusAudioElementModel extends StatusElementModel {
    public static final 0V3[] A06;
    public StatusAudioAssetStatus A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public List A05;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = new YpL(71);

    public final class Companion {
        public final 4pr serializer() {
            return fV4.A00;
        }
    }

    static {
        Integer num = 0Rv.A01;
        A06 = new 0V3[]{L7B.A05(num, 84), 0Uz.A00(num, new ctM(44)), null, null, L7B.A05(num, 85), null};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusElementModel$StatusAudioElementModel(StatusAudioAssetStatus statusAudioAssetStatus, String str, String str2, String str3, String str4, List list) {
        super(StatusElementType.AUDIO);
        csz.A0n(list);
        csz.A0h(statusAudioAssetStatus);
        csz.A0i(str4);
        this.A05 = list;
        this.A03 = str;
        this.A01 = str2;
        this.A04 = str3;
        this.A00 = statusAudioAssetStatus;
        this.A02 = str4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public String A01() {
        return this.A02;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StatusElementModel$StatusAudioElementModel) {
                StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel = (StatusElementModel$StatusAudioElementModel) obj;
                if (!csz.areEqual(this.A05, statusElementModel$StatusAudioElementModel.A05) || !csz.areEqual(this.A03, statusElementModel$StatusAudioElementModel.A03) || !csz.areEqual(this.A01, statusElementModel$StatusAudioElementModel.A01) || !csz.areEqual(this.A04, statusElementModel$StatusAudioElementModel.A04) || this.A00 != statusElementModel$StatusAudioElementModel.A00 || !csz.areEqual(this.A02, statusElementModel$StatusAudioElementModel.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A02, 002.A05(this.A00, (((((18k.A07(this.A05) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A04)) * 31));
    }

    public String toString() {
        List list = this.A05;
        String str = this.A03;
        String str2 = this.A01;
        String str3 = this.A04;
        StatusAudioAssetStatus statusAudioAssetStatus = this.A00;
        String str4 = this.A02;
        StringBuilder sbA0t = 001.A0t(list, "StatusAudioElementModel(waveform=");
        sbA0t.append(", localUri=");
        sbA0t.append(str);
        sbA0t.append(", assetId=");
        sbA0t.append(str2);
        sbA0t.append(", playbackUrl=");
        sbA0t.append(str3);
        sbA0t.append(", assetStatus=");
        sbA0t.append(statusAudioAssetStatus);
        return 4HX.A0l(4HV.A00(858), str4, sbA0t);
    }

    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        Iterator itA11 = 7Bt.A11(parcel, this.A05);
        while (itA11.hasNext()) {
            parcel.writeFloat(18k.A02(itA11.next()));
        }
        parcel.writeString(this.A03);
        parcel.writeString(this.A01);
        parcel.writeString(this.A04);
        18l.A10(parcel, this.A00);
        parcel.writeString(this.A02);
    }

    public StatusElementModel$StatusAudioElementModel() {
        this(StatusAudioAssetStatus.UNKNOWN, null, null, null, 18l.A0f(), QJa.A00);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
