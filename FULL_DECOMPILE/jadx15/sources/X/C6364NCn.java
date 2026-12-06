package X;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.psi.util.PsiUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.muteng.common.MutationEngine;
import com.facebook.messenger.neue.MainActivity;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.graphql.repository.GraphQLNotesRepository;
import com.facebook.presence.status.data.model.StatusCreationModel;
import com.facebook.rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.metaaivoicestate.api.gen.ChatHistory;
import com.facebook.rsys.metaaivoicestate.gen.ClientInstruction;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiBotContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiCaption;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiUserContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;
import com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan;
import com.facebook.rsys.metaaivoicestate.gen.PsiToolRequest;
import com.facebook.rsys.metaaivoicestate.gen.TurnMetaData;
import com.facebook.user.model.User;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NCn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6364NCn implements Sen {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C6364NCn(int i, Object obj, Object obj2, Object obj3) {
        this.$t = i;
        this.A02 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d5 A[Catch: Exception -> 0x00f6, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f6, blocks: (B:39:0x00cc, B:40:0x00cf, B:42:0x00d5, B:36:0x00b3), top: B:55:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    public final Object A00(List list, 5Bx r15) {
        boolean z;
        NGZ ngz;
        Object objAgE;
        C4322MKt c4322MKt;
        GraphQLNotesRepository graphQLNotesRepository;
        StatusCreationModel statusCreationModel;
        String str;
        if (r15 instanceof NGZ) {
            z = ((NGZ) r15).$t == 6;
        }
        if (z) {
            ngz = (NGZ) r15;
            int i = ngz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                ngz.A00 = i - Integer.MIN_VALUE;
            } else {
                ngz = new NGZ(this, r15, 6);
            }
        } else {
            ngz = new NGZ(this, r15, 6);
        }
        Object objAgu = ngz.A03;
        1HI r2 = 1HI.A02;
        int i2 = ngz.A00;
        try {
            if (i2 == 0) {
                04M.A01(objAgu);
                if (!list.isEmpty()) {
                    list.get(0);
                    list.get(0);
                    int iOrdinal = ((9ef) list.get(0)).A04.ordinal();
                    if (iOrdinal == 0 || iOrdinal == 1) {
                        S2a s2a = new S2a();
                        String str2 = ((9ef) list.get(0)).A06;
                        ngz.A01 = null;
                        ngz.A00 = 1;
                        objAgu = s2a.Agu(str2);
                        if (objAgu == r2) {
                            return r2;
                        }
                        GraphQLNotesRepository graphQLNotesRepository2 = (GraphQLNotesRepository) ANS.A0j(this.A01);
                        C2492Ld0 c2492Ld0A00 = MSC.A00((StatusCreationModel) objAgu);
                        Object obj = 1DD.A00(134).get();
                        csz.A0a(obj);
                        User user = (User) obj;
                        graphQLNotesRepository2.AdT(new NoteWithUserInfo(GraphQLNotesRepository.A00(c2492Ld0A00, 7Bs.A07(user)), user));
                    } else if (iOrdinal != 2) {
                        if (iOrdinal == 4) {
                            190.A03(213720);
                            AbstractC1600L6t.A1I((Context) this.A00, 2132038389);
                            c4322MKt = (C4322MKt) this.A02;
                            graphQLNotesRepository = (GraphQLNotesRepository) ANS.A0j(this.A01);
                            NGZ.A01(ngz, 4);
                        } else if (iOrdinal == 5) {
                            c4322MKt = (C4322MKt) this.A02;
                            graphQLNotesRepository = (GraphQLNotesRepository) ANS.A0j(this.A01);
                            ngz.A01 = null;
                            ngz.A00 = 5;
                        }
                        graphQLNotesRepository.AgO(0L);
                        objAgE = ((MutationEngine) 19I.A0F(c4322MKt.A01)).AgE(7zw.A03, ngz);
                        if (objAgE != r2) {
                            objAgE = Unit.INSTANCE;
                        }
                        if (objAgE == r2) {
                            return r2;
                        }
                    } else {
                        S2a s2a2 = new S2a();
                        String str3 = ((9ef) list.get(0)).A06;
                        ngz.A01 = null;
                        ngz.A00 = 2;
                        objAgu = s2a2.Agu(str3);
                        if (objAgu == r2) {
                            return r2;
                        }
                        statusCreationModel = (StatusCreationModel) objAgu;
                        str = statusCreationModel.A0A;
                        if (str != null) {
                            ((C5332Mmc) 1DJ.A06(((C4322MKt) this.A02).A00, 131423)).A09(statusCreationModel.A01, statusCreationModel.A02, str, statusCreationModel.A06, statusCreationModel.A07, MSB.A00(statusCreationModel.A0E));
                        }
                        MutationEngine mutationEngine = (MutationEngine) 19I.A0F(((C4322MKt) this.A02).A01);
                        7zw r1 = 7zw.A03;
                        ngz.A01 = null;
                        ngz.A00 = 3;
                        objAgE = mutationEngine.AgE(r1, ngz);
                        if (objAgE == r2) {
                            return r2;
                        }
                    }
                }
            } else if (i2 == 1) {
                04M.A01(objAgu);
                GraphQLNotesRepository graphQLNotesRepository3 = (GraphQLNotesRepository) ANS.A0j(this.A01);
                C2492Ld0 c2492Ld0A01 = MSC.A00((StatusCreationModel) objAgu);
                Object obj2 = 1DD.A00(134).get();
                csz.A0a(obj2);
                User user2 = (User) obj2;
                graphQLNotesRepository3.AdT(new NoteWithUserInfo(GraphQLNotesRepository.A00(c2492Ld0A01, 7Bs.A07(user2)), user2));
            } else if (i2 == 2) {
                04M.A01(objAgu);
                statusCreationModel = (StatusCreationModel) objAgu;
                str = statusCreationModel.A0A;
                if (str != null) {
                    ((C5332Mmc) 1DJ.A06(((C4322MKt) this.A02).A00, 131423)).A09(statusCreationModel.A01, statusCreationModel.A02, str, statusCreationModel.A06, statusCreationModel.A07, MSB.A00(statusCreationModel.A0E));
                }
                MutationEngine mutationEngine2 = (MutationEngine) 19I.A0F(((C4322MKt) this.A02).A01);
                7zw r3 = 7zw.A03;
                ngz.A01 = null;
                ngz.A00 = 3;
                objAgE = mutationEngine2.AgE(r3, ngz);
                if (objAgE == r2) {
                    return r2;
                }
            } else {
                if (i2 != 3 && i2 != 4 && i2 != 5) {
                    throw 18k.A0i();
                }
                04M.A01(objAgu);
            }
        } catch (Exception e) {
            0sS.A0H("StatusOptimisticCreationHandler", "Failed to log composer_post_success", e);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:109:0x0267  */
    /* JADX WARN: Code duplicated, block: B:111:0x0270 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0272  */
    /* JADX WARN: Code duplicated, block: B:114:0x0287  */
    /* JADX WARN: Code duplicated, block: B:117:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:118:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:187:0x0450  */
    /* JADX WARN: Code duplicated, block: B:189:0x0454  */
    /* JADX WARN: Code duplicated, block: B:192:0x045e  */
    /* JADX WARN: Code duplicated, block: B:198:0x0478 A[LOOP:0: B:198:0x0478->B:276:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:203:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:205:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:216:0x0510  */
    /* JADX WARN: Code duplicated, block: B:252:0x0580  */
    /* JADX WARN: Code duplicated, block: B:254:0x0584  */
    /* JADX WARN: Code duplicated, block: B:256:0x058a  */
    /* JADX WARN: Code duplicated, block: B:258:0x058f  */
    /* JADX WARN: Code duplicated, block: B:260:0x0595  */
    /* JADX WARN: Code duplicated, block: B:261:0x059a  */
    /* JADX WARN: Code duplicated, block: B:262:0x059f  */
    /* JADX WARN: Code duplicated, block: B:264:0x05a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:265:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:266:0x05ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:267:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:269:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
    public final Object emit(Object obj, 5Bx r57) throws 0Up {
        FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLogger;
        MetaAiBotContent metaAiBotContent;
        String strA00;
        ClientInstruction clientInstruction;
        Object obj2;
        int i;
        String str;
        String str2;
        5o8 r3;
        TurnMetaData turnMetaData;
        String str3;
        WeakReference weakReference;
        C4708MaK c4708MaK;
        Yoq yoq;
        Object value;
        C4708MaK c4708MaK2;
        C4708MaK c4708MaK3;
        String str4;
        QJa qJa;
        MetaAiCaption metaAiCaption;
        FOAMessagingAiVoicePromptLogger fOAMessagingAiVoicePromptLoggerA00;
        boolean z;
        MetaAiCaption metaAiCaption2;
        MetaAiCaption metaAiCaption3;
        TurnMetaData turnMetaData2;
        String str5;
        5jS r4;
        C2502LdD c2502LdD;
        NUU nuu;
        NUT nutBkI;
        cql cqlVarADU;
        Object c3962M6g;
        switch (this.$t) {
            case 0:
                Object obj3 = ((04J) obj).value;
                if (04J.A00(obj3) != null) {
                    r4 = (5jS) this.A00;
                    c2502LdD = new C2502LdD(C5754Mv0.A00, null, QJa.A00);
                } else {
                    if (obj3 instanceof 04K) {
                        obj3 = null;
                    }
                    63B r2 = (63B) obj3;
                    if (r2 == null || (nuu = (NUU) r2.Cue()) == null || (nutBkI = nuu.BkI()) == null || (cqlVarADU = nutBkI.ADU()) == null) {
                        r4 = (5jS) this.A00;
                    } else {
                        C2495Ld6 c2495Ld6A03 = bLr.A03((FbUserSession) this.A01, cqlVarADU, (ThreadKey) this.A02);
                        r4 = (5jS) this.A00;
                        if (c2495Ld6A03 != null) {
                            c2502LdD = new C2502LdD(C5757Mv3.A00, null, Collections.singletonList(c2495Ld6A03));
                        }
                    }
                    c2502LdD = new C2502LdD(C5754Mv0.A00, null, QJa.A00);
                }
                r4.G1D(c2502LdD);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                return A00((List) obj, r57);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C4418MOt c4418MOt = (C4418MOt) obj;
                5Ch r9 = c4418MOt.A00;
                MetaAiVoiceState metaAiVoiceState = c4418MOt.A01;
                AbstractC4520MSx abstractC4520MSxA00 = AbstractC4947MeH.A00(r9, metaAiVoiceState);
                MessengerMetaAiRealTimeSessionController messengerMetaAiRealTimeSessionController = (MessengerMetaAiRealTimeSessionController) this.A02;
                19I.A0H(messengerMetaAiRealTimeSessionController.A01);
                FbUserSession fbUserSession = messengerMetaAiRealTimeSessionController.A00;
                if ((18k.A1Y(18l.A0N(fbUserSession, 0), 36318707315062623L) || 18k.A1Y(1B2.A06(), 72340701106805588L)) && (fOAMessagingAiVoiceLogger = (FOAMessagingAiVoiceLogger) this.A00) != null) {
                    fOAMessagingAiVoiceLogger.trackVoiceResponse(abstractC4520MSxA00, (metaAiVoiceState == null || (metaAiBotContent = metaAiVoiceState.botContent) == null) ? null : metaAiBotContent.botResponseId);
                }
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionBS0 = messengerMetaAiRealTimeSessionController.BS0();
                FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLogger2 = (FOAMessagingAiVoiceLogger) this.A00;
                MetaAiVoiceState metaAiVoiceState2 = c4418MOt.A01;
                Integer numValueOf = (metaAiVoiceState2 == null || (turnMetaData2 = metaAiVoiceState2.turnMetaData) == null || (str5 = turnMetaData2.turnUuid) == null) ? null : Integer.valueOf(str5.hashCode());
                FOAMessagingAiVoicePromptLogger fOAMessagingAiVoicePromptLoggerA01 = ((C3898M3o) 1DJ.A06(fbUserSession, 131290)).A00(MVV.A00);
                if (fOAMessagingAiVoicePromptLoggerA01 != null) {
                    fOAMessagingAiVoicePromptLoggerA01.markerPointVoiceSessionStatus(abstractC4520MSxA00);
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    Integer num = MVV.A00;
                    if (num == null || iIntValue != num.intValue()) {
                        if ((AbstractC4520MSx.A00(abstractC4520MSxA00) || abstractC4520MSxA00.equals(C3913M4d.A00)) && ((fOAMessagingAiVoicePromptLoggerA00 = ((C3898M3o) 1DJ.A06(fbUserSession, 131290)).A00(numValueOf)) == null || !fOAMessagingAiVoicePromptLoggerA00.isMarkerOn())) {
                            if (fOAMessagingAiVoicePromptLoggerA01 != null) {
                                if (fOAMessagingAiVoicePromptLoggerA01.isFirstResponseReceived()) {
                                    fOAMessagingAiVoicePromptLoggerA01.onEndFlowSucceed("User starts a new prompt");
                                } else {
                                    fOAMessagingAiVoicePromptLoggerA01.onEndFlowCancel("User starts a new prompt");
                                }
                            }
                            z = false;
                        } else if (!abstractC4520MSxA00.equals(M4Z.A00)) {
                            MetaAiVoiceState metaAiVoiceState3 = c4418MOt.A01;
                            String str6 = null;
                            if (metaAiVoiceState3 != null) {
                                MetaAiUserContent metaAiUserContent = metaAiVoiceState3.userContent;
                                String str7 = (metaAiUserContent == null || (metaAiCaption3 = metaAiUserContent.caption) == null) ? null : metaAiCaption3.text;
                                MetaAiBotContent metaAiBotContent2 = metaAiVoiceState3.botContent;
                                if (metaAiBotContent2 != null && (metaAiCaption2 = metaAiBotContent2.caption) != null) {
                                    str6 = metaAiCaption2.text;
                                }
                                if (str7 == null && str6 != null && abstractC4520MSxA00.equals(C3912M4c.A00)) {
                                    if (fOAMessagingAiVoicePromptLoggerA01 != null) {
                                        if (fOAMessagingAiVoicePromptLoggerA01.isFirstResponseReceived()) {
                                            fOAMessagingAiVoicePromptLoggerA01.onEndFlowSucceed("proactive_prompt_complete");
                                        } else {
                                            fOAMessagingAiVoicePromptLoggerA01.onEndFlowCancel("User starts a new prompt");
                                        }
                                    }
                                    z = true;
                                }
                            }
                        } else if (fOAMessagingAiVoicePromptLoggerA01 != null) {
                            fOAMessagingAiVoicePromptLoggerA01.onEndFlowSucceed("response_complete");
                        }
                        MVV.A00(metaAiRsysSdkRealTimeSessionBS0, fOAMessagingAiVoiceLogger2, fbUserSession, abstractC4520MSxA00, c4418MOt, iIntValue, z);
                    } else if (abstractC4520MSxA00 instanceof C3914M4e) {
                        if (((C3914M4e) abstractC4520MSxA00).A01) {
                            if (fOAMessagingAiVoicePromptLoggerA01 != null) {
                                if (fOAMessagingAiVoicePromptLoggerA01.isFirstResponseReceived()) {
                                    fOAMessagingAiVoicePromptLoggerA01.onEndFlowSucceed("user_ends_voice_session");
                                } else {
                                    fOAMessagingAiVoicePromptLoggerA01.onEndFlowCancel("user_ends_voice_session");
                                }
                            }
                        } else if (fOAMessagingAiVoicePromptLoggerA01 != null) {
                            strA00 = "connection_dropped";
                            fOAMessagingAiVoicePromptLoggerA01.onEndFlowFail(strA00);
                        }
                    } else if (abstractC4520MSxA00 instanceof M4Y) {
                        if (fOAMessagingAiVoicePromptLoggerA01 != null) {
                            strA00 = AbstractC4519MSw.A00(((M4Y) abstractC4520MSxA00).A00);
                            fOAMessagingAiVoicePromptLoggerA01.onEndFlowFail(strA00);
                        }
                    } else if ((abstractC4520MSxA00 instanceof C3912M4c) && fOAMessagingAiVoicePromptLoggerA01 != null) {
                        fOAMessagingAiVoicePromptLoggerA01.markerPointFirstResponseReceived();
                    }
                } else if (abstractC4520MSxA00 instanceof C3914M4e) {
                    if (((C3914M4e) abstractC4520MSxA00).A01) {
                        if (fOAMessagingAiVoicePromptLoggerA01 != null) {
                            if (fOAMessagingAiVoicePromptLoggerA01.isFirstResponseReceived()) {
                                fOAMessagingAiVoicePromptLoggerA01.onEndFlowSucceed("user_ends_voice_session");
                            } else {
                                fOAMessagingAiVoicePromptLoggerA01.onEndFlowCancel("user_ends_voice_session");
                            }
                        }
                    } else if (fOAMessagingAiVoicePromptLoggerA01 != null) {
                        strA00 = "connection_dropped";
                        fOAMessagingAiVoicePromptLoggerA01.onEndFlowFail(strA00);
                    }
                } else if (abstractC4520MSxA00 instanceof M4Y) {
                    if (fOAMessagingAiVoicePromptLoggerA01 != null) {
                        strA00 = AbstractC4519MSw.A00(((M4Y) abstractC4520MSxA00).A00);
                        fOAMessagingAiVoicePromptLoggerA01.onEndFlowFail(strA00);
                    }
                } else if (abstractC4520MSxA00 instanceof C3912M4c) {
                    fOAMessagingAiVoicePromptLoggerA01.markerPointFirstResponseReceived();
                }
                if (r9 instanceof C2549LeX) {
                    C2549LeX c2549LeX = (C2549LeX) r9;
                    FbUserSession fbUserSession2 = messengerMetaAiRealTimeSessionController.A00;
                    csz.A0q(fbUserSession2, 0);
                    FOAMessagingAiVoicePromptLogger fOAMessagingAiVoicePromptLoggerA02 = ((C3898M3o) 1DJ.A06(fbUserSession2, 131290)).A00(MVV.A00);
                    if (fOAMessagingAiVoicePromptLoggerA02 != null) {
                        if (fOAMessagingAiVoicePromptLoggerA02.isFirstResponseReceived()) {
                            fOAMessagingAiVoicePromptLoggerA02.onEndFlowSucceed("user_ends_voice_session");
                        } else {
                            fOAMessagingAiVoicePromptLoggerA02.onEndFlowCancel("user_ends_voice_session");
                        }
                    }
                    MVV.A00 = null;
                    if (fOAMessagingAiVoiceLogger2 != null) {
                        fOAMessagingAiVoiceLogger2.markerPointEndObservingSession();
                        fOAMessagingAiVoiceLogger2.annotateConnectionEndReason(String.valueOf(c2549LeX.A00));
                        fOAMessagingAiVoiceLogger2.annotateConnectionEndSubreason(c2549LeX.A01);
                        fOAMessagingAiVoiceLogger2.annotateIsConnectionDropped(c2549LeX.A02);
                    }
                    3Da r11 = (3Da) 19I.A0F(messengerMetaAiRealTimeSessionController.A08);
                    r11.A04(false);
                    Yoq yoq2 = r11.A03;
                    if (yoq2.getValue() != null) {
                        r11.A06.Fpa((Object) null);
                        yoq2.Fpa((Object) null);
                    }
                    5Jf r0 = messengerMetaAiRealTimeSessionController.A0K;
                    if (r0 != null) {
                        r0.AUe((CancellationException) null);
                    }
                    messengerMetaAiRealTimeSessionController.A0K = null;
                    5Jf r1 = messengerMetaAiRealTimeSessionController.A0J;
                    if (r1 != null) {
                        r1.AUe((CancellationException) null);
                    }
                    messengerMetaAiRealTimeSessionController.A0J = null;
                    if (fOAMessagingAiVoiceLogger2 != null) {
                        if (fOAMessagingAiVoiceLogger2.isInitialConnectionConnected()) {
                            fOAMessagingAiVoiceLogger2.onEndFlowSucceed();
                        } else {
                            csz.A0q(c2549LeX, 0);
                            String str8 = c2549LeX.A01;
                            if (str8 == null) {
                                str8 = "user_cancelled_before_connected";
                            } else if (str8.startsWith("[rsys] CallTimeout")) {
                                str8 = "connection_timeout";
                            } else if (QJX.A19(str8)) {
                                str8 = "user_cancelled_before_connected";
                            }
                            fOAMessagingAiVoiceLogger2.onEndFlowCancel(str8);
                        }
                    }
                    C5233MkC c5233MkC = messengerMetaAiRealTimeSessionController.A0A;
                    if (c5233MkC != null) {
                        c5233MkC.A0G = false;
                        c5233MkC.A0C = null;
                        C5043Mfu c5043Mfu = (C5043Mfu) c5233MkC.A0E.getValue();
                        c5043Mfu.A02.post(new N97(c5043Mfu));
                        c5233MkC.A06.A02();
                    }
                } else if ((r9 instanceof 1xe) && fOAMessagingAiVoiceLogger2 != null) {
                    fOAMessagingAiVoiceLogger2.markerPointObserverInitialConnectionConnected();
                }
                C5233MkC c5233MkC2 = messengerMetaAiRealTimeSessionController.A0A;
                if (c5233MkC2 == null) {
                    if (metaAiVoiceState != null) {
                        clientInstruction = metaAiVoiceState.clientInstruction;
                        if (clientInstruction != null) {
                            obj2 = this.A01;
                            csz.A0f(obj2);
                            i = clientInstruction.instructionType;
                            if (i != 0) {
                                0sS.A0E("MessengerMetaAiVoiceClientInstructionUtil", "Unknown instruction");
                            } else if (i == 1) {
                                str = clientInstruction.turnId;
                                str2 = clientInstruction.requestId;
                                r3 = (5o8) 1DJ.A06(fbUserSession, 81953);
                                if (r3.A03(B5K.A09)) {
                                    Application applicationA00 = 0ZN.A00();
                                    Intent intent = new Intent(0ZN.A00(), (Class<?>) MainActivity.class);
                                    intent.putExtra("EXTRA_LAUNCH_META_AI_SUMMARY_NUX_FOR_VOICE", true);
                                    0e7.A09(applicationA00, intent);
                                } else {
                                    1G9.A07(new NHe(r3, obj2, str2, str, null, 4), 1EX.A08());
                                }
                            }
                        }
                    }
                } else if (metaAiVoiceState != null) {
                    AbstractC4520MSx abstractC4520MSxA01 = AbstractC4947MeH.A00(c4418MOt.A00, metaAiVoiceState);
                    if (AbstractC4520MSx.A00(abstractC4520MSxA01)) {
                        19I.A0D(c5233MkC2.A04).dropAllInstancesOfMarker(544418043);
                        c5233MkC2.A00 = new Random().nextInt();
                        19I.A0D(c5233MkC2.A04).markerStart(544418043, c5233MkC2.A00);
                        19I.A0D(c5233MkC2.A04).markerAnnotate(544418043, c5233MkC2.A00, 4HV.A00(1758), "voice");
                    } else if (abstractC4520MSxA01.equals(C3912M4c.A00)) {
                        FbUserSession fbUserSession3 = c5233MkC2.A01;
                        if (18k.A1Y(1B2.A09(), 36319944263351722L)) {
                            PsiToolRequest psiToolRequest = metaAiVoiceState.psiToolRequest;
                            PsiToolQueryPlan psiToolQueryPlan = psiToolRequest != null ? psiToolRequest.psiToolQueryPlan : null;
                            MetaAiUserContent metaAiUserContent2 = metaAiVoiceState.userContent;
                            String str9 = (metaAiUserContent2 == null || (metaAiCaption = metaAiUserContent2.caption) == null) ? null : metaAiCaption.text;
                            if (str9 == null) {
                                str9 = "";
                            }
                            if (psiToolRequest != null && psiToolQueryPlan != null) {
                                if ("UNREAD_SUMMARY".equals(psiToolQueryPlan.queryType)) {
                                    PsiUtil.A0F(fbUserSession3, new Flu(c5233MkC2, metaAiVoiceState, psiToolRequest, psiToolQueryPlan, str9, 1));
                                } else if (psiToolQueryPlan.queries.isEmpty() || str9.length() == 0) {
                                    c5233MkC2.A06.A02();
                                    WeakReference weakReference2 = c5233MkC2.A0C;
                                    if (weakReference2 != null && (c4708MaK3 = (C4708MaK) weakReference2.get()) != null) {
                                        c4708MaK3.A01(null, null, false);
                                    }
                                    c5233MkC2.A0F = false;
                                    c5233MkC2.A0A = null;
                                    19I.A0D(c5233MkC2.A04).markerDrop(544418043, c5233MkC2.A00);
                                } else {
                                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = c5233MkC2.A08.A0B;
                                    if (metaAiRsysSdkRealTimeSession != null) {
                                        metaAiRsysSdkRealTimeSession.Fdh(6);
                                    }
                                    19I.A0D(c5233MkC2.A04).markerPoint(544418043, c5233MkC2.A00, "psi_query_plan_received");
                                    C4719MaX c4719MaX = c5233MkC2.A06;
                                    TurnMetaData turnMetaData3 = metaAiVoiceState.turnMetaData;
                                    if (turnMetaData3 == null || (str4 = turnMetaData3.turnUuid) == null) {
                                        str4 = "";
                                    }
                                    c4719MaX.A07 = str4;
                                    c4719MaX.A06 = psiToolRequest.requestId;
                                    c4719MaX.A04 = str9;
                                    c4719MaX.A01 = new ChatHistory(001.A0z());
                                    String str10 = psiToolQueryPlan.queryType;
                                    c4719MaX.A05 = str10 != null ? str10 : "";
                                    c4719MaX.A02 = psiToolQueryPlan.contextWindowAbove;
                                    c4719MaX.A03 = psiToolQueryPlan.contextWindowBelow;
                                    ArrayList arrayList = psiToolQueryPlan.conversations;
                                    csz.A0Z(arrayList);
                                    if (csz.areEqual(QJb.A0y(arrayList), "ALL")) {
                                        qJa = QJa.A00;
                                    } else {
                                        qJa = psiToolQueryPlan.conversations;
                                        csz.A0Z(qJa);
                                    }
                                    ArrayList arrayList2 = psiToolQueryPlan.threadIdsToExclude;
                                    csz.A0Z(arrayList2);
                                    ArrayList arrayList3 = psiToolQueryPlan.queries;
                                    csz.A0Z(arrayList3);
                                    Long l = psiToolQueryPlan.timeStart;
                                    Long l2 = psiToolQueryPlan.timeEnd;
                                    Integer num2 = psiToolQueryPlan.maxRelevant;
                                    Integer num3 = psiToolQueryPlan.maxRelevantPerQuery;
                                    Integer num4 = psiToolQueryPlan.minRelevantPerQuery;
                                    Integer num5 = psiToolQueryPlan.distanceThreshold;
                                    PsiUtil.A0D(fbUserSession3, num5 != null ? Double.valueOf(num5.intValue()) : null, num2, num3, num4, psiToolQueryPlan.contextWindowAbove, psiToolQueryPlan.contextWindowBelow, psiToolQueryPlan.includeLastNMessages, psiToolQueryPlan.maxTotal, l, l2, psiToolQueryPlan.queryType, qJa, arrayList2, arrayList3, new NON(c5233MkC2, psiToolRequest, str9, 10));
                                }
                                String str11 = psiToolRequest.requestId;
                                if (str11 != null) {
                                    PsiUtil.A0E(c5233MkC2.A01, str11, new NOZ(str11, c5233MkC2, 16));
                                }
                                L8I.A0S(c5233MkC2, 1EX.A00(), 1EX.A08(), 95);
                            } else if (c5233MkC2.A0F) {
                                turnMetaData = metaAiVoiceState.turnMetaData;
                                if (turnMetaData != null) {
                                    str3 = turnMetaData.turnUuid;
                                } else {
                                    str3 = null;
                                }
                                if (!csz.areEqual(str3, c5233MkC2.A0A)) {
                                    weakReference = c5233MkC2.A0C;
                                    if (weakReference != null && (c4708MaK = (C4708MaK) weakReference.get()) != null) {
                                        LDY ldy = c4708MaK.A00;
                                        long j = LDY.A0w;
                                        yoq = ldy.A0c;
                                        if (AbstractC1600L6t.A0f(yoq).A04 != null) {
                                            do {
                                                value = yoq.getValue();
                                            } while (!yoq.AYl(value, C5338Mmi.A00(null, null, null, null, null, null, null, null, null, (C5338Mmi) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, -1, 2015, false, false, false, false, false, false, false, false, true, false)));
                                        }
                                    }
                                    c5233MkC2.A0F = false;
                                }
                                TurnMetaData turnMetaData4 = metaAiVoiceState.turnMetaData;
                                c5233MkC2.A0A = turnMetaData4 != null ? turnMetaData4.turnUuid : null;
                                19I.A0D(c5233MkC2.A04).markerEnd(544418043, c5233MkC2.A00, (short) 2);
                            } else {
                                TurnMetaData turnMetaData5 = metaAiVoiceState.turnMetaData;
                                if (csz.areEqual(turnMetaData5 != null ? turnMetaData5.turnUuid : null, c5233MkC2.A0A)) {
                                    turnMetaData = metaAiVoiceState.turnMetaData;
                                    if (turnMetaData != null) {
                                        str3 = turnMetaData.turnUuid;
                                    } else {
                                        str3 = null;
                                    }
                                    if (!csz.areEqual(str3, c5233MkC2.A0A)) {
                                        weakReference = c5233MkC2.A0C;
                                        if (weakReference != null) {
                                            LDY ldy2 = c4708MaK.A00;
                                            long j2 = LDY.A0w;
                                            yoq = ldy2.A0c;
                                            if (AbstractC1600L6t.A0f(yoq).A04 != null) {
                                                do {
                                                    value = yoq.getValue();
                                                } while (!yoq.AYl(value, C5338Mmi.A00(null, null, null, null, null, null, null, null, null, (C5338Mmi) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, -1, 2015, false, false, false, false, false, false, false, false, true, false)));
                                            }
                                        }
                                        c5233MkC2.A0F = false;
                                    }
                                    TurnMetaData turnMetaData6 = metaAiVoiceState.turnMetaData;
                                    c5233MkC2.A0A = turnMetaData6 != null ? turnMetaData6.turnUuid : null;
                                    19I.A0D(c5233MkC2.A04).markerEnd(544418043, c5233MkC2.A00, (short) 2);
                                } else {
                                    19I.A0D(c5233MkC2.A04).markerDrop(544418043, c5233MkC2.A00);
                                    c5233MkC2.A0F = false;
                                    c5233MkC2.A0A = null;
                                    c5233MkC2.A06.A02();
                                    WeakReference weakReference3 = c5233MkC2.A0C;
                                    if (weakReference3 != null && (c4708MaK2 = (C4708MaK) weakReference3.get()) != null) {
                                        c4708MaK2.A01(null, null, false);
                                    }
                                }
                            }
                        }
                    }
                    clientInstruction = metaAiVoiceState.clientInstruction;
                    if (clientInstruction != null) {
                        obj2 = this.A01;
                        csz.A0f(obj2);
                        i = clientInstruction.instructionType;
                        if (i != 0) {
                            0sS.A0E("MessengerMetaAiVoiceClientInstructionUtil", "Unknown instruction");
                        } else if (i == 1) {
                            str = clientInstruction.turnId;
                            str2 = clientInstruction.requestId;
                            r3 = (5o8) 1DJ.A06(fbUserSession, 81953);
                            if (r3.A03(B5K.A09)) {
                                1G9.A07(new NHe(r3, obj2, str2, str, null, 4), 1EX.A08());
                            } else {
                                Application applicationA01 = 0ZN.A00();
                                Intent intent2 = new Intent(0ZN.A00(), (Class<?>) MainActivity.class);
                                intent2.putExtra("EXTRA_LAUNCH_META_AI_SUMMARY_NUX_FOR_VOICE", true);
                                0e7.A09(applicationA01, intent2);
                            }
                        }
                    }
                }
                break;
            default:
                8Jm r10 = (afs) obj;
                if (r10 instanceof 8Jm) {
                    ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) QJb.A0x((List) r10.A00);
                    ((ImagineGenerationImageRepository) this.A02).A03.A0B(imagineGeneratedMedia.A01.A00(), imagineGeneratedMedia.A0C);
                    c3962M6g = new C3962M6g(imagineGeneratedMedia);
                } else {
                    if (!(r10 instanceof M4F)) {
                        throw 18k.A1A();
                    }
                    ImagineError imagineError = (ImagineError) ((M4F) r10).A00;
                    csz.A0n(imagineError);
                    C3961M6f c3961M6f = new C3961M6f();
                    c3961M6f.A00 = imagineError;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c3962M6g = c3961M6f;
                }
                Object objFch = ((5jS) this.A00).Fch(02y.A00(this.A01, c3962M6g), r57);
                if (objFch == 1HI.A02) {
                    return objFch;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
