package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner.ThreadViewOnDemandBannerImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.KVl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0211KVl implements InterfaceC0705KoI {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadViewOnDemandBannerImplementation A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ InterfaceC0807Kpx A03;
    public final /* synthetic */ C0209KVj A04;

    public C0211KVl(FbUserSession fbUserSession, ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation, ThreadSummary threadSummary, InterfaceC0807Kpx interfaceC0807Kpx, C0209KVj c0209KVj) {
        this.A01 = threadViewOnDemandBannerImplementation;
        this.A00 = fbUserSession;
        this.A03 = interfaceC0807Kpx;
        this.A02 = threadSummary;
        this.A04 = c0209KVj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:49:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:64:0x0119  */
    /* JADX WARN: Code duplicated, block: B:65:0x011b  */
    @Override // X.InterfaceC0705KoI
    public void ET7(QuickPromotionDefinition quickPromotionDefinition) throws 0S4 {
        Long lA0Z;
        String strValueOf;
        ThreadKey threadKey;
        String strA0j;
        HashMap mapA12;
        String str;
        String str2;
        ThreadKey threadKey2;
        ThreadViewOnDemandBannerImplementation threadViewOnDemandBannerImplementation = this.A01;
        if (!threadViewOnDemandBannerImplementation.A01 || quickPromotionDefinition == null) {
            return;
        }
        FbUserSession fbUserSession = this.A00;
        InterfaceC0807Kpx interfaceC0807Kpx = this.A03;
        ThreadSummary threadSummary = this.A02;
        Skj skj = (Skj) 19I.A0F(threadViewOnDemandBannerImplementation.A06);
        Context context = threadViewOnDemandBannerImplementation.A02;
        QuickPromotionDefinition.Creative creativeA03 = quickPromotionDefinition.A03();
        InterstitialTrigger interstitialTrigger = ThreadViewOnDemandBannerImplementation.A0B;
        if (interstitialTrigger == null) {
            csz.A0x("interstitialTrigger");
            throw 0S4.createAndThrow();
        }
        RpL rpLA0F = skj.A0F(context, fbUserSession, interstitialTrigger, creativeA03, quickPromotionDefinition, "10206");
        boolean zA1K = false;
        if (threadSummary != null && (threadKey2 = threadSummary.A0e) != null) {
            zA1K = 18m.A1K(threadKey2.A1J() ? 1 : 0, false);
        }
        H5v h5v = null;
        H5v h5v2 = null;
        2nh.A06(interfaceC0807Kpx, "updateHandler");
        String str3 = quickPromotionDefinition._title;
        String str4 = quickPromotionDefinition._content;
        QuickPromotionDefinition.ImageParameters imageParameters = quickPromotionDefinition.imageParams;
        String str5 = imageParameters != null ? imageParameters.uri : null;
        KPU kpu = new KPU(1, threadViewOnDemandBannerImplementation, interfaceC0807Kpx, rpLA0F);
        Boolean boolValueOf = Boolean.valueOf(zA1K);
        QuickPromotionDefinition.Action action = quickPromotionDefinition._primaryAction;
        if (action != null && (str2 = action._title) != null && str2.length() != 0) {
            h5v = new H5v(KAx.A01(rpLA0F, threadViewOnDemandBannerImplementation, interfaceC0807Kpx, 7), zA1K ? JDv.A02 : JDv.A03, str2);
        }
        QuickPromotionDefinition.Action action2 = quickPromotionDefinition._secondaryAction;
        if (action2 != null && (str = action2._title) != null && str.length() != 0) {
            h5v2 = new H5v(KAx.A01(rpLA0F, threadViewOnDemandBannerImplementation, interfaceC0807Kpx, 8), JDv.A03, str);
        }
        if (threadSummary != null) {
            if (ThreadViewOnDemandBannerImplementation.A0B == null) {
                csz.A0x("interstitialTrigger");
                throw 0S4.createAndThrow();
            }
            if (quickPromotionDefinition.equals(ThreadViewOnDemandBannerImplementation.A0F)) {
                InterstitialTrigger interstitialTrigger2 = ThreadViewOnDemandBannerImplementation.A0B;
                if (interstitialTrigger2 == null) {
                    csz.A0x("interstitialTrigger");
                    throw 0S4.createAndThrow();
                }
                if (!csz.areEqual(interstitialTrigger2.A01, ThreadViewOnDemandBannerImplementation.A0C)) {
                    strValueOf = String.valueOf(HqA.A0e(threadSummary));
                    if (K5C.A02(strValueOf)) {
                        strValueOf = null;
                    }
                    threadKey = threadSummary.A0c;
                    if (threadKey != null) {
                        strA0j = 18m.A0j(threadKey);
                    } else {
                        strA0j = null;
                    }
                    String strA0q = HqD.A0q(threadSummary);
                    if (strValueOf != null) {
                        mapA12 = null;
                    } else {
                        mapA12 = null;
                    }
                    RpL.A02(rpLA0F, (String) null, mapA12);
                }
            } else {
                strValueOf = String.valueOf(HqA.A0e(threadSummary));
                if (K5C.A02(strValueOf)) {
                    strValueOf = null;
                }
                threadKey = threadSummary.A0c;
                if (threadKey != null) {
                    strA0j = 18m.A0j(threadKey);
                } else {
                    strA0j = null;
                }
                String strA0q2 = HqD.A0q(threadSummary);
                if (strValueOf != null || strA0j == null) {
                    mapA12 = null;
                } else {
                    mapA12 = 001.A12();
                    mapA12.put("group_id", strValueOf);
                    mapA12.put("community_id", strA0j);
                    mapA12.put("thread_id", strA0q2);
                }
                RpL.A02(rpLA0F, (String) null, mapA12);
            }
        }
        ThreadViewOnDemandBannerImplementation.A0F = quickPromotionDefinition;
        InterstitialTrigger interstitialTrigger3 = ThreadViewOnDemandBannerImplementation.A0B;
        if (interstitialTrigger3 == null) {
            csz.A0x("interstitialTrigger");
            throw 0S4.createAndThrow();
        }
        ThreadViewOnDemandBannerImplementation.A0C = interstitialTrigger3.A01;
        interfaceC0807Kpx.FLs(new 7lB(interfaceC0807Kpx, kpu, h5v, h5v2, (Boolean) null, boolValueOf, (Integer) null, str4, str5, str3, (Function0) null));
        String str6 = quickPromotionDefinition._promotionId;
        Long lA0Z2 = null;
        if (threadSummary == null) {
            String str7 = this.A04.A00;
            lA0Z = str7 != null ? 18l.A0Z(str7) : null;
            if (str6 != null) {
            }
            if (lA0Z != null || lA0Z2 == null) {
            }
            ((Jpq) 190.A03(116096)).A00(threadViewOnDemandBannerImplementation.A03, lA0Z.longValue(), lA0Z2.longValue(), 0L);
            return;
        }
        lA0Z = 4HW.A0q(threadSummary.A0e);
        if (str6 == null) {
            return;
        }
        lA0Z2 = 18l.A0Z(str6);
        if (lA0Z != null) {
        }
    }
}
