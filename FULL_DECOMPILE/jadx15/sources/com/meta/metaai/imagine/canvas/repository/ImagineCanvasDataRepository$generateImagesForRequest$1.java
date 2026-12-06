package com.meta.metaai.imagine.canvas.repository;

import X.04M;
import X.18k;
import X.18l;
import X.1F0;
import X.1HI;
import X.1bk;
import X.1dx;
import X.5Bi;
import X.5Bx;
import X.7Br;
import X.AbstractC1603L6w;
import X.AbstractC1604L6x;
import X.AbstractC5342Mmm;
import X.C5687Mtv;
import X.C5688Mtw;
import X.C6351NCa;
import X.C6355NCe;
import X.FL3;
import X.MGL;
import X.MNU;
import X.MTK;
import X.MTL;
import X.MU1;
import X.NR9;
import X.QZ5;
import X.Scg;
import X.Vuz;
import X.csz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository$generateImagesForRequest$1", f = "ImagineCanvasDataRepository.kt", l = {661}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class ImagineCanvasDataRepository$generateImagesForRequest$1 extends Vuz implements fum {
    public final /* synthetic */ boolean $forceAnimateMode;
    public final /* synthetic */ int $numberOfImages;
    public final /* synthetic */ MNU $request;
    public final /* synthetic */ boolean $useStreaming;
    public final /* synthetic */ NR9 $voiceUploadResult;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ImagineCanvasDataRepository this$0;

    /* JADX INFO: renamed from: com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository$generateImagesForRequest$1$1, reason: invalid class name */
    @DebugMetadata(c = "com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository$generateImagesForRequest$1$1", f = "ImagineCanvasDataRepository.kt", l = {664, 691}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
    public final class AnonymousClass1 extends Vuz implements fum {
        public final /* synthetic */ 5Bi $$this$channelFlow;
        public final /* synthetic */ boolean $forceAnimateMode;
        public final /* synthetic */ int $numberOfImages;
        public final /* synthetic */ MNU $request;
        public final /* synthetic */ boolean $useStreaming;
        public final /* synthetic */ NR9 $voiceUploadResult;
        public Object L$0;
        public int label;
        public final /* synthetic */ ImagineCanvasDataRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NR9 nr9, MNU mnu, ImagineCanvasDataRepository imagineCanvasDataRepository, 5Bx r5, 5Bi r6, int i, boolean z, boolean z2) {
            super(2, r5);
            this.$useStreaming = z;
            this.this$0 = imagineCanvasDataRepository;
            this.$request = mnu;
            this.$numberOfImages = i;
            this.$voiceUploadResult = nr9;
            this.$forceAnimateMode = z2;
            this.$$this$channelFlow = r6;
        }

        public final 5Bx create(Object obj, 5Bx r11) {
            boolean z = this.$useStreaming;
            ImagineCanvasDataRepository imagineCanvasDataRepository = this.this$0;
            MNU mnu = this.$request;
            int i = this.$numberOfImages;
            return new AnonymousClass1(this.$voiceUploadResult, mnu, imagineCanvasDataRepository, r11, this.$$this$channelFlow, i, z, this.$forceAnimateMode);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0195 A[RETURN] */
        public final Object invokeSuspend(Object obj) throws Exception {
            Scg c6355NCe;
            C6351NCa c6351NCa;
            FL3 fl3;
            Object c6355NCe2 = obj;
            1HI r3 = 1HI.A02;
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    04M.A01(c6355NCe2);
                } else {
                    if (i != 2) {
                        throw 18k.A0i();
                    }
                    04M.A01(c6355NCe2);
                }
                return Unit.INSTANCE;
            }
            04M.A01(c6355NCe2);
            boolean z = this.$useStreaming;
            ImagineCanvasDataRepository imagineCanvasDataRepository = this.this$0;
            ImagineCanvasNetworkService imagineCanvasNetworkService = imagineCanvasDataRepository.A04;
            MNU mnu = this.$request;
            if (z) {
                String str = mnu.A01;
                boolean z2 = imagineCanvasDataRepository.A0A;
                ImageAspectRatio imageAspectRatio = imagineCanvasDataRepository.A03;
                String strA0f = 18l.A0f();
                int i2 = this.$numberOfImages;
                this.label = 1;
                String str2 = (imagineCanvasNetworkService.A07 ? MGL.MEMU : MGL.IMAGINE).value;
                QZ5 qz5 = new QZ5((1bk) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, str, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (List) null, (List) null, (DefaultConstructorMarker) null, 524286, 88);
                AbstractC5342Mmm.A0C(qz5, imageAspectRatio);
                qz5.A0F("intent", str2);
                qz5.A0E("num_images", 7Br.A0v(i2));
                AbstractC1603L6w.A1G(qz5, z2 ? 1 : 0);
                C5688Mtw c5688MtwA00 = MTL.A00();
                GraphQlQueryParamSet graphQlQueryParamSet = c5688MtwA00.A01;
                graphQlQueryParamSet.A01(qz5, "params");
                graphQlQueryParamSet.A06("surface", imagineCanvasNetworkService.A04);
                graphQlQueryParamSet.A06("surface_string_override", imagineCanvasNetworkService.A05);
                graphQlQueryParamSet.A06("gen_ai_prompt_submission_event_id", strA0f);
                1dx r9 = C5688Mtw.A00(c5688MtwA00);
                r9.setNetworkTimeoutSeconds(imagineCanvasNetworkService.A00);
                c6355NCe2 = new C6355NCe(imageAspectRatio, str, strA0f, MU1.A00(imagineCanvasNetworkService.A03.A00(str), r9), 3);
                if (c6355NCe2 == r3) {
                    return r3;
                }
            } else {
                String str3 = mnu.A01;
                boolean z3 = imagineCanvasDataRepository.A0A;
                ImageAspectRatio imageAspectRatio2 = imagineCanvasDataRepository.A03;
                String strA0f2 = 18l.A0f();
                int i3 = this.$numberOfImages;
                boolean z4 = this.$forceAnimateMode;
                csz.A0n(str3);
                String str4 = (imagineCanvasNetworkService.A07 ? MGL.MEMU : MGL.IMAGINE).value;
                QZ5 qz6 = new QZ5((1bk) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, str3, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (List) null, (List) null, (DefaultConstructorMarker) null, 524286, 88);
                AbstractC5342Mmm.A0C(qz6, imageAspectRatio2);
                qz6.A0F("intent", str4);
                qz6.A0E("num_images", Integer.valueOf(i3));
                AbstractC1603L6w.A1G(qz6, z3 ? 1 : 0);
                if (z4) {
                    qz6.A0F("intent", "PROMPT_TO_ANIMATE");
                }
                1bk r12 = AbstractC1604L6x.A0A(imagineCanvasNetworkService);
                AbstractC1604L6x.A0s(r12, imagineCanvasNetworkService);
                C5687Mtv c5687MtvA00 = MTK.A00();
                GraphQlQueryParamSet graphQlQueryParamSet2 = c5687MtvA00.A01;
                graphQlQueryParamSet2.A01(qz6, "params");
                graphQlQueryParamSet2.A01(r12, "entrypoint_params");
                graphQlQueryParamSet2.A06("surface", imagineCanvasNetworkService.A04);
                graphQlQueryParamSet2.A06("surface_string_override", imagineCanvasNetworkService.A05);
                graphQlQueryParamSet2.A06("gen_ai_prompt_submission_event_id", strA0f2);
                1dx r10 = C5687Mtv.A00(c5687MtvA00);
                r10.setNetworkTimeoutSeconds(imagineCanvasNetworkService.A00);
                c6355NCe = new C6355NCe(imageAspectRatio2, str3, strA0f2, MU1.A00(imagineCanvasNetworkService.A03.A00(str3), r10), 1);
            }
            c6351NCa = new C6351NCa(c6355NCe, 1);
            fl3 = new FL3(this.$$this$channelFlow, 7);
            this.L$0 = null;
            this.label = 2;
            if (c6351NCa.collect(fl3, this) == r3) {
                return r3;
            }
            return Unit.INSTANCE;
            c6355NCe = (Scg) c6355NCe2;
            c6351NCa = new C6351NCa(c6355NCe, 1);
            fl3 = new FL3(this.$$this$channelFlow, 7);
            this.L$0 = null;
            this.label = 2;
            if (c6351NCa.collect(fl3, this) == r3) {
                return r3;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagineCanvasDataRepository$generateImagesForRequest$1(NR9 nr9, MNU mnu, ImagineCanvasDataRepository imagineCanvasDataRepository, 5Bx r5, int i, boolean z, boolean z2) {
        super(2, r5);
        this.$useStreaming = z;
        this.this$0 = imagineCanvasDataRepository;
        this.$request = mnu;
        this.$numberOfImages = i;
        this.$voiceUploadResult = nr9;
        this.$forceAnimateMode = z2;
    }

    public final 5Bx create(Object obj, 5Bx r10) {
        boolean z = this.$useStreaming;
        ImagineCanvasDataRepository imagineCanvasDataRepository = this.this$0;
        ImagineCanvasDataRepository$generateImagesForRequest$1 imagineCanvasDataRepository$generateImagesForRequest$1 = new ImagineCanvasDataRepository$generateImagesForRequest$1(this.$voiceUploadResult, this.$request, imagineCanvasDataRepository, r10, this.$numberOfImages, z, this.$forceAnimateMode);
        imagineCanvasDataRepository$generateImagesForRequest$1.L$0 = obj;
        return imagineCanvasDataRepository$generateImagesForRequest$1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        5Bi r8 = (5Bi) this.L$0;
        1HI r2 = 1HI.A02;
        int i = this.label;
        if (i == 0) {
            04M.A01(obj);
            boolean z = this.$useStreaming;
            ImagineCanvasDataRepository imagineCanvasDataRepository = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$voiceUploadResult, this.$request, imagineCanvasDataRepository, null, r8, this.$numberOfImages, z, this.$forceAnimateMode);
            this.L$0 = null;
            this.label = 1;
            if (1F0.A00(this, anonymousClass1) == r2) {
                return r2;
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
