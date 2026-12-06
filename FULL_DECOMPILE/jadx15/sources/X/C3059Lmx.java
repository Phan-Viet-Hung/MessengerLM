package X;

import com.meta.metaai.imagine.video.model.ImagineVideoPromptPiece;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lmx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3059Lmx extends 1NX {
    public 1Rt A00;
    public ImagineVideoPromptPiece A01;
    public ImagineVideoViewModel A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;
    public boolean A06;

    public 1Jx render(2Gk r8) {
        1Jx c3377Ls5;
        csz.A0q(r8, 0);
        r8.A09(-1347497638, 0);
        try {
            ImagineVideoViewModel imagineVideoViewModel = this.A02;
            C5339Mmj c5339Mmj = (C5339Mmj) 4a9.A01(r8, imagineVideoViewModel.A0R);
            r8.A07();
            if (c5339Mmj.A0i) {
                Function0 function0 = this.A04;
                Function0 function1 = this.A05;
                Function0 function2 = this.A03;
                20X r0 = 1Rt.A02;
                18m.A19(function0, function1, function2);
                c3377Ls5 = new C2968LlU();
                c3377Ls5.A01 = imagineVideoViewModel;
                c3377Ls5.A00 = r0;
                c3377Ls5.A03 = function0;
                c3377Ls5.A04 = function1;
                c3377Ls5.A02 = function2;
            } else if (this.A06) {
                ImagineVideoPromptPiece imagineVideoPromptPiece = this.A01;
                Function0 function3 = this.A04;
                Function0 function4 = this.A05;
                Function0 function5 = this.A03;
                1Rt r1 = this.A00;
                Fv8.A1R(imagineVideoPromptPiece, function3, function4, function5, r1);
                c3377Ls5 = new C3023LmN();
                c3377Ls5.A02 = imagineVideoViewModel;
                c3377Ls5.A01 = imagineVideoPromptPiece;
                c3377Ls5.A04 = function3;
                c3377Ls5.A05 = function4;
                c3377Ls5.A03 = function5;
                c3377Ls5.A00 = r1;
            } else {
                ImagineVideoPromptPiece imagineVideoPromptPiece2 = this.A01;
                Function0 function6 = this.A04;
                Function0 function7 = this.A05;
                Function0 function8 = this.A03;
                1Rt r2 = this.A00;
                Fv8.A1R(imagineVideoPromptPiece2, function6, function7, function8, r2);
                c3377Ls5 = new C3377Ls5();
                c3377Ls5.A02 = imagineVideoViewModel;
                c3377Ls5.A01 = imagineVideoPromptPiece2;
                c3377Ls5.A04 = function6;
                c3377Ls5.A05 = function7;
                c3377Ls5.A03 = function8;
                c3377Ls5.A00 = r2;
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3377Ls5;
        } catch (Throwable th) {
            r8.A07();
            throw th;
        }
    }
}
