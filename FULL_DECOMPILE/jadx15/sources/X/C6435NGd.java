package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.mdcore.subscriptionservice.impl.MDCoreMessageListSubscriptionImpl;
import com.meta.metaai.imagine.service.ImagineEditCanvasNetworkService;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.task.topicsubscriptions.service.TopicSubscriptionsNetworkService;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NGd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6435NGd extends 5zr {
    public final int $t;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public final Object A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6435NGd(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A08 = obj;
    }

    public static Object A00(Object obj, C6435NGd c6435NGd) {
        c6435NGd.A07 = obj;
        c6435NGd.A01 |= Integer.MIN_VALUE;
        return c6435NGd.A08;
    }

    public static void A01(C6435NGd c6435NGd, int i) {
        c6435NGd.A04 = null;
        c6435NGd.A05 = null;
        c6435NGd.A06 = null;
        c6435NGd.A00 = i;
        c6435NGd.A01 = 1;
    }

    public final Object invokeSuspend(Object obj) {
        switch (this.$t) {
            case 0:
                return MDCoreMessageListSubscriptionImpl.A01((Oc8) null, (MDCoreMessageListSubscriptionImpl) A00(obj, this), this, (Function1) null);
            case TonePalette.NEUTRAL /* 1 */:
                return ((ImagineEditCanvasNetworkService) A00(obj, this)).A03(null, null, null, this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return ((ImagineNetworkService) A00(obj, this)).A09(null, null, null, this);
            case 3:
                return ((TopicSubscriptionsNetworkService) A00(obj, this)).A06(null, null, null, null, this);
            default:
                return ((TopicSubscriptionsNetworkService) A00(obj, this)).A05(null, null, null, this);
        }
    }
}
