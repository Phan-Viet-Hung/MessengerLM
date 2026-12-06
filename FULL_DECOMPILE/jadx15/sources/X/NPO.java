package X;

import android.os.Handler;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPO extends Vuw implements fum {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPO(ImagineVideoViewModel imagineVideoViewModel) {
        super(2);
        this.$t = 2;
        this.A01 = imagineVideoViewModel;
        this.A02 = false;
        this.A00 = null;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        float f;
        float f2;
        ImagineVideoResponse.Success success;
        switch (this.$t) {
            case 0:
                Dhg.A1I(obj);
                int iA00 = 001.A00(obj2);
                if (this.A02) {
                    ((Handler) this.A01).post(new NAH((2Vu) this.A00, iA00));
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                float fA02 = 18k.A02(obj);
                float fA03 = 18k.A02(obj2);
                C3004Lm4 c3004Lm4 = (C3004Lm4) this.A01;
                int iA01 = 001.A00(c3004Lm4.A03.A03.A00);
                int i = c3004Lm4.A00;
                boolean z = this.A02;
                if (i <= 0) {
                    f = 0.0f;
                } else {
                    if (iA01 < 0) {
                        iA01 = 0;
                    } else if (iA01 > i) {
                        iA01 = i;
                    }
                    f = iA01 / i;
                }
                if (z) {
                    float f3 = i;
                    f2 = f3 - ((f3 - fA02) * f);
                } else {
                    f2 = fA02 * f;
                }
                View view = (View) Fv4.A0k(this.A00);
                if (view != null) {
                    view.drawableHotspotChanged(f2, fA03);
                }
                break;
            default:
                boolean zA1V = 001.A1V(obj);
                String str = (String) obj2;
                ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) this.A01;
                boolean z2 = this.A02;
                Function0 function0 = (Function0) this.A00;
                if (z2) {
                    C4852Mcj c4852Mcj = imagineVideoViewModel.A0F;
                    ImagineVideoResponse imagineVideoResponseA00 = c4852Mcj.A00();
                    if ((imagineVideoResponseA00 instanceof ImagineVideoResponse.Success) && (success = (ImagineVideoResponse.Success) imagineVideoResponseA00) != null) {
                        ImagineVideoGeneration imagineVideoGeneration = success.A00;
                        ImagineVideoGeneration imagineVideoGeneration2 = new ImagineVideoGeneration(imagineVideoGeneration.A02, imagineVideoGeneration.A03, imagineVideoGeneration.A06, imagineVideoGeneration.A04, imagineVideoGeneration.A08, imagineVideoGeneration.A05, imagineVideoGeneration.A09, str, imagineVideoGeneration.A01, imagineVideoGeneration.A00);
                        csz.A0n(imagineVideoGeneration2);
                        ImagineVideoResponse.Success success2 = new ImagineVideoResponse.Success();
                        success2.A00 = imagineVideoGeneration2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        synchronized (c4852Mcj) {
                            int i2 = c4852Mcj.A00;
                            if (i2 > 0) {
                                c4852Mcj.A01.set(i2 - 1, success2);
                            }
                            break;
                        }
                        if (((C5339Mmj) imagineVideoViewModel.A0R.getValue()).A0Q) {
                            while (!C5339Mmj.A0A(imagineVideoViewModel.A0P)) {
                            }
                        }
                    }
                } else {
                    imagineVideoViewModel.A06 = false;
                    C5109Mh9 c5109Mh9 = imagineVideoViewModel.A0H;
                    imagineVideoViewModel.A0I(C5109Mh9.A00(zA1V ? EnumC4097MBr.Success : EnumC4097MBr.Error, N0A.A00, c5109Mh9, c5109Mh9.A00.getString(zA1V ? 2132029482 : 2132029481), null, null, null));
                    C5236MkG c5236MkG = imagineVideoViewModel.A00;
                    if (c5236MkG != null) {
                        c5236MkG.A03(imagineVideoViewModel.A0B);
                        imagineVideoViewModel.A00 = null;
                    }
                }
                if (function0 != null) {
                    function0.invoke();
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPO(int i, Object obj, Object obj2, boolean z) {
        super(2);
        this.$t = i;
        this.A02 = z;
        this.A01 = obj;
        this.A00 = obj2;
    }
}
