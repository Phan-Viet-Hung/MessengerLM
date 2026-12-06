package com.meta.metaai.imagine.creation.impl.data;

import X.04M;
import X.18k;
import X.1HI;
import X.5Bx;
import X.8Jm;
import X.C5139Mhe;
import X.M4F;
import X.Vuz;
import X.afs;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository$editImage$1", f = "ImagineEditRepository.kt", l = {115}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class ImagineEditRepository$editImage$1 extends Vuz implements fum {
    public final /* synthetic */ String $editPrompt;
    public final /* synthetic */ boolean $isMemuEditEnabled;
    public final /* synthetic */ ImagineGeneratedMedia $previousGeneratedMedia;
    public final /* synthetic */ List $promptPieceEntIds;
    public final /* synthetic */ boolean $startedWithMemuEdit;
    public int label;
    public final /* synthetic */ ImagineEditRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagineEditRepository$editImage$1(ImagineEditRepository imagineEditRepository, ImagineGeneratedMedia imagineGeneratedMedia, String str, List list, 5Bx r6, boolean z, boolean z2) {
        super(2, r6);
        this.this$0 = imagineEditRepository;
        this.$previousGeneratedMedia = imagineGeneratedMedia;
        this.$editPrompt = str;
        this.$startedWithMemuEdit = z;
        this.$isMemuEditEnabled = z2;
        this.$promptPieceEntIds = list;
    }

    public final 5Bx create(Object obj, 5Bx r10) {
        return new ImagineEditRepository$editImage$1(this.this$0, this.$previousGeneratedMedia, this.$editPrompt, this.$promptPieceEntIds, r10, this.$startedWithMemuEdit, this.$isMemuEditEnabled);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final Object invokeSuspend(Object obj) throws Exception {
        1HI r1 = 1HI.A02;
        int i = this.label;
        if (i == 0) {
            04M.A01(obj);
            ImagineNetworkService imagineNetworkService = this.this$0.A05;
            ImagineGeneratedMedia imagineGeneratedMedia = this.$previousGeneratedMedia;
            String str = this.$editPrompt;
            boolean z = this.$startedWithMemuEdit;
            boolean z2 = this.$isMemuEditEnabled;
            List list = this.$promptPieceEntIds;
            this.label = 1;
            obj = imagineNetworkService.A0D(imagineGeneratedMedia, str, list, this, z, z2);
            if (obj == r1) {
                return r1;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        8Jm r15 = (afs) obj;
        this.this$0.A02.A08("query_end");
        if (r15 instanceof 8Jm) {
            this.this$0.A0C(new C5139Mhe(null, (ImagineGeneratedMedia) r15.A00, this.$previousGeneratedMedia, this.$editPrompt, true, false), null);
        } else {
            if (!(r15 instanceof M4F)) {
                throw 18k.A1A();
            }
            ImagineEditRepository.A02(this.this$0, (ImagineError) ((M4F) r15).A00);
        }
        return Unit.INSTANCE;
    }
}
