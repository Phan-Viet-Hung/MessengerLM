package com.meta.metaai.imagine.creation.impl.data;

import X.002;
import X.02y;
import X.04M;
import X.18k;
import X.1F0;
import X.1HI;
import X.5Bi;
import X.5Bx;
import X.C3963M6h;
import X.C4828McK;
import X.ComponentCallbacks2C5363Mn9;
import X.Vuz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository$generateImagesForRequests$1$1$1$1", f = "ImagineGenerationImageRepository.kt", l = {432, 438, 448}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class ImagineGenerationImageRepository$generateImagesForRequests$1$1$1$1 extends Vuz implements fum {
    public final /* synthetic */ 5Bi $$this$channelFlow;
    public final /* synthetic */ int $index;
    public final /* synthetic */ String $promptSubmissionEventId;
    public final /* synthetic */ C4828McK $request;
    public final /* synthetic */ boolean $shouldCacheResponse;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ ImagineGenerationImageRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagineGenerationImageRepository$generateImagesForRequests$1$1$1$1(ImagineGenerationImageRepository imagineGenerationImageRepository, C4828McK c4828McK, String str, 5Bx r5, 5Bi r6, int i, boolean z) {
        super(2, r5);
        this.this$0 = imagineGenerationImageRepository;
        this.$request = c4828McK;
        this.$$this$channelFlow = r6;
        this.$shouldCacheResponse = z;
        this.$promptSubmissionEventId = str;
        this.$index = i;
    }

    public final 5Bx create(Object obj, 5Bx r10) {
        return new ImagineGenerationImageRepository$generateImagesForRequests$1$1$1$1(this.this$0, this.$request, this.$promptSubmissionEventId, r10, this.$$this$channelFlow, this.$index, this.$shouldCacheResponse);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0038 A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        5Bi r4;
        02y r1;
        1HI r3 = 1HI.A02;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    04M.A01(obj);
                } else if (i != 3) {
                    throw 18k.A0i();
                }
            }
            04M.A01(obj);
            return Unit.INSTANCE;
        }
        04M.A01(obj);
        ComponentCallbacks2C5363Mn9 componentCallbacks2C5363Mn9 = this.this$0.A05;
        Object obj2 = componentCallbacks2C5363Mn9.A00.get(this.$request);
        if (obj2 != null) {
            r4 = this.$$this$channelFlow;
            r1 = 02y.A00(this.$request, obj2);
            this.L$0 = null;
            this.label = 1;
        } else {
            if (this.$shouldCacheResponse) {
                ComponentCallbacks2C5363Mn9 componentCallbacks2C5363Mn10 = this.this$0.A05;
                componentCallbacks2C5363Mn10.A00.put(this.$request, C3963M6h.A00);
            }
            ImagineGenerationImageRepository imagineGenerationImageRepository = this.this$0;
            C4828McK c4828McK = this.$request;
            String str = this.$promptSubmissionEventId;
            boolean z = c4828McK.A06;
            boolean zA0q = 002.A0q(this.$index, 1);
            boolean z2 = c4828McK.A05;
            this.L$0 = null;
            this.label = 2;
            obj = 1F0.A00(this, new ImagineGenerationImageRepository$generateSingleImage$2(imagineGenerationImageRepository, c4828McK, str, null, zA0q, z, z2));
            if (obj == r3) {
                return r3;
            }
        }
        if (r4.Fch(r1, this) == r3) {
            return r3;
        }
        return Unit.INSTANCE;
        if (this.$shouldCacheResponse) {
            ComponentCallbacks2C5363Mn9 componentCallbacks2C5363Mn11 = this.this$0.A05;
            componentCallbacks2C5363Mn11.A00.put(this.$request, obj);
        }
        r4 = this.$$this$channelFlow;
        r1 = 02y.A00(this.$request, obj);
        this.L$0 = null;
        this.L$1 = null;
        this.label = 3;
        if (r4.Fch(r1, this) == r3) {
            return r3;
        }
        return Unit.INSTANCE;
    }
}
