package X;

import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.encryptedbackups.statemanager.otc.OneTapOtcXplatBridge;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.meta.hatch.api.HatchSession;
import com.meta.hatch.ui.chat.view.MuseActivity;
import com.meta.metaai.shared.map.raster.BaseFoaRasterMetaAIRichResponseMapViewProvider$applyImageMarkersInPlace$1;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NOy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6627NOy extends Vuw implements fum {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6627NOy(Object obj, Object obj2, String str, int i) {
        super(2);
        this.$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A02 = str;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        CallApi callApiB09;
        Function0 c6561NMj;
        String str;
        View viewFindViewWithTag;
        String str2;
        View viewFindViewWithTag2;
        java.util.Map map;
        switch (this.$t) {
            case 0:
                long jA04 = 001.A04(obj2);
                Uvj uvj = (Uvj) this.A01;
                uvj.A00.post(new VVo(uvj, (OneTapOtcXplatBridge) this.A00, this.A02, (String) obj, jA04));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                if (BW5.A0B(ANT.A0V((6Dc) this.A00))) {
                    String str3 = this.A02;
                    List list = 1wE.A0j;
                    Db7 db7 = (Db7) BZF.A01.invoke(str3);
                    if (db7 != null && (callApiB09 = db7.B09()) != null) {
                        callApiB09.end(1, "other_in_app_call_connected", true);
                        callApiB09.removeWhenEnded();
                    }
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                CZR czr = (CZR) obj;
                csz.A0n(czr);
                ((B7i) this.A01).A01(czr, (CZZ) obj2, (CZN) this.A00, this.A02);
                break;
            case 3:
                0T5 r5 = (0T5) obj;
                int iA00 = 001.A00(obj2);
                if (!r5.FrG(iA00 & 1, Dhj.A1D(iA00))) {
                    r5.Fug();
                } else {
                    MuseActivity.A05(r5, (HatchSession) this.A00, (MuseActivity) this.A01, this.A02, 0);
                }
                break;
            case 4:
                View view = (View) obj2;
                csz.A0n(obj);
                csz.A0o(view);
                C3691LxB c3691LxB = (C3691LxB) this.A01;
                if (c3691LxB.A04 != null && (viewFindViewWithTag = view.findViewWithTag((str = this.A02))) != null) {
                    1Y8.A0T(viewFindViewWithTag, (MQH) this.A00, c3691LxB.A05, str, c3691LxB.A07);
                }
                c6561NMj = new C6561NMj(this.A00, view, c3691LxB, this.A02, 13);
                return AbstractC1600L6t.A0a(c6561NMj);
            default:
                View view2 = (View) obj2;
                boolean zA1S = 18m.A1S(obj, view2);
                C3691LxB c3691LxB2 = (C3691LxB) this.A01;
                if (c3691LxB2.A08 != null && (viewFindViewWithTag2 = view2.findViewWithTag((str2 = this.A02))) != null) {
                    MQH mqh = (MQH) this.A00;
                    List list2 = c3691LxB2.A07;
                    if (!str2.equals("IMPLEMENTATION")) {
                        throw AbstractC1603L6w.A0j(str2);
                    }
                    M91 m91 = M91.A00;
                    csz.A0q(list2, zA1S ? 1 : 0);
                    csz.A0f(mqh);
                    C4331MLc c4331MLc = (C4331MLc) m91.A00.get(viewFindViewWithTag2);
                    if (c4331MLc != null && (map = mqh.A0H) != null && !map.isEmpty()) {
                        c4331MLc.A03 = map;
                        if (!c4331MLc.A02.isEmpty()) {
                            1G9.A07(new BaseFoaRasterMetaAIRichResponseMapViewProvider$applyImageMarkersInPlace$1(18l.A08(viewFindViewWithTag2), c4331MLc, c4331MLc.A01, list2, map, null, c4331MLc.A02.size(), -1), c4331MLc.A04);
                        }
                    }
                }
                c6561NMj = C6564NMm.A05(135);
                return AbstractC1600L6t.A0a(c6561NMj);
        }
        return Unit.INSTANCE;
    }
}
