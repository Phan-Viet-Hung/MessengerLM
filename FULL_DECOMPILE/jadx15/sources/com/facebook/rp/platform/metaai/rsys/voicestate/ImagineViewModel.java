package com.facebook.rp.platform.metaai.rsys.voicestate;

import X.18k;
import X.csz;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineViewModel extends DataClassSuper {

    @SerializedName("imagine_raw_data")
    public final ImagineRawData[] imagineRawData;

    public ImagineViewModel(ImagineRawData[] imagineRawDataArr) {
        this.imagineRawData = imagineRawDataArr;
    }

    public static /* synthetic */ ImagineViewModel copy$default(ImagineViewModel imagineViewModel, ImagineRawData[] imagineRawDataArr, int i, Object obj) {
        if ((i & 1) != 0) {
            imagineRawDataArr = imagineViewModel.imagineRawData;
        }
        return new ImagineViewModel(imagineRawDataArr);
    }

    public final ImagineRawData[] component1() {
        return this.imagineRawData;
    }

    public final ImagineViewModel copy(ImagineRawData[] imagineRawDataArr) {
        return new ImagineViewModel(imagineRawDataArr);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ImagineViewModel) && csz.areEqual(this.imagineRawData, ((ImagineViewModel) obj).imagineRawData));
    }

    public final ImagineRawData[] getImagineRawData() {
        return this.imagineRawData;
    }

    public int hashCode() {
        ImagineRawData[] imagineRawDataArr = this.imagineRawData;
        if (imagineRawDataArr == null) {
            return 0;
        }
        return Arrays.hashCode(imagineRawDataArr);
    }

    public String toString() {
        return 18k.A0x("ImagineViewModel(imagineRawData=", Arrays.toString(this.imagineRawData));
    }
}
