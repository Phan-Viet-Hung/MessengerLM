package com.meta.metaai.imagine.creation.impl.data;

import X.04M;
import X.0SF;
import X.0Up;
import X.18j;
import X.18k;
import X.1Eu;
import X.1G9;
import X.1HI;
import X.5Bx;
import X.5Oq;
import X.5zU;
import X.7Yu;
import X.8Jm;
import X.C3961M6f;
import X.C3962M6g;
import X.C4828McK;
import X.C5310MmB;
import X.M4F;
import X.MGL;
import X.NHd;
import X.NIA;
import X.Vuz;
import X.afs;
import X.csz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository$generateSingleImage$2", f = "ImagineGenerationImageRepository.kt", l = {597, 598}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class ImagineGenerationImageRepository$generateSingleImage$2 extends Vuz implements fum {
    public final /* synthetic */ boolean $isInitialRequest;
    public final /* synthetic */ boolean $isRegeneratingImage;
    public final /* synthetic */ String $promptSubmissionEventId;
    public final /* synthetic */ C4828McK $request;
    public final /* synthetic */ boolean $shouldLogForPerf;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ ImagineGenerationImageRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagineGenerationImageRepository$generateSingleImage$2(ImagineGenerationImageRepository imagineGenerationImageRepository, C4828McK c4828McK, String str, 5Bx r5, boolean z, boolean z2, boolean z3) {
        super(2, r5);
        this.$shouldLogForPerf = z;
        this.this$0 = imagineGenerationImageRepository;
        this.$request = c4828McK;
        this.$isRegeneratingImage = z2;
        this.$promptSubmissionEventId = str;
        this.$isInitialRequest = z3;
    }

    public final 5Bx create(Object obj, 5Bx r10) {
        boolean z = this.$shouldLogForPerf;
        ImagineGenerationImageRepository$generateSingleImage$2 imagineGenerationImageRepository$generateSingleImage$2 = new ImagineGenerationImageRepository$generateSingleImage$2(this.this$0, this.$request, this.$promptSubmissionEventId, r10, z, this.$isRegeneratingImage, this.$isInitialRequest);
        imagineGenerationImageRepository$generateSingleImage$2.L$0 = obj;
        return imagineGenerationImageRepository$generateSingleImage$2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    /* JADX WARN: Code duplicated, block: B:23:0x006d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:41:0x0130  */
    /* JADX WARN: Code duplicated, block: B:43:0x0134  */
    /* JADX WARN: Code duplicated, block: B:45:0x0138  */
    /* JADX WARN: Code duplicated, block: B:47:0x014c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0173  */
    /* JADX WARN: Code duplicated, block: B:52:0x0178  */
    public final Object invokeSuspend(Object obj) throws 0Up {
        5Oq r0;
        afs afsVar;
        8Jm r15;
        PromptSummaryData promptSummaryData;
        ImagineError imagineError;
        String strA00;
        String strA01;
        ImagineGeneratedMedia imagineGeneratedMediaA00;
        8Jm r16;
        5zU r6 = (5zU) this.L$0;
        1HI r5 = 1HI.A02;
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                r0 = (5Oq) this.L$2;
                04M.A01(obj);
            } else {
                if (i != 2) {
                    throw 18k.A0i();
                }
                afsVar = (afs) this.L$3;
                04M.A01(obj);
            }
            r15 = (afs) obj;
            if ((r15 instanceof 8Jm) || (r16 = r15) == null) {
                promptSummaryData = null;
            } else {
                promptSummaryData = (PromptSummaryData) r16.A00;
            }
            if (afsVar instanceof 8Jm) {
                if (this.$shouldLogForPerf) {
                    C5310MmB c5310MmB = this.this$0.A03;
                    ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) ((8Jm) afsVar).A00;
                    c5310MmB.A09("request_id", imagineGeneratedMedia.A0C);
                    this.this$0.A03.A09("response_id", imagineGeneratedMedia.A0D);
                }
                imagineGeneratedMediaA00 = (ImagineGeneratedMedia) ((8Jm) afsVar).A00;
                if (this.$request.A08 && promptSummaryData != null) {
                    imagineGeneratedMediaA00 = ImagineGeneratedMedia.A00(promptSummaryData, imagineGeneratedMediaA00, null, null, null, null, null, 8386559);
                }
                this.this$0.A03.A0B(imagineGeneratedMediaA00.A01 == MGL.MEMU, imagineGeneratedMediaA00.A0C);
                return new C3962M6g(imagineGeneratedMediaA00);
            }
            if (afsVar instanceof M4F) {
                throw 18k.A1A();
            }
            if (this.$shouldLogForPerf) {
                C5310MmB c5310MmB2 = this.this$0.A03;
                imagineError = (ImagineError) ((M4F) afsVar).A00;
                csz.A0n(imagineError);
                strA00 = imagineError.A00();
                if (strA00 != null) {
                    strA01 = 0SF.A0o(imagineError.A01(), ": ", strA00);
                } else {
                    strA01 = imagineError.A01();
                }
                c5310MmB2.A06(strA01);
                this.this$0.A03.A0B(false, null);
            }
            ImagineError imagineError2 = (ImagineError) ((M4F) afsVar).A00;
            csz.A0n(imagineError2);
            C3961M6f c3961M6f = new C3961M6f();
            c3961M6f.A00 = imagineError2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3961M6f;
        }
        04M.A01(obj);
        if (this.$shouldLogForPerf) {
            C5310MmB c5310MmB3 = this.this$0.A03;
            C5310MmB.A00(c5310MmB3).markerStart(325715894);
            C5310MmB.A00(c5310MmB3).markerPoint(325715894, "query_begin");
            c5310MmB3.A09("entry_point", c5310MmB3.A02);
            c5310MmB3.A09("meta_ai_entrypoint", c5310MmB3.A03);
            c5310MmB3.A09("surface_session_id", c5310MmB3.A04);
            c5310MmB3.A09("bottom_sheet_session_id", c5310MmB3.A01);
            this.this$0.A03.A09("suggested_prompt", String.valueOf(this.$request.A07));
            this.this$0.A03.A09("imagine_action", this.$isRegeneratingImage ? 18j.A00(1008) : "generate");
        }
        NHd nHd = new NHd(this.$request, this.this$0, this.$promptSubmissionEventId, null, 4, this.$isInitialRequest);
        1Eu r8 = 1Eu.A00;
        7Yu r7 = 1G9.A02(r8, nHd, r6);
        r0 = 1G9.A02(r8, NIA.A01(this.$request, this.this$0, null, 49), r6);
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = r0;
        this.label = 1;
        obj = r7.AQi(this);
        if (obj == r5) {
            return r5;
        }
        afsVar = (afs) obj;
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.L$3 = afsVar;
        this.label = 2;
        obj = r0.AQi(this);
        if (obj == r5) {
            return r5;
        }
        r15 = (afs) obj;
        if (r15 instanceof 8Jm) {
            promptSummaryData = null;
        } else {
            promptSummaryData = null;
        }
        if (afsVar instanceof 8Jm) {
            if (this.$shouldLogForPerf) {
                C5310MmB c5310MmB4 = this.this$0.A03;
                ImagineGeneratedMedia imagineGeneratedMedia2 = (ImagineGeneratedMedia) ((8Jm) afsVar).A00;
                c5310MmB4.A09("request_id", imagineGeneratedMedia2.A0C);
                this.this$0.A03.A09("response_id", imagineGeneratedMedia2.A0D);
            }
            imagineGeneratedMediaA00 = (ImagineGeneratedMedia) ((8Jm) afsVar).A00;
            if (this.$request.A08) {
                imagineGeneratedMediaA00 = ImagineGeneratedMedia.A00(promptSummaryData, imagineGeneratedMediaA00, null, null, null, null, null, 8386559);
            }
            this.this$0.A03.A0B(imagineGeneratedMediaA00.A01 == MGL.MEMU, imagineGeneratedMediaA00.A0C);
            return new C3962M6g(imagineGeneratedMediaA00);
        }
        if (afsVar instanceof M4F) {
            throw 18k.A1A();
        }
        if (this.$shouldLogForPerf) {
            C5310MmB c5310MmB5 = this.this$0.A03;
            imagineError = (ImagineError) ((M4F) afsVar).A00;
            csz.A0n(imagineError);
            strA00 = imagineError.A00();
            if (strA00 != null) {
                strA01 = 0SF.A0o(imagineError.A01(), ": ", strA00);
            } else {
                strA01 = imagineError.A01();
            }
            c5310MmB5.A06(strA01);
            this.this$0.A03.A0B(false, null);
        }
        ImagineError imagineError3 = (ImagineError) ((M4F) afsVar).A00;
        csz.A0n(imagineError3);
        C3961M6f c3961M6f2 = new C3961M6f();
        c3961M6f2.A00 = imagineError3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3961M6f2;
    }
}
