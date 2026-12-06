package com.facebook.rsys.metaaivoicestate.gen;

import X.001;
import X.002;
import X.4HW;
import X.656;
import X.ANS;
import X.ANT;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class GenAiBizAgentViewModel {
    public static 656 CONVERTER = C5556Mro.A00(15);
    public static long sMcfTypeId;
    public final ArrayList appClientActions;
    public final String feMessage;
    public final byte[] feOmnibotMessage;
    public final ArrayList relatedProductIds;

    public GenAiBizAgentViewModel(ArrayList arrayList, ArrayList arrayList2, byte[] bArr, String str) {
        arrayList.getClass();
        arrayList2.getClass();
        this.relatedProductIds = arrayList;
        this.appClientActions = arrayList2;
        this.feOmnibotMessage = bArr;
        this.feMessage = str;
    }

    public static native GenAiBizAgentViewModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GenAiBizAgentViewModel) {
                GenAiBizAgentViewModel genAiBizAgentViewModel = (GenAiBizAgentViewModel) obj;
                if (this.relatedProductIds.equals(genAiBizAgentViewModel.relatedProductIds) && this.appClientActions.equals(genAiBizAgentViewModel.appClientActions)) {
                    byte[] bArr = this.feOmnibotMessage;
                    byte[] bArr2 = genAiBizAgentViewModel.feOmnibotMessage;
                    if (bArr != null ? Arrays.equals(bArr, bArr2) : bArr2 == null) {
                        String str = this.feMessage;
                        String str2 = genAiBizAgentViewModel.feMessage;
                        if (str == null) {
                            if (str2 != null) {
                                return false;
                            }
                        } else if (str.equals(str2)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A05(this.appClientActions, ANT.A01(this.relatedProductIds.hashCode())) + 002.A04(this.feOmnibotMessage)) * 31) + 4HW.A07(this.feMessage);
    }

    public String toString() {
        StringBuilder sbA0v = 001.A0v("GenAiBizAgentViewModel{relatedProductIds=");
        sbA0v.append(this.relatedProductIds);
        sbA0v.append(",appClientActions=");
        sbA0v.append(this.appClientActions);
        sbA0v.append(",feOmnibotMessage=");
        sbA0v.append(this.feOmnibotMessage);
        sbA0v.append(",feMessage=");
        return ANS.A0s(this.feMessage, sbA0v);
    }
}
