package com.facebook.rsys.metaaivoicestate.gen;

import X.001;
import X.18l;
import X.18o;
import X.656;
import X.ANT;
import X.C5556Mro;
import com.facebook.djinni.msys.infra.McfReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class PsiToolRequest {
    public static 656 CONVERTER = C5556Mro.A00(28);
    public static long sMcfTypeId;
    public final PsiToolQueryPlan psiToolQueryPlan;
    public final String requestId;
    public final String turnId;

    public PsiToolRequest(String str, String str2, PsiToolQueryPlan psiToolQueryPlan) {
        this.turnId = str;
        this.requestId = str2;
        this.psiToolQueryPlan = psiToolQueryPlan;
    }

    public static native PsiToolRequest createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PsiToolRequest) {
                PsiToolRequest psiToolRequest = (PsiToolRequest) obj;
                String str = this.turnId;
                String str2 = psiToolRequest.turnId;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.requestId;
                    String str4 = psiToolRequest.requestId;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    PsiToolQueryPlan psiToolQueryPlan = this.psiToolQueryPlan;
                    PsiToolQueryPlan psiToolQueryPlan2 = psiToolRequest.psiToolQueryPlan;
                    if (psiToolQueryPlan == null) {
                        if (psiToolQueryPlan2 != null) {
                            return false;
                        }
                    } else if (psiToolQueryPlan.equals(psiToolQueryPlan2)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((ANT.A01(18o.A03(this.turnId)) + 18o.A03(this.requestId)) * 31) + 18l.A04(this.psiToolQueryPlan);
    }

    public String toString() {
        StringBuilder sbA0v = 001.A0v("PsiToolRequest{turnId=");
        sbA0v.append(this.turnId);
        sbA0v.append(",requestId=");
        sbA0v.append(this.requestId);
        sbA0v.append(",psiToolQueryPlan=");
        return ANT.A0j(this.psiToolQueryPlan, sbA0v);
    }
}
