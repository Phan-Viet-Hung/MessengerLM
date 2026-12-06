package X;

import android.content.ActivityNotFoundException;
import android.media.MediaPlayer;
import android.text.Layout;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.models.shared.MentionData;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel;
import com.facebook.presence.status.creation.gif.impl.StatusGifSearchFragment;
import com.facebook.presence.status.creation.location.impl.StatusLocationPickerFragment;
import com.facebook.presence.status.creation.voice.StatusVoiceRecorderViewModel;
import com.facebook.presence.status.data.activity.model.StatusActivityModel;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.viewer.FriendStatusViewerDelegate;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.audio.gen.AudioModel;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi;
import com.facebook.rsys.metaaivoicestate.api.gen.PsiToolData;
import com.facebook.rsys.metaaivoicestate.api.gen.SummarizeUnreadToolData;
import com.facebook.rsys.state.gen.State;
import com.facebook.ui.media.attachments.model.MediaResource;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gif.event.GifClickEvent;
import com.facebook.xapp.messaging.feature.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NOi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6611NOi extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6611NOi(Object obj, int i) {
        super(1);
        this.$t = i;
        this.A00 = obj;
    }

    public static C4742Mau A00(Object obj, String str, int i) {
        return new C4742Mau(str, new C6611NOi(obj, i));
    }

    public static 1Rt A01(1Rt r1, Object obj, int i) {
        return 20Y.A0T(r1, new C6611NOi(obj, i));
    }

    public static Function1 A02(Object obj, C6611NOi c6611NOi) {
        csz.A0n(obj);
        return ((C3605Lvm) c6611NOi.A00).A0E;
    }

    public static C6611NOi A03(Object obj, int i) {
        return new C6611NOi(obj, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:122:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:124:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:126:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:159:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:161:0x04de  */
    /* JADX WARN: Code duplicated, block: B:165:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:166:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:169:0x0500  */
    /* JADX WARN: Code duplicated, block: B:178:0x054a  */
    /* JADX WARN: Code duplicated, block: B:17:0x002c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:180:0x0557  */
    /* JADX WARN: Code duplicated, block: B:183:0x056d  */
    /* JADX WARN: Code duplicated, block: B:184:0x0572  */
    /* JADX WARN: Code duplicated, block: B:186:0x0585  */
    /* JADX WARN: Code duplicated, block: B:189:0x0590  */
    /* JADX WARN: Code duplicated, block: B:190:0x059b  */
    /* JADX WARN: Code duplicated, block: B:253:0x0821 A[PHI: r1 r13
      0x0821: PHI (r1v176 android.view.ViewTreeObserver$OnGlobalLayoutListener) = 
      (r1v89 android.view.ViewTreeObserver$OnGlobalLayoutListener)
      (r1v178 android.view.ViewTreeObserver$OnGlobalLayoutListener)
     binds: [B:252:0x081f, B:23:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0821: PHI (r13v61 android.view.View) = (r13v26 android.view.View), (r13v62 android.view.View) binds: [B:252:0x081f, B:23:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:342:0x0a6a  */
    /* JADX WARN: Code duplicated, block: B:365:0x0aed A[PHI: r0
      0x0aed: PHI (r0v205 X.5nA) = (r0v172 X.5nA), (r0v174 X.5nA), (r0v201 X.5nA), (r0v204 X.5nA), (r0v208 X.5nA) binds: [B:364:0x0aeb, B:361:0x0ae1, B:337:0x0a3f, B:336:0x0a34, B:335:0x0a29] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:535:0x04e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:536:0x0564 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:537:? A[LOOP:3: B:167:0x04fa->B:537:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:5:0x000d A[PHI: r0
      0x000d: PHI (r0v550 kotlin.jvm.functions.Function0) = 
      (r0v64 kotlin.jvm.functions.Function0)
      (r0v67 kotlin.jvm.functions.Function0)
      (r0v70 kotlin.jvm.functions.Function0)
      (r0v73 kotlin.jvm.functions.Function0)
      (r0v76 kotlin.jvm.functions.Function0)
      (r0v78 kotlin.jvm.functions.Function0)
      (r0v81 kotlin.jvm.functions.Function0)
      (r0v83 kotlin.jvm.functions.Function0)
      (r0v85 kotlin.jvm.functions.Function0)
      (r0v213 kotlin.jvm.functions.Function0)
      (r0v227 kotlin.jvm.functions.Function0)
      (r0v231 kotlin.jvm.functions.Function0)
      (r0v258 kotlin.jvm.functions.Function0)
      (r0v261 kotlin.jvm.functions.Function0)
      (r0v267 kotlin.jvm.functions.Function0)
      (r0v277 kotlin.jvm.functions.Function0)
      (r0v313 kotlin.jvm.functions.Function0)
      (r0v316 kotlin.jvm.functions.Function0)
      (r0v322 kotlin.jvm.functions.Function0)
      (r0v325 kotlin.jvm.functions.Function0)
      (r0v327 kotlin.jvm.functions.Function0)
      (r0v396 kotlin.jvm.functions.Function0)
      (r0v433 kotlin.jvm.functions.Function0)
      (r0v436 kotlin.jvm.functions.Function0)
      (r0v438 kotlin.jvm.functions.Function0)
      (r0v445 kotlin.jvm.functions.Function0)
      (r0v448 kotlin.jvm.functions.Function0)
      (r0v451 kotlin.jvm.functions.Function0)
      (r0v454 kotlin.jvm.functions.Function0)
      (r0v461 kotlin.jvm.functions.Function0)
      (r0v479 kotlin.jvm.functions.Function0)
      (r0v483 kotlin.jvm.functions.Function0)
      (r0v500 kotlin.jvm.functions.Function0)
      (r0v511 kotlin.jvm.functions.Function0)
      (r0v552 kotlin.jvm.functions.Function0)
     binds: [B:422:0x0d5d, B:421:0x0d55, B:420:0x0d4d, B:419:0x0d45, B:418:0x0d3d, B:417:0x0d33, B:416:0x0d2b, B:415:0x0d21, B:414:0x0d17, B:330:0x0a07, B:349:0x0aaf, B:320:0x09a2, B:286:0x08f2, B:285:0x08ea, B:283:0x08ce, B:268:0x0881, B:233:0x06cd, B:232:0x06c5, B:230:0x06af, B:229:0x06a7, B:228:0x06a3, B:138:0x0416, B:94:0x0318, B:93:0x0310, B:92:0x0306, B:86:0x02e0, B:85:0x02d8, B:84:0x02d0, B:82:0x02bb, B:80:0x02a9, B:73:0x022c, B:71:0x021a, B:67:0x01a9, B:62:0x011b, B:4:0x0009] A[DONT_GENERATE, DONT_INLINE]] */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        boolean zOnTouch;
        Function0 function0;
        String strA01;
        String strA02;
        Function0 function1;
        String str;
        int i;
        int i2;
        5nA r0;
        1R7 r13;
        View.OnClickListener onClickListener;
        Function1 function1A02;
        a1A a1a;
        View view;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
        Function1 function2;
        StatusElementModel statusElementModel;
        Object obj2;
        Object obj3;
        String str2;
        List list;
        Iterator it;
        Rmz rmzA0W;
        C5332Mmc c5332Mmc;
        0I6 r2;
        0ry r1;
        0ry r3;
        5yS r4;
        long j;
        StatusElementModel.StatusGifElementModel statusGifElementModel;
        C4712MaO c4712MaO;
        C4710MaM c4710MaM;
        String str3;
        Object objA10 = obj;
        switch (this.$t) {
            case 0:
                ((C3619Lw0) this.A00).A0G.EPa();
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                view = (View) objA10;
                csz.A0n(view);
                08T.A00(view, (0Vk) null);
                onGlobalLayoutListener = (ViewTreeObserver.OnGlobalLayoutListener) this.A00;
                if (onGlobalLayoutListener != null && view.getViewTreeObserver().isAlive()) {
                    view.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                XeU xeU = (XeU) objA10;
                csz.A0n(xeU);
                XeU xeU2 = (XeU) ((C3619Lw0) this.A00).A0L.getAndSet(xeU);
                if (xeU2 != null && xeU2 != xeU) {
                    xeU2.A06(xeU);
                }
                return Unit.INSTANCE;
            case 3:
                boolean zA1V = 001.A1V(objA10);
                2Vu r5 = (2Vu) this.A00;
                if (4HX.A1X(r5) != zA1V) {
                    NOI.A00(r5, 10, zA1V);
                }
                return Unit.INSTANCE;
            case 4:
                B3W b3w = (B3W) objA10;
                csz.A0n(b3w);
                ((C3619Lw0) this.A00).A0G.FBI(b3w.A01, b3w.A00);
                return Unit.INSTANCE;
            case 5:
            case 26:
            case 30:
            case 33:
            case 45:
            case 62:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
            case 88:
            case 96:
            case 102:
            case 104:
            case 108:
            case 113:
            case 115:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 158:
            default:
                function1 = (Function0) this.A00;
                function1.invoke();
                return Unit.INSTANCE;
            case 6:
                02y r14 = (02y) objA10;
                csz.A0q(r14, 0);
                CharSequence charSequence = (CharSequence) r14.first;
                int iA0D = AbstractC1602L6v.A0D(r14);
                C5423Mpe c5423Mpe = (C5423Mpe) this.A00;
                if (c5423Mpe.A0G && charSequence != null && 1 <= iA0D && iA0D <= charSequence.length()) {
                    18k.A0n(c5423Mpe.A0C);
                    List list2 = c5423Mpe.A0E;
                    int i3 = iA0D - 1;
                    if (4aj.A01(charSequence, list2, i3, true) == null) {
                        18k.A0n(c5423Mpe.A0C);
                        MentionData mentionData = (MentionData) QJb.A10(4aj.A04(charSequence, list2, 0, iA0D));
                        int i4 = mentionData != null ? mentionData.A00 : -1;
                        while (i3 >= 0) {
                            if (charSequence.charAt(i3) != '@') {
                                i3--;
                                if (i3 == i4) {
                                }
                            } else if (i3 == 0 || 1Ss.A00(charSequence.charAt(i3 - 1))) {
                                c5423Mpe.A02 = AbstractC1603L6w.A0s(i3, iA0D);
                                C4710MaM c4710MaM2 = c5423Mpe.A01;
                                if (c4710MaM2 != null) {
                                    c4710MaM2.A01(i3, AbstractC1601L6u.A12(charSequence, i3, iA0D));
                                }
                            }
                            if (c5423Mpe.A02 != null) {
                                c5423Mpe.A02 = null;
                                c4710MaM = c5423Mpe.A01;
                                if (c4710MaM != null) {
                                    c4710MaM.A00();
                                }
                            }
                        }
                        if (c5423Mpe.A02 != null) {
                            c5423Mpe.A02 = null;
                            c4710MaM = c5423Mpe.A01;
                            if (c4710MaM != null) {
                                c4710MaM.A00();
                            }
                        }
                    } else if (c5423Mpe.A02 != null) {
                        c5423Mpe.A02 = null;
                        c4710MaM = c5423Mpe.A01;
                        if (c4710MaM != null) {
                            c4710MaM.A00();
                        }
                    }
                } else if (c5423Mpe.A02 != null) {
                    c5423Mpe.A02 = null;
                    c4710MaM = c5423Mpe.A01;
                    if (c4710MaM != null) {
                        c4710MaM.A00();
                    }
                }
                return Unit.INSTANCE;
            case 7:
                function1 = ((C2680Lgq) this.A00).A01;
                function1.invoke();
                return Unit.INSTANCE;
            case 8:
                65P r15 = (65P) objA10;
                csz.A0n(r15);
                TeR teRA04 = Tmc.A04(r15.BMg());
                MigColorScheme migColorScheme = ((C2680Lgq) this.A00).A00;
                1cf r6 = new 1cf();
                r6.A01 = 2132542476;
                r6.A00 = 2132542477;
                Object objFZH = migColorScheme.FZH(r6.A00());
                csz.A0a(objFZH);
                teRA04.A23(001.A00(objFZH));
                teRA04.A0f(36.0f);
                teRA04.A0S(36.0f);
                teRA04.A24(new C2348LaX(5));
                teRA04.A1q("EMOJI_MOOD_NOTE_BUTTON_TEST_KEY");
                teRA04.A0B();
                Tmc tmc = teRA04.A00;
                csz.A0a(tmc);
                return tmc;
            case 9:
                C3045Lmj c3045Lmj = (C3045Lmj) this.A00;
                long jA08 = AbstractC1603L6w.A08(c3045Lmj.A03.A06);
                boolean z = c3045Lmj.A06;
                4ax r9 = c3045Lmj.A04;
                long j2 = c3045Lmj.A03.A03;
                if (z) {
                    r9.A0M(2bM.A0A, 2bQ.A0k, j2, jA08);
                    C4673MYv c4673MYv = c3045Lmj.A05.A00;
                    AbstractC4495MRv.A00(c4673MYv.A00, c4673MYv.A02, c4673MYv.A03, c4673MYv.A06, C6559NMh.A02(c4673MYv, 32), c4673MYv.A07.A03);
                } else {
                    4ax.A03(2lG.A1o, 8eU.A0q, 2bL.A0O, 2bM.A0A, (UAF) null, 4bA.A03, 2bQ.A07, r9, 001.A0M(), (Integer) null, (Integer) null, Long.valueOf(j2), Long.valueOf(jA08), jA08, 0L, false);
                    C5821Mw5 c5821Mw5 = c3045Lmj.A05;
                    User user = c3045Lmj.A03.A06;
                    csz.A0q(user, 0);
                    C4673MYv c4673MYv2 = c5821Mw5.A00;
                    C4673MYv.A00(null, c4673MYv2);
                    ((Uis) 190.A03(180827)).A00(c4673MYv2.A00, c4673MYv2.A03, (ThreadKey) null, user, "PromptResponseCreationFragment", (Function0) null, (Function0) null);
                }
                return Unit.INSTANCE;
            case 10:
                csz.A0n(objA10);
                return Unit.INSTANCE;
            case 11:
                M0E m0e = (M0E) this.A00;
                int i5 = 4zs.A00;
                function1 = m0e.A01;
                function1.invoke();
                return Unit.INSTANCE;
            case 12:
                1RE r7 = AbstractC1601L6u.A0j(objA10);
                NPT.A02(r7, new Object[]{Unit.INSTANCE}, 19);
                C3658Lwe c3658Lwe = (C3658Lwe) this.A00;
                L7H.A03(r7, c3658Lwe, new Object[]{c3658Lwe.A01}, 40);
                L7H.A03(r7, c3658Lwe, new Object[]{c3658Lwe.A03}, 41);
                L7H.A03(r7, c3658Lwe, ANR.A1b(c3658Lwe.A04), 42);
                L7H.A03(r7, c3658Lwe, new Object[]{c3658Lwe.A02}, 43);
                return Unit.INSTANCE;
            case 13:
                1RE r16 = (1RE) objA10;
                csz.A0n(r16);
                9Aq.A01((9Ar) this.A00, r16, L82.A01(11));
                return Unit.INSTANCE;
            case 14:
                MWZ mwz = (MWZ) objA10;
                csz.A0n(mwz);
                18l.A1V(mwz.A00, ((C3617Lvy) this.A00).A0B);
                return Unit.INSTANCE;
            case 15:
                function1 = ((C3617Lvy) this.A00).A08;
                function1.invoke();
                return Unit.INSTANCE;
            case 16:
                csz.A0n(objA10);
                Fv3.A1Y(this.A00, objA10);
                return Unit.INSTANCE;
            case 17:
                function1 = ((C3530LuZ) this.A00).A01;
                function1.invoke();
                return Unit.INSTANCE;
            case 18:
                ((C5292Mlm) this.A00).A06();
                return Unit.INSTANCE;
            case 19:
                csz.A0q(objA10, 0);
                C2863Ljn c2863Ljn = (C2863Ljn) this.A00;
                20X r8 = 1Rt.A02;
                ArrayList arrayListA0z = 001.A0z();
                1Jx r10 = c2863Ljn.A01;
                if (r10 != null) {
                    arrayListA0z.add(r10);
                }
                MLA mla = c2863Ljn.A02;
                if (mla != null) {
                    arrayListA0z.add(Fv8.A0a(4HX.A0L(r8, mla.A00), false));
                    1Jx r11 = mla.A01;
                    if (r11 != null) {
                        arrayListA0z.add(r11);
                    }
                }
                return Fv5.A0d(r8, arrayListA0z, false);
            case 20:
                1Rz r17 = (1Rz) objA10;
                csz.A0q(r17, 0);
                2JR r12 = 2JR.A03;
                2JS r18 = 2JS.A04;
                20X r19 = 1Rt.A02;
                C3488Lts c3488Lts = (C3488Lts) this.A00;
                C2484Lcs c2484Lcs = c3488Lts.A07;
                1Rt r20 = 2H1.A0C(2H1.A0D(r19, c2484Lcs.A04), c2484Lcs.A03);
                C2484Lcs c2484Lcs2 = c3488Lts.A07;
                Float f = c2484Lcs2.A06;
                1Rt r21 = 2H1.A0A(f != null ? 2H1.A05(r20, f.floatValue()) : 2H1.A0B(r20, c2484Lcs2.A02), c3488Lts.A07.A01);
                C2484Lcs c2484Lcs3 = c3488Lts.A07;
                1Rt r22 = 2H1.A0d(r21, 1S9.A06(c2484Lcs3.A00), 1S9.A06(c2484Lcs3.A05));
                1Rz r23 = Fv3.A0a();
                r17.A00(new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, r18, r12, (5tT) null, (String) null, Fv3.A10((1Jx) c3488Lts.A0E.invoke(r23), r23), false));
                return Unit.INSTANCE;
            case 21:
            case 22:
                function1 = ((C3488Lts) this.A00).A0D;
                function1.invoke();
                return Unit.INSTANCE;
            case 23:
                C3607Lvo c3607Lvo = (C3607Lvo) this.A00;
                function2 = c3607Lvo.A0M;
                statusElementModel = c3607Lvo.A0D;
                function2.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 24:
                C3604Lvl c3604Lvl = (C3604Lvl) this.A00;
                2Qp r24 = C3604Lvl.A0L;
                function1 = c3604Lvl.A0C;
                function1.invoke();
                return Unit.INSTANCE;
            case 25:
                ((C5326MmW) this.A00).A0B(0Rv.A01);
                return Unit.INSTANCE;
            case 27:
                function1 = ((C2681Lgr) this.A00).A01;
                function1.invoke();
                return Unit.INSTANCE;
            case 28:
                function1 = ((C2681Lgr) this.A00).A00;
                function1.invoke();
                return Unit.INSTANCE;
            case 29:
                function1 = ((C3296Lqm) this.A00).A02;
                function1.invoke();
                return Unit.INSTANCE;
            case 31:
                MMI mmi = (MMI) this.A00;
                Object value = mmi.A0D.getValue();
                EnumC4096MBq enumC4096MBq = EnumC4096MBq.STOPPED;
                if (value != enumC4096MBq) {
                    Dhh.A1I(mmi.A0C, enumC4096MBq);
                    String str4 = mmi.A09;
                    if (str4 != null) {
                        NotesMusicGrootComponent.Companion.A00(mmi.A06, str4);
                    }
                }
                return Unit.INSTANCE;
            case 32:
                function0 = (Function0) this.A00;
                function0.invoke();
                zOnTouch = true;
                return Boolean.valueOf(zOnTouch);
            case 34:
                C3601Lvi c3601Lvi = (C3601Lvi) this.A00;
                1Rt r25 = C3601Lvi.A0C;
                function1 = c3601Lvi.A00;
                function1.invoke();
                return Unit.INSTANCE;
            case 35:
                C3601Lvi c3601Lvi2 = (C3601Lvi) this.A00;
                1Rt r26 = C3601Lvi.A0C;
                function0 = c3601Lvi2.A01;
                function0.invoke();
                zOnTouch = true;
                return Boolean.valueOf(zOnTouch);
            case 36:
                function1 = ((C3421Lsn) this.A00).A04;
                function1.invoke();
                return Unit.INSTANCE;
            case 37:
                function1 = ((C3421Lsn) this.A00).A05;
                function1.invoke();
                return Unit.INSTANCE;
            case 38:
                MDJ mdj = (MDJ) objA10;
                csz.A0n(mdj);
                C5215Mjr c5215Mjr = (C5215Mjr) 195.A02(131418);
                int i6 = ((C3421Lsn) this.A00).A00;
                if (i6 != 0 && i6 == c5215Mjr.A00 && !c5215Mjr.A02) {
                    c5215Mjr.A02 = true;
                    C5215Mjr.A00(c5215Mjr, "full_cache_at_open", mdj.annotationValue);
                }
                return Unit.INSTANCE;
            case 39:
                StatusElementModel.StatusPhotoElementModel statusPhotoElementModel = (StatusElementModel.StatusPhotoElementModel) objA10;
                csz.A0n(statusPhotoElementModel);
                C1787LFe c1787LFe = (C1787LFe) this.A00;
                c1787LFe.A00 = statusPhotoElementModel;
                c1787LFe.A01 = statusPhotoElementModel.A05;
                c1787LFe.A02 = null;
                C1787LFe.A02(c1787LFe);
                return Unit.INSTANCE;
            case 40:
                csz.A0n(objA10);
                ((C3278LqU) this.A00).A00.invoke(objA10);
                return Unit.INSTANCE;
            case 41:
                02y r110 = (02y) objA10;
                csz.A0q(r110, 0);
                CharSequence charSequence2 = (CharSequence) r110.first;
                int iA0D2 = AbstractC1602L6v.A0D(r110);
                C5421Mpc c5421Mpc = (C5421Mpc) this.A00;
                if (c5421Mpc.A0F && charSequence2 != null && charSequence2.length() != 0 && iA0D2 != 0 && iA0D2 <= charSequence2.length()) {
                    19I.A0F(c5421Mpc.A0A);
                    List list3 = c5421Mpc.A0C;
                    int i7 = iA0D2 - 1;
                    if (4aj.A01(charSequence2, list3, i7, true) == null) {
                        19I.A0F(c5421Mpc.A0A);
                        MentionData mentionData2 = (MentionData) QJb.A10(4aj.A04(charSequence2, list3, 0, iA0D2));
                        int i8 = mentionData2 != null ? mentionData2.A00 : -1;
                        while (i7 >= 0) {
                            if (charSequence2.charAt(i7) != '@') {
                                i7--;
                                if (i7 == i8) {
                                }
                            } else if (i7 == 0 || 1Ss.A00(charSequence2.charAt(i7 - 1))) {
                                c5421Mpc.A02 = AbstractC1603L6w.A0s(i7, iA0D2);
                                C4712MaO c4712MaO2 = c5421Mpc.A01;
                                if (c4712MaO2 != null) {
                                    c4712MaO2.A01(i7, AbstractC1601L6u.A12(charSequence2, i7, iA0D2));
                                }
                            }
                            if (c5421Mpc.A02 != null) {
                                c5421Mpc.A02 = null;
                                c4712MaO = c5421Mpc.A01;
                                if (c4712MaO != null) {
                                    c4712MaO.A00();
                                }
                            }
                        }
                        if (c5421Mpc.A02 != null) {
                            c5421Mpc.A02 = null;
                            c4712MaO = c5421Mpc.A01;
                            if (c4712MaO != null) {
                                c4712MaO.A00();
                            }
                        }
                    } else if (c5421Mpc.A02 != null) {
                        c5421Mpc.A02 = null;
                        c4712MaO = c5421Mpc.A01;
                        if (c4712MaO != null) {
                            c4712MaO.A00();
                        }
                    }
                } else if (c5421Mpc.A02 != null) {
                    c5421Mpc.A02 = null;
                    c4712MaO = c5421Mpc.A01;
                    if (c4712MaO != null) {
                        c4712MaO.A00();
                    }
                }
                return Unit.INSTANCE;
            case 42:
                C3336LrQ c3336LrQ = (C3336LrQ) this.A00;
                function2 = c3336LrQ.A01;
                statusElementModel = c3336LrQ.A00;
                function2.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 43:
                C5042Mft c5042Mft = (C5042Mft) this.A00;
                C5042Mft.A00(c5042Mft);
                c5042Mft.A00 = c5042Mft.A02;
                if (obj != null) {
                    C5042Mft.A01(c5042Mft);
                }
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                function1 = ((C2776LiO) this.A00).A00.A07;
                function1.invoke();
                return Unit.INSTANCE;
            case 46:
                QmS qmS = (QmS) objA10;
                csz.A0n(qmS);
                C1791LFi c1791LFi = (C1791LFi) this.A00;
                C1791LFi.A0T(c1791LFi);
                C1791LFi.A0S(c1791LFi);
                ((RYc) 19I.A0F(c1791LFi.A0g)).A00(c1791LFi.getParentFragmentManager(), qmS);
                return Unit.INSTANCE;
            case 47:
                StatusActivityModel statusActivityModel = (StatusActivityModel) objA10;
                csz.A0n(statusActivityModel);
                C1791LFi c1791LFi2 = (C1791LFi) this.A00;
                M0a m0a = new M0a();
                m0a.A00 = statusActivityModel;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                C1791LFi.A0X(c1791LFi2, m0a);
                return Unit.INSTANCE;
            case 48:
                Yoq yoq = C1791LFi.A06((C1791LFi) this.A00).A0s;
                if (obj == null) {
                    objA10 = QJa.A00;
                }
                yoq.Fpa(objA10);
                return Unit.INSTANCE;
            case 49:
                StatusElementModel.StatusPhotoElementModel statusPhotoElementModel2 = (StatusElementModel.StatusPhotoElementModel) objA10;
                csz.A0n(statusPhotoElementModel2);
                C1791LFi c1791LFi3 = (C1791LFi) this.A00;
                CallerContext callerContext = C1791LFi.A0x;
                C5332Mmc c5332MmcA0f = AbstractC1601L6u.A0f(c1791LFi3);
                EnumC4243MHs enumC4243MHs = EnumC4243MHs.A0W;
                String str5 = c5332MmcA0f.A02;
                if (str5 != null) {
                    0K2 r27 = C5332Mmc.A01(c5332MmcA0f);
                    if (r27.isSampled()) {
                        AbstractC1602L6v.A1F(enumC4243MHs, r27, str5);
                        r27.EAs();
                    }
                }
                StatusComposerViewModel statusComposerViewModelA06 = C1791LFi.A06(c1791LFi3);
                1G9.A07(new NI8(statusPhotoElementModel2, statusComposerViewModelA06, null, 3), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                return Unit.INSTANCE;
            case 50:
                StatusElementModel.StatusGifElementModel statusGifElementModel2 = (StatusElementModel.StatusGifElementModel) objA10;
                csz.A0n(statusGifElementModel2);
                C1791LFi c1791LFi4 = (C1791LFi) this.A00;
                CallerContext callerContext2 = C1791LFi.A0x;
                C5332Mmc.A07(EnumC4243MHs.A0V, AbstractC1601L6u.A0f(c1791LFi4));
                StatusComposerViewModel statusComposerViewModelA07 = C1791LFi.A06(c1791LFi4);
                StatusElementModel.StatusGifElementModel statusGifElementModel3 = statusComposerViewModelA07.A07;
                if (!(statusGifElementModel3 instanceof StatusElementModel.StatusGifElementModel) || (statusGifElementModel = statusGifElementModel3) == null) {
                    statusComposerViewModelA07.A0c(statusGifElementModel2);
                    str2 = statusGifElementModel2.A03;
                    list = statusComposerViewModelA07.A0G;
                    if ((list instanceof Collection) || !list.isEmpty()) {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModelA07.A0e);
                                c5332Mmc = statusComposerViewModelA07.A05;
                                if (c5332Mmc == null) {
                                    csz.A0x("statusCreationLogger");
                                } else {
                                    r2 = rmzA0W.A01("status_gif_dropped", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                                    if (r2 != null) {
                                        r2.ABQ("element_types", StatusComposerViewModel.A0R(statusComposerViewModelA07));
                                        r2.report();
                                    }
                                }
                            } else if (csz.areEqual(AbstractC1600L6t.A0X(it).A01(), str2)) {
                            }
                            19I.A0F(statusComposerViewModelA07.A0m);
                            if (statusComposerViewModelA07.A00 == null) {
                                r1 = (0ry) 19I.A0F(statusComposerViewModelA07.A0g);
                                csz.A0o(r1);
                                r3 = 0ry.A05;
                                r4 = 1B2.A06();
                                if (r1 == r3) {
                                    j = 72342728331964533L;
                                } else {
                                    j = 72342522176351642L;
                                }
                                if (18k.A1Y(r4, j)) {
                                    NIB.A03(statusGifElementModel2, statusComposerViewModelA07, ViewModelKt.getViewModelScope(statusComposerViewModelA07), 74);
                                }
                                return Unit.INSTANCE;
                            }
                            18k.A1I();
                        }
                    } else {
                        rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModelA07.A0e);
                        c5332Mmc = statusComposerViewModelA07.A05;
                        if (c5332Mmc == null) {
                            csz.A0x("statusCreationLogger");
                        } else {
                            r2 = rmzA0W.A01("status_gif_dropped", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                            if (r2 != null) {
                                r2.ABQ("element_types", StatusComposerViewModel.A0R(statusComposerViewModelA07));
                                r2.report();
                            }
                            19I.A0F(statusComposerViewModelA07.A0m);
                            if (statusComposerViewModelA07.A00 == null) {
                                r1 = (0ry) 19I.A0F(statusComposerViewModelA07.A0g);
                                csz.A0o(r1);
                                r3 = 0ry.A05;
                                r4 = 1B2.A06();
                                if (r1 == r3) {
                                    j = 72342728331964533L;
                                } else {
                                    j = 72342522176351642L;
                                }
                                if (18k.A1Y(r4, j)) {
                                    NIB.A03(statusGifElementModel2, statusComposerViewModelA07, ViewModelKt.getViewModelScope(statusComposerViewModelA07), 74);
                                }
                                return Unit.INSTANCE;
                            }
                            18k.A1I();
                        }
                    }
                } else {
                    List list4 = statusComposerViewModelA07.A0G;
                    if ((list4 instanceof Collection) && list4.isEmpty()) {
                        statusComposerViewModelA07.A0c(statusGifElementModel2);
                        str2 = statusGifElementModel2.A03;
                        list = statusComposerViewModelA07.A0G;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModelA07.A0e);
                                    c5332Mmc = statusComposerViewModelA07.A05;
                                    if (c5332Mmc == null) {
                                        csz.A0x("statusCreationLogger");
                                    } else {
                                        r2 = rmzA0W.A01("status_gif_dropped", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                                        if (r2 != null) {
                                            r2.ABQ("element_types", StatusComposerViewModel.A0R(statusComposerViewModelA07));
                                            r2.report();
                                        }
                                    }
                                } else if (csz.areEqual(AbstractC1600L6t.A0X(it).A01(), str2)) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModelA07.A0e);
                                    c5332Mmc = statusComposerViewModelA07.A05;
                                    if (c5332Mmc == null) {
                                        csz.A0x("statusCreationLogger");
                                    } else {
                                        r2 = rmzA0W.A01("status_gif_dropped", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                                        if (r2 != null) {
                                            r2.ABQ("element_types", StatusComposerViewModel.A0R(statusComposerViewModelA07));
                                            r2.report();
                                        }
                                    }
                                } else if (csz.areEqual(AbstractC1600L6t.A0X(it).A01(), str2)) {
                                }
                            }
                        }
                        19I.A0F(statusComposerViewModelA07.A0m);
                        if (statusComposerViewModelA07.A00 == null) {
                            r1 = (0ry) 19I.A0F(statusComposerViewModelA07.A0g);
                            csz.A0o(r1);
                            r3 = 0ry.A05;
                            r4 = 1B2.A06();
                            if (r1 == r3) {
                                j = 72342728331964533L;
                            } else {
                                j = 72342522176351642L;
                            }
                            if (18k.A1Y(r4, j)) {
                                NIB.A03(statusGifElementModel2, statusComposerViewModelA07, ViewModelKt.getViewModelScope(statusComposerViewModelA07), 74);
                            }
                            return Unit.INSTANCE;
                        }
                        18k.A1I();
                    } else {
                        Iterator it2 = list4.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                String strA03 = AbstractC1600L6t.A0X(it2).A01();
                                String str6 = statusGifElementModel.A03;
                                if (csz.areEqual(strA03, str6)) {
                                    String str7 = statusGifElementModel2.A04;
                                    String str8 = statusGifElementModel2.A05;
                                    Integer num = statusGifElementModel2.A02;
                                    Integer num2 = statusGifElementModel2.A01;
                                    Integer num3 = statusGifElementModel2.A00;
                                    4HX.A1Q(str7, str8, str6);
                                    statusGifElementModel2 = new StatusElementModel.StatusGifElementModel(num, num2, num3, str7, str8, str6);
                                    statusComposerViewModelA07.A0e(statusGifElementModel, statusGifElementModel2);
                                    statusComposerViewModelA07.A0d(null);
                                }
                            } else {
                                statusComposerViewModelA07.A0c(statusGifElementModel2);
                                str2 = statusGifElementModel2.A03;
                                list = statusComposerViewModelA07.A0G;
                                if (list instanceof Collection) {
                                    it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModelA07.A0e);
                                            c5332Mmc = statusComposerViewModelA07.A05;
                                            if (c5332Mmc == null) {
                                                csz.A0x("statusCreationLogger");
                                            } else {
                                                r2 = rmzA0W.A01("status_gif_dropped", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                                                if (r2 != null) {
                                                    r2.ABQ("element_types", StatusComposerViewModel.A0R(statusComposerViewModelA07));
                                                    r2.report();
                                                }
                                            }
                                        } else if (csz.areEqual(AbstractC1600L6t.A0X(it).A01(), str2)) {
                                        }
                                    }
                                } else {
                                    it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            rmzA0W = AbstractC1602L6v.A0W(statusComposerViewModelA07.A0e);
                                            c5332Mmc = statusComposerViewModelA07.A05;
                                            if (c5332Mmc == null) {
                                                csz.A0x("statusCreationLogger");
                                            } else {
                                                r2 = rmzA0W.A01("status_gif_dropped", "StatusComposerViewModel", c5332Mmc.A02, (String) null);
                                                if (r2 != null) {
                                                    r2.ABQ("element_types", StatusComposerViewModel.A0R(statusComposerViewModelA07));
                                                    r2.report();
                                                }
                                            }
                                        } else if (csz.areEqual(AbstractC1600L6t.A0X(it).A01(), str2)) {
                                        }
                                    }
                                }
                            }
                            19I.A0F(statusComposerViewModelA07.A0m);
                            if (statusComposerViewModelA07.A00 == null) {
                                r1 = (0ry) 19I.A0F(statusComposerViewModelA07.A0g);
                                csz.A0o(r1);
                                r3 = 0ry.A05;
                                r4 = 1B2.A06();
                                if (r1 == r3) {
                                    j = 72342728331964533L;
                                } else {
                                    j = 72342522176351642L;
                                }
                                if (18k.A1Y(r4, j)) {
                                    NIB.A03(statusGifElementModel2, statusComposerViewModelA07, ViewModelKt.getViewModelScope(statusComposerViewModelA07), 74);
                                }
                                return Unit.INSTANCE;
                            }
                            18k.A1I();
                        }
                    }
                }
                throw 0S4.createAndThrow();
            case 51:
                StatusElementModel.StatusPhotoElementModel statusPhotoElementModel3 = (StatusElementModel.StatusPhotoElementModel) objA10;
                csz.A0n(statusPhotoElementModel3);
                C1791LFi c1791LFi5 = (C1791LFi) this.A00;
                CallerContext callerContext3 = C1791LFi.A0x;
                C5332Mmc c5332MmcA0f2 = AbstractC1601L6u.A0f(c1791LFi5);
                EnumC4243MHs enumC4243MHs2 = EnumC4243MHs.A0W;
                String str9 = c5332MmcA0f2.A02;
                if (str9 != null) {
                    0K2 r28 = C5332Mmc.A01(c5332MmcA0f2);
                    if (r28.isSampled()) {
                        AbstractC1602L6v.A1F(enumC4243MHs2, r28, str9);
                        r28.EAs();
                    }
                }
                StatusComposerViewModel statusComposerViewModelA08 = C1791LFi.A06(c1791LFi5);
                1G9.A07(new NI8(statusPhotoElementModel3, statusComposerViewModelA08, null, 3), ViewModelKt.getViewModelScope(statusComposerViewModelA08));
                return Unit.INSTANCE;
            case 52:
                StatusElementModel statusElementModel2 = (StatusElementModel.StatusLocationElementModel) objA10;
                csz.A0n(statusElementModel2);
                C1791LFi c1791LFi6 = (C1791LFi) this.A00;
                CallerContext callerContext4 = C1791LFi.A0x;
                C5332Mmc c5332MmcA0f3 = AbstractC1601L6u.A0f(c1791LFi6);
                String str10 = ((StatusElementModel.StatusLocationElementModel) statusElementModel2).A03;
                csz.A0n(str10);
                EnumC4243MHs enumC4243MHs3 = EnumC4243MHs.A01;
                C1784LEw c1784LEw = new C1784LEw();
                c1784LEw.A07(fv3.A00(26), str10);
                String str11 = c5332MmcA0f3.A02;
                if (str11 != null) {
                    0K2 r29 = C5332Mmc.A01(c5332MmcA0f3);
                    if (r29.isSampled()) {
                        AbstractC1602L6v.A1F(enumC4243MHs3, r29, str11);
                        r29.A9z(c1784LEw, "status_interaction_context");
                        r29.EAs();
                    }
                }
                StatusComposerViewModel statusComposerViewModelA09 = C1791LFi.A06(c1791LFi6);
                StatusElementModel statusElementModel3 = statusComposerViewModelA09.A07;
                if (statusElementModel3 instanceof StatusElementModel.StatusLocationElementModel) {
                    statusComposerViewModelA09.A0e(statusElementModel3, statusElementModel2);
                    statusComposerViewModelA09.A0d(null);
                } else {
                    statusComposerViewModelA09.A0c(statusElementModel2);
                }
                return Unit.INSTANCE;
            case 53:
                InterfaceC6670NQp interfaceC6670NQp = (InterfaceC6670NQp) objA10;
                csz.A0q(interfaceC6670NQp, 0);
                C1791LFi c1791LFi7 = (C1791LFi) this.A00;
                if (c1791LFi7.isAdded() && ((Fragment) c1791LFi7).mView != null) {
                    C4692MZz c4692MZz = C1791LFi.A06(c1791LFi7).A0o;
                    if (interfaceC6670NQp instanceof C2544LeS) {
                        c4692MZz.A00++;
                        int i9 = ((C2544LeS) interfaceC6670NQp).A00;
                        boolean z2 = i9 > 0;
                        Yoq yoq2 = c4692MZz.A03;
                        C2523Ldq c2523Ldq = (C2523Ldq) yoq2.getValue();
                        if (z2) {
                            C2545LeT c2545LeT = new C2545LeT();
                            c2545LeT.A00 = i9;
                            if (i9 <= 0) {
                                throw 001.A0N();
                            }
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            obj3 = c2545LeT;
                        } else {
                            obj3 = C5839MwN.A00;
                        }
                        C2523Ldq.A02(c2523Ldq, (InterfaceC6671NQq) obj3, yoq2, 1015);
                        if (z2) {
                            C1791LFi.A0I(NotesAudienceControlType.CUSTOM, c1791LFi7);
                        }
                    }
                }
                C1791LFi.A06(c1791LFi7).A0W();
                return Unit.INSTANCE;
            case 54:
                MIQ miq = (MIQ) objA10;
                csz.A0n(miq);
                C1791LFi.A0X((C1791LFi) this.A00, miq);
                return Unit.INSTANCE;
            case 55:
                StatusElementModel statusElementModel4 = (StatusElementModel) objA10;
                csz.A0n(statusElementModel4);
                strA01 = statusElementModel4.A01();
                strA02 = ((StatusElementModel) this.A00).A01();
                zOnTouch = csz.areEqual(strA01, strA02);
                return Boolean.valueOf(zOnTouch);
            case 56:
                StatusElementModel.StatusActivityElementModel statusActivityElementModel = (StatusElementModel) objA10;
                csz.A0n(statusActivityElementModel);
                if (statusActivityElementModel instanceof StatusElementModel.StatusActivityElementModel) {
                    StatusElementModel.StatusActivityElementModel statusActivityElementModel2 = statusActivityElementModel;
                    if (StatusComposerViewModel.A0P(statusActivityElementModel2, statusActivityElementModel2.A04, statusActivityElementModel2.A07) || statusActivityElementModel2.A00 != null) {
                        String str12 = statusActivityElementModel2.A06;
                        StatusElementModel statusElementModel5 = ((StatusComposerViewModel) this.A00).A07;
                        if (!csz.areEqual(str12, statusElementModel5 != null ? statusElementModel5.A01() : null)) {
                            zOnTouch = true;
                        }
                        return Boolean.valueOf(zOnTouch);
                    }
                }
                zOnTouch = false;
                return Boolean.valueOf(zOnTouch);
            case 57:
                StatusElementModel.StatusEmojiElementModel statusEmojiElementModel = (StatusElementModel.StatusEmojiElementModel) objA10;
                csz.A0n(statusEmojiElementModel);
                strA01 = statusEmojiElementModel.A00;
                strA02 = ((StatusElementModel.StatusEmojiElementModel) this.A00).A00;
                zOnTouch = csz.areEqual(strA01, strA02);
                return Boolean.valueOf(zOnTouch);
            case 58:
                C2778LiQ c2778LiQ = (C2778LiQ) this.A00;
                if (c2778LiQ.A02) {
                    function1 = c2778LiQ.A00;
                    function1.invoke();
                }
                return Unit.INSTANCE;
            case 59:
                function0 = ((C2778LiQ) this.A00).A01;
                function0.invoke();
                zOnTouch = true;
                return Boolean.valueOf(zOnTouch);
            case 60:
                function1 = ((C3416Lsi) this.A00).A05;
                function1.invoke();
                return Unit.INSTANCE;
            case 61:
                function1 = ((C2682Lgs) this.A00).A01;
                function1.invoke();
                return Unit.INSTANCE;
            case 63:
                csz.A0n(objA10);
                ((C2943Ll5) this.A00).A04.invoke(objA10);
                return Unit.INSTANCE;
            case 69:
                function1 = ((C2779LiR) this.A00).A01;
                function1.invoke();
                return Unit.INSTANCE;
            case 70:
                function1 = ((C2945Ll7) this.A00).A02;
                function1.invoke();
                return Unit.INSTANCE;
            case 71:
                StatusActivityModel statusActivityModel2 = (StatusActivityModel) objA10;
                function1A02 = A02(statusActivityModel2, this);
                M0a m0a2 = new M0a();
                m0a2.A00 = statusActivityModel2;
                obj2 = m0a2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1A02.invoke(obj2);
                return Unit.INSTANCE;
            case 72:
                StatusElementModel statusElementModel6 = (StatusElementModel) objA10;
                function1A02 = A02(statusElementModel6, this);
                C3846M0e c3846M0e = new C3846M0e();
                c3846M0e.A00 = statusElementModel6;
                obj2 = c3846M0e;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1A02.invoke(obj2);
                return Unit.INSTANCE;
            case 73:
                StatusElementModel statusElementModel7 = (StatusElementModel) objA10;
                function1A02 = A02(statusElementModel7, this);
                C3850M0i c3850M0i = new C3850M0i();
                c3850M0i.A00 = statusElementModel7;
                obj2 = c3850M0i;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1A02.invoke(obj2);
                return Unit.INSTANCE;
            case 74:
                StatusElementModel statusElementModel8 = (StatusElementModel) objA10;
                function1A02 = A02(statusElementModel8, this);
                M0Z m0z = new M0Z();
                m0z.A00 = statusElementModel8;
                obj2 = m0z;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1A02.invoke(obj2);
                return Unit.INSTANCE;
            case 75:
                StatusElementModel statusElementModel9 = (StatusElementModel) objA10;
                function1A02 = A02(statusElementModel9, this);
                C3847M0f c3847M0f = new C3847M0f();
                c3847M0f.A00 = statusElementModel9;
                obj2 = c3847M0f;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1A02.invoke(obj2);
                return Unit.INSTANCE;
            case 76:
                function2 = ((C3605Lvm) this.A00).A0E;
                statusElementModel = M1E.A00;
                function2.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 77:
                StatusActivityModel statusActivityModel3 = (StatusActivityModel) objA10;
                function1A02 = A02(statusActivityModel3, this);
                M0a m0a3 = new M0a();
                m0a3.A00 = statusActivityModel3;
                obj2 = m0a3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1A02.invoke(obj2);
                return Unit.INSTANCE;
            case 78:
                function2 = ((C3605Lvm) this.A00).A0E;
                statusElementModel = M10.A00;
                function2.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 79:
                int iA00 = 001.A00(objA10);
                function1A02 = ((C3605Lvm) this.A00).A0E;
                M0d m0d = new M0d();
                m0d.A00 = iA00;
                obj2 = m0d;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1A02.invoke(obj2);
                return Unit.INSTANCE;
            case 80:
                int iA01 = 001.A00(objA10);
                function1A02 = ((C3605Lvm) this.A00).A0E;
                M0c m0c = new M0c();
                m0c.A00 = iA01;
                obj2 = m0c;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1A02.invoke(obj2);
                return Unit.INSTANCE;
            case 81:
                String str13 = (String) objA10;
                function1A02 = A02(str13, this);
                C3848M0g c3848M0g = new C3848M0g();
                c3848M0g.A00 = str13;
                obj2 = c3848M0g;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1A02.invoke(obj2);
                return Unit.INSTANCE;
            case 82:
                NOI.A00((2Vu) this.A00, 11, 001.A1V(objA10));
                return Unit.INSTANCE;
            case 83:
                String str14 = (String) objA10;
                function1A02 = A02(str14, this);
                C3849M0h c3849M0h = new C3849M0h();
                c3849M0h.A00 = str14;
                obj2 = c3849M0h;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1A02.invoke(obj2);
                return Unit.INSTANCE;
            case 84:
                User user2 = (User) objA10;
                csz.A0n(user2);
                C3605Lvm c3605Lvm = (C3605Lvm) this.A00;
                4aA r30 = c3605Lvm.A03;
                long jA07 = 7Bs.A07(user2);
                C2524Lds c2524Lds = c3605Lvm.A04;
                4aA.A03((MHC) null, (MHY) null, (2lG) null, c2524Lds.A00, c2524Lds.A01, 2bM.A0s, 2bQ.A16, r30, Long.valueOf(jA07), (Long) null, (Long) null);
                return Unit.INSTANCE;
            case 85:
                User user3 = (User) objA10;
                csz.A0n(user3);
                C3605Lvm c3605Lvm2 = (C3605Lvm) this.A00;
                Function1 function3 = c3605Lvm2.A0E;
                String str15 = user3.A18;
                csz.A0a(str15);
                String strA0b = 0SF.A0b("@", HqA.A0v(user3));
                C3856M0o c3856M0o = new C3856M0o();
                c3856M0o.A01 = str15;
                c3856M0o.A00 = strA0b;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function3.invoke(c3856M0o);
                4aA r31 = c3605Lvm2.A03;
                long j3 = Long.parseLong(str15);
                C2524Lds c2524Lds2 = c3605Lvm2.A04;
                4aA.A04((2lG) null, c2524Lds2.A00, c2524Lds2.A01, 2bM.A0s, 2bQ.A16, r31, Long.valueOf(j3), (Long) null);
                return Unit.INSTANCE;
            case 86:
                function2 = ((C3605Lvm) this.A00).A0E;
                statusElementModel = C3861M0t.A00;
                function2.invoke(statusElementModel);
                return Unit.INSTANCE;
            case 87:
                view = (View) objA10;
                csz.A0n(view);
                08T.A00(view, (0Vk) null);
                onGlobalLayoutListener = (ViewTreeObserver.OnGlobalLayoutListener) ((1G5) this.A00).element;
                if (onGlobalLayoutListener != null) {
                    view.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
                }
                return Unit.INSTANCE;
            case 89:
                GifClickEvent gifClickEvent = (ComposerEvent) objA10;
                csz.A0n(gifClickEvent);
                if (gifClickEvent instanceof GifClickEvent) {
                    MessengerExternalMediaResource messengerExternalMediaResource = gifClickEvent.A02;
                    ImmutableList immutableList = messengerExternalMediaResource.A04;
                    csz.A0a(immutableList);
                    MediaResource mediaResource = (MediaResource) QJb.A0y(immutableList);
                    if (mediaResource != null) {
                        StatusGifSearchFragment statusGifSearchFragment = (StatusGifSearchFragment) this.A00;
                        1cg r32 = BaseMigBottomSheetDialogFragment.A00;
                        Function1 function4 = statusGifSearchFragment.A00;
                        if (function4 != null) {
                            String str16 = messengerExternalMediaResource.A07;
                            csz.A0a(str16);
                            String strA0w = 18k.A0w(mediaResource.A0H);
                            int i10 = mediaResource.A04;
                            Integer numValueOf = Integer.valueOf(i10);
                            Integer num4 = null;
                            if (i10 > 0) {
                                num4 = numValueOf;
                            }
                            int i11 = mediaResource.A00;
                            Integer numValueOf2 = Integer.valueOf(i11);
                            Integer num5 = null;
                            if (i11 > 0) {
                                num5 = numValueOf2;
                            }
                            0V3[] r33 = StatusElementModel.StatusGifElementModel.A06;
                            function4.invoke(new StatusElementModel.StatusGifElementModel(num4, num5, (Integer) null, str16, strA0w, 18l.A0f()));
                        }
                        statusGifSearchFragment.A1O();
                    }
                }
                return Unit.INSTANCE;
            case 90:
                function1 = ((C2627Lfy) this.A00).A00;
                function1.invoke();
                return Unit.INSTANCE;
            case 91:
                String strA0u = ANR.A0u(objA10);
                StatusLocationPickerFragment statusLocationPickerFragment = (StatusLocationPickerFragment) this.A00;
                boolean zA0o = 002.A0o(statusLocationPickerFragment.A06.length());
                int length = strA0u.length();
                boolean z3 = length == 0;
                statusLocationPickerFragment.A06 = strA0u;
                if (!statusLocationPickerFragment.A07 && zA0o != z3) {
                    StatusLocationPickerFragment.A07(statusLocationPickerFragment);
                }
                if (length > 0 && (a1a = statusLocationPickerFragment.A03) != null && ((Fragment) a1a).mView != null) {
                    a1a.A1m(strA0u, statusLocationPickerFragment.A07);
                }
                return Unit.INSTANCE;
            case 92:
                boolean zA1V2 = 001.A1V(objA10);
                StatusLocationPickerFragment statusLocationPickerFragment2 = (StatusLocationPickerFragment) this.A00;
                statusLocationPickerFragment2.A07 = zA1V2;
                StatusLocationPickerFragment.A07(statusLocationPickerFragment2);
                return Unit.INSTANCE;
            case 93:
                function1 = ((C2865Ljp) this.A00).A01;
                function1.invoke();
                return Unit.INSTANCE;
            case 94:
                Uic uic = (Uic) objA10;
                csz.A0n(uic);
                ((C2865Ljp) this.A00).A02.invoke(uic.A00());
                return Unit.INSTANCE;
            case 95:
                function1 = ((C2946Ll8) this.A00).A03;
                function1.invoke();
                return Unit.INSTANCE;
            case 97:
                function1 = ((C3547Luq) this.A00).A00;
                function1.invoke();
                return Unit.INSTANCE;
            case 98:
                float fA02 = 18k.A02(objA10);
                StatusVoiceRecorderViewModel statusVoiceRecorderViewModelA0l = AbstractC1602L6v.A0l(this.A00);
                C4822McE c4822McE = statusVoiceRecorderViewModelA0l.A04;
                Fuk fuk = c4822McE.A05;
                if (!((C2504LdF) fuk.getValue()).A01) {
                    MediaPlayer mediaPlayer = c4822McE.A00;
                    if (mediaPlayer != null && c4822McE.A06) {
                        float fA03 = 1Zw.A02(fA02);
                        try {
                            int duration = mediaPlayer.getDuration();
                            if (duration > 0) {
                                mediaPlayer.seekTo((int) (duration * fA03));
                                Yoq yoq3 = c4822McE.A04;
                                C2504LdF c2504LdF = (C2504LdF) yoq3.getValue();
                                Dhh.A1I(yoq3, new C2504LdF(fA03, c2504LdF.A02, c2504LdF.A01));
                            }
                        } catch (IllegalStateException unused) {
                        }
                    }
                    if (!((C2504LdF) fuk.getValue()).A02) {
                        StatusVoiceRecorderViewModel.A01(statusVoiceRecorderViewModelA0l);
                    }
                }
                return Unit.INSTANCE;
            case 99:
                FriendStatusViewerDelegate friendStatusViewerDelegate = (FriendStatusViewerDelegate) this.A00;
                Set set = friendStatusViewerDelegate.A0W;
                if (obj == null) {
                    Note note = friendStatusViewerDelegate.A0D;
                    if (note == null) {
                        AbstractC1600L6t.A19();
                    } else {
                        objA10 = AbstractC1600L6t.A10(note);
                    }
                    throw 0S4.createAndThrow();
                }
                if (set.add(objA10)) {
                    FbUserSession fbUserSession = friendStatusViewerDelegate.A05;
                    if (fbUserSession == null) {
                        AbstractC1600L6t.A1D();
                        throw 0S4.createAndThrow();
                    }
                    AbstractC4931Me1.A01(EnumC4238MHn.CF_STAR_IMPRESSION, fbUserSession);
                }
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                MontageBucketPreview montageBucketPreview = (MontageBucketPreview) objA10;
                csz.A0n(montageBucketPreview);
                C5843MwR.A03(montageBucketPreview, (C5843MwR) this.A00);
                return Unit.INSTANCE;
            case 101:
                8iS r111 = (8iS) objA10;
                csz.A0n(r111);
                C5843MwR c5843MwR = (C5843MwR) this.A00;
                c5843MwR.A0L = r111.A02;
                String str17 = r111.A00;
                if (str17 == null) {
                    str17 = r111.A01;
                }
                c5843MwR.A0J = str17;
                C5843MwR.A05(c5843MwR);
                return Unit.INSTANCE;
            case 103:
                C3422Lso c3422Lso = (C3422Lso) this.A00;
                L7W l7w = C3422Lso.A08;
                function1 = c3422Lso.A04;
                function1.invoke();
                return Unit.INSTANCE;
            case 105:
                C3422Lso c3422Lso2 = (C3422Lso) this.A00;
                L7W l7w2 = C3422Lso.A08;
                function1 = c3422Lso2.A07;
                if (function1 != null) {
                    function1.invoke();
                }
                return Unit.INSTANCE;
            case 106:
                C2451LcI c2451LcI = (C2451LcI) this.A00;
                if (c2451LcI == null || (str3 = c2451LcI.A02) == null || str3.equals(objA10)) {
                    return obj;
                }
                return str3;
            case 107:
                function1 = ((C3192Lp6) this.A00).A0C;
                if (function1 != null) {
                    function1.invoke();
                }
                return Unit.INSTANCE;
            case 109:
                return ((C2451LcI) this.A00).A02;
            case 110:
                MontageBucketPreview montageBucketPreview2 = (MontageBucketPreview) objA10;
                csz.A0n(montageBucketPreview2);
                function1A02 = ((C3192Lp6) this.A00).A0D;
                M1O m1o = new M1O();
                m1o.A00 = montageBucketPreview2;
                obj2 = m1o;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1A02.invoke(obj2);
                return Unit.INSTANCE;
            case 111:
                String strA0u2 = ANR.A0u(objA10);
                C5326MmW c5326MmW = ((C3192Lp6) this.A00).A04;
                if (c5326MmW != null) {
                    c5326MmW.A0G("leading_visual", strA0u2);
                }
                return Unit.INSTANCE;
            case 112:
                StatusElementModel statusElementModel10 = (StatusElementModel) objA10;
                csz.A0n(statusElementModel10);
                function1A02 = ((C3192Lp6) this.A00).A0D;
                M1M m1m = new M1M();
                m1m.A00 = statusElementModel10;
                obj2 = m1m;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1A02.invoke(obj2);
                return Unit.INSTANCE;
            case 114:
                function1 = ((C3630LwC) this.A00).A08;
                if (function1 != null) {
                    function1.invoke();
                }
                return Unit.INSTANCE;
            case 116:
                function1 = ((C3630LwC) this.A00).A09;
                function1.invoke();
                return Unit.INSTANCE;
            case 123:
            case 124:
                Object obj4 = this.A00;
                if (csz.areEqual(objA10, obj4)) {
                    return obj;
                }
                return obj4;
            case 125:
                C2780LiS c2780LiS = (C2780LiS) this.A00;
                ecO eco = c2780LiS.A01;
                if (eco != null) {
                    eco.A01(c2780LiS.A00, "retry_loading", "retry_button");
                }
                c2780LiS.A02.F2l();
                return Unit.INSTANCE;
            case 126:
                csz.A0n(objA10);
                r0 = ((C2782LiU) this.A00).A00;
                r0.A00(objA10);
                return Unit.INSTANCE;
            case 127:
                csz.A0n(objA10);
                r0 = ((C3316Lr6) this.A00).A00;
                r0.A00(objA10);
                return Unit.INSTANCE;
            case 128:
                csz.A0n(objA10);
                r0 = (5nA) this.A00;
                r0.A00(objA10);
                return Unit.INSTANCE;
            case 129:
                r13 = Fv3.A0L(objA10);
                onClickListener = ((C3423Lsp) this.A00).A01;
                if (onClickListener != null) {
                    onClickListener.onClick(r13.A00());
                }
                return Unit.INSTANCE;
            case 130:
                r13 = Fv3.A0L(objA10);
                onClickListener = ((C3423Lsp) this.A00).A00;
                if (onClickListener != null) {
                    onClickListener.onClick(r13.A00());
                }
                return Unit.INSTANCE;
            case 131:
                r13 = (1R7) objA10;
                C3361Lrp c3361Lrp = (C3361Lrp) this.A00;
                ArrayList arrayList = C3361Lrp.A05;
                onClickListener = c3361Lrp.A01;
                if (onClickListener != null) {
                    onClickListener.onClick(r13.A00());
                }
                return Unit.INSTANCE;
            case 132:
            case 133:
                function1 = ((C3329LrJ) this.A00).A02;
                if (function1 != null) {
                    function1.invoke();
                }
                return Unit.INSTANCE;
            case 134:
                C3517LuM c3517LuM = (C3517LuM) this.A00;
                long jCurrentTimeMillis = System.currentTimeMillis();
                AtomicLong atomicLong = C3517LuM.A06;
                if (jCurrentTimeMillis - atomicLong.get() >= 60000) {
                    atomicLong.set(jCurrentTimeMillis);
                    C3517LuM.A03(MHB.IMPRESSION, c3517LuM);
                }
                return Unit.INSTANCE;
            case 135:
                C3517LuM c3517LuM2 = (C3517LuM) this.A00;
                C3517LuM.A03(MHB.CLICK, c3517LuM2);
                function1 = c3517LuM2.A02;
                if (function1 != null) {
                    function1.invoke();
                }
                return Unit.INSTANCE;
            case 136:
                C3366Lru c3366Lru = (C3366Lru) this.A00;
                CallerContext callerContext5 = C3366Lru.A07;
                function1 = c3366Lru.A03;
                if (function1 != null) {
                    function1.invoke();
                }
                return Unit.INSTANCE;
            case 137:
                InterfaceC6743NTl interfaceC6743NTl = ((C3588LvV) this.A00).A00;
                if (interfaceC6743NTl != null) {
                    interfaceC6743NTl.EUK();
                }
                return Unit.INSTANCE;
            case 138:
                InterfaceC6743NTl interfaceC6743NTl2 = ((C3588LvV) this.A00).A00;
                if (interfaceC6743NTl2 != null) {
                    interfaceC6743NTl2.EUb();
                }
                return Unit.INSTANCE;
            case 139:
            case 140:
                InterfaceC6743NTl interfaceC6743NTl3 = ((C3588LvV) this.A00).A00;
                if (interfaceC6743NTl3 != null) {
                    interfaceC6743NTl3.F5e();
                }
                return Unit.INSTANCE;
            case 141:
                csz.A0n(objA10);
                r0 = (5nA) this.A00;
                if (r0 != null) {
                    r0.A00(objA10);
                }
                return Unit.INSTANCE;
            case 142:
                csz.A0n(objA10);
                r0 = (5nA) this.A00;
                if (r0 != null) {
                    r0.A00(objA10);
                }
                return Unit.INSTANCE;
            case 143:
                ((Runnable) this.A00).run();
                return Unit.INSTANCE;
            case 144:
                C0S c0s = (C0S) objA10;
                csz.A0n(c0s);
                DSI dsi = DSI.A00;
                Object obj5 = this.A00;
                L7H l7hA02 = L7H.A02(obj5, 60);
                02k.A05("SubscriptionInitializerV3.selectProperty", 1648170822);
                try {
                    DCy dCy = new DCy(l7hA02, 2);
                    05e r34 = c0s.A02;
                    List list5 = (List) AbstractC1603L6w.A0l(r34, CallModel.class);
                    1w2.A05(dsi);
                    list5.add(dsi);
                    05e r35 = c0s.A04;
                    1w2.A05(dsi);
                    r35.put(dsi, dCy);
                    02k.A00(429573234);
                    DSJ dsj = DSJ.A00;
                    L7H l7hA03 = L7H.A02(obj5, 61);
                    02k.A05("SubscriptionInitializerV3.selectProperty", -1063894283);
                    try {
                        AbstractC1603L6w.A18(r35, AbstractC1603L6w.A0l(r34, CallModel.class), dsj, new DCy(l7hA03, 3));
                        i2 = -1202756062;
                        02k.A00(i2);
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        i = -1135071020;
                        02k.A00(i);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i = -749030799;
                }
                break;
            case 145:
                C0S c0s2 = (C0S) objA10;
                csz.A0n(c0s2);
                NQ2 nq2 = new 19T() { // from class: X.NQ2
                    {
                        ANQ.A00(9);
                    }

                    public Object get(Object obj6) {
                        return ((CallModel) obj6).remoteParticipants;
                    }
                };
                L7H l7hA04 = L7H.A02(this.A00, 62);
                02k.A05("SubscriptionInitializerV3.selectProperty", 658256459);
                try {
                    AbstractC1603L6w.A1O(c0s2, AbstractC1603L6w.A0l(c0s2.A02, CallModel.class), nq2, new DCy(l7hA04, 4));
                    i2 = -1368530287;
                    02k.A00(i2);
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    i = -934759630;
                    02k.A00(i);
                    throw th;
                }
            case 146:
                C0S c0s3 = (C0S) objA10;
                csz.A0n(c0s3);
                NQ3 nq3 = new 19T() { // from class: X.NQ3
                    public Object get(Object obj6) {
                        return Integer.valueOf(((State) obj6).callState);
                    }
                };
                02k.A05("SubscriptionInitializerV3.selectProperty", -1792710486);
                try {
                    02k.A05("SubscriptionInitializerV3.selectProperty", -1796190477);
                    try {
                        05e r36 = c0s3.A02;
                        List list6 = (List) AbstractC1603L6w.A0l(r36, State.class);
                        1w2.A05(nq3);
                        list6.add(nq3);
                        05e r37 = c0s3.A04;
                        1w2.A05(nq3);
                        r37.put(nq3, (Object) null);
                        02k.A00(-1808376375);
                        02k.A00(357904481);
                        NQ4 nq4 = new 19T() { // from class: X.NQ4
                            public Object get(Object obj6) {
                                return Integer.valueOf(((CallModel) obj6).inCallState);
                            }
                        };
                        02k.A05("SubscriptionInitializerV3.selectProperty", 561554489);
                        try {
                            02k.A05("SubscriptionInitializerV3.selectProperty", 51872192);
                            try {
                                AbstractC1603L6w.A18(r37, AbstractC1603L6w.A0l(r36, CallModel.class), nq4, null);
                                02k.A00(-834089980);
                                02k.A00(795974710);
                                NQ5 nq5 = new 19T() { // from class: X.NQ5
                                    public Object get(Object obj6) {
                                        return Boolean.valueOf(((AudioModel) obj6).audioBufferingStarted);
                                    }
                                };
                                Object obj6 = this.A00;
                                L7H l7hA05 = L7H.A02(obj6, 64);
                                02k.A05("SubscriptionInitializerV3.selectProperty", 1406989774);
                                try {
                                    AbstractC1603L6w.A18(r37, AbstractC1603L6w.A0l(r36, AudioModel.class), nq5, new DCy(l7hA05, 5));
                                    02k.A00(1217054975);
                                    c0s3.A01(new SmI(obj6, 9));
                                    return Unit.INSTANCE;
                                } catch (Throwable th4) {
                                    th = th4;
                                    i = 1499603393;
                                    02k.A00(i);
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                02k.A00(2000545991);
                                throw th5;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            i = 344520904;
                        }
                    } catch (Throwable th7) {
                        02k.A00(1739294607);
                        throw th7;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    i = 800926256;
                }
                break;
            case 147:
                C0S c0s4 = (C0S) objA10;
                csz.A0n(c0s4);
                DTx dTx = DTx.A00;
                L7H l7hA06 = L7H.A02(this.A00, 65);
                02k.A05("SubscriptionInitializerV3.selectProperty", 284468129);
                try {
                    AbstractC1603L6w.A1O(c0s4, AbstractC1603L6w.A0l(c0s4.A02, CallModel.class), dTx, new DCy(l7hA06, 6));
                    i2 = 655960494;
                    02k.A00(i2);
                    return Unit.INSTANCE;
                } catch (Throwable th9) {
                    th = th9;
                    i = 1352302047;
                    02k.A00(i);
                    throw th;
                }
            case 148:
                if (001.A1V(objA10)) {
                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A00;
                    AbstractC4334MLf abstractC4334MLf = metaAiRsysSdkRealTimeSession.A09;
                    if (abstractC4334MLf.A01) {
                        4de.A00.A03("MetaAiRsysSdkRealTimeSession", "Audio disabled by system, ending session", (Throwable) null);
                        if (abstractC4334MLf.A01 && Dhh.A1Z(metaAiRsysSdkRealTimeSession.A0I)) {
                            1G9.A07(new NHj(metaAiRsysSdkRealTimeSession, null), AbstractC1600L6t.A16(metaAiRsysSdkRealTimeSession.A0T));
                        }
                    }
                }
                return Unit.INSTANCE;
            case 149:
                4IG r112 = (4IG) objA10;
                csz.A0n(r112);
                State state = (State) r112.A00(State.class);
                if (state != null) {
                    int i12 = state.callState;
                    zOnTouch = true;
                    if (i12 != 4 && i12 != 0) {
                        zOnTouch = false;
                    }
                } else {
                    zOnTouch = !((MetaAiRsysSdkRealTimeSession) this.A00).A09.A01;
                }
                return Boolean.valueOf(zOnTouch);
            case 150:
                csz.A0n(objA10);
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession2 = (MetaAiRsysSdkRealTimeSession) this.A00;
                1G9.A07(new NID(objA10, metaAiRsysSdkRealTimeSession2, (5Bx) null, 6), AbstractC1600L6t.A16(metaAiRsysSdkRealTimeSession2.A0T));
                return Unit.INSTANCE;
            case 151:
                MetaAiVoiceStateApi metaAiVoiceStateApiA0b = AbstractC1603L6w.A0b(objA10);
                if (metaAiVoiceStateApiA0b != null) {
                    metaAiVoiceStateApiA0b.sendAttachments(001.A11((Collection) this.A00));
                }
                return Unit.INSTANCE;
            case 152:
                MetaAiVoiceStateApi metaAiVoiceStateApiA0b2 = AbstractC1603L6w.A0b(objA10);
                if (metaAiVoiceStateApiA0b2 != null) {
                    metaAiVoiceStateApiA0b2.sendPsiToolResponse((PsiToolData) this.A00);
                }
                return Unit.INSTANCE;
            case 153:
                MetaAiVoiceStateApi metaAiVoiceStateApiA0b3 = AbstractC1603L6w.A0b(objA10);
                if (metaAiVoiceStateApiA0b3 != null) {
                    metaAiVoiceStateApiA0b3.sendSummarizeUnreadToolResponse((SummarizeUnreadToolData) this.A00);
                }
                return Unit.INSTANCE;
            case 154:
                4df.A01("MsgrRUPBlockFragment", "Learn more button clicked – launching help center", new Object[0]);
                AbstractC4933Me3.A01((551) this.A00, "https://www.facebook.com/help/218228001910904");
                return Unit.INSTANCE;
            case 155:
                4df.A01("MsgrRUPBlockFragment", "Update button clicked – launching play store", new Object[0]);
                7nV r38 = (7nV) 190.A03(99066);
                try {
                    Fragment fragment = (Fragment) this.A00;
                    r38.A05(fragment.requireContext(), fragment.requireContext().getPackageName());
                    break;
                } catch (ActivityNotFoundException e) {
                    e = e;
                    str = "Play Store not found, opening Play Store web page in-app";
                    4df.A08("MsgrRUPBlockFragment", e, str, new Object[0]);
                    AbstractC4933Me3.A01((551) this.A00, "https://play.google.com/store/apps/details?id=com.facebook.orca");
                } catch (SecurityException e2) {
                    e = e2;
                    str = "Play Store launch denied, opening Play Store web page in-app";
                    4df.A08("MsgrRUPBlockFragment", e, str, new Object[0]);
                    AbstractC4933Me3.A01((551) this.A00, "https://play.google.com/store/apps/details?id=com.facebook.orca");
                }
                return Unit.INSTANCE;
            case 156:
                1PO r113 = (1PO) objA10;
                csz.A0n(r113);
                zOnTouch = ((C2947Ll9) this.A00).A00.onTouch(r113.A01(), r113.A00());
                return Boolean.valueOf(zOnTouch);
            case 157:
                C3337LrR c3337LrR = (C3337LrR) this.A00;
                CallerContext callerContext6 = C3337LrR.A05;
                function1 = c3337LrR.A03;
                function1.invoke();
                return Unit.INSTANCE;
            case 159:
                C3518LuN c3518LuN = (C3518LuN) this.A00;
                CallerContext callerContext7 = C3518LuN.A05;
                function1 = c3518LuN.A03;
                function1.invoke();
                return Unit.INSTANCE;
            case 160:
                return new C3524LuT(1QN.A01, (CharSequence) this.A00, 0Rv.A0N, 0Rv.A00);
            case 161:
                csz.A0q(objA10, 0);
                return new LHX(Layout.Alignment.ALIGN_NORMAL, null, 1js.A1h, null, null, new C5072MgU((CharSequence) this.A00, null), null, null, MBF.ON_SURFACE, null, null, null, 0Rv.A01, 0Rv.A00, false, true);
            case 162:
                function1 = ((MN7) this.A00).A01;
                function1.invoke();
                return Unit.INSTANCE;
            case 163:
                CharSequence charSequence3 = (CharSequence) this.A00;
                Integer num6 = 0Rv.A00;
                return new C3524LuT(1QN.A01, charSequence3, num6, num6);
            case 164:
                C3303Lqt c3303Lqt = (C3303Lqt) this.A00;
                CallerContext callerContext8 = C3303Lqt.A03;
                function1 = c3303Lqt.A02;
                function1.invoke();
                return Unit.INSTANCE;
            case 165:
                function1 = ((C2685Lgv) this.A00).A01;
                function1.invoke();
                return Unit.INSTANCE;
            case 166:
                function1 = ((C3407LsZ) this.A00).A05;
                function1.invoke();
                return Unit.INSTANCE;
            case 167:
                function1 = ((C3407LsZ) this.A00).A04;
                function1.invoke();
                return Unit.INSTANCE;
            case 168:
                function1 = ((C3407LsZ) this.A00).A03;
                function1.invoke();
                return Unit.INSTANCE;
            case 169:
                function1 = ((C3407LsZ) this.A00).A06;
                function1.invoke();
                return Unit.INSTANCE;
        }
    }
}
