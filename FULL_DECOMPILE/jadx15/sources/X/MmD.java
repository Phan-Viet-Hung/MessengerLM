package X;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import app.hushmessenger.extension.TonePalette;
import com.facebook.dsp.core.ColorData;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsBottomSheetTopSpan;
import com.meta.foa.cds.CdsOpenScreenConfig;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.shared.nux.model.MetaAINuxArgs;
import com.meta.metaai.shared.nux.model.MetaAINuxUiConfig;
import java.util.Collections;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Deprecated(message = "Use MetaAIIntentFragment instead and FoaFragment")
public abstract class MmD {
    public final Context A00;
    public final InterfaceC6707NSb A01;
    public final Yoq A02;
    public final 0V3 A03 = C6563NMl.A01(0Rv.A0C, this, 136);

    public MmD(Context context, InterfaceC6707NSb interfaceC6707NSb) {
        this.A00 = context;
        this.A01 = interfaceC6707NSb;
        1Rt r1 = null;
        this.A02 = Dhg.A11(new C5341Mml(r1, r1, r1, r1, "", r1, r1, 1073741822, false));
    }

    public static final void A0A(C4357MMh c4357MMh, MmD mmD, C5168Mi7 c5168Mi7, String str, Function1 function1) {
        C4718MaV c4718MaVA0I;
        C6209N6n c6209N6n;
        csz.A0q(c5168Mi7, 1);
        if (!A0D(mmD)) {
            A0B(c4357MMh, mmD, c5168Mi7, str, function1);
        } else {
            if (str.equals(mmD.A0I().A02()) || (c6209N6n = (c4718MaVA0I = mmD.A0I()).A03) == null) {
                return;
            }
            c6209N6n.A03(new NMW(c5168Mi7, c6209N6n, str, c4718MaVA0I.A04, C6568NMq.A01(c5168Mi7, c6209N6n, 2), C6615NOm.A04(C6615NOm.A04(function1, c4718MaVA0I, 107), c6209N6n, 106), C6612NOj.A03(c6209N6n, 100)));
            18l.A1V(true, c6209N6n.A06);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final void A0B(C4357MMh c4357MMh, MmD mmD, C5168Mi7 c5168Mi7, String str, Function1 function1) throws 0Up {
        boolean z;
        java.util.Map map;
        C4357MMh c4357MMh2;
        C4718MaV c4718MaVA0I = mmD.A0I();
        C6209N6n c6209N6n = c4718MaVA0I.A03;
        if (c6209N6n != null && c6209N6n.A00 != null) {
            throw 001.A0Q("Bottom sheet already launched! Use push to add new screen to bottom sheet or dismiss existing bottom sheet");
        }
        C6020MzU c6020MzU = new C6020MzU(c4718MaVA0I, 1);
        C6568NMq c6568NMqA01 = C6568NMq.A01(c5168Mi7, c4718MaVA0I, 3);
        NOT not = new NOT(c5168Mi7, c4718MaVA0I, str, function1);
        Vkp vkp = c5168Mi7.A06;
        U9o u9o = c5168Mi7.A0D ? U9o.A04 : U9o.A05;
        MEJ mej = c5168Mi7.A07;
        int i = c5168Mi7.A01;
        Integer num = c5168Mi7.A0A;
        T0l t0l = T0l.A04;
        CdsBottomSheetTopSpan.Dp dp = new CdsBottomSheetTopSpan.Dp();
        dp.A00 = 16;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins = new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0);
        CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour = c5168Mi7.A05;
        boolean z2 = c5168Mi7.A0F;
        ColorData colorData = c5168Mi7.A04;
        boolean z3 = c5168Mi7.A0H;
        ColorData colorData2 = c5168Mi7.A03;
        boolean z4 = c5168Mi7.A0E;
        T1k t1k = c5168Mi7.A02;
        Float f = c5168Mi7.A09;
        NR6 nr6 = c5168Mi7.A08;
        boolean z5 = c5168Mi7.A0I;
        Integer numValueOf = Integer.valueOf(i);
        Float fValueOf = Float.valueOf(16.0f);
        U9p u9p = T1o.A0b;
        T1n t1n = T1o.A0d;
        csz.A0o(mej);
        NSY nsyA00 = AbstractC4534MTl.A00(t1k, colorData, colorData2, cdsBottomSheetDimmingBehaviour, dp, u9p, bottomSheetMargins, t0l, t1n, u9o, vkp, c6020MzU, mej, nr6, null, fValueOf, null, f, null, numValueOf, num, true, z2, z4, z3, z5, false);
        Context context = c4718MaVA0I.A00;
        InterfaceC6707NSb interfaceC6707NSb = c4718MaVA0I.A02;
        N0V n0v = new N0V(mej, str, c6568NMqA01, not, C6612NOj.A03(c4718MaVA0I, 101));
        C6033Mzh c6033Mzh = c4357MMh != null ? new C6033Mzh(c4357MMh) : null;
        C6564NMm c6564NMmA05 = C6564NMm.A05(107);
        csz.A0q(context, 0);
        csz.A0q(interfaceC6707NSb, 1);
        if (c6033Mzh != null) {
            MKT mkt = (MKT) 1DJ.A06(interfaceC6707NSb, 131284);
            MN9 mn9 = new MN9();
            mn9.A01 = n0v;
            mn9.A00 = c6033Mzh;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            MX7 mx7 = mkt.A00;
            synchronized (mx7) {
                map = mx7.A00;
                c4357MMh2 = (C4357MMh) map.get(mn9);
            }
            if (c4357MMh2 == null) {
                c4357MMh2 = c6033Mzh.A00;
                synchronized (mx7) {
                    map.put(mn9, c4357MMh2);
                }
            }
            synchronized (c4357MMh2.A03) {
                5CQ r0 = c4357MMh2.A01;
                if (r0 != null) {
                    r0.cancel();
                }
                c4357MMh2.A01 = null;
                5Mf r4 = (5Mf) c4357MMh2.A06.invoke(c4357MMh2.A04);
                c4357MMh2.A05.invoke(r4);
                c4357MMh2.A01 = c4357MMh2.A00.Anl(new C5640MtA(c4357MMh2, 5), new C5648MtI(c4357MMh2, 10), r4, 1Ip.A01);
            }
            z = true;
        } else {
            z = false;
        }
        AbstractC4944MeE.A01(context, n0v, nsyA00, interfaceC6707NSb, c6564NMmA05, z);
    }

    public static final void A0C(MmD mmD, String str) {
        C6209N6n c6209N6n = mmD.A0I().A03;
        if (c6209N6n != null) {
            c6209N6n.A03(new C6553NMb(c6209N6n, str));
        }
    }

    public static boolean A0D(MmD mmD) {
        C6209N6n c6209N6n = mmD.A0I().A03;
        return (c6209N6n == null || c6209N6n.A00 == null) ? false : true;
    }

    public final Application A0E() {
        Context applicationContext = A0I().A00.getApplicationContext();
        csz.A0t(applicationContext, "null cannot be cast to non-null type android.app.Application");
        return (Application) applicationContext;
    }

    public final Fragment A0F() {
        InterfaceC7004NbZ interfaceC7004NbZ;
        C6209N6n c6209N6n = A0I().A03;
        if (c6209N6n == null || (interfaceC7004NbZ = c6209N6n.A00) == null) {
            return null;
        }
        return interfaceC7004NbZ.B1j();
    }

    public final Fragment A0G() {
        return C4718MaV.A00(A0I()).A00.B1j();
    }

    public final LifecycleCoroutineScope A0H() {
        return LifecycleOwnerKt.getLifecycleScope(C4718MaV.A00(A0I()).A00.B1j());
    }

    public final C4718MaV A0I() {
        return (C4718MaV) this.A03.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0086  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
    public void A0J() {
        String string;
        Context context;
        int i;
        T1k t1k;
        if (!(this instanceof C4020M8r)) {
            if (this instanceof AbstractC4025M8w) {
                AbstractC4025M8w abstractC4025M8w = (AbstractC4025M8w) this;
                abstractC4025M8w.A0V();
                abstractC4025M8w.A0W();
                A0B(null, abstractC4025M8w, abstractC4025M8w.A0R(), abstractC4025M8w.A0S(), abstractC4025M8w.A0T());
                return;
            }
            if (this instanceof C4021M8s) {
                C4021M8s c4021M8s = (C4021M8s) this;
                ImagineMEmuParams imagineMEmuParams = c4021M8s.A08;
                Integer num = imagineMEmuParams.A05;
                if (num != 0Rv.A0C) {
                    Mm8.A02(EnumC4244MHt.A0v, AbstractC1600L6t.A0k(c4021M8s.A0B));
                }
                VNK vnk = (imagineMEmuParams.A00 == EnumC4242MHr.A06 && num == 0Rv.A0Y) ? new VNK(0.9f, false) : T0C.A00;
                C5168Mi7 c5168Mi7 = c4021M8s.A09;
                MEJ mej = c5168Mi7.A07;
                int i2 = c5168Mi7.A01;
                Integer num2 = c5168Mi7.A0A;
                CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour = c5168Mi7.A05;
                Function0 function0 = c5168Mi7.A0B;
                T1k t1k2 = c5168Mi7.A00;
                boolean z = c5168Mi7.A0D;
                boolean z2 = c5168Mi7.A0F;
                boolean z3 = c5168Mi7.A0H;
                ColorData colorData = c5168Mi7.A04;
                ColorData colorData2 = c5168Mi7.A03;
                boolean z4 = c5168Mi7.A0E;
                A0A(null, c4021M8s, new C5168Mi7(t1k2, c5168Mi7.A02, colorData, colorData2, cdsBottomSheetDimmingBehaviour, (Vkp) vnk, mej, c5168Mi7.A08, c5168Mi7.A09, num2, function0, i2, false, z, z2, z3, z4, c5168Mi7.A0G, c5168Mi7.A0I), "MEmuLLoadingScreen", L82.A01(164));
                return;
            }
            if (this instanceof C4019M8q) {
                C4019M8q c4019M8q = (C4019M8q) this;
                if (c4019M8q.A04.A05 != 0Rv.A0C) {
                    Mm8.A02(EnumC4244MHt.A0v, AbstractC1600L6t.A0k(c4019M8q.A06));
                }
                A0A(null, c4019M8q, new C5168Mi7(null, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new Szl((Float) null, false, false), c4019M8q.A00, null, null, 0Rv.A0N, null, 48, false, false, false, false, false, true, false), "MEmuLLoadingScreen", L82.A01(163));
                return;
            }
            if (this instanceof C4018M8p) {
                A0A(null, this, new C5168Mi7(null, null, MUT.A00(this.A00, MGY.A3K), null, CdsBottomSheetDimmingBehaviour.Default.A00, new VNK(0.9f, false), MEJ.Default, null, null, 0Rv.A0N, null, 48, true, false, true, false, false, true, false), "FaceSwapNuxConsent", C6613NOk.A04(this, 96));
                return;
            }
            C4022M8t c4022M8t = (C4022M8t) this;
            C5213Mjp c5213Mjp = c4022M8t.A07;
            UserFlowLogger userFlowLogger = c5213Mjp.A01;
            long jGenerateNewFlowId = userFlowLogger.generateNewFlowId(131281062);
            c5213Mjp.A00 = jGenerateNewFlowId;
            userFlowLogger.flowStart(jGenerateNewFlowId, new UserFlowConfig("ImagineFlowLogger", false));
            ImagineCreateParams imagineCreateParams = c5213Mjp.A02;
            String strA01 = imagineCreateParams.A0L;
            ImagineSource imagineSource = imagineCreateParams.A07;
            if (imagineSource != ImagineSource.A02 || strA01 == null) {
                strA01 = AbstractC5295Mlp.A01(imagineSource);
            }
            UserFlowLogger userFlowLogger2 = c5213Mjp.A01;
            long j = c5213Mjp.A00;
            if (strA01 == null) {
                strA01 = "unknown";
            }
            userFlowLogger2.flowAnnotate(j, "surface", strA01);
            String str = imagineCreateParams.A0M;
            long j2 = c5213Mjp.A00;
            if (str == null) {
                str = "unknown";
            }
            userFlowLogger2.flowAnnotate(j2, "surface_session_id", str);
            userFlowLogger2.flowAnnotate(c5213Mjp.A00, "bottom_sheet_session_id", imagineCreateParams.A0H);
            c4022M8t.A0N(c4022M8t.A0G);
            MEJ mej2 = c4022M8t.A01;
            int i3 = c4022M8t.A00;
            Integer num3 = c4022M8t.A0K;
            boolean zA04 = C5340Mmk.A04();
            ColorData colorDataA00 = C5340Mmk.A04() ? MUT.A00(((MmD) c4022M8t).A00, MGY.A1t) : null;
            ColorData colorDataA01 = MUT.A00(((MmD) c4022M8t).A00, MGY.A1e);
            boolean z5 = c4022M8t.A0S;
            A0A(c4022M8t.A02, c4022M8t, new C5168Mi7(null, null, colorDataA00, colorDataA01, CdsBottomSheetDimmingBehaviour.Default.A00, new Szl((Float) null, false, false), mej2, c4022M8t.A04, null, num3, null, i3, false, false, zA04, false, z5, true, false), "ImagineLoadingScreen", L82.A01(138));
            return;
        }
        C4020M8r c4020M8r = (C4020M8r) this;
        MetaAINuxArgs metaAINuxArgs = c4020M8r.A02;
        MetaAINuxUiConfig metaAINuxUiConfig = metaAINuxArgs.A02;
        c4020M8r.A00 = metaAINuxUiConfig.A01 ? MEJ.ForceDarkMode : MEJ.Default;
        String str2 = metaAINuxUiConfig.A00;
        if (str2 == null) {
            str2 = c4020M8r.A04;
        }
        c4020M8r.A04 = str2;
        switch (metaAINuxArgs.A01.ordinal()) {
            case 0:
                context = ((MmD) c4020M8r).A00;
                i = 2132029407;
                string = context.getString(i);
                MEJ mej3 = c4020M8r.A00;
                MetaAINuxUiConfig metaAINuxUiConfig2 = metaAINuxArgs.A02;
                c4020M8r.A0N(LDZ.A04(mej3, string, metaAINuxUiConfig2.A04));
                MEJ mej4 = c4020M8r.A00;
                Context context2 = ((MmD) c4020M8r).A00;
                if (metaAINuxArgs.A0B) {
                    t1k = T1k.A04;
                } else {
                    t1k = null;
                }
                A0B(null, c4020M8r, LDZ.A03(context2, t1k, mej4, C6562NMk.A04(c4020M8r, 87), metaAINuxUiConfig2.A02), "MetaAINuxScreen", C6609NOg.A01(c4020M8r, 8));
                return;
            case TonePalette.NEUTRAL /* 1 */:
                context = ((MmD) c4020M8r).A00;
                i = 2132029734;
                string = context.getString(i);
                MEJ mej5 = c4020M8r.A00;
                MetaAINuxUiConfig metaAINuxUiConfig3 = metaAINuxArgs.A02;
                c4020M8r.A0N(LDZ.A04(mej5, string, metaAINuxUiConfig3.A04));
                MEJ mej6 = c4020M8r.A00;
                Context context3 = ((MmD) c4020M8r).A00;
                if (metaAINuxArgs.A0B) {
                    t1k = T1k.A04;
                } else {
                    t1k = null;
                }
                A0B(null, c4020M8r, LDZ.A03(context3, t1k, mej6, C6562NMk.A04(c4020M8r, 87), metaAINuxUiConfig3.A02), "MetaAINuxScreen", C6609NOg.A01(c4020M8r, 8));
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 6:
                context = ((MmD) c4020M8r).A00;
                i = 2132029982;
                string = context.getString(i);
                MEJ mej7 = c4020M8r.A00;
                MetaAINuxUiConfig metaAINuxUiConfig4 = metaAINuxArgs.A02;
                c4020M8r.A0N(LDZ.A04(mej7, string, metaAINuxUiConfig4.A04));
                MEJ mej8 = c4020M8r.A00;
                Context context4 = ((MmD) c4020M8r).A00;
                if (metaAINuxArgs.A0B) {
                    t1k = T1k.A04;
                } else {
                    t1k = null;
                }
                A0B(null, c4020M8r, LDZ.A03(context4, t1k, mej8, C6562NMk.A04(c4020M8r, 87), metaAINuxUiConfig4.A02), "MetaAINuxScreen", C6609NOg.A01(c4020M8r, 8));
                return;
            case 4:
                context = ((MmD) c4020M8r).A00;
                i = 2132029429;
                string = context.getString(i);
                MEJ mej9 = c4020M8r.A00;
                MetaAINuxUiConfig metaAINuxUiConfig5 = metaAINuxArgs.A02;
                c4020M8r.A0N(LDZ.A04(mej9, string, metaAINuxUiConfig5.A04));
                MEJ mej10 = c4020M8r.A00;
                Context context5 = ((MmD) c4020M8r).A00;
                if (metaAINuxArgs.A0B) {
                    t1k = T1k.A04;
                } else {
                    t1k = null;
                }
                A0B(null, c4020M8r, LDZ.A03(context5, t1k, mej10, C6562NMk.A04(c4020M8r, 87), metaAINuxUiConfig5.A02), "MetaAINuxScreen", C6609NOg.A01(c4020M8r, 8));
                return;
            case 5:
                context = ((MmD) c4020M8r).A00;
                i = 2132029421;
                string = context.getString(i);
                MEJ mej11 = c4020M8r.A00;
                MetaAINuxUiConfig metaAINuxUiConfig6 = metaAINuxArgs.A02;
                c4020M8r.A0N(LDZ.A04(mej11, string, metaAINuxUiConfig6.A04));
                MEJ mej12 = c4020M8r.A00;
                Context context6 = ((MmD) c4020M8r).A00;
                if (metaAINuxArgs.A0B) {
                    t1k = T1k.A04;
                } else {
                    t1k = null;
                }
                A0B(null, c4020M8r, LDZ.A03(context6, t1k, mej12, C6562NMk.A04(c4020M8r, 87), metaAINuxUiConfig6.A02), "MetaAINuxScreen", C6609NOg.A01(c4020M8r, 8));
                return;
            case 7:
            case 13:
            case 14:
            case 16:
            case 17:
            case 18:
                return;
            case 8:
                context = ((MmD) c4020M8r).A00;
                i = 2132029617;
                string = context.getString(i);
                MEJ mej13 = c4020M8r.A00;
                MetaAINuxUiConfig metaAINuxUiConfig7 = metaAINuxArgs.A02;
                c4020M8r.A0N(LDZ.A04(mej13, string, metaAINuxUiConfig7.A04));
                MEJ mej14 = c4020M8r.A00;
                Context context7 = ((MmD) c4020M8r).A00;
                if (metaAINuxArgs.A0B) {
                    t1k = T1k.A04;
                } else {
                    t1k = null;
                }
                A0B(null, c4020M8r, LDZ.A03(context7, t1k, mej14, C6562NMk.A04(c4020M8r, 87), metaAINuxUiConfig7.A02), "MetaAINuxScreen", C6609NOg.A01(c4020M8r, 8));
                return;
            case 9:
            case 12:
                context = ((MmD) c4020M8r).A00;
                i = 2132029935;
                string = context.getString(i);
                MEJ mej15 = c4020M8r.A00;
                MetaAINuxUiConfig metaAINuxUiConfig8 = metaAINuxArgs.A02;
                c4020M8r.A0N(LDZ.A04(mej15, string, metaAINuxUiConfig8.A04));
                MEJ mej16 = c4020M8r.A00;
                Context context8 = ((MmD) c4020M8r).A00;
                if (metaAINuxArgs.A0B) {
                    t1k = T1k.A04;
                } else {
                    t1k = null;
                }
                A0B(null, c4020M8r, LDZ.A03(context8, t1k, mej16, C6562NMk.A04(c4020M8r, 87), metaAINuxUiConfig8.A02), "MetaAINuxScreen", C6609NOg.A01(c4020M8r, 8));
                return;
            case 10:
                csz.A0n(((MmD) c4020M8r).A01);
                string = "";
                MEJ mej17 = c4020M8r.A00;
                MetaAINuxUiConfig metaAINuxUiConfig9 = metaAINuxArgs.A02;
                c4020M8r.A0N(LDZ.A04(mej17, string, metaAINuxUiConfig9.A04));
                MEJ mej18 = c4020M8r.A00;
                Context context9 = ((MmD) c4020M8r).A00;
                if (metaAINuxArgs.A0B) {
                    t1k = T1k.A04;
                } else {
                    t1k = null;
                }
                A0B(null, c4020M8r, LDZ.A03(context9, t1k, mej18, C6562NMk.A04(c4020M8r, 87), metaAINuxUiConfig9.A02), "MetaAINuxScreen", C6609NOg.A01(c4020M8r, 8));
                return;
            case 11:
                context = ((MmD) c4020M8r).A00;
                i = 2132019744;
                string = context.getString(i);
                MEJ mej19 = c4020M8r.A00;
                MetaAINuxUiConfig metaAINuxUiConfig10 = metaAINuxArgs.A02;
                c4020M8r.A0N(LDZ.A04(mej19, string, metaAINuxUiConfig10.A04));
                MEJ mej110 = c4020M8r.A00;
                Context context10 = ((MmD) c4020M8r).A00;
                if (metaAINuxArgs.A0B) {
                    t1k = T1k.A04;
                } else {
                    t1k = null;
                }
                A0B(null, c4020M8r, LDZ.A03(context10, t1k, mej110, C6562NMk.A04(c4020M8r, 87), metaAINuxUiConfig10.A02), "MetaAINuxScreen", C6609NOg.A01(c4020M8r, 8));
                return;
            case 15:
                csz.A0n(((MmD) c4020M8r).A01);
                string = "";
                MEJ mej111 = c4020M8r.A00;
                MetaAINuxUiConfig metaAINuxUiConfig11 = metaAINuxArgs.A02;
                c4020M8r.A0N(LDZ.A04(mej111, string, metaAINuxUiConfig11.A04));
                MEJ mej112 = c4020M8r.A00;
                Context context11 = ((MmD) c4020M8r).A00;
                if (metaAINuxArgs.A0B) {
                    t1k = T1k.A04;
                } else {
                    t1k = null;
                }
                A0B(null, c4020M8r, LDZ.A03(context11, t1k, mej112, C6562NMk.A04(c4020M8r, 87), metaAINuxUiConfig11.A02), "MetaAINuxScreen", C6609NOg.A01(c4020M8r, 8));
                return;
            default:
                throw 18k.A1A();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public void A0K() throws 0S4, 0Up {
        C5341Mml c5341Mml;
        EnumC4237MHm enumC4237MHm;
        5zU viewModelScope;
        fum fumVarA04;
        FragmentActivity activity;
        FragmentActivity activity2;
        07L r2;
        if (this instanceof C4020M8r) {
            C4020M8r c4020M8r = (C4020M8r) this;
            ViewModelStoreOwner viewModelStoreOwnerA01 = c4020M8r.A0I().A01();
            Application applicationA0E = c4020M8r.A0E();
            InterfaceC6707NSb interfaceC6707NSb = ((MmD) c4020M8r).A01;
            MetaAINuxArgs metaAINuxArgs = c4020M8r.A02;
            EnumC4132MDb enumC4132MDb = metaAINuxArgs.A01;
            String str = metaAINuxArgs.A05;
            String str2 = metaAINuxArgs.A06;
            MetaAILoggingParams metaAILoggingParams = metaAINuxArgs.A00;
            7HQ r6 = c4020M8r.A01;
            C3916M4g c3916M4g = C3916M4g.A00;
            boolean z = false;
            LDZ ldz = (LDZ) new ViewModelProvider(viewModelStoreOwnerA01, new C5519MrC(applicationA0E, interfaceC6707NSb, r6, metaAILoggingParams, enumC4132MDb, metaAINuxArgs.A03, str, str2, metaAINuxArgs.A04, 14336, metaAINuxArgs.A0A, z, z)).get(LDZ.class);
            c4020M8r.A03 = ldz;
            if (ldz != null) {
                ldz.A0F();
                NIF.A07(c4020M8r, c4020M8r.A0H(), 56);
                return;
            }
            csz.A0x("nuxViewModel");
        } else {
            if (this instanceof C4021M8s) {
                C4021M8s c4021M8s = (C4021M8s) this;
                AbstractC1600L6t.A0l(c4021M8s.A0C).A0E(c4021M8s.A08);
                LifecycleCoroutineScope lifecycleCoroutineScopeA0H = c4021M8s.A0H();
                3CK r0 = 1GE.A00;
                4Di r3 = 1vc.A00;
                c4021M8s.A01 = NIE.A05(c4021M8s, null, r3, lifecycleCoroutineScopeA0H, 80);
                c4021M8s.A03 = NIE.A05(c4021M8s, null, r3, c4021M8s.A0H(), 81);
                c4021M8s.A00 = NIE.A05(c4021M8s, null, r3, c4021M8s.A0H(), 82);
                c4021M8s.A02 = NIE.A05(c4021M8s, null, r3, c4021M8s.A0H(), 83);
                Fragment fragmentA0F = c4021M8s.A0F();
                if (fragmentA0F == null || (activity2 = fragmentA0F.getActivity()) == null || (r2 = activity2.CSy()) == null) {
                    return;
                }
                r2.A04(new LCP(c4021M8s, 3), fragmentA0F);
                return;
            }
            if (this instanceof C4019M8q) {
                C4019M8q c4019M8q = (C4019M8q) this;
                AbstractC1600L6t.A0l(c4019M8q.A07).A0E(c4019M8q.A04);
                LifecycleCoroutineScope lifecycleCoroutineScopeA0H2 = c4019M8q.A0H();
                3CK r1 = 1GE.A00;
                4Di r4 = 1vc.A00;
                c4019M8q.A0B = NIE.A05(c4019M8q, null, r4, lifecycleCoroutineScopeA0H2, 76);
                c4019M8q.A0D = NIE.A05(c4019M8q, null, r4, c4019M8q.A0H(), 77);
                c4019M8q.A0A = NIE.A05(c4019M8q, null, r4, c4019M8q.A0H(), 78);
                c4019M8q.A0C = NIE.A05(c4019M8q, null, r4, c4019M8q.A0H(), 79);
                return;
            }
            if (this instanceof C4018M8p) {
                return;
            }
            if (!(this instanceof C4022M8t)) {
                if (this instanceof C4024M8v) {
                    C4024M8v c4024M8v = (C4024M8v) this;
                    c4024M8v.A04 = c4024M8v.A00.A01(c4024M8v.A0I().A01(), c4024M8v.A02, c4024M8v.A05);
                    NIF.A07(c4024M8v, c4024M8v.A0H(), 52);
                    C4024M8v.A00(c4024M8v);
                    return;
                }
                C4023M8u c4023M8u = (C4023M8u) this;
                C4790Mbh c4790Mbh = c4023M8u.A01;
                InterfaceC6685NRf interfaceC6685NRf = c4790Mbh.A01.A00;
                if (c4790Mbh.A03) {
                    1Y8.A0A("IMPLEMENTATION");
                }
                M9I m9i = M9I.A00;
                if (interfaceC6685NRf instanceof N5F) {
                    Context context = ((MmD) c4023M8u).A00;
                    String strA0j = ((N5F) interfaceC6685NRf).A01;
                    if (strA0j.length() > 0) {
                        StringBuilder sbA0q = 001.A0q();
                        sbA0q.append((Object) Dhg.A0i(String.valueOf(strA0j.charAt(0))));
                        strA0j = 001.A0j(strA0j.substring(1), sbA0q);
                    }
                    String strA0x = 4HW.A0x(context, strA0j, 2132029359);
                    MGV mgv = MGV.A0d;
                    long jA08 = 2J6.A08();
                    MEJ mej = c4023M8u.A00;
                    MGY mgy = MGY.A1S;
                    Integer num = 0Rv.A00;
                    MGV mgv2 = MGV.A02;
                    C6607NOe c6607NOeA01 = C6607NOe.A01();
                    MGY mgy2 = MGY.A3b;
                    c5341Mml = new C5341Mml(null, null, null, null, mej, null, new C5161Mi0(7HS.A10, mgy2, null, null, null, mgv2, null, num, c6607NOeA01, 2132029188), m9i, mgy, MGY.A2d, null, mgv, strA0x, null, null, Collections.singletonList(new C4838McU(7HS.A13, mgy2, MGY.A2U, null, MGT.A0G, MGX.A1J, null, MGV.A0Y, null, num, context.getString(2132029193), L81.A0K(interfaceC6685NRf, c4023M8u, 48), true)), null, null, null, jA08, true, false, false, true, true, false, false, false, true, false);
                } else if (interfaceC6685NRf instanceof N5G) {
                    c5341Mml = new C5341Mml(null, null, null, null, MEJ.Default, null, new C5161Mi0(7HS.A10, MGY.A3b, null, null, null, MGV.A02, null, 0Rv.A00, C6607NOe.A01(), 2132029188), m9i, MGY.A1S, MGY.A2d, null, MGV.A0E, "", null, null, QJa.A00, null, null, null, 2J6.A06(), false, false, false, true, true, false, false, false, true, false);
                } else {
                    if (!(interfaceC6685NRf instanceof N5H)) {
                        throw 18k.A1A();
                    }
                    String string = ((MmD) c4023M8u).A00.getString(2132029590);
                    long jA09 = 2J6.A08();
                    c5341Mml = new C5341Mml(null, null, null, null, MEJ.Default, null, new C5161Mi0(7HS.A0k, MGY.A3b, null, null, null, MGV.A02, null, 0Rv.A00, C6607NOe.A01(), 2132029188), m9i, MGY.A1S, MGY.A2d, null, MGV.A0b, string, null, null, QJa.A00, null, null, null, jA09, false, false, false, true, true, false, false, false, true, false);
                }
                c4023M8u.A0N(c5341Mml);
                return;
            }
            C4022M8t c4022M8t = (C4022M8t) this;
            C5213Mjp.A00(c4022M8t.A07, "bottom_sheet_created");
            Fragment fragmentA0F2 = c4022M8t.A0F();
            c4022M8t.A0L = (fragmentA0F2 == null || (activity = fragmentA0F2.getActivity()) == null) ? null : 18k.A10(activity);
            InterfaceC7004NbZ interfaceC7004NbZ = C4718MaV.A00(c4022M8t.A0I()).A00;
            c4022M8t.A0R = interfaceC7004NbZ instanceof NTB ? new C4659MYh((NTB) interfaceC7004NbZ).A03 : new 39e(001.A0L());
            C4022M8t.A03(c4022M8t);
            C5178MiL c5178MiL = c4022M8t.A06;
            ImagineCreateParams imagineCreateParams = c5178MiL.A01;
            switch (imagineCreateParams.A06.ordinal()) {
                case 0:
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    enumC4237MHm = EnumC4237MHm.CREATE;
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                case 3:
                case 4:
                case 5:
                    enumC4237MHm = EnumC4237MHm.EDIT;
                    break;
                default:
                    throw 18k.A1A();
            }
            c5178MiL.A02.EDA(enumC4237MHm, AbstractC5295Mlp.A00(imagineCreateParams.A07), imagineCreateParams.A0L);
            C1746LCy c1746LCy = c4022M8t.A0A;
            if (c1746LCy != null) {
                ImagineCreateParams imagineCreateParams2 = c1746LCy.A0D;
                PromptParams promptParams = imagineCreateParams2.A0A;
                String str3 = promptParams != null ? promptParams.A01 : null;
                boolean zA0D = C1746LCy.A0D(c1746LCy, str3);
                if (!c1746LCy.A0m || ((str3 == null && !imagineCreateParams2.A0Q) || !(zA0D || imagineCreateParams2.A0Y))) {
                    C1746LCy.A06(c1746LCy, C3954M5t.A00);
                    if (!c1746LCy.A0m) {
                        return;
                    }
                    viewModelScope = ViewModelKt.getViewModelScope(c1746LCy);
                    fumVarA04 = NIE.A04(c1746LCy, null, 52);
                } else {
                    viewModelScope = ViewModelKt.getViewModelScope(c1746LCy);
                    fumVarA04 = new NIA(c1746LCy, null, 61);
                }
                1G9.A07(fumVarA04, viewModelScope);
                return;
            }
            AbstractC1600L6t.A1B();
        }
        throw 0S4.createAndThrow();
    }

    public final void A0L() {
        C4718MaV c4718MaVA0I = A0I();
        try {
            if (c4718MaVA0I.A04 != null) {
                c4718MaVA0I.A07.invoke(MCJ.PROGRAMMATIC);
            }
            C6209N6n c6209N6n = c4718MaVA0I.A03;
            if (c6209N6n != null) {
                c6209N6n.A03(C6563NMl.A03(c6209N6n, 143));
            }
            c4718MaVA0I.A04 = null;
        } catch (IllegalStateException unused) {
        } finally {
            c4718MaVA0I.A03 = null;
        }
    }

    public final void A0M() {
        if (A0D(this)) {
            C4718MaV.A00(A0I()).A02();
        }
    }

    public final void A0N(C5341Mml c5341Mml) {
        csz.A0n(c5341Mml);
        this.A02.Fpa(c5341Mml);
    }

    public final void A0O(Function1 function1) {
        C6209N6n c6209N6n = A0I().A03;
        if (c6209N6n != null) {
            C6209N6n.A01(c6209N6n, function1);
        }
    }

    public final void A0P(fum fumVar) {
        if (A0D(this)) {
            LifecycleCoroutineScope lifecycleCoroutineScopeA0H = A0H();
            3CK r0 = 1GE.A00;
            1G9.A06(1vc.A00, new NHo(fumVar, (5Bx) null, 18), lifecycleCoroutineScopeA0H);
        }
    }

    public final void A0Q(fum fumVar) {
        if (A0D(this)) {
            1G9.A07(new NHo(fumVar, this, null, 20), A0H());
        }
    }
}
