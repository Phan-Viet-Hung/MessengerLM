package X;

import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.closefriendsfeed.components.CloseFriendsFeedGalleryCounterVisibilityState;
import com.facebook.messaging.closefriendsfeed.data.CloseFriendsFeedAudienceManager;
import com.facebook.messaging.closefriendsfeed.fragment.CloseFriendsFeedFragmentNavigation;
import com.facebook.messaging.emoji.quickemojipicker.controller.QuickEmojiPickerController;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.aibot.nullstate.creator.AiBotThreadNullStateCreator;
import com.facebook.messaging.msys.thread.aibot.repository.MetaAiRepository;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.presence.note.settings.ui.NotesSettingsCreationController;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import com.facebook.presence.status.viewer.viewmodel.StatusViewerViewModel;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.metaaivoicestate.api.gen.ChatHistory;
import com.facebook.rsys.metaaivoicestate.api.gen.ChatMessage;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.voicecard.core.impl.fragment.VoiceCardFragment;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8I extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public L8I(5Bx r2) {
        super(2, r2);
        this.$t = 57;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:150:0x031b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:153:0x0333 A[PHI: r4
      0x0333: PHI (r4v24 X.1HI) = (r4v22 X.1HI), (r4v25 X.1HI) binds: [B:149:0x0319, B:152:0x0331] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0331, code lost:
    
        if (r0 == r4) goto L153;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object A00(int r8, java.lang.Object r9, java.lang.Object r10) throws X.0S4 {
        /*
            Method dump skipped, instruction units count: 958
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.L8I.A00(int, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:194:0x0496  */
    /* JADX WARN: Code duplicated, block: B:198:0x04a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:199:0x04a1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:197:0x049e -> B:192:0x0482). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:189:0x0475
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object A01(int r25, java.lang.Object r26, java.lang.Object r27) {
        /*
            Method dump skipped, instruction units count: 1438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.L8I.A01(int, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static Object A02(Object obj, Object obj2) {
        L8I l8i = (L8I) obj2;
        1HI r5 = 1HI.A02;
        int i = l8i.A00;
        if (i == 0) {
            Fuk fuk = ((C5233MkC) A0N(obj, l8i)).A06.A0C;
            FZ9 fz9 = new FZ9(17, (5Bx) null);
            l8i.A00 = 1;
            if (2qk.A00(l8i, fz9, fuk) == r5) {
                return r5;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        19I.A0D(((C5233MkC) l8i.A01).A04).markerPoint(544418043, ((C5233MkC) l8i.A01).A00, "relevant_messages_sent");
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = ((C5233MkC) l8i.A01).A08.A0B;
        if (metaAiRsysSdkRealTimeSession != null) {
            metaAiRsysSdkRealTimeSession.Fdh(7);
        }
        C5233MkC.A02((C5233MkC) l8i.A01, true);
        C5233MkC c5233MkC = (C5233MkC) l8i.A01;
        c5233MkC.A06.A01 = new ChatHistory(3Bc.A0B(new ChatMessage[]{new ChatMessage(1, c5233MkC.A0B)}));
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession2 = ((C5233MkC) l8i.A01).A08.A0B;
        if (metaAiRsysSdkRealTimeSession2 != null) {
            C5233MkC c5233MkC2 = (C5233MkC) l8i.A01;
            NIA.A02(c5233MkC2.A06.A01(c5233MkC2.A01, true), metaAiRsysSdkRealTimeSession2, metaAiRsysSdkRealTimeSession2.A0b, 5);
        }
        ((C5233MkC) l8i.A01).A0F = true;
        return Unit.INSTANCE;
    }

    public static Object A03(Object obj, Object obj2) {
        L8I l8i = (L8I) obj2;
        1HI r5 = 1HI.A02;
        int i = l8i.A00;
        if (i == 0) {
            ((C5326MmW) 19I.A0F(((StatusViewerViewModel) A0N(obj, l8i)).A0E)).A0C("carousel_fetch_start");
            StatusViewerViewModel statusViewerViewModel = (StatusViewerViewModel) l8i.A01;
            C6438NGg c6438NGg = new C6438NGg(statusViewerViewModel, null, 6);
            l8i.A00 = 1;
            obj = StatusViewerViewModel.A00(statusViewerViewModel, l8i, L7B.A06(109), c6438NGg);
            if (obj == r5) {
                return r5;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        ((C5326MmW) 19I.A0F(((StatusViewerViewModel) l8i.A01).A0E)).A0C(obj instanceof Qt3 ? "carousel_fetch_end" : "carousel_fetch_fail");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static Object A04(Object obj, Object obj2) throws 0S4 {
        5Bx r6 = (L8I) obj2;
        1HI r4 = 1HI.A02;
        int i = r6.A00;
        if (i == 0) {
            NotesCreationFragment notesCreationFragment = (NotesCreationFragment) A0N(obj, r6);
            NotesSettingsCreationController notesSettingsCreationController = notesCreationFragment.A0J;
            if (notesSettingsCreationController == null) {
                AbstractC1600L6t.A17();
            } else {
                Context context = notesCreationFragment.A00;
                if (context == null) {
                    AbstractC1600L6t.A1A();
                } else {
                    r6.A00 = 1;
                    obj = notesSettingsCreationController.A06(context, r6, false);
                    if (obj == r4) {
                        return r4;
                    }
                }
            }
            throw 0S4.createAndThrow();
        }
        if (i != 1) {
            throw 18k.A0i();
        }
        04M.A01(obj);
        C2422Lbj c2422Lbj = (C2422Lbj) obj;
        NotesCreationFragment notesCreationFragment2 = (NotesCreationFragment) r6.A01;
        C2524Lds c2524Lds = notesCreationFragment2.A0D;
        if (c2524Lds == null) {
            AbstractC1600L6t.A1E();
            throw 0S4.createAndThrow();
        }
        NotesCreationFragment.A0J(NotesCreationFragment.A04(c2524Lds, c2422Lbj, null, notesCreationFragment2), notesCreationFragment2);
        return Unit.INSTANCE;
    }

    public static Object A05(Object obj, Object obj2) {
        MIX m2h;
        L8I l8i = (L8I) obj2;
        1HI r4 = 1HI.A02;
        int i = l8i.A00;
        try {
            if (i == 0) {
                04M.A01(obj);
                MMC mmc = (MMC) l8i.A01;
                fum fumVar = mmc.A03;
                Long lA0w = 7Br.A0w(mmc.A00);
                l8i.A00 = 1;
                obj = fumVar.invoke(lA0w, l8i);
                if (obj == r4) {
                    return r4;
                }
            } else {
                if (i != 1) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
            }
            m2h = (MIX) obj;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            0sS.A0L("InstantsMediaReplySendAttempt", "media_reply_write: %s", new Object[]{001.A0d(e2)});
            m2h = new M2h();
        }
        MMC mmc2 = (MMC) l8i.A01;
        synchronized (mmc2.A02) {
            mmc2.A01 = m2h;
        }
        return m2h;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static Object A06(Object obj, Object obj2) throws 0S4 {
        5Bx r6 = (L8I) obj2;
        1HI r4 = 1HI.A02;
        int i = r6.A00;
        if (i == 0) {
            C1789LFg c1789LFg = (C1789LFg) A0N(obj, r6);
            int i2 = C1789LFg.A0K;
            InterfaceC6728NSw interfaceC6728NSw = c1789LFg.A07;
            if (interfaceC6728NSw == null) {
                csz.A0x("notesCustomAudienceRepository");
                throw 0S4.createAndThrow();
            }
            NotesAudienceControlType notesAudienceControlType = c1789LFg.A09;
            if (notesAudienceControlType == null) {
                csz.A0x("selectedOptionTag");
                throw 0S4.createAndThrow();
            }
            NotesAudienceListType notesAudienceListType = notesAudienceControlType == NotesAudienceControlType.CUSTOM ? NotesAudienceListType.ALLOWLIST : NotesAudienceListType.BLOCKLIST;
            r6.A00 = 1;
            obj = interfaceC6728NSw.Aow(notesAudienceListType, r6);
            if (obj == r4) {
                return r4;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        List list = (List) obj;
        if (list != null) {
            C1789LFg c1789LFg2 = (C1789LFg) r6.A01;
            int i3 = C1789LFg.A0K;
            Context context = c1789LFg2.A00;
            if (context == null) {
                AbstractC1600L6t.A1A();
                throw 0S4.createAndThrow();
            }
            8DA r5 = (8DA) 1FV.A01(context, 65633);
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ThreadKey threadKeyA03 = r5.A03(002.A09(it));
                if (threadKeyA03 != null) {
                    builder.add(threadKeyA03);
                }
            }
            ImmutableList immutableListA00 = 393.A00(builder);
            ((C1789LFg) r6.A01).A0C.invoke(immutableListA00);
            C1789LFg.A03((C1789LFg) r6.A01, immutableListA00);
        } else {
            C1789LFg.A03((C1789LFg) r6.A01, ImmutableList.builder().build());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:13:0x0045  */
    public static Object A07(Object obj, Object obj2) throws 0S4 {
        boolean z;
        User user;
        L8I l8i = (L8I) obj2;
        if (l8i.A00 != 0) {
            throw 18k.A0i();
        }
        C1791LFi c1791LFi = (C1791LFi) A0N(obj, l8i);
        CallerContext callerContext = C1791LFi.A0x;
        19I.A0F(c1791LFi.A0k);
        C1791LFi c1791LFi2 = (C1791LFi) l8i.A01;
        if (c1791LFi2.A06 != null) {
            0ry r1 = (0ry) 19I.A0F(c1791LFi2.A0e);
            csz.A0o(r1);
            if (r1 == 0ry.A05) {
                z = 18k.A1Y(1B2.A06(), 72342728331440238L);
            }
            if (z && (user = (User) 19h.A03(134).orNull()) != null) {
                C1791LFi c1791LFi3 = (C1791LFi) l8i.A01;
                Context context = c1791LFi3.A00;
                if (context == null) {
                    AbstractC1600L6t.A1A();
                } else {
                    FbUserSession fbUserSession = c1791LFi3.A06;
                    if (fbUserSession == null) {
                        csz.A0x("fbUserSession");
                    } else {
                        String strA04 = C3605Lvm.A04(context, fbUserSession, (0ry) 19I.A0F(c1791LFi3.A0e), user);
                        if (strA04 != null) {
                            Uri uriA04 = null;
                            try {
                                uriA04 = 09E.A04(strA04);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                            if (uriA04 != null) {
                                8fL.A02().FMZ(uriA04, C1791LFi.A0y, C1791LFi.A0x, "StatusComposerFragment.prefetchProfilePhoto");
                            }
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        csz.A0x("fbUserSession");
        throw 0S4.createAndThrow();
    }

    public static Object A08(Object obj, Object obj2) {
        Object value;
        C2358Lah c2358Lah;
        L8I l8i = (L8I) obj2;
        1HI r4 = 1HI.A02;
        int i = l8i.A00;
        if (i == 0) {
            ((LDP) A0N(obj, l8i)).A05.DRE();
            long jA0J = 18k.A0J(18l.A0M(((LDP) l8i.A01).A03), 72620934837174663L);
            l8i.A00 = 1;
            if (1yl.A01(l8i, jA0J) == r4) {
                return r4;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        Yoq yoq = ((LDP) l8i.A01).A0I;
        do {
            value = yoq.getValue();
            c2358Lah = new C2358Lah();
            c2358Lah.A00 = true;
        } while (!AbstractC1600L6t.A1a(value, c2358Lah, yoq));
        return Unit.INSTANCE;
    }

    public static Object A09(Object obj, Object obj2) {
        L8I l8i = (L8I) obj2;
        1HI r5 = 1HI.A02;
        int i = l8i.A00;
        if (i == 0) {
            39g r2 = 1wn.A03(new NIL(10, (5Bx) null), C1791LFi.A06((C1791LFi) A0N(obj, l8i)).A0z, C1791LFi.A06((C1791LFi) l8i.A01).A0x);
            C6367NCr c6367NCrA00 = C6367NCr.A00(l8i.A01, 33);
            l8i.A00 = 1;
            if (r2.collect(c6367NCrA00, l8i) == r5) {
                return r5;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        return Unit.INSTANCE;
    }

    public static Object A0A(Object obj, Object obj2) {
        L8I l8i = (L8I) obj;
        1HI r4 = 1HI.A02;
        int i = l8i.A00;
        if (i == 0) {
            fvd fvdVarA0S = Dhh.A0S(1wn.A01(new HgI(1, (5Bx) null), ((MMj) 19I.A0F(((C3839Lzd) A0N(obj2, l8i)).A08)).A08, ((MMj) 19I.A0F(((C3839Lzd) l8i.A01).A08)).A09, ((MMj) 19I.A0F(((C3839Lzd) l8i.A01).A08)).A07, ((C3839Lzd) l8i.A01).A0A));
            C6367NCr c6367NCrA00 = C6367NCr.A00(l8i.A01, 18);
            l8i.A00 = 1;
            if (fvdVarA0S.collect(c6367NCrA00, l8i) == r4) {
                return r4;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj2);
        }
        return Unit.INSTANCE;
    }

    public static Object A0B(Object obj, Object obj2) {
        Scg scgA19;
        L8I l8i = (L8I) obj;
        1HI r3 = 1HI.A02;
        int i = l8i.A00;
        if (i == 0) {
            VoiceCardFragment voiceCardFragment = (VoiceCardFragment) ((C5984Myl) A0N(obj2, l8i)).A03;
            if (voiceCardFragment != null && (scgA19 = AbstractC1601L6u.A19(VoiceCardFragment.A02(voiceCardFragment).A0e, 19)) != null && A0P(l8i.A01, l8i, scgA19, 13) == r3) {
                return r3;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj2);
        }
        return Unit.INSTANCE;
    }

    public static Object A0C(Object obj, Object obj2) {
        Scg scgA19;
        L8I l8i = (L8I) obj;
        1HI r3 = 1HI.A02;
        int i = l8i.A00;
        if (i == 0) {
            VoiceCardFragment voiceCardFragment = (VoiceCardFragment) ((C5984Myl) A0N(obj2, l8i)).A03;
            if (voiceCardFragment != null && (scgA19 = AbstractC1601L6u.A19(VoiceCardFragment.A02(voiceCardFragment).A0e, 20)) != null && A0P(l8i.A01, l8i, scgA19, 14) == r3) {
                return r3;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj2);
        }
        return Unit.INSTANCE;
    }

    public static Object A0D(Object obj, Object obj2) {
        L8I l8i = (L8I) obj;
        1HI r4 = 1HI.A02;
        int i = l8i.A00;
        if (i == 0) {
            Mm4 mm4 = (Mm4) A0N(obj2, l8i);
            1cg r0 = Mm4.A0P;
            Scg scg = 6bo.A00(((Mm4) l8i.A01).A0B, new 5Vh(mm4.A02, mm4.A06, mm4.A0C)).A02;
            NIB nibA02 = NIB.A02(l8i.A01, null, 35);
            l8i.A00 = 1;
            if (1wa.A00(l8i, nibA02, scg) == r4) {
                return r4;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj2);
        }
        return Unit.INSTANCE;
    }

    public static Object A0E(Object obj, Object obj2) {
        L8I l8i = (L8I) obj;
        1HI r4 = 1HI.A02;
        int i = l8i.A00;
        if (i == 0) {
            MetaAiRepository metaAiRepository = (MetaAiRepository) 18k.A0n(((C5083Mgh) A0N(obj2, l8i)).A09);
            C5083Mgh c5083Mgh = (C5083Mgh) l8i.A01;
            MailboxThreadSourceKey mailboxThreadSourceKey = c5083Mgh.A0B;
            Context context = c5083Mgh.A04;
            l8i.A00 = 1;
            obj2 = metaAiRepository.A02(context, mailboxThreadSourceKey, l8i);
            if (obj2 == r4) {
                return r4;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj2);
        }
        int i2 = ((ThreadThemeInfo) obj2).A0O;
        C1725LBs c1725LBs = ((C5083Mgh) l8i.A01).A01;
        if (c1725LBs != null) {
            Dhh.A14(c1725LBs, i2);
        }
        return Unit.INSTANCE;
    }

    public static Object A0F(Object obj, Object obj2) {
        L8I l8i = (L8I) obj;
        1HI r3 = 1HI.A02;
        int i = l8i.A00;
        try {
            if (i == 0) {
                04M.A01(obj2);
                CloseFriendsFeedAudienceManager closeFriendsFeedAudienceManager = (CloseFriendsFeedAudienceManager) 19I.A0F(((CloseFriendsFeedFragmentNavigation) l8i.A01).A03);
                FbUserSession fbUserSession = ((CloseFriendsFeedFragmentNavigation) l8i.A01).A01;
                l8i.A00 = 1;
                obj2 = closeFriendsFeedAudienceManager.A02(fbUserSession, l8i);
                if (obj2 == r3) {
                    return r3;
                }
            } else {
                if (i != 1) {
                    throw 18k.A0i();
                }
                04M.A01(obj2);
            }
            C2459LcQ c2459LcQ = (C2459LcQ) obj2;
            C2419Lbg c2419Lbg = c2459LcQ.A00;
            Boolean bool = c2459LcQ.A01;
            C3829LzR c3829LzR = new C3829LzR();
            c3829LzR.A00 = c2419Lbg;
            c3829LzR.A01 = bool;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3829LzR;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            0sS.A0O("CloseFriendsFeedNav", e2, "Failed to fetch Close Friends audience");
            return C3830LzS.A00;
        }
    }

    public static Object A0G(Object obj, Object obj2) {
        L8I l8i = (L8I) obj;
        1HI r5 = 1HI.A02;
        int i = l8i.A00;
        if (i == 0) {
            AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = (AiBotImmersivePreviewTabViewModel) A0N(obj2, l8i);
            AiBotImmersiveRepository aiBotImmersiveRepository = aiBotImmersivePreviewTabViewModel.A07;
            Fv3.A1D(aiBotImmersivePreviewTabViewModel.A00);
            AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel2 = (AiBotImmersivePreviewTabViewModel) l8i.A01;
            FbUserSession fbUserSession = aiBotImmersivePreviewTabViewModel2.A02;
            List listA1O = QJb.A1O(aiBotImmersivePreviewTabViewModel2.A08);
            l8i.A00 = 1;
            if (!listA1O.isEmpty() && aiBotImmersiveRepository.A04.A0D(fbUserSession, listA1O, l8i) == r5) {
                return r5;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj2);
        }
        ((AiBotImmersivePreviewTabViewModel) l8i.A01).A08.clear();
        return Unit.INSTANCE;
    }

    public static Object A0H(Object obj, Object obj2) {
        L8I l8i = (L8I) obj;
        1HI r4 = 1HI.A02;
        int i = l8i.A00;
        if (i == 0) {
            C5985Mym c5985Mym = (C5985Mym) A0N(obj2, l8i);
            int i2 = C5985Mym.A0l;
            6Ca r2 = NIK.A00(l8i.A01, ((3Da) ((1wE) 19I.A0F(c5985Mym.A0H))).A0H, 2);
            C6367NCr c6367NCrA00 = C6367NCr.A00(l8i.A01, 11);
            l8i.A00 = 1;
            if (r2.collect(c6367NCrA00, l8i) == r4) {
                return r4;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj2);
        }
        return Unit.INSTANCE;
    }

    public static Object A0I(Object obj, Object obj2) {
        L8I l8i = (L8I) obj;
        1HI r4 = 1HI.A02;
        int i = l8i.A00;
        if (i == 0) {
            C5985Mym c5985Mym = (C5985Mym) A0N(obj2, l8i);
            int i2 = C5985Mym.A0l;
            6Ca r2 = NIK.A00(l8i.A01, ((3Da) ((1wE) 19I.A0F(c5985Mym.A0H))).A0B, 3);
            NIB nibA02 = NIB.A02(l8i.A01, null, 26);
            l8i.A00 = 1;
            if (1wa.A00(l8i, nibA02, r2) == r4) {
                return r4;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj2);
        }
        return Unit.INSTANCE;
    }

    public static Object A0J(Object obj, Object obj2) {
        L8I l8i = (L8I) obj;
        1HI r4 = 1HI.A02;
        int i = l8i.A00;
        if (i == 0) {
            6Ca r2 = NIK.A00(l8i.A01, ((3Da) C5984Myl.A00((C5984Myl) A0N(obj2, l8i))).A0H, 4);
            C6367NCr c6367NCrA00 = C6367NCr.A00(l8i.A01, 16);
            l8i.A00 = 1;
            if (r2.collect(c6367NCrA00, l8i) == r4) {
                return r4;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj2);
        }
        return Unit.INSTANCE;
    }

    public static Object A0K(Object obj, Object obj2) {
        L8I l8i = (L8I) obj;
        1HI r5 = 1HI.A02;
        int i = l8i.A00;
        if (i == 0) {
            6Ca r2 = NIK.A00(l8i.A01, ((3Da) C5984Myl.A00((C5984Myl) A0N(obj2, l8i))).A0B, 5);
            NIB nibA02 = NIB.A02(l8i.A01, null, 31);
            l8i.A00 = 1;
            if (1wa.A00(l8i, nibA02, r2) == r5) {
                return r5;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj2);
        }
        return Unit.INSTANCE;
    }

    public static Object A0L(Object obj, Object obj2) {
        Scg scgA19;
        L8I l8i = (L8I) obj;
        1HI r3 = 1HI.A02;
        int i = l8i.A00;
        if (i == 0) {
            VoiceCardFragment voiceCardFragment = (VoiceCardFragment) ((C5985Mym) A0N(obj2, l8i)).A05;
            if (voiceCardFragment != null && (scgA19 = AbstractC1601L6u.A19(VoiceCardFragment.A02(voiceCardFragment).A0e, 19)) != null && A0P(l8i.A01, l8i, scgA19, 7) == r3) {
                return r3;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj2);
        }
        return Unit.INSTANCE;
    }

    public static Object A0M(Object obj, Object obj2) {
        Scg scgA19;
        L8I l8i = (L8I) obj;
        1HI r3 = 1HI.A02;
        int i = l8i.A00;
        if (i == 0) {
            VoiceCardFragment voiceCardFragment = (VoiceCardFragment) ((C5985Mym) A0N(obj2, l8i)).A05;
            if (voiceCardFragment != null && (scgA19 = AbstractC1601L6u.A19(VoiceCardFragment.A02(voiceCardFragment).A0e, 20)) != null && A0P(l8i.A01, l8i, scgA19, 8) == r3) {
                return r3;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj2);
        }
        return Unit.INSTANCE;
    }

    public static Object A0N(Object obj, L8I l8i) {
        04M.A01(obj);
        return l8i.A01;
    }

    public static Object A0O(Object obj, L8I l8i) {
        1HI r3 = 1HI.A02;
        int i = l8i.A00;
        if (i == 0) {
            Dhi.A1G(true, ((CloseFriendsFeedGalleryCounterVisibilityState) A0N(obj, l8i)).A02);
            long j = ((CloseFriendsFeedGalleryCounterVisibilityState) l8i.A01).A00;
            l8i.A00 = 1;
            if (1yl.A01(l8i, j) == r3) {
                return r3;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        Dhi.A1G(false, ((CloseFriendsFeedGalleryCounterVisibilityState) l8i.A01).A02);
        return Unit.INSTANCE;
    }

    @NeverInline
    public static Object A0P(Object obj, L8I l8i, Scg scg, int i) {
        C6367NCr c6367NCr = new C6367NCr(obj, i);
        l8i.A00 = 1;
        return scg.collect(c6367NCr, l8i);
    }

    @NeverInline
    public static Object A0Q(Object obj, L8I l8i, 4HU r4, int i) {
        C6367NCr c6367NCr = new C6367NCr(obj, i);
        l8i.A00 = 1;
        return r4.collect(c6367NCr, l8i);
    }

    public static L8I A0R(Object obj, 5Bx r2, int i) {
        return new L8I(obj, r2, i);
    }

    public static void A0S(Object obj, 4sK r3, 5zU r4, int i) {
        1G9.A06(r3, new L8I(obj, null, i), r4);
    }

    public static void A0T(Object obj, 5zU r3, int i) {
        1G9.A06(1Eu.A00, new L8I(obj, null, i), r3);
    }

    public final 5Bx create(Object obj, 5Bx r4) {
        Object obj2;
        int i;
        switch (this.$t) {
            case 0:
                obj2 = this.A01;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                obj2 = this.A01;
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj2 = this.A01;
                i = 2;
                break;
            case 3:
                obj2 = this.A01;
                i = 3;
                break;
            case 4:
                obj2 = this.A01;
                i = 4;
                break;
            case 5:
                obj2 = this.A01;
                i = 5;
                break;
            case 6:
                obj2 = this.A01;
                i = 6;
                break;
            case 7:
                obj2 = this.A01;
                i = 7;
                break;
            case 8:
                obj2 = this.A01;
                i = 8;
                break;
            case 9:
                obj2 = this.A01;
                i = 9;
                break;
            case 10:
                obj2 = this.A01;
                i = 10;
                break;
            case 11:
                obj2 = this.A01;
                i = 11;
                break;
            case 12:
                obj2 = this.A01;
                i = 12;
                break;
            case 13:
                obj2 = this.A01;
                i = 13;
                break;
            case 14:
                obj2 = this.A01;
                i = 14;
                break;
            case 15:
                obj2 = this.A01;
                i = 15;
                break;
            case 16:
                obj2 = this.A01;
                i = 16;
                break;
            case 17:
                obj2 = this.A01;
                i = 17;
                break;
            case 18:
                obj2 = this.A01;
                i = 18;
                break;
            case 19:
                obj2 = this.A01;
                i = 19;
                break;
            case 20:
                obj2 = this.A01;
                i = 20;
                break;
            case 21:
                obj2 = this.A01;
                i = 21;
                break;
            case 22:
                obj2 = this.A01;
                i = 22;
                break;
            case 23:
                obj2 = this.A01;
                i = 23;
                break;
            case 24:
                obj2 = this.A01;
                i = 24;
                break;
            case 25:
                obj2 = this.A01;
                i = 25;
                break;
            case 26:
                obj2 = this.A01;
                i = 26;
                break;
            case 27:
                obj2 = this.A01;
                i = 27;
                break;
            case 28:
                obj2 = this.A01;
                i = 28;
                break;
            case 29:
                obj2 = this.A01;
                i = 29;
                break;
            case 30:
                obj2 = this.A01;
                i = 30;
                break;
            case 31:
                obj2 = this.A01;
                i = 31;
                break;
            case 32:
                obj2 = this.A01;
                i = 32;
                break;
            case 33:
                obj2 = this.A01;
                i = 33;
                break;
            case 34:
                obj2 = this.A01;
                i = 34;
                break;
            case 35:
                obj2 = this.A01;
                i = 35;
                break;
            case 36:
                obj2 = this.A01;
                i = 36;
                break;
            case 37:
                obj2 = this.A01;
                i = 37;
                break;
            case 38:
                obj2 = this.A01;
                i = 38;
                break;
            case 39:
                obj2 = this.A01;
                i = 39;
                break;
            case 40:
                obj2 = this.A01;
                i = 40;
                break;
            case 41:
                obj2 = this.A01;
                i = 41;
                break;
            case 42:
                obj2 = this.A01;
                i = 42;
                break;
            case 43:
                obj2 = this.A01;
                i = 43;
                break;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                obj2 = this.A01;
                i = 44;
                break;
            case 45:
                obj2 = this.A01;
                i = 45;
                break;
            case 46:
                obj2 = this.A01;
                i = 46;
                break;
            case 47:
                obj2 = this.A01;
                i = 47;
                break;
            case 48:
                obj2 = this.A01;
                i = 48;
                break;
            case 49:
                obj2 = this.A01;
                i = 49;
                break;
            case 50:
                obj2 = this.A01;
                i = 50;
                break;
            case 51:
                obj2 = this.A01;
                i = 51;
                break;
            case 52:
                obj2 = this.A01;
                i = 52;
                break;
            case 53:
                obj2 = this.A01;
                i = 53;
                break;
            case 54:
                obj2 = this.A01;
                i = 54;
                break;
            case 55:
                obj2 = this.A01;
                i = 55;
                break;
            case 56:
                obj2 = this.A01;
                i = 56;
                break;
            case 57:
                L8I l8i = new L8I(r4);
                l8i.A01 = obj;
                return l8i;
            case 58:
                obj2 = this.A01;
                i = 58;
                break;
            case 59:
                obj2 = this.A01;
                i = 59;
                break;
            case 60:
                obj2 = this.A01;
                i = 60;
                break;
            case 61:
                obj2 = this.A01;
                i = 61;
                break;
            case 62:
                obj2 = this.A01;
                i = 62;
                break;
            case 63:
                obj2 = this.A01;
                i = 63;
                break;
            case 64:
                obj2 = this.A01;
                i = 64;
                break;
            case 65:
                obj2 = this.A01;
                i = 65;
                break;
            case 66:
                obj2 = this.A01;
                i = 66;
                break;
            case 67:
                obj2 = this.A01;
                i = 67;
                break;
            case 68:
                obj2 = this.A01;
                i = 68;
                break;
            case 69:
                obj2 = this.A01;
                i = 69;
                break;
            case 70:
                obj2 = this.A01;
                i = 70;
                break;
            case 71:
                obj2 = this.A01;
                i = 71;
                break;
            case 72:
                obj2 = this.A01;
                i = 72;
                break;
            case 73:
                obj2 = this.A01;
                i = 73;
                break;
            case 74:
                obj2 = this.A01;
                i = 74;
                break;
            case 75:
                obj2 = this.A01;
                i = 75;
                break;
            case 76:
                obj2 = this.A01;
                i = 76;
                break;
            case 77:
                obj2 = this.A01;
                i = 77;
                break;
            case 78:
                obj2 = this.A01;
                i = 78;
                break;
            case 79:
                obj2 = this.A01;
                i = 79;
                break;
            case 80:
                obj2 = this.A01;
                i = 80;
                break;
            case 81:
                obj2 = this.A01;
                i = 81;
                break;
            case 82:
                obj2 = this.A01;
                i = 82;
                break;
            case 83:
                obj2 = this.A01;
                i = 83;
                break;
            case 84:
                obj2 = this.A01;
                i = 84;
                break;
            case 85:
                obj2 = this.A01;
                i = 85;
                break;
            case 86:
                obj2 = this.A01;
                i = 86;
                break;
            case 87:
                obj2 = this.A01;
                i = 87;
                break;
            case 88:
                obj2 = this.A01;
                i = 88;
                break;
            case 89:
                obj2 = this.A01;
                i = 89;
                break;
            case 90:
                obj2 = this.A01;
                i = 90;
                break;
            case 91:
                obj2 = this.A01;
                i = 91;
                break;
            case 92:
                obj2 = this.A01;
                i = 92;
                break;
            case 93:
                obj2 = this.A01;
                i = 93;
                break;
            case 94:
                obj2 = this.A01;
                i = 94;
                break;
            case 95:
                obj2 = this.A01;
                i = 95;
                break;
            case 96:
                obj2 = this.A01;
                i = 96;
                break;
            case 97:
                obj2 = this.A01;
                i = 97;
                break;
            default:
                obj2 = this.A01;
                i = 98;
                break;
        }
        return A0R(obj2, r4, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Object obj3;
        int i;
        L8I l8i;
        5Bx r4 = (5Bx) obj2;
        switch (this.$t) {
            case 0:
                obj3 = this.A01;
                i = 0;
                l8i = A0R(obj3, r4, i);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                obj3 = this.A01;
                i = 1;
                l8i = A0R(obj3, r4, i);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj3 = this.A01;
                i = 2;
                l8i = A0R(obj3, r4, i);
                break;
            case 3:
                obj3 = this.A01;
                i = 3;
                l8i = A0R(obj3, r4, i);
                break;
            case 4:
                obj3 = this.A01;
                i = 4;
                l8i = A0R(obj3, r4, i);
                break;
            case 5:
                obj3 = this.A01;
                i = 5;
                l8i = A0R(obj3, r4, i);
                break;
            case 6:
                obj3 = this.A01;
                i = 6;
                l8i = A0R(obj3, r4, i);
                break;
            case 7:
                obj3 = this.A01;
                i = 7;
                l8i = A0R(obj3, r4, i);
                break;
            case 8:
                obj3 = this.A01;
                i = 8;
                l8i = A0R(obj3, r4, i);
                break;
            case 9:
                obj3 = this.A01;
                i = 9;
                l8i = A0R(obj3, r4, i);
                break;
            case 10:
                obj3 = this.A01;
                i = 10;
                l8i = A0R(obj3, r4, i);
                break;
            case 11:
                obj3 = this.A01;
                i = 11;
                l8i = A0R(obj3, r4, i);
                break;
            case 12:
                obj3 = this.A01;
                i = 12;
                l8i = A0R(obj3, r4, i);
                break;
            case 13:
                obj3 = this.A01;
                i = 13;
                l8i = A0R(obj3, r4, i);
                break;
            case 14:
                obj3 = this.A01;
                i = 14;
                l8i = A0R(obj3, r4, i);
                break;
            case 15:
                obj3 = this.A01;
                i = 15;
                l8i = A0R(obj3, r4, i);
                break;
            case 16:
                obj3 = this.A01;
                i = 16;
                l8i = A0R(obj3, r4, i);
                break;
            case 17:
                obj3 = this.A01;
                i = 17;
                l8i = A0R(obj3, r4, i);
                break;
            case 18:
                obj3 = this.A01;
                i = 18;
                l8i = A0R(obj3, r4, i);
                break;
            case 19:
                obj3 = this.A01;
                i = 19;
                l8i = A0R(obj3, r4, i);
                break;
            case 20:
                obj3 = this.A01;
                i = 20;
                l8i = A0R(obj3, r4, i);
                break;
            case 21:
                obj3 = this.A01;
                i = 21;
                l8i = A0R(obj3, r4, i);
                break;
            case 22:
                obj3 = this.A01;
                i = 22;
                l8i = A0R(obj3, r4, i);
                break;
            case 23:
                obj3 = this.A01;
                i = 23;
                l8i = A0R(obj3, r4, i);
                break;
            case 24:
                obj3 = this.A01;
                i = 24;
                l8i = A0R(obj3, r4, i);
                break;
            case 25:
                obj3 = this.A01;
                i = 25;
                l8i = A0R(obj3, r4, i);
                break;
            case 26:
                obj3 = this.A01;
                i = 26;
                l8i = A0R(obj3, r4, i);
                break;
            case 27:
                obj3 = this.A01;
                i = 27;
                l8i = A0R(obj3, r4, i);
                break;
            case 28:
                obj3 = this.A01;
                i = 28;
                l8i = A0R(obj3, r4, i);
                break;
            case 29:
                obj3 = this.A01;
                i = 29;
                l8i = A0R(obj3, r4, i);
                break;
            case 30:
                obj3 = this.A01;
                i = 30;
                l8i = A0R(obj3, r4, i);
                break;
            case 31:
                obj3 = this.A01;
                i = 31;
                l8i = A0R(obj3, r4, i);
                break;
            case 32:
                obj3 = this.A01;
                i = 32;
                l8i = A0R(obj3, r4, i);
                break;
            case 33:
                obj3 = this.A01;
                i = 33;
                l8i = A0R(obj3, r4, i);
                break;
            case 34:
                obj3 = this.A01;
                i = 34;
                l8i = A0R(obj3, r4, i);
                break;
            case 35:
                obj3 = this.A01;
                i = 35;
                l8i = A0R(obj3, r4, i);
                break;
            case 36:
                obj3 = this.A01;
                i = 36;
                l8i = A0R(obj3, r4, i);
                break;
            case 37:
                obj3 = this.A01;
                i = 37;
                l8i = A0R(obj3, r4, i);
                break;
            case 38:
                obj3 = this.A01;
                i = 38;
                l8i = A0R(obj3, r4, i);
                break;
            case 39:
                obj3 = this.A01;
                i = 39;
                l8i = A0R(obj3, r4, i);
                break;
            case 40:
                obj3 = this.A01;
                i = 40;
                l8i = A0R(obj3, r4, i);
                break;
            case 41:
                obj3 = this.A01;
                i = 41;
                l8i = A0R(obj3, r4, i);
                break;
            case 42:
                obj3 = this.A01;
                i = 42;
                l8i = A0R(obj3, r4, i);
                break;
            case 43:
                obj3 = this.A01;
                i = 43;
                l8i = A0R(obj3, r4, i);
                break;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                obj3 = this.A01;
                i = 44;
                l8i = A0R(obj3, r4, i);
                break;
            case 45:
                obj3 = this.A01;
                i = 45;
                l8i = A0R(obj3, r4, i);
                break;
            case 46:
                obj3 = this.A01;
                i = 46;
                l8i = A0R(obj3, r4, i);
                break;
            case 47:
                obj3 = this.A01;
                i = 47;
                l8i = A0R(obj3, r4, i);
                break;
            case 48:
                obj3 = this.A01;
                i = 48;
                l8i = A0R(obj3, r4, i);
                break;
            case 49:
                obj3 = this.A01;
                i = 49;
                l8i = A0R(obj3, r4, i);
                break;
            case 50:
                obj3 = this.A01;
                i = 50;
                l8i = A0R(obj3, r4, i);
                break;
            case 51:
                obj3 = this.A01;
                i = 51;
                l8i = A0R(obj3, r4, i);
                break;
            case 52:
                obj3 = this.A01;
                i = 52;
                l8i = A0R(obj3, r4, i);
                break;
            case 53:
                obj3 = this.A01;
                i = 53;
                l8i = A0R(obj3, r4, i);
                break;
            case 54:
                obj3 = this.A01;
                i = 54;
                l8i = A0R(obj3, r4, i);
                break;
            case 55:
                obj3 = this.A01;
                i = 55;
                l8i = A0R(obj3, r4, i);
                break;
            case 56:
                obj3 = this.A01;
                i = 56;
                l8i = A0R(obj3, r4, i);
                break;
            case 57:
                l8i = new L8I(r4);
                l8i.A01 = obj;
                break;
            case 58:
                obj3 = this.A01;
                i = 58;
                l8i = A0R(obj3, r4, i);
                break;
            case 59:
                obj3 = this.A01;
                i = 59;
                l8i = A0R(obj3, r4, i);
                break;
            case 60:
                obj3 = this.A01;
                i = 60;
                l8i = A0R(obj3, r4, i);
                break;
            case 61:
                obj3 = this.A01;
                i = 61;
                l8i = A0R(obj3, r4, i);
                break;
            case 62:
                obj3 = this.A01;
                i = 62;
                l8i = A0R(obj3, r4, i);
                break;
            case 63:
                obj3 = this.A01;
                i = 63;
                l8i = A0R(obj3, r4, i);
                break;
            case 64:
                obj3 = this.A01;
                i = 64;
                l8i = A0R(obj3, r4, i);
                break;
            case 65:
                obj3 = this.A01;
                i = 65;
                l8i = A0R(obj3, r4, i);
                break;
            case 66:
                obj3 = this.A01;
                i = 66;
                l8i = A0R(obj3, r4, i);
                break;
            case 67:
                obj3 = this.A01;
                i = 67;
                l8i = A0R(obj3, r4, i);
                break;
            case 68:
                obj3 = this.A01;
                i = 68;
                l8i = A0R(obj3, r4, i);
                break;
            case 69:
                obj3 = this.A01;
                i = 69;
                l8i = A0R(obj3, r4, i);
                break;
            case 70:
                obj3 = this.A01;
                i = 70;
                l8i = A0R(obj3, r4, i);
                break;
            case 71:
                obj3 = this.A01;
                i = 71;
                l8i = A0R(obj3, r4, i);
                break;
            case 72:
                obj3 = this.A01;
                i = 72;
                l8i = A0R(obj3, r4, i);
                break;
            case 73:
                obj3 = this.A01;
                i = 73;
                l8i = A0R(obj3, r4, i);
                break;
            case 74:
                obj3 = this.A01;
                i = 74;
                l8i = A0R(obj3, r4, i);
                break;
            case 75:
                obj3 = this.A01;
                i = 75;
                l8i = A0R(obj3, r4, i);
                break;
            case 76:
                obj3 = this.A01;
                i = 76;
                l8i = A0R(obj3, r4, i);
                break;
            case 77:
                obj3 = this.A01;
                i = 77;
                l8i = A0R(obj3, r4, i);
                break;
            case 78:
                obj3 = this.A01;
                i = 78;
                l8i = A0R(obj3, r4, i);
                break;
            case 79:
                obj3 = this.A01;
                i = 79;
                l8i = A0R(obj3, r4, i);
                break;
            case 80:
                obj3 = this.A01;
                i = 80;
                l8i = A0R(obj3, r4, i);
                break;
            case 81:
                obj3 = this.A01;
                i = 81;
                l8i = A0R(obj3, r4, i);
                break;
            case 82:
                obj3 = this.A01;
                i = 82;
                l8i = A0R(obj3, r4, i);
                break;
            case 83:
                obj3 = this.A01;
                i = 83;
                l8i = A0R(obj3, r4, i);
                break;
            case 84:
                obj3 = this.A01;
                i = 84;
                l8i = A0R(obj3, r4, i);
                break;
            case 85:
                obj3 = this.A01;
                i = 85;
                l8i = A0R(obj3, r4, i);
                break;
            case 86:
                obj3 = this.A01;
                i = 86;
                l8i = A0R(obj3, r4, i);
                break;
            case 87:
                obj3 = this.A01;
                i = 87;
                l8i = A0R(obj3, r4, i);
                break;
            case 88:
                obj3 = this.A01;
                i = 88;
                l8i = A0R(obj3, r4, i);
                break;
            case 89:
                obj3 = this.A01;
                i = 89;
                l8i = A0R(obj3, r4, i);
                break;
            case 90:
                obj3 = this.A01;
                i = 90;
                l8i = A0R(obj3, r4, i);
                break;
            case 91:
                obj3 = this.A01;
                i = 91;
                l8i = A0R(obj3, r4, i);
                break;
            case 92:
                obj3 = this.A01;
                i = 92;
                l8i = A0R(obj3, r4, i);
                break;
            case 93:
                obj3 = this.A01;
                i = 93;
                l8i = A0R(obj3, r4, i);
                break;
            case 94:
                obj3 = this.A01;
                i = 94;
                l8i = A0R(obj3, r4, i);
                break;
            case 95:
                obj3 = this.A01;
                i = 95;
                l8i = A0R(obj3, r4, i);
                break;
            case 96:
                obj3 = this.A01;
                i = 96;
                l8i = A0R(obj3, r4, i);
                break;
            case 97:
                obj3 = this.A01;
                i = 97;
                l8i = A0R(obj3, r4, i);
                break;
            default:
                obj3 = this.A01;
                i = 98;
                l8i = A0R(obj3, r4, i);
                break;
        }
        return l8i.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0V2 */
    /* JADX WARN: Code duplicated, block: B:298:0x04dc A[RETURN] */
    public final Object invokeSuspend(Object obj) throws 0S4, 0V2 {
        1HI r2;
        Object objA00;
        int i;
        Fragment fragment;
        Lifecycle.State state;
        5Bx r1;
        int i2;
        int i3;
        Lifecycle lifecycle;
        Lifecycle.State state2;
        5Bx r3;
        int i4;
        Fuk fuk;
        fum fumVarA02;
        Object obj2;
        fum fumVarA03;
        5Bx r4;
        int i5;
        Function1 function1;
        Object objA0L;
        int i6 = this.$t;
        switch (i6) {
            case 0:
                1HI r5 = 1HI.A02;
                int i7 = this.A00;
                if (i7 == 0) {
                    if (obj instanceof 04K) {
                        04M.A01(obj);
                    }
                    4qj r0 = (4qj) this.A01;
                    this.A00 = 1;
                    obj = 4lh.A01(r0, this);
                    if (obj == r5) {
                        return r5;
                    }
                } else {
                    if (i7 != 1) {
                        throw 18k.A0i();
                    }
                    if (obj instanceof 04K) {
                        04M.A01(obj);
                        return obj;
                    }
                }
                return obj;
            case TonePalette.NEUTRAL /* 1 */:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                function1 = (Function1) A0N(obj, this);
                objA0L = new Float(0.05f);
                function1.invoke(objA0L);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                function1 = ((6wr) A0N(obj, this)).A0C;
                objA0L = 001.A0L();
                function1.invoke(objA0L);
                return Unit.INSTANCE;
            case 3:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                function1 = ((6wr) A0N(obj, this)).A0C;
                objA0L = 001.A0L();
                function1.invoke(objA0L);
                return Unit.INSTANCE;
            case 4:
                r2 = 1HI.A02;
                int i8 = this.A00;
                i = 1;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                fragment = (Fragment) A0N(obj, this);
                state = Lifecycle.State.CREATED;
                fumVarA03 = new NIC(fragment, null, 1);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, fumVarA03, this);
                if (objA00 == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 5:
                r2 = 1HI.A02;
                int i9 = this.A00;
                i = 1;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                fragment = (Fragment) A0N(obj, this);
                state = Lifecycle.State.CREATED;
                r4 = null;
                i5 = 2;
                fumVarA03 = new NIC(fragment, r4, i5);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, fumVarA03, this);
                if (objA00 == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 6:
                r2 = 1HI.A02;
                int i10 = this.A00;
                i = 1;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                fragment = (Fragment) A0N(obj, this);
                state = Lifecycle.State.CREATED;
                r4 = null;
                i5 = 4;
                fumVarA03 = new NIC(fragment, r4, i5);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, fumVarA03, this);
                if (objA00 == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 7:
                r2 = 1HI.A02;
                int i11 = this.A00;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                LDK ldk = (LDK) A0N(obj, this);
                39g r6 = 1wn.A03(new NII(ldk, null, 0), ldk.A0A.A0e, ldk.A0E);
                C6367NCr c6367NCrA00 = C6367NCr.A00(this.A01, 0);
                this.A00 = 1;
                objA00 = r6.collect(c6367NCrA00, this);
                if (objA00 == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 8:
                r2 = 1HI.A02;
                int i12 = this.A00;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                Scg scg = ((AiBotImmersivePreviewTabViewModel) ((LFZ) A0N(obj, this)).A07.getValue()).A0B;
                C6367NCr c6367NCrA01 = C6367NCr.A00(this.A01, 1);
                this.A00 = 1;
                objA00 = scg.collect(c6367NCrA01, this);
                if (objA00 == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 9:
                r2 = 1HI.A02;
                int i13 = this.A00;
                i = 1;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                fragment = (Fragment) A0N(obj, this);
                state = Lifecycle.State.STARTED;
                r1 = null;
                i2 = 8;
                fumVarA03 = A0R(fragment, r1, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, fumVarA03, this);
                if (objA00 == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 10:
                r2 = 1HI.A02;
                int i14 = this.A00;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = (AiBotImmersivePreviewTabViewModel) A0N(obj, this);
                this.A00 = 1;
                objA00 = AiBotImmersivePreviewTabViewModel.A01(aiBotImmersivePreviewTabViewModel, this);
                if (objA00 == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 11:
                r2 = 1HI.A02;
                int i15 = this.A00;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel2 = (AiBotImmersivePreviewTabViewModel) A0N(obj, this);
                this.A00 = 1;
                objA00 = 2Cx.A00(new NIC(aiBotImmersivePreviewTabViewModel2.A09.getValue(), null, 44)).collect(C6367NCr.A00(aiBotImmersivePreviewTabViewModel2, 2), this);
                if (objA00 == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 12:
                return A0G(this, obj);
            case 13:
                1HI r7 = 1HI.A02;
                int i16 = this.A00;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                } else if (A0Q(this.A01, this, ((3Da) LFW.A02((LFW) A0N(obj, this))).A0C, 5) == r7) {
                    return r7;
                }
                throw Dhg.A0r();
            case 14:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                LFW.A03((LFW) A0N(obj, this));
                return Unit.INSTANCE;
            case 15:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                LFW.A03((LFW) A0N(obj, this));
                return Unit.INSTANCE;
            case 16:
                1HI r8 = 1HI.A02;
                int i17 = this.A00;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                } else if (A0Q(this.A01, this, ((3Da) LFW.A02((LFW) A0N(obj, this))).A0H, 6) == r8) {
                    return r8;
                }
                throw Dhg.A0r();
            case 17:
                r2 = 1HI.A02;
                int i18 = this.A00;
                i = 1;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                fragment = (Fragment) A0N(obj, this);
                state = Lifecycle.State.CREATED;
                fumVarA03 = NIB.A02(fragment, null, 23);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, fumVarA03, this);
                if (objA00 == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 18:
                r2 = 1HI.A02;
                int i19 = this.A00;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                } else {
                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionBS0 = ((NTG) 18k.A0q(((LFW) A0N(obj, this)).A0A)).BS0();
                    if (metaAiRsysSdkRealTimeSessionBS0 != null) {
                        this.A00 = 1;
                        objA00 = metaAiRsysSdkRealTimeSessionBS0.AmE(null, this);
                        if (objA00 == r2) {
                            return r2;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 19:
                return A0L(this, obj);
            case 20:
                r2 = 1HI.A02;
                int i20 = this.A00;
                i3 = 1;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                } else {
                    C5985Mym c5985Mym = (C5985Mym) A0N(obj, this);
                    Fragment fragment2 = c5985Mym.A05;
                    if (fragment2 != null && (lifecycle = fragment2.getLifecycle()) != null) {
                        state2 = Lifecycle.State.STARTED;
                        r3 = null;
                        i4 = 19;
                        obj2 = c5985Mym;
                        fumVarA02 = A0R(obj2, r3, i4);
                        this.A00 = i3;
                        objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state2, fumVarA02, this);
                        if (objA00 == r2) {
                            return r2;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 21:
                return A0M(this, obj);
            case 22:
                r2 = 1HI.A02;
                int i21 = this.A00;
                i3 = 1;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                } else {
                    C5985Mym c5985Mym2 = (C5985Mym) A0N(obj, this);
                    Fragment fragment3 = c5985Mym2.A05;
                    if (fragment3 != null && (lifecycle = fragment3.getLifecycle()) != null) {
                        state2 = Lifecycle.State.STARTED;
                        r3 = null;
                        i4 = 21;
                        obj2 = c5985Mym2;
                        fumVarA02 = A0R(obj2, r3, i4);
                        this.A00 = i3;
                        objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state2, fumVarA02, this);
                        if (objA00 == r2) {
                            return r2;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 23:
                r2 = 1HI.A02;
                int i22 = this.A00;
                i3 = 1;
                if (i22 != 0) {
                    if (i22 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                } else {
                    C5985Mym c5985Mym3 = (C5985Mym) A0N(obj, this);
                    Fragment fragment4 = c5985Mym3.A05;
                    if (fragment4 != null && (lifecycle = fragment4.getLifecycle()) != null) {
                        state2 = Lifecycle.State.STARTED;
                        fumVarA02 = NIB.A02(c5985Mym3, null, 24);
                        this.A00 = i3;
                        objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state2, fumVarA02, this);
                        if (objA00 == r2) {
                            return r2;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 24:
                1HI r9 = 1HI.A02;
                int i23 = this.A00;
                if (i23 == 0) {
                    C5985Mym c5985Mym4 = (C5985Mym) A0N(obj, this);
                    int i24 = C5985Mym.A0l;
                    if (A0Q(this.A01, this, ((3Da) ((1wE) 19I.A0F(c5985Mym4.A0H))).A09, 10) == r9) {
                        return r9;
                    }
                } else {
                    if (i23 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                }
                throw Dhg.A0r();
            case 25:
                r2 = 1HI.A02;
                int i25 = this.A00;
                i3 = 1;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                } else {
                    C5985Mym c5985Mym5 = (C5985Mym) A0N(obj, this);
                    Fragment fragment5 = c5985Mym5.A05;
                    if (fragment5 != null && (lifecycle = fragment5.getLifecycle()) != null) {
                        state2 = Lifecycle.State.STARTED;
                        r3 = null;
                        i4 = 24;
                        obj2 = c5985Mym5;
                        fumVarA02 = A0R(obj2, r3, i4);
                        this.A00 = i3;
                        objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state2, fumVarA02, this);
                        if (objA00 == r2) {
                            return r2;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 26:
                return A0H(this, obj);
            case 27:
                return A0I(this, obj);
            case 28:
                return A0B(this, obj);
            case 29:
                r2 = 1HI.A02;
                int i26 = this.A00;
                i3 = 1;
                if (i26 != 0) {
                    if (i26 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                } else {
                    C5984Myl c5984Myl = (C5984Myl) A0N(obj, this);
                    Fragment fragment6 = c5984Myl.A03;
                    if (fragment6 != null && (lifecycle = fragment6.getLifecycle()) != null) {
                        state2 = Lifecycle.State.STARTED;
                        r3 = null;
                        i4 = 28;
                        obj2 = c5984Myl;
                        fumVarA02 = A0R(obj2, r3, i4);
                        this.A00 = i3;
                        objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state2, fumVarA02, this);
                        if (objA00 == r2) {
                            return r2;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 30:
                return A0C(this, obj);
            case 31:
                r2 = 1HI.A02;
                int i27 = this.A00;
                i3 = 1;
                if (i27 != 0) {
                    if (i27 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                } else {
                    C5984Myl c5984Myl2 = (C5984Myl) A0N(obj, this);
                    Fragment fragment7 = c5984Myl2.A03;
                    if (fragment7 != null && (lifecycle = fragment7.getLifecycle()) != null) {
                        state2 = Lifecycle.State.STARTED;
                        r3 = null;
                        i4 = 30;
                        obj2 = c5984Myl2;
                        fumVarA02 = A0R(obj2, r3, i4);
                        this.A00 = i3;
                        objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state2, fumVarA02, this);
                        if (objA00 == r2) {
                            return r2;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 32:
                1HI r10 = 1HI.A02;
                int i28 = this.A00;
                if (i28 == 0) {
                    VoiceCardFragment voiceCardFragment = (VoiceCardFragment) ((C5984Myl) A0N(obj, this)).A03;
                    if (voiceCardFragment != null && (fuk = VoiceCardFragment.A02(voiceCardFragment).A0e) != null) {
                        if (A0Q(this.A01, this, fuk, 15) == r10) {
                            return r10;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i28 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                throw Dhg.A0r();
            case 33:
                r2 = 1HI.A02;
                int i29 = this.A00;
                i3 = 1;
                if (i29 != 0) {
                    if (i29 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                } else {
                    C5984Myl c5984Myl3 = (C5984Myl) A0N(obj, this);
                    Fragment fragment8 = c5984Myl3.A03;
                    if (fragment8 != null && (lifecycle = fragment8.getLifecycle()) != null) {
                        state2 = Lifecycle.State.STARTED;
                        r3 = null;
                        i4 = 32;
                        obj2 = c5984Myl3;
                        fumVarA02 = A0R(obj2, r3, i4);
                        this.A00 = i3;
                        objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state2, fumVarA02, this);
                        if (objA00 == r2) {
                            return r2;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 34:
                return A0J(this, obj);
            case 35:
                return A0K(this, obj);
            case 36:
                return A0D(this, obj);
            case 37:
                return A0A(this, obj);
            case 38:
                r2 = 1HI.A02;
                int i30 = this.A00;
                i = 1;
                if (i30 != 0) {
                    if (i30 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                fragment = (Fragment) A0N(obj, this);
                state = Lifecycle.State.CREATED;
                r1 = null;
                i2 = 37;
                fumVarA03 = A0R(fragment, r1, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, fumVarA03, this);
                if (objA00 == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 39:
                r2 = 1HI.A02;
                int i31 = this.A00;
                if (i31 != 0) {
                    if (i31 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                } else {
                    1ww r11 = (1ww) ((3Da) 19I.A0F(((C3839Lzd) A0N(obj, this)).A07)).A0B.getValue();
                    if (r11 != null) {
                        this.A00 = 1;
                        objA00 = r11.AmE((String) null, this);
                        if (objA00 == r2) {
                            return r2;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 40:
                1HI r12 = 1HI.A02;
                int i32 = this.A00;
                if (i32 != 0) {
                    if (i32 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                } else if (A0Q(this.A01, this, ((8C4) 19I.A0F(((C5787MvX) A0N(obj, this)).A02)).A09, 19) == r12) {
                    return r12;
                }
                throw Dhg.A0r();
            case 41:
                r2 = 1HI.A02;
                int i33 = this.A00;
                if (i33 != 0) {
                    if (i33 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                Lifecycle lifecycle2 = ((C5787MvX) A0N(obj, this)).A01.getLifecycle();
                Lifecycle.State state3 = Lifecycle.State.STARTED;
                L8I l8iA0R = A0R(this.A01, null, 40);
                this.A00 = 1;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle2, state3, l8iA0R, this);
                if (objA00 == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 42:
                r2 = 1HI.A02;
                int i34 = this.A00;
                if (i34 != 0) {
                    if (i34 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return Unit.INSTANCE;
                }
                CloseFriendsFeedGalleryCounterVisibilityState closeFriendsFeedGalleryCounterVisibilityState = (CloseFriendsFeedGalleryCounterVisibilityState) A0N(obj, this);
                this.A00 = 1;
                objA00 = closeFriendsFeedGalleryCounterVisibilityState.A00(this);
                if (objA00 == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 43:
                return A0O(obj, this);
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                return A0F(this, obj);
            case 45:
                1HI r13 = 1HI.A02;
                int i35 = this.A00;
                if (i35 == 0) {
                    04M.A01(obj);
                    this.A00 = 1;
                    if (1yl.A01(this, 2000L) == r13) {
                        return r13;
                    }
                } else {
                    if (i35 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                }
                ((X1Z) this.A01).A04.invoke();
                return Unit.INSTANCE;
            case 46:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                QuickEmojiPickerController quickEmojiPickerController = (QuickEmojiPickerController) A0N(obj, this);
                List list = QuickEmojiPickerController.A1d;
                Xgc xgc = quickEmojiPickerController.A0P;
                if (xgc == null) {
                    csz.A0x("emojiDataRepository");
                    throw 0S4.createAndThrow();
                }
                ((K1c) 19I.A0F(xgc.A01)).A01(quickEmojiPickerController.A1P);
                return Unit.INSTANCE;
            case 47:
                return A0E(this, obj);
            case 48:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                LCZ lcz = ((AiBotThreadNullStateCreator) A0N(obj, this)).A0N;
                if (lcz == null) {
                    return null;
                }
                lcz.A08 = null;
                if (lcz.A0H) {
                    LCZ.A00(lcz);
                }
                return Unit.INSTANCE;
            default:
                return A00(i6, this, obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L8I(Object obj, 5Bx r3, int i) {
        super(2, r3);
        this.$t = i;
        this.A01 = obj;
    }
}
