package com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services;

import X.04M;
import X.18k;
import X.1HI;
import X.1ck;
import X.5Bi;
import X.5Bx;
import X.AbstractC1602L6v;
import X.C6351NCa;
import X.Vuz;
import X.fum;
import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1", f = "AiBotImmersivePreviewFetchService.kt", l = {370}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1 extends Vuz implements fum {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $endCursor;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $isPrefetch;
    public final /* synthetic */ String $sessionId;
    public final /* synthetic */ boolean $shouldPrefetchAudioUrls;
    public final /* synthetic */ boolean $useCache;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ AiBotImmersivePreviewFetchService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1(Context context, FbUserSession fbUserSession, AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService, String str, String str2, 5Bx r7, boolean z, boolean z2, boolean z3) {
        super(2, r7);
        this.this$0 = aiBotImmersivePreviewFetchService;
        this.$fbUserSession = fbUserSession;
        this.$sessionId = str;
        this.$endCursor = str2;
        this.$useCache = z;
        this.$isPrefetch = z2;
        this.$shouldPrefetchAudioUrls = z3;
        this.$context = context;
    }

    public final 5Bx create(Object obj, 5Bx r12) {
        AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = this.this$0;
        AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1 aiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1 = new AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1(this.$context, this.$fbUserSession, aiBotImmersivePreviewFetchService, this.$sessionId, this.$endCursor, r12, this.$useCache, this.$isPrefetch, this.$shouldPrefetchAudioUrls);
        aiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1.L$0 = obj;
        return aiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        5Bi r9 = (5Bi) this.L$0;
        1HI r1 = 1HI.A02;
        int i = this.label;
        if (i == 0) {
            04M.A01(obj);
            1ck r5 = AiBotImmersivePreviewFetchService.A00(this.$fbUserSession, this.this$0, this.$sessionId, this.$endCursor, this.$useCache, this.$isPrefetch);
            AbstractC1602L6v.A0n(AiBotImmersivePreviewFetchService.A01(this.this$0).A02).markerPoint(283774581, "graphql_query_start");
            AbstractC1602L6v.A0n(AiBotImmersivePreviewFetchService.A01(this.this$0).A02).markerPoint(283782262, "graphql_query_start");
            C6351NCa c6351NCaA02 = AiBotImmersivePreviewFetchService.A02(this.$fbUserSession, r5, this.this$0);
            String str = this.$endCursor;
            1 r4 = new 1(this.$context, this.$fbUserSession, this.this$0, str, r9, this.$shouldPrefetchAudioUrls);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (c6351NCaA02.collect(r4, this) == r1) {
                return r1;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        return Unit.INSTANCE;
    }
}
