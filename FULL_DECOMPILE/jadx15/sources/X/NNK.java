package X;

import android.net.Uri;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNK extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNK(int i, int i2, Object obj, Object obj2, Object obj3) {
        super(1);
        this.$t = i2;
        this.A03 = obj3;
        this.A00 = i;
        this.A01 = obj;
        this.A02 = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x01c4  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        Uri uri;
        Uri uri2;
        Function1 function1;
        Object obj2;
        switch (this.$t) {
            case 0:
                MXO mxo = (MXO) obj;
                csz.A0n(mxo);
                boolean z2 = mxo.A01;
                9Ae r3 = (9Ae) this.A01;
                Sui sui = UwI.A01(r3).A02;
                csz.A0a(sui);
                sui.A07(r3, new NBQ(sui, r3, this.A00, z2));
                ((Uut) (z2 ? this.A03 : this.A02)).A05();
                return null;
            case TonePalette.NEUTRAL /* 1 */:
                1xS r8 = (1xS) obj;
                csz.A0q(r8, 0);
                AbstractC4281MJe abstractC4281MJe = (AbstractC4281MJe) r8.A01;
                boolean z3 = abstractC4281MJe instanceof C3826LzO;
                C2495Ld6 c2495Ld6 = z3 ? ((C3826LzO) abstractC4281MJe).A00 : null;
                C2511LdM c2511LdM = (C2511LdM) this.A02;
                if (c2511LdM.A06) {
                    z = r8.A00 == c2511LdM.A00;
                }
                C5158Mhx c5158Mhx = z3 ? ((C3826LzO) abstractC4281MJe).A01 : new C5158Mhx(null, null, null, null, false, false, true, false, false, false);
                C5158Mhx c5158Mhx2 = new C5158Mhx(c5158Mhx.A01, c5158Mhx.A02, c5158Mhx.A03, c5158Mhx.A00, z, c5158Mhx.A05, c5158Mhx.A06, c5158Mhx.A09, c5158Mhx.A08, c5158Mhx.A07);
                String str = c5158Mhx2.A01;
                if (str != null && (uri2 = Uri.parse(str)) != null) {
                    8fL.A02().FMZ(uri2, (2Qp) null, (Object) null, "AI_BOT_PREVIEW_PREFETCH");
                }
                String str2 = c5158Mhx2.A02;
                if (str2 != null && (uri = Uri.parse(str2)) != null) {
                    8fL.A02().FMZ(uri, (2Qp) null, (Object) null, "AI_BOT_PREVIEW_PREFETCH");
                }
                1Rt r13 = (1Rt) this.A01;
                C2991Llr c2991Llr = (C2991Llr) this.A03;
                MigColorScheme migColorScheme = c2991Llr.A02;
                int i = this.A00;
                boolean zA05 = AiBotImmersivePreviewTabViewModel.A05(c2991Llr.A01);
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = c2991Llr.A01;
                NIU niuA14 = AbstractC1600L6t.A14(aiBotImmersivePreviewTabViewModel, 9);
                Function0 function0 = c2991Llr.A04;
                Function0 function2 = c2991Llr.A03;
                NIU niuA15 = AbstractC1600L6t.A14(aiBotImmersivePreviewTabViewModel, 10);
                NIU niuA16 = AbstractC1600L6t.A14(aiBotImmersivePreviewTabViewModel, 11);
                C6571NMt c6571NMtA02 = C6571NMt.A02(c2495Ld6, r8, c2991Llr, 21);
                C6571NMt c6571NMtA03 = C6571NMt.A02(c2495Ld6, r8, c2991Llr, 22);
                csz.A0q(r13, 0);
                csz.A0o(migColorScheme);
                csz.A0k(function0);
                csz.A0l(function2);
                C3150LoQ c3150LoQ = new C3150LoQ();
                c3150LoQ.A01 = r13;
                c3150LoQ.A03 = migColorScheme;
                c3150LoQ.A02 = c2495Ld6;
                c3150LoQ.A04 = c5158Mhx2;
                c3150LoQ.A00 = i;
                c3150LoQ.A0C = zA05;
                c3150LoQ.A09 = niuA14;
                c3150LoQ.A06 = function0;
                c3150LoQ.A05 = function2;
                c3150LoQ.A08 = niuA15;
                c3150LoQ.A07 = niuA16;
                c3150LoQ.A0B = c6571NMtA02;
                c3150LoQ.A0A = c6571NMtA03;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3150LoQ;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Fv3.A1R((2Vu) this.A02, this.A00);
                function1 = ((C2851Ljb) this.A03).A03;
                obj2 = this.A01;
                break;
            case 3:
                1RE r9 = (1RE) obj;
                csz.A0q(r9, 0);
                QrA qrA = (QrA) this.A03;
                r9.A02(new QKl(qrA, 26), new Object[]{qrA.A0H});
                QrA.A06(qrA, r9);
                r9.A02(new QKl(qrA, 28), new Object[]{Boolean.valueOf(qrA.A0M), Boolean.valueOf(qrA.A0K)});
                r9.A02(new SYc(8), new Object[]{Unit.INSTANCE});
                int i2 = this.A00;
                Object obj3 = this.A01;
                r9.A02(new QKl(qrA, 27), new Object[]{Integer.valueOf(qrA.A00), qrA.A05});
                r9.A02(new YUj(i2, 3, qrA, obj3), new Object[]{qrA.A0E, Boolean.valueOf(qrA.A0N), Boolean.valueOf(qrA.A0Q), qrA.A04});
                r9.A02(new C6626NOx(i2, 0, obj3, qrA), 001.A1Z(qrA.A0D, qrA.A01));
                QrA.A05(qrA, r9);
                return Unit.INSTANCE;
            case 4:
                View view = (View) this.A02;
                View view2 = (View) this.A01;
                Interpolator interpolator = C1729LBx.A07;
                view.setAlpha(0.0f);
                view2.setAlpha(1.0f);
                C4686MZp c4686MZp = new C4686MZp();
                ViewPropertyAnimator duration = view.animate().alpha(1.0f).setDuration(500L);
                Interpolator interpolator2 = C1729LBx.A07;
                c4686MZp.A01.add(new C4648MXw(18r.A0L(new ViewPropertyAnimator[]{duration.setInterpolator(interpolator2), view2.animate().alpha(0.0f).setStartDelay(100L).setDuration(500L).setInterpolator(interpolator2)})));
                c4686MZp.A00();
                C1729LBx c1729LBx = (C1729LBx) this.A03;
                c1729LBx.A00 = this.A00;
                Function1 function3 = c1729LBx.A06;
                if (function3 != null) {
                    function3.invoke(obj);
                }
                return Unit.INSTANCE;
            case 5:
                C3550Lut c3550Lut = (C3550Lut) this.A03;
                ViewOutlineProvider viewOutlineProvider = C3550Lut.A08;
                AoM aoMA00 = AoL.A00(c3550Lut.A03);
                aoMA00.A05(c3550Lut.A01);
                AbstractC5256Mki.A02(aoMA00, this.A02);
                AbstractC4953MeN.A00(aoMA00, this.A00);
                String str3 = ((C4825McH) this.A01).A07;
                aoMA00.A09("url", str3);
                aoMA00.A03();
                function1 = c3550Lut.A06;
                obj2 = str3;
                break;
            default:
                C3550Lut c3550Lut2 = (C3550Lut) this.A03;
                ViewOutlineProvider viewOutlineProvider2 = C3550Lut.A08;
                AoM aoMA0u = AbstractC1601L6u.A0u(c3550Lut2.A03);
                aoMA0u.A05(c3550Lut2.A01);
                AbstractC5256Mki.A02(aoMA0u, this.A02);
                AbstractC4953MeN.A00(aoMA0u, this.A00);
                aoMA0u.A09("url", ((C4825McH) this.A01).A07);
                aoMA0u.A03();
                return Unit.INSTANCE;
        }
        function1.invoke(obj2);
        return Unit.INSTANCE;
    }
}
