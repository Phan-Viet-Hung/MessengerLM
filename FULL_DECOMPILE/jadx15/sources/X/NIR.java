package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NIR extends Vvj implements Function0 {
    public final int $t;

    /* JADX WARN: Illegal instructions before constructor call */
    public NIR(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        String str2;
        int i3;
        this.$t = i;
        switch (i) {
            case 0:
                cls = C1731LCa.class;
                str = "startDonutFlipAnimation(J)V";
                i2 = 0;
                str2 = "startDonutFlipAnimation";
                i3 = i2;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                cls = L9P.class;
                str = "removeFocusAndHideKeyboard()Z";
                i3 = 8;
                i2 = 0;
                str2 = "removeFocusAndHideKeyboard";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                cls = M8E.class;
                str = "closeContainer(Lkotlin/jvm/functions/Function0;)V";
                i2 = 0;
                str2 = "closeContainer";
                i3 = i2;
                break;
            default:
                cls = ImagineVideoViewModel.class;
                str = "uploadVideo(Ljava/io/File;)V";
                i2 = 0;
                str2 = "uploadVideo";
                i3 = i2;
                break;
        }
        super(i2, obj, cls, str2, str, i3);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                C1731LCa.A05((C1731LCa) ((Vvj) this).receiver, 0L);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                ((L9P) ((Vvj) this).receiver).A06();
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                M8E.A02((M8E) ((Vvj) this).receiver, null);
                break;
            default:
                ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) ((Vvj) this).receiver;
                ImagineVideoViewModel.A0B(imagineVideoViewModel, imagineVideoViewModel.A02);
                break;
        }
        return Unit.INSTANCE;
    }
}
