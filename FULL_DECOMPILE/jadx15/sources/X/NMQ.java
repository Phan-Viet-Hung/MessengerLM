package X;

import android.content.Context;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.google.common.collect.ImmutableList;
import com.meta.foa.linklauncher.FoaLinkLauncher;
import com.meta.metaai.shared.consentnux.data.MAINuxPrivacyConfig;
import com.meta.metaai.shared.consentnux.data.MAITextWithEntitiesModel;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMQ extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMQ(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        super(0);
        this.$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A02 = obj4;
        this.A03 = obj3;
        this.A04 = str;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x036e  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0071 A[Catch: Exception -> 0x008c, TRY_LEAVE, TryCatch #0 {Exception -> 0x008c, blocks: (B:24:0x0071, B:29:0x0086, B:17:0x0056, B:23:0x006c, B:19:0x005c, B:25:0x0077, B:27:0x007f), top: B:123:0x0056, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x007f A[Catch: Exception -> 0x0085, TRY_LEAVE, TryCatch #3 {Exception -> 0x0085, blocks: (B:25:0x0077, B:27:0x007f), top: B:128:0x0077, outer: #0 }] */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        java.util.Map mapA06;
        86s r6;
        C4286MJj c4286MJj;
        MHQ mhq;
        MH3 mh3;
        gcK gck;
        MHI mhi;
        0K2 r2;
        String str;
        switch (this.$t) {
            case 0:
                if (((C3074LnC) this.A03).A00 == 0) {
                    List list = (List) this.A01;
                    LinkedHashSet linkedHashSetA1I = QJb.A1I(((java.util.Map) Fv3.A0w(this.A00)).keySet(), (HashSet) this.A02);
                    String str2 = this.A04;
                    csz.A0n(list);
                    csz.A0f(str2);
                    if (linkedHashSetA1I.contains(str2)) {
                        z = false;
                    } else {
                        int i = 0;
                        for (Object obj : list) {
                            if (!linkedHashSetA1I.contains(obj)) {
                                if (!str2.equals(obj)) {
                                    i++;
                                } else if (i == 0 || (i == 1 && !linkedHashSetA1I.isEmpty())) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            }
                        }
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case TonePalette.NEUTRAL /* 1 */:
                MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = (MsgrQuicksnapViewerFragment) this.A03;
                if (RpU.A04(msgrQuicksnapViewerFragment)) {
                    RZa rZa = (RZa) this.A01;
                    String str3 = this.A04;
                    RXB rxb = (RXB) this.A02;
                    if (rZa.A00(str3, rxb.A05)) {
                        msgrQuicksnapViewerFragment.A1s(rxb).A01((R6v) this.A00);
                    }
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                String str4 = this.A04;
                if (str4 == null || 39F.A0A(str4) == null) {
                    return null;
                }
                1xf r11 = new 1xf();
                Handler handler = (Handler) this.A01;
                2Vu r8 = (2Vu) this.A02;
                handler.postDelayed(new NBH(r8, str4, r11), 500L);
                Context contextA06 = Fv3.A06(this.A03);
                csz.A0q(contextA06, 1);
                7sV r9 = (7sV) 1FV.A01(contextA06, 114930);
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                2jP r4 = (2jP) 4HW.A0u(fbUserSession, 1, 147509);
                2jP.A01(r4, ImmutableList.of(18l.A0Z(str4))).A9h(new 39u(new C5772MvI(handler, fbUserSession, r8, r9, str4, r11), r4, 6), 1Ip.A01);
                return C1664L9f.A00(r11, handler, 66);
            case 3:
                2Vu r3 = (2Vu) this.A00;
                2Vu r1 = (2Vu) this.A03;
                String str5 = this.A04;
                NBK nbk = new NBK(r3, r1, str5);
                if (str5 != null) {
                    ((Handler) this.A01).postDelayed(nbk, this.A02 == null ? 0L : 350L);
                }
                return Fv3.A0K(new C1664L9f((Handler) this.A01, (Runnable) nbk, 146));
            case 4:
                MLF mlf = (MLF) this.A03;
                C5309Mm7 c5309Mm7 = (C5309Mm7) this.A01;
                NTK ntk = (NTK) this.A00;
                C6615NOm c6615NOmA04 = C6615NOm.A04(this.A02, mlf, 46);
                String str6 = this.A04;
                csz.A0n(mlf);
                csz.A0o(c5309Mm7);
                C2960LlM c2960LlM = new C2960LlM();
                c2960LlM.A00 = mlf;
                c2960LlM.A03 = c5309Mm7;
                c2960LlM.A04 = ntk;
                c2960LlM.A02 = c6615NOmA04;
                c2960LlM.A01 = str6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2960LlM;
            case 5:
                C4338MLj c4338MLjA00 = MUF.A00((InterfaceC6707NSb) this.A02);
                String str7 = c4338MLjA00.A07;
                if (str7 == null) {
                    str7 = this.A04;
                }
                String strA02 = c4338MLjA00.A06;
                if (strA02 == null) {
                    strA02 = C3916M4g.A02((AbstractC4297MJu) this.A00);
                }
                1D6 r5 = new 1D6();
                if (str7 != null) {
                    r5.put("source", str7);
                }
                if (strA02 != null) {
                    r5.put("quota_type", strA02);
                }
                mapA06 = r5.A06();
                if (mapA06.isEmpty()) {
                    mapA06 = null;
                }
                K1K k1k = (K1K) this.A01;
                r6 = 86s.A0G;
                k1k.A02(r6, 86t.A02, mapA06);
                c4286MJj = (C4286MJj) this.A03;
                mhq = MHQ.WELCOME_TOAST;
                mh3 = MH3.AURA;
                gck = null;
                mhi = MHI.IMPRESSION;
                r2 = c4286MJj.A00.A5Z(18j.A00(3198));
                if (r2.isSampled()) {
                    try {
                        r2.A7o(mhq, "surface");
                        r2.A7o(mhi, "event");
                        r2.A7o(mh3, "product_type");
                        r2.A7o(MH7.ENTRYPOINT, "stage");
                        r2.A7o(r6, "entrypoint");
                        r2.A8a("event_data", mapA06);
                        r2.A7o(gck, Yor.A00(29));
                        r2.EAs();
                    } catch (Exception e) {
                        0sS.A0E("FbSubsWaterfallEventLogger", 002.A0N("Failed to log subs_waterfall_event: ", e));
                    }
                    break;
                }
                return Unit.INSTANCE;
            case 6:
                C4338MLj c4338MLjA01 = MUF.A00((InterfaceC6707NSb) this.A02);
                String str8 = c4338MLjA01.A07;
                if (str8 == null) {
                    str8 = this.A04;
                }
                String strA03 = c4338MLjA01.A06;
                if (strA03 == null) {
                    strA03 = C3916M4g.A02((AbstractC4297MJu) this.A00);
                }
                1D6 r7 = new 1D6();
                if (str8 != null) {
                    r7.put("source", str8);
                }
                if (strA03 != null) {
                    r7.put("quota_type", strA03);
                }
                mapA06 = r7.A06();
                if (mapA06.isEmpty()) {
                    mapA06 = null;
                }
                K1K k1k2 = (K1K) this.A01;
                r6 = 86s.A0G;
                k1k2.A01(r6, 86t.A02, mapA06);
                c4286MJj = (C4286MJj) this.A03;
                mhq = MHQ.WELCOME_TOAST;
                mh3 = MH3.AURA;
                gck = gcK.A01;
                mhi = MHI.CLICK;
                r2 = c4286MJj.A00.A5Z(18j.A00(3198));
                if (r2.isSampled()) {
                    r2.A7o(mhq, "surface");
                    r2.A7o(mhi, "event");
                    r2.A7o(mh3, "product_type");
                    r2.A7o(MH7.ENTRYPOINT, "stage");
                    r2.A7o(r6, "entrypoint");
                    r2.A8a("event_data", mapA06);
                    r2.A7o(gck, Yor.A00(29));
                    r2.EAs();
                    break;
                }
                return Unit.INSTANCE;
            case 7:
                C5029Mfg c5029Mfg = (C5029Mfg) this.A01;
                N50.A01(C5029Mfg.A00(c5029Mfg), C5029Mfg.A01(c5029Mfg), (N50) c5029Mfg.A00, "meta_ai_nux_impression", null, null, 4NS.A0N());
                String str9 = this.A04;
                MAINuxPrivacyConfig mAINuxPrivacyConfig = (MAINuxPrivacyConfig) this.A02;
                String str10 = mAINuxPrivacyConfig.A03;
                if (str10 == null) {
                    str10 = "ROW";
                }
                MAITextWithEntitiesModel mAITextWithEntitiesModel = mAINuxPrivacyConfig.A01;
                if (mAITextWithEntitiesModel == null || (str = mAITextWithEntitiesModel.A00) == null) {
                    str = "";
                }
                String strA0w = 18k.A0w(new 1DG().B0k());
                csz.A0n(str9);
                9rw r10 = new 9rw();
                r10.A00 = str9;
                r10.A03 = str10;
                r10.A01 = "valid";
                r10.A05 = "MetaAIConsentNuxViewModel";
                r10.A04 = str;
                r10.A02 = strA0w;
                r10.A06 = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                1G9.A07(new C6445NHa(r10, this.A03, str9, null, 14), (5zU) this.A00);
                return Unit.INSTANCE;
            case 8:
                Context context = (Context) this.A01;
                FragmentActivity fragmentActivity = (FragmentActivity) this.A00;
                AbstractC6053N0b abstractC6053N0b = (AbstractC6053N0b) this.A02;
                Object obj2 = this.A03;
                String str11 = this.A04;
                4HX.A1P(context, abstractC6053N0b, str11);
                return 1Y8.A09(context, fragmentActivity, abstractC6053N0b, 3dy.A00(str11), C6612NOj.A03(obj2, 89));
            case 9:
                C5282Ml9 c5282Ml9 = (C5282Ml9) this.A03;
                MGO mgo = (MGO) this.A00;
                String str12 = this.A04;
                Object obj3 = this.A02;
                Function1 function1 = (Function1) this.A01;
                csz.A0g(function1);
                InterfaceC6707NSb interfaceC6707NSb = c5282Ml9.A07;
                C4338MLj c4338MLjA02 = MUF.A00(interfaceC6707NSb);
                c4338MLjA02.A03 = mgo != null ? mgo.name() : null;
                c4338MLjA02.A05 = str12;
                Function1 function2 = c5282Ml9.A0D;
                if (function2 != null) {
                    function2.invoke(obj3);
                }
                if (mgo != MGO.CONTINUE) {
                    if (str12 == null) {
                        0sS.A0F("QuotaToastUiController", "openCtaUrl failed, falling back to FXCAL Bloks");
                        if (!MUH.A00(c5282Ml9.A06, interfaceC6707NSb)) {
                            0sS.A0F("QuotaToastUiController", "FxCalSettingsLauncher also failed");
                        }
                    } else {
                        try {
                            if (str12.length() == 0) {
                                0sS.A0F("QuotaToastUiController", "openCtaUrl failed, falling back to FXCAL Bloks");
                                if (!MUH.A00(c5282Ml9.A06, interfaceC6707NSb)) {
                                    0sS.A0F("QuotaToastUiController", "FxCalSettingsLauncher also failed");
                                }
                            } else {
                                try {
                                    if (!FoaLinkLauncher.A00.A00(c5282Ml9.A06, interfaceC6707NSb, 0Rv.A0C, 0Rv.A02, str12)) {
                                        0sS.A0F("QuotaToastUiController", "openCtaUrl failed, falling back to FXCAL Bloks");
                                        try {
                                            if (!MUH.A00(c5282Ml9.A06, interfaceC6707NSb)) {
                                                0sS.A0F("QuotaToastUiController", "FxCalSettingsLauncher also failed");
                                            }
                                        } catch (Exception e2) {
                                            0sS.A0H("QuotaToastUiController", "Failed to launch FXCAL settings", e2);
                                        }
                                    }
                                } catch (Exception e3) {
                                    7Br.A1W("Failed to launch CTA URL: ", str12, e3, "QuotaToastUiController");
                                }
                            }
                        } catch (Exception e4) {
                            7Br.A1W("Navigation failed for CTA URL: ", str12, e4, "QuotaToastUiController");
                        }
                    }
                    break;
                }
                C5282Ml9.A02(c5282Ml9);
                18l.A1V(true, function1);
                return Unit.INSTANCE;
            default:
                return 1Y8.A09((Context) this.A02, (FragmentActivity) this.A00, (AbstractC6053N0b) this.A01, this.A04, C6609NOg.A01(this.A03, 41));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMQ(Context context, FragmentActivity fragmentActivity, M9A m9a) {
        super(0);
        this.$t = 10;
        this.A04 = 18j.A00(556);
        this.A02 = context;
        this.A00 = fragmentActivity;
        this.A01 = m9a;
        this.A03 = null;
    }
}
