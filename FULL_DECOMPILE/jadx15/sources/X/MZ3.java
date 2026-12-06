package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.endtoend.EndToEnd;
import com.facebook.messaging.aibot.nux.MetaAIVoiceNuxFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import com.meta.metaai.voicecard.nux.impl.fb.fragment.FbMetaAIVoiceNuxFragment;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZ3 {
    /* JADX WARN: Code duplicated, block: B:24:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b3 A[PHI: r8
      0x00b3: PHI (r8v8 boolean) = (r8v0 boolean), (r8v9 boolean) binds: [B:25:0x00b1, B:23:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:44:0x0108 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:47:0x010f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0113 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x011c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0126  */
    /* JADX WARN: Code duplicated, block: B:59:0x012a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0197  */
    /* JADX WARN: Code duplicated, block: B:65:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:71:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x003c  */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00e3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x00f3, please report this as an issue */
    public final void A00(Context context, 0YG r23, 7HZ r24, FbUserSession fbUserSession, FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLogger, Function1 function1, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String property;
        boolean z6;
        7HC r0;
        EnumC4103MBx enumC4103MBx;
        7HC r1;
        7HC r2;
        boolean zA1Q = 18m.A1Q(context, fbUserSession);
        csz.A0q(r23, 2);
        5LF r3 = Fv7.A0i();
        19I r16 = 19h.A00(131078);
        1x5 r17 = (1x5) 195.A02(81950);
        if (1x5.A01(fbUserSession)) {
            z2 = ((7HC) 195.A02(98383)).A0T(fbUserSession) ? false : true;
        }
        boolean z7 = 18k.A1Y(1B2.A09(), 36318707313489750L) || 18k.A1Y(1B2.A06(), 72340701104380740L);
        19H.A02(98868);
        boolean zA1Y = 18k.A1Y(1B2.A09(), 36321808277914945L);
        boolean zA1Y2 = 18k.A1Y(1B2.A09(), 36321808278111556L);
        7HC r4 = 5LF.A06(r3);
        boolean zA0o = 002.A0o(4HW.A1X(7HC.A03(r4), 7HC.A07(r4), zA1Y ? "meta_ai_maiv_2_0_nux_accepted" : "meta_ai_voice_nux_accepted") ? 1 : 0);
        if (!z7) {
            z3 = false;
            if (z) {
                z4 = true;
                if (!z2) {
                }
            }
            if (z7) {
                r1 = 5LF.A06(r3);
                if (4HW.A1X(7HC.A03(r1), 7HC.A07(r1), "meta_ai_voice_new_nux_accepted")) {
                    r2 = 5LF.A06(r3);
                    if (!4HW.A1X(7HC.A03(r2), 7HC.A07(r2), "meta_ai_voice_new_nux_voice_selector_shown")) {
                        if (z4) {
                        }
                    }
                }
            }
            property = System.getProperty(18j.A00(297));
            if (property != null) {
                if (property.equals("false")) {
                }
            }
            if (!EndToEnd.isRunningEndToEndTest()) {
                if (fOAMessagingAiVoiceLogger != null) {
                    fOAMessagingAiVoiceLogger.markerPointConsentFlowStart();
                    fOAMessagingAiVoiceLogger.annotateIsConsentFlow(zA1Q);
                }
                if (!z5) {
                    if (z3) {
                        r0 = 5LF.A06(r3);
                        if (4HW.A1X(7HC.A03(r0), 7HC.A07(r0), "meta_ai_voice_nux_accepted")) {
                            enumC4103MBx = EnumC4103MBx.EXISTING_META_AI_VOICE_USER;
                        } else if (5LF.A06(r3).A0U(fbUserSession)) {
                            enumC4103MBx = EnumC4103MBx.NEW_META_AI_VOICE_USER;
                        } else {
                            enumC4103MBx = EnumC4103MBx.NEW_META_AI_USER;
                        }
                    } else {
                        if (fOAMessagingAiVoiceLogger != null) {
                            fOAMessagingAiVoiceLogger.markerPointShowVoiceNux();
                        }
                        Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                        C4668MYq c4668MYq = new C4668MYq(context, r23, r24, fbUserSession, r16, r17, fOAMessagingAiVoiceLogger, function1, zA1Y2);
                        MetaAIVoiceNuxFragment metaAIVoiceNuxFragment = new MetaAIVoiceNuxFragment();
                        metaAIVoiceNuxFragment.A00 = c4668MYq;
                        metaAIVoiceNuxFragment.A1L(r23, "MetaAIVoiceNuxFragment");
                        19I.A0H(r16);
                        5zE.A0E(r24, fbUserSession, 38);
                    }
                    CaQ caQ = CaQ.A0L;
                    7HC r5 = 5LF.A06(r3);
                    Fv7.A1T(7HC.A02(r5), 7HC.A07(r5), "meta_ai_voice_nux_accepted", zA1Q);
                    5LF.A0I(context, fbUserSession, r3, 3RP.A00, caQ, (String) null, false, false);
                    if (zA1Y) {
                        7HC r6 = 5LF.A06(r3);
                        Fv7.A1T(7HC.A02(r6), 7HC.A07(r6), "meta_ai_maiv_2_0_nux_accepted", zA1Q);
                        return;
                    }
                    return;
                }
                enumC4103MBx = EnumC4103MBx.VOICE_SELECTOR_ONLY;
                if (fOAMessagingAiVoiceLogger != null) {
                    fOAMessagingAiVoiceLogger.markerPointShowNewVoiceNux();
                }
                boolean zA00 = 1WZ.A00(context);
                L8U l8uA00 = L8U.A00(fbUserSession, fOAMessagingAiVoiceLogger, function1, r3, 7);
                FbMetaAIVoiceNuxFragment fbMetaAIVoiceNuxFragment = new FbMetaAIVoiceNuxFragment();
                fbMetaAIVoiceNuxFragment.setArguments(08y.A00(7Bs.A1b("AI_AGENT_ENTRY_POINT", r24, Dhh.A0s("SKIP_PERMISSION_REQUEST", zA00), 02y.A00("VOICE_NUX_TYPE", enumC4103MBx))));
                fbMetaAIVoiceNuxFragment.A00 = new MXJ(l8uA00);
                fbMetaAIVoiceNuxFragment.A1L(r23, "MetaAIVoiceNuxFragment");
                7HC r7 = 5LF.A06(r3);
                Fv7.A1T(7HC.A02(r7), 7HC.A07(r7), "meta_ai_voice_new_nux_accepted", zA1Q);
                CaQ caQ2 = CaQ.A0L;
                7HC r8 = 5LF.A06(r3);
                Fv7.A1T(7HC.A02(r8), 7HC.A07(r8), "meta_ai_voice_nux_accepted", zA1Q);
                5LF.A0I(context, fbUserSession, r3, 3RP.A00, caQ2, (String) null, false, false);
                if (zA1Y) {
                    7HC r9 = 5LF.A06(r3);
                    Fv7.A1T(7HC.A02(r9), 7HC.A07(r9), "meta_ai_maiv_2_0_nux_accepted", zA1Q);
                    return;
                }
                return;
            }
            if (fOAMessagingAiVoiceLogger != null) {
                fOAMessagingAiVoiceLogger.markerPointConsentFlowStart();
                fOAMessagingAiVoiceLogger.annotateIsConsentFlow(zA1Q);
            }
            if (!z5) {
                if (z3) {
                    r0 = 5LF.A06(r3);
                    if (4HW.A1X(7HC.A03(r0), 7HC.A07(r0), "meta_ai_voice_nux_accepted")) {
                        enumC4103MBx = EnumC4103MBx.EXISTING_META_AI_VOICE_USER;
                    } else if (5LF.A06(r3).A0U(fbUserSession)) {
                        enumC4103MBx = EnumC4103MBx.NEW_META_AI_VOICE_USER;
                    } else {
                        enumC4103MBx = EnumC4103MBx.NEW_META_AI_USER;
                    }
                } else {
                    if (fOAMessagingAiVoiceLogger != null) {
                        fOAMessagingAiVoiceLogger.markerPointShowVoiceNux();
                    }
                    Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                    C4668MYq c4668MYq2 = new C4668MYq(context, r23, r24, fbUserSession, r16, r17, fOAMessagingAiVoiceLogger, function1, zA1Y2);
                    MetaAIVoiceNuxFragment metaAIVoiceNuxFragment2 = new MetaAIVoiceNuxFragment();
                    metaAIVoiceNuxFragment2.A00 = c4668MYq2;
                    metaAIVoiceNuxFragment2.A1L(r23, "MetaAIVoiceNuxFragment");
                    19I.A0H(r16);
                    5zE.A0E(r24, fbUserSession, 38);
                }
                CaQ caQ3 = CaQ.A0L;
                7HC r10 = 5LF.A06(r3);
                Fv7.A1T(7HC.A02(r10), 7HC.A07(r10), "meta_ai_voice_nux_accepted", zA1Q);
                5LF.A0I(context, fbUserSession, r3, 3RP.A00, caQ3, (String) null, false, false);
                if (zA1Y) {
                    7HC r11 = 5LF.A06(r3);
                    Fv7.A1T(7HC.A02(r11), 7HC.A07(r11), "meta_ai_maiv_2_0_nux_accepted", zA1Q);
                    return;
                }
                return;
            }
            enumC4103MBx = EnumC4103MBx.VOICE_SELECTOR_ONLY;
            if (fOAMessagingAiVoiceLogger != null) {
                fOAMessagingAiVoiceLogger.markerPointShowNewVoiceNux();
            }
            boolean zA01 = 1WZ.A00(context);
            L8U l8uA01 = L8U.A00(fbUserSession, fOAMessagingAiVoiceLogger, function1, r3, 7);
            FbMetaAIVoiceNuxFragment fbMetaAIVoiceNuxFragment2 = new FbMetaAIVoiceNuxFragment();
            fbMetaAIVoiceNuxFragment2.setArguments(08y.A00(7Bs.A1b("AI_AGENT_ENTRY_POINT", r24, Dhh.A0s("SKIP_PERMISSION_REQUEST", zA01), 02y.A00("VOICE_NUX_TYPE", enumC4103MBx))));
            fbMetaAIVoiceNuxFragment2.A00 = new MXJ(l8uA01);
            fbMetaAIVoiceNuxFragment2.A1L(r23, "MetaAIVoiceNuxFragment");
            7HC r12 = 5LF.A06(r3);
            Fv7.A1T(7HC.A02(r12), 7HC.A07(r12), "meta_ai_voice_new_nux_accepted", zA1Q);
            CaQ caQ4 = CaQ.A0L;
            7HC r13 = 5LF.A06(r3);
            Fv7.A1T(7HC.A02(r13), 7HC.A07(r13), "meta_ai_voice_nux_accepted", zA1Q);
            5LF.A0I(context, fbUserSession, r3, 3RP.A00, caQ4, (String) null, false, false);
            if (zA1Y) {
                7HC r14 = 5LF.A06(r3);
                Fv7.A1T(7HC.A02(r14), 7HC.A07(r14), "meta_ai_maiv_2_0_nux_accepted", zA1Q);
                return;
            }
            return;
            18l.A1V(zA1Q, function1);
            if (fOAMessagingAiVoiceLogger != null) {
                fOAMessagingAiVoiceLogger.annotateIsConsentFlow(false);
            }
        }
        7HC r15 = 5LF.A06(r3);
        if (!4HW.A1X(7HC.A03(r15), 7HC.A07(r15), "meta_ai_voice_new_nux_accepted")) {
            z3 = true;
            if (z) {
                z4 = true;
                if (!z2) {
                }
            } else {
                z3 = false;
                if (z) {
                    z4 = true;
                    if (!z2) {
                    }
                }
            }
            if (z7) {
                r1 = 5LF.A06(r3);
                if (4HW.A1X(7HC.A03(r1), 7HC.A07(r1), "meta_ai_voice_new_nux_accepted")) {
                    r2 = 5LF.A06(r3);
                    if (!4HW.A1X(7HC.A03(r2), 7HC.A07(r2), "meta_ai_voice_new_nux_voice_selector_shown")) {
                        z5 = z4;
                    }
                }
            }
            property = System.getProperty(18j.A00(297));
            if (property != null) {
                z6 = property.equals("false");
            }
            if ((!EndToEnd.isRunningEndToEndTest() && z6) || (!zA0o && !z3 && !z5)) {
                18l.A1V(zA1Q, function1);
                if (fOAMessagingAiVoiceLogger != null) {
                    fOAMessagingAiVoiceLogger.annotateIsConsentFlow(false);
                }
            }
            if (fOAMessagingAiVoiceLogger != null) {
                fOAMessagingAiVoiceLogger.markerPointConsentFlowStart();
                fOAMessagingAiVoiceLogger.annotateIsConsentFlow(zA1Q);
            }
            if (!z5) {
                if (z3) {
                    r0 = 5LF.A06(r3);
                    if (4HW.A1X(7HC.A03(r0), 7HC.A07(r0), "meta_ai_voice_nux_accepted")) {
                        enumC4103MBx = EnumC4103MBx.EXISTING_META_AI_VOICE_USER;
                    } else if (5LF.A06(r3).A0U(fbUserSession)) {
                        enumC4103MBx = EnumC4103MBx.NEW_META_AI_VOICE_USER;
                    } else {
                        enumC4103MBx = EnumC4103MBx.NEW_META_AI_USER;
                    }
                } else {
                    if (fOAMessagingAiVoiceLogger != null) {
                        fOAMessagingAiVoiceLogger.markerPointShowVoiceNux();
                    }
                    Gq9 gq11 = MigBottomSheetDialogFragment.A00;
                    C4668MYq c4668MYq3 = new C4668MYq(context, r23, r24, fbUserSession, r16, r17, fOAMessagingAiVoiceLogger, function1, zA1Y2);
                    MetaAIVoiceNuxFragment metaAIVoiceNuxFragment3 = new MetaAIVoiceNuxFragment();
                    metaAIVoiceNuxFragment3.A00 = c4668MYq3;
                    metaAIVoiceNuxFragment3.A1L(r23, "MetaAIVoiceNuxFragment");
                    19I.A0H(r16);
                    5zE.A0E(r24, fbUserSession, 38);
                }
                CaQ caQ5 = CaQ.A0L;
                7HC r18 = 5LF.A06(r3);
                Fv7.A1T(7HC.A02(r18), 7HC.A07(r18), "meta_ai_voice_nux_accepted", zA1Q);
                5LF.A0I(context, fbUserSession, r3, 3RP.A00, caQ5, (String) null, false, false);
                if (zA1Y) {
                    7HC r19 = 5LF.A06(r3);
                    Fv7.A1T(7HC.A02(r19), 7HC.A07(r19), "meta_ai_maiv_2_0_nux_accepted", zA1Q);
                    return;
                }
                return;
            }
            enumC4103MBx = EnumC4103MBx.VOICE_SELECTOR_ONLY;
            if (fOAMessagingAiVoiceLogger != null) {
                fOAMessagingAiVoiceLogger.markerPointShowNewVoiceNux();
            }
            boolean zA02 = 1WZ.A00(context);
            L8U l8uA02 = L8U.A00(fbUserSession, fOAMessagingAiVoiceLogger, function1, r3, 7);
            FbMetaAIVoiceNuxFragment fbMetaAIVoiceNuxFragment3 = new FbMetaAIVoiceNuxFragment();
            fbMetaAIVoiceNuxFragment3.setArguments(08y.A00(7Bs.A1b("AI_AGENT_ENTRY_POINT", r24, Dhh.A0s("SKIP_PERMISSION_REQUEST", zA02), 02y.A00("VOICE_NUX_TYPE", enumC4103MBx))));
            fbMetaAIVoiceNuxFragment3.A00 = new MXJ(l8uA02);
            fbMetaAIVoiceNuxFragment3.A1L(r23, "MetaAIVoiceNuxFragment");
            7HC r110 = 5LF.A06(r3);
            Fv7.A1T(7HC.A02(r110), 7HC.A07(r110), "meta_ai_voice_new_nux_accepted", zA1Q);
            CaQ caQ6 = CaQ.A0L;
            7HC r111 = 5LF.A06(r3);
            Fv7.A1T(7HC.A02(r111), 7HC.A07(r111), "meta_ai_voice_nux_accepted", zA1Q);
            5LF.A0I(context, fbUserSession, r3, 3RP.A00, caQ6, (String) null, false, false);
            if (zA1Y) {
                7HC r112 = 5LF.A06(r3);
                Fv7.A1T(7HC.A02(r112), 7HC.A07(r112), "meta_ai_maiv_2_0_nux_accepted", zA1Q);
                return;
            }
            return;
        }
        z3 = false;
        if (z) {
            z4 = true;
            if (!z2) {
            }
        }
        if (z7) {
            r1 = 5LF.A06(r3);
            if (4HW.A1X(7HC.A03(r1), 7HC.A07(r1), "meta_ai_voice_new_nux_accepted")) {
                r2 = 5LF.A06(r3);
                if (!4HW.A1X(7HC.A03(r2), 7HC.A07(r2), "meta_ai_voice_new_nux_voice_selector_shown")) {
                    if (z4) {
                    }
                }
            }
        }
        property = System.getProperty(18j.A00(297));
        if (property != null) {
            if (property.equals("false")) {
            }
        }
        if (!EndToEnd.isRunningEndToEndTest()) {
            if (fOAMessagingAiVoiceLogger != null) {
                fOAMessagingAiVoiceLogger.markerPointConsentFlowStart();
                fOAMessagingAiVoiceLogger.annotateIsConsentFlow(zA1Q);
            }
            if (!z5) {
                if (z3) {
                    r0 = 5LF.A06(r3);
                    if (4HW.A1X(7HC.A03(r0), 7HC.A07(r0), "meta_ai_voice_nux_accepted")) {
                        enumC4103MBx = EnumC4103MBx.EXISTING_META_AI_VOICE_USER;
                    } else if (5LF.A06(r3).A0U(fbUserSession)) {
                        enumC4103MBx = EnumC4103MBx.NEW_META_AI_VOICE_USER;
                    } else {
                        enumC4103MBx = EnumC4103MBx.NEW_META_AI_USER;
                    }
                } else {
                    if (fOAMessagingAiVoiceLogger != null) {
                        fOAMessagingAiVoiceLogger.markerPointShowVoiceNux();
                    }
                    Gq9 gq12 = MigBottomSheetDialogFragment.A00;
                    C4668MYq c4668MYq4 = new C4668MYq(context, r23, r24, fbUserSession, r16, r17, fOAMessagingAiVoiceLogger, function1, zA1Y2);
                    MetaAIVoiceNuxFragment metaAIVoiceNuxFragment4 = new MetaAIVoiceNuxFragment();
                    metaAIVoiceNuxFragment4.A00 = c4668MYq4;
                    metaAIVoiceNuxFragment4.A1L(r23, "MetaAIVoiceNuxFragment");
                    19I.A0H(r16);
                    5zE.A0E(r24, fbUserSession, 38);
                }
                CaQ caQ7 = CaQ.A0L;
                7HC r113 = 5LF.A06(r3);
                Fv7.A1T(7HC.A02(r113), 7HC.A07(r113), "meta_ai_voice_nux_accepted", zA1Q);
                5LF.A0I(context, fbUserSession, r3, 3RP.A00, caQ7, (String) null, false, false);
                if (zA1Y) {
                    7HC r114 = 5LF.A06(r3);
                    Fv7.A1T(7HC.A02(r114), 7HC.A07(r114), "meta_ai_maiv_2_0_nux_accepted", zA1Q);
                    return;
                }
                return;
            }
            enumC4103MBx = EnumC4103MBx.VOICE_SELECTOR_ONLY;
            if (fOAMessagingAiVoiceLogger != null) {
                fOAMessagingAiVoiceLogger.markerPointShowNewVoiceNux();
            }
            boolean zA03 = 1WZ.A00(context);
            L8U l8uA03 = L8U.A00(fbUserSession, fOAMessagingAiVoiceLogger, function1, r3, 7);
            FbMetaAIVoiceNuxFragment fbMetaAIVoiceNuxFragment4 = new FbMetaAIVoiceNuxFragment();
            fbMetaAIVoiceNuxFragment4.setArguments(08y.A00(7Bs.A1b("AI_AGENT_ENTRY_POINT", r24, Dhh.A0s("SKIP_PERMISSION_REQUEST", zA03), 02y.A00("VOICE_NUX_TYPE", enumC4103MBx))));
            fbMetaAIVoiceNuxFragment4.A00 = new MXJ(l8uA03);
            fbMetaAIVoiceNuxFragment4.A1L(r23, "MetaAIVoiceNuxFragment");
            7HC r115 = 5LF.A06(r3);
            Fv7.A1T(7HC.A02(r115), 7HC.A07(r115), "meta_ai_voice_new_nux_accepted", zA1Q);
            CaQ caQ8 = CaQ.A0L;
            7HC r116 = 5LF.A06(r3);
            Fv7.A1T(7HC.A02(r116), 7HC.A07(r116), "meta_ai_voice_nux_accepted", zA1Q);
            5LF.A0I(context, fbUserSession, r3, 3RP.A00, caQ8, (String) null, false, false);
            if (zA1Y) {
                7HC r117 = 5LF.A06(r3);
                Fv7.A1T(7HC.A02(r117), 7HC.A07(r117), "meta_ai_maiv_2_0_nux_accepted", zA1Q);
                return;
            }
            return;
        }
        if (fOAMessagingAiVoiceLogger != null) {
            fOAMessagingAiVoiceLogger.markerPointConsentFlowStart();
            fOAMessagingAiVoiceLogger.annotateIsConsentFlow(zA1Q);
        }
        if (!z5) {
            if (z3) {
                r0 = 5LF.A06(r3);
                if (4HW.A1X(7HC.A03(r0), 7HC.A07(r0), "meta_ai_voice_nux_accepted")) {
                    enumC4103MBx = EnumC4103MBx.EXISTING_META_AI_VOICE_USER;
                } else if (5LF.A06(r3).A0U(fbUserSession)) {
                    enumC4103MBx = EnumC4103MBx.NEW_META_AI_VOICE_USER;
                } else {
                    enumC4103MBx = EnumC4103MBx.NEW_META_AI_USER;
                }
            } else {
                if (fOAMessagingAiVoiceLogger != null) {
                    fOAMessagingAiVoiceLogger.markerPointShowVoiceNux();
                }
                Gq9 gq13 = MigBottomSheetDialogFragment.A00;
                C4668MYq c4668MYq5 = new C4668MYq(context, r23, r24, fbUserSession, r16, r17, fOAMessagingAiVoiceLogger, function1, zA1Y2);
                MetaAIVoiceNuxFragment metaAIVoiceNuxFragment5 = new MetaAIVoiceNuxFragment();
                metaAIVoiceNuxFragment5.A00 = c4668MYq5;
                metaAIVoiceNuxFragment5.A1L(r23, "MetaAIVoiceNuxFragment");
                19I.A0H(r16);
                5zE.A0E(r24, fbUserSession, 38);
            }
            CaQ caQ9 = CaQ.A0L;
            7HC r118 = 5LF.A06(r3);
            Fv7.A1T(7HC.A02(r118), 7HC.A07(r118), "meta_ai_voice_nux_accepted", zA1Q);
            5LF.A0I(context, fbUserSession, r3, 3RP.A00, caQ9, (String) null, false, false);
            if (zA1Y) {
                7HC r119 = 5LF.A06(r3);
                Fv7.A1T(7HC.A02(r119), 7HC.A07(r119), "meta_ai_maiv_2_0_nux_accepted", zA1Q);
                return;
            }
            return;
        }
        enumC4103MBx = EnumC4103MBx.VOICE_SELECTOR_ONLY;
        if (fOAMessagingAiVoiceLogger != null) {
            fOAMessagingAiVoiceLogger.markerPointShowNewVoiceNux();
        }
        boolean zA04 = 1WZ.A00(context);
        L8U l8uA04 = L8U.A00(fbUserSession, fOAMessagingAiVoiceLogger, function1, r3, 7);
        FbMetaAIVoiceNuxFragment fbMetaAIVoiceNuxFragment5 = new FbMetaAIVoiceNuxFragment();
        fbMetaAIVoiceNuxFragment5.setArguments(08y.A00(7Bs.A1b("AI_AGENT_ENTRY_POINT", r24, Dhh.A0s("SKIP_PERMISSION_REQUEST", zA04), 02y.A00("VOICE_NUX_TYPE", enumC4103MBx))));
        fbMetaAIVoiceNuxFragment5.A00 = new MXJ(l8uA04);
        fbMetaAIVoiceNuxFragment5.A1L(r23, "MetaAIVoiceNuxFragment");
        7HC r1110 = 5LF.A06(r3);
        Fv7.A1T(7HC.A02(r1110), 7HC.A07(r1110), "meta_ai_voice_new_nux_accepted", zA1Q);
        CaQ caQ10 = CaQ.A0L;
        7HC r1111 = 5LF.A06(r3);
        Fv7.A1T(7HC.A02(r1111), 7HC.A07(r1111), "meta_ai_voice_nux_accepted", zA1Q);
        5LF.A0I(context, fbUserSession, r3, 3RP.A00, caQ10, (String) null, false, false);
        if (zA1Y) {
            7HC r1112 = 5LF.A06(r3);
            Fv7.A1T(7HC.A02(r1112), 7HC.A07(r1112), "meta_ai_maiv_2_0_nux_accepted", zA1Q);
            return;
        }
        return;
        18l.A1V(zA1Q, function1);
        if (fOAMessagingAiVoiceLogger != null) {
            fOAMessagingAiVoiceLogger.annotateIsConsentFlow(false);
        }
        z4 = false;
        if (z7) {
            r1 = 5LF.A06(r3);
            if (4HW.A1X(7HC.A03(r1), 7HC.A07(r1), "meta_ai_voice_new_nux_accepted")) {
                r2 = 5LF.A06(r3);
                if (!4HW.A1X(7HC.A03(r2), 7HC.A07(r2), "meta_ai_voice_new_nux_voice_selector_shown")) {
                    if (z4) {
                    }
                }
            }
        }
        property = System.getProperty(18j.A00(297));
        if (property != null) {
            if (property.equals("false")) {
            }
        }
        if (!EndToEnd.isRunningEndToEndTest()) {
            if (fOAMessagingAiVoiceLogger != null) {
                fOAMessagingAiVoiceLogger.markerPointConsentFlowStart();
                fOAMessagingAiVoiceLogger.annotateIsConsentFlow(zA1Q);
            }
            if (!z5) {
                if (z3) {
                    r0 = 5LF.A06(r3);
                    if (4HW.A1X(7HC.A03(r0), 7HC.A07(r0), "meta_ai_voice_nux_accepted")) {
                        enumC4103MBx = EnumC4103MBx.EXISTING_META_AI_VOICE_USER;
                    } else if (5LF.A06(r3).A0U(fbUserSession)) {
                        enumC4103MBx = EnumC4103MBx.NEW_META_AI_VOICE_USER;
                    } else {
                        enumC4103MBx = EnumC4103MBx.NEW_META_AI_USER;
                    }
                } else {
                    if (fOAMessagingAiVoiceLogger != null) {
                        fOAMessagingAiVoiceLogger.markerPointShowVoiceNux();
                    }
                    Gq9 gq14 = MigBottomSheetDialogFragment.A00;
                    C4668MYq c4668MYq6 = new C4668MYq(context, r23, r24, fbUserSession, r16, r17, fOAMessagingAiVoiceLogger, function1, zA1Y2);
                    MetaAIVoiceNuxFragment metaAIVoiceNuxFragment6 = new MetaAIVoiceNuxFragment();
                    metaAIVoiceNuxFragment6.A00 = c4668MYq6;
                    metaAIVoiceNuxFragment6.A1L(r23, "MetaAIVoiceNuxFragment");
                    19I.A0H(r16);
                    5zE.A0E(r24, fbUserSession, 38);
                }
                CaQ caQ11 = CaQ.A0L;
                7HC r1113 = 5LF.A06(r3);
                Fv7.A1T(7HC.A02(r1113), 7HC.A07(r1113), "meta_ai_voice_nux_accepted", zA1Q);
                5LF.A0I(context, fbUserSession, r3, 3RP.A00, caQ11, (String) null, false, false);
                if (zA1Y) {
                    7HC r1114 = 5LF.A06(r3);
                    Fv7.A1T(7HC.A02(r1114), 7HC.A07(r1114), "meta_ai_maiv_2_0_nux_accepted", zA1Q);
                    return;
                }
                return;
            }
            enumC4103MBx = EnumC4103MBx.VOICE_SELECTOR_ONLY;
            if (fOAMessagingAiVoiceLogger != null) {
                fOAMessagingAiVoiceLogger.markerPointShowNewVoiceNux();
            }
            boolean zA05 = 1WZ.A00(context);
            L8U l8uA05 = L8U.A00(fbUserSession, fOAMessagingAiVoiceLogger, function1, r3, 7);
            FbMetaAIVoiceNuxFragment fbMetaAIVoiceNuxFragment6 = new FbMetaAIVoiceNuxFragment();
            fbMetaAIVoiceNuxFragment6.setArguments(08y.A00(7Bs.A1b("AI_AGENT_ENTRY_POINT", r24, Dhh.A0s("SKIP_PERMISSION_REQUEST", zA05), 02y.A00("VOICE_NUX_TYPE", enumC4103MBx))));
            fbMetaAIVoiceNuxFragment6.A00 = new MXJ(l8uA05);
            fbMetaAIVoiceNuxFragment6.A1L(r23, "MetaAIVoiceNuxFragment");
            7HC r1115 = 5LF.A06(r3);
            Fv7.A1T(7HC.A02(r1115), 7HC.A07(r1115), "meta_ai_voice_new_nux_accepted", zA1Q);
            CaQ caQ12 = CaQ.A0L;
            7HC r1116 = 5LF.A06(r3);
            Fv7.A1T(7HC.A02(r1116), 7HC.A07(r1116), "meta_ai_voice_nux_accepted", zA1Q);
            5LF.A0I(context, fbUserSession, r3, 3RP.A00, caQ12, (String) null, false, false);
            if (zA1Y) {
                7HC r1117 = 5LF.A06(r3);
                Fv7.A1T(7HC.A02(r1117), 7HC.A07(r1117), "meta_ai_maiv_2_0_nux_accepted", zA1Q);
                return;
            }
            return;
        }
        if (fOAMessagingAiVoiceLogger != null) {
            fOAMessagingAiVoiceLogger.markerPointConsentFlowStart();
            fOAMessagingAiVoiceLogger.annotateIsConsentFlow(zA1Q);
        }
        if (!z5) {
            if (z3) {
                r0 = 5LF.A06(r3);
                if (4HW.A1X(7HC.A03(r0), 7HC.A07(r0), "meta_ai_voice_nux_accepted")) {
                    enumC4103MBx = EnumC4103MBx.EXISTING_META_AI_VOICE_USER;
                } else if (5LF.A06(r3).A0U(fbUserSession)) {
                    enumC4103MBx = EnumC4103MBx.NEW_META_AI_VOICE_USER;
                } else {
                    enumC4103MBx = EnumC4103MBx.NEW_META_AI_USER;
                }
            } else {
                if (fOAMessagingAiVoiceLogger != null) {
                    fOAMessagingAiVoiceLogger.markerPointShowVoiceNux();
                }
                Gq9 gq15 = MigBottomSheetDialogFragment.A00;
                C4668MYq c4668MYq7 = new C4668MYq(context, r23, r24, fbUserSession, r16, r17, fOAMessagingAiVoiceLogger, function1, zA1Y2);
                MetaAIVoiceNuxFragment metaAIVoiceNuxFragment7 = new MetaAIVoiceNuxFragment();
                metaAIVoiceNuxFragment7.A00 = c4668MYq7;
                metaAIVoiceNuxFragment7.A1L(r23, "MetaAIVoiceNuxFragment");
                19I.A0H(r16);
                5zE.A0E(r24, fbUserSession, 38);
            }
            CaQ caQ13 = CaQ.A0L;
            7HC r1118 = 5LF.A06(r3);
            Fv7.A1T(7HC.A02(r1118), 7HC.A07(r1118), "meta_ai_voice_nux_accepted", zA1Q);
            5LF.A0I(context, fbUserSession, r3, 3RP.A00, caQ13, (String) null, false, false);
            if (zA1Y) {
                7HC r1119 = 5LF.A06(r3);
                Fv7.A1T(7HC.A02(r1119), 7HC.A07(r1119), "meta_ai_maiv_2_0_nux_accepted", zA1Q);
                return;
            }
            return;
        }
        enumC4103MBx = EnumC4103MBx.VOICE_SELECTOR_ONLY;
        if (fOAMessagingAiVoiceLogger != null) {
            fOAMessagingAiVoiceLogger.markerPointShowNewVoiceNux();
        }
        boolean zA06 = 1WZ.A00(context);
        L8U l8uA06 = L8U.A00(fbUserSession, fOAMessagingAiVoiceLogger, function1, r3, 7);
        FbMetaAIVoiceNuxFragment fbMetaAIVoiceNuxFragment7 = new FbMetaAIVoiceNuxFragment();
        fbMetaAIVoiceNuxFragment7.setArguments(08y.A00(7Bs.A1b("AI_AGENT_ENTRY_POINT", r24, Dhh.A0s("SKIP_PERMISSION_REQUEST", zA06), 02y.A00("VOICE_NUX_TYPE", enumC4103MBx))));
        fbMetaAIVoiceNuxFragment7.A00 = new MXJ(l8uA06);
        fbMetaAIVoiceNuxFragment7.A1L(r23, "MetaAIVoiceNuxFragment");
        7HC r11110 = 5LF.A06(r3);
        Fv7.A1T(7HC.A02(r11110), 7HC.A07(r11110), "meta_ai_voice_new_nux_accepted", zA1Q);
        CaQ caQ14 = CaQ.A0L;
        7HC r11111 = 5LF.A06(r3);
        Fv7.A1T(7HC.A02(r11111), 7HC.A07(r11111), "meta_ai_voice_nux_accepted", zA1Q);
        5LF.A0I(context, fbUserSession, r3, 3RP.A00, caQ14, (String) null, false, false);
        if (zA1Y) {
            7HC r11112 = 5LF.A06(r3);
            Fv7.A1T(7HC.A02(r11112), 7HC.A07(r11112), "meta_ai_maiv_2_0_nux_accepted", zA1Q);
            return;
        }
        return;
        18l.A1V(zA1Q, function1);
        if (fOAMessagingAiVoiceLogger != null) {
            fOAMessagingAiVoiceLogger.annotateIsConsentFlow(false);
        }
    }
}
