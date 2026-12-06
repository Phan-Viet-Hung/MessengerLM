package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Handler;
import android.text.SpannedString;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fds.bottomsheet.FDSBottomSheet;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudiencePickerRow;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdk;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.devicestats.gen.BatteryStatsReader;
import com.facebook.rsys.devicestats.gen.DeviceStatsApi;
import com.facebook.rsys.mediastats.gen.MediaStatsApi;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import com.meta.metaai.shared.litho.ui.coreux.text.MetaAIRichTextComponentV2;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.shared.nux.model.MetaAINuxArgs;
import com.meta.metaai.shared.nux.model.MetaAINuxUiConfig;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8U extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L8U(1PS r2, C3539Lui c3539Lui, C2436Lbx c2436Lbx, java.util.Map map, int i) {
        super(1);
        this.$t = i;
        if (17 - i != 0) {
            this.A03 = c3539Lui;
            this.A02 = c2436Lbx;
            this.A00 = map;
        } else {
            this.A00 = map;
            this.A03 = c3539Lui;
            this.A02 = c2436Lbx;
        }
        this.A01 = r2;
    }

    public static L8U A00(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        return new L8U(i, obj, obj2, obj3, obj4);
    }

    public static void A01(L9P l9p, L9M l9m, 1RE r3, Object[] objArr, int i) {
        r3.A02(new L81(l9p, l9m, i), objArr);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:191:0x053b  */
    /* JADX WARN: Code duplicated, block: B:192:0x053e  */
    /* JADX WARN: Code duplicated, block: B:370:0x0bc1  */
    /* JADX WARN: Code duplicated, block: B:372:0x0bca  */
    /* JADX WARN: Code duplicated, block: B:374:0x0bd4  */
    /* JADX WARN: Code duplicated, block: B:376:0x0be1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:437:0x0eff  */
    /* JADX WARN: Code duplicated, block: B:440:0x0f09  */
    /* JADX WARN: Code duplicated, block: B:447:0x0f2b  */
    /* JADX WARN: Code duplicated, block: B:499:0x1034  */
    /* JADX WARN: Code duplicated, block: B:543:0x113c A[PHI: r8
      0x113c: PHI (r8v12 X.3DF) = (r8v52 X.3DF), (r8v14 X.3DF) binds: [B:540:0x1136, B:542:0x113a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:705:0x0f19 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:706:0x0f21 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:707:0x0f3c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:709:0x0f03 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:710:0x0f03 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:711:0x0f03 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:714:0x0f43 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x01ee  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4, 0Up {
        boolean z;
        Object objG0G;
        3DF r8;
        int iA00;
        float f;
        Object objG0G2;
        3DF r9;
        InterfaceC6722NSq interfaceC6722NSq;
        Object objG0G3;
        2Ib r10;
        2Gk r5;
        C4303MKa c4303MKa;
        List<AbstractC4347MLs> list;
        String str;
        C4713MaP c4713MaPA00;
        List list2;
        String strA00;
        Set set;
        Iterator it;
        Object next;
        NT9 nt9;
        fum fumVar;
        ImagineVideoResponse.Success success;
        ImagineVideoResponse.Success success2;
        NQF nqf;
        Context context;
        Object obj2;
        int i;
        L9C l9c;
        FrameLayout frameLayout;
        Activity activity;
        ViewGroup viewGroup;
        Object value;
        C5020MfT c5020MfT;
        java.util.Map map;
        02y r2;
        MYF myf;
        boolean z2;
        DeviceStatsApi deviceStatsApi;
        1RE r3;
        Object[] objArr;
        fum fumVarA02;
        C5480MqZ c5480MqZ;
        C2471Lcf c2471Lcf;
        2IM r0;
        Object next2;
        1R5 r1;
        Object obj3;
        2Vu r4;
        MBG mbg;
        Function1 function1;
        String str2;
        0Ko r6;
        switch (this.$t) {
            case 0:
                C3068Ln6 c3068Ln6 = (C3068Ln6) this.A03;
                RcF rcF = (RcF) ((1G5) this.A00).element;
                3mt r11 = (3mt) ANS.A0j(this.A02);
                2Vu r7 = (2Vu) this.A01;
                if (rcF != null) {
                    long jA00 = rcF.A00();
                    int i2 = (int) ((jA00 >>> 48) & 63);
                    if (i2 == 0) {
                        str2 = c3068Ln6.A06;
                        r6 = r11.A00;
                        if (r6 != null) {
                            r6.updateOverrideForParam(jA00, str2);
                        }
                    } else if (i2 == 1) {
                        boolean z3 = Boolean.parseBoolean(c3068Ln6.A06);
                        0Ko r12 = r11.A00;
                        if (r12 != null) {
                            r12.updateOverrideForParam(jA00, z3);
                        }
                    } else if (i2 == 2) {
                        long j = Long.parseLong(c3068Ln6.A06);
                        0Ko r13 = r11.A00;
                        if (r13 != null) {
                            r13.updateOverrideForParam(jA00, j);
                        }
                    } else if (i2 == 3 || i2 != 4) {
                        str2 = c3068Ln6.A06;
                        r6 = r11.A00;
                        if (r6 != null) {
                            r6.updateOverrideForParam(jA00, str2);
                        }
                    } else {
                        double d = Double.parseDouble(c3068Ln6.A06);
                        0Ko r14 = r11.A00;
                        if (r14 != null) {
                            r14.updateOverrideForParam(jA00, d);
                        }
                    }
                    r7.A04(C6610NOh.A03(r7, 84));
                    19I.A0H(c3068Ln6.A02);
                    0K2 r15 = 18l.A0G(c3068Ln6.A01).A5Z("dogfooding_assistant");
                    if (r15.isSampled()) {
                        r15.A9w("activity_type", "override_mobile_config");
                        r15.EAs();
                    }
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                2Gk r16 = (2Gk) this.A01;
                AbstractC3495Ltz abstractC3495Ltz = (AbstractC3495Ltz) this.A02;
                return AbstractC4462MQn.A00(abstractC3495Ltz.render(r16, (MM5) this.A00), abstractC3495Ltz.name);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(obj);
                AbstractC1828LGu abstractC1828LGu = (AbstractC1828LGu) this.A02;
                InterfaceC6752NTz interfaceC6752NTz = (InterfaceC6752NTz) 19I.A0F(abstractC1828LGu.A0B().A02);
                if (interfaceC6752NTz == null) {
                    return null;
                }
                C5077MgZ c5077MgZA00 = abstractC1828LGu.A01;
                if (c5077MgZA00 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                if (abstractC1828LGu.A06 && 1tf.A01(((LH3) abstractC1828LGu).A02.A0B)) {
                    c5077MgZA00 = bBM.A00(c5077MgZA00);
                }
                C4439MPo c4439MPo = (C4439MPo) this.A00;
                EnumC4250MHz enumC4250MHz = abstractC1828LGu.A03;
                if (enumC4250MHz == null) {
                    throw 001.A0Q("Required value was null.");
                }
                EnumC4248MHx enumC4248MHx = abstractC1828LGu.A02;
                if (enumC4248MHx == null) {
                    throw 001.A0Q("Required value was null.");
                }
                1PS r17 = ((LH3) abstractC1828LGu).A02;
                Drawable drawableA00 = AbstractC1828LGu.A00(r17.A04(), c5077MgZA00, interfaceC6752NTz, enumC4248MHx, enumC4250MHz, c4439MPo, (1kA) this.A01, abstractC1828LGu);
                2Ib r18 = 2IW.A00(r17);
                AbstractC1602L6v.A1B(drawableA00, ImageView.ScaleType.CENTER, r18, true);
                r18.A0R(0.0f);
                r18.A0Q(0.0f);
                EnumC4248MHx enumC4248MHx2 = abstractC1828LGu.A02;
                if (enumC4248MHx2 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                r18.A0f(enumC4248MHx2.mSizeDp + 0.0f);
                EnumC4248MHx enumC4248MHx3 = abstractC1828LGu.A02;
                if (enumC4248MHx3 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                r18.A0S(enumC4248MHx3.mSizeDp + 0.0f);
                return r18;
            case 3:
                csz.A0n(obj);
                1G5 r19 = 7Br.A1D();
                C4439MPo c4439MPo2 = (C4439MPo) this.A00;
                r19.element = c4439MPo2;
                AbstractC1831LGx abstractC1831LGx = (AbstractC1831LGx) this.A02;
                if (abstractC1831LGx.A09 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                C4697Ma5 c4697Ma5A02 = c4439MPo2.A02();
                C5224Mk3 c5224Mk3 = abstractC1831LGx.A06;
                if (c5224Mk3 != null) {
                    c4697Ma5A02.A01 = c5224Mk3;
                }
                C4439MPo c4439MPoA00 = c4697Ma5A02.A00();
                r19.element = c4439MPoA00;
                float fA01 = C5216Mju.A00.A01(c4439MPoA00, abstractC1831LGx.A08, abstractC1831LGx.A02);
                if (abstractC1831LGx.A08 == null || abstractC1831LGx.A09 == EnumC4154MDx.A03) {
                    z = abstractC1831LGx.A02 < EnumC4133MDc.SIZE_96.sizeDip;
                }
                int i3 = abstractC1831LGx.A02;
                boolean zA1R = ANS.A1R(i3, EnumC4133MDc.SIZE_24.sizeDip);
                MK2 mk2 = abstractC1831LGx.A0A;
                if (mk2 == null) {
                    mk2 = null;
                } else if (!zA1R) {
                    ((AbstractC5347Mmr) abstractC1831LGx).A00 = true;
                    mk2 = null;
                }
                float fA00 = AbstractC1831LGx.A00((C4439MPo) r19.element, abstractC1831LGx.A09, i3);
                float fA02 = C5216Mju.A00((C4439MPo) r19.element, abstractC1831LGx.A08, abstractC1831LGx.A09, abstractC1831LGx.A02);
                1kA r110 = (1kA) this.A01;
                NTL ntl = r110.A00;
                boolean zE2A = ntl.E2A();
                3DF r111 = (3DF) (zE2A ? AbstractC1831LGx.A03((C4439MPo) r19.element, r110, abstractC1831LGx, fA00, fA02) : ntl.G0G("profile_photo_vito_creation", new NLG(r19, r110, abstractC1831LGx, fA02, fA00, 1)));
                C5224Mk3 c5224Mk4 = abstractC1831LGx.A06;
                int iA01 = c5224Mk4 != null ? ((C4439MPo) r19.element).A01(c5224Mk4) : abstractC1831LGx.A02 < EnumC4133MDc.SIZE_96.sizeDip ? 0 : ((C4439MPo) r19.element).A00(1js.A2N);
                if (zE2A) {
                    1PS r20 = ((LH3) abstractC1831LGx).A02;
                    MDL mdl = abstractC1831LGx.A08;
                    EnumC4154MDx enumC4154MDx = abstractC1831LGx.A09;
                    int i4 = abstractC1831LGx.A02;
                    objG0G = AbstractC1831LGx.A04(r110, mdl, enumC4154MDx, r111, r20, fA01, iA01, i4, i4);
                } else {
                    objG0G = ntl.G0G("profile_photo_ring_addition", new NLH(r111, abstractC1831LGx, r110, fA01, iA01, 0));
                }
                3DF r21 = (3DF) objG0G;
                if (mk2 == null || (interfaceC6722NSq = mk2.A00) == null) {
                    if (abstractC1831LGx.A0C != null) {
                        3DF r22 = AbstractC4916Mdl.A01(((LH3) abstractC1831LGx).A02, "FDSProfilePhotoWithOverlay");
                        r22.A26(r21);
                        r22.A27(abstractC1831LGx.A0C);
                        r21 = r22;
                    }
                    r8 = r21;
                    iA00 = 0;
                } else {
                    int i5 = abstractC1831LGx.A01;
                    if (i5 == -1) {
                        i5 = abstractC1831LGx.A02;
                    }
                    if (zE2A) {
                        1PS r23 = ((LH3) abstractC1831LGx).A02;
                        5T1 r24 = AbstractC4916Mdl.A01(r23, "FDSProfilePhotoWithBadge");
                        r24.A26(r21);
                        r24.A27(abstractC1831LGx.A0C);
                        if (interfaceC6722NSq.DYl(i5) == null) {
                            r10 = interfaceC6722NSq.ASp((C4439MPo) r19.element, i5);
                        } else {
                            csz.A0n(r23);
                            2ZX r112 = 2ZX.A03;
                            r10 = interfaceC6722NSq.ASp((C4439MPo) r19.element, i5);
                            Float fDYl = interfaceC6722NSq.DYl(i5);
                            if (fDYl == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            float fFloatValue = fDYl.floatValue();
                            int i6 = abstractC1831LGx.A02;
                            Integer num = mk2.A01;
                            csz.A0n(num);
                            if (num == 0Rv.A0C) {
                                r10.A0L();
                                float f2 = i6 - fFloatValue;
                                r10.A0s(f2);
                                r10.A0r(f2);
                            } else {
                                float f3 = fFloatValue / 2.0f;
                                float f4 = i6;
                                float fA03 = AbstractC4460MQl.A00(f4, f3, 0.0f + f3);
                                r10.A1k(r112);
                                r10.A0h((-1.0f) * (fFloatValue + fA03));
                                r10.A0m(fA03 > 0.0f ? fA03 : 0.0f);
                                r10.A0i(num == 0Rv.A00 ? 0.0f : f4 - (fFloatValue + 0.0f));
                            }
                        }
                        r24.A26(r10);
                        objG0G3 = r24;
                    } else {
                        objG0G3 = ntl.G0G("profile_photo_badge_creation", new C6560NMi(interfaceC6722NSq, abstractC1831LGx, mk2, r21, r19, i5));
                    }
                    iA00 = 0AL.A00(((LH3) abstractC1831LGx).A02.A0B, 1.0f);
                    r8 = (3DF) objG0G3;
                }
                r8.A1o("android.widget.ImageView");
                if (zE2A) {
                    if (abstractC1831LGx.A0D == null) {
                        r8.A1m(AbstractC1831LGx.A06(abstractC1831LGx));
                        r9 = r8;
                    } else {
                        1PS r25 = ((LH3) abstractC1831LGx).A02;
                        C1839LHr c1839LHrA00 = AbstractC4471MQw.A00(r25);
                        2J8 r26 = 2J8.A02;
                        int i7 = 44 - abstractC1831LGx.A02;
                        r8.A1c(r26, i7 > 0 ? i7 / 2 : 0);
                        c1839LHrA00.A04 = r8;
                        c1839LHrA00.A06 = abstractC1831LGx.A0D;
                        c1839LHrA00.A0A = AbstractC1831LGx.A06(abstractC1831LGx);
                        csz.A0n(r25);
                        LGO lgo = new LGO(MDT.A05, r25);
                        lgo.A01 = EnumC4056MAb.RECTANGLE;
                        lgo.A01(fA00);
                        c1839LHrA00.A0X(lgo);
                        3DF r27 = r8;
                        if (z) {
                            ((AbstractC1820LGm) c1839LHrA00).A03 = r27;
                        } else {
                            r27 = r111;
                            if (r111 != null) {
                                ((AbstractC1820LGm) c1839LHrA00).A03 = r27;
                            }
                        }
                        c1839LHrA00.A08 = null;
                        r9 = c1839LHrA00.A0W();
                    }
                    f = 0.0f;
                    objG0G2 = r9;
                } else {
                    f = 0.0f;
                    objG0G2 = ntl.G0G("profile_photo_pressed_state_setup", new NL0(abstractC1831LGx, r8, r111, fA00, z));
                }
                3DF r28 = (3DF) objG0G2;
                if (r28 == null) {
                    return null;
                }
                r28.A1d(2J8.A04, abstractC1831LGx.A00 - iA00);
                r28.A0Q(f);
                r28.A0R(f);
                return r28;
            case 4:
                r1 = (1R5) obj;
                csz.A0n(r1);
                Fv4.A1H((2Vu) this.A00, r1.A01);
                ((AtomicBoolean) Fv3.A0w(this.A01)).set(r1.A01);
                obj3 = r1.A01 ? this.A02 : this.A03;
                ANR.A1M(obj3, r1);
                return Unit.INSTANCE;
            case 5:
                csz.A0n(obj);
                Runnable runnable = (Runnable) ((AtomicReference) Fv3.A0w(this.A02)).getAndSet(null);
                if (runnable != null) {
                    ((Handler) Fv3.A0w(this.A00)).removeCallbacks(runnable);
                }
                if (!((AtomicBoolean) Fv3.A0w(this.A01)).getAndSet(true) && (function1 = ((LHW) this.A03).A02) != null) {
                    function1.invoke(obj);
                }
                return Unit.INSTANCE;
            case 6:
                csz.A0n((Object) null);
                throw 0S4.createAndThrow();
            case 7:
                MJM mjm = (MJM) obj;
                csz.A0n(mjm);
                boolean z4 = mjm instanceof MAC;
                FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLogger = (FOAMessagingAiVoiceLogger) this.A01;
                if (z4) {
                    if (fOAMessagingAiVoiceLogger != null) {
                        fOAMessagingAiVoiceLogger.markerPointConsentFlowSuccess();
                    }
                    MAC mac = (MAC) mjm;
                    ((Function1) this.A03).invoke(mac.A00);
                    if (mac.A01) {
                        if (fOAMessagingAiVoiceLogger != null) {
                            fOAMessagingAiVoiceLogger.markerPointNewVoiceNuxVoiceSelector();
                        }
                        5LF r29 = (5LF) this.A02;
                        csz.A0n(this.A00);
                        7HC r30 = 5LF.A06(r29);
                        7HC.A02(r30).putBoolean(7HC.A07(r30).A00("meta_ai_voice_new_nux_voice_selector_shown"), true).commit();
                    }
                } else {
                    if (fOAMessagingAiVoiceLogger != null) {
                        fOAMessagingAiVoiceLogger.markerPointConsentFlowCancel();
                    }
                    if (fOAMessagingAiVoiceLogger != null) {
                        fOAMessagingAiVoiceLogger.onEndFlowCancel("consent_flow_cancel");
                    }
                    if (((MAB) mjm).A00 == 0Rv.A01) {
                        5LF r210 = (5LF) this.A02;
                        csz.A0n(this.A00);
                        7HC r31 = 5LF.A06(r210);
                        7HC.A02(r31).putBoolean(7HC.A07(r31).A00("meta_ai_voice_new_nux_voice_selector_shown"), true).commit();
                    }
                }
                return Unit.INSTANCE;
            case 8:
                Object objA0w = Fv3.A0w(this.A01);
                Object objA0w2 = Fv3.A0w(this.A02);
                if (objA0w == null || objA0w2 == null) {
                    0sS.A0E("MessengerAltTextDescriptionComponent", "Alt text feedback skipped: missing metagen request/response id");
                } else {
                    Function3 function3 = (Function3) C3545Luo.A07.get(((C3545Luo) this.A03).A05);
                    if (function3 != null) {
                        function3.invoke(objA0w, objA0w2, 001.A0M());
                    }
                    r4 = (2Vu) this.A00;
                    mbg = MBG.GOOD;
                    r4.A02(mbg);
                }
                return Unit.INSTANCE;
            case 9:
                Object objA0w3 = Fv3.A0w(this.A01);
                Object objA0w4 = Fv3.A0w(this.A02);
                if (objA0w3 == null || objA0w4 == null) {
                    0sS.A0E("MessengerAltTextDescriptionComponent", "Alt text feedback skipped: missing metagen request/response id");
                } else {
                    Function3 function4 = (Function3) C3545Luo.A07.get(((C3545Luo) this.A03).A05);
                    if (function4 != null) {
                        function4.invoke(objA0w3, objA0w4, 001.A0L());
                    }
                    r4 = (2Vu) this.A00;
                    mbg = MBG.BAD;
                    r4.A02(mbg);
                }
                return Unit.INSTANCE;
            case 10:
                r3 = AbstractC1601L6u.A0j(obj);
                C3685Lx5 c3685Lx5 = (C3685Lx5) this.A03;
                objArr = new Object[]{Integer.valueOf(c3685Lx5.A00), 1S9.A06(c3685Lx5.A01), c3685Lx5.A02, Boolean.valueOf(c3685Lx5.A05), c3685Lx5.A03};
                fumVarA02 = new NPP(3, this.A02, this.A00, c3685Lx5, this.A01);
                r3.A02(fumVarA02, objArr);
                return Unit.INSTANCE;
            case 11:
                Fv3.A1W(this.A03);
                if (!AbstractC1602L6v.A1Z(this.A01)) {
                    4HW.A1R(this.A02);
                }
                ((Ygh) this.A00).FB1();
                return Unit.INSTANCE;
            case 12:
                if (!AbstractC1602L6v.A1Z(this.A02)) {
                    Fv3.A1W(this.A03);
                    Fv3.A1W(this.A01);
                    ((Ygh) this.A00).FB1();
                }
                return Unit.INSTANCE;
            case 13:
                int iA02 = 001.A00(obj);
                if (QJb.A13(((C3461LtR) this.A03).A02, iA02) != null) {
                    2np r32 = (2np) this.A02;
                    r1 = Integer.valueOf(iA02);
                    r32.A03(r1);
                    2Vu r33 = (2Vu) this.A01;
                    if (iA02 != Fv7.A04(r33)) {
                        r33.A02(r1);
                    }
                    obj3 = this.A00;
                    ANR.A1M(obj3, r1);
                }
                return Unit.INSTANCE;
            case 14:
            case 15:
            default:
                C2498Ld9 c2498Ld9 = (C2498Ld9) Fv3.A0w(this.A00);
                Handler handler = (Handler) this.A01;
                Runnable runnable2 = (Runnable) this.A02;
                1Rt r34 = C3598Lvf.A0C;
                MBI mbi = c2498Ld9.A01;
                if (mbi != MBI.TITLE_BAR_CLICKED_ON && mbi != MBI.THREAD_SCROLL_DETECTED && c2498Ld9.A00 < 5) {
                    handler.removeCallbacks(runnable2);
                    handler.postDelayed(runnable2, 4000L);
                }
                return Unit.INSTANCE;
            case 16:
                B3W b3w = (B3W) obj;
                csz.A0q(b3w, 0);
                1PS r35 = ((65P) this.A02).BMg();
                int i8 = b3w.A01;
                int i9 = b3w.A00;
                1Pz r36 = (1Pz) this.A01;
                String string = Tmm.A05(r35, r36).toString();
                csz.A0q(string, 0);
                1L5 r37 = new 1L5(0, string.length() - 1);
                ArrayList arrayListA02 = 39B.A02(r37);
                Iterator it2 = r37.iterator();
                while (it2.hasNext()) {
                    int iA06 = 18k.A06(it2);
                    18l.A1P(Integer.valueOf(iA06), Boolean.valueOf(AbstractC4922Mdr.A01((char) string.codePointAt(iA06))), arrayListA02);
                }
                ArrayList arrayListA0z = 001.A0z();
                for (Object obj4 : arrayListA02) {
                    if (001.A1V(((02y) obj4).second)) {
                        arrayListA0z.add(obj4);
                    }
                }
                Iterator it3 = arrayListA0z.iterator();
                if (it3.hasNext()) {
                    next2 = it3.next();
                    while (it3.hasNext()) {
                        next2 = 18k.A1B(it3);
                    }
                } else {
                    next2 = null;
                }
                02y r38 = (02y) next2;
                int iA0E = (r38 != null ? AbstractC1602L6v.A0E(r38) : -1) + 1;
                int iMin = Math.min(i8, iA0E);
                int iMin2 = Math.min(i9, iA0E);
                if (i8 != iMin || i9 != iMin2) {
                    Tmm.A07(r35, r36, iMin, iMin2);
                }
                return Unit.INSTANCE;
            case 17:
                java.util.Map mapA0o = (java.util.Map) this.A00;
                if (obj != null) {
                    mapA0o = Dhh.A0o("intent_id", obj, mapA0o);
                }
                C3539Lui.A03((1PS) this.A01, ((C2436Lbx) this.A02).A04, mapA0o);
                return Unit.INSTANCE;
            case 18:
                C3539Lui.A03((1PS) this.A01, ((C2436Lbx) this.A02).A04, (java.util.Map) this.A00);
                return Unit.INSTANCE;
            case 19:
                1R7 r39 = Fv3.A0L(obj);
                2np r40 = (2np) this.A01;
                if (!Fv7.A1a(r40)) {
                    r40.A01();
                    ((C2925Lkn) this.A03).A04.invoke(r39.A00(), this.A00, this.A02, C1629L7w.A03(r40, 125));
                }
                return Unit.INSTANCE;
            case 20:
                Jk4 jk4 = (Jk4) obj;
                csz.A0n(jk4);
                Integer num2 = jk4.A01;
                Boolean bool = jk4.A00;
                if (bool == null) {
                    throw 001.A0P();
                }
                boolean zBooleanValue = bool.booleanValue();
                2Vu r41 = (2Vu) this.A01;
                2Vu r42 = (2Vu) this.A00;
                C6614NOl.A04(r41, num2, 136);
                NOI.A00(r42, 7, zBooleanValue);
                return Unit.INSTANCE;
            case 21:
                int iA03 = 001.A00(obj);
                ((2np) this.A02).A01();
                C4633MXh.A00((2np) this.A01, (2Vu) this.A00, 0Rv.A0C, iA03);
                return Unit.INSTANCE;
            case 22:
                if (((C3234Lpm) this.A03).A00.A06) {
                    2np r43 = (2np) this.A01;
                    if (!Fv7.A1a(r43)) {
                        r43.A01();
                        1PS r44 = ((2Gk) this.A02).A0D;
                        1Pz r45 = (1Pz) this.A00;
                        csz.A0q(r45, 1);
                        Tmm.A06(r44, r45);
                    }
                }
                return Unit.INSTANCE;
            case 23:
                1RE r46 = AbstractC1601L6u.A0j(obj);
                C3657Lwd c3657Lwd = (C3657Lwd) this.A03;
                Object obj5 = this.A00;
                try {
                    AbstractC1600L6t.A1V(r46, "omnipicker-search-config");
                    L81.A0L(r46, obj5, c3657Lwd, new Object[]{c3657Lwd.A03, Integer.valueOf(c3657Lwd.A00)}, 8);
                    r46.A00 = null;
                    try {
                        AbstractC1600L6t.A1V(r46, "omnipicker-search-text-watcher");
                        L7H.A03(r46, c3657Lwd, new Object[]{c3657Lwd.A02}, 24);
                        r46.A00 = null;
                        try {
                            AbstractC1600L6t.A1V(r46, "omnipicker-search-editor-action");
                            Unit unit = Unit.INSTANCE;
                            NPT.A02(r46, new Object[]{unit}, 11);
                            r46.A00 = null;
                            Object obj6 = this.A01;
                            Object obj7 = this.A02;
                            try {
                                AbstractC1600L6t.A1V(r46, "omnipicker-search-initial-load");
                                r46.A02(new L95(8, obj6, obj7, c3657Lwd), new Object[]{c3657Lwd.A04});
                                r46.A00 = null;
                                try {
                                    AbstractC1600L6t.A1V(r46, "omnipicker-search-focus-listener");
                                    NPT.A02(r46, new Object[]{unit}, 12);
                                    return unit;
                                } finally {
                                    r46.A00 = null;
                                }
                            } catch (Throwable th) {
                                r46.A00 = null;
                                throw th;
                            }
                        } catch (Throwable th2) {
                            r46.A00 = null;
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        r46.A00 = null;
                        throw th3;
                    }
                } catch (Throwable th4) {
                    r46.A00 = null;
                    throw th4;
                }
            case 24:
                if (((C2765LiD) this.A03).A02) {
                    2np r47 = (2np) this.A00;
                    if (!Fv7.A1a(r47)) {
                        r47.A01();
                        APp.A09(((2Gk) this.A02).A0D, (1Pz) this.A01);
                    }
                }
                return Unit.INSTANCE;
            case 25:
                2Vu r48 = (2Vu) this.A00;
                String strA10 = Fv8.A10(r48);
                if (strA10.length() > 0) {
                    Function1 function2 = ((C2765LiD) this.A03).A01;
                    if (function2 != null) {
                        function2.invoke(strA10);
                    }
                    r48.A02("");
                    APp.A0B(((2Gk) this.A02).A0D, (1Pz) this.A01, "");
                }
                return Unit.INSTANCE;
            case 26:
                2J3 r49 = (2J3) obj;
                csz.A0q(r49, 0);
                Fv4.A1E((1Jx) this.A00, r49, (String) null, r49.A01);
                1PX r50 = (1PX) this.A02;
                if (r50 != null) {
                    C3565Lv8 c3565Lv8 = (C3565Lv8) this.A03;
                    r0 = new 2IM(Fv4.A0N(r50, 20Y.A0c(2H1.A09(2H1.A0E(1Rt.A02, c3565Lv8.A00), c3565Lv8.A00), false)), (2JS) null, (2JR) null, L8W.A03(this.A01, 63));
                } else {
                    r0 = (1Jx) this.A01;
                }
                r49.A00(r0, (String) null, 1);
                return Unit.INSTANCE;
            case 27:
                ((2np) this.A01).A01();
                C3511LuG c3511LuG = (C3511LuG) this.A03;
                C3511LuG.A03(Fv3.A06(this.A02), c3511LuG.A00, c3511LuG.A03);
                if (c3511LuG.A02 != null) {
                    Iterator it4 = 19h.A07(16816).iterator();
                    if (it4.hasNext()) {
                        it4.next();
                        throw 001.A0U("maybeShowTooltip");
                    }
                }
                return Unit.INSTANCE;
            case 28:
                Fv3.A1W(this.A00);
                C3636LwI.A0A((C3636LwI) this.A03, (YYM) this.A01, false);
                return Unit.INSTANCE;
            case 29:
                String str3 = (String) obj;
                csz.A0q(str3, 0);
                C3636LwI c3636LwI = (C3636LwI) this.A03;
                1PS r51 = (1PS) this.A01;
                Context context2 = r51.A0B;
                Activity activity2 = (Activity) this.A00;
                C2441Lc8 c2441Lc8 = (C2441Lc8) this.A02;
                if ("threads://action/terms_bottom_sheet".equals(str3)) {
                    c2471Lcf = c2441Lc8.A02;
                } else if ("threads://action/policies_bottom_sheet".equals(str3) || "threads://action/policy_bottom_sheet".equals(str3)) {
                    c2471Lcf = c2441Lc8.A01;
                } else if (C3636LwI.A0B(c2441Lc8.A02, str3)) {
                    c2471Lcf = c2441Lc8.A02;
                } else if (C3636LwI.A0B(c2441Lc8.A01, str3)) {
                    c2471Lcf = c2441Lc8.A01;
                } else {
                    c2471Lcf = c2441Lc8.A00;
                    if (!C3636LwI.A0B(c2471Lcf, str3) || c2471Lcf == null) {
                        c2471Lcf = null;
                    } else {
                        List list3 = c2471Lcf.A02;
                        Iterator it5 = list3.iterator();
                        int i10 = 0;
                        int i11 = 0;
                        while (it5.hasNext()) {
                            if (!str3.equals(((C2388LbB) it5.next()).A00)) {
                                i11++;
                            } else if (i11 >= 0) {
                                int i12 = i11 % 2;
                                ArrayList arrayListA0z2 = 001.A0z();
                                for (Object obj8 : list3) {
                                    int i13 = i10 + 1;
                                    if (i10 < 0) {
                                        3Bc.A0L();
                                        throw 0S4.createAndThrow();
                                    }
                                    if (i10 % 2 == i12) {
                                        arrayListA0z2.add(obj8);
                                    }
                                    i10 = i13;
                                }
                                boolean zIsEmpty = arrayListA0z2.isEmpty();
                                List list4 = arrayListA0z2;
                                if (zIsEmpty) {
                                    list4 = list3;
                                }
                                c2471Lcf = new C2471Lcf(c2471Lcf.A01, c2471Lcf.A00, list4);
                            }
                        }
                    }
                }
                if ("threads://action/disclosure_bottom_sheet".equals(str3)) {
                    FbUserSessionImpl fbUserSessionImpl = c3636LwI.A00;
                    String str4 = 1DX.A02(fbUserSessionImpl).mAuthToken;
                    if (str4 == null) {
                        str4 = "";
                    }
                    Long lA1S = Skh.A1S(fbUserSessionImpl.A02);
                    if (lA1S != null && str4.length() != 0) {
                        LinkedHashMap linkedHashMapA13 = 18k.A13();
                        BitSet bitSetA0y = Fv3.A0y(0);
                        linkedHashMapA13.put("source_accounts", Collections.singletonList(ANT.A0q(QJC.A00(5), "facebook_active_session", 02y.A00("token", str4), 02y.A00("uid", lA1S))));
                        if (bitSetA0y.nextClearBit(0) < 0) {
                            throw 4HW.A0h();
                        }
                        LinkedHashMap linkedHashMapA14 = 18k.A13();
                        Iterator itA15 = 001.A15(linkedHashMapA13);
                        while (itA15.hasNext()) {
                            java.util.Map.Entry entryA1A = 001.A1A(itA15);
                            4HX.A1U(entryA1A.getKey(), linkedHashMapA14, entryA1A, AbstractC5530MrN.A00);
                        }
                        V2k v2k = new V2k(true, (Integer) null, "com.bloks.www.threads.zar.ac_disclosure", (String) null, (String) null, 4NS.A0I(linkedHashMapA13), linkedHashMapA14, 719983200, 0L, true);
                        csz.A0n(context2);
                        SsJ ssJA0c = AbstractC1603L6w.A0c(context2);
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        HGc hGc = new HGc();
                        hGc.A00 = null;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        4HX.A12(context2, v2k, hGc, ssJA0c, 1);
                    }
                } else if (c2471Lcf != null) {
                    String str5 = c2471Lcf.A00;
                    C5415MpW c5415MpWA06 = str5 != null ? C3636LwI.A06(context2, str5, C6616NOn.A02(context2, c3636LwI, 118)) : null;
                    String str6 = c2471Lcf.A01;
                    List list5 = c2471Lcf.A02;
                    C6616NOn c6616NOnA02 = C6616NOn.A02(context2, c3636LwI, 117);
                    csz.A0f(list5);
                    C2859Ljj c2859Ljj = new C2859Ljj();
                    c2859Ljj.A01 = str6;
                    c2859Ljj.A00 = c5415MpWA06;
                    c2859Ljj.A02 = list5;
                    c2859Ljj.A03 = c6616NOnA02;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    new FDSBottomSheet(activity2, null, null, c2859Ljj, r51, 0Rv.A00, null, "", null, null, 0, false, false).A04();
                } else if (!str3.startsWith("threads://action/")) {
                    C3636LwI.A09(context2, str3);
                }
                return Unit.INSTANCE;
            case 30:
                int iA04 = 001.A00(obj);
                ((2np) this.A01).A01();
                C3532Lub.A04((62i) this.A02, iA04);
                C4690MZx c4690MZx = (C4690MZx) this.A00;
                Unit unit2 = Unit.INSTANCE;
                c4690MZx.A00(unit2);
                return unit2;
            case 31:
                L8R l8r = (L8R) this.A03;
                if (l8r.A02 && (c5480MqZ = (C5480MqZ) this.A01) != null) {
                    c5480MqZ.A00 = true;
                }
                2np r52 = (2np) this.A02;
                AbstractC1603L6w.A1K(r52);
                r52.A03(new Timer());
                Timer timer = (Timer) Fv3.A0u(r52);
                if (timer != null) {
                    timer.schedule(new L8V((2Vu) this.A00, l8r), 600L, 600L);
                }
                return Unit.INSTANCE;
            case 32:
                AudiencePickerRow audiencePickerRow = (AudiencePickerRow) obj;
                csz.A0n(audiencePickerRow);
                ((QSE) this.A00).A0B(audiencePickerRow, AbstractC1600L6t.A13(this.A03, 21), (Function1) this.A02, (Function1) this.A01);
                return Unit.INSTANCE;
            case 33:
                1R2 r53 = (1R2) obj;
                csz.A0n(r53);
                return Boolean.valueOf(C3416Lsi.A03(r53.A00(), (2np) this.A02, (2np) this.A00, ((C3416Lsi) this.A03).A05, AbstractC1602L6v.A0C((2np) this.A01)));
            case 34:
                1PO r54 = (1PO) obj;
                csz.A0n(r54);
                C3416Lsi.A03(r54.A00(), (2np) this.A02, (2np) this.A00, ((C3416Lsi) this.A03).A05, AbstractC1602L6v.A0C((2np) this.A01));
                return 001.A0M();
            case 35:
                String str7 = (String) obj;
                AbstractC1600L6t.A1X(this.A00, str7);
                AbstractC4932Me2.A01(str7, (List) this.A01, (ConcurrentHashMap) this.A02, ((C3170Lok) this.A03).A0E);
                return Unit.INSTANCE;
            case 36:
                List list6 = (List) this.A02;
                int iA05 = AbstractC4932Me2.A00((String) obj, list6);
                C2451LcI c2451LcI = (C2451LcI) QJb.A13(list6, iA05);
                String str8 = c2451LcI != null ? c2451LcI.A02 : null;
                ANR.A1M(this.A01, str8);
                AbstractC1600L6t.A1X(this.A03, str8);
                if (iA05 >= 0) {
                    ((62i) this.A00).A02(iA05, 0);
                }
                return Unit.INSTANCE;
            case 37:
                r3 = AbstractC1601L6u.A0j(obj);
                Unit unit3 = Unit.INSTANCE;
                L9P l9p = (L9P) this.A01;
                L9M l9m = (L9M) this.A02;
                A01(l9p, l9m, r3, new Object[]{unit3}, 22);
                A01(l9p, l9m, r3, new Object[]{l9m.A08}, 28);
                A01(l9p, l9m, r3, new Object[]{l9m.A0H}, 29);
                A01(l9p, l9m, r3, new Object[]{l9m.A0G}, 30);
                A01(l9p, l9m, r3, new Object[]{l9m.A0F}, 31);
                A01(l9p, l9m, r3, new Object[]{l9m.A00}, 32);
                L7H.A03(r3, l9m, new Object[]{l9m.A06}, 59);
                A01(l9p, l9m, r3, new Object[]{l9m.A07}, 33);
                A01(l9p, l9m, r3, new Object[]{l9m.A0J}, 34);
                L7H.A03(r3, l9m, new Object[]{l9m.A0K}, 52);
                A01(l9p, l9m, r3, new Object[]{l9m.A0C}, 17);
                A01(l9p, l9m, r3, new Object[]{l9m.A0B, l9m.A0A}, 18);
                A01(l9p, l9m, r3, new Object[]{l9m.A0E}, 19);
                A01(l9p, l9m, r3, new Object[]{l9m.A0D}, 20);
                A01(l9p, l9m, r3, new Object[]{l9m.A04}, 21);
                Object[] objArr2 = {l9m.A05, l9m.A03, Boolean.valueOf(l9m.A0T), l9m.A0L, Boolean.valueOf(l9m.A0S), Boolean.valueOf(l9m.A0V), l9m.A01};
                Object obj9 = this.A00;
                r3.A02(new L95(15, obj9, l9p, l9m), objArr2);
                L7H.A03(r3, l9m, new Object[]{l9m.A0O, l9m.A0P}, 53);
                L7H.A03(r3, l9m, new Object[]{l9m.A02}, 54);
                L7H.A03(r3, l9m, new Object[]{l9m.A0R}, 55);
                A01(l9p, l9m, r3, new Object[]{l9m.A0I}, 23);
                r3.A02(new L95(16, l9p, l9m, this.A03), ANR.A1b(l9m.A0U));
                A01(l9p, l9m, r3, new Object[]{l9m.A0N}, 25);
                A01(l9p, l9m, r3, new Object[]{l9m.A0Q}, 26);
                L7H.A03(r3, l9m, new Object[]{null}, 56);
                L81.A0L(r3, obj9, l9m, new Object[]{l9m.A0M}, 27);
                L7H.A03(r3, l9p, new Object[]{unit3}, 57);
                objArr = new Object[]{001.A0V()};
                fumVarA02 = L7H.A02(l9p, 58);
                r3.A02(fumVarA02, objArr);
                return Unit.INSTANCE;
            case 38:
                Db7 db7 = (Db7) obj;
                csz.A0q(db7, 0);
                MetaAiRsysSdk metaAiRsysSdk = (MetaAiRsysSdk) this.A03;
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A02;
                AbstractC4334MLf abstractC4334MLf = (AbstractC4334MLf) this.A00;
                C2445LcC c2445LcC = (C2445LcC) this.A01;
                C2493Ld1 c2493Ld1 = c2445LcC.A04;
                Integer numValueOf = c2493Ld1 != null ? Integer.valueOf(c2493Ld1.A01) : null;
                Context contextA08 = Dhg.A08(c2445LcC.A02);
                synchronized (metaAiRsysSdk) {
                    try {
                        4de r113 = 4de.A00;
                        Integer num3 = 0Rv.A00;
                        4de.A00(num3, "MetaAiRsysSdk", "callReady", (Throwable) null);
                        C5166Mi5 c5166Mi5 = metaAiRsysSdkRealTimeSession.A0C;
                        c5166Mi5.A0D = db7;
                        C5024MfZ c5024MfZ = c5166Mi5.A00;
                        if (c5024MfZ.A00) {
                            4de.A01("MetaAiRsysSdkCall", "setCall: call was ended before call object was available, ending now");
                            db7.B09().end(1, "cancelled_before_call_ready", true);
                        } else {
                            C5967MyU c5967MyU = new C5967MyU();
                            if (!(db7 instanceof DD0)) {
                                db7.A8P(c5967MyU);
                            }
                            BatteryStatsReader batteryStatsReader = c5166Mi5.A01;
                            if (batteryStatsReader != null && (deviceStatsApi = (DeviceStatsApi) db7.B0A(DeviceStatsApi.CONVERTER)) != null) {
                                deviceStatsApi.setBatteryStatsReader(batteryStatsReader);
                            }
                            MediaStatsApi mediaStatsApi = (MediaStatsApi) db7.B0A(MediaStatsApi.CONVERTER);
                            if (mediaStatsApi != null) {
                                mediaStatsApi.registerListener(c5166Mi5.A02);
                            } else {
                                mediaStatsApi = null;
                            }
                            c5166Mi5.A0A.set(mediaStatsApi);
                            if (mediaStatsApi == null) {
                                r113.A05("MetaAiRsysSdkCall", "No MediaStatsApi on the call; link quality will not be reported", (Throwable) null);
                            }
                            Iterator it6 = c5024MfZ.A01.iterator();
                            while (it6.hasNext()) {
                                ANR.A1M(it6.next(), db7);
                            }
                        }
                        c5024MfZ.A01.clear();
                        c5166Mi5.A07.clear();
                        c5166Mi5.A06.clear();
                        if (abstractC4334MLf.A04) {
                            metaAiRsysSdkRealTimeSession.FkM(false);
                        }
                        boolean z5 = abstractC4334MLf.A02;
                        if (z5) {
                            metaAiRsysSdkRealTimeSession.Ff6(false);
                        }
                        boolean z6 = metaAiRsysSdkRealTimeSession.A0m || (numValueOf != null && numValueOf.intValue() == 39 && abstractC4334MLf.A03);
                        if (!z5 && z6) {
                            int i14 = metaAiRsysSdkRealTimeSession.A06;
                            AudioManager audioManager = (AudioManager) AbstractC1602L6v.A12(contextA08);
                            if (audioManager.getStreamVolume(i14) <= audioManager.getStreamMinVolume(i14)) {
                                metaAiRsysSdkRealTimeSession.Ff6(false);
                            }
                        }
                        if (abstractC4334MLf.A03) {
                            metaAiRsysSdkRealTimeSession.A00 = (AudioManager) AbstractC1602L6v.A12(contextA08);
                            1G9.A03(num3, 1Eu.A00, NIA.A01(contextA08, metaAiRsysSdkRealTimeSession, null, 7), metaAiRsysSdkRealTimeSession.A0b);
                        }
                        boolean z7 = abstractC4334MLf.A01;
                        if (z7) {
                            metaAiRsysSdkRealTimeSession.A0D(contextA08);
                        }
                        L82 l82A01 = L82.A01(52);
                        Db7 db8 = c5166Mi5.A0D;
                        if (db8 != null) {
                            l82A01.invoke(db8);
                        } else {
                            r113.A03("MetaAiRsysSdkCall", "RemoveWhenEnded called before call object is available. Caching the action to execute later", (Throwable) null);
                            c5166Mi5.A00.A01.add(l82A01);
                        }
                        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession2 = z7 ? metaAiRsysSdkRealTimeSession : null;
                        r113.A03("MetaAiRsysSdk", 0SF.A0b("Monitoring started session: ", db7.C6N()), (Throwable) null);
                        5Jf r55 = metaAiRsysSdk.A0A;
                        if (r55 != null) {
                            r55.AUe((CancellationException) null);
                        }
                        metaAiRsysSdk.A0A = null;
                        if (metaAiRsysSdkRealTimeSession2 != null) {
                            C1664L9f c1664L9fA03 = C1664L9f.A03(db7, metaAiRsysSdk, 77);
                            if (metaAiRsysSdkRealTimeSession2.A09.A01 && metaAiRsysSdkRealTimeSession2.A0K.compareAndSet(false, true)) {
                                1G9.A03(num3, 1Eu.A00, NIA.A01(c1664L9fA03, metaAiRsysSdkRealTimeSession2, null, 3), AbstractC1600L6t.A16(metaAiRsysSdkRealTimeSession2.A0T));
                            }
                        } else {
                            metaAiRsysSdk.A0A = 1G9.A03(num3, 1Eu.A00, NIA.A01(db7, metaAiRsysSdk, null, 1), 1F0.A02(metaAiRsysSdk.A06));
                        }
                        try {
                            Set set2 = metaAiRsysSdk.A05;
                            String strC6N = db7.C6N();
                            if (set2.contains(strC6N)) {
                                4de.A00(num3, "MetaAiRsysSdk", "Session UI closed before session ready, ending session.", (Throwable) null);
                                set2.remove(strC6N);
                                c5166Mi5.A02(1, "call_ui_closed_before_session_ready");
                            }
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                    break;
                }
                return Unit.INSTANCE;
            case 39:
                C3047Lml c3047Lml = (C3047Lml) this.A03;
                FbUserSession fbUserSession = c3047Lml.A01;
                C2390LbD c2390LbD = (C2390LbD) this.A01;
                C2437Lby c2437Lby = c2390LbD.A01;
                U6d u6d = c3047Lml.A04;
                String str9 = c3047Lml.A05;
                18n.A1B(fbUserSession, c2437Lby, u6d, str9);
                0K2 r56 = 1Nf.A00(fbUserSession).A5Z(18j.A00(1597));
                C1768LEg c1768LEg = new C1768LEg();
                c1768LEg.A07("referrer_surface", "message_thread");
                c1768LEg.A07("ui_component", u6d.ordinal() == 2 ? "star_tab_tray" : "avatar_sticker_tray");
                c1768LEg.A07("quest_id", c2437Lby.A02);
                c1768LEg.A07("quest_name", c2437Lby.A05);
                c1768LEg.A03("quest_completed", Boolean.valueOf(c2437Lby.A06));
                AbstractC1603L6w.A1B(r56, c1768LEg, str9);
                AbstractC5186MiW.A01(Fv4.A04(this.A02), c3047Lml.A01, c3047Lml.A04, c2390LbD.A01, c3047Lml.A05, null, null);
                return Unit.INSTANCE;
            case 40:
                csz.A0q(obj, 0);
                boolean z8 = false;
                if (((AtomicBoolean) this.A00).compareAndSet(false, true)) {
                    try {
                        try {
                            ((MKM) this.A02).A00.invoke(obj);
                            c5020MfT = (C5020MfT) this.A03;
                            map = c5020MfT.A00;
                            r2 = (02y) this.A01;
                            synchronized (map) {
                                Object obj10 = map.get(r2);
                                if (obj10 == null) {
                                    throw 001.A0P();
                                }
                                myf = (MYF) obj10;
                                myf.A02.removeFirst();
                                myf.A01 = false;
                                z2 = myf.A00;
                                if (!z2) {
                                    myf.A00 = true;
                                    z8 = true;
                                }
                                if (z8) {
                                    C5020MfT.A00(c5020MfT, r2);
                                }
                            }
                        } catch (Exception e) {
                            MSY.A00(e);
                            c5020MfT = (C5020MfT) this.A03;
                            map = c5020MfT.A00;
                            r2 = (02y) this.A01;
                            synchronized (map) {
                                Object obj11 = map.get(r2);
                                if (obj11 == null) {
                                    throw 001.A0P();
                                }
                                myf = (MYF) obj11;
                                myf.A02.removeFirst();
                                myf.A01 = false;
                                z2 = myf.A00;
                            }
                        }
                    } catch (Throwable th7) {
                        C5020MfT c5020MfT2 = (C5020MfT) this.A03;
                        java.util.Map map2 = c5020MfT2.A00;
                        02y r57 = (02y) this.A01;
                        synchronized (map2) {
                            Object obj12 = map2.get(r57);
                            if (obj12 == null) {
                                throw 001.A0P();
                            }
                            MYF myf2 = (MYF) obj12;
                            myf2.A02.removeFirst();
                            myf2.A01 = false;
                            if (!myf2.A00) {
                                myf2.A00 = true;
                                z8 = true;
                            }
                            if (!z8) {
                                throw th7;
                            }
                            C5020MfT.A00(c5020MfT2, r57);
                            throw th7;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 41:
                csz.A0q(obj, 0);
                if (Dhh.A1Z((AtomicBoolean) this.A01)) {
                    C1747LDa c1747LDa = (C1747LDa) this.A03;
                    Yoq yoq = c1747LDa.A0O;
                    do {
                        value = yoq.getValue();
                    } while (!yoq.AYl(value, C5333Mmd.A01((C5333Mmd) value, null, null, C6012MzM.A00, null, null, null, null, null, null, null, 0, 0, 8063)));
                    ((fum) this.A02).invoke(obj, (Object) null);
                    1HD.A00(c1747LDa.A0K, this.A00, (Object) null);
                    Integer num4 = 0Rv.A0C;
                    c1747LDa.A0M.G1D(C5094Mgu.A00);
                    C1747LDa.A0H(c1747LDa, num4);
                    c1747LDa.A0L();
                }
                return Unit.INSTANCE;
            case 42:
                C5726MuY c5726MuY = (C5726MuY) obj;
                csz.A0n(c5726MuY);
                C4413MOo c4413MOo = (C4413MOo) this.A03;
                c5726MuY.A00(new C3318Lr8(c4413MOo, ((C3894M3d) this.A01).A05, (Function0) this.A00, (Function0) this.A02), c4413MOo.A02);
                return Unit.INSTANCE;
            case 43:
                nqf = (NQF) obj;
                csz.A0n(nqf);
                Fv3.A1W(this.A03);
                context = (Context) this.A01;
                obj2 = this.A02;
                i = 2;
                l9c = new L9C(obj2, i);
                frameLayout = (FrameLayout) ((C6025MzZ) this.A00).A00.getView();
                csz.A0n(context);
                if (context instanceof FragmentActivity) {
                    activity = (Activity) context;
                    if (!activity.isDestroyed()) {
                        viewGroup = (ViewGroup) HqA.A04(activity);
                        if (viewGroup instanceof FrameLayout) {
                            L9D l9d = new L9D(context, nqf, l9c, new C6059N0h(context));
                            if (frameLayout == null) {
                                frameLayout = (FrameLayout) viewGroup;
                            }
                            l9d.A00(frameLayout, true, true);
                        }
                    }
                }
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                nqf = (NQF) obj;
                csz.A0n(nqf);
                Fv3.A1W(this.A03);
                context = (Context) this.A01;
                obj2 = this.A02;
                i = 4;
                l9c = new L9C(obj2, i);
                frameLayout = (FrameLayout) ((C6025MzZ) this.A00).A00.getView();
                csz.A0n(context);
                if (context instanceof FragmentActivity) {
                    activity = (Activity) context;
                    if (!activity.isDestroyed()) {
                        viewGroup = (ViewGroup) HqA.A04(activity);
                        if (viewGroup instanceof FrameLayout) {
                            L9D l9d2 = new L9D(context, nqf, l9c, new C6059N0h(context));
                            if (frameLayout == null) {
                                frameLayout = (FrameLayout) viewGroup;
                            }
                            l9d2.A00(frameLayout, true, true);
                        }
                    }
                }
                return Unit.INSTANCE;
            case 45:
                Object obj13 = ((04J) obj).value;
                if (obj13 instanceof 04K) {
                    obj13 = null;
                }
                if ((obj13 instanceof ImagineVideoResponse.Success) && (success2 = (ImagineVideoResponse.Success) obj13) != null) {
                    C4008M8f.A03((C4008M8f) this.A03, success2, (Integer) this.A01, (Integer) this.A00, (Function1) this.A02);
                }
                return Unit.INSTANCE;
            case 46:
                if (001.A1V(obj)) {
                    Context context3 = (Context) this.A01;
                    InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A02;
                    ImagineCanvasParams imagineCanvasParams = (ImagineCanvasParams) this.A00;
                    Object obj14 = this.A03;
                    MetaAINuxUiConfig metaAINuxUiConfig = new MetaAINuxUiConfig(context3.getString(2132029407), false, true, false, !Fv7.A0i().A0N(context3, 85X.A00(), (Gqt) null).A03);
                    EnumC4132MDb enumC4132MDb = EnumC4132MDb.IMAGINE;
                    String string2 = imagineCanvasParams.A06.toString();
                    MetaAINuxArgs metaAINuxArgs = new MetaAINuxArgs(new MetaAILoggingParams(EnumC4229MHe.MISC, imagineCanvasParams.A02, null, imagineCanvasParams.A0B, imagineCanvasParams.A0N, imagineCanvasParams.A0A, string2, null, null, null, null, null, null, null), enumC4132MDb, metaAINuxUiConfig, 0Rv.A00, string2, imagineCanvasParams.A0M, null, false, false, false, false, false);
                    AbstractC4944MeE.A00(context3, metaAINuxArgs, AbstractC5336Mmg.A07(null, CdsBottomSheetDimmingBehaviour.Default.A00, T1o.A0b, new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0), T0l.A04, T1o.A0d, T1o.A0e, new VNJ(0.75f, false), null), interfaceC6707NSb, C6570NMs.A00(metaAINuxArgs, obj14, 18));
                } else {
                    4HW.A1R(this.A03);
                }
                return Unit.INSTANCE;
            case 47:
                Object obj15 = ((04J) obj).value;
                if (obj15 instanceof 04K) {
                    obj15 = null;
                }
                if ((obj15 instanceof ImagineVideoResponse.Success) && (success = (ImagineVideoResponse.Success) obj15) != null) {
                    C4009M8g.A03((C4009M8g) this.A03, success, (Integer) this.A01, (Integer) this.A00, (Function1) this.A02);
                }
                return Unit.INSTANCE;
            case 48:
                2J3 r58 = (2J3) obj;
                csz.A0q(r58, 0);
                Fqo fqo = (Fqo) this.A00;
                ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
                8f6 r59 = (8f6) this.A01;
                20X r60 = 1Rt.A02;
                TlG tlG = new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, scaleType, (InterfaceC6733NTb) null, r59, fqo, (5Tr) null, Fv5.A0Q(r60, 100.0f), "ImaginePresetsIntentsPresetTile", 0, false, true, false, false);
                List list7 = r58.A01;
                Fv4.A1E(tlG, r58, (String) null, list7);
                1Rt r61 = 2QL.A06(r60);
                long jA07 = ANS.A07();
                Fv4.A1E(new 2IP(AbstractC1601L6u.A0U(AbstractC1603L6w.A0I(r61, jA07), C3362Lrq.A05), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, AbstractC1603L6w.A0q((int[]) this.A02), false), r58, (String) null, list7);
                Fv4.A1E(new C3489Ltt(null, null, 2H1.A0m(AbstractC1603L6w.A0I(2QL.A06(r60), jA07), Fv5.A0l(), Fv5.A0u()), 1QN.A07, null, 1RT.A03, MGY.A06, MGV.A02, GqK.A00, ((C3362Lrq) this.A03).A02.A00, null, null, null, null, null, 3, 0, 0, false, false, false, false), r58, (String) null, list7);
                return Unit.INSTANCE;
            case 49:
                C6407NEf c6407NEf = (C6407NEf) this.A03;
                C6407NEf.A01(c6407NEf);
                AoM aoMA00 = AoL.A00(0Rv.A03);
                N6H n6h = (N6H) ((InterfaceC6732NTa) this.A01);
                String str10 = n6h.A05;
                if (str10 != null) {
                    aoMA00.A09("media_id", str10);
                }
                aoMA00.A05(c6407NEf.A01);
                aoMA00.A03();
                InterfaceC7025Nbu interfaceC7025Nbu = (InterfaceC7025Nbu) this.A02;
                if (interfaceC7025Nbu != null) {
                    interfaceC7025Nbu.Ezw((Context) this.A00, c6407NEf.A00, n6h.A03);
                }
                return Unit.INSTANCE;
            case 50:
                boolean zA1V = 001.A1V(obj);
                ((2Vu) this.A02).A02((Object) null);
                Fv3.A1Y(this.A01, (Object) null);
                if (zA1V) {
                    Fv3.A1W(this.A00);
                    C3391LsJ c3391LsJ = (C3391LsJ) this.A03;
                    long j2 = C3391LsJ.A0I;
                    Iterator itA0i = Fv9.A0i(N5B.class, c3391LsJ.A04);
                    while (itA0i.hasNext()) {
                        java.util.Map.Entry entryA1A2 = 001.A1A(itA0i);
                        5wd r62 = Fv3.A15(entryA1A2);
                        Object value2 = entryA1A2.getValue();
                        if (Fv4.A1b(N5B.class, r62)) {
                            N5B n5b = (N5B) (value2 instanceof N5B ? value2 : null);
                            if (n5b != null) {
                                N6I n6i = c3391LsJ.A02;
                                n5b.Et8(n5b.A00, new N6I(null, null, null, null, n6i.A0A, n6i.A05, n6i.A04, null, null, null, null, null, null, null, null, false, false));
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case 51:
                AbstractC5256Mki.A03(AbstractC1601L6u.A0u(C3446LtC.A0A), this.A01);
                List list8 = (List) this.A02;
                ArrayList arrayListA0z3 = 001.A0z();
                Iterator it7 = list8.iterator();
                while (it7.hasNext()) {
                    String str11 = ((C4843Mca) it7.next()).A0B;
                    if (str11 != null) {
                        arrayListA0z3.add(str11);
                    }
                }
                if (!arrayListA0z3.isEmpty() && (fumVar = ((C3446LtC) this.A03).A09) != null) {
                    fumVar.invoke(arrayListA0z3, new NPS(this.A00, 6));
                }
                return Unit.INSTANCE;
            case 52:
                65P r63 = (65P) obj;
                20X r114 = Fv3.A0S(r63, 0);
                1Rt r510 = 2H1.A0U(r114, AbstractC5346Mmq.A0K(r63, MGX.A0b));
                List list9 = (List) this.A00;
                List list10 = (List) this.A01;
                C3585LvS c3585LvS = (C3585LvS) this.A03;
                Object obj16 = this.A02;
                1Rz r64 = Fv3.A0a();
                if (!list9.isEmpty() && !list10.isEmpty()) {
                    r64.A00(C3585LvS.A04(r63, 2ZT.A0I(r63, 2132029788)));
                }
                int i15 = 0;
                for (Object obj17 : list10) {
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    1xS r65 = (1xS) obj17;
                    C4443MPs c4443MPs = (C4443MPs) r65.A01;
                    int i17 = r65.A00;
                    L81 l81A0K = L81.A0K(obj16, c3585LvS, 66);
                    C4713MaP c4713MaP = new C4713MaP();
                    c4713MaP.A01("planner_list");
                    String strValueOf = String.valueOf(i17);
                    java.util.Map mapA13 = c4713MaP.A01;
                    if (mapA13 == null) {
                        mapA13 = 18k.A13();
                        c4713MaP.A01 = mapA13;
                    }
                    mapA13.put("index", strValueOf);
                    fum fumVar2 = c3585LvS.A02;
                    csz.A0q(c4443MPs, 0);
                    C3364Lrs c3364Lrs = new C3364Lrs();
                    c3364Lrs.A02 = c4443MPs;
                    c3364Lrs.A00 = i17;
                    c3364Lrs.A03 = l81A0K;
                    c3364Lrs.A01 = c4713MaP;
                    c3364Lrs.A04 = fumVar2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r64.A00(c3364Lrs);
                    if (AbstractC5346Mmq.A0P(r63, MGU.A0M) && i15 < 18k.A0C(list10)) {
                        r64.A00(C3585LvS.A03(r63));
                    }
                    i15 = i16;
                }
                if (!list9.isEmpty()) {
                    r64.A00(C3585LvS.A04(r63, 2ZT.A0I(r63, 2132029786)));
                    int i18 = 0;
                    for (Object obj18 : list9) {
                        int i19 = i18 + 1;
                        if (i18 < 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        C4443MPs c4443MPs2 = (C4443MPs) ((1xS) obj18).A01;
                        String str12 = c4443MPs2.A02;
                        String str13 = c4443MPs2.A03;
                        String strA0n = AbstractC1603L6w.A0n(r63, str12, str13);
                        long jA09 = AbstractC5346Mmq.A09(r63, MGX.A0T);
                        2JS r410 = 2JS.A04;
                        1Rt r310 = 2H1.A0j(2H1.A02(r114), AbstractC5346Mmq.A0K(r63, MGX.A0Z), AbstractC5346Mmq.A0K(r63, MGX.A0Y));
                        1S9 r411 = 1S9.A06(jA09);
                        ArrayList arrayListA0z4 = 001.A0z();
                        AbstractC1601L6u.A1R(Fv7.A0V(r114), 9uC.A00(str12, str13), null, arrayListA0z4);
                        arrayListA0z4.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2d, MGV.A0Q, GqK.A00, strA0n, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                        r64.A00(new 2JV(r310, r411, (1S9) null, (1S9) null, (2JS) null, r410, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                        if (AbstractC5346Mmq.A0P(r63, MGU.A0M) && i18 < 18k.A0C(list9)) {
                            r64.A00(C3585LvS.A03(r63));
                        }
                        i18 = i19;
                    }
                }
                return new 2IP(r510, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r64.A00, false);
            case 53:
                Integer num5 = C3614Lvv.A0C;
                C3614Lvv c3614Lvv = (C3614Lvv) this.A03;
                AoM aoMA05 = AoL.A05(num5, c3614Lvv.A02.A1R);
                r5 = (2Gk) this.A02;
                AbstractC5256Mki.A01(r5, aoMA05);
                aoMA05.A09("chars", String.valueOf(((SpannedString) this.A01).length()));
                aoMA05.A03();
                c4303MKa = (C4303MKa) Fv3.A0w(this.A00);
                list = c3614Lvv.A07;
                str = c3614Lvv.A06;
                c4713MaPA00 = AbstractC5256Mki.A00(r5);
                csz.A0o(str);
                if (list != null && !list.isEmpty()) {
                    list2 = c4303MKa.A00;
                    if (!list2.isEmpty()) {
                        for (AbstractC4347MLs abstractC4347MLs : list) {
                            strA00 = abstractC4347MLs.A00();
                            if (strA00.length() != 0) {
                                set = c4303MKa.A01;
                                if (!set.contains(strA00)) {
                                    it = list2.iterator();
                                    do {
                                        if (it.hasNext()) {
                                            next = it.next();
                                        } else {
                                            next = null;
                                        }
                                        nt9 = (NT9) next;
                                        if (nt9 != null) {
                                            nt9.ECL(c4713MaPA00, abstractC4347MLs);
                                            set.add(strA00);
                                        }
                                    } while (!((NT9) next).DxH(abstractC4347MLs, str));
                                    nt9 = (NT9) next;
                                    if (nt9 != null) {
                                        nt9.ECL(c4713MaPA00, abstractC4347MLs);
                                        set.add(strA00);
                                    }
                                }
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case 54:
                MetaAIRichTextComponentV2 metaAIRichTextComponentV2 = (MetaAIRichTextComponentV2) this.A03;
                r5 = (2Gk) this.A02;
                CharSequence charSequence = (CharSequence) Fv3.A0w(this.A00);
                AoM aoMA06 = AoL.A05(MetaAIRichTextComponentV2.A09, metaAIRichTextComponentV2.A02.A1R);
                AbstractC5256Mki.A01(r5, aoMA06);
                aoMA06.A09("chars", String.valueOf(charSequence.length()));
                aoMA06.A03();
                c4303MKa = (C4303MKa) Fv3.A0w(this.A01);
                list = metaAIRichTextComponentV2.A06;
                str = metaAIRichTextComponentV2.A05;
                c4713MaPA00 = AbstractC5256Mki.A00(r5);
                csz.A0o(str);
                if (list != null) {
                    list2 = c4303MKa.A00;
                    if (!list2.isEmpty()) {
                        while (r6.hasNext()) {
                            strA00 = abstractC4347MLs.A00();
                            if (strA00.length() != 0) {
                                set = c4303MKa.A01;
                                if (!set.contains(strA00)) {
                                    it = list2.iterator();
                                    do {
                                        if (it.hasNext()) {
                                            next = it.next();
                                        } else {
                                            next = null;
                                        }
                                        nt9 = (NT9) next;
                                        if (nt9 != null) {
                                            nt9.ECL(c4713MaPA00, abstractC4347MLs);
                                            set.add(strA00);
                                        }
                                    } while (!((NT9) next).DxH(abstractC4347MLs, str));
                                    nt9 = (NT9) next;
                                    if (nt9 != null) {
                                        nt9.ECL(c4713MaPA00, abstractC4347MLs);
                                        set.add(strA00);
                                    }
                                }
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L8U(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        super(1);
        this.$t = i;
        this.A03 = obj3;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = obj4;
    }
}
