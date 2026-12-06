package X;

import android.app.Application;
import android.content.Context;
import android.util.LruCache;
import androidx.lifecycle.MutableLiveData;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.debug.perfoverlay.PerfOverlayAppJob;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.aibot.voice.viewcreator.setting.AiVoiceSettingFetchAndMutateService;
import com.facebook.messaging.msys.thread.aibot.immersivethread.colorscheme.UgcImmersiveColorScheme;
import com.facebook.messaging.muteng.engine.MutationEngineImpl;
import com.facebook.messaging.quicksnap.consumption.viewer.composer.sender.msys.MsysQuicksnapReplySender;
import com.facebook.messaging.socialmessenger.creation.audience.logic.StoredAudienceListResolver;
import com.facebook.messaging.tray.prefetcher.InboxTrayStoryPreviewImagePrefetcher;
import com.facebook.navigation.navbar.logger.NavigationBarLoggerAppJob;
import com.facebook.omnistore.logger.FbOmnistoreErrorReporter;
import com.facebook.payments.p2p.messenger.opg.P2pOpgUniversalLinkHandler;
import com.facebook.presence.note.graphql.mutator.GraphQLNotesMutator;
import com.facebook.presence.note.msys.mutator.MsysNotesMutator;
import com.facebook.presence.note.mutator.NotePromptMutator;
import com.facebook.presence.note.presentation.NoteEasterEggManager;
import com.facebook.presence.note.presentation.fetch.NoteEasterEggCreationTriggerFetcher;
import com.facebook.presence.note.ui.creation.NotesCreationIntentHandler;
import com.facebook.presence.note.ui.nux.controller.NotesNuxController;
import com.facebook.presence.status.creation.mentions.StatusMentionMessageSender;
import com.facebook.presence.status.data.common.datasource.StatusDeleteGraphQLDataSourceImpl;
import com.facebook.presence.status.data.common.repository.StatusRepositoryImpl;
import com.facebook.presence.status.data.selfstatuses.repository.SelfStatusesRepositoryImpl;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController;
import com.facebook.rp.platform.metaai.messenger.psi.MessengerMetaAiVoicePsiController$openMessageLoader$1;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdk;
import com.facebook.rsys.metaaivoicestate.api.gen.ChatHistory;
import com.facebook.xanalytics.provider.NativeXAnalyticsAppJobHandler;
import com.facebook.xanalytics.provider.NativeXAnalyticsLowPriorityInit;
import com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$homeDataFlow$1;
import com.meta.metaai.aistudio.home.data.AiStudioSearchDataRepository;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.L6z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1606L6z {
    public static Object A00(int i, int i2, 4vc r19, Object obj) {
        switch (i) {
            case 191:
                return new NE0();
            case 192:
                return new C6381NDf();
            case 193:
                return new NEJ();
            case 194:
                return new NEI();
            case 195:
                return new NDY();
            case 196:
                return new NE8();
            case 197:
                return new C6399NDx();
            case 198:
                return new NEB();
            case 199:
                return new NDX();
            case 200:
                return new NEL();
            case 201:
                csz.A0n(obj);
                C4671MYt c4671MYt = new C4671MYt();
                c4671MYt.A00 = 19H.A00(65598);
                c4671MYt.A01 = 19H.A00(16452);
                c4671MYt.A08 = NMD.A00(c4671MYt, 55);
                c4671MYt.A02 = QuickPerformanceLoggerProvider.A00();
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4671MYt;
            case 202:
                return new C5020MfT();
            case 203:
                return new C5271Mkx();
            case 204:
                return new NE1();
            case 205:
                return new NDR();
            case 206:
                return new NDS();
            case 207:
                InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) obj;
                csz.A0n(interfaceC6707NSb);
                C4306MKd c4306MKd = new C4306MKd();
                c4306MKd.A01 = interfaceC6707NSb;
                c4306MKd.A00 = new 0iv(TimeUnit.MINUTES, 100, 30L);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4306MKd;
            case 208:
                InterfaceC6707NSb interfaceC6707NSb2 = (InterfaceC6707NSb) obj;
                csz.A0n(interfaceC6707NSb2);
                MMH mmh = new MMH();
                mmh.A01 = interfaceC6707NSb2;
                mmh.A06 = EnumC4081MBb.UNKNOWN;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mmh;
            case 209:
                InterfaceC6707NSb interfaceC6707NSb3 = (InterfaceC6707NSb) obj;
                csz.A0n(interfaceC6707NSb3);
                C4330MLb c4330MLb = new C4330MLb();
                c4330MLb.A00 = interfaceC6707NSb3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4330MLb;
            case 210:
                InterfaceC6707NSb interfaceC6707NSb4 = (InterfaceC6707NSb) obj;
                csz.A0n(interfaceC6707NSb4);
                MKY mky = new MKY();
                mky.A00 = interfaceC6707NSb4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mky;
            case 211:
                InterfaceC6707NSb interfaceC6707NSb5 = (InterfaceC6707NSb) obj;
                csz.A0n(interfaceC6707NSb5);
                MLH mlh = new MLH();
                mlh.A00 = interfaceC6707NSb5;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mlh;
            case 212:
                InterfaceC6707NSb interfaceC6707NSb6 = (InterfaceC6707NSb) obj;
                csz.A0n(interfaceC6707NSb6);
                MKT mkt = new MKT();
                mkt.A01 = interfaceC6707NSb6;
                mkt.A00 = new MX7();
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mkt;
            case 213:
                FbUserSession fbUserSessionA0D = Fv3.A0D(obj);
                C5773MvJ c5773MvJ = new C5773MvJ();
                c5773MvJ.A02 = fbUserSessionA0D;
                c5773MvJ.A03 = 18k.A13();
                c5773MvJ.A00 = -1L;
                c5773MvJ.A01 = -1L;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5773MvJ;
            case 214:
                return new Rhj();
            case 215:
                return C4980Meo.A00;
            case 216:
                return C4981Mep.A00;
            case 217:
                FbUserSession fbUserSession = (FbUserSession) obj;
                csz.A0q(fbUserSession, 0);
                MessengerMetaAiRealTimeSessionController messengerMetaAiRealTimeSessionController = new MessengerMetaAiRealTimeSessionController();
                messengerMetaAiRealTimeSessionController.A00 = fbUserSession;
                messengerMetaAiRealTimeSessionController.A03 = 19H.A00(164757);
                messengerMetaAiRealTimeSessionController.A05 = ANR.A0R();
                messengerMetaAiRealTimeSessionController.A01 = 19H.A00(81950);
                messengerMetaAiRealTimeSessionController.A04 = 19h.A00(65834);
                Integer num = 0Rv.A0C;
                messengerMetaAiRealTimeSessionController.A0F = Bwx.A06(num, messengerMetaAiRealTimeSessionController, 93);
                CWG cwg = new CWG();
                cwg.A00 = fbUserSession;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                messengerMetaAiRealTimeSessionController.A09 = cwg;
                messengerMetaAiRealTimeSessionController.A0B = new DD4();
                messengerMetaAiRealTimeSessionController.A0E = 0Uz.A00(num, new QJN(76));
                messengerMetaAiRealTimeSessionController.A06 = 19h.A00(16415);
                Integer num2 = 0Rv.A00;
                messengerMetaAiRealTimeSessionController.A0C = Bwx.A06(num2, messengerMetaAiRealTimeSessionController, 92);
                messengerMetaAiRealTimeSessionController.A0D = L7G.A02(num2, messengerMetaAiRealTimeSessionController, 19);
                messengerMetaAiRealTimeSessionController.A0G = Bwx.A06(num2, messengerMetaAiRealTimeSessionController, 94);
                messengerMetaAiRealTimeSessionController.A0H = L7G.A02(num2, messengerMetaAiRealTimeSessionController, 20);
                messengerMetaAiRealTimeSessionController.A08 = 1DJ.A01(fbUserSession, 81947);
                messengerMetaAiRealTimeSessionController.A07 = 1DJ.A01(fbUserSession, 99914);
                messengerMetaAiRealTimeSessionController.A02 = 19h.A00(246076);
                messengerMetaAiRealTimeSessionController.A0I = Bwx.A06(num2, messengerMetaAiRealTimeSessionController, 95);
                if (18k.A1Y(1B2.A09(), 36319944263351722L)) {
                    MetaAiRsysSdk metaAiRsysSdk = (MetaAiRsysSdk) messengerMetaAiRealTimeSessionController.A0H.getValue();
                    csz.A0o(metaAiRsysSdk);
                    C5233MkC c5233MkC = new C5233MkC();
                    c5233MkC.A01 = fbUserSession;
                    c5233MkC.A08 = metaAiRsysSdk;
                    c5233MkC.A03 = 1DJ.A01(fbUserSession, 131300);
                    C4719MaX c4719MaX = new C4719MaX();
                    c4719MaX.A00 = fbUserSession;
                    c4719MaX.A01 = new ChatHistory(001.A0z());
                    3Bf r4 = Dhh.A0z(false);
                    c4719MaX.A0B = r4;
                    c4719MaX.A0C = Dhg.A10((5Jf) null, r4);
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c5233MkC.A06 = c4719MaX;
                    c5233MkC.A0B = "";
                    c5233MkC.A04 = 19H.A00(16479);
                    c5233MkC.A05 = (5o8) 1DJ.A06(fbUserSession, 81953);
                    0ZN.A00();
                    5Rh r0 = 1UN.A01(fbUserSession);
                    csz.A0a(r0);
                    c5233MkC.A02 = r0;
                    c5233MkC.A09 = new MessengerMetaAiVoicePsiController$openMessageLoader$1(c5233MkC);
                    c5233MkC.A0D = Bwx.A06(num, c5233MkC, 97);
                    c5233MkC.A0E = L7G.A02(num, c5233MkC, 21);
                    c5233MkC.A07 = new MZX(c5233MkC);
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    messengerMetaAiRealTimeSessionController.A0A = c5233MkC;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return messengerMetaAiRealTimeSessionController;
            case 218:
                InterfaceC6707NSb interfaceC6707NSb7 = (InterfaceC6707NSb) obj;
                csz.A0q(interfaceC6707NSb7, 0);
                C3898M3o c3898M3o = new C3898M3o(false, false, null, 5, null);
                c3898M3o.A00 = interfaceC6707NSb7;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3898M3o;
            case 219:
                FbUserSession fbUserSessionA0D2 = Fv3.A0D(obj);
                ML4 ml4 = new ML4();
                ml4.A00 = fbUserSessionA0D2;
                ml4.A01 = 1DJ.A01(fbUserSessionA0D2, 100383);
                ml4.A02 = 1DJ.A01(fbUserSessionA0D2, 98332);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ml4;
            case 220:
                return new C5249Mkb();
            case 221:
                FbUserSession fbUserSessionA0D3 = Fv3.A0D(obj);
                C5782MvS c5782MvS = new C5782MvS();
                c5782MvS.A00 = fbUserSessionA0D3;
                c5782MvS.A02 = 19H.A00(163914);
                c5782MvS.A03 = 1DJ.A01(fbUserSessionA0D3, 164793);
                c5782MvS.A01 = 19H.A00(196624);
                c5782MvS.A04 = 7Br.A1A();
                c5782MvS.A05 = 7Br.A1A();
                c5782MvS.A06 = Dhi.A0s();
                c5782MvS.A07 = new AtomicLong();
                try {
                    String strDA3 = 19I.A0C(c5782MvS.A02).DA3(((1RK) 19I.A0F(c5782MvS.A03)).A00("quicksnap_preview_ranking_state"));
                    if (strDA3 != null) {
                        JSONObject jSONObject = new JSONObject(strDA3);
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(ANQ.A00(36));
                        if (jSONObjectOptJSONObject != null) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                            csz.A0a(itKeys);
                            while (itKeys.hasNext()) {
                                String strA0n = 001.A0n(itKeys);
                                JSONObject jSONObject2 = jSONObjectOptJSONObject.getJSONObject(strA0n);
                                c5782MvS.A04.put(strA0n, Integer.valueOf(jSONObject2.getInt("count")));
                                c5782MvS.A05.put(strA0n, Long.valueOf(jSONObject2.getLong("timestamp")));
                            }
                        }
                        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("tapped");
                        if (jSONObjectOptJSONObject2 != null) {
                            Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                            csz.A0a(itKeys2);
                            while (itKeys2.hasNext()) {
                                String strA0n2 = 001.A0n(itKeys2);
                                Set set = c5782MvS.A06;
                                csz.A0p(strA0n2);
                                set.add(strA0n2);
                            }
                        }
                    }
                    break;
                } catch (Exception unused) {
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5782MvS;
            case 222:
                InterfaceC6707NSb interfaceC6707NSb8 = (InterfaceC6707NSb) obj;
                csz.A0q(interfaceC6707NSb8, 0);
                C3897M3n c3897M3n = new C3897M3n(false, false, null, 5, null);
                c3897M3n.A00 = interfaceC6707NSb8;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3897M3n;
            case 223:
                FbUserSession fbUserSessionA0D4 = Fv3.A0D(obj);
                MO5 mo5 = new MO5();
                mo5.A01 = fbUserSessionA0D4;
                mo5.A02 = 18v.A00(98868);
                mo5.A00 = new LruCache(20);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mo5;
            case 224:
                FbUserSession fbUserSessionA0D5 = Fv3.A0D(obj);
                AiBotImmersiveRepository aiBotImmersiveRepository = new AiBotImmersiveRepository();
                aiBotImmersiveRepository.A00 = fbUserSessionA0D5;
                aiBotImmersiveRepository.A04 = (AiBotImmersivePreviewFetchService) 1DJ.A06(fbUserSessionA0D5, 213353);
                aiBotImmersiveRepository.A01 = 1DJ.A01(fbUserSessionA0D5, 114775);
                aiBotImmersiveRepository.A03 = (MO5) 1DJ.A06(fbUserSessionA0D5, 131295);
                aiBotImmersiveRepository.A02 = 1DJ.A01(fbUserSessionA0D5, 131297);
                aiBotImmersiveRepository.A05 = 18l.A0f();
                3Bf r1 = Dhg.A11(new C2502LdD(C5755Mv1.A00, null, QJa.A00));
                aiBotImmersiveRepository.A0A = r1;
                aiBotImmersiveRepository.A0B = Dhg.A10((5Jf) null, r1);
                aiBotImmersiveRepository.A07 = 4HW.A18();
                aiBotImmersiveRepository.A06 = 18k.A13();
                aiBotImmersiveRepository.A08 = 4HW.A18();
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return aiBotImmersiveRepository;
            case 225:
                FbUserSession fbUserSessionA0D6 = Fv3.A0D(obj);
                Mm9 mm9 = new Mm9();
                mm9.A00 = fbUserSessionA0D6;
                mm9.A01 = TriState.UNSET;
                mm9.A02 = AbstractC1601L6u.A0O();
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mm9;
            case 226:
                FbUserSession fbUserSessionA0D7 = Fv3.A0D(obj);
                C5313MmG c5313MmG = new C5313MmG();
                c5313MmG.A00 = fbUserSessionA0D7;
                c5313MmG.A01 = C6557NMf.A01(0Rv.A0C, c5313MmG, 158);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5313MmG;
            case 227:
                return new AiVoiceSettingFetchAndMutateService();
            case 228:
                FbUserSession fbUserSessionA0D8 = Fv3.A0D(obj);
                MMj mMj = new MMj();
                mMj.A00 = fbUserSessionA0D8;
                3Bf r3 = Dhh.A0z(true);
                mMj.A02 = r3;
                3Bf r2 = 3Bd.A00((Object) null);
                mMj.A04 = r2;
                3Bf r5 = 3Bd.A00(QJa.A00);
                mMj.A05 = r5;
                3Bf r6 = 3Bd.A00(C3910M4a.A00);
                mMj.A03 = r6;
                mMj.A06 = r3;
                mMj.A08 = r2;
                mMj.A09 = r5;
                mMj.A07 = r6;
                mMj.A01 = 19h.A00(131299);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mMj;
            case 229:
                InterfaceC6707NSb interfaceC6707NSb9 = (InterfaceC6707NSb) obj;
                csz.A0n(interfaceC6707NSb9);
                C5335Mmf c5335Mmf = new C5335Mmf();
                c5335Mmf.A00 = interfaceC6707NSb9;
                C5117MhH c5117MhH = new C5117MhH();
                c5117MhH.A01 = interfaceC6707NSb9;
                c5117MhH.A00 = 1dJ.A00(interfaceC6707NSb9);
                c5117MhH.A02 = C6567NMp.A07(0Rv.A0C, 78);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c5335Mmf.A01 = c5117MhH;
                3Bf r7 = Dhg.A11(new C5241MkN((MEK) null, (C5138Mhd) null, 7));
                c5335Mmf.A04 = r7;
                3Bf r8 = Dhg.A11(new C5289Mld(MEK.Initial, "RECENTS_SECTION_ID"));
                c5335Mmf.A03 = r8;
                3Bf r9 = 3Bd.A00((Object) null);
                c5335Mmf.A02 = r9;
                c5335Mmf.A05 = 1wL.A02(new C5241MkN((MEK) null, (C5138Mhd) null, 7), 1F0.A02(1GE.A00), 1wn.A00(new AiStudioHomeDataRepository$homeDataFlow$1(c5335Mmf, null), r7, r8, r9), 1wI.A00);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5335Mmf;
            case 230:
                InterfaceC6707NSb interfaceC6707NSb10 = (InterfaceC6707NSb) obj;
                csz.A0q(interfaceC6707NSb10, 0);
                AiStudioSearchDataRepository aiStudioSearchDataRepository = new AiStudioSearchDataRepository();
                aiStudioSearchDataRepository.A01 = interfaceC6707NSb10;
                Integer num3 = 0Rv.A0C;
                aiStudioSearchDataRepository.A03 = C6567NMp.A07(num3, 74);
                aiStudioSearchDataRepository.A00 = 1dJ.A00(interfaceC6707NSb10);
                EF4 ef4 = EF4.A00;
                Enc enc = new Enc();
                enc.A00 = ef4;
                enc.A01 = 7Br.A1A();
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                aiStudioSearchDataRepository.A02 = enc;
                3Bf r10 = Dhg.A11(new C5245MkV(MEK.Initial, null, "", null, null, huj.A01, false));
                aiStudioSearchDataRepository.A07 = r10;
                aiStudioSearchDataRepository.A08 = Dhg.A10((5Jf) null, r10);
                aiStudioSearchDataRepository.A06 = C6567NMp.A07(num3, 77);
                aiStudioSearchDataRepository.A04 = C6567NMp.A07(num3, 75);
                aiStudioSearchDataRepository.A05 = C6567NMp.A07(num3, 76);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return aiStudioSearchDataRepository;
            case 231:
                return new Xfe();
            case 232:
                return new C5226Mk5();
            case 233:
                return new H7Y();
            case 234:
                return new K4w();
            case 235:
                return new 6ii();
            case 236:
                return new MST();
            case 237:
                return new MSS();
            case 238:
                return new C5277Ml4();
            case 239:
                return new MSU();
            case 240:
                return new C4654MYc();
            case 241:
                return new Ro0();
            case 242:
                Context context = (Context) obj;
                csz.A0n(context);
                C5214Mjq c5214Mjq = new C5214Mjq();
                c5214Mjq.A00 = context;
                c5214Mjq.A02 = 19h.A00(131313);
                L9C l9c = new L9C(c5214Mjq, 1);
                c5214Mjq.A03 = l9c;
                csz.A0n(context);
                ML1 ml1 = new ML1();
                ml1.A00 = context;
                ml1.A03 = l9c;
                ml1.A01 = 001.A07();
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c5214Mjq.A01 = ml1;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5214Mjq;
            case 243:
                return new RnH();
            case 244:
                Context context2 = (Context) obj;
                csz.A0n(context2);
                C4699Ma8 c4699Ma8 = new C4699Ma8();
                c4699Ma8.A00 = context2;
                c4699Ma8.A01 = 001.A07();
                c4699Ma8.A04 = 19H.A00(16479);
                c4699Ma8.A02 = 1EB.A00(context2, 131314);
                c4699Ma8.A05 = 1B2.A01();
                c4699Ma8.A03 = 19h.A00(131313);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4699Ma8;
            case 245:
                return new MX5();
            case 246:
                InterfaceC6707NSb interfaceC6707NSb11 = (InterfaceC6707NSb) obj;
                csz.A0q(interfaceC6707NSb11, 0);
                C4338MLj c4338MLj = new C4338MLj();
                c4338MLj.A00 = interfaceC6707NSb11;
                c4338MLj.A01 = 4NS.A0N();
                c4338MLj.A02 = 4HW.A1B(false);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4338MLj;
            case 247:
                return new MZL();
            case 248:
                return new P2pOpgUniversalLinkHandler();
            case 249:
                return new MX3();
            case 250:
                return new RTi();
            case 251:
                return new XNT();
            case 252:
                TimeZone timeZone = TimeZone.getDefault();
                csz.A0a(timeZone);
                return timeZone;
            case 253:
                return new C4806Mby();
            case 254:
                return new 3xR();
            case 255:
                return new C4704MaG();
            case 256:
                return new MY3();
            case 257:
                return new C4454MQf();
            case 258:
                return new C4455MQg();
            case 259:
                return 190.A03(131329);
            case 260:
                return 195.A02(131328);
            case 261:
                return 190.A03(131330);
            case 262:
                return new 2lj();
            case 263:
                return new C4638MXm();
            case 264:
                MsysQuicksnapReplySender msysQuicksnapReplySender = (MsysQuicksnapReplySender) 190.A03(213495);
                5CR r11 = (5CR) 195.A02(98511);
                csz.A0n(msysQuicksnapReplySender);
                csz.A0o(r11);
                MK9 mk9 = new MK9();
                mk9.A00 = msysQuicksnapReplySender;
                mk9.A01 = r11;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mk9;
            case 265:
                InterfaceC6707NSb interfaceC6707NSb12 = (InterfaceC6707NSb) obj;
                csz.A0n(interfaceC6707NSb12);
                0Iz r12 = 4ac.A00(interfaceC6707NSb12);
                MMS mms = new MMS();
                mms.A00 = r12;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mms;
            case 266:
                return new UgcImmersiveColorScheme();
            case 267:
                return new 3jd();
            case 268:
                return new 3h1();
            case 269:
                return new MRR();
            case 270:
                FbUserSession fbUserSessionA0D9 = Fv3.A0D(obj);
                ML7 ml7 = new ML7();
                ml7.A00 = fbUserSessionA0D9;
                ml7.A01 = 19H.A00(131341);
                ml7.A03 = new AtomicReference(null);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ml7;
            case 271:
                FbUserSession fbUserSessionA0D10 = Fv3.A0D(obj);
                MLT mlt = new MLT();
                mlt.A02 = fbUserSessionA0D10;
                mlt.A03 = 19H.A00(98856);
                MutableLiveData mutableLiveData = new MutableLiveData();
                mlt.A01 = mutableLiveData;
                mlt.A04 = 1DJ.A01(fbUserSessionA0D10, 131342);
                mlt.A00 = mutableLiveData;
                mlt.A05 = new C4604MWd(mlt);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mlt;
            case 272:
                return new MZK();
            case 273:
                FbUserSession fbUserSession2 = (FbUserSession) obj;
                csz.A0q(fbUserSession2, 0);
                9Ml r15 = new 9Ml();
                r15.A00 = fbUserSession2;
                r15.A01 = 4HW.A1B(false);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return r15;
            case 274:
                return new NavigationBarLoggerAppJob();
            case 275:
                return new MXT();
            case 276:
                return 190.A03(131349);
            case 277:
                return new C5545Mrc();
            case 278:
                return new 3mQ();
            case 279:
                return new MWV();
            case 280:
                FbUserSession fbUserSessionA0D11 = Fv3.A0D(obj);
                MM0 mm0 = new MM0();
                mm0.A00 = fbUserSessionA0D11;
                mm0.A01 = 19h.A00(131353);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mm0;
            case 281:
                return new PDD();
            case 282:
                return new Uiq();
            case 283:
                return new 3km();
            case 284:
                return new C4642MXq();
            case 285:
                return new C5220Mjz();
            case 286:
                FbUserSession fbUserSessionA0D12 = Fv3.A0D(obj);
                MKL mkl = new MKL();
                mkl.A00 = fbUserSessionA0D12;
                mkl.A01 = 19H.A00(163914);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mkl;
            case 287:
                return new C5222Mk1();
            case 288:
                return new MQW();
            case 289:
                return new C5554Mrm();
            case 290:
                return new PUf();
            case 291:
                return new C5553Mrl();
            case 292:
                return new C4706MaI();
            case 293:
                return new C4452MQc();
            case 294:
                return new UpB();
            case 295:
                return new 3nY();
            case 296:
                return new 3ko();
            case 297:
                return new C5076MgY();
            case 298:
                return new C4506MSh();
            case 299:
                return new C4772MbP();
            case 300:
                return new bEv();
            case 301:
                return new C4859Mcq();
            case 302:
                return new MWT();
            case 303:
                return new C5230Mk9();
            case 304:
                return new MZJ();
            case 305:
                return new C4613MWm();
            case 306:
                return new 85U();
            case 307:
                return new C4489MRo();
            case 308:
                return new C4617MWr();
            case 309:
                return new XLX();
            case 310:
                return new RYf();
            case 311:
                return new MRp();
            case 312:
                return new DialogInterfaceOnDismissListenerC5393Mnd();
            case 313:
                return new RQi();
            case 314:
                return new C2347LaW();
            case 315:
                return new C5025Mfc();
            case 316:
                return new MY9();
            case 317:
                return new MZQ();
            case 318:
                return new MRN();
            case 319:
                csz.A0n(obj);
                FcX fcX = FcX.A00;
                L8W l8wA03 = L8W.A03(obj, 114);
                Hqz hqz = new Hqz(obj, 119);
                4C1 r13 = 4C1.A00;
                3x2 r16 = new 3x2();
                List list = 3x2.A01;
                LinkedHashMap linkedHashMapA0m = Dhg.A0m(Dhq.A0M(list));
                for (Object obj2 : list) {
                    String str = (String) obj2;
                    linkedHashMapA0m.put(obj2, new 1WO("fb_early_benefit_fetch", 9sC.A00(str), (String) null, "first_benefit_check", fcX, new C6516NKq(str, l8wA03, 6), r13, hqz));
                }
                r16.A00 = linkedHashMapA0m;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return r16;
            case 320:
                return new MSX();
            case 321:
                return new C5019MfS();
            case 322:
                return new LG1();
            case 323:
                return new USQ();
            case 324:
                return new XVK();
            case 325:
                return new LEY();
            case 326:
                return new M2P();
            case 327:
                return new RgT();
            case 328:
                return new MR4();
            case 329:
                return new C4868Mcz();
            case 330:
                return new C5071MgT();
            case 331:
                return new XM2();
            case 332:
                return new MZP();
            case 333:
                return new MRI();
            case 334:
                return new RyM();
            case 335:
                return new MWE();
            case 336:
                FbUserSession fbUserSessionA0D13 = Fv3.A0D(obj);
                L87 l87 = new L87();
                l87.A00 = fbUserSessionA0D13;
                l87.A01 = 19H.A00(163914);
                Integer num4 = 0Rv.A01;
                l87.A04 = C1617L7k.A02(num4, l87, 3);
                l87.A03 = L75.A03(num4, 69);
                l87.A02 = C1617L7k.A02(num4, l87, 2);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return l87;
            case 337:
                return new C5225Mk4(0);
            case 338:
                return new C5074MgW();
            case 339:
                return 195.A02(131412);
            case 340:
                return new C5550Mri();
            case 341:
                return new Uhl();
            case 342:
                return new C5401Mnl();
            case 343:
                return new C4851Mci();
            case 344:
                return new NotePromptMutator();
            case 345:
                return new C5049Mg2();
            case 346:
                return new C5215Mjr();
            case 347:
                return new C5326MmW();
            case 348:
                return new C5286MlD();
            case 349:
                return new MZW();
            case 350:
                return new C5070MgS();
            case 351:
                FbUserSession fbUserSessionA0D14 = Fv3.A0D(obj);
                C5332Mmc c5332Mmc = new C5332Mmc();
                c5332Mmc.A01 = fbUserSessionA0D14;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5332Mmc;
            case 352:
                return new C4923Mds();
            case 353:
                FbUserSession fbUserSessionA0D15 = Fv3.A0D(obj);
                StatusMentionMessageSender statusMentionMessageSender = new StatusMentionMessageSender();
                statusMentionMessageSender.A00 = fbUserSessionA0D15;
                statusMentionMessageSender.A01 = 1DJ.A01(fbUserSessionA0D15, 131125);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return statusMentionMessageSender;
            case 354:
                return new C1628L7v();
            case 355:
                return new MRX();
            case 356:
                FbUserSession fbUserSessionA0D16 = Fv3.A0D(obj);
                SelfStatusesRepositoryImpl selfStatusesRepositoryImpl = new SelfStatusesRepositoryImpl();
                selfStatusesRepositoryImpl.A00 = fbUserSessionA0D16;
                selfStatusesRepositoryImpl.A05 = 19h.A00(98874);
                selfStatusesRepositoryImpl.A02 = 19H.A00(147715);
                selfStatusesRepositoryImpl.A01 = 19H.A00(196624);
                selfStatusesRepositoryImpl.A04 = 19H.A00(131430);
                selfStatusesRepositoryImpl.A03 = 19h.A00(165473);
                3Bf r14 = Dhg.A11(new 5wn((Object) null));
                selfStatusesRepositoryImpl.A0C = r14;
                3Bf r17 = Dhg.A11(new 5wn((Object) null));
                selfStatusesRepositoryImpl.A0A = r17;
                selfStatusesRepositoryImpl.A09 = Dhg.A10((5Jf) null, r14);
                boolean zA0H = ((2OW) 19I.A0F(selfStatusesRepositoryImpl.A05)).A0H(fbUserSessionA0D16, (0ry) 19I.A0F(selfStatusesRepositoryImpl.A02));
                selfStatusesRepositoryImpl.A0D = zA0H;
                selfStatusesRepositoryImpl.A07 = zA0H ? Dhg.A10((5Jf) null, r17) : selfStatusesRepositoryImpl.A09;
                selfStatusesRepositoryImpl.A06 = 0Uz.A01(C6559NMh.A02(selfStatusesRepositoryImpl, 145));
                3Bf r18 = 3Bd.A00(4NS.A0N());
                selfStatusesRepositoryImpl.A0B = r18;
                selfStatusesRepositoryImpl.A08 = Dhg.A10((5Jf) null, r18);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return selfStatusesRepositoryImpl;
            case 357:
                return new StatusDeleteGraphQLDataSourceImpl();
            case 358:
                return new C5034Mfl();
            case 359:
                FbUserSession fbUserSessionA0D17 = Fv3.A0D(obj);
                StatusRepositoryImpl statusRepositoryImpl = new StatusRepositoryImpl();
                statusRepositoryImpl.A00 = fbUserSessionA0D17;
                statusRepositoryImpl.A02 = 19H.A00(131429);
                statusRepositoryImpl.A03 = 19H.A00(131430);
                statusRepositoryImpl.A01 = 19H.A00(147715);
                statusRepositoryImpl.A04 = 19h.A00(98874);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return statusRepositoryImpl;
            case 360:
                FbUserSession fbUserSessionA0D18 = Fv3.A0D(obj);
                C4322MKt c4322MKt = new C4322MKt();
                c4322MKt.A00 = fbUserSessionA0D18;
                c4322MKt.A01 = 19H.A00(131118);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4322MKt;
            case 361:
                return new RYc();
            case 362:
                return new Rnc();
            case 363:
                return new StoredAudienceListResolver();
            case 364:
                return new C5484Mqd();
            case 365:
                FbUserSession fbUserSessionA0D19 = Fv3.A0D(obj);
                NotesNuxController notesNuxController = new NotesNuxController();
                notesNuxController.A00 = fbUserSessionA0D19;
                notesNuxController.A01 = 1DJ.A01(fbUserSessionA0D19, 131438);
                notesNuxController.A03 = 1DJ.A01(fbUserSessionA0D19, 131439);
                notesNuxController.A02 = 19h.A00(98853);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return notesNuxController;
            case 366:
                FbUserSession fbUserSessionA0D20 = Fv3.A0D(obj);
                MKB mkb = new MKB();
                mkb.A00 = fbUserSessionA0D20;
                mkb.A01 = 1DJ.A01(fbUserSessionA0D20, 131439);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mkb;
            case 367:
                FbUserSession fbUserSessionA0D21 = Fv3.A0D(obj);
                C4350MLv c4350MLv = new C4350MLv();
                c4350MLv.A00 = fbUserSessionA0D21;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4350MLv;
            case 368:
                return new Up8();
            case 369:
                return new 8i2();
            case 370:
                return new C4621MWv();
            case 371:
                return new C4620MWu();
            case 372:
                FbUserSession fbUserSessionA0D22 = Fv3.A0D(obj);
                NoteEasterEggManager noteEasterEggManager = new NoteEasterEggManager();
                noteEasterEggManager.A00 = fbUserSessionA0D22;
                noteEasterEggManager.A04 = QJa.A00;
                noteEasterEggManager.A05 = 4HW.A18();
                noteEasterEggManager.A03 = 001.A0V();
                noteEasterEggManager.A01 = 001.A0V();
                noteEasterEggManager.A02 = 001.A0V();
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return noteEasterEggManager;
            case 373:
                FbUserSession fbUserSessionA0D23 = Fv3.A0D(obj);
                C5018MfR c5018MfR = new C5018MfR();
                c5018MfR.A00 = fbUserSessionA0D23;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5018MfR;
            case 374:
                return new C4928Mdy();
            case 375:
                return new NotesCreationIntentHandler();
            case 376:
            case 377:
                return new C5842MwQ();
            case 378:
                return new MZ7();
            case 379:
                FbUserSession fbUserSessionA0D24 = Fv3.A0D(obj);
                NoteEasterEggCreationTriggerFetcher noteEasterEggCreationTriggerFetcher = new NoteEasterEggCreationTriggerFetcher();
                noteEasterEggCreationTriggerFetcher.A00 = fbUserSessionA0D24;
                noteEasterEggCreationTriggerFetcher.A01 = 4gn.A00(L82.A01(1), 4OV.A03);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return noteEasterEggCreationTriggerFetcher;
            case 380:
                return new RlY();
            case 381:
                FbUserSession fbUserSessionA0D25 = Fv3.A0D(obj);
                GraphQLNotesMutator graphQLNotesMutator = new GraphQLNotesMutator();
                graphQLNotesMutator.A00 = fbUserSessionA0D25;
                graphQLNotesMutator.A05 = (2DB) 1DJ.A06(fbUserSessionA0D25, 114803);
                graphQLNotesMutator.A02 = 18w.A00(98853);
                graphQLNotesMutator.A01 = 18v.A00(82143);
                graphQLNotesMutator.A04 = 18w.A00(98874);
                graphQLNotesMutator.A03 = 18v.A00(147715);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return graphQLNotesMutator;
            case 382:
                InterfaceC6707NSb interfaceC6707NSb13 = (InterfaceC6707NSb) obj;
                csz.A0n(interfaceC6707NSb13);
                MsysNotesMutator msysNotesMutator = new MsysNotesMutator();
                msysNotesMutator.A01 = 1DJ.A01(interfaceC6707NSb13, 114803);
                msysNotesMutator.A02 = 1DJ.A01(interfaceC6707NSb13, 99795);
                msysNotesMutator.A00 = 19H.A00(131105);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return msysNotesMutator;
            default:
                throw new RuntimeException(000.A00(1).concat(String.valueOf(i2)));
        }
    }

    public static Object A01(int i, int i2, 4vc r2, Object obj) {
        switch (i) {
            case 145:
                return new C6379NDd();
            case 146:
                return new C6380NDe();
            case 147:
                return new C6382NDg();
            case 148:
                return new C6388NDm();
            case 149:
                return new C6392NDq();
            case 150:
                return new C6393NDr();
            case 151:
                return new C6397NDv();
            case 152:
                return new NE2();
            case 153:
                return new NE4();
            case 154:
                return new NEA();
            case 155:
                return new NES();
            case 156:
                return new NEC();
            case 157:
                return new NEG();
            case 158:
                return new NEF();
            case 159:
                return new NEQ();
            case 160:
                return new C6401NDz();
            case 161:
                return new NDZ();
            case 162:
                return new C6400NDy();
            case 163:
                return new C6396NDu();
            case 164:
                return new NE3();
            case 165:
                return new NDV();
            case 166:
                return new NDW();
            case 167:
                return new C6386NDk();
            case 168:
                return new C6387NDl();
            case 169:
                return new C6391NDp();
            case 170:
                return new NE9();
            case 171:
                return new NED();
            case 172:
                return new NEE();
            case 173:
                return new C6394NDs();
            case 174:
                return new C6395NDt();
            case 175:
                return new NE5();
            case 176:
                return new NE6();
            case 177:
                return new NE7();
            case 178:
                return new NEH();
            case 179:
                return new C6377NDb();
            case 180:
                return new C6390NDo();
            case 181:
                return new C6398NDw();
            case 182:
                return new NEP();
            case 183:
                return new C6376NDa();
            case 184:
                return new C6383NDh();
            case 185:
                return new NDU();
            case 186:
                return new NEK();
            case 187:
                return new C6389NDn();
            case 188:
                return new C6385NDj();
            case 189:
                return new MXE();
            case 190:
                return new NDT();
            default:
                return A00(i, i2, r2, obj);
        }
    }

    public static Object A02(int i, int i2, 4vc r6, Object obj) {
        switch (i) {
            case 137:
                return new MY0();
            case 138:
                return new MUJ();
            case 139:
                return new MZc();
            case 140:
                return new NDK();
            case 141:
                return new C4651MXz();
            case 142:
                InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) obj;
                csz.A0q(interfaceC6707NSb, 0);
                MLE mle = new MLE();
                mle.A00 = interfaceC6707NSb;
                MEK mek = MEK.Initial;
                huj hujVar = huj.A01;
                C5153Mhs c5153Mhs = new C5153Mhs();
                c5153Mhs.A04 = mek;
                c5153Mhs.A07 = hujVar;
                c5153Mhs.A06 = hujVar;
                c5153Mhs.A03 = 0;
                c5153Mhs.A02 = 0;
                c5153Mhs.A08 = false;
                c5153Mhs.A00 = 0;
                c5153Mhs.A05 = null;
                c5153Mhs.A01 = 0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                mle.A01 = c5153Mhs;
                C4750Mb2 c4750Mb2 = new C4750Mb2();
                c4750Mb2.A00 = mek;
                c4750Mb2.A01 = hujVar;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                mle.A03 = c4750Mb2;
                C4365MMr c4365MMr = new C4365MMr();
                c4365MMr.A00 = false;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                C4832McO c4832McO = new C4832McO();
                c4832McO.A09 = false;
                c4832McO.A08 = false;
                c4832McO.A01 = c4365MMr;
                c4832McO.A04 = "";
                c4832McO.A03 = null;
                c4832McO.A02 = null;
                c4832McO.A07 = hujVar;
                c4832McO.A0A = false;
                c4832McO.A05 = null;
                c4832McO.A06 = null;
                c4832McO.A00 = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                mle.A02 = c4832McO;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mle;
            case 143:
                Application application = (Application) obj;
                csz.A0n(application);
                NER ner = new NER();
                ner.A00 = application;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ner;
            case 144:
                return new C6378NDc();
            default:
                return A01(i, i2, r6, obj);
        }
    }

    public static Object A03(int i, 4vc r8, Object obj) {
        int i2 = i & 16383;
        switch (i2) {
            case 0:
                return new 1HR();
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 35:
                return 195.A02(131072);
            case 3:
                return 195.A02(131076);
            case 4:
                return new FbOmnistoreErrorReporter();
            case 5:
                return "msgr";
            case 6:
                return new 5zE();
            case 7:
                Application applicationA00 = 0ZN.A00;
                if (applicationA00 == null) {
                    applicationA00 = 0ZN.A00();
                }
                return new 2tT(applicationA00, 2tS.A00);
            case 8:
                Locale localeA01 = ((3Bm) 195.A02(16562)).A01();
                Application applicationA01 = 0ZN.A00();
                Executor executor = (Executor) 1DD.A00(16502).orNull();
                2qc r2 = new 2qc();
                r2.A00 = new 2qd(applicationA01, localeA01);
                if (executor != null) {
                    executor.execute(new NBP(applicationA01, r2, TimeZone.getDefault().getID(), localeA01));
                    return r2;
                }
                2qc.A00(applicationA01, r2, localeA01);
                return r2;
            case 9:
                return new 1tf();
            case 10:
                return new 2tU((2tT) 190.A03(131079));
            case 11:
                return new 2o1((FbUserSession) obj);
            case 12:
                return new 1kI();
            case 13:
                return new 2Dm();
            case 14:
                return new 2Do();
            case 15:
                return new 2Oa();
            case 16:
                return new 2xh();
            case 17:
                return new 8zt();
            case 18:
                return new 6FD((FbUserSession) obj);
            case 19:
                return new 2vl();
            case 20:
                return new 2vm();
            case 21:
                return new 2uO();
            case 22:
                return new 1VZ((FbUserSession) obj);
            case 23:
                return new 1nz();
            case 24:
                return new 1d1();
            case 25:
                return new 2Bt();
            case 26:
                return new 8BE();
            case 27:
                return new 7zy();
            case 28:
                return new 4bI();
            case 29:
                return new InboxTrayStoryPreviewImagePrefetcher((FbUserSession) obj);
            case 30:
                return new 249((FbUserSession) obj);
            case 31:
                return new 4ax((FbUserSession) obj);
            case 32:
                return new 4aA((FbUserSession) obj);
            case 33:
                return new 4ae();
            case 34:
                return new 4a2((FbUserSession) obj);
            case 36:
                return new BQ9((FbUserSession) obj);
            case 37:
                FbUserSession fbUserSession = (FbUserSession) obj;
                csz.A0n(fbUserSession);
                8oe r4 = (8oe) 1DJ.A06(fbUserSession, 131110);
                boolean zBA3 = 1B2.A09().BA3(36311521832668408L);
                Application applicationA02 = 0ZN.A00;
                if (applicationA02 == null) {
                    applicationA02 = 0ZN.A00();
                }
                return new 8oh(applicationA02, fbUserSession, r4, new NcH(151), new L82(54), new BxU(27), 8og.A01, zBA3);
            case 38:
                return new 8oe((FbUserSession) obj);
            case 39:
                return new 87f();
            case 40:
                return new PerfOverlayAppJob();
            case 41:
                return new NativeXAnalyticsAppJobHandler();
            case 42:
                return new NativeXAnalyticsLowPriorityInit();
            case 43:
                return new AjO();
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                return new 8SX((FbUserSession) obj);
            case 45:
                return new 8BC();
            case 46:
                return new MutationEngineImpl();
            case 47:
                return 195.A02(131120);
            case 48:
                return new 7OH();
            case 49:
                return new L93();
            case 50:
                return new 7Dw();
            case 51:
                return new C1637L8e();
            case 52:
                return new P1S();
            case 53:
                return new 8iT((FbUserSession) obj);
            case 54:
                return new C5481Mqa();
            case 55:
                return new C5811Mvv();
            case 56:
                return new C5810Mvu();
            case 57:
                return new C5812Mvw();
            case 58:
                return new MQU();
            case 59:
                return 195.A02(131130);
            case 60:
                return new MR7();
            case 61:
                return 195.A02(131132);
            case 62:
                return 195.A02(131135);
            case 63:
                return new C4630MXe();
            case 64:
                return new C4612MWl();
            case 65:
                return new ehE();
            case 66:
                return new C4637MXl();
            case 67:
                return new NDL();
            case 68:
                return new NFT();
            case 69:
                return new ND0();
            case 70:
                return new NFZ();
            case 71:
                return new NFW();
            case 72:
                return new NDP();
            case 73:
                return new NFN();
            case 74:
                return new NDG();
            case 75:
                return new NFG();
            case 76:
                return new NFH();
            case 77:
                return new NDH();
            case 78:
                return new NDI();
            case 79:
                return new NFO();
            case 80:
                return new NFP();
            case 81:
                return new NFA();
            case 82:
                return new ND5();
            case 83:
                return new NF2();
            case 84:
                return new ND1();
            case 85:
                return new C6425NEx();
            case 86:
                return new C6372NCw();
            case 87:
                return new C6369NCt();
            case 88:
                return C4992Mf1.A00;
            case 89:
                return new NFC();
            case 90:
                return new ND7();
            case 91:
                return new NFV();
            case 92:
                return new NFS();
            case 93:
                return new ND6();
            case 94:
                return new NFB();
            case 95:
                return new NDM();
            case 96:
                return new NFU();
            case 97:
                return new NF9();
            case 98:
                return new ND4();
            case 99:
                return new NF8();
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                return new NDF();
            case 101:
                return new NF7();
            case 102:
                return new NFL();
            case 103:
                return new NDE();
            case 104:
                return new C6384NDi();
            case 105:
                return new C6368NCs();
            case 106:
                return new ND3();
            case 107:
                return new NF6();
            case 108:
                return new NF5();
            case 109:
                return new NF4();
            case 110:
                return new NF3();
            case 111:
                return new ND2();
            case 112:
                return new NDD();
            case 113:
                return new NFM();
            case 114:
                return new NFI();
            case 115:
                return new NF1();
            case 116:
                return new NF0();
            case 117:
                return new C6375NCz();
            case 118:
                return new C6427NEz();
            case 119:
                return new C6374NCy();
            case 120:
                return new C6426NEy();
            case 121:
                return new C6373NCx();
            case 122:
                return new C6424NEw();
            case 123:
                return new NDQ();
            case 124:
                return new NDB();
            case 125:
                return new C6422NEu();
            case 126:
                return new C6370NCu();
            case 127:
                return new NFR();
            case 128:
                return new NDJ();
            case 129:
                return new NFE();
            case 130:
                return new ND9();
            case 131:
                return new NFD();
            case 132:
                return new ND8();
            case 133:
                return new NFQ();
            case 134:
                return new NFY();
            case 135:
                return new NFX();
            case 136:
                return new NDO();
            default:
                return A02(i2, i, r8, obj);
        }
    }
}
