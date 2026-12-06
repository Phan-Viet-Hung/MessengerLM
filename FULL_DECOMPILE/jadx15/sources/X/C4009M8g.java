package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.M8g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4009M8g extends AbstractC3907M3x {
    public static final String __redex_internal_original_name = "InspirationLauncherFragment";
    public 0A2 A00;
    public NRZ A01;
    public Function0 A02;
    public Function1 A03;
    public Function1 A04;
    public final 0V3 A0B = C6556NMe.A01(this, 45);
    public final 0V3 A08 = C6556NMe.A01(this, 41);
    public final 0V3 A07 = C6556NMe.A01(this, 40);
    public final MZd A06 = new MZd();
    public final 0V3 A0C = C6556NMe.A01(this, 47);
    public final 0V3 A0A = C6556NMe.A01(this, 42);
    public final 0V3 A09 = MU0.A00(C6567NMp.A08(149));
    public Function1 A05 = L82.A01(131);

    public static final C4009M8g A01(Fragment fragment) {
        C4009M8g c4009M8g;
        csz.A0n(fragment);
        Fragment fragment2 = fragment.mParentFragment;
        if (!(fragment2 instanceof C4009M8g) || (c4009M8g = (C4009M8g) fragment2) == null) {
            throw 001.A0Q("Parent fragment must be InspirationLauncherFragment");
        }
        return c4009M8g;
    }

    public static final void A02(C4009M8g c4009M8g, EnumC4081MBb enumC4081MBb, NT7 nt7, String str, String str2, boolean z) {
        U9o u9o;
        ImagineCanvasParams imagineCanvasParams;
        csz.A0o(enumC4081MBb);
        ImagineCanvasParams imagineCanvasParamsA0h = AbstractC1600L6t.A0h(c4009M8g.A0B);
        if (str2 != null) {
            Integer num = 0Rv.A00;
            u9o = null;
            ImagineSource imagineSource = imagineCanvasParamsA0h.A06;
            String str3 = imagineCanvasParamsA0h.A0M;
            String str4 = imagineCanvasParamsA0h.A0B;
            String str5 = imagineCanvasParamsA0h.A0N;
            String str6 = imagineCanvasParamsA0h.A0A;
            4So r0 = imagineCanvasParamsA0h.A02;
            MetaAILoggingParams metaAILoggingParams = imagineCanvasParamsA0h.A08;
            boolean z2 = imagineCanvasParamsA0h.A0X;
            boolean z3 = imagineCanvasParamsA0h.A0W;
            String str7 = imagineCanvasParamsA0h.A0O;
            boolean z4 = imagineCanvasParamsA0h.A0c;
            List list = imagineCanvasParamsA0h.A0Q;
            boolean z5 = imagineCanvasParamsA0h.A0U;
            ImageAspectRatio imageAspectRatio = imagineCanvasParamsA0h.A04;
            ImageAspectRatio imageAspectRatio2 = imagineCanvasParamsA0h.A03;
            EnumC4100MBu enumC4100MBu = imagineCanvasParamsA0h.A05;
            boolean z6 = imagineCanvasParamsA0h.A0d;
            boolean z7 = imagineCanvasParamsA0h.A0e;
            boolean z8 = imagineCanvasParamsA0h.A0S;
            boolean z9 = imagineCanvasParamsA0h.A0Z;
            boolean z10 = imagineCanvasParamsA0h.A0a;
            boolean z11 = imagineCanvasParamsA0h.A0T;
            String str8 = imagineCanvasParamsA0h.A0E;
            boolean z12 = imagineCanvasParamsA0h.A0b;
            String str9 = imagineCanvasParamsA0h.A0F;
            boolean z13 = imagineCanvasParamsA0h.A0f;
            boolean z14 = imagineCanvasParamsA0h.A0g;
            float f = imagineCanvasParamsA0h.A00;
            String str10 = imagineCanvasParamsA0h.A0G;
            boolean z15 = imagineCanvasParamsA0h.A0Y;
            String str11 = imagineCanvasParamsA0h.A0K;
            String str12 = imagineCanvasParamsA0h.A0J;
            String str13 = imagineCanvasParamsA0h.A0L;
            String str14 = imagineCanvasParamsA0h.A0I;
            List list2 = imagineCanvasParamsA0h.A0R;
            boolean z16 = imagineCanvasParamsA0h.A0h;
            imagineCanvasParams = new ImagineCanvasParams(r0, imageAspectRatio, imageAspectRatio2, enumC4100MBu, imagineSource, enumC4081MBb, metaAILoggingParams, num, str3, str4, str5, str6, str7, str, str2, str8, str9, str10, str11, str12, str13, str14, imagineCanvasParamsA0h.A0P, imagineCanvasParamsA0h.A0C, list, list2, f, imagineCanvasParamsA0h.A01, z2, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14, z15, z16, imagineCanvasParamsA0h.A0V);
        } else {
            u9o = null;
            ImagineSource imagineSource2 = imagineCanvasParamsA0h.A06;
            String str15 = imagineCanvasParamsA0h.A0M;
            String str16 = imagineCanvasParamsA0h.A0B;
            String str17 = imagineCanvasParamsA0h.A0N;
            String str18 = imagineCanvasParamsA0h.A0A;
            4So r1 = imagineCanvasParamsA0h.A02;
            MetaAILoggingParams metaAILoggingParams2 = imagineCanvasParamsA0h.A08;
            boolean z17 = imagineCanvasParamsA0h.A0X;
            boolean z18 = imagineCanvasParamsA0h.A0W;
            String str19 = imagineCanvasParamsA0h.A0O;
            boolean z19 = imagineCanvasParamsA0h.A0c;
            List list3 = imagineCanvasParamsA0h.A0Q;
            boolean z20 = imagineCanvasParamsA0h.A0U;
            Integer num2 = imagineCanvasParamsA0h.A09;
            String str20 = imagineCanvasParamsA0h.A0D;
            ImageAspectRatio imageAspectRatio3 = imagineCanvasParamsA0h.A04;
            ImageAspectRatio imageAspectRatio4 = imagineCanvasParamsA0h.A03;
            EnumC4100MBu enumC4100MBu2 = imagineCanvasParamsA0h.A05;
            boolean z21 = imagineCanvasParamsA0h.A0d;
            boolean z22 = imagineCanvasParamsA0h.A0e;
            boolean z23 = imagineCanvasParamsA0h.A0Z;
            boolean z24 = imagineCanvasParamsA0h.A0a;
            boolean z25 = imagineCanvasParamsA0h.A0T;
            String str21 = imagineCanvasParamsA0h.A0E;
            boolean z26 = imagineCanvasParamsA0h.A0b;
            String str22 = imagineCanvasParamsA0h.A0F;
            boolean z27 = imagineCanvasParamsA0h.A0f;
            boolean z28 = imagineCanvasParamsA0h.A0g;
            float f2 = imagineCanvasParamsA0h.A00;
            String str23 = imagineCanvasParamsA0h.A0G;
            boolean z29 = imagineCanvasParamsA0h.A0Y;
            String str24 = imagineCanvasParamsA0h.A0K;
            String str25 = imagineCanvasParamsA0h.A0J;
            String str26 = imagineCanvasParamsA0h.A0L;
            String str27 = imagineCanvasParamsA0h.A0I;
            List list4 = imagineCanvasParamsA0h.A0R;
            boolean z30 = imagineCanvasParamsA0h.A0h;
            imagineCanvasParams = new ImagineCanvasParams(r1, imageAspectRatio3, imageAspectRatio4, enumC4100MBu2, imagineSource2, enumC4081MBb, metaAILoggingParams2, num2, str15, str16, str17, str18, str19, str, str20, str21, str22, str23, str24, str25, str26, str27, imagineCanvasParamsA0h.A0P, imagineCanvasParamsA0h.A0C, list3, list4, f2, imagineCanvasParamsA0h.A01, z17, z18, z19, z20, z21, z22, z, z23, z24, z25, z26, z27, z28, z29, z30, imagineCanvasParamsA0h.A0V);
        }
        NRZ nrz = c4009M8g.A01;
        if (nrz != null) {
            Context contextRequireContext = c4009M8g.requireContext();
            N4V n4v = (N4V) nrz;
            if (!imagineCanvasParams.A0c) {
                AbstractC5294Mlo.A04(contextRequireContext, n4v.A00, imagineCanvasParams, n4v, nt7);
                return;
            }
        }
        C6024MzY c6024MzYA0J = c4009M8g.A0J();
        if (c6024MzYA0J != null) {
            VNL vnl = VNL.A00;
            T1k t1k = T1k.A03;
            C6019MzT c6019MzTA00 = L7G.A00(c6024MzYA0J, imagineCanvasParams, C6570NMs.A00(imagineCanvasParams, c4009M8g, 19));
            c6024MzYA0J.A02.FOZ(c6019MzTA00, new Syn(AbstractC1648L8p.A00(u9o, u9o, u9o, u9o, u9o, vnl, c6019MzTA00, u9o, u9o, u9o, u9o), new Syl(t1k)));
        }
    }

    public static final void A03(C4009M8g c4009M8g, ImagineVideoResponse.Success success, Integer num, Integer num2, Function1 function1) {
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
        if (AbstractC1600L6t.A0h(c4009M8g.A0B).A02 == 4So.A02) {
            function1.invoke(c4840McX);
        } else {
            c4009M8g.A0Q(new N33(Collections.singletonList(AbstractC4950MeK.A01(c4840McX, true)), 4NS.A0N()));
        }
    }

    public final void A0Q(Object obj) {
        Function1 function1 = this.A04;
        if (function1 == null) {
            csz.A0x("onResult");
            throw 0S4.createAndThrow();
        }
        AbstractC1601L6u.A1X(function1, obj);
        A0O(null);
    }

    public final void A0R(String str, Function1 function1) {
        csz.A0q(function1, 1);
        EditCanvasMediaParams editCanvasMediaParams = new EditCanvasMediaParams(null, null, 0Rv.A0j, null, null, str, null, null, null, null, null, null, QJa.A00);
        0V3 r9 = this.A0B;
        ImagineSource imagineSource = AbstractC1600L6t.A0h(r9).A06;
        String str2 = AbstractC1600L6t.A0h(r9).A0N;
        4So r10 = AbstractC1600L6t.A0h(r9).A02;
        String str3 = AbstractC1600L6t.A0h(r9).A0O;
        boolean z = AbstractC1600L6t.A0h(r9).A0U;
        boolean z2 = AbstractC1600L6t.A0h(r9).A0e;
        boolean z3 = AbstractC1600L6t.A0h(r9).A0d;
        boolean z4 = AbstractC1600L6t.A0h(r9).A0b;
        String strA0f = 18l.A0f();
        ImagineEditCanvasParams imagineEditCanvasParams = new ImagineEditCanvasParams(r10, MEJ.Default, editCanvasMediaParams, imagineSource, new MetaAILoggingParams(EnumC4229MHe.MISC, r10, null, strA0f, str2, null, null, null, null, null, null, null, null, null), null, strA0f, str2, null, str3, null, null, null, null, null, null, null, z3, z2, false, z, false, true, false, z4, false, false);
        NRZ nrz = this.A01;
        if (nrz != null) {
            N4V n4v = (N4V) nrz;
            AbstractC5294Mlo.A01(requireContext(), null, null, null, n4v.A00, imagineEditCanvasParams, n4v, new N5A(this, function1, 5), L82.A01(126));
        }
    }

    @Override // X.AbstractC1735LCe
    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(-605297653);
        super.onCreate(bundle);
        this.A00 = 18l.A0Q().A0F(new C5471MqQ(this, 2), this, new 07x());
        05s.A08(-1644356920, iA02);
    }

    public void onResume() {
        int iA02 = 05s.A02(-1053052438);
        super.onResume();
        this.A0C.getValue();
        05s.A08(-2014677254, iA02);
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        C6024MzY c6024MzYA0J = A0J();
        if (c6024MzYA0J != null) {
            c6024MzYA0J.AAK((C6232N7k) this.A09.getValue());
        }
        this.A0C.getValue();
        ((NTZ) this.A0A.getValue()).ED9();
        AbstractC5296Mlq.A04(this, M8H.class);
    }
}
