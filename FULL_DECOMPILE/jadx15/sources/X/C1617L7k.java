package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.MaterialYouTheme;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.litho.BaseMountingView;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.publicchats.replies.MessageRepliesBottomSheetFragment;
import com.facebook.messaging.quicksnap.consumption.archive.reactiondetail.MsgrQuicksnapReactionDetailBottomSheetFragment;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.messaging.quicksnap.consumption.viewer.composer.gif.msys.MsgrInstantsGIFReplySheet;
import com.facebook.messaging.quicksnap.creation.audience.ui.fragment.MsgrQuicksnapAudiencePickerFragment;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudiencePickerRow;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceSelection;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceType;
import com.facebook.messaging.threadview.summary.bottomsheet.MetaAiThreadSummaryBottomSheet;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryDatabaseHelper;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummarySingletonRepository;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.schemes.BaseMigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptPaginationInfo;
import com.facebook.presence.note.repository.NotesRepository;
import com.facebook.presence.note.settings.ui.NotesSettingsCreationController;
import com.facebook.presence.note.ui.consumption.StatusViewerBottomSheet;
import com.facebook.presence.note.ui.consumption.prompts.NotePromptActionSheetFragment;
import com.facebook.presence.note.ui.consumption.reactions.NotesReactionsManager;
import com.facebook.presence.note.ui.consumption.self.SelfStatusViewerBottomSheet;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import com.facebook.presence.note.ui.shared.NotesCreationScreenInfoManager;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.feature.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.Reference;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.L7k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1617L7k extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C1617L7k(Object obj, int i) {
        super(0);
        this.$t = i;
        this.A00 = obj;
    }

    public static 2ac A00(Object obj, int i) {
        return new 2ac(new C1617L7k(obj, i));
    }

    public static Object A01(2Gk r1, Object obj, Object[] objArr, int i) {
        return 2Gp.A00(r1, new C1617L7k(obj, i), objArr);
    }

    public static 0V3 A02(Integer num, Object obj, int i) {
        return 0Uz.A00(num, new C1617L7k(obj, i));
    }

    public static 0UG A03(Object obj, int i) {
        return 0Uz.A01(new C1617L7k(obj, i));
    }

    public static C1617L7k A04(Object obj, int i) {
        return new C1617L7k(obj, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:194:0x042a A[PHI: r0
      0x042a: PHI (r0v630 kotlin.jvm.functions.Function0) = (r0v589 kotlin.jvm.functions.Function0), (r0v631 kotlin.jvm.functions.Function0) binds: [B:182:0x03c4, B:193:0x0428] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:474:0x0b88  */
    /* JADX WARN: Code duplicated, block: B:677:0x100b  */
    /* JADX WARN: Code duplicated, block: B:680:0x1011  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Iterable] */
    public /* bridge */ /* synthetic */ Object invoke() throws 0S4 {
        float f;
        Object obj;
        boolean zA1Y;
        Drawable drawableMutate;
        C3835LzZ c3835LzZ;
        ImmutableList immutableList;
        ArrayList arrayListA0z;
        Object next;
        ?? A0z;
        boolean z;
        boolean z2;
        FbUserSession fbUserSession;
        5ra r4;
        ThreadKey threadKey;
        long j;
        Application application;
        FbUserSession fbUserSession2;
        5ra r5;
        String str;
        long j2;
        Object obj2;
        GradientDrawable gradientDrawable;
        Object obj3;
        Fragment fragment;
        FbUserSession fbUserSession3;
        2Vu r1;
        int i;
        RwH rwH;
        C5483Mqc c5483Mqc;
        09m r3;
        Integer num;
        Animator animator;
        Function0 function0;
        4sd r2;
        View view;
        List list;
        String str2;
        Integer num2;
        int iIntValue;
        int i2;
        Function1 function1;
        switch (this.$t) {
            case 0:
                return Fv3.A08(((C3657Lwd) this.A00).A03.DCs());
            case TonePalette.NEUTRAL /* 1 */:
                NTD ntd = ((C2930Lks) this.A00).A01;
                if (ntd != null) {
                    ntd.ErO();
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return Boolean.valueOf(18k.A1W(1Dr.A07, 1B2.A09(), 36319497585507138L));
            case 3:
                return Boolean.valueOf(18k.A1W(1Dr.A07, 1B2.A09(), 36319497585769283L));
            case 4:
                MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment = (MessageRepliesBottomSheetFragment) this.A00;
                synchronized (messageRepliesBottomSheetFragment.A0G) {
                    messageRepliesBottomSheetFragment.A09 = false;
                }
                MessageRepliesBottomSheetFragment.A09(messageRepliesBottomSheetFragment);
                return Unit.INSTANCE;
            case 5:
                C3419Lsl c3419Lsl = (C3419Lsl) this.A00;
                2Qp r0 = C3419Lsl.A08;
                return Boolean.valueOf(c3419Lsl.A07);
            case 6:
                GradientDrawable gradientDrawableA09 = Fv3.A09();
                gradientDrawableA09.setStroke(2, ((C2765LiD) this.A00).A00.C41());
                f = 40.0f;
                gradientDrawable = gradientDrawableA09;
                gradientDrawable.setCornerRadius(f);
                obj2 = gradientDrawable;
                return obj2;
            case 7:
                return Integer.valueOf(((QqK) this.A00).A00);
            case 8:
                return L8W.A03(this.A00, 34);
            case 9:
                return Sek.A00(((QqK) this.A00).A05);
            case 10:
                QqK qqK = (QqK) this.A00;
                List list2 = qqK.A0F;
                int i3 = qqK.A00;
                csz.A0q(list2, 0);
                int iA0C = 18k.A0C(list2);
                if (i3 > iA0C) {
                    i3 = iA0C;
                }
                if (i3 < 0) {
                    i3 = 0;
                }
                return 02y.A00(QJb.A13(list2, i3), Long.valueOf(qqK.A01));
            case 11:
                Fv3.A1W(this.A00);
                return Unit.INSTANCE;
            case 12:
                Qqi qqi = (Qqi) this.A00;
                Function0 function2 = Qqi.A0l;
                if (!qqi.A0e) {
                    return 4NS.A0N();
                }
                List list3 = qqi.A0K;
                long j3 = qqi.A02;
                csz.A0n(list3);
                if (list3.isEmpty()) {
                    return 4NS.A0N();
                }
                TreeMap treeMap = new TreeMap();
                Calendar calendar = Calendar.getInstance();
                int iA0C2 = 18k.A0C(list3);
                Object obj4 = null;
                int i4 = 0;
                long jMax = 0;
                while (-1 < iA0C2) {
                    long j4 = ((MsgrQuicksnapArchive) list3.get(iA0C2)).A00;
                    if (j4 != 0) {
                        jMax = Math.max(jMax, j4);
                        long j5 = j3 - jMax;
                        if (j5 < 86400000) {
                            obj = C5780MvQ.A00;
                        } else if (j5 < 604800000) {
                            obj = C5781MvR.A00;
                        } else {
                            calendar.setTimeInMillis(jMax);
                            int i5 = calendar.get(2);
                            int i6 = calendar.get(1);
                            C2541LeP c2541LeP = new C2541LeP();
                            c2541LeP.A00 = i5;
                            c2541LeP.A01 = i6;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            obj = c2541LeP;
                        }
                        boolean zEquals = obj.equals(obj4);
                        obj4 = obj4;
                        if (!zEquals) {
                            if (obj4 != null) {
                                treeMap.put(Integer.valueOf(i4), obj4);
                            }
                            obj4 = obj;
                        }
                        i4 = iA0C2;
                    }
                    iA0C2--;
                    obj4 = obj4;
                }
                if (obj4 != null) {
                    treeMap.put(Integer.valueOf(i4), obj4);
                }
                return treeMap;
            case 13:
                return new C3834LzY(((C3440Lt6) this.A00).A03.DCs());
            case 14:
                MsgrQuicksnapReactionDetailBottomSheetFragment msgrQuicksnapReactionDetailBottomSheetFragment = (MsgrQuicksnapReactionDetailBottomSheetFragment) this.A00;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                if (msgrQuicksnapReactionDetailBottomSheetFragment.A0A) {
                    19H.A02(164811);
                    zA1Y = 18k.A1Y(18l.A0M(((BaseMigBottomSheetDialogFragment) msgrQuicksnapReactionDetailBottomSheetFragment).fbUserSession), 72344188615802467L);
                    if (zA1Y) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 15:
                MsgrQuicksnapReactionDetailBottomSheetFragment msgrQuicksnapReactionDetailBottomSheetFragment2 = (MsgrQuicksnapReactionDetailBottomSheetFragment) this.A00;
                Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                if (msgrQuicksnapReactionDetailBottomSheetFragment2.A0A && msgrQuicksnapReactionDetailBottomSheetFragment2.A09) {
                    zA1Y = ((1qo) 195.A02(164811)).A0W(((BaseMigBottomSheetDialogFragment) msgrQuicksnapReactionDetailBottomSheetFragment2).fbUserSession);
                    if (zA1Y) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 16:
                19H.A02(164811);
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A00;
                Gq9 gq11 = MigBottomSheetDialogFragment.A00;
                return 18m.A0O(18l.A0M(baseMigBottomSheetDialogFragment.fbUserSession), 72341439852257996L);
            case 17:
                ((5Dx) this.A00).clearFocus();
                return Unit.INSTANCE;
            case 18:
                return new 66S(5W3.A01(((C3615Lvw) this.A00).A03), (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, 0, 0, 0);
            case 19:
                return new 4nJ(Fv3.A06(this.A00));
            case 20:
                return Dhh.A0z(((C3615Lvw) this.A00).A0D);
            case 21:
                return Fv6.A0H(Dhh.A01(((C3615Lvw) this.A00).A0D ? 1 : 0));
            case 22:
                return new 5t7(new C5413MpU(this.A00, 2));
            case 23:
                18l.A1V(false, (Function1) this.A00);
                return Unit.INSTANCE;
            case 24:
            case 30:
                return Float.valueOf(AbstractC1602L6v.A04((2Gk) this.A00, 2J6.A0c(1.0f)));
            case 25:
                return 18m.A0O(18l.A0M(((Qqj) this.A00).A01), 72344119903993061L);
            case 26:
                return A03(this.A00, 25);
            case 27:
                return 18m.A0O(18l.A0M(((Qqj) this.A00).A01), 72344119904124135L);
            case 28:
                return A03(this.A00, 27);
            case 29:
                r1 = (2Vu) this.A00;
                i = 136;
                C6608NOf.A02(r1, i);
                return Unit.INSTANCE;
            case 31:
                r1 = (2Vu) this.A00;
                i = 137;
                C6608NOf.A02(r1, i);
                return Unit.INSTANCE;
            case 32:
                ((dOq) this.A00).A06.A0H = null;
                return Unit.INSTANCE;
            case 33:
                r1 = (2Vu) this.A00;
                i = 139;
                C6608NOf.A02(r1, i);
                return Unit.INSTANCE;
            case 34:
                C5483Mqc c5483Mqc2 = (C5483Mqc) this.A00;
                c5483Mqc2.A01();
                c5483Mqc2.A04.A24(2132036061);
                return Unit.INSTANCE;
            case 35:
                ((C5483Mqc) this.A00).A01();
                return Unit.INSTANCE;
            case 36:
                RGf rGf = (RGf) this.A00;
                if (!rGf.A0P && (((rwH = rGf.A03) == null || (num = rwH.A0F) == 0Rv.A00 || num == 0Rv.A0u) && (c5483Mqc = rGf.A02) != null && !c5483Mqc.A0C && c5483Mqc.A05 == null)) {
                    C4665MYn c4665MYn = new C4665MYn(c5483Mqc, (RXB) c5483Mqc.A07.invoke());
                    c5483Mqc.A05 = c4665MYn;
                    r3 = null;
                    3Bf.A00((Object) null, R3y.A03, c5483Mqc.A0A);
                    MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = c5483Mqc.A04;
                    C1617L7k c1617L7kA04 = A04(c5483Mqc, 34);
                    Fuk fuk = Rrv.A00;
                    RBm rBm = msgrQuicksnapViewerFragment.A0Q;
                    if (rBm != null) {
                        rBm.A01 = c1617L7kA04;
                    } else {
                        RBm rBm2 = new RBm();
                        rBm2.A01 = c1617L7kA04;
                        msgrQuicksnapViewerFragment.A0Q = rBm2;
                    }
                    C1617L7k c1617L7kA05 = A04(c5483Mqc, 35);
                    RrD rrD = msgrQuicksnapViewerFragment.A0U;
                    if (rrD != null) {
                        rrD.A0A();
                    }
                    msgrQuicksnapViewerFragment.A2C(true, c1617L7kA05);
                    C4638MXm c4638MXm = (C4638MXm) 19I.A0F(c5483Mqc.A02);
                    Fragment fragment2 = c5483Mqc.A00;
                    InterfaceC6707NSb interfaceC6707NSb = c5483Mqc.A06;
                    ThreadKey threadKey2 = c4665MYn.A04.A00;
                    csz.A0n(fragment2);
                    csz.A0q(interfaceC6707NSb, 1);
                    FragmentActivity activity = fragment2.getActivity();
                    if (activity != null && fragment2.isAdded() && fragment2.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) && !activity.isFinishing() && !activity.isDestroyed() && !threadKey2.A1t()) {
                        0YG r9 = 18l.A0E(fragment2);
                        if (!r9.A1W() && !r9.A0B) {
                            boolean zA1Y2 = 18k.A1Y(19I.A09(c4638MXm.A01), 72344188617244271L);
                            09m msgrInstantsGIFReplySheet = new MsgrInstantsGIFReplySheet();
                            BaseMigColorScheme baseMigColorScheme = (BaseMigColorScheme) 19I.A0F(c4638MXm.A00);
                            csz.A0g(baseMigColorScheme);
                            C4315MKm c4315MKm = new C4315MKm();
                            c4315MKm.A01 = interfaceC6707NSb;
                            c4315MKm.A00 = threadKey2;
                            c4315MKm.A02 = zA1Y2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            msgrInstantsGIFReplySheet.A01 = c4315MKm;
                            ((BaseMigBottomSheetDialogFragment) msgrInstantsGIFReplySheet).overrideColorScheme = baseMigColorScheme;
                            C1617L7k c1617L7kA06 = A04(msgrInstantsGIFReplySheet, 50);
                            MYV myv = new MYV();
                            myv.A03 = zA1Y2;
                            myv.A01 = 0Rv.A00;
                            myv.A00 = c4665MYn;
                            myv.A02 = c1617L7kA06;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            msgrInstantsGIFReplySheet.A00 = myv;
                            try {
                                msgrInstantsGIFReplySheet.A1H(r9, "instants_gif_reply_picker");
                                Dialog dialogA1B = msgrInstantsGIFReplySheet.A1B();
                                if (dialogA1B == null || !dialogA1B.isShowing()) {
                                    MYV myv2 = msgrInstantsGIFReplySheet.A00;
                                    if (myv2 != null) {
                                        myv2.A01 = 0Rv.A0C;
                                        myv2.A00 = null;
                                        Function0 function3 = myv2.A02;
                                        myv2.A02 = null;
                                        if (function3 != null) {
                                            function3.invoke();
                                        }
                                    }
                                    msgrInstantsGIFReplySheet.A00 = null;
                                    msgrInstantsGIFReplySheet.A01 = null;
                                    if (msgrInstantsGIFReplySheet.isAdded()) {
                                        08j r6 = new 08j(msgrInstantsGIFReplySheet.getParentFragmentManager());
                                        r6.A0K(msgrInstantsGIFReplySheet);
                                        r6.A09();
                                    }
                                } else {
                                    r3 = msgrInstantsGIFReplySheet;
                                }
                            } catch (IllegalStateException e) {
                                if (!r9.A1W() && !r9.A0B && fragment2.isAdded() && !"FragmentManager is already executing transactions".equals(e.getMessage())) {
                                    throw e;
                                }
                            }
                        }
                    }
                    C4665MYn c4665MYn2 = c5483Mqc.A05;
                    if (c4665MYn2 == c4665MYn) {
                        c4665MYn.A00 = r3;
                        if (r3 == null) {
                            MsgrInstantsGIFReplySheet msgrInstantsGIFReplySheet2 = c4665MYn2.A00;
                            C5483Mqc.A00(c4665MYn2, c5483Mqc);
                            if (msgrInstantsGIFReplySheet2 != null) {
                                msgrInstantsGIFReplySheet2.A1O();
                            }
                            Dhg.A1J(c4665MYn2.A05, Unit.INSTANCE);
                        } else {
                            c4665MYn.A01 = true;
                            c4665MYn.A03.A01(R6v.A0K);
                        }
                    } else if (r3 != null) {
                        r3.A1O();
                    }
                }
                return Unit.INSTANCE;
            case 37:
                if (!((C2856Ljg) this.A00).A03) {
                    return null;
                }
                GradientDrawable gradientDrawableA0A = Fv7.A0A();
                gradientDrawableA0A.setColor(1459617792);
                return gradientDrawableA0A;
            case 38:
                Context contextA06 = Fv3.A06(this.A00);
                csz.A0n(contextA06);
                Drawable drawable = contextA06.getDrawable(2132607365);
                if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
                    return null;
                }
                AbstractC1602L6v.A1A(drawableMutate, -1);
                return drawableMutate;
            case 39:
                ((RGf) this.A00).A00(QJa.A00);
                return Unit.INSTANCE;
            case 40:
                return ((C3582LvP) this.A00).A04;
            case 41:
                RD8 rd8 = (RD8) ((RGf) this.A00).A0O.getValue();
                if (rd8 != null) {
                    return rd8.A02;
                }
                return null;
            case 42:
            case 46:
                return ANR.A0T((Function1) this.A00);
            case 43:
                return this.A00;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                2np r7 = (2np) this.A00;
                Choreographer.FrameCallback frameCallback = (Choreographer.FrameCallback) Fv3.A0u(r7);
                if (frameCallback != null) {
                    Choreographer.getInstance().removeFrameCallback(frameCallback);
                }
                r7.A00();
                return Unit.INSTANCE;
            case 45:
                return A00(this.A00, 44);
            case 47:
                MIJ mij = (MIJ) this.A00;
                if (!(mij instanceof C3835LzZ) || (c3835LzZ = (C3835LzZ) mij) == null || (immutableList = c3835LzZ.A00) == null) {
                    return QJa.A00;
                }
                ArrayList arrayListA0z2 = 001.A0z();
                for (Object obj5 : immutableList) {
                    if (obj5 instanceof MessengerExternalMediaResource) {
                        arrayListA0z2.add(obj5);
                    }
                }
                HashSet hashSetA13 = 001.A13();
                arrayListA0z = 001.A0z();
                for (Object obj6 : arrayListA0z2) {
                    MessengerExternalMediaResource messengerExternalMediaResource = (MessengerExternalMediaResource) obj6;
                    7Bt.A1R(02y.A00(messengerExternalMediaResource.A05, messengerExternalMediaResource.A07), obj6, hashSetA13, arrayListA0z);
                }
                return arrayListA0z;
            case 48:
                return Collections.singletonList(new C5413MpU(this.A00, 3));
            case 49:
                return Fv3.A08(((C2857Ljh) this.A00).A00);
            case 50:
                MsgrInstantsGIFReplySheet.A03((MsgrInstantsGIFReplySheet) this.A00);
                return Unit.INSTANCE;
            case 51:
                return ((C3347Lrb) this.A00).A04.BaN("☝️", B69.A00);
            case 52:
                animator = (Animator) this.A00;
                animator.cancel();
                return Unit.INSTANCE;
            case 53:
                1PX r8 = (1PX) this.A00;
                float fA05 = AbstractC1602L6v.A05(r8);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(400L);
                valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.0f, 0.0f, 0.58f, 1.0f));
                valueAnimatorOfFloat.addUpdateListener(new RsL(r8, fA05, 4));
                0Hq.A00(valueAnimatorOfFloat);
                return A00(valueAnimatorOfFloat, 52);
            case 54:
                animator = (Animator) Fv4.A0k(this.A00);
                if (animator != null) {
                    animator.removeAllListeners();
                    animator.cancel();
                }
                return Unit.INSTANCE;
            case 55:
                return A00(this.A00, 54);
            case 56:
                return Fv6.A0H(0.0f);
            case 57:
                if (Fv4.A0k(this.A00) != null) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 58:
                ((2np) this.A00).A00();
                return Unit.INSTANCE;
            case 59:
                Rr9 rr9 = ((C3565Lv8) this.A00).A01;
                if (rr9 != null) {
                    return new C2599LfW(C5710MuI.A00, rr9.A0E);
                }
                return null;
            case 60:
                function0 = (Function0) ((AtomicReference) this.A00).get();
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 61:
                ((View) this.A00).setVisibility(0);
                return Unit.INSTANCE;
            case 62:
                ImageView imageView = (ImageView) this.A00;
                4sd drawable2 = imageView.getDrawable();
                if ((drawable2 instanceof 4sd) && (r2 = drawable2) != null) {
                    r2.stop();
                }
                imageView.setImageDrawable(null);
                return Unit.INSTANCE;
            case 63:
                return 18m.A0E().A0K((Fragment) this.A00);
            case 64:
            case 80:
                return this.A00;
            case 65:
            case 81:
                return ((Function0) this.A00).invoke();
            case 66:
            case 82:
                return Fv8.A0C(this.A00);
            case 67:
                190.A03(247253);
                FbUserSession fbUserSessionA0E = Fv3.A0E(((LFH) this.A00).A04);
                csz.A0n(fbUserSessionA0E);
                C5491Mqk c5491Mqk = new C5491Mqk();
                c5491Mqk.A00 = fbUserSessionA0E;
                obj3 = c5491Mqk;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj3;
            case 68:
                LFH lfh = ((C2934Lkw) this.A00).A01.A00;
                LD5 ld5 = (LD5) lfh.A05.getValue();
                ld5.A01.A02(lfh.requireContext(), new XJR(ld5.A00, 0Rv.A01, (String) null, false));
                return Unit.INSTANCE;
            case 69:
                Bundle bundle = ((Fragment) this.A00).mArguments;
                if (bundle == null) {
                    throw 001.A0Q("args == null in RootCallFragment");
                }
                String string = bundle.getString("localCallId");
                if (string != null) {
                    return string;
                }
                throw 001.A0Q("LOCAL_CALL_ID not present in arguments");
            case 70:
                ((RecyclerView) this.A00).A1A((3DA) null);
                return Unit.INSTANCE;
            case 71:
                CharSequence charSequence = ((C3472Ltc) this.A00).A01;
                if (charSequence != null) {
                    zA1Y = QJX.A19(charSequence);
                    if (zA1Y) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 72:
                C3386LsE c3386LsE = (C3386LsE) this.A00;
                int i7 = C3386LsE.A07;
                return AbstractC1601L6u.A0x(c3386LsE.A04);
            case 73:
                C3386LsE c3386LsE2 = (C3386LsE) this.A00;
                int i8 = C3386LsE.A07;
                return c3386LsE2.A04;
            case 74:
                function0 = ((C3415Lsh) this.A00).A04;
                function0.invoke();
                return Unit.INSTANCE;
            case 75:
                C3415Lsh c3415Lsh = (C3415Lsh) this.A00;
                List list4 = c3415Lsh.A02;
                AudienceType audienceType = c3415Lsh.A00;
                String str3 = c3415Lsh.A01;
                csz.A0q(list4, 0);
                Iterator it = list4.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        AudiencePickerRow audiencePickerRow = (AudiencePickerRow) next;
                        if (audiencePickerRow.A02 == 0Rv.A00 && Rf6.A00(audiencePickerRow, audienceType, str3)) {
                            List listAsList = Arrays.asList(AudienceType.A05, AudienceType.A02);
                            AudienceSelection audienceSelection = audiencePickerRow.A01;
                            if (!QJb.A1f(listAsList, audienceSelection != null ? audienceSelection.A00 : null)) {
                            }
                        }
                    } else {
                        next = null;
                    }
                }
                ArrayList arrayListA0z3 = 001.A0z();
                for (Object obj7 : list4) {
                    AudienceSelection audienceSelection2 = ((AudiencePickerRow) obj7).A01;
                    if ((audienceSelection2 != null ? audienceSelection2.A00 : null) == AudienceType.A05) {
                        arrayListA0z3.add(obj7);
                    }
                }
                ArrayList arrayListA0z4 = 001.A0z();
                for (Object obj8 : list4) {
                    AudienceSelection audienceSelection3 = ((AudiencePickerRow) obj8).A01;
                    if ((audienceSelection3 != null ? audienceSelection3.A00 : null) == AudienceType.A02) {
                        arrayListA0z4.add(obj8);
                    }
                }
                ArrayList arrayListA1D = QJb.A1D(arrayListA0z4, arrayListA0z3);
                if (next != null) {
                    A0z = Collections.singletonList(next);
                } else {
                    A0z = 001.A0z();
                    for (Object obj9 : list4) {
                        if (((AudiencePickerRow) obj9).A02 == 0Rv.A0C) {
                            A0z.add(obj9);
                        }
                    }
                }
                return QJb.A1D((Iterable) A0z, arrayListA1D);
            case 76:
                Object objInvoke = ((Function0) this.A00).invoke();
                int iA00 = 001.A00(objInvoke);
                obj2 = objInvoke;
                if (iA00 == -1) {
                    return null;
                }
                return obj2;
            case 77:
                ((LithoView) this.A00).A13((ComponentTree) null);
                return Unit.INSTANCE;
            case 78:
                return Boolean.valueOf(((C3441Lt7) this.A00).A07);
            case 79:
                MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet = (MetaAiThreadSummaryBottomSheet) this.A00;
                Gq9 gq12 = MigBottomSheetDialogFragment.A00;
                return ((5Ji) 1DJ.A04(((BaseMigBottomSheetDialogFragment) metaAiThreadSummaryBottomSheet).fbUserSession, 98712)).A00(HqA.A0S(metaAiThreadSummaryBottomSheet.A08));
            case 83:
                Parcelable parcelable = ((Fragment) this.A00).requireArguments().getParcelable(18j.A00(281));
                if (parcelable != null) {
                    return parcelable;
                }
                throw 001.A0P();
            case 84:
                r3 = (MetaAiThreadSummaryBottomSheet) this.A00;
                ((Hqk) 18k.A0n(r3.A05)).A00(r3.requireContext(), 2132023813);
                r3.A1O();
                return Unit.INSTANCE;
            case 85:
                MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet2 = (MetaAiThreadSummaryBottomSheet) this.A00;
                Context applicationContext = metaAiThreadSummaryBottomSheet2.requireContext().getApplicationContext();
                csz.A0t(applicationContext, "null cannot be cast to non-null type android.app.Application");
                Application application2 = (Application) applicationContext;
                FbUserSession fbUserSession4 = ((BaseMigBottomSheetDialogFragment) metaAiThreadSummaryBottomSheet2).fbUserSession;
                Gq9 gq13 = MigBottomSheetDialogFragment.A00;
                ThreadKey threadKeyA0S = HqA.A0S(metaAiThreadSummaryBottomSheet2.A08);
                long j6 = metaAiThreadSummaryBottomSheet2.requireArguments().getLong(18j.A00(1219));
                int i9 = metaAiThreadSummaryBottomSheet2.requireArguments().getInt(18j.A00(1380));
                String string2 = metaAiThreadSummaryBottomSheet2.requireArguments().getString(18j.A00(1185));
                if (string2 == null) {
                    throw 001.A0Q("creationSessionId is required - ensure MsgrMetaAiThreadSummaryLauncher is used");
                }
                C1617L7k c1617L7kA07 = A04(metaAiThreadSummaryBottomSheet2, 84);
                csz.A0o(fbUserSession4);
                csz.A0f(threadKeyA0S);
                C5510Mr3 c5510Mr3 = new C5510Mr3();
                c5510Mr3.A02 = application2;
                c5510Mr3.A03 = fbUserSession4;
                c5510Mr3.A04 = threadKeyA0S;
                c5510Mr3.A01 = j6;
                c5510Mr3.A00 = i9;
                c5510Mr3.A05 = string2;
                c5510Mr3.A06 = c1617L7kA07;
                obj3 = c5510Mr3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj3;
            case 86:
                LDP ldp = (LDP) this.A00;
                long j7 = ldp.A01;
                if ((j7 == 2 || j7 == 4) && !ldp.A07.A1G() && (((5ra) ldp.A05.DRE()).A00() == 0Rv.A01 || ((5ra) ldp.A05.DRE()).A00() == 0Rv.A0C)) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 87:
                190.A03(98933);
                LDP ldp2 = (LDP) this.A00;
                ThreadKey threadKey3 = ldp2.A07;
                long jA13 = threadKey3.A13();
                long j8 = ldp2.A01;
                long jA02 = 5ga.A00.A02(threadKey3);
                boolean zA1G = threadKey3.A1G();
                if (zA1G) {
                    z2 = 18k.A1Y(AbstractC1600L6t.A0U(ldp2.A05), 72339459859417416L) ? false : true;
                }
                return new 5ru(jA13, j8, zA1G, z2, jA02);
            case 88:
                LDP ldp3 = (LDP) this.A00;
                Application application3 = ldp3.A02;
                FbUserSession fbUserSession5 = ldp3.A03;
                C5235MkF c5235MkFA0k = AbstractC1601L6u.A0k(ldp3);
                csz.A0a(c5235MkFA0k);
                ThreadKey threadKey4 = ldp3.A07;
                String strA00 = 5ly.A00(ldp3.A04.DRE());
                String str4 = ldp3.A0A;
                long j9 = ldp3.A01;
                18m.A1B(application3, fbUserSession5, threadKey4);
                csz.A0i(str4);
                MetaAiThreadSummaryRepository metaAiThreadSummaryRepository = new MetaAiThreadSummaryRepository();
                metaAiThreadSummaryRepository.A01 = application3;
                metaAiThreadSummaryRepository.A02 = fbUserSession5;
                metaAiThreadSummaryRepository.A08 = c5235MkFA0k;
                metaAiThreadSummaryRepository.A06 = threadKey4;
                metaAiThreadSummaryRepository.A0A = strA00;
                metaAiThreadSummaryRepository.A09 = str4;
                metaAiThreadSummaryRepository.A00 = j9;
                metaAiThreadSummaryRepository.A05 = HqD.A0S();
                metaAiThreadSummaryRepository.A04 = 1DJ.A01(fbUserSession5, 98770);
                metaAiThreadSummaryRepository.A03 = 1DJ.A01(fbUserSession5, 65536);
                metaAiThreadSummaryRepository.A07 = USr.A00();
                Integer num3 = 0Rv.A0C;
                metaAiThreadSummaryRepository.A0B = A02(num3, metaAiThreadSummaryRepository, 89);
                metaAiThreadSummaryRepository.A0C = A02(num3, metaAiThreadSummaryRepository, 90);
                metaAiThreadSummaryRepository.A0D = A02(num3, metaAiThreadSummaryRepository, 91);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return metaAiThreadSummaryRepository;
            case 89:
                MetaAiThreadSummaryRepository metaAiThreadSummaryRepository2 = (MetaAiThreadSummaryRepository) this.A00;
                fbUserSession = metaAiThreadSummaryRepository2.A02;
                r4 = (5ra) metaAiThreadSummaryRepository2.A04.DRE();
                csz.A0a(r4);
                threadKey = metaAiThreadSummaryRepository2.A06;
                j = metaAiThreadSummaryRepository2.A00;
                return new MetaAiThreadSummaryDatabaseHelper(fbUserSession, threadKey, r4, j);
            case 90:
                MetaAiThreadSummaryRepository metaAiThreadSummaryRepository3 = (MetaAiThreadSummaryRepository) this.A00;
                application = metaAiThreadSummaryRepository3.A01;
                fbUserSession2 = metaAiThreadSummaryRepository3.A02;
                r5 = (5ra) metaAiThreadSummaryRepository3.A04.DRE();
                csz.A0a(r5);
                str = metaAiThreadSummaryRepository3.A09;
                j2 = metaAiThreadSummaryRepository3.A00;
                return new C5325MmU(application, fbUserSession2, r5, str, j2);
            case 91:
                MetaAiThreadSummaryRepository metaAiThreadSummaryRepository4 = (MetaAiThreadSummaryRepository) this.A00;
                ThreadKey threadKey5 = metaAiThreadSummaryRepository4.A06;
                FbUserSession fbUserSession6 = metaAiThreadSummaryRepository4.A02;
                csz.A0n(threadKey5);
                csz.A0o(fbUserSession6);
                MKN mkn = new MKN();
                mkn.A01 = threadKey5;
                mkn.A00 = fbUserSession6;
                obj3 = mkn;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj3;
            case 92:
                MetaAiThreadSummarySingletonRepository metaAiThreadSummarySingletonRepository = (MetaAiThreadSummarySingletonRepository) this.A00;
                fbUserSession = metaAiThreadSummarySingletonRepository.A02;
                r4 = (5ra) metaAiThreadSummarySingletonRepository.A04.DRE();
                csz.A0a(r4);
                threadKey = metaAiThreadSummarySingletonRepository.A06;
                j = metaAiThreadSummarySingletonRepository.A00;
                return new MetaAiThreadSummaryDatabaseHelper(fbUserSession, threadKey, r4, j);
            case 93:
                MetaAiThreadSummarySingletonRepository metaAiThreadSummarySingletonRepository2 = (MetaAiThreadSummarySingletonRepository) this.A00;
                application = metaAiThreadSummarySingletonRepository2.A01;
                fbUserSession2 = metaAiThreadSummarySingletonRepository2.A02;
                r5 = (5ra) metaAiThreadSummarySingletonRepository2.A04.DRE();
                csz.A0a(r5);
                str = metaAiThreadSummarySingletonRepository2.A09;
                j2 = metaAiThreadSummarySingletonRepository2.A00;
                return new C5325MmU(application, fbUserSession2, r5, str, j2);
            case 94:
                MetaAiThreadSummarySingletonRepository metaAiThreadSummarySingletonRepository3 = (MetaAiThreadSummarySingletonRepository) this.A00;
                ThreadKey threadKey6 = metaAiThreadSummarySingletonRepository3.A06;
                FbUserSession fbUserSession7 = metaAiThreadSummarySingletonRepository3.A02;
                csz.A0n(threadKey6);
                csz.A0o(fbUserSession7);
                MKN mkn2 = new MKN();
                mkn2.A01 = threadKey6;
                mkn2.A00 = fbUserSession7;
                obj3 = mkn2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj3;
            case 95:
                return NumberFormat.getIntegerInstance(((C3596Lvd) this.A00).A02);
            case 96:
                C3628LwA c3628LwA = (C3628LwA) this.A00;
                List list5 = c3628LwA.A06;
                ArrayList arrayListA0z5 = 001.A0z();
                for (Object obj10 : list5) {
                    if (AbstractC5299Mlt.A03((C2444LcB) obj10, c3628LwA.A03)) {
                        arrayListA0z5.add(obj10);
                    }
                }
                ArrayList arrayListA0z6 = 001.A0z();
                for (Object obj11 : arrayListA0z5) {
                    if (((C2444LcB) obj11).A01 == U9P.A03) {
                        arrayListA0z6.add(obj11);
                    }
                }
                ArrayList arrayListA01 = AbstractC5299Mlt.A01(arrayListA0z6);
                ArrayList arrayListA0z7 = 001.A0z();
                for (Object obj12 : arrayListA0z5) {
                    if (((C2444LcB) obj12).A01 == U9P.A04) {
                        arrayListA0z7.add(obj12);
                    }
                }
                return 02y.A00(arrayListA01, arrayListA0z7);
            case 97:
                List list6 = ((C3628LwA) this.A00).A06;
                ArrayList arrayListA02 = 39B.A02(list6);
                Iterator it2 = list6.iterator();
                while (it2.hasNext()) {
                    arrayListA02.add(((C2444LcB) it2.next()).A02);
                }
                Object objA12 = QJb.A12(QJb.A1K(arrayListA02));
                return objA12 == null ? U6T.A02 : objA12;
            case 98:
                return ((C3628LwA) this.A00).A03;
            case 99:
                C3628LwA c3628LwA2 = (C3628LwA) this.A00;
                List list7 = c3628LwA2.A07;
                arrayListA0z = 001.A0z();
                for (Object obj13 : list7) {
                    if (AbstractC4481MRg.A00((C2453LcK) obj13, c3628LwA2.A03)) {
                        arrayListA0z.add(obj13);
                    }
                }
                return arrayListA0z;
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                C3552Luv c3552Luv = (C3552Luv) this.A00;
                CallerContext callerContext = C3552Luv.A08;
                long j10 = c3552Luv.A00.A00;
                if (j10 <= 0) {
                    return null;
                }
                Date dateA0q = Dhi.A0q(j10);
                return 02y.A00(AbstractC1602L6v.A17("EEEE, MMM d", dateA0q, c3552Luv.A02), AbstractC1602L6v.A17("h:mm a", dateA0q, c3552Luv.A02));
            case 101:
                Number number = (Number) this.A00;
                if (number == null) {
                    return null;
                }
                GradientDrawable gradientDrawableA07 = Fv4.A07(number.intValue());
                gradientDrawableA07.setCornerRadius(1000.0f);
                return gradientDrawableA07;
            case 102:
                C3103Lnf c3103Lnf = (C3103Lnf) this.A00;
                if (c3103Lnf.A08 != null) {
                    return null;
                }
                String str5 = c3103Lnf.A06;
                String str6 = c3103Lnf.A07;
                if (str5 == null || QJX.A19(str5)) {
                    return null;
                }
                Integer numValueOf = null;
                if (str6 != null && !QJX.A19(str6)) {
                    try {
                        numValueOf = Integer.valueOf(MaterialYouTheme.parseColor(str6));
                        break;
                    } catch (IllegalArgumentException unused) {
                    }
                }
                return Integer.valueOf(numValueOf != null ? 1xk.A06(numValueOf.intValue(), 255) : -9408400);
            case 103:
                return NumberFormat.getIntegerInstance(((C3546Lup) this.A00).A02);
            case 104:
                return Fv3.A08(((C2936Lky) this.A00).A02.FZ9(1gz.A0H));
            case 105:
                C3104Lng c3104Lng = (C3104Lng) this.A00;
                GradientDrawable gradientDrawableA010 = Fv3.A09();
                Fv4.A0x(gradientDrawableA010, 1gz.A0F, c3104Lng.A02);
                f = 90.0f;
                gradientDrawable = gradientDrawableA010;
                gradientDrawable.setCornerRadius(f);
                obj2 = gradientDrawable;
                return obj2;
            case 106:
                ((C5401Mnl) this.A00).A02 = true;
                return 190.A03(196702);
            case 107:
                2Gk r10 = (2Gk) this.A00;
                csz.A0n(r10);
                return Integer.valueOf(r10.A0D.A0E.A07(2131492903));
            case 108:
                return 18m.A0O((5yS) this.A00, 72339545761713211L);
            case 109:
                BaseMountingView parent = ((View) this.A00).getParent();
                while (true) {
                    if (parent == null) {
                        view = null;
                    } else if (parent instanceof LithoView) {
                        view = (View) parent;
                    } else {
                        parent = parent.getParent();
                    }
                }
                BaseMountingView baseMountingView = (BaseMountingView) view;
                if (baseMountingView != null) {
                    baseMountingView.EL6(1uS.A02);
                }
                return Unit.INSTANCE;
            case 110:
                ((2np) this.A00).A01();
                return null;
            case 111:
                return new C4690MZx((Handler) 190.A03(16394), L8W.A03(this.A00, 122), 500L);
            case 112:
                C3532Lub c3532Lub = (C3532Lub) this.A00;
                List list8 = c3532Lub.A03;
                ArrayList arrayListA03 = 39B.A02(list8);
                Iterator it3 = list8.iterator();
                while (it3.hasNext()) {
                    it3.next();
                    arrayListA03.add(new 1PX(Integer.valueOf(c3532Lub.A01.Cyd())));
                }
                return arrayListA03;
            case 113:
                RecyclerView recyclerView = (RecyclerView) Fv4.A0k(this.A00);
                if (recyclerView != null && (list = recyclerView.A0R) != null) {
                    list.clear();
                }
                return Unit.INSTANCE;
            case 114:
                C1790LFh c1790LFh = ((Iyw) this.A00).A09.A00;
                boolean z3 = c1790LFh.A0N == null || ((num2 = c1790LFh.A0N) != null && num2.intValue() == 0);
                MsgrQuicksnapAudienceList msgrQuicksnapAudienceListA01 = z3 ? null : R6J.A01();
                FbUserSession fbUserSession8 = c1790LFh.A06;
                if (fbUserSession8 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                0YG r11 = 18l.A0E(c1790LFh);
                boolean z4 = c1790LFh.A0Q;
                QJa qJa = QJa.A00;
                R4b r4b = R4b.A02;
                if (c1790LFh.A0F) {
                    FbUserSession fbUserSession9 = c1790LFh.A06;
                    if (fbUserSession9 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    str2 = ((C5332Mmc) 1DJ.A06(fbUserSession9, 131423)).A02;
                } else {
                    str2 = null;
                }
                MsgrQuicksnapAudiencePickerFragment.A06(r11, c1790LFh.A0F ? 7Hn.A0S : null, fbUserSession8, r4b, 6V4.A02, msgrQuicksnapAudienceListA01, str2, (String) null, qJa, z3, z4, false);
                return Unit.INSTANCE;
            case 115:
                190.A03(213721);
                return new NotesCreationScreenInfoManager(((NotesSettingsCreationController) this.A00).A04);
            case 116:
                C1790LFh c1790LFh2 = (C1790LFh) this.A00;
                if (c1790LFh2.A0F && c1790LFh2.A0P) {
                    FbUserSession fbUserSession10 = c1790LFh2.A06;
                    if (fbUserSession10 == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    C5332Mmc c5332Mmc = (C5332Mmc) 1DJ.A06(fbUserSession10, 131423);
                    Integer num4 = c1790LFh2.A0O;
                    boolean z5 = c1790LFh2.A0Q;
                    String str7 = c5332Mmc.A02;
                    if (str7 != null && !c5332Mmc.A03) {
                        0K2 r12 = C5332Mmc.A00(c5332Mmc);
                        if (r12.isSampled()) {
                            c5332Mmc.A03 = true;
                            r12.A7o(EnumC4238MHn.CF_AUDIENCE_OPTION_IMPRESSION, "event");
                            r12.A7o(MHX.STATUS_AUDIENCE_SETTINGS, "surface");
                            ANR.A1B(r12, str7);
                            if (num4 != null && (iIntValue = num4.intValue()) >= 0) {
                                r12.A8Y("num_of_close_friends", Long.valueOf(iIntValue));
                                r12.A7P("is_create", Boolean.valueOf(iIntValue == 0 && !z5));
                            }
                            r12.EAs();
                        }
                    }
                }
                return Unit.INSTANCE;
            case 117:
            case 147:
                r3 = (09m) this.A00;
                r3.A1O();
                return Unit.INSTANCE;
            case 118:
                Object obj14 = this.A00;
                csz.A0n(obj14);
                C5813Mvx c5813Mvx = new C5813Mvx();
                c5813Mvx.A00 = 18k.A10(obj14);
                obj3 = c5813Mvx;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj3;
            case 119:
                190.A03(98853);
                if (((L9j) this.A00).A04 == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                if (18k.A1Y(1B2.A06(), 72339876472754588L)) {
                    return 190.A03(100213);
                }
                return null;
            case 120:
                FbUserSession fbUserSession11 = ((L9j) this.A00).A04;
                if (fbUserSession11 != null) {
                    return 1DJ.A06(fbUserSession11, 98896);
                }
                18k.A1I();
                throw 0S4.createAndThrow();
            case 121:
            case 126:
                ((L9j) this.A00).A1j();
                return Unit.INSTANCE;
            case 122:
            case 127:
                function0 = ((L9j) this.A00).A0J;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 123:
            case 128:
                function0 = ((L9j) this.A00).A0K;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 124:
                C5045Mfw c5045Mfw = ((L9j) this.A00).A0E;
                if (c5045Mfw != null && c5045Mfw.A0D && !c5045Mfw.A0E && (i2 = c5045Mfw.A00 - 1) >= 0) {
                    C5045Mfw.A01(c5045Mfw, i2);
                }
                return Unit.INSTANCE;
            case 125:
            case 130:
                C5045Mfw c5045Mfw2 = ((L9j) this.A00).A0E;
                if (c5045Mfw2 != null && c5045Mfw2.A0D) {
                    C5045Mfw.A00(c5045Mfw2);
                }
                return Unit.INSTANCE;
            case 129:
                190.A03(98853);
                if (((L9j) this.A00).A04 != null) {
                    return 18m.A0O(1B2.A06(), 72339876478783938L);
                }
                18k.A1I();
                throw 0S4.createAndThrow();
            case 131:
                L9j l9j = (L9j) ((Reference) this.A00).get();
                if (l9j != null) {
                    FbUserSession fbUserSession12 = l9j.A04;
                    if (fbUserSession12 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    NotesRepository notesRepository = (NotesRepository) 1DJ.A06(fbUserSession12, 98896);
                    FbUserSessionImpl fbUserSessionImpl = l9j.A04;
                    if (fbUserSessionImpl == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    Note noteCQr = notesRepository.CQr(Skh.A1S(fbUserSessionImpl.A02));
                    if (noteCQr != null) {
                        2Sn r13 = 4HX.A0N();
                        FbUserSessionImpl fbUserSessionImpl2 = l9j.A04;
                        if (fbUserSessionImpl2 == null) {
                            csz.A0x("fbUserSession");
                            throw 0S4.createAndThrow();
                        }
                        UserKey userKeyA01 = UserKey.A01(fbUserSessionImpl2.A02);
                        View view2 = ((Fragment) l9j).mView;
                        if (view2 != null) {
                            InputMethodManager inputMethodManager = l9j.A01;
                            if (inputMethodManager == null) {
                                AbstractC1600L6t.A1G();
                                throw 0S4.createAndThrow();
                            }
                            Fv7.A19(view2, inputMethodManager);
                        }
                        FbUserSession fbUserSession13 = l9j.A04;
                        if (fbUserSession13 == null) {
                            csz.A0x("fbUserSession");
                            throw 0S4.createAndThrow();
                        }
                        r13.A00(l9j.requireContext(), fbUserSession13, userKeyA01).A03(new KKY(noteCQr, l9j, 5));
                    } else {
                        L9j.A08(l9j);
                    }
                }
                return Unit.INSTANCE;
            case 132:
                ((Timer) Fv4.A0k(this.A00)).cancel();
                return Unit.INSTANCE;
            case 133:
                C3492Ltw c3492Ltw = (C3492Ltw) this.A00;
                4ax r14 = c3492Ltw.A08;
                GDF gdf = c3492Ltw.A09;
                8eU r15 = gdf.A03;
                Integer num5 = gdf.A0A;
                UAF uaf = gdf.A04;
                boolean z6 = gdf.A0C;
                long j11 = c3492Ltw.A06.A05;
                long jA0H = AbstractC1602L6v.A0H(gdf);
                long j12 = c3492Ltw.A06.A07;
                2bM r16 = 2bM.A09;
                2bQ r17 = 2bQ.A16;
                2lG r18 = 2lG.A27;
                GDF gdf2 = c3492Ltw.A09;
                4ax.A06(r18, r15, r16, uaf, r17, gdf2.A00(), r14, num5, gdf2.A00, j11, jA0H, j12, z6, gdf2.A0B);
                return Unit.INSTANCE;
            case 134:
                C3492Ltw c3492Ltw2 = (C3492Ltw) this.A00;
                c3492Ltw2.A0A.EJg(2bM.A09, c3492Ltw2.A09.A08);
                return Unit.INSTANCE;
            case 135:
                StatusViewerBottomSheet statusViewerBottomSheet = (StatusViewerBottomSheet) this.A00;
                1cg r19 = BaseMigBottomSheetDialogFragment.A00;
                if (!statusViewerBottomSheet.A0C) {
                    statusViewerBottomSheet.A0C = true;
                    4ax r20 = statusViewerBottomSheet.A07;
                    if (r20 == null) {
                        AbstractC1600L6t.A1C();
                        throw 0S4.createAndThrow();
                    }
                    GDF gdf3 = statusViewerBottomSheet.A08;
                    if (gdf3 == null) {
                        csz.A0x("consumptionViewDataModel");
                        throw 0S4.createAndThrow();
                    }
                    8eU r21 = gdf3.A03;
                    Integer num6 = 0Rv.A00;
                    UAF uaf2 = gdf3.A04;
                    Note note = statusViewerBottomSheet.A06;
                    if (note == null) {
                        csz.A0x("note");
                        throw 0S4.createAndThrow();
                    }
                    long j13 = note.A05;
                    long jA0H2 = AbstractC1602L6v.A0H(gdf3);
                    Note note2 = statusViewerBottomSheet.A06;
                    if (note2 == null) {
                        csz.A0x("note");
                        throw 0S4.createAndThrow();
                    }
                    long j14 = note2.A07;
                    GDF gdf4 = statusViewerBottomSheet.A08;
                    if (gdf4 == null) {
                        csz.A0x("consumptionViewDataModel");
                        throw 0S4.createAndThrow();
                    }
                    4ax.A07(r21, uaf2, 2bQ.A0X, gdf4.A00(), r20, (C2407LbU) null, num6, gdf4.A00, j13, jA0H2, j14, false, gdf4.A0B, false);
                }
                return Unit.INSTANCE;
            case 136:
                190.A03(100286);
                return new Hsi(((C5045Mfw) this.A00).A01);
            case 137:
                C4336MLh c4336MLh = (C4336MLh) this.A00;
                Runnable runnable = c4336MLh.A05;
                if (runnable != null) {
                    c4336MLh.A07 = true;
                    c4336MLh.A00 += SystemClock.elapsedRealtime() - c4336MLh.A02;
                    c4336MLh.A03.removeCallbacks(runnable);
                    c4336MLh.A05 = null;
                }
                return Unit.INSTANCE;
            case 138:
                C4336MLh c4336MLh2 = (C4336MLh) this.A00;
                if (c4336MLh2.A07) {
                    c4336MLh2.A07 = false;
                    c4336MLh2.A02 = SystemClock.elapsedRealtime();
                    RunnableC6261N8o runnableC6261N8o = new RunnableC6261N8o(c4336MLh2);
                    c4336MLh2.A05 = runnableC6261N8o;
                    c4336MLh2.A03.post(runnableC6261N8o);
                }
                return Unit.INSTANCE;
            case 139:
                C4336MLh c4336MLh3 = (C4336MLh) this.A00;
                long j15 = c4336MLh3.A02;
                return Long.valueOf(j15 == 0 ? c4336MLh3.A00 : c4336MLh3.A00 + (SystemClock.elapsedRealtime() - j15));
            case 140:
                C3043Lmh c3043Lmh = (C3043Lmh) this.A00;
                long j16 = c3043Lmh.A01;
                Function0 function4 = c3043Lmh.A03;
                C4336MLh c4336MLh4 = new C4336MLh();
                c4336MLh4.A01 = j16;
                c4336MLh4.A06 = function4;
                c4336MLh4.A03 = 001.A07();
                obj3 = c4336MLh4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj3;
            case 141:
                return 1DJ.A06((InterfaceC6707NSb) this.A00, 115865);
            case 142:
                Context context = (Context) this.A00;
                5j7 r22 = new 5j7(context);
                r22.A0B(context.getString(2132033215));
                r22.setCancelable(false);
                r22.A03 = 0;
                r22.A0C(true);
                return r22;
            case 143:
                18l.A1V(true, ((C3119Lnv) this.A00).A08);
                return Unit.INSTANCE;
            case 144:
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment2 = (BaseMigBottomSheetDialogFragment) this.A00;
                C4496MRw c4496MRw = NotePromptActionSheetFragment.A01;
                return 1DJ.A01(baseMigBottomSheetDialogFragment2.fbUserSession, 131103);
            case 145:
                FbUserSession fbUserSession14 = ((LFU) this.A00).A00;
                if (fbUserSession14 != null) {
                    return 1DJ.A01(fbUserSession14, 131103);
                }
                18k.A1I();
                throw 0S4.createAndThrow();
            case 146:
                LFU lfu = (LFU) this.A00;
                NotePromptPaginationInfo notePromptPaginationInfo = lfu.A02;
                if (notePromptPaginationInfo != null && notePromptPaginationInfo.A01) {
                    LFU.A03(lfu, notePromptPaginationInfo.A00);
                }
                return Unit.INSTANCE;
            case 148:
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment3 = (BaseMigBottomSheetDialogFragment) this.A00;
                Gq9 gq14 = MigBottomSheetDialogFragment.A00;
                return 1DJ.A01(baseMigBottomSheetDialogFragment3.fbUserSession, 131103);
            case 149:
                return 1DJ.A01(((C4720MaY) this.A00).A06, 131103);
            case 150:
                5j7 r23 = new 5j7(((C4703MaF) this.A00).A00);
                r23.A0C(true);
                r23.A03 = 0;
                r23.A0B(r23.getContext().getString(2132033216));
                r23.setCancelable(false);
                return r23;
            case 151:
                return 1DJ.A01(((C4703MaF) this.A00).A03, 131103);
            case 152:
                2np r24 = (2np) this.A00;
                1Pm.A00();
                animator = (Animator) r24.A00;
                if (animator != null) {
                    animator.cancel();
                }
                return Unit.INSTANCE;
            case 153:
                ((C3135LoB) this.A00).A04.EMP();
                return Unit.INSTANCE;
            case 154:
                ((C3135LoB) this.A00).A04.F0q();
                return Unit.INSTANCE;
            case 155:
                190.A03(100205);
                fragment = (LFX) this.A00;
                fbUserSession3 = fragment.A00;
                if (fbUserSession3 == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                return new NotesReactionsManager(fbUserSession3, fragment.requireContext());
            case 156:
            case 162:
                SelfStatusViewerBottomSheet selfStatusViewerBottomSheet = (SelfStatusViewerBottomSheet) this.A00;
                1cg r25 = BaseMigBottomSheetDialogFragment.A00;
                selfStatusViewerBottomSheet.A0F.ELy();
                return Unit.INSTANCE;
            case 157:
            case 163:
                SelfStatusViewerBottomSheet selfStatusViewerBottomSheet2 = (SelfStatusViewerBottomSheet) this.A00;
                1cg r26 = BaseMigBottomSheetDialogFragment.A00;
                selfStatusViewerBottomSheet2.A0F.EMP();
                return Unit.INSTANCE;
            case 158:
            case 160:
            case 164:
            case 166:
            default:
                SelfStatusViewerBottomSheet selfStatusViewerBottomSheet3 = (SelfStatusViewerBottomSheet) this.A00;
                1cg r27 = BaseMigBottomSheetDialogFragment.A00;
                selfStatusViewerBottomSheet3.A0F.F0q();
                return Unit.INSTANCE;
            case 159:
            case 165:
                SelfStatusViewerBottomSheet selfStatusViewerBottomSheet4 = (SelfStatusViewerBottomSheet) this.A00;
                MontageBucketPreview montageBucketPreview = selfStatusViewerBottomSheet4.A03;
                if (montageBucketPreview != null && (function1 = selfStatusViewerBottomSheet4.A0C) != null) {
                    selfStatusViewerBottomSheet4.A1O();
                    function1.invoke(montageBucketPreview);
                }
                return Unit.INSTANCE;
            case 161:
                190.A03(100205);
                fragment = (SelfStatusViewerBottomSheet) this.A00;
                1cg r28 = BaseMigBottomSheetDialogFragment.A00;
                fbUserSession3 = fragment.A01;
                if (fbUserSession3 == null) {
                    AbstractC1600L6t.A1D();
                    throw 0S4.createAndThrow();
                }
                return new NotesReactionsManager(fbUserSession3, fragment.requireContext());
            case 167:
                190.A03(100205);
                fragment = (LFV) this.A00;
                fbUserSession3 = fragment.A00;
                if (fbUserSession3 == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                return new NotesReactionsManager(fbUserSession3, fragment.requireContext());
            case 168:
                NotesCreationFragment notesCreationFragment = (NotesCreationFragment) this.A00;
                if (NotesCreationFragment.A0g(notesCreationFragment)) {
                    NotesCreationFragment.A0Q(notesCreationFragment);
                }
                C2524Lds c2524Lds = notesCreationFragment.A0D;
                if (c2524Lds == null) {
                    AbstractC1600L6t.A1E();
                    throw 0S4.createAndThrow();
                }
                NotesCreationFragment.A0K(C2524Lds.A03(c2524Lds, null, null, null, null, null, 49151, false, false, false, NotesCreationFragment.A0g(notesCreationFragment)), notesCreationFragment);
                return Unit.INSTANCE;
            case 169:
                NotesCreationFragment.A0W((NotesCreationFragment) this.A00);
                return Unit.INSTANCE;
        }
    }
}
