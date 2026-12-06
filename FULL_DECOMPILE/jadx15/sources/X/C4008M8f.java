package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.M8f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4008M8f extends AbstractC3907M3x {
    public static final String __redex_internal_original_name = "CanvasIcebreakersLauncherFragment";
    public 0A2 A00;
    public NRZ A01;
    public Function0 A02;
    public Function0 A03;
    public Function1 A04;
    public Function1 A05;
    public boolean A07;
    public boolean A08;
    public final 0V3 A0E = C1618L7l.A03(this, 157);
    public final 0V3 A0B = C1618L7l.A03(this, 153);
    public final 0V3 A0A = C1618L7l.A03(this, 152);
    public final MZd A09 = new MZd();
    public final 0V3 A0F = C1618L7l.A03(this, 159);
    public final 0V3 A0D = C1618L7l.A03(this, 154);
    public final 0V3 A0C = MU0.A00(C6567NMp.A08(144));
    public Function1 A06 = L82.A01(130);

    public static final C4008M8f A01(Fragment fragment) {
        C4008M8f c4008M8f;
        csz.A0n(fragment);
        Fragment fragment2 = fragment.mParentFragment;
        if (!(fragment2 instanceof C4008M8f) || (c4008M8f = (C4008M8f) fragment2) == null) {
            throw 001.A0Q("Parent fragment must be CanvasIcebreakersLauncherFragment");
        }
        return c4008M8f;
    }

    public static final void A02(C4008M8f c4008M8f, EnumC4081MBb enumC4081MBb, NT7 nt7, String str, String str2, String str3, String str4, List list) {
        U9o u9o;
        ImagineCanvasParams imagineCanvasParams;
        csz.A0o(enumC4081MBb);
        csz.A0i(list);
        if (c4008M8f.isAdded()) {
            C3916M4g c3916M4g = C3916M4g.A00;
            ImagineCanvasParams imagineCanvasParamsA0h = AbstractC1600L6t.A0h(c4008M8f.A0E);
            if (str2 != null) {
                Integer num = 0Rv.A00;
                u9o = null;
                ImagineSource imagineSource = imagineCanvasParamsA0h.A06;
                String str5 = imagineCanvasParamsA0h.A0M;
                String str6 = imagineCanvasParamsA0h.A0B;
                String str7 = imagineCanvasParamsA0h.A0N;
                String str8 = imagineCanvasParamsA0h.A0A;
                4So r0 = imagineCanvasParamsA0h.A02;
                MetaAILoggingParams metaAILoggingParams = imagineCanvasParamsA0h.A08;
                boolean z = imagineCanvasParamsA0h.A0X;
                boolean z2 = imagineCanvasParamsA0h.A0W;
                String str9 = imagineCanvasParamsA0h.A0O;
                List list2 = imagineCanvasParamsA0h.A0Q;
                boolean z3 = imagineCanvasParamsA0h.A0U;
                ImageAspectRatio imageAspectRatio = imagineCanvasParamsA0h.A04;
                ImageAspectRatio imageAspectRatio2 = imagineCanvasParamsA0h.A03;
                EnumC4100MBu enumC4100MBu = imagineCanvasParamsA0h.A05;
                boolean z4 = imagineCanvasParamsA0h.A0d;
                boolean z5 = imagineCanvasParamsA0h.A0e;
                boolean z6 = imagineCanvasParamsA0h.A0S;
                boolean z7 = imagineCanvasParamsA0h.A0Z;
                boolean z8 = imagineCanvasParamsA0h.A0a;
                boolean z9 = imagineCanvasParamsA0h.A0T;
                String str10 = imagineCanvasParamsA0h.A0E;
                boolean z10 = imagineCanvasParamsA0h.A0b;
                String str11 = imagineCanvasParamsA0h.A0F;
                boolean z11 = imagineCanvasParamsA0h.A0f;
                boolean z12 = imagineCanvasParamsA0h.A0g;
                float f = imagineCanvasParamsA0h.A00;
                String str12 = imagineCanvasParamsA0h.A0G;
                boolean z13 = imagineCanvasParamsA0h.A0Y;
                String str13 = imagineCanvasParamsA0h.A0K;
                String str14 = imagineCanvasParamsA0h.A0J;
                String str15 = imagineCanvasParamsA0h.A0L;
                String str16 = imagineCanvasParamsA0h.A0I;
                boolean z14 = imagineCanvasParamsA0h.A0h;
                imagineCanvasParams = new ImagineCanvasParams(r0, imageAspectRatio, imageAspectRatio2, enumC4100MBu, imagineSource, enumC4081MBb, metaAILoggingParams, num, str5, str6, str7, str8, str9, str, str2, str10, str11, str12, str13, str14, str15, str16, str4, imagineCanvasParamsA0h.A0C, list2, list, f, imagineCanvasParamsA0h.A01, z, z2, false, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14, imagineCanvasParamsA0h.A0V);
            } else {
                u9o = null;
                ImagineSource imagineSource2 = imagineCanvasParamsA0h.A06;
                String str17 = imagineCanvasParamsA0h.A0M;
                String str18 = imagineCanvasParamsA0h.A0B;
                String str19 = imagineCanvasParamsA0h.A0N;
                String str20 = imagineCanvasParamsA0h.A0A;
                4So r1 = imagineCanvasParamsA0h.A02;
                MetaAILoggingParams metaAILoggingParams2 = imagineCanvasParamsA0h.A08;
                boolean z15 = imagineCanvasParamsA0h.A0X;
                boolean z16 = imagineCanvasParamsA0h.A0W;
                String str21 = imagineCanvasParamsA0h.A0O;
                List list3 = imagineCanvasParamsA0h.A0Q;
                boolean z17 = imagineCanvasParamsA0h.A0U;
                Integer num2 = imagineCanvasParamsA0h.A09;
                String str22 = imagineCanvasParamsA0h.A0D;
                ImageAspectRatio imageAspectRatio3 = imagineCanvasParamsA0h.A04;
                ImageAspectRatio imageAspectRatio4 = imagineCanvasParamsA0h.A03;
                EnumC4100MBu enumC4100MBu2 = imagineCanvasParamsA0h.A05;
                boolean z18 = imagineCanvasParamsA0h.A0d;
                boolean z19 = imagineCanvasParamsA0h.A0e;
                boolean z20 = imagineCanvasParamsA0h.A0S;
                boolean z21 = imagineCanvasParamsA0h.A0Z;
                boolean z22 = imagineCanvasParamsA0h.A0a;
                boolean z23 = imagineCanvasParamsA0h.A0T;
                String str23 = imagineCanvasParamsA0h.A0E;
                boolean z24 = imagineCanvasParamsA0h.A0b;
                String str24 = imagineCanvasParamsA0h.A0F;
                boolean z25 = imagineCanvasParamsA0h.A0f;
                boolean z26 = imagineCanvasParamsA0h.A0g;
                float f2 = imagineCanvasParamsA0h.A00;
                String str25 = imagineCanvasParamsA0h.A0G;
                boolean z27 = imagineCanvasParamsA0h.A0Y;
                String str26 = imagineCanvasParamsA0h.A0K;
                String str27 = imagineCanvasParamsA0h.A0J;
                String str28 = imagineCanvasParamsA0h.A0L;
                List list4 = imagineCanvasParamsA0h.A0R;
                boolean z28 = imagineCanvasParamsA0h.A0h;
                imagineCanvasParams = new ImagineCanvasParams(r1, imageAspectRatio3, imageAspectRatio4, enumC4100MBu2, imagineSource2, enumC4081MBb, metaAILoggingParams2, num2, str17, str18, str19, str20, str21, str, str22, str23, str24, str25, str26, str27, str28, str3, str4, imagineCanvasParamsA0h.A0C, list3, list4, f2, imagineCanvasParamsA0h.A01, z15, z16, false, z17, z18, z19, z20, z21, z22, z23, z24, z25, z26, z27, z28, imagineCanvasParamsA0h.A0V);
            }
            NRZ nrz = c4008M8f.A01;
            if (nrz != null) {
                N4V n4v = (N4V) nrz;
                AbstractC5294Mlo.A04(c4008M8f.requireContext(), n4v.A00, imagineCanvasParams, n4v, nt7);
                return;
            }
            C6024MzY c6024MzYA0J = c4008M8f.A0J();
            if (c6024MzYA0J != null) {
                VNL vnl = VNL.A00;
                T1k t1k = T1k.A03;
                C6019MzT c6019MzTA00 = L7G.A00(c6024MzYA0J, imagineCanvasParams, C6570NMs.A00(imagineCanvasParams, c4008M8f, 15));
                c6024MzYA0J.A02.FOZ(c6019MzTA00, new Syn(AbstractC1648L8p.A00(u9o, u9o, u9o, u9o, u9o, vnl, c6019MzTA00, u9o, u9o, u9o, u9o), new Syl(t1k)));
            }
        }
    }

    public static final void A03(C4008M8f c4008M8f, ImagineVideoResponse.Success success, Integer num, Integer num2, Function1 function1) {
        ImagineVideoGeneration imagineVideoGeneration = success.A00;
        String str = imagineVideoGeneration.A06;
        String str2 = imagineVideoGeneration.A07;
        if (str2 == null && (str2 = imagineVideoGeneration.A05) == null) {
            str2 = "";
        }
        String str3 = imagineVideoGeneration.A09;
        MCF mcf = MCF.VIDEO;
        MGL mgl = MGL.IMAGINE;
        02y r17 = 4HX.A0v(Integer.valueOf(4HX.A05(num)), 4HW.A04(num2, -1));
        String str4 = imagineVideoGeneration.A05;
        if (str4 == null) {
            str4 = "";
        }
        C4840McX c4840McX = new C4840McX(null, null, mcf, mgl, str, str2, str3, null, null, null, null, str4, null, null, r17, false);
        if (AbstractC1600L6t.A0h(c4008M8f.A0E).A02 == 4So.A02) {
            function1.invoke(c4840McX);
        } else {
            c4008M8f.A0Q(new N33(Collections.singletonList(AbstractC4950MeK.A01(c4840McX, true)), 4NS.A0N()));
        }
    }

    @Override // X.AbstractC3907M3x
    public void A0O(Function0 function0) {
        if (isAdded()) {
            if (this.A08) {
                this.A08 = false;
            }
            super.A0O(C6570NMs.A00(function0, this, 14));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final void A0Q(Object obj) throws 0S4 {
        Function1 function1 = this.A05;
        if (function1 == null) {
            csz.A0x("onResult");
            throw 0S4.createAndThrow();
        }
        AbstractC1601L6u.A1X(function1, obj);
        if (AbstractC1600L6t.A0h(this.A0E).A0b) {
            A0F();
            C3916M4g c3916M4g = C3916M4g.A00;
        }
        A0O(null);
    }

    @Override // X.AbstractC1735LCe
    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(619680921);
        super.onCreate(bundle);
        this.A00 = 18l.A0Q().A0F(new C5471MqQ(this, 1), this, new 07x());
        05s.A08(1396698945, iA02);
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        C6024MzY c6024MzYA0J = A0J();
        if (c6024MzYA0J != null) {
            c6024MzYA0J.AAK((C6232N7k) this.A0C.getValue());
        }
        this.A0F.getValue();
        ((NTZ) this.A0D.getValue()).ED9();
        AbstractC5296Mlq.A04(this, M8G.class);
    }
}
