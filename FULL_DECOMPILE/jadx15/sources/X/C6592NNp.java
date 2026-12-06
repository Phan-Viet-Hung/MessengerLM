package X;

import android.content.Context;
import android.os.Handler;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.endtoend.EndToEnd;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMedia;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMediaType;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.shared.nux.model.MetaAINuxArgs;
import com.meta.metaai.shared.nux.model.MetaAINuxUiConfig;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NNp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6592NNp extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6592NNp(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
        super(1);
        this.$t = i;
        this.A00 = obj;
        this.A03 = obj4;
        this.A02 = obj5;
        this.A01 = obj2;
        this.A05 = obj6;
        this.A08 = obj8;
        this.A07 = obj9;
        this.A04 = obj3;
        this.A06 = obj7;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Fuk fuk;
        MsgrQuicksnapMedia msgrQuicksnapMedia;
        ImmutableSet immutableSet;
        switch (this.$t) {
            case 0:
                Gt6 gt6 = (Gt6) obj;
                csz.A0n(gt6);
                2np r11 = (2np) this.A07;
                int iA0C = AbstractC1602L6v.A0C(r11);
                int iA0C2 = AbstractC1602L6v.A0C((2np) this.A02);
                GZK gzk = (GZK) this.A08;
                long j = GZK.A0B;
                if (!gzk.A0A && iA0C2 > 0 && iA0C > iA0C2) {
                    2np r9 = (2np) this.A00;
                    r9.A03(true);
                    5uy r4 = (5uy) this.A06;
                    r4.A03(AbstractC1600L6t.A0Z(iA0C));
                    2Vu r12 = (2Vu) this.A01;
                    r12.A02(true);
                    r4.A02((7AO) this.A03, Fv4.A0d(iA0C2), new Hj0(iA0C2, 1, r9, this.A04, r11, r12));
                }
                ((2Vu) this.A05).A02(gt6.A00.A0O);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                1Jx r1 = (1Jx) obj;
                csz.A0n(r1);
                return Tkc.A04(r1, (Tkc) this.A08, (Taa) this.A05, ((ToU) this.A06).A0U, (List) this.A04, (Function1) this.A01, (Function1) this.A03, (fum) this.A00, (fum) this.A02);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                AjW ajW = (AjW) obj;
                csz.A0n(ajW);
                if ((!000.A00(87).equals(ajW.A00) || !((245) this.A07).A02((FbUserSession) this.A02)) && ((immutableSet = ajW.A02) == null || immutableSet.contains(this.A05))) {
                    ImmutableMap immutableMap = ajW.A01;
                    ((Handler) this.A03).post(new Pv1((FbUserSession) this.A02, (2Vu) this.A06, (33P) this.A08, immutableMap != null ? (JKp) immutableMap.get(this.A05) : null, (MigColorScheme) this.A00, (Long) this.A05, (1xf) this.A01, (7M1) this.A04));
                }
                break;
            case 3:
                CharSequence charSequence = (CharSequence) obj;
                csz.A0q(charSequence, 0);
                MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = (MsgrQuicksnapViewerFragment) this.A06;
                FbUserSession fbUserSession = msgrQuicksnapViewerFragment.A1C;
                Context contextRequireContext = msgrQuicksnapViewerFragment.requireContext();
                4nJ r13 = new 4nJ(msgrQuicksnapViewerFragment.requireContext());
                String str = msgrQuicksnapViewerFragment.A0h;
                String str2 = (String) ((1G5) this.A03).element;
                1G5 r10 = (1G5) this.A04;
                String str3 = (String) r10.element;
                long j2 = ((7M1) this.A05).element;
                Lc3 lc3 = (Lc3) this.A08;
                MsgrQuicksnapMediaType msgrQuicksnapMediaType = (lc3 == null || (msgrQuicksnapMedia = lc3.A01) == null) ? null : msgrQuicksnapMedia.A02;
                QmQ qmQ = (QmQ) this.A02;
                String str4 = qmQ.A06;
                String str5 = qmQ.A07;
                String str6 = qmQ.A05;
                String str7 = msgrQuicksnapViewerFragment.A1r().A0n;
                Rq0 rq0A1u = msgrQuicksnapViewerFragment.A1u();
                Qlr qlr = (Qlr) this.A00;
                Fuk fuk2 = Rrv.A00;
                RTr rTr = new RTr(msgrQuicksnapViewerFragment, qlr);
                RrD rrD = msgrQuicksnapViewerFragment.A0U;
                if (rrD == null || (fuk = rrD.A0G) == null) {
                    fuk = Rrv.A00;
                }
                1PX r3 = msgrQuicksnapViewerFragment.A1N;
                hVi hviA1v = msgrQuicksnapViewerFragment.A1v();
                boolean zA2E = msgrQuicksnapViewerFragment.A2E();
                LithoView lithoView = (LithoView) this.A01;
                ThreadKey threadKey = (ThreadKey) this.A07;
                return new H8I(contextRequireContext, fbUserSession, r3, lithoView, threadKey, rTr, (RGf) null, msgrQuicksnapMediaType, rq0A1u, hviA1v, r13, charSequence, str, str2, str3, str4, str5, str6, str7, new SXe(6, r10, msgrQuicksnapViewerFragment, qmQ, threadKey), new QMK(msgrQuicksnapViewerFragment, 103), (Function0) null, new QMK(msgrQuicksnapViewerFragment, 104), fuk, j2, zA2E, false, false, true);
            case 4:
                int iA00 = 001.A00(obj);
                if (!18m.A1b((Function0) this.A03)) {
                    C2451LcI c2451LcI = (C2451LcI) QJb.A13((List) this.A04, iA00);
                    if (c2451LcI != null) {
                        String str8 = c2451LcI.A02;
                        boolean zAreEqual = csz.areEqual(str8, Fv4.A0k(this.A02));
                        ((2np) this.A06).A00();
                        ANR.A1M(this.A01, str8);
                        if (!zAreEqual) {
                            AbstractC1600L6t.A1X(this.A07, str8);
                            ((C3170Lok) this.A08).A0C.invoke(c2451LcI, EnumC4073MAt.TAP);
                        }
                        ((62i) this.A00).A04(0Rv.A0Y, iA00, 0);
                    }
                } else {
                    4HW.A1R(this.A05);
                }
                break;
            case 5:
                Xg0 xg0 = (Xg0) this.A04;
                Object obj2 = this.A08;
                C1612L7f c1612L7fA03 = C1612L7f.A03(this.A03, 62);
                C1612L7f c1612L7fA04 = this.A05 == null ? null : C1612L7f.A03(this.A00, 63);
                C1612L7f c1612L7fA05 = this.A07 == null ? null : C1612L7f.A03(this.A02, 64);
                C1612L7f c1612L7fA06 = this.A06 != null ? C1612L7f.A03(this.A01, 65) : null;
                csz.A0n(obj2);
                xg0.A0D = obj2;
                xg0.A0I = c1612L7fA03;
                xg0.A0G = c1612L7fA06;
                Xg0.A08(xg0, c1612L7fA04, c1612L7fA05);
                return new Xr3(obj2, xg0, 12);
            default:
                if (001.A1V(obj) && !EndToEnd.isRunningEndToEndTest()) {
                    Context context = (Context) this.A00;
                    InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A03;
                    ImagineEditCanvasParams imagineEditCanvasParams = (ImagineEditCanvasParams) this.A02;
                    NR6 nr6 = (NR6) this.A01;
                    C1633L8a c1633L8a = new C1633L8a(13, context, this.A04, interfaceC6707NSb, imagineEditCanvasParams, this.A05, this.A06, this.A08, this.A07);
                    MetaAINuxUiConfig metaAINuxUiConfig = new MetaAINuxUiConfig(context.getString(2132029407), false, true, false, !Fv7.A0i().A0N(context, 85X.A00(), (Gqt) null).A03);
                    EnumC4132MDb enumC4132MDb = EnumC4132MDb.IMAGINE;
                    String string = imagineEditCanvasParams.A03.toString();
                    MetaAINuxArgs metaAINuxArgs = new MetaAINuxArgs(new MetaAILoggingParams(EnumC4229MHe.MISC, imagineEditCanvasParams.A00, null, imagineEditCanvasParams.A06, imagineEditCanvasParams.A0F, imagineEditCanvasParams.A05, string, null, null, null, null, null, null, null), enumC4132MDb, metaAINuxUiConfig, 0Rv.A00, string, imagineEditCanvasParams.A0E, null, false, false, false, false, false);
                    AbstractC4944MeE.A00(context, metaAINuxArgs, AbstractC5336Mmg.A06(null, CdsBottomSheetDimmingBehaviour.Default.A00, T1o.A0b, new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0), T0l.A04, T1o.A0d, T1o.A0e, new VNJ(0.75f, false), nr6, null, null, false), interfaceC6707NSb, C6570NMs.A00(metaAINuxArgs, c1633L8a, 68));
                } else {
                    MVY.A00((Context) this.A00, (NR6) this.A04, (InterfaceC6707NSb) this.A03, (ImagineEditCanvasParams) this.A02, (NRZ) this.A05, (Function0) this.A06, (Function1) this.A08, (Function1) this.A07);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
