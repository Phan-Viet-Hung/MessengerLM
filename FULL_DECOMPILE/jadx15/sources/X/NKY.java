package X;

import android.content.Context;
import androidx.core.widget.NestedScrollView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.thread.aibot.nullstate.creator.AiBotThreadNullStateCreator;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceStartSessionEvent;
import com.facebook.xapp.messaging.composer.camera.event.ActivateCameraEvent;
import com.facebook.xapp.messaging.composer.send.event.SendMessageEvent;
import com.facebook.xapp.messaging.composer.text.event.InsertTextEvent;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class NKY extends ct3 implements 1X3 {
    public NKY(Object obj) {
        super(4, obj, LCZ.class, "onSuggestionSelected", "onSuggestionSelected(Ljava/lang/String;Ljava/lang/String;Lcom/meta/metaai/voicecard/core/model/VoiceCardPromptMode;Lcom/crossapp/graphql/genai/enums/GraphQLXFBStarterPromptAction;)V", 0);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0184  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        62a r2;
        AiVoiceStartSessionEvent activateCameraEvent;
        String str = (String) obj;
        String str2 = (String) obj2;
        5MI r7 = (5MI) obj4;
        18m.A1A(str, str2, obj3);
        LCZ lcz = (LCZ) ((ct1) this).receiver;
        float f = NestedScrollView.A0T;
        NSH nsh = lcz.A07;
        if (nsh != null) {
            AiBotThreadNullStateCreator aiBotThreadNullStateCreator = ((C5774MvK) nsh).A00;
            if (obj3 == EnumC4088MBi.VOICE) {
                r2 = aiBotThreadNullStateCreator.A0R;
                activateCameraEvent = new AiVoiceStartSessionEvent();
                activateCameraEvent.A00 = str;
                activateCameraEvent.A01 = str2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                5MI r5 = 5MI.A02;
                if (r7 == r5 && C5267Mkt.A01(aiBotThreadNullStateCreator.A04)) {
                    r2 = aiBotThreadNullStateCreator.A0R;
                    activateCameraEvent = new ActivateCameraEvent(false);
                } else {
                    AlO alO = new AlO();
                    alO.A02 = str;
                    alO.A01(5wy.A00, new BDw(0Rv.A15, (Long) null, str2, (String) null, (String) null, (String) null, false));
                    if (r7 == null) {
                        aiBotThreadNullStateCreator.A0R.AmZ(SendMessageEvent.A01(alO, "unknown"));
                    } else if (r7.ordinal() == 14) {
                        aiBotThreadNullStateCreator.A0b.getValue();
                        Context context = aiBotThreadNullStateCreator.A01;
                        csz.A0q(context, 0);
                        if (str.equals(context.getString(2132029519))) {
                            0YG r14 = aiBotThreadNullStateCreator.A0V.EHM();
                            if (r14 != null) {
                                ((H8U) 18k.A0n(aiBotThreadNullStateCreator.A0B)).A01(context, r14, 7HZ.A02, aiBotThreadNullStateCreator.A0L, alO, AbstractC1600L6t.A13(aiBotThreadNullStateCreator.A0R, 6));
                            }
                        } else {
                            aiBotThreadNullStateCreator.A0R.AmZ(SendMessageEvent.A01(alO, "unknown"));
                        }
                    } else if (r7 == r5) {
                        aiBotThreadNullStateCreator.A08.DRE();
                        if (18k.A1Y(18l.A0N(aiBotThreadNullStateCreator.A04, 0), 36318707315586913L)) {
                            62a r1 = aiBotThreadNullStateCreator.A0R;
                            r1.AmZ(new InsertTextEvent(str));
                            r1.AmZ(new ActivateCameraEvent(false));
                        } else {
                            aiBotThreadNullStateCreator.A0R.AmZ(SendMessageEvent.A01(alO, "unknown"));
                        }
                    } else {
                        aiBotThreadNullStateCreator.A0R.AmZ(SendMessageEvent.A01(alO, "unknown"));
                    }
                    aiBotThreadNullStateCreator.A0b(true);
                }
            }
            r2.AmZ(activateCameraEvent);
        }
        loop0: for (C4403MOe c4403MOe : lcz.A0E.A01) {
            for (MQ9 mq9 : c4403MOe.A02) {
                if (str2.equals(mq9.A07)) {
                    String str3 = c4403MOe.A00;
                    NSH nsh2 = lcz.A07;
                    if (nsh2 == null) {
                        break loop0;
                    }
                    AiBotThreadNullStateCreator aiBotThreadNullStateCreator2 = ((C5774MvK) nsh2).A00;
                    FbUserSession fbUserSessionA00 = AiBotThreadNullStateCreator.A00(aiBotThreadNullStateCreator2);
                    if (!1y8.A0F(fbUserSessionA00)) {
                        break loop0;
                    }
                    18l.A1N(aiBotThreadNullStateCreator2.A0D);
                    String strA0j = 18m.A0j(aiBotThreadNullStateCreator2.A0L);
                    String string = ((5ly) 18k.A0n(aiBotThreadNullStateCreator2.A07)).A04.toString();
                    String string2 = ((5ly) 18k.A0n(aiBotThreadNullStateCreator2.A07)).A01.toString();
                    7HZ r6 = ((5ly) 18k.A0n(aiBotThreadNullStateCreator2.A07)).A00;
                    String str4 = mq9.A07;
                    Long lValueOf = Long.valueOf(mq9.A01);
                    HyE hyE = new HyE();
                    hyE.A07("id", str4);
                    hyE.A07("category", str3);
                    hyE.A06("relative_position", lValueOf);
                    K4w.A01(r6, hyE, (HyH) null, fbUserSessionA00, "conversation_starter", strA0j, string, string2, 99, 0);
                    break loop0;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
