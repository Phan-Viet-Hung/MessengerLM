package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mlo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5294Mlo {
    public static final ImagineCanvasParams A00(ImagineCanvasParams imagineCanvasParams) {
        if (imagineCanvasParams.A0N.length() != 0) {
            return imagineCanvasParams;
        }
        String strA0f = 18l.A0f();
        ImagineSource imagineSource = imagineCanvasParams.A06;
        String str = imagineCanvasParams.A0M;
        String str2 = imagineCanvasParams.A0B;
        String str3 = imagineCanvasParams.A0A;
        4So r1 = imagineCanvasParams.A02;
        MetaAILoggingParams metaAILoggingParams = imagineCanvasParams.A08;
        boolean z = imagineCanvasParams.A0X;
        boolean z2 = imagineCanvasParams.A0W;
        String str4 = imagineCanvasParams.A0O;
        String str5 = imagineCanvasParams.A0H;
        EnumC4081MBb enumC4081MBb = imagineCanvasParams.A07;
        boolean z3 = imagineCanvasParams.A0c;
        List list = imagineCanvasParams.A0Q;
        boolean z4 = imagineCanvasParams.A0U;
        Integer num = imagineCanvasParams.A09;
        String str6 = imagineCanvasParams.A0D;
        ImageAspectRatio imageAspectRatio = imagineCanvasParams.A04;
        ImageAspectRatio imageAspectRatio2 = imagineCanvasParams.A03;
        EnumC4100MBu enumC4100MBu = imagineCanvasParams.A05;
        boolean z5 = imagineCanvasParams.A0d;
        boolean z6 = imagineCanvasParams.A0e;
        boolean z7 = imagineCanvasParams.A0S;
        boolean z8 = imagineCanvasParams.A0Z;
        boolean z9 = imagineCanvasParams.A0a;
        boolean z10 = imagineCanvasParams.A0T;
        String str7 = imagineCanvasParams.A0E;
        boolean z11 = imagineCanvasParams.A0b;
        String str8 = imagineCanvasParams.A0F;
        boolean z12 = imagineCanvasParams.A0f;
        boolean z13 = imagineCanvasParams.A0g;
        float f = imagineCanvasParams.A00;
        String str9 = imagineCanvasParams.A0G;
        boolean z14 = imagineCanvasParams.A0Y;
        String str10 = imagineCanvasParams.A0K;
        String str11 = imagineCanvasParams.A0J;
        String str12 = imagineCanvasParams.A0L;
        String str13 = imagineCanvasParams.A0I;
        List list2 = imagineCanvasParams.A0R;
        boolean z15 = imagineCanvasParams.A0h;
        return new ImagineCanvasParams(r1, imageAspectRatio, imageAspectRatio2, enumC4100MBu, imagineSource, enumC4081MBb, metaAILoggingParams, num, str, str2, strA0f, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, imagineCanvasParams.A0P, imagineCanvasParams.A0C, list, list2, f, imagineCanvasParams.A01, z, z2, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14, z15, imagineCanvasParams.A0V);
    }

    public static final void A01(Context context, LifecycleOwner lifecycleOwner, NR6 nr6, NR6 nr7, InterfaceC6707NSb interfaceC6707NSb, ImagineEditCanvasParams imagineEditCanvasParams, NRZ nrz, NT7 nt7, Function1 function1) {
        ImagineEditCanvasParams imagineEditCanvasParams2 = imagineEditCanvasParams;
        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        4HX.A1P(context, imagineEditCanvasParams2, nt7);
        if (imagineEditCanvasParams2.A0F.length() == 0) {
            String strA0f = 18l.A0f();
            ImagineSource imagineSource = imagineEditCanvasParams2.A03;
            String str = imagineEditCanvasParams2.A0E;
            String str2 = imagineEditCanvasParams2.A06;
            String str3 = imagineEditCanvasParams2.A05;
            4So r2 = imagineEditCanvasParams2.A00;
            MetaAILoggingParams metaAILoggingParams = imagineEditCanvasParams2.A04;
            EditCanvasMediaParams editCanvasMediaParams = imagineEditCanvasParams2.A02;
            String str4 = imagineEditCanvasParams2.A0G;
            boolean z = imagineEditCanvasParams2.A0O;
            boolean z2 = imagineEditCanvasParams2.A0P;
            boolean z3 = imagineEditCanvasParams2.A0K;
            boolean z4 = imagineEditCanvasParams2.A0I;
            String str5 = imagineEditCanvasParams2.A07;
            boolean z5 = imagineEditCanvasParams2.A0N;
            String str6 = imagineEditCanvasParams2.A0A;
            boolean z6 = imagineEditCanvasParams2.A0Q;
            boolean z7 = imagineEditCanvasParams2.A0J;
            imagineEditCanvasParams2 = new ImagineEditCanvasParams(r2, imagineEditCanvasParams2.A01, editCanvasMediaParams, imagineSource, metaAILoggingParams, str, str2, strA0f, str3, str4, str5, str6, imagineEditCanvasParams2.A09, imagineEditCanvasParams2.A08, imagineEditCanvasParams2.A0C, imagineEditCanvasParams2.A0B, imagineEditCanvasParams2.A0D, z, z2, z3, z4, z5, z6, z7, imagineEditCanvasParams2.A0M, imagineEditCanvasParams2.A0H, imagineEditCanvasParams2.A0L);
        }
        C1612L7f c1612L7fA03 = C1612L7f.A03(nt7, 130);
        C1612L7f c1612L7f = new C1612L7f(131);
        C1618L7l c1618L7lA04 = C1618L7l.A04(function1, 130);
        C3916M4g c3916M4g = C3916M4g.A00;
        if (imagineEditCanvasParams2.A0K || imagineEditCanvasParams2.A00 == 4So.A02) {
            MVY.A00(context, nr6, interfaceC6707NSb, imagineEditCanvasParams2, nrz, c1618L7lA04, c1612L7fA03, c1612L7f);
            return;
        }
        if (lifecycleOwner == null) {
            Activity activityA00 = 1QE.A00(context);
            if (!(activityA00 instanceof LifecycleOwner) || (lifecycleOwner2 = (LifecycleOwner) activityA00) == null) {
                return;
            }
        }
        Context applicationContext = context.getApplicationContext();
        csz.A0t(applicationContext, "null cannot be cast to non-null type android.app.Application");
        MUC.A00((Application) applicationContext, lifecycleOwner2, interfaceC6707NSb, EnumC4132MDb.IMAGINE, new C6592NNp(6, context, nr7, nr6, interfaceC6707NSb, imagineEditCanvasParams2, nrz, c1618L7lA04, c1612L7fA03, c1612L7f));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:36:0x0254  */
    /* JADX WARN: Code duplicated, block: B:38:0x0263  */
    /* JADX WARN: Code duplicated, block: B:40:0x0267  */
    /* JADX WARN: Code duplicated, block: B:42:0x026e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0277  */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x0267, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.MGV, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51 */
    public static void A02(Context context, NR6 nr6, InterfaceC6707NSb interfaceC6707NSb, ImagineCreateParams imagineCreateParams, NT7 nt7, Function1 function1) {
        boolean z;
        boolean z2;
        Object obj;
        ImagineCreateParams imagineCreateParams2 = imagineCreateParams;
        MGY mgy = null;
        boolean zA1S = 18m.A1S(context, interfaceC6707NSb);
        String str = imagineCreateParams2.A0M;
        if (str == null || str.length() == 0) {
            String strA0f = 18l.A0f();
            ImagineSource imagineSource = imagineCreateParams2.A07;
            PromptParams promptParams = imagineCreateParams2.A0A;
            boolean z3 = imagineCreateParams2.A0U;
            boolean z4 = imagineCreateParams2.A0R;
            boolean z5 = imagineCreateParams2.A0X;
            boolean z6 = imagineCreateParams2.A0S;
            EnumC4100MBu enumC4100MBu = imagineCreateParams2.A05;
            ImageAspectRatio imageAspectRatio = imagineCreateParams2.A04;
            ImagineFeature imagineFeature = imagineCreateParams2.A06;
            String str2 = imagineCreateParams2.A0H;
            boolean z7 = imagineCreateParams2.A0T;
            4So r15 = imagineCreateParams2.A01;
            MetaAILoggingParams metaAILoggingParams = imagineCreateParams2.A0B;
            boolean z8 = imagineCreateParams2.A0V;
            boolean z9 = imagineCreateParams2.A0Z;
            imagineCreateParams2 = new ImagineCreateParams(r15, imagineCreateParams2.A02, imagineCreateParams2.A03, imageAspectRatio, enumC4100MBu, imagineFeature, imagineSource, imagineCreateParams2.A08, imagineCreateParams2.A09, promptParams, metaAILoggingParams, imagineCreateParams2.A0C, imagineCreateParams2.A0D, imagineCreateParams2.A0F, imagineCreateParams2.A0E, null, null, strA0f, str2, null, null, null, null, imagineCreateParams2.A00, z3, z4, z5, false, z6, z7, z8, zA1S, z9, false, false, false, false, false, false, false, false);
        }
        C1612L7f c1612L7fA03 = C1612L7f.A03(nt7, 134);
        C1612L7f c1612L7f = new C1612L7f(135);
        C3916M4g c3916M4g = C3916M4g.A00;
        if (18k.A1Y(1B2.A09(), 36318887701002309L)) {
            C1612L7f c1612L7fA04 = C1612L7f.A03(function1, 142);
            N31 n31 = new N31();
            n31.A00 = context;
            n31.A01 = interfaceC6707NSb;
            n31.A03 = imagineCreateParams2;
            n31.A06 = c1612L7fA03;
            n31.A05 = c1612L7f;
            n31.A04 = c1612L7fA04;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            obj = n31;
        } else {
            C1612L7f c1612L7fA05 = C1612L7f.A03(function1, 143);
            boolean z10 = false;
            C4022M8t c4022M8t = new C4022M8t(context, interfaceC6707NSb);
            c4022M8t.A0C = imagineCreateParams2;
            c4022M8t.A0O = c1612L7fA03;
            c4022M8t.A0N = c1612L7f;
            c4022M8t.A04 = nr6;
            c4022M8t.A0M = c1612L7fA05;
            c4022M8t.A00 = 16;
            c4022M8t.A0K = 0Rv.A00;
            c4022M8t.A05 = 1Y8.A0A("IMPLEMENTATION").A00;
            MetaAILoggingParams metaAILoggingParams2 = imagineCreateParams2.A0B;
            c4022M8t.A06 = AbstractC5255Mkh.A01(interfaceC6707NSb, imagineCreateParams2, AbstractC4531MTi.A00(interfaceC6707NSb, metaAILoggingParams2));
            ImagineSource imagineSource2 = imagineCreateParams2.A07;
            String str3 = imagineSource2.value;
            String str4 = imagineCreateParams2.A0M;
            String str5 = imagineCreateParams2.A0H;
            c4022M8t.A08 = new C5310MmB(str3, null, str4, str5);
            c4022M8t.A07 = new C5213Mjp(imagineCreateParams2);
            c4022M8t.A03 = new MZE();
            boolean z11 = imagineCreateParams2.A0S;
            MEJ mej = z11 ? MEJ.ForceDarkMode : MEJ.Default;
            c4022M8t.A01 = mej;
            c4022M8t.A09 = new MXC();
            c4022M8t.A0I = C5006MfF.A00;
            6wt r5 = AbstractC1600L6t.A0r();
            c4022M8t.A0J = r5;
            c4022M8t.A0W = r5.Aqe(MGU.A0p);
            boolean zAqe = r5.Aqe(MGU.A0o);
            c4022M8t.A0S = zAqe;
            String string = context.getString(2132029393);
            ImagineFeature imagineFeature2 = imagineCreateParams2.A06;
            ImagineFeature imagineFeature3 = ImagineFeature.STICKER_CREATION;
            C4357MMh c4357MMhA00 = 0;
            c4357MMhA00 = 0;
            c4022M8t.A0G = new C5341Mml(zAqe ? ANS.A0P(1Rt.A02, 2J6.A0d(16)) : null, mej, mgy, c4357MMhA00, string, imagineCreateParams2.A0D, c4357MMhA00, 1073716222, z10);
            boolean zA1Y = 18k.A1Y(1B2.A09(), 36318887700543550L);
            boolean zA1Y2 = 18k.A1Y(1B2.A09(), 36318887700478013L);
            if (!zA1Y) {
                z = zA1Y2;
            }
            c4022M8t.A0V = z;
            MediaEditParams mediaEditParams = imagineCreateParams2.A08;
            ImageAspectRatio imageAspectRatio2 = imagineCreateParams2.A04;
            c4022M8t.A0D = new ImagineEditParams(imagineCreateParams2.A01, imageAspectRatio2, imagineCreateParams2.A05, imagineFeature2, imagineSource2, mediaEditParams, imagineCreateParams2.A09, imagineCreateParams2.A0A, metaAILoggingParams2, imagineCreateParams2.A0C, null, null, str4, str5, imagineCreateParams2.A0R, imagineCreateParams2.A0V, false, false, z11, false, false);
            boolean zA05 = C5291Mlk.A00.A05(imagineCreateParams2);
            c4022M8t.A0U = zA05;
            c4022M8t.A0T = C5291Mlk.A01(zA05);
            c4022M8t.A0F = new MZd();
            ImagineCreateParams imagineCreateParams3 = c4022M8t.A0C;
            if (!imagineCreateParams3.A0e) {
                MetaAINuxRepository metaAINuxRepository = new MetaAINuxRepository(c4022M8t.A0E(), ((MmD) c4022M8t).A01);
                EnumC4132MDb enumC4132MDb = imagineCreateParams3.A0C;
                if (enumC4132MDb == null) {
                    int iOrdinal = imagineCreateParams3.A06.ordinal();
                    enumC4132MDb = (iOrdinal == 4 || iOrdinal == 3) ? EnumC4132MDb.IMAGINE_EDIT_BACKDROP : EnumC4132MDb.IMAGINE;
                }
                if (metaAINuxRepository.A00.getSharedPreferences("MetaAINuxImpressionCache", 0).getBoolean(MetaAINuxRepository.A01(enumC4132MDb), false)) {
                    if (18k.A1Y(1B2.A09(), 36319196937927251L)) {
                        if (imagineCreateParams2.A0X) {
                            z2 = C5340Mmk.A07(interfaceC6707NSb);
                        }
                        boolean zA1W = 001.A1W(imagineFeature2, imagineFeature3);
                        int i = z2 ? 16 : 8;
                        bsq bsqVar = ImagineNetworkService.A08;
                        c4357MMhA00 = AbstractC4512MSp.A00(new C5676Mtk(interfaceC6707NSb, imageAspectRatio2, imagineSource2, str4, i, z2, zA1W, 18k.A1Y(18k.A0Z(interfaceC6707NSb), 36318887700609087L), 18k.A1Y(18k.A0Z(interfaceC6707NSb), 36318887700674624L), 18k.A1Y(18k.A0Z(interfaceC6707NSb), 36318887701657676L)), interfaceC6707NSb, L82.A01(79));
                    }
                }
            } else if (18k.A1Y(1B2.A09(), 36319196937927251L)) {
                if (imagineCreateParams2.A0X) {
                    if (C5340Mmk.A07(interfaceC6707NSb)) {
                    }
                }
                boolean zA1W2 = 001.A1W(imagineFeature2, imagineFeature3);
                if (z2) {
                }
                bsq bsqVar2 = ImagineNetworkService.A08;
                c4357MMhA00 = AbstractC4512MSp.A00(new C5676Mtk(interfaceC6707NSb, imageAspectRatio2, imagineSource2, str4, i, z2, zA1W2, 18k.A1Y(18k.A0Z(interfaceC6707NSb), 36318887700609087L), 18k.A1Y(18k.A0Z(interfaceC6707NSb), 36318887700674624L), 18k.A1Y(18k.A0Z(interfaceC6707NSb), 36318887701657676L)), interfaceC6707NSb, L82.A01(79));
            }
            c4022M8t.A02 = c4357MMhA00;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            obj = c4022M8t;
        }
        InterfaceC6712NSg interfaceC6712NSg = (InterfaceC6712NSg) obj;
        MJR.A00 = interfaceC6712NSg;
        interfaceC6712NSg.E8U();
    }

    public static final void A03(Context context, NR6 nr6, InterfaceC6707NSb interfaceC6707NSb, ImagineMEmuParams imagineMEmuParams, NT7 nt7) {
        csz.A0n(context);
        csz.A0o(interfaceC6707NSb);
        1Y8.A0R(context, nr6, interfaceC6707NSb, imagineMEmuParams, C1612L7f.A03(nt7, 136));
    }

    public static /* synthetic */ void A04(Context context, InterfaceC6707NSb interfaceC6707NSb, ImagineCanvasParams imagineCanvasParams, NRZ nrz, NT7 nt7) {
        L82 l82A01 = L82.A01(127);
        ImagineCanvasParams imagineCanvasParamsA00 = A00(imagineCanvasParams);
        C1612L7f c1612L7fA03 = C1612L7f.A03(nt7, 132);
        C1612L7f c1612L7f = new C1612L7f(133);
        C1618L7l c1618L7lA04 = C1618L7l.A04(l82A01, 131);
        if (imagineCanvasParamsA00.A02 == 4So.A02 || imagineCanvasParamsA00.A0g) {
            AbstractC5301Mlw.A01(context, interfaceC6707NSb, imagineCanvasParamsA00, nrz, c1618L7lA04, c1612L7fA03, c1612L7f);
        } else {
            AbstractC5301Mlw.A03(context, interfaceC6707NSb, imagineCanvasParamsA00, new C6555NMd(5, context, interfaceC6707NSb, imagineCanvasParamsA00, nrz, c1618L7lA04, c1612L7fA03, c1612L7f));
        }
    }
}
