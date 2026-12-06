package com.meta.metaai.shared.feedback.data;

import X.001;
import X.04M;
import X.0Up;
import X.18k;
import X.1HI;
import X.5Bx;
import X.8Jm;
import X.AbstractC1600L6t;
import X.C3985M7i;
import X.C3986M7j;
import X.C3987M7k;
import X.C3988M7l;
import X.C3989M7m;
import X.C3990M7n;
import X.C3991M7o;
import X.InterfaceC6707NSb;
import X.InterfaceC6831NXa;
import X.M4F;
import X.MJ9;
import X.NGX;
import X.NXZ;
import X.afs;
import X.csz;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FeedbackRepository {
    public InterfaceC6707NSb A00;
    public MetaAIFeedbackNetworkService A01;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final Object A00(FeedbackRepository feedbackRepository, MJ9 mj9, String str, String str2, String str3, String str4, String str5, 5Bx r11) throws 0Up {
        String str6;
        csz.A0n(mj9);
        if (mj9 instanceof C3988M7l) {
            int iIntValue = ((C3988M7l) mj9).A00.intValue();
            if (iIntValue != 25) {
                str6 = iIntValue != 7 ? "WRITE_WITH_AI" : "WRITE_WITH_AI_MARKETPLACE_JOBS_SEEKER_PROFILE_SUMMARY";
            } else {
                str6 = "WRITE_WITH_AI_MARKETPLACE_JOBS_EMPLOYER_PROFILE_SUMMARY";
            }
        } else if (mj9 instanceof C3986M7j) {
            str6 = "MESSENGER_AI_CHAT_DEP_SHEET";
        } else {
            if (!(mj9 instanceof C3987M7k) && !(mj9 instanceof C3985M7i) && !(mj9 instanceof C3989M7m) && !(mj9 instanceof C3991M7o) && !(mj9 instanceof C3990M7n)) {
                throw 18k.A1A();
            }
            str6 = "FOA_INTENTS";
        }
        return A01(feedbackRepository, str, str2, str3, str4, str6, str5, r11);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    public static final Object A01(FeedbackRepository feedbackRepository, String str, String str2, String str3, String str4, String str5, String str6, 5Bx r18) throws 0Up {
        NGX ngx;
        if (r18 instanceof NGX) {
            ngx = (NGX) r18;
            if (ngx.$t == 3) {
                int i = ngx.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngx.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngx = new NGX(feedbackRepository, r18, 3);
                }
            } else {
                ngx = new NGX(feedbackRepository, r18, 3);
            }
        } else {
            ngx = new NGX(feedbackRepository, r18, 3);
        }
        Object objA00 = ngx.A06;
        1HI r2 = 1HI.A02;
        int i2 = ngx.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = feedbackRepository.A01;
            ngx.A01 = null;
            ngx.A02 = null;
            ngx.A03 = null;
            ngx.A04 = null;
            ngx.A05 = null;
            ngx.A00 = 1;
            objA00 = metaAIFeedbackNetworkService.A00(str, str2, str3, str4, str5, str6, ngx);
            if (objA00 == r2) {
                return r2;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA00);
        }
        8Jm r3 = (afs) objA00;
        if (r3 instanceof 8Jm) {
            NXZ nxzDfM = ((InterfaceC6831NXa) r3.A00).DfM();
            r3 = AbstractC1600L6t.A0e(Boolean.valueOf(nxzDfM != null && nxzDfM.DAs()));
        } else if (!(r3 instanceof M4F)) {
            throw 18k.A1A();
        }
        if (r3 instanceof 8Jm) {
            return r3.A00;
        }
        if (r3 instanceof M4F) {
            return 001.A0L();
        }
        throw 18k.A1A();
    }
}
