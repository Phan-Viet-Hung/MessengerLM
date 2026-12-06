package X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import kotlin.Unit;

/* JADX INFO: renamed from: X.NPi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6637NPi extends Vuw implements 1X3 {
    public final /* synthetic */ boolean $isStickerCreation;
    public final /* synthetic */ NSE $permissionState;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ C3475Ltf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6637NPi(2Gk r2, NSE nse, C3475Ltf c3475Ltf, boolean z) {
        super(4);
        this.this$0 = c3475Ltf;
        this.$this_render = r2;
        this.$isStickerCreation = z;
        this.$permissionState = nse;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) obj;
        C5110MhA c5110MhA = (C5110MhA) obj2;
        int iA00 = 001.A00(obj3);
        int iA01 = 001.A00(obj4);
        boolean zA1U = 18m.A1U(imagineGeneratedMedia, c5110MhA);
        C3475Ltf c3475Ltf = this.this$0;
        C3475Ltf.A03(this.$this_render, this.$permissionState, c3475Ltf, imagineGeneratedMedia, c5110MhA, C6564NMm.A05(8), c3475Ltf.A0A, 8388659, zA1U ? 1 : 0, zA1U ? 1 : 0, iA00, iA01, zA1U, zA1U, !this.$isStickerCreation);
        return Unit.INSTANCE;
    }
}
