package X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelLazy;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.ComponentHost;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.common.model.ResourceCoroutineExtKt;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudiencePickerRow;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceSelection;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceType;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.mentions.NotesMentionsController;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.presence.note.settings.ui.NotesSettingsCreationController;
import com.facebook.presence.note.ui.shared.NotesNuxStatusManager;
import com.facebook.presence.status.common.bubble.color.StatusColorPalette;
import com.facebook.presence.status.creation.composer.fragment.StatusComposerFragment$prefetchActionButtonIcons$$inlined$CoroutineExceptionHandler$1;
import com.facebook.presence.status.creation.composer.fragment.StatusComposerFragment$prefetchProfilePhoto$$inlined$CoroutineExceptionHandler$1;
import com.facebook.presence.status.creation.composer.fragment.StatusComposerFragmentConfig;
import com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel;
import com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel$addPrefilledPhotos$2;
import com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel$createStatus$1;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.data.model.StatusElementType;
import com.facebook.presence.status.data.selfstatuses.repository.SelfStatusesRepositoryImpl;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LFi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1791LFi extends 38y implements 5o5 {
    public Context A00;
    public ViewTreeObserver.OnGlobalLayoutListener A01;
    public ViewTreeObserver.OnWindowFocusChangeListener A02;
    public ViewTreeObserver A03;
    public InputMethodManager A04;
    public FrameLayout A05;
    public FbUserSession A06;
    public LithoView A07;
    public LithoView A08;
    public C2524Lds A09;
    public NotesSettingsCreationController A0A;
    public MKH A0B;
    public StatusComposerFragmentConfig A0C;
    public Boolean A0D;
    public Runnable A0E;
    public Function0 A0F;
    public Function1 A0G;
    public 5Jf A0H;
    public 5Jf A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public long A0Q;
    public 5KX A0R;
    public 1ON A0S;
    public C5421Mpc A0T;
    public C5484Mqd A0U;
    public C4689MZw A0V;
    public boolean A0W;
    public final Rect A0X;
    public final 19I A0Y;
    public final 19I A0Z;
    public final 19I A0c;
    public final 19I A0e;
    public final 19I A0i;
    public final 19I A0k;
    public final MYX A0o;
    public final 0V3 A0q;
    public final 0V3 A0r;
    public final 0V3 A0s;
    public final 0V3 A0t;
    public final C5028Mff A0u;
    public final 0V3 A0w;
    public static final String __redex_internal_original_name = "StatusComposerFragment";
    public static final CallerContext A0x = CallerContext.A0A(__redex_internal_original_name);
    public static final 2Qp A0y = Fv3.A0J(new 2Qr(2Qp.A0i), 8f6.A05);
    public final java.util.Map A0p = 18k.A13();
    public final 19I A0m = 19h.A00(149384);
    public final 19I A0l = 19h.A00(247559);
    public final MX2 A0v = new MX2();
    public final 19I A0j = 19h.A00(247561);
    public final 19I A0d = 19h.A00(213749);
    public final 19I A0n = 19h.A00(213750);
    public final 19I A0b = 19h.A00(131417);
    public final 19I A0g = 19h.A00(131433);
    public final 19I A0a = 19h.A00(213745);
    public final 19I A0f = 19h.A00(131434);
    public final 19I A0h = 19H.A00(165492);

    public C1791LFi() {
        C6559NMh c6559NMhA02 = C6559NMh.A02(this, 80);
        C6559NMh c6559NMhA03 = C6559NMh.A02(this, 88);
        Integer num = 0Rv.A0C;
        0V3 r3 = C6559NMh.A01(num, c6559NMhA03, 89);
        this.A0q = HqM.A00(r3, C6559NMh.A02(r3, 90), c6559NMhA02, 18k.A1D(QSE.class), 142);
        this.A0Z = 19H.A00(16420);
        this.A0r = C6559NMh.A01(num, this, 83);
        this.A0t = C6559NMh.A01(num, this, 95);
        this.A0i = 19h.A00(131421);
        this.A0u = new C5028Mff();
        0V3 r6 = C6559NMh.A01(num, C6559NMh.A02(this, 91), 92);
        this.A0w = new ViewModelLazy(18k.A1D(StatusComposerViewModel.class), C6559NMh.A02(r6, 93), new HqM(r6, this, 140), new HqM(r6, 143));
        C6559NMh c6559NMhA04 = C6559NMh.A02(this, 94);
        0V3 r4 = C6559NMh.A01(num, C6559NMh.A02(this, 85), 86);
        this.A0s = HqM.A00(r4, C6559NMh.A02(r4, 87), c6559NMhA04, 18k.A1D(LDF.class), 141);
        this.A0k = 19h.A00(98874);
        this.A0Y = 19h.A00(247560);
        this.A0e = 19H.A00(147715);
        this.A0c = 19H.A00(65598);
        this.A0X = new Rect();
        this.A0o = new MYX();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final MHA A01() throws 0S4, 0Up {
        19I.A0F(this.A0k);
        if (this.A06 == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        0ry r1 = (0ry) 19I.A0F(this.A0e);
        csz.A0q(r1, 1);
        1Dr r0 = 1Dr.A0A;
        csz.A0b(r0);
        MDI mdiA00 = 2OW.A00(r1, r0);
        MS6 ms6 = MS6.$redex_init_class;
        int iOrdinal = mdiA00.ordinal();
        if (iOrdinal == 0) {
            return null;
        }
        if (iOrdinal == 1) {
            return MHA.PRIVACY_PICKER;
        }
        if (iOrdinal == 2) {
            return MHA.AUDIENCE_PILLS;
        }
        throw 18k.A1A();
    }

    public static final 1Pz A02(C1791LFi c1791LFi) {
        StatusElementModel.StatusActivityElementModel statusActivityElementModel;
        StatusElementModel.StatusActivityElementModel statusActivityElementModel2 = AbstractC1602L6v.A0i(c1791LFi).A02;
        if (!(statusActivityElementModel2 instanceof StatusElementModel.StatusActivityElementModel) || (statusActivityElementModel = statusActivityElementModel2) == null) {
            return null;
        }
        return A05(c1791LFi, statusActivityElementModel.A06).A00;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final QmS A03(C1791LFi c1791LFi) throws 0S4 {
        0MK r3 = c1791LFi.A0f.A00;
        Rnc rnc = (Rnc) r3.get();
        FbUserSession fbUserSession = c1791LFi.A06;
        if (fbUserSession == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        R4O r4o = R4O.A04;
        AudienceType audienceTypeA02 = rnc.A02(fbUserSession, r4o);
        if (audienceTypeA02 == null) {
            audienceTypeA02 = AudienceType.A02;
            if (A06(c1791LFi).A02 != NotesAudienceControlType.CLOSE_FRIENDS) {
                audienceTypeA02 = MVF.A00;
            }
        }
        Rnc rnc2 = (Rnc) r3.get();
        FbUserSession fbUserSession2 = c1791LFi.A06;
        if (fbUserSession2 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        return new QmS(audienceTypeA02, MVF.A00, (AudienceType) null, r4o, (Integer) null, rnc2.A03(fbUserSession2, r4o), (String) null, true, true, true, false, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final InterfaceC6666NQl A04(InterfaceC6667NQm interfaceC6667NQm) throws 0Up {
        InterfaceC6666NQl interfaceC6666NQl;
        String str;
        boolean z;
        C5823Mw7 c5823Mw7;
        csz.A0q(interfaceC6667NQm, 0);
        if (!interfaceC6667NQm.equals(C5828MwC.A00) && !interfaceC6667NQm.equals(C5829MwD.A00)) {
            if (interfaceC6667NQm instanceof C2542LeQ) {
                z = ((C2542LeQ) interfaceC6667NQm).A00;
                str = null;
                c5823Mw7 = new C5823Mw7();
                c5823Mw7.A02 = true;
            } else {
                if (!(interfaceC6667NQm instanceof C2543LeR)) {
                    throw 18k.A1A();
                }
                C2543LeR c2543LeR = (C2543LeR) interfaceC6667NQm;
                if (c2543LeR.A00 <= 0 || c2543LeR.A02) {
                    str = c2543LeR.A01;
                    z = c2543LeR.A02;
                    c5823Mw7 = new C5823Mw7();
                    c5823Mw7.A02 = false;
                } else {
                    interfaceC6666NQl = C5825Mw9.A00;
                }
            }
            c5823Mw7.A00 = str;
            c5823Mw7.A01 = z;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c5823Mw7;
        }
        interfaceC6666NQl = C5824Mw8.A00;
        return interfaceC6666NQl;
    }

    public static final C2353Lac A05(C1791LFi c1791LFi, String str) {
        boolean zA1Y;
        List list;
        java.util.Map map = c1791LFi.A0p;
        Object obj = map.get(str);
        Object obj2 = obj;
        if (obj == null) {
            190.A03(148268);
            FbUserSession fbUserSession = c1791LFi.A06;
            Object obj3 = null;
            if (fbUserSession == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            NotesMentionsController notesMentionsController = new NotesMentionsController(fbUserSession);
            FbUserSession fbUserSession2 = c1791LFi.A06;
            if (fbUserSession2 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(c1791LFi);
            if (((0ry) 19I.A0F(c1791LFi.A0e)) == 0ry.A05) {
                19I.A0F(c1791LFi.A0k);
                if (c1791LFi.A06 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                zA1Y = 18k.A1Y(1B2.A06(), 72342728327311420L);
            } else {
                zA1Y = true;
            }
            C5421Mpc c5421Mpc = new C5421Mpc(lifecycleScope, fbUserSession2, zA1Y);
            c5421Mpc.A01 = new C4712MaO(notesMentionsController, c1791LFi, str);
            List list2 = AbstractC1602L6v.A0i(c1791LFi).A07;
            ArrayList arrayListA0z = 001.A0z();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                AbstractC1602L6v.A1U(arrayListA0z, it);
            }
            for (Object obj4 : arrayListA0z) {
                if (csz.areEqual(((StatusElementModel.StatusActivityElementModel) obj4).A06, str)) {
                    obj3 = obj4;
                    break;
                }
            }
            StatusElementModel.StatusActivityElementModel statusActivityElementModel = (StatusElementModel.StatusActivityElementModel) obj3;
            if (statusActivityElementModel != null && (list = statusActivityElementModel.A08) != null) {
                List list3 = notesMentionsController.A03;
                list3.clear();
                list3.addAll(list);
                List list4 = c5421Mpc.A0C;
                list4.clear();
                list4.addAll(list);
                c5421Mpc.A02 = null;
                C4712MaO c4712MaO = c5421Mpc.A01;
                if (c4712MaO != null) {
                    c4712MaO.A00();
                }
            }
            1Pz r0 = new 1Pz();
            csz.A0n(str);
            C2353Lac c2353Lac = new C2353Lac();
            c2353Lac.A03 = str;
            c2353Lac.A00 = r0;
            c2353Lac.A02 = c5421Mpc;
            c2353Lac.A01 = notesMentionsController;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            map.put(str, c2353Lac);
            obj2 = c2353Lac;
        }
        return (C2353Lac) obj2;
    }

    @NeverInline
    public static final StatusComposerViewModel A06(C1791LFi c1791LFi) {
        return (StatusComposerViewModel) c1791LFi.A0w.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0060 A[LOOP:1: B:25:0x004c->B:29:0x0060, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    public static final Integer A07(View view, C1791LFi c1791LFi, String str) {
        ViewGroup viewGroup;
        int childCount;
        Integer numA07;
        int iIntValue;
        TextPaint paint;
        if (!(view instanceof ComponentHost)) {
            if (view instanceof ViewGroup) {
                return null;
            }
            viewGroup = (ViewGroup) view;
            childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                csz.A0a(childAt);
                numA07 = A07(childAt, c1791LFi, str);
                if (numA07 != null) {
                    iIntValue = numA07.intValue();
                }
            }
            return null;
        }
        4uP r5 = (4uP) view;
        int iA0M = r5.A0M();
        for (int i2 = 0; i2 < iA0M; i2++) {
            Object obj = r5.A0N(i2).A05;
            if (obj instanceof 2bW) {
                2bW r1 = (2bW) obj;
                CharSequence charSequence = r1.A0J;
                if (csz.areEqual(charSequence != null ? charSequence.toString() : null, str)) {
                    Layout layout = r1.A0C;
                    if (layout == null || (paint = layout.getPaint()) == null) {
                        return null;
                    }
                    iIntValue = paint.getColor();
                }
            }
        }
        if (view instanceof ViewGroup) {
            return null;
        }
        viewGroup = (ViewGroup) view;
        childCount = viewGroup.getChildCount();
        while (i < childCount) {
            View childAt2 = viewGroup.getChildAt(i);
            csz.A0a(childAt2);
            numA07 = A07(childAt2, c1791LFi, str);
            if (numA07 != null) {
                iIntValue = numA07.intValue();
            }
        }
        return null;
        return Integer.valueOf(iIntValue);
    }

    public static final List A08(C1791LFi c1791LFi) {
        2OW r3 = (2OW) 19I.A0F(c1791LFi.A0k);
        FbUserSession fbUserSession = c1791LFi.A06;
        if (fbUserSession != null) {
            0ry r1 = (0ry) 19I.A0F(c1791LFi.A0e);
            csz.A0o(r1);
            if (r3.A0E(fbUserSession, r1) && r3.A0N(r1) && 2OW.A03(fbUserSession, r1)) {
                1Dr r0 = 1Dr.A09;
                csz.A0b(r0);
                if (2OW.A00(r1, r0) == MDI.AUDIENCE_PILLS) {
                    NotesSettingsCreationController notesSettingsCreationController = c1791LFi.A0A;
                    if (notesSettingsCreationController != null) {
                        return notesSettingsCreationController.A08();
                    }
                    AbstractC1600L6t.A17();
                }
            }
            return QJa.A00;
        }
        18k.A1I();
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    private final void A09() throws 0S4 {
        MYX myx = this.A0o;
        myx.A00++;
        myx.A03 = 0Rv.A00;
        ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener = this.A02;
        if (onWindowFocusChangeListener != null) {
            this.A02 = null;
            A0D(onWindowFocusChangeListener, this);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    private final void A0A() throws 0S4 {
        boolean zA1Y;
        FbUserSession fbUserSession = this.A06;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        if (((0ry) 19I.A0F(this.A0e)) == 0ry.A05) {
            19I.A0F(this.A0k);
            if (this.A06 == null) {
                18k.A1I();
                throw 0S4.createAndThrow();
            }
            zA1Y = 18k.A1Y(1B2.A06(), 72342728327311420L);
        } else {
            zA1Y = true;
        }
        this.A0T = new C5421Mpc(lifecycleScope, fbUserSession, zA1Y);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    private final void A0B() throws 0S4 {
        LithoView lithoView = this.A08;
        if (lithoView == null) {
            csz.A0x("lithoView");
        } else {
            lithoView.clearFocus();
            InputMethodManager inputMethodManager = this.A04;
            if (inputMethodManager == null) {
                AbstractC1600L6t.A1G();
            } else {
                LithoView lithoView2 = this.A08;
                if (lithoView2 != null) {
                    Fv7.A19(lithoView2, inputMethodManager);
                    A06(this).A0d(null);
                    A06(this).A0f(null);
                    A0L(this);
                    A06(this).A0s.Fpa(QJa.A00);
                    return;
                }
                csz.A0x("lithoView");
            }
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        if (r1.A04 == null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void A0C() throws X.0S4 {
        /*
            r4 = this;
            com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel r2 = A06(r4)
            java.util.List r0 = r2.A0H
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 == 0) goto L5c
            java.util.List r0 = r2.A0G
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L39
            java.util.List r0 = r2.A0G
            int r0 = r0.size()
            if (r0 != r1) goto L5c
            java.util.List r0 = r2.A0G
            java.lang.Object r1 = X.QJb.A0x(r0)
            com.facebook.presence.status.data.model.StatusElementModel r1 = (com.facebook.presence.status.data.model.StatusElementModel) r1
            boolean r0 = r1 instanceof com.facebook.presence.status.data.model.StatusElementModel.StatusActivityElementModel
            if (r0 == 0) goto L5c
            com.facebook.presence.status.data.model.StatusElementModel$StatusActivityElementModel r1 = (com.facebook.presence.status.data.model.StatusElementModel.StatusActivityElementModel) r1
            java.lang.String r0 = r1.A07
            if (r0 == 0) goto L35
            int r0 = r0.length()
            if (r0 != 0) goto L5c
        L35:
            java.lang.String r0 = r1.A04
            if (r0 != 0) goto L5c
        L39:
            X.Mmc r3 = X.AbstractC1601L6u.A0f(r4)
            com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel r0 = A06(r4)
            java.util.ArrayList r2 = r0.A0U()
            X.LdT r0 = X.AbstractC1602L6v.A0i(r4)
            java.util.List r0 = r0.A08
            int r1 = r0.size()
            java.lang.String r0 = "empty_dismiss"
            r3.A0B(r0, r2, r1)
            A0b(r4, r0)
            A0O(r4)
        L5b:
            return
        L5c:
            androidx.fragment.app.FragmentActivity r0 = r4.getActivity()
            if (r0 == 0) goto L5b
            boolean r0 = r0.isFinishing()
            if (r0 != 0) goto L5b
            android.content.Context r0 = r4.A00
            if (r0 != 0) goto L74
            X.AbstractC1600L6t.A1A()
            X.0S4 r0 = X.0S4.createAndThrow()
            throw r0
        L74:
            X.Sq5 r3 = new X.Sq5
            r3.<init>(r0)
            r0 = 2132038388(0x7f1452f4, float:1.9715646E38)
            r3.A0Q(r0)
            r0 = 2132038387(0x7f1452f3, float:1.9715644E38)
            r3.A0P(r0)
            r1 = 2132038386(0x7f1452f2, float:1.9715642E38)
            X.MnS r0 = X.DialogInterfaceOnClickListenerC5382MnS.A00
            r3.A0U(r0, r1)
            r2 = 2132038385(0x7f1452f1, float:1.971564E38)
            r1 = 12
            X.Mna r0 = new X.Mna
            r0.<init>(r4, r1)
            r3.A0S(r0, r2)
            X.Vw9 r2 = r3.A0K()
            r1 = 5
            X.HEY r0 = new X.HEY
            r0.<init>(r2, r4, r1)
            r2.setOnShowListener(r0)
            r2.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1791LFi.A0C():void");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A0D(ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener, C1791LFi c1791LFi) throws 0S4 {
        ViewTreeObserver viewTreeObserver = c1791LFi.A03;
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            LithoView lithoView = c1791LFi.A08;
            if (lithoView == null) {
                Fv3.A18();
                throw 0S4.createAndThrow();
            }
            viewTreeObserver = lithoView.getViewTreeObserver();
        }
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnWindowFocusChangeListener(onWindowFocusChangeListener);
        }
        c1791LFi.A03 = null;
    }

    public static final void A0E(5KX r3, StatusComposerFragmentConfig statusComposerFragmentConfig) {
        csz.A0n(r3);
        C1791LFi c1791LFi = new C1791LFi();
        Bundle bundleA06 = 001.A06();
        0Da.A02(bundleA06, statusComposerFragmentConfig, "config_key");
        c1791LFi.setArguments(bundleA06);
        r3.FtW(c1791LFi, 0Rv.A0j, __redex_internal_original_name);
    }

    public static final void A0F(5KX r3, String str, boolean z) {
        csz.A0o(str);
        C1787LFe c1787LFe = new C1787LFe();
        Bundle bundleA06 = 001.A06();
        bundleA06.putString("photo_url", str);
        bundleA06.putBoolean("is_creation", z);
        c1787LFe.setArguments(bundleA06);
        r3.FtW(c1787LFe, 0Rv.A0N, "StatusPhotoFullScreenFragment");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    public static final void A0G(AudienceSelection audienceSelection, C1791LFi c1791LFi) {
        ArrayList arrayListA0z;
        String str;
        C2379Lb2 c2379Lb2;
        Rnc rnc = (Rnc) 19I.A0F(c1791LFi.A0f);
        FbUserSession fbUserSession = c1791LFi.A06;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        rnc.A04(fbUserSession, audienceSelection, R4O.A04);
        StatusComposerViewModel statusComposerViewModelA06 = A06(c1791LFi);
        C4692MZz c4692MZz = statusComposerViewModelA06.A0o;
        c4692MZz.A01++;
        c4692MZz.A00();
        statusComposerViewModelA06.A02 = null;
        statusComposerViewModelA06.A04 = null;
        statusComposerViewModelA06.A0U = true;
        List list = audienceSelection.A05;
        if (list != null) {
            arrayListA0z = 001.A0z();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                HqC.A1W(001.A0n(it), arrayListA0z);
            }
        } else {
            arrayListA0z = null;
        }
        statusComposerViewModelA06.A0J = arrayListA0z;
        String str2 = statusComposerViewModelA06.A0D;
        AudienceType audienceType = audienceSelection.A00;
        String str3 = audienceSelection.A04;
        if (str3 != null) {
            str = str3;
            if (audienceType != AudienceType.A04) {
                str = null;
            }
        } else {
            str = null;
        }
        boolean zAreEqual = csz.areEqual(str2, str);
        if (str3 == null || audienceType != AudienceType.A04) {
            str3 = null;
        }
        statusComposerViewModelA06.A0D = str3;
        statusComposerViewModelA06.A0M = null;
        if (audienceType == AudienceType.A04) {
            String str4 = audienceSelection.A02;
            String str5 = audienceSelection.A03;
            c2379Lb2 = new C2379Lb2();
            c2379Lb2.A01 = str4;
            c2379Lb2.A00 = str5;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c2379Lb2 = null;
        }
        if (zAreEqual && statusComposerViewModelA06.A01 == audienceType && csz.areEqual(statusComposerViewModelA06.A03, c2379Lb2)) {
            return;
        }
        statusComposerViewModelA06.A01 = audienceType;
        statusComposerViewModelA06.A03 = c2379Lb2;
        StatusComposerViewModel.A06(statusComposerViewModelA06);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:118:0x024a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0266  */
    /* JADX WARN: Code duplicated, block: B:123:0x026c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0277  */
    /* JADX WARN: Code duplicated, block: B:128:0x028b A[LOOP:1: B:126:0x0285->B:128:0x028b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x02ad A[LOOP:2: B:130:0x02a7->B:132:0x02ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:135:0x02fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:138:0x0304 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x0306  */
    /* JADX WARN: Code duplicated, block: B:141:0x030e  */
    /* JADX WARN: Code duplicated, block: B:142:0x0318  */
    /* JADX WARN: Code duplicated, block: B:145:0x0394  */
    /* JADX WARN: Code duplicated, block: B:147:0x039c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00af A[PHI: r8
      0x00af: PHI (r8v3 boolean) = (r8v0 boolean), (r8v0 boolean), (r8v4 boolean) binds: [B:38:0x00a9, B:40:0x00ad, B:36:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:63:0x0102  */
    /* JADX WARN: Code duplicated, block: B:71:0x012c  */
    public static final void A0H(C2524Lds c2524Lds, C1791LFi c1791LFi) {
        C2380Lb3 c2380Lb3;
        boolean z;
        boolean z2;
        9B9 r2;
        StatusComposerFragmentConfig statusComposerFragmentConfig;
        C6585NNi c6585NNi;
        FbUserSession fbUserSession;
        0ry r13;
        MigColorScheme migColorSchemeA0H;
        Fuk fuk;
        C2518LdT c2518LdTA0i;
        C2380Lb3 c2380Lb4;
        StatusComposerFragmentConfig statusComposerFragmentConfig2;
        LinkedHashMap linkedHashMapA14;
        Iterator itA17;
        LinkedHashMap linkedHashMapA15;
        Iterator itA18;
        0ry r3;
        0ry r1;
        FbUserSession fbUserSession2;
        5yS r4;
        long j;
        C3605Lvm c3605Lvm;
        LithoView lithoView;
        FbUserSession fbUserSession3;
        c1791LFi.A09 = c2524Lds;
        if (c1791LFi.A0T == null) {
            c1791LFi.A0A();
        }
        Iterator it = AbstractC1602L6v.A0i(c1791LFi).A07.iterator();
        while (it.hasNext()) {
            StatusElementModel.StatusActivityElementModel statusActivityElementModelA0X = AbstractC1600L6t.A0X(it);
            if (statusActivityElementModelA0X instanceof StatusElementModel.StatusActivityElementModel) {
                A05(c1791LFi, statusActivityElementModelA0X.A06);
            }
        }
        C2519LdU c2519LdU = (C2519LdU) A06(c1791LFi).A0z.getValue();
        C2523Ldq c2523LdqA0k = AbstractC1602L6v.A0k(c1791LFi);
        C2425Lbm c2425Lbm = c2523LdqA0k.A03;
        NotesAudienceControlType notesAudienceControlType = c2425Lbm != null ? c2425Lbm.A00 : null;
        if (notesAudienceControlType == null || !c2523LdqA0k.A07) {
            c2380Lb3 = null;
        } else {
            List list = c2523LdqA0k.A05;
            if (list.contains(notesAudienceControlType)) {
                List listA1O = QJb.A1O(list);
                if (c2523LdqA0k.A08) {
                    notesAudienceControlType = null;
                }
                csz.A0n(listA1O);
                c2380Lb3 = new C2380Lb3();
                c2380Lb3.A01 = listA1O;
                c2380Lb3.A00 = notesAudienceControlType;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                c2380Lb3 = null;
            }
        }
        boolean z3 = c2519LdU.A0L;
        if (!z3) {
            z = false;
            if (z3) {
                19I.A0F(c1791LFi.A0k);
                if (c1791LFi.A06 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                z2 = true;
                if (!2OW.A04((0ry) 19I.A0F(c1791LFi.A0e))) {
                }
            } else {
                19I.A0F(c1791LFi.A0k);
                if (c1791LFi.A06 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                z2 = true;
                if (!2OW.A04((0ry) 19I.A0F(c1791LFi.A0e))) {
                }
            }
            if (c2519LdU.A0T) {
                C5028Mff c5028Mff = c1791LFi.A0u;
                r2 = c5028Mff.A00;
                if (r2 != null) {
                    r2.Fx7("element_bar_render");
                }
                C5028Mff.A00(c5028Mff);
            } else {
                C5028Mff c5028Mff2 = c1791LFi.A0u;
                r2 = c5028Mff2.A00;
                if (r2 != null) {
                    r2.Fx7("element_bar_render");
                }
                C5028Mff.A00(c5028Mff2);
            }
            statusComposerFragmentConfig = c1791LFi.A0C;
            if (statusComposerFragmentConfig == null) {
                csz.A0x("config");
                throw 0S4.createAndThrow();
            }
            if (statusComposerFragmentConfig.A0B) {
                c1791LFi.A0J = false;
                c1791LFi.A0L = false;
                c6585NNi = null;
            } else {
                c1791LFi.A0J = false;
                c1791LFi.A0L = false;
                c6585NNi = null;
            }
            fbUserSession = c1791LFi.A06;
            if (fbUserSession == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            r13 = (0ry) 19I.A0F(c1791LFi.A0e);
            migColorSchemeA0H = 18m.A0H();
            fuk = A06(c1791LFi).A0x;
            c2518LdTA0i = AbstractC1602L6v.A0i(c1791LFi);
            if (c1791LFi.A0J) {
            }
            statusComposerFragmentConfig2 = c1791LFi.A0C;
            if (statusComposerFragmentConfig2 == null) {
                csz.A0x("config");
                throw 0S4.createAndThrow();
            }
            boolean z4 = statusComposerFragmentConfig2.A0B;
            java.util.Map map = c1791LFi.A0p;
            linkedHashMapA14 = 7Bt.A14(map);
            itA17 = 001.A17(map);
            while (itA17.hasNext()) {
                java.util.Map.Entry entryA1A = 001.A1A(itA17);
                linkedHashMapA14.put(entryA1A.getKey(), ((C2353Lac) entryA1A.getValue()).A00);
            }
            linkedHashMapA15 = 7Bt.A14(map);
            itA18 = 001.A17(map);
            while (itA18.hasNext()) {
                java.util.Map.Entry entryA1A2 = 001.A1A(itA18);
                linkedHashMapA15.put(entryA1A2.getKey(), ((C2353Lac) entryA1A2.getValue()).A02);
            }
            4aA r10 = (4aA) c1791LFi.A0r.getValue();
            Fuk fuk2 = ((LDF) c1791LFi.A0s.getValue()).A03;
            boolean z5 = !18m.A1O(A06(c1791LFi).A0r.getValue(), MBL.IDLE);
            r3 = (0ry) 19I.A0F(c1791LFi.A0e);
            r1 = 0ry.A05;
            19I.A0F(c1791LFi.A0k);
            fbUserSession2 = c1791LFi.A06;
            if (r3 == r1) {
                if (fbUserSession2 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                r4 = 1B2.A06();
                j = 72342728330588261L;
            } else {
                if (fbUserSession2 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                r4 = 1B2.A06();
                j = 72342522174451078L;
            }
            boolean zA1Y = 18k.A1Y(r4, j);
            C5028Mff c5028Mff3 = c1791LFi.A0u;
            NIU niuA14 = AbstractC1600L6t.A14(c5028Mff3, 54);
            NIU niuA15 = AbstractC1600L6t.A14(c5028Mff3, 55);
            NIU niuA16 = AbstractC1600L6t.A14(c5028Mff3, 56);
            C6611NOi c6611NOiA03 = C6611NOi.A03(c1791LFi, 54);
            csz.A0o(r13);
            csz.A0f(migColorSchemeA0H);
            csz.A0i(c2518LdTA0i);
            csz.A0m(r10);
            csz.A0d(fuk2);
            c3605Lvm = new C3605Lvm();
            c3605Lvm.A00 = fbUserSession;
            c3605Lvm.A01 = r13;
            c3605Lvm.A02 = migColorSchemeA0H;
            c3605Lvm.A04 = c2524Lds;
            c3605Lvm.A0G = fuk;
            c3605Lvm.A05 = c2518LdTA0i;
            c3605Lvm.A07 = c2519LdU;
            c3605Lvm.A08 = linkedHashMapA14;
            c3605Lvm.A09 = linkedHashMapA15;
            c3605Lvm.A03 = r10;
            c3605Lvm.A0F = fuk2;
            c3605Lvm.A0E = c6611NOiA03;
            c3605Lvm.A0L = z5;
            c3605Lvm.A0J = zA1Y;
            c3605Lvm.A0H = z;
            c3605Lvm.A0I = z2;
            c3605Lvm.A06 = c2380Lb4;
            c3605Lvm.A0D = c6585NNi;
            c3605Lvm.A0K = z4;
            c3605Lvm.A0C = niuA14;
            c3605Lvm.A0A = niuA15;
            c3605Lvm.A0B = niuA16;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView = c1791LFi.A08;
            if (lithoView == null) {
                Fv3.A18();
                throw 0S4.createAndThrow();
            }
            lithoView.A12(c3605Lvm);
        }
        19I.A0F(c1791LFi.A0k);
        if (c1791LFi.A06 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        0ry r5 = (0ry) 19I.A0F(c1791LFi.A0e);
        csz.A0o(r5);
        z = true;
        if (18k.A1Y(1B2.A06(), r5 == 0ry.A05 ? 72342728330391650L : 72342522175499664L)) {
            19I.A0F(c1791LFi.A0k);
            if (c1791LFi.A06 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            z2 = true;
            if (!2OW.A04((0ry) 19I.A0F(c1791LFi.A0e))) {
            }
        } else {
            z = false;
            if (z3 || c2519LdU.A0G) {
                19I.A0F(c1791LFi.A0k);
                if (c1791LFi.A06 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                z2 = true;
                if (!2OW.A04((0ry) 19I.A0F(c1791LFi.A0e))) {
                }
            }
        }
        if (c2519LdU.A0T || c2519LdU.A0G) {
            C5028Mff c5028Mff4 = c1791LFi.A0u;
            r2 = c5028Mff4.A00;
            if (r2 != null) {
                r2.Fx7("element_bar_render");
            }
            C5028Mff.A00(c5028Mff4);
        }
        statusComposerFragmentConfig = c1791LFi.A0C;
        if (statusComposerFragmentConfig == null) {
            csz.A0x("config");
            throw 0S4.createAndThrow();
        }
        if (statusComposerFragmentConfig.A0B || ((0ry) 19I.A0F(c1791LFi.A0e)) == 0ry.A05 || !AbstractC1602L6v.A0j(c1791LFi).A0X) {
            c1791LFi.A0J = false;
            c1791LFi.A0L = false;
            c6585NNi = null;
        } else {
            19I.A0H(c1791LFi.A0g);
            19I.A0H(c1791LFi.A0h);
            if (c1791LFi.A06 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            if (Ro1.A01(new String[]{"hscroll"})) {
                QmS qmSA03 = A03(c1791LFi);
                0V3 r0 = c1791LFi.A0q;
                if (r0 == null) {
                    throw 001.A0P();
                }
                QSE qse = (QSE) r0.getValue();
                c1791LFi.A0L = true;
                qse.A0A(qmSA03);
                qse.A08();
                LifecycleOwner lifecycleOwner = (LifecycleOwner) ((Fragment) c1791LFi).mViewLifecycleOwnerLiveData.getValue();
                if (lifecycleOwner != null) {
                    5Jf r6 = c1791LFi.A0I;
                    if (r6 == null || !r6.Dta()) {
                        1Gc r7 = 1G9.A03(0Rv.A01, 1Eu.A00, new NIC(qse, lifecycleOwner, c1791LFi, null, 29), LifecycleOwnerKt.getLifecycleScope(lifecycleOwner));
                        c1791LFi.A0I = r7;
                        r7.start();
                    }
                    5Jf r8 = c1791LFi.A0H;
                    if (r8 == null || !r8.Dta()) {
                        19I.A0H(c1791LFi.A0a);
                        FbUserSession fbUserSession4 = c1791LFi.A06;
                        if (fbUserSession4 == null) {
                            csz.A0x("fbUserSession");
                            throw 0S4.createAndThrow();
                        }
                        c1791LFi.A0H = C5783MvT.A00(c1791LFi, fbUserSession4).AYO(qse, C6559NMh.A02(c1791LFi, 84), AbstractC1600L6t.A13(c1791LFi, 25));
                    }
                }
                AudienceType audienceType = qmSA03.A02;
                AudienceType audienceType2 = null;
                if (!AbstractC1602L6v.A0k(c1791LFi).A08) {
                    audienceType2 = audienceType;
                }
                C6611NOi c6611NOiA04 = C6611NOi.A03(c1791LFi, 46);
                QJa qJa = (List) ResourceCoroutineExtKt.A01((55j) qse.A0F.getValue());
                if (qJa == null) {
                    qJa = QJa.A00;
                }
                if (audienceType2 == null) {
                    c1791LFi.A0J = true;
                    19I.A0H(c1791LFi.A0a);
                    fbUserSession3 = c1791LFi.A06;
                    if (fbUserSession3 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    c6585NNi = new C6585NNi(6, qmSA03, audienceType2, qJa, qse, c1791LFi, c6611NOiA04, C6616NOn.A02(C5783MvT.A00(c1791LFi, fbUserSession3), c1791LFi, 156));
                } else {
                    if (!(qJa instanceof Collection) || !qJa.isEmpty()) {
                        Iterator it2 = qJa.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (Rf6.A00((AudiencePickerRow) it2.next(), audienceType2, qmSA03.A06)) {
                                    c1791LFi.A0J = true;
                                    19I.A0H(c1791LFi.A0a);
                                    fbUserSession3 = c1791LFi.A06;
                                    if (fbUserSession3 == null) {
                                        csz.A0x("fbUserSession");
                                        throw 0S4.createAndThrow();
                                    }
                                    c6585NNi = new C6585NNi(6, qmSA03, audienceType2, qJa, qse, c1791LFi, c6611NOiA04, C6616NOn.A02(C5783MvT.A00(c1791LFi, fbUserSession3), c1791LFi, 156));
                                }
                            }
                        }
                    }
                    c1791LFi.A0J = false;
                    c6585NNi = null;
                }
            } else {
                c1791LFi.A0J = false;
                c1791LFi.A0L = false;
                c6585NNi = null;
            }
        }
        fbUserSession = c1791LFi.A06;
        if (fbUserSession == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        r13 = (0ry) 19I.A0F(c1791LFi.A0e);
        migColorSchemeA0H = 18m.A0H();
        fuk = A06(c1791LFi).A0x;
        c2518LdTA0i = AbstractC1602L6v.A0i(c1791LFi);
        c2380Lb4 = c1791LFi.A0J ? null : c2380Lb3;
        statusComposerFragmentConfig2 = c1791LFi.A0C;
        if (statusComposerFragmentConfig2 == null) {
            csz.A0x("config");
            throw 0S4.createAndThrow();
        }
        boolean z6 = statusComposerFragmentConfig2.A0B;
        java.util.Map map2 = c1791LFi.A0p;
        linkedHashMapA14 = 7Bt.A14(map2);
        itA17 = 001.A17(map2);
        while (itA17.hasNext()) {
            java.util.Map.Entry entryA1A3 = 001.A1A(itA17);
            linkedHashMapA14.put(entryA1A3.getKey(), ((C2353Lac) entryA1A3.getValue()).A00);
        }
        linkedHashMapA15 = 7Bt.A14(map2);
        itA18 = 001.A17(map2);
        while (itA18.hasNext()) {
            java.util.Map.Entry entryA1A4 = 001.A1A(itA18);
            linkedHashMapA15.put(entryA1A4.getKey(), ((C2353Lac) entryA1A4.getValue()).A02);
        }
        4aA r11 = (4aA) c1791LFi.A0r.getValue();
        Fuk fuk3 = ((LDF) c1791LFi.A0s.getValue()).A03;
        boolean z7 = !18m.A1O(A06(c1791LFi).A0r.getValue(), MBL.IDLE);
        r3 = (0ry) 19I.A0F(c1791LFi.A0e);
        r1 = 0ry.A05;
        19I.A0F(c1791LFi.A0k);
        fbUserSession2 = c1791LFi.A06;
        if (r3 == r1) {
            if (fbUserSession2 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            r4 = 1B2.A06();
            j = 72342728330588261L;
        } else {
            if (fbUserSession2 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            r4 = 1B2.A06();
            j = 72342522174451078L;
        }
        boolean zA1Y2 = 18k.A1Y(r4, j);
        C5028Mff c5028Mff5 = c1791LFi.A0u;
        NIU niuA17 = AbstractC1600L6t.A14(c5028Mff5, 54);
        NIU niuA18 = AbstractC1600L6t.A14(c5028Mff5, 55);
        NIU niuA19 = AbstractC1600L6t.A14(c5028Mff5, 56);
        C6611NOi c6611NOiA05 = C6611NOi.A03(c1791LFi, 54);
        csz.A0o(r13);
        csz.A0f(migColorSchemeA0H);
        csz.A0i(c2518LdTA0i);
        csz.A0m(r11);
        csz.A0d(fuk3);
        c3605Lvm = new C3605Lvm();
        c3605Lvm.A00 = fbUserSession;
        c3605Lvm.A01 = r13;
        c3605Lvm.A02 = migColorSchemeA0H;
        c3605Lvm.A04 = c2524Lds;
        c3605Lvm.A0G = fuk;
        c3605Lvm.A05 = c2518LdTA0i;
        c3605Lvm.A07 = c2519LdU;
        c3605Lvm.A08 = linkedHashMapA14;
        c3605Lvm.A09 = linkedHashMapA15;
        c3605Lvm.A03 = r11;
        c3605Lvm.A0F = fuk3;
        c3605Lvm.A0E = c6611NOiA05;
        c3605Lvm.A0L = z7;
        c3605Lvm.A0J = zA1Y2;
        c3605Lvm.A0H = z;
        c3605Lvm.A0I = z2;
        c3605Lvm.A06 = c2380Lb4;
        c3605Lvm.A0D = c6585NNi;
        c3605Lvm.A0K = z6;
        c3605Lvm.A0C = niuA17;
        c3605Lvm.A0A = niuA18;
        c3605Lvm.A0B = niuA19;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView = c1791LFi.A08;
        if (lithoView == null) {
            Fv3.A18();
            throw 0S4.createAndThrow();
        }
        lithoView.A12(c3605Lvm);
        z2 = false;
        if (c2519LdU.A0T) {
            C5028Mff c5028Mff6 = c1791LFi.A0u;
            r2 = c5028Mff6.A00;
            if (r2 != null) {
                r2.Fx7("element_bar_render");
            }
            C5028Mff.A00(c5028Mff6);
        } else {
            C5028Mff c5028Mff7 = c1791LFi.A0u;
            r2 = c5028Mff7.A00;
            if (r2 != null) {
                r2.Fx7("element_bar_render");
            }
            C5028Mff.A00(c5028Mff7);
        }
        statusComposerFragmentConfig = c1791LFi.A0C;
        if (statusComposerFragmentConfig == null) {
            csz.A0x("config");
            throw 0S4.createAndThrow();
        }
        if (statusComposerFragmentConfig.A0B) {
            c1791LFi.A0J = false;
            c1791LFi.A0L = false;
            c6585NNi = null;
        } else {
            c1791LFi.A0J = false;
            c1791LFi.A0L = false;
            c6585NNi = null;
        }
        fbUserSession = c1791LFi.A06;
        if (fbUserSession == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        r13 = (0ry) 19I.A0F(c1791LFi.A0e);
        migColorSchemeA0H = 18m.A0H();
        fuk = A06(c1791LFi).A0x;
        c2518LdTA0i = AbstractC1602L6v.A0i(c1791LFi);
        if (c1791LFi.A0J) {
        }
        statusComposerFragmentConfig2 = c1791LFi.A0C;
        if (statusComposerFragmentConfig2 == null) {
            csz.A0x("config");
            throw 0S4.createAndThrow();
        }
        boolean z8 = statusComposerFragmentConfig2.A0B;
        java.util.Map map3 = c1791LFi.A0p;
        linkedHashMapA14 = 7Bt.A14(map3);
        itA17 = 001.A17(map3);
        while (itA17.hasNext()) {
            java.util.Map.Entry entryA1A5 = 001.A1A(itA17);
            linkedHashMapA14.put(entryA1A5.getKey(), ((C2353Lac) entryA1A5.getValue()).A00);
        }
        linkedHashMapA15 = 7Bt.A14(map3);
        itA18 = 001.A17(map3);
        while (itA18.hasNext()) {
            java.util.Map.Entry entryA1A6 = 001.A1A(itA18);
            linkedHashMapA15.put(entryA1A6.getKey(), ((C2353Lac) entryA1A6.getValue()).A02);
        }
        4aA r12 = (4aA) c1791LFi.A0r.getValue();
        Fuk fuk4 = ((LDF) c1791LFi.A0s.getValue()).A03;
        boolean z9 = !18m.A1O(A06(c1791LFi).A0r.getValue(), MBL.IDLE);
        r3 = (0ry) 19I.A0F(c1791LFi.A0e);
        r1 = 0ry.A05;
        19I.A0F(c1791LFi.A0k);
        fbUserSession2 = c1791LFi.A06;
        if (r3 == r1) {
            if (fbUserSession2 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            r4 = 1B2.A06();
            j = 72342728330588261L;
        } else {
            if (fbUserSession2 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            r4 = 1B2.A06();
            j = 72342522174451078L;
        }
        boolean zA1Y3 = 18k.A1Y(r4, j);
        C5028Mff c5028Mff8 = c1791LFi.A0u;
        NIU niuA110 = AbstractC1600L6t.A14(c5028Mff8, 54);
        NIU niuA111 = AbstractC1600L6t.A14(c5028Mff8, 55);
        NIU niuA112 = AbstractC1600L6t.A14(c5028Mff8, 56);
        C6611NOi c6611NOiA06 = C6611NOi.A03(c1791LFi, 54);
        csz.A0o(r13);
        csz.A0f(migColorSchemeA0H);
        csz.A0i(c2518LdTA0i);
        csz.A0m(r12);
        csz.A0d(fuk4);
        c3605Lvm = new C3605Lvm();
        c3605Lvm.A00 = fbUserSession;
        c3605Lvm.A01 = r13;
        c3605Lvm.A02 = migColorSchemeA0H;
        c3605Lvm.A04 = c2524Lds;
        c3605Lvm.A0G = fuk;
        c3605Lvm.A05 = c2518LdTA0i;
        c3605Lvm.A07 = c2519LdU;
        c3605Lvm.A08 = linkedHashMapA14;
        c3605Lvm.A09 = linkedHashMapA15;
        c3605Lvm.A03 = r12;
        c3605Lvm.A0F = fuk4;
        c3605Lvm.A0E = c6611NOiA06;
        c3605Lvm.A0L = z9;
        c3605Lvm.A0J = zA1Y3;
        c3605Lvm.A0H = z;
        c3605Lvm.A0I = z2;
        c3605Lvm.A06 = c2380Lb4;
        c3605Lvm.A0D = c6585NNi;
        c3605Lvm.A0K = z8;
        c3605Lvm.A0C = niuA110;
        c3605Lvm.A0A = niuA111;
        c3605Lvm.A0B = niuA112;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView = c1791LFi.A08;
        if (lithoView == null) {
            Fv3.A18();
            throw 0S4.createAndThrow();
        }
        lithoView.A12(c3605Lvm);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Code duplicated, block: B:24:0x009f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a4  */
    public static final void A0I(NotesAudienceControlType notesAudienceControlType, C1791LFi c1791LFi) {
        List listA08;
        StatusComposerViewModel statusComposerViewModelA06;
        NotesSettingsCreationController notesSettingsCreationController;
        C2524Lds c2524Lds;
        NotesSettingsCreationController notesSettingsCreationController2 = c1791LFi.A0A;
        if (notesSettingsCreationController2 == null) {
            csz.A0x("notesSettingsCreationController");
        } else {
            notesSettingsCreationController2.A00 = null;
            ((8iT) 19I.A0F(notesSettingsCreationController2.A0A)).A04(notesAudienceControlType);
            NotesSettingsCreationController notesSettingsCreationController3 = c1791LFi.A0A;
            if (notesSettingsCreationController3 == null) {
                csz.A0x("notesSettingsCreationController");
            } else {
                Context context = c1791LFi.A00;
                if (context == null) {
                    AbstractC1600L6t.A1A();
                } else {
                    C2422Lbj c2422LbjA04 = notesSettingsCreationController3.A04(context, true);
                    NotesAudienceControlType notesAudienceControlTypeA01 = c2422LbjA04.A01;
                    if (notesAudienceControlTypeA01 != null) {
                        listA08 = A08(c1791LFi);
                        statusComposerViewModelA06 = A06(c1791LFi);
                        notesSettingsCreationController = c1791LFi.A0A;
                        if (notesSettingsCreationController == null) {
                            csz.A0x("notesSettingsCreationController");
                        } else {
                            C2425Lbm c2425LbmA00 = MS9.A00(notesAudienceControlTypeA01, notesSettingsCreationController, c2422LbjA04.A02);
                            boolean zA0n = 002.A0n(listA08.contains(notesAudienceControlTypeA01) ? 1 : 0);
                            statusComposerViewModelA06.A02 = null;
                            statusComposerViewModelA06.A04 = null;
                            C4692MZz c4692MZz = statusComposerViewModelA06.A0o;
                            c4692MZz.A01++;
                            c4692MZz.A00();
                            c4692MZz.A02 = null;
                            Yoq yoq = c4692MZz.A03;
                            C2523Ldq c2523Ldq = (C2523Ldq) yoq.getValue();
                            List listA1O = QJb.A1O(listA08);
                            long j = 1 + c2523Ldq.A00;
                            InterfaceC6667NQm interfaceC6667NQm = c2523Ldq.A01;
                            InterfaceC6671NQq interfaceC6671NQq = c2523Ldq.A04;
                            boolean z = c2523Ldq.A08;
                            7Bs.A17(1, listA1O, interfaceC6667NQm, interfaceC6671NQq);
                            Dhg.A1K(yoq, (Object) null, new C2523Ldq(interfaceC6667NQm, null, c2425LbmA00, interfaceC6671NQq, listA1O, j, false, zA0n, true, z));
                            c2524Lds = c1791LFi.A09;
                            if (c2524Lds == null) {
                                A0H(C2524Lds.A03(c2524Lds, c2422LbjA04, null, null, null, null, 65534, false, false, false, false), c1791LFi);
                                return;
                            }
                            AbstractC1600L6t.A1E();
                        }
                    } else {
                        NotesSettingsCreationController notesSettingsCreationController4 = c1791LFi.A0A;
                        if (notesSettingsCreationController4 == null) {
                            csz.A0x("notesSettingsCreationController");
                        } else {
                            notesAudienceControlTypeA01 = NotesSettingsCreationController.A01(notesSettingsCreationController4);
                            listA08 = A08(c1791LFi);
                            statusComposerViewModelA06 = A06(c1791LFi);
                            notesSettingsCreationController = c1791LFi.A0A;
                            if (notesSettingsCreationController == null) {
                                csz.A0x("notesSettingsCreationController");
                            } else {
                                C2425Lbm c2425LbmA01 = MS9.A00(notesAudienceControlTypeA01, notesSettingsCreationController, c2422LbjA04.A02);
                                boolean zA0n2 = 002.A0n(listA08.contains(notesAudienceControlTypeA01) ? 1 : 0);
                                statusComposerViewModelA06.A02 = null;
                                statusComposerViewModelA06.A04 = null;
                                C4692MZz c4692MZz2 = statusComposerViewModelA06.A0o;
                                c4692MZz2.A01++;
                                c4692MZz2.A00();
                                c4692MZz2.A02 = null;
                                Yoq yoq2 = c4692MZz2.A03;
                                C2523Ldq c2523Ldq2 = (C2523Ldq) yoq2.getValue();
                                List listA1O2 = QJb.A1O(listA08);
                                long j2 = 1 + c2523Ldq2.A00;
                                InterfaceC6667NQm interfaceC6667NQm2 = c2523Ldq2.A01;
                                InterfaceC6671NQq interfaceC6671NQq2 = c2523Ldq2.A04;
                                boolean z2 = c2523Ldq2.A08;
                                7Bs.A17(1, listA1O2, interfaceC6667NQm2, interfaceC6671NQq2);
                                Dhg.A1K(yoq2, (Object) null, new C2523Ldq(interfaceC6667NQm2, null, c2425LbmA01, interfaceC6671NQq2, listA1O2, j2, false, zA0n2, true, z2));
                                c2524Lds = c1791LFi.A09;
                                if (c2524Lds == null) {
                                    A0H(C2524Lds.A03(c2524Lds, c2422LbjA04, null, null, null, null, 65534, false, false, false, false), c1791LFi);
                                    return;
                                }
                                AbstractC1600L6t.A1E();
                            }
                        }
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final void A0J(InterfaceC6666NQl interfaceC6666NQl) throws 0S4, 0Up {
        Object obj;
        if (interfaceC6666NQl.equals(C5825Mw9.A00)) {
            19I.A0H(this.A0j);
            FbUserSession fbUserSession = this.A06;
            if (fbUserSession == null) {
                18k.A1I();
            } else {
                Context context = this.A00;
                if (context != null) {
                    if (Fza.A00(context, fbUserSession, OdV.A03)) {
                        this.A0W = true;
                        return;
                    } else {
                        A0I(NotesAudienceControlType.CLOSE_FRIENDS, this);
                        A0f(AbstractC1602L6v.A0k(this).A03);
                        return;
                    }
                }
                AbstractC1600L6t.A1A();
            }
            throw 0S4.createAndThrow();
        }
        if (interfaceC6666NQl.equals(C5824Mw8.A00)) {
            A0P(this);
            return;
        }
        if (!(interfaceC6666NQl instanceof C5823Mw7)) {
            throw 18k.A1A();
        }
        C5823Mw7 c5823Mw7 = (C5823Mw7) interfaceC6666NQl;
        String strA0f = 18l.A0f();
        boolean z = c5823Mw7.A02;
        String str = c5823Mw7.A00;
        boolean z2 = c5823Mw7.A01;
        Integer num = 0Rv.A00;
        String str2 = AbstractC1601L6u.A0f(this).A02;
        if (z) {
            C5831MwF c5831MwF = new C5831MwF();
            c5831MwF.A03 = strA0f;
            c5831MwF.A01 = str;
            c5831MwF.A04 = z2;
            c5831MwF.A00 = num;
            c5831MwF.A02 = str2;
            obj = c5831MwF;
        } else {
            C5830MwE c5830MwE = new C5830MwE();
            c5830MwE.A02 = strA0f;
            c5830MwE.A03 = z2;
            c5830MwE.A00 = num;
            c5830MwE.A01 = str2;
            obj = c5830MwE;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0K((NTO) obj, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    private final void A0K(NTO nto, boolean z) throws 0S4 {
        boolean z2;
        boolean zA0j = A0j();
        if (zA0j) {
            z2 = AbstractC1602L6v.A0j(this).A0K;
        }
        A0h(zA0j);
        A0g(new NBG(nto, this, z), nto instanceof C5832MwG ? ((C5832MwG) nto).A03 : null, z2);
    }

    public static void A0L(C1791LFi c1791LFi) {
        ((LDF) c1791LFi.A0s.getValue()).A00();
    }

    public static void A0M(C1791LFi c1791LFi) {
        A06(c1791LFi).A0V();
    }

    public static final void A0N(C1791LFi c1791LFi) {
        Runnable runnable = c1791LFi.A0E;
        if (runnable != null) {
            19I.A06(c1791LFi.A0Z).A04(runnable);
        }
        c1791LFi.A0E = null;
    }

    public static final void A0O(C1791LFi c1791LFi) {
        InputMethodManager inputMethodManager = c1791LFi.A04;
        if (inputMethodManager == null) {
            AbstractC1600L6t.A1G();
        } else {
            LithoView lithoView = c1791LFi.A08;
            if (lithoView == null) {
                Fv3.A18();
            } else {
                inputMethodManager.hideSoftInputFromWindow(lithoView.getWindowToken(), 0);
                4aA.A00((4aA) c1791LFi.A0r.getValue()).A0E();
                C5332Mmc c5332MmcA0f = AbstractC1601L6u.A0f(c1791LFi);
                c5332MmcA0f.A02 = null;
                c5332MmcA0f.A00 = null;
                c5332MmcA0f.A04 = false;
                c5332MmcA0f.A05 = false;
                c5332MmcA0f.A03 = false;
                StatusComposerFragmentConfig statusComposerFragmentConfig = c1791LFi.A0C;
                if (statusComposerFragmentConfig == null) {
                    csz.A0x("config");
                } else {
                    if (statusComposerFragmentConfig.A09) {
                        FragmentActivity activity = c1791LFi.getActivity();
                        if (activity != null) {
                            activity.finish();
                            return;
                        }
                        return;
                    }
                    Function0 function0 = c1791LFi.A0F;
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    5KX r0 = c1791LFi.A0R;
                    if (r0 == null) {
                        csz.A0x("contentViewManager");
                    } else {
                        if (!r0.E4M()) {
                            return;
                        }
                        5KX r1 = c1791LFi.A0R;
                        if (r1 != null) {
                            r1.FUk(__redex_internal_original_name);
                            return;
                        }
                        csz.A0x("contentViewManager");
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    public static final void A0P(C1791LFi c1791LFi) {
        C5484Mqd c5484Mqd = c1791LFi.A0U;
        if (c5484Mqd == null) {
            c5484Mqd = (C5484Mqd) 190.A03(131436);
            c5484Mqd.A01(c1791LFi.getViewLifecycleOwner());
            c1791LFi.A0U = c5484Mqd;
        }
        C5826MwA c5826MwA = new C5826MwA(c1791LFi);
        FbUserSession fbUserSession = c1791LFi.A06;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        c5484Mqd.A02(fbUserSession, c5826MwA);
    }

    public static final void A0Q(C1791LFi c1791LFi) {
        C2523Ldq c2523LdqA0k = AbstractC1602L6v.A0k(c1791LFi);
        if (c2523LdqA0k.A07 && c2523LdqA0k.A05.contains(NotesAudienceControlType.CUSTOM)) {
            C4692MZz c4692MZz = A06(c1791LFi).A0o;
            long j = c4692MZz.A00 + 1;
            c4692MZz.A00 = j;
            Yoq yoq = c4692MZz.A03;
            C2523Ldq.A02((C2523Ldq) yoq.getValue(), C5840MwO.A00, yoq, 1015);
            1G9.A07(new NHU(c1791LFi, null, 3, j), Fv4.A09(c1791LFi));
        }
    }

    public static final void A0R(C1791LFi c1791LFi) {
        C4692MZz c4692MZz = A06(c1791LFi).A0o;
        c4692MZz.A02 = null;
        Yoq yoq = c4692MZz.A03;
        long j = ((C2523Ldq) yoq.getValue()).A00 + 1;
        yoq.Fpa(C2523Ldq.A01((C2523Ldq) yoq.getValue(), null, 911, j));
        1G9.A07(new NHU(c1791LFi, null, 4, j), Fv4.A09(c1791LFi));
    }

    public static final void A0S(C1791LFi c1791LFi) {
        c1791LFi.A09();
        if (c1791LFi.A0P) {
            c1791LFi.A0M = true;
        }
        InputMethodManager inputMethodManager = c1791LFi.A04;
        if (inputMethodManager == null) {
            AbstractC1600L6t.A1G();
        } else {
            LithoView lithoView = c1791LFi.A08;
            if (lithoView != null) {
                Fv7.A19(lithoView, inputMethodManager);
                return;
            }
            Fv3.A18();
        }
        throw 0S4.createAndThrow();
    }

    public static final void A0T(C1791LFi c1791LFi) {
        C5332Mmc c5332MmcA0f;
        String str;
        MHA mhaA01 = c1791LFi.A01();
        if (mhaA01 == null || (str = (c5332MmcA0f = AbstractC1601L6u.A0f(c1791LFi)).A02) == null) {
            return;
        }
        0K2 r1 = C5332Mmc.A00(c5332MmcA0f);
        if (r1.isSampled()) {
            AbstractC1602L6v.A1E(EnumC4238MHn.CF_PRIVACY_ROW_TAP, r1);
            Fv3.A1J(EnumC4231MHg.PRIVACY_ROW_TAP, r1);
            r1.A7o(mhaA01, "creation_variant");
            ANR.A1B(r1, str);
            r1.EAs();
        }
    }

    public static final void A0U(C1791LFi c1791LFi) {
        A0S(c1791LFi);
        ((Executor) 195.A02(16417)).execute(new RunnableC6270N8x(c1791LFi));
    }

    public static final void A0V(C1791LFi c1791LFi) {
        MYX myx = c1791LFi.A0o;
        MLB mlb = myx.A02;
        if (mlb != null) {
            myx.A02 = null;
            Runnable runnable = mlb.A00;
            if (runnable != null) {
                19I.A06(c1791LFi.A0Z).A04(runnable);
            }
            0MK r2 = c1791LFi.A0Z.A00;
            ((1Cz) r2.get()).A04(mlb.A02);
            ((1Cz) r2.get()).A03(mlb.A01);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A0W(C1791LFi c1791LFi) throws 0S4 {
        LithoView lithoView = c1791LFi.A08;
        if (lithoView == null) {
            csz.A0x("lithoView");
            throw 0S4.createAndThrow();
        }
        if (!lithoView.hasWindowFocus()) {
            if (c1791LFi.A02 == null) {
                ViewTreeObserver.OnWindowFocusChangeListener eql = new eqL(c1791LFi, 5);
                c1791LFi.A02 = eql;
                LithoView lithoView2 = c1791LFi.A08;
                if (lithoView2 == null) {
                    csz.A0x("lithoView");
                    throw 0S4.createAndThrow();
                }
                ViewTreeObserver viewTreeObserver = lithoView2.getViewTreeObserver();
                viewTreeObserver.addOnWindowFocusChangeListener(eql);
                c1791LFi.A03 = viewTreeObserver;
                return;
            }
            return;
        }
        LithoView lithoView3 = c1791LFi.A08;
        if (lithoView3 == null) {
            csz.A0x("lithoView");
            throw 0S4.createAndThrow();
        }
        View viewFindFocus = lithoView3.findFocus();
        if (viewFindFocus != null) {
            InputMethodManager inputMethodManager = c1791LFi.A04;
            if (inputMethodManager == null) {
                AbstractC1600L6t.A1G();
                throw 0S4.createAndThrow();
            }
            inputMethodManager.showSoftInput(viewFindFocus, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:108:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:111:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:115:0x020b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0210  */
    /* JADX WARN: Code duplicated, block: B:118:0x021e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0224  */
    /* JADX WARN: Code duplicated, block: B:121:0x023c  */
    /* JADX WARN: Code duplicated, block: B:205:0x040e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x0097  */
    /* JADX WARN: Code duplicated, block: B:281:0x0551  */
    /* JADX WARN: Code duplicated, block: B:283:0x055b  */
    /* JADX WARN: Code duplicated, block: B:287:0x0573  */
    /* JADX WARN: Code duplicated, block: B:28:0x009b  */
    /* JADX WARN: Code duplicated, block: B:290:0x057a  */
    /* JADX WARN: Code duplicated, block: B:293:0x058d  */
    /* JADX WARN: Code duplicated, block: B:296:0x0594  */
    /* JADX WARN: Code duplicated, block: B:299:0x059f  */
    /* JADX WARN: Code duplicated, block: B:302:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:304:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX WARN: Code duplicated, block: B:322:0x0613  */
    /* JADX WARN: Code duplicated, block: B:324:0x0621  */
    /* JADX WARN: Code duplicated, block: B:326:0x0625  */
    /* JADX WARN: Code duplicated, block: B:411:0x080f  */
    /* JADX WARN: Code duplicated, block: B:431:0x0854  */
    /* JADX WARN: Code duplicated, block: B:663:0x0d11  */
    /* JADX WARN: Code duplicated, block: B:665:0x0d1e  */
    /* JADX WARN: Code duplicated, block: B:667:0x0d2a  */
    /* JADX WARN: Code duplicated, block: B:668:0x0d2f  */
    /* JADX WARN: Code duplicated, block: B:670:0x0d3d  */
    /* JADX WARN: Code duplicated, block: B:672:0x0d49  */
    /* JADX WARN: Code duplicated, block: B:673:0x0d4e  */
    /* JADX WARN: Code duplicated, block: B:675:0x0d5c  */
    /* JADX WARN: Code duplicated, block: B:677:0x0d68  */
    /* JADX WARN: Code duplicated, block: B:740:0x0e8e  */
    /* JADX WARN: Code duplicated, block: B:742:0x0e95  */
    /* JADX WARN: Code duplicated, block: B:764:0x0f0b  */
    /* JADX WARN: Code duplicated, block: B:766:0x0f1a  */
    /* JADX WARN: Code duplicated, block: B:768:0x0f20  */
    /* JADX WARN: Code duplicated, block: B:771:0x0f2f  */
    /* JADX WARN: Code duplicated, block: B:773:0x0f43  */
    /* JADX WARN: Code duplicated, block: B:775:0x0f49  */
    /* JADX WARN: Code duplicated, block: B:784:0x0f76  */
    /* JADX WARN: Code duplicated, block: B:786:0x0f84  */
    /* JADX WARN: Code duplicated, block: B:790:0x0f94  */
    /* JADX WARN: Code duplicated, block: B:792:0x0f9c  */
    /* JADX WARN: Code duplicated, block: B:794:0x0fa0  */
    /* JADX WARN: Code duplicated, block: B:795:0x0fa2  */
    /* JADX WARN: Code duplicated, block: B:820:0x1045  */
    /* JADX WARN: Code duplicated, block: B:824:0x1060  */
    /* JADX WARN: Code duplicated, block: B:826:0x1068  */
    /* JADX WARN: Code duplicated, block: B:828:0x106d  */
    /* JADX WARN: Code duplicated, block: B:907:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:961:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:962:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:963:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:968:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:969:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:970:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:972:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x01c5 A[LOOP:4: B:95:0x01bf->B:97:0x01c5, LOOP_END] */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x039a, code lost:
    
        if (A06(r27).A0Y != false) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x018c, code lost:
    
        if (r6 != null) goto L90;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void A0X(X.C1791LFi r27, X.MIQ r28) {
        /*
            Method dump skipped, instruction units count: 4498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1791LFi.A0X(X.LFi, X.MIQ):void");
    }

    /* JADX WARN: Code duplicated, block: B:107:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x011c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0099 A[PHI: r17
      0x0099: PHI (r17v1 java.lang.Integer) = (r17v0 java.lang.Integer), (r17v0 java.lang.Integer), (r17v2 java.lang.Integer) binds: [B:14:0x005a, B:22:0x0082, B:27:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:49:0x010e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0122  */
    /* JADX WARN: Code duplicated, block: B:60:0x0137  */
    /* JADX WARN: Code duplicated, block: B:63:0x0141  */
    /* JADX WARN: Code duplicated, block: B:66:0x014b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0151  */
    /* JADX WARN: Code duplicated, block: B:71:0x015b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0160  */
    /* JADX WARN: Code duplicated, block: B:76:0x0176  */
    /* JADX WARN: Code duplicated, block: B:79:0x018c  */
    /* JADX WARN: Code duplicated, block: B:82:0x019a  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:96:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:97:0x01fe  */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x00f6, please report this as an issue */
    public static final void A0Y(C1791LFi c1791LFi, C2425Lbm c2425Lbm) {
        List list;
        StatusComposerViewModel statusComposerViewModelA06;
        FbUserSession fbUserSession;
        List list2;
        boolean z;
        boolean z2;
        StatusComposerViewModel statusComposerViewModelA07;
        String strA0h;
        EnumC4243MHs enumC4243MHs;
        EnumC4240MHp enumC4240MHp;
        ArrayList arrayListA0z;
        Iterator it;
        String strName;
        List listA00;
        List listA06;
        List listA07;
        MHJ mhj;
        String str;
        0K2 r2;
        StatusElementModel statusElementModelA0X;
        C1783LEv c1783LEvA05;
        19I.A0F(c1791LFi.A0k);
        Integer numValueOf = null;
        if (c1791LFi.A06 == null) {
            csz.A0x("fbUserSession");
        } else {
            boolean zA1Y = 2OW.A02() ? 18k.A1Y(1B2.A06(), 72342522181266879L) : false;
            C5332Mmc c5332MmcA0f = AbstractC1601L6u.A0f(c1791LFi);
            ArrayList arrayListA0U = A06(c1791LFi).A0U();
            int size = AbstractC1602L6v.A0i(c1791LFi).A08.size();
            NotesAudienceControlType notesAudienceControlType = c2425Lbm.A00;
            C2524Lds c2524Lds = c1791LFi.A09;
            if (c2524Lds == null) {
                AbstractC1600L6t.A1E();
            } else {
                Integer numValueOf2 = Integer.valueOf(c2524Lds.A02.A00);
                Boolean boolValueOf = Boolean.valueOf(zA1Y);
                if (zA1Y) {
                    19I.A0H(c1791LFi.A0Y);
                    FbUserSession fbUserSession2 = c1791LFi.A06;
                    if (fbUserSession2 == null) {
                        csz.A0x("fbUserSession");
                    } else {
                        SelfStatusesRepositoryImpl selfStatusesRepositoryImpl = (SelfStatusesRepositoryImpl) 1DJ.A06(fbUserSession2, 131428);
                        List<Qm2> listA01 = SelfStatusesRepositoryImpl.A00((55j) (selfStatusesRepositoryImpl.A0D ? selfStatusesRepositoryImpl.A0A : selfStatusesRepositoryImpl.A0C).getValue());
                        if (listA01 != null) {
                            long jA00 = 19I.A00(selfStatusesRepositoryImpl.A01);
                            int i = 0;
                            if (!(listA01 instanceof Collection) || !listA01.isEmpty()) {
                                for (Qm2 qm2 : listA01) {
                                    if (qm2.A01 != 0Rv.A0N && qm2.A00.A00.A04 > jA00 && (i = i + 1) < 0) {
                                        3Bc.A0K();
                                    }
                                }
                            }
                            numValueOf = Integer.valueOf(i);
                            list = AbstractC1602L6v.A0i(c1791LFi).A06;
                            statusComposerViewModelA06 = A06(c1791LFi);
                            fbUserSession = statusComposerViewModelA06.A00;
                            if (fbUserSession != null) {
                                List listA02 = StatusColorPalette.A01(fbUserSession, ((C2518LdT) statusComposerViewModelA06.A0t.getValue()).A01, statusComposerViewModelA06.A0H, StatusComposerViewModel.A02(statusComposerViewModelA06), statusComposerViewModelA06.A0W);
                                list2 = A06(c1791LFi).A0E;
                                if (list2 != null) {
                                    z = list2.isEmpty();
                                }
                                z2 = !z;
                                statusComposerViewModelA07 = A06(c1791LFi);
                                strA0h = 001.A0h(statusComposerViewModelA07.A0B, StatusComposerViewModel.A10);
                                if (strA0h == null) {
                                    strA0h = statusComposerViewModelA07.A0C;
                                }
                                enumC4243MHs = EnumC4243MHs.A0S;
                                enumC4240MHp = c5332MmcA0f.A00;
                                arrayListA0z = 001.A0z();
                                it = arrayListA0U.iterator();
                                while (it.hasNext()) {
                                    statusElementModelA0X = AbstractC1600L6t.A0X(it);
                                    if ((statusElementModelA0X instanceof StatusElementModel.StatusEmojiElementModel) && (c1783LEvA05 = C5332Mmc.A05(statusElementModelA0X)) != null) {
                                        arrayListA0z.add(c1783LEvA05);
                                    }
                                }
                                if (notesAudienceControlType != null) {
                                    strName = notesAudienceControlType.name();
                                } else {
                                    strName = null;
                                }
                                listA00 = MSB.A00(arrayListA0U);
                                listA06 = list != null ? C5332Mmc.A06(list) : null;
                                listA07 = C5332Mmc.A06(listA02);
                                if (z2) {
                                    mhj = MHJ.USER_PICKER;
                                } else {
                                    mhj = MHJ.AUTO_DERIVED;
                                }
                                str = c5332MmcA0f.A02;
                                if (str != null) {
                                    r2 = C5332Mmc.A01(c5332MmcA0f);
                                    if (r2.isSampled()) {
                                        AbstractC1602L6v.A1F(enumC4243MHs, r2, str);
                                        if (enumC4240MHp != null) {
                                            Fv3.A1J(enumC4240MHp, r2);
                                        }
                                        r2.AAF("status_elements", arrayListA0z);
                                        r2.A8Y("emoji_count", Long.valueOf(size));
                                        if (strName != null) {
                                            r2.A9w("audience_type", strName);
                                        }
                                        r2.A8Y("duration_hours", 18m.A0d(numValueOf2));
                                        if (!listA00.isEmpty()) {
                                            r2.AAF("emoji_ghost_charm_glyphs", listA00);
                                        }
                                        r2.A7o(mhj, "status_color_source");
                                        if (listA06 != null && !listA06.isEmpty()) {
                                            r2.AAF("final_colors", listA06);
                                        }
                                        if (!listA07.isEmpty()) {
                                            r2.AAF("auto_colors", listA07);
                                        }
                                        if (strA0h != null) {
                                            r2.A9w("creation_placeholder_prompt", strA0h);
                                        }
                                        r2.A7P("is_multiple_status_creation", boolValueOf);
                                        if (numValueOf != null) {
                                            r2.A8Y("active_status_count", 18m.A0d(numValueOf));
                                        }
                                        r2.EAs();
                                    }
                                }
                                0MK r3 = c1791LFi.A0i.A00;
                                ((MZW) r3.get()).A00(A06(c1791LFi).A0U());
                                AbstractC1602L6v.A0n(((MZW) r3.get()).A00).markerPoint(971374593, "share_clicked");
                                return;
                            }
                            18k.A1I();
                        } else {
                            list = AbstractC1602L6v.A0i(c1791LFi).A06;
                            statusComposerViewModelA06 = A06(c1791LFi);
                            fbUserSession = statusComposerViewModelA06.A00;
                            if (fbUserSession != null) {
                                List listA03 = StatusColorPalette.A01(fbUserSession, ((C2518LdT) statusComposerViewModelA06.A0t.getValue()).A01, statusComposerViewModelA06.A0H, StatusComposerViewModel.A02(statusComposerViewModelA06), statusComposerViewModelA06.A0W);
                                list2 = A06(c1791LFi).A0E;
                                if (list2 != null) {
                                    if (list2.isEmpty()) {
                                    }
                                }
                                z2 = !z;
                                statusComposerViewModelA07 = A06(c1791LFi);
                                strA0h = 001.A0h(statusComposerViewModelA07.A0B, StatusComposerViewModel.A10);
                                if (strA0h == null) {
                                    strA0h = statusComposerViewModelA07.A0C;
                                }
                                enumC4243MHs = EnumC4243MHs.A0S;
                                enumC4240MHp = c5332MmcA0f.A00;
                                arrayListA0z = 001.A0z();
                                it = arrayListA0U.iterator();
                                while (it.hasNext()) {
                                    statusElementModelA0X = AbstractC1600L6t.A0X(it);
                                    if (statusElementModelA0X instanceof StatusElementModel.StatusEmojiElementModel) {
                                    }
                                }
                                if (notesAudienceControlType != null) {
                                    strName = notesAudienceControlType.name();
                                } else {
                                    strName = null;
                                }
                                listA00 = MSB.A00(arrayListA0U);
                                if (list != null) {
                                }
                                listA07 = C5332Mmc.A06(listA03);
                                if (z2) {
                                    mhj = MHJ.USER_PICKER;
                                } else {
                                    mhj = MHJ.AUTO_DERIVED;
                                }
                                str = c5332MmcA0f.A02;
                                if (str != null) {
                                    r2 = C5332Mmc.A01(c5332MmcA0f);
                                    if (r2.isSampled()) {
                                        AbstractC1602L6v.A1F(enumC4243MHs, r2, str);
                                        if (enumC4240MHp != null) {
                                            Fv3.A1J(enumC4240MHp, r2);
                                        }
                                        r2.AAF("status_elements", arrayListA0z);
                                        r2.A8Y("emoji_count", Long.valueOf(size));
                                        if (strName != null) {
                                            r2.A9w("audience_type", strName);
                                        }
                                        r2.A8Y("duration_hours", 18m.A0d(numValueOf2));
                                        if (!listA00.isEmpty()) {
                                            r2.AAF("emoji_ghost_charm_glyphs", listA00);
                                        }
                                        r2.A7o(mhj, "status_color_source");
                                        if (listA06 != null) {
                                            r2.AAF("final_colors", listA06);
                                        }
                                        if (!listA07.isEmpty()) {
                                            r2.AAF("auto_colors", listA07);
                                        }
                                        if (strA0h != null) {
                                            r2.A9w("creation_placeholder_prompt", strA0h);
                                        }
                                        r2.A7P("is_multiple_status_creation", boolValueOf);
                                        if (numValueOf != null) {
                                            r2.A8Y("active_status_count", 18m.A0d(numValueOf));
                                        }
                                        r2.EAs();
                                    }
                                }
                                0MK r4 = c1791LFi.A0i.A00;
                                ((MZW) r4.get()).A00(A06(c1791LFi).A0U());
                                AbstractC1602L6v.A0n(((MZW) r4.get()).A00).markerPoint(971374593, "share_clicked");
                                return;
                            }
                            18k.A1I();
                        }
                    }
                } else {
                    list = AbstractC1602L6v.A0i(c1791LFi).A06;
                    statusComposerViewModelA06 = A06(c1791LFi);
                    fbUserSession = statusComposerViewModelA06.A00;
                    if (fbUserSession != null) {
                        List listA04 = StatusColorPalette.A01(fbUserSession, ((C2518LdT) statusComposerViewModelA06.A0t.getValue()).A01, statusComposerViewModelA06.A0H, StatusComposerViewModel.A02(statusComposerViewModelA06), statusComposerViewModelA06.A0W);
                        list2 = A06(c1791LFi).A0E;
                        if (list2 != null) {
                            if (list2.isEmpty()) {
                            }
                        }
                        z2 = !z;
                        statusComposerViewModelA07 = A06(c1791LFi);
                        strA0h = 001.A0h(statusComposerViewModelA07.A0B, StatusComposerViewModel.A10);
                        if (strA0h == null) {
                            strA0h = statusComposerViewModelA07.A0C;
                        }
                        enumC4243MHs = EnumC4243MHs.A0S;
                        enumC4240MHp = c5332MmcA0f.A00;
                        arrayListA0z = 001.A0z();
                        it = arrayListA0U.iterator();
                        while (it.hasNext()) {
                            statusElementModelA0X = AbstractC1600L6t.A0X(it);
                            if (statusElementModelA0X instanceof StatusElementModel.StatusEmojiElementModel) {
                            }
                        }
                        if (notesAudienceControlType != null) {
                            strName = notesAudienceControlType.name();
                        } else {
                            strName = null;
                        }
                        listA00 = MSB.A00(arrayListA0U);
                        if (list != null) {
                        }
                        listA07 = C5332Mmc.A06(listA04);
                        if (z2) {
                            mhj = MHJ.USER_PICKER;
                        } else {
                            mhj = MHJ.AUTO_DERIVED;
                        }
                        str = c5332MmcA0f.A02;
                        if (str != null) {
                            r2 = C5332Mmc.A01(c5332MmcA0f);
                            if (r2.isSampled()) {
                                AbstractC1602L6v.A1F(enumC4243MHs, r2, str);
                                if (enumC4240MHp != null) {
                                    Fv3.A1J(enumC4240MHp, r2);
                                }
                                r2.AAF("status_elements", arrayListA0z);
                                r2.A8Y("emoji_count", Long.valueOf(size));
                                if (strName != null) {
                                    r2.A9w("audience_type", strName);
                                }
                                r2.A8Y("duration_hours", 18m.A0d(numValueOf2));
                                if (!listA00.isEmpty()) {
                                    r2.AAF("emoji_ghost_charm_glyphs", listA00);
                                }
                                r2.A7o(mhj, "status_color_source");
                                if (listA06 != null) {
                                    r2.AAF("final_colors", listA06);
                                }
                                if (!listA07.isEmpty()) {
                                    r2.AAF("auto_colors", listA07);
                                }
                                if (strA0h != null) {
                                    r2.A9w("creation_placeholder_prompt", strA0h);
                                }
                                r2.A7P("is_multiple_status_creation", boolValueOf);
                                if (numValueOf != null) {
                                    r2.A8Y("active_status_count", 18m.A0d(numValueOf));
                                }
                                r2.EAs();
                            }
                        }
                        0MK r5 = c1791LFi.A0i.A00;
                        ((MZW) r5.get()).A00(A06(c1791LFi).A0U());
                        AbstractC1602L6v.A0n(((MZW) r5.get()).A00).markerPoint(971374593, "share_clicked");
                        return;
                    }
                    18k.A1I();
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    public static final void A0Z(C1791LFi c1791LFi, C2425Lbm c2425Lbm, long j) {
        String str;
        StatusComposerViewModel statusComposerViewModelA06 = A06(c1791LFi);
        C5332Mmc c5332MmcA0f = AbstractC1601L6u.A0f(c1791LFi);
        MZW mzw = (MZW) 19I.A0F(c1791LFi.A0i);
        StatusComposerFragmentConfig statusComposerFragmentConfig = c1791LFi.A0C;
        if (statusComposerFragmentConfig == null) {
            csz.A0x("config");
            throw 0S4.createAndThrow();
        }
        MsgrNoteEntryPoint msgrNoteEntryPoint = statusComposerFragmentConfig.A02;
        String str2 = statusComposerFragmentConfig.A05;
        boolean zA1Z = ANS.A1Z(c5332MmcA0f, mzw);
        csz.A0h(msgrNoteEntryPoint);
        statusComposerViewModelA06.A0T = zA1Z;
        String str3 = c5332MmcA0f.A02;
        EnumC4240MHp enumC4240MHp = c5332MmcA0f.A00;
        if (enumC4240MHp == null || (str = enumC4240MHp.mValue) == null) {
            str = "";
        }
        List listA1O = QJb.A1O(statusComposerViewModelA06.A0U());
        List listA1O2 = QJb.A1O(((C2518LdT) statusComposerViewModelA06.A0y.getValue()).A06);
        String strA0h = 001.A0h(statusComposerViewModelA06.A0B, StatusComposerViewModel.A10);
        if (strA0h == null) {
            strA0h = statusComposerViewModelA06.A0C;
        }
        boolean zA0l = statusComposerViewModelA06.A0l();
        if (zA0l) {
            StatusComposerViewModel.A05(statusComposerViewModelA06);
        }
        AudienceType audienceType = statusComposerViewModelA06.A01;
        AudienceType audienceType2 = null;
        if (zA0l) {
            audienceType2 = audienceType;
        }
        String str4 = statusComposerViewModelA06.A0D;
        String str5 = null;
        if (zA0l) {
            str5 = str4;
        }
        1G9.A07(new StatusComposerViewModel$createStatus$1(msgrNoteEntryPoint, audienceType2, statusComposerViewModelA06, c5332MmcA0f, c2425Lbm, mzw, str5, str2, strA0h, str3, str, listA1O, statusComposerViewModelA06.A0J, listA1O2, null, zA0l ? statusComposerViewModelA06.A0M : null, j, zA0l), 1Ef.A01(1EX.A02()));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static void A0a(C1791LFi c1791LFi, StatusElementModel statusElementModel) throws 0S4 {
        StatusElementModel statusElementModelA0S = A06(c1791LFi).A0S(statusElementModel);
        if (statusElementModelA0S != null) {
            c1791LFi.A0p.remove(statusElementModelA0S.A01());
        }
    }

    public static final void A0b(C1791LFi c1791LFi, String str) {
        MZW mzw;
        int i;
        19I.A0F(c1791LFi.A0k);
        if (c1791LFi.A06 == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        if (18k.A1Y(1B2.A06(), 72342522172026223L)) {
            long jA01 = 19I.A01(c1791LFi.A0c) - c1791LFi.A0Q;
            mzw = (MZW) 19I.A0F(c1791LFi.A0i);
            boolean z = c1791LFi.A0W;
            i = 971374593;
            AbstractC1602L6v.A0n(mzw.A00).markerAnnotate(971374593, "exit_reason", str);
            if (jA01 > 0) {
                AbstractC1602L6v.A0n(mzw.A00).markerAnnotate(971374593, "time_in_composer_ms", jA01);
            }
            if (z) {
                AbstractC1602L6v.A0n(mzw.A00).markerAnnotate(971374593, "facerec_blocked", z);
            }
        } else {
            mzw = (MZW) 19I.A0F(c1791LFi.A0i);
            i = 971374593;
        }
        AbstractC1602L6v.A0n(mzw.A00).markerEnd(i, (short) 4);
    }

    public static final void A0c(C1791LFi c1791LFi, String str) {
        190.A03(213720);
        Context context = c1791LFi.A00;
        if (context == null) {
            AbstractC1600L6t.A1A();
            throw 0S4.createAndThrow();
        }
        RfF.A00(context, str);
    }

    public static final void A0d(C1791LFi c1791LFi, boolean z) {
        String str;
        StatusElementModel.StatusActivityElementModel statusActivityElementModel;
        StatusElementModel.StatusActivityElementModel statusActivityElementModel2;
        String str2;
        if (A06(c1791LFi).A0Y) {
            A06(c1791LFi).A0j(true);
            return;
        }
        StatusElementType statusElementType = AbstractC1602L6v.A0i(c1791LFi).A03;
        if (!z && statusElementType == StatusElementType.ACTIVITY) {
            A06(c1791LFi).A0Z();
        }
        StatusElementType statusElementType2 = StatusElementType.ACTIVITY;
        if (statusElementType == statusElementType2 && A06(c1791LFi).A0k()) {
            StatusComposerViewModel statusComposerViewModelA06 = A06(c1791LFi);
            ArrayList arrayListA1F = QJb.A1F(statusComposerViewModelA06.A0G);
            ArrayList arrayListA0z = 001.A0z();
            for (Object obj : arrayListA1F) {
                StatusElementModel.StatusActivityElementModel statusActivityElementModel3 = (StatusElementModel) obj;
                if (statusActivityElementModel3 instanceof StatusElementModel.StatusActivityElementModel) {
                    StatusElementModel.StatusActivityElementModel statusActivityElementModel4 = statusActivityElementModel3;
                    if (statusActivityElementModel4.A09 || statusActivityElementModel4.A04 != null || ((str2 = statusActivityElementModel4.A07) != null && str2.length() != 0)) {
                    }
                }
                arrayListA0z.add(obj);
            }
            StatusComposerViewModel.A0D(statusComposerViewModelA06, arrayListA0z);
        }
        StatusComposerViewModel statusComposerViewModelA07 = A06(c1791LFi);
        List list = statusComposerViewModelA07.A0G;
        ArrayList arrayListA0z2 = 001.A0z();
        for (Object obj2 : list) {
            StatusElementModel.StatusActivityElementModel statusActivityElementModel5 = (StatusElementModel) obj2;
            if (statusActivityElementModel5 instanceof StatusElementModel.StatusActivityElementModel) {
                StatusElementModel.StatusActivityElementModel statusActivityElementModel6 = statusActivityElementModel5;
                if (StatusComposerViewModel.A0P(statusActivityElementModel6, statusActivityElementModel6.A04, statusActivityElementModel6.A07) || statusActivityElementModel6.A00 != null) {
                }
            }
            arrayListA0z2.add(obj2);
        }
        if (arrayListA0z2.size() != statusComposerViewModelA07.A0G.size()) {
            StatusComposerViewModel.A0D(statusComposerViewModelA07, arrayListA0z2);
        }
        A06(c1791LFi).A0f(null);
        A06(c1791LFi).A0Y();
        c1791LFi.A0B();
        if (z || statusElementType != statusElementType2) {
            return;
        }
        StatusComposerViewModel statusComposerViewModelA08 = A06(c1791LFi);
        List list2 = statusComposerViewModelA08.A0G;
        ArrayList arrayListA0z3 = 001.A0z();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            AbstractC1603L6w.A1W(arrayListA0z3, it);
        }
        Object objA12 = QJb.A12(arrayListA0z3);
        if (!(objA12 instanceof StatusElementModel.StatusActivityElementModel) || (statusActivityElementModel2 = (StatusElementModel.StatusActivityElementModel) objA12) == null || (str = statusActivityElementModel2.A07) == null) {
            str = "";
        }
        if (StatusComposerViewModel.A0N(statusComposerViewModelA08, str)) {
            2OW r2 = (2OW) 19I.A0F(statusComposerViewModelA08.A0m);
            FbUserSession fbUserSession = statusComposerViewModelA08.A00;
            if (fbUserSession == null) {
                18k.A1I();
                throw 0S4.createAndThrow();
            }
            if (r2.A0G(fbUserSession, (0ry) 19I.A0F(statusComposerViewModelA08.A0g))) {
                statusComposerViewModelA08.A0V();
                List list3 = statusComposerViewModelA08.A0G;
                ArrayList arrayListA0z4 = 001.A0z();
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    AbstractC1603L6w.A1W(arrayListA0z4, it2);
                }
                Object objA13 = QJb.A12(arrayListA0z4);
                if ((objA13 instanceof StatusElementModel.StatusActivityElementModel) && (statusActivityElementModel = (StatusElementModel.StatusActivityElementModel) objA13) != null && StatusComposerViewModel.A0M(statusComposerViewModelA08, statusActivityElementModel, str, true)) {
                    return;
                }
                StatusComposerViewModel.A0F(statusComposerViewModelA08, null, false, false, true);
                return;
            }
        }
        StatusComposerViewModel.A0C(statusComposerViewModelA08, str, false);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    public static final void A0e(C1791LFi c1791LFi, boolean z) {
        boolean z2;
        if (!z) {
            z2 = c1791LFi.A0o.A03 == 0Rv.A01;
        }
        MYX myx = c1791LFi.A0o;
        int i = myx.A00 + 1;
        myx.A00 = i;
        LithoView lithoView = c1791LFi.A08;
        if (lithoView == null) {
            Fv3.A18();
            throw 0S4.createAndThrow();
        }
        lithoView.postDelayed(new NC1(c1791LFi, i, 0, 0, false, z2), 50L);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:101:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e7 A[PHI: r13
      0x00e7: PHI (r13v1 X.Lbm) = (r13v0 X.Lbm), (r13v2 X.Lbm), (r13v3 X.Lbm), (r13v4 X.Lbm), (r13v5 X.Lbm) binds: [B:3:0x0004, B:60:0x00dc, B:53:0x00b9, B:9:0x0016, B:61:0x00e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:78:0x0120  */
    /* JADX WARN: Code duplicated, block: B:80:0x0128  */
    /* JADX WARN: Code duplicated, block: B:84:0x013d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0142  */
    /* JADX WARN: Code duplicated, block: B:86:0x0147  */
    /* JADX WARN: Code duplicated, block: B:88:0x014f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0154  */
    /* JADX WARN: Code duplicated, block: B:91:0x0167  */
    /* JADX WARN: Code duplicated, block: B:92:0x016c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0173  */
    /* JADX WARN: Code duplicated, block: B:96:0x019d  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a1  */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x00ef, please report this as an issue */
    private final void A0f(C2425Lbm c2425Lbm) throws 0S4, 0Up {
        InterfaceC6667NQm interfaceC6667NQm;
        NotesAudienceControlType notesAudienceControlType;
        NotesAudienceControlType notesAudienceControlType2;
        boolean z;
        InterfaceC6666NQl interfaceC6666NQlA04;
        C5823Mw7 c5823Mw7;
        4aA r7;
        2bM r6;
        StatusComposerFragmentConfig statusComposerFragmentConfig;
        8eU r5;
        2lG r3;
        FbUserSessionImpl fbUserSessionImpl;
        C2524Lds c2524Lds;
        long j;
        C5832MwG c5832MwG;
        StatusComposerViewModel statusComposerViewModelA06;
        List list;
        List listA1O;
        C2524Lds c2524Lds2;
        NotesSettingsCreationController notesSettingsCreationController;
        C2523Ldq c2523LdqA0k = AbstractC1602L6v.A0k(this);
        if (c2425Lbm != null) {
            interfaceC6667NQm = c2523LdqA0k.A01;
            notesAudienceControlType = c2425Lbm.A00;
            notesAudienceControlType2 = NotesAudienceControlType.CLOSE_FRIENDS;
            if (notesAudienceControlType == notesAudienceControlType2) {
                z = A06(this).A02 == notesAudienceControlType2;
            }
            if (z || !(csz.areEqual(interfaceC6667NQm, C5828MwC.A00) || csz.areEqual(interfaceC6667NQm, C5829MwD.A00))) {
                interfaceC6666NQlA04 = A04(interfaceC6667NQm);
                if (interfaceC6666NQlA04 instanceof C5823Mw7) {
                    c5823Mw7 = (C5823Mw7) interfaceC6666NQlA04;
                    if (!z) {
                        c5823Mw7 = null;
                        A0Y(this, c2425Lbm);
                    }
                } else {
                    c5823Mw7 = null;
                    A0Y(this, c2425Lbm);
                }
                r7 = (4aA) this.A0r.getValue();
                r6 = 2bM.A0t;
                statusComposerFragmentConfig = this.A0C;
                if (statusComposerFragmentConfig == null) {
                    csz.A0x("config");
                } else {
                    r5 = statusComposerFragmentConfig.A01;
                    r3 = 2lG.A1q;
                    fbUserSessionImpl = this.A06;
                    if (fbUserSessionImpl == null) {
                        18k.A1I();
                    } else {
                        4aA.A05(r3, statusComposerFragmentConfig.A00, r5, r6, r7, 18l.A0Z(fbUserSessionImpl.A00), (Long) null, (Long) null, (Long) null);
                        c2524Lds = this.A09;
                        if (c2524Lds != null) {
                            j = c2524Lds.A02.A00;
                            if (c5823Mw7 == null) {
                                A0Z(this, c2425Lbm, j);
                                AbstractC1603L6w.A19(this);
                                A0O(this);
                                return;
                            }
                            String str = c5823Mw7.A00;
                            boolean z2 = c5823Mw7.A01;
                            String strA0f = 18l.A0f();
                            Integer num = 0Rv.A00;
                            String str2 = AbstractC1601L6u.A0f(this).A02;
                            c5832MwG = new C5832MwG();
                            c5832MwG.A03 = strA0f;
                            c5832MwG.A01 = str;
                            c5832MwG.A04 = z2;
                            c5832MwG.A00 = num;
                            c5832MwG.A02 = str2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            statusComposerViewModelA06 = A06(this);
                            if (statusComposerViewModelA06.A04 == null) {
                                list = c2425Lbm.A03;
                                if (list != null) {
                                    listA1O = QJb.A1O(list);
                                } else {
                                    listA1O = null;
                                }
                                NotesAudienceControlType notesAudienceControlType3 = c2425Lbm.A00;
                                NotesAudienceListType notesAudienceListType = c2425Lbm.A01;
                                String str3 = c2425Lbm.A02;
                                csz.A0n(notesAudienceControlType3);
                                csz.A0g(str3);
                                C2425Lbm c2425Lbm2 = new C2425Lbm();
                                c2425Lbm2.A00 = notesAudienceControlType3;
                                c2425Lbm2.A01 = notesAudienceListType;
                                c2425Lbm2.A03 = listA1O;
                                c2425Lbm2.A02 = str3;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C4321MKs c4321MKs = new C4321MKs();
                                c4321MKs.A01 = c5832MwG;
                                c4321MKs.A02 = c2425Lbm2;
                                c4321MKs.A00 = j;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                statusComposerViewModelA06.A04 = c4321MKs;
                                A0K(c5832MwG, false);
                                return;
                            }
                            return;
                        }
                        AbstractC1600L6t.A1E();
                    }
                }
            } else {
                A0P(this);
                if (!csz.areEqual(interfaceC6667NQm, C5829MwD.A00)) {
                    return;
                }
                Context context = this.A00;
                if (context != null) {
                    A0c(this, context.getString(2132038389));
                    return;
                }
                AbstractC1600L6t.A1A();
            }
        } else if (A06(this).A0l()) {
            C5054Mg8 c5054Mg8 = C5054Mg8.A00;
            Context context2 = this.A00;
            if (context2 == null) {
                AbstractC1600L6t.A1A();
            } else {
                AudienceType audienceType = A06(this).A01;
                NotesSettingsCreationController notesSettingsCreationController2 = this.A0A;
                if (notesSettingsCreationController2 == null) {
                    AbstractC1600L6t.A17();
                } else {
                    c2425Lbm = c5054Mg8.A00(context2, audienceType, notesSettingsCreationController2);
                    interfaceC6667NQm = c2523LdqA0k.A01;
                    notesAudienceControlType = c2425Lbm.A00;
                    notesAudienceControlType2 = NotesAudienceControlType.CLOSE_FRIENDS;
                    if (notesAudienceControlType == notesAudienceControlType2) {
                        if (A06(this).A02 == notesAudienceControlType2) {
                        }
                    }
                    if (z) {
                        interfaceC6666NQlA04 = A04(interfaceC6667NQm);
                        if (interfaceC6666NQlA04 instanceof C5823Mw7) {
                            c5823Mw7 = (C5823Mw7) interfaceC6666NQlA04;
                            if (!z) {
                                c5823Mw7 = null;
                                A0Y(this, c2425Lbm);
                            }
                        } else {
                            c5823Mw7 = null;
                            A0Y(this, c2425Lbm);
                        }
                        r7 = (4aA) this.A0r.getValue();
                        r6 = 2bM.A0t;
                        statusComposerFragmentConfig = this.A0C;
                        if (statusComposerFragmentConfig == null) {
                            csz.A0x("config");
                        } else {
                            r5 = statusComposerFragmentConfig.A01;
                            r3 = 2lG.A1q;
                            fbUserSessionImpl = this.A06;
                            if (fbUserSessionImpl == null) {
                                18k.A1I();
                            } else {
                                4aA.A05(r3, statusComposerFragmentConfig.A00, r5, r6, r7, 18l.A0Z(fbUserSessionImpl.A00), (Long) null, (Long) null, (Long) null);
                                c2524Lds = this.A09;
                                if (c2524Lds != null) {
                                    j = c2524Lds.A02.A00;
                                    if (c5823Mw7 == null) {
                                        A0Z(this, c2425Lbm, j);
                                        AbstractC1603L6w.A19(this);
                                        A0O(this);
                                        return;
                                    }
                                    String str4 = c5823Mw7.A00;
                                    boolean z3 = c5823Mw7.A01;
                                    String strA0f2 = 18l.A0f();
                                    Integer num2 = 0Rv.A00;
                                    String str5 = AbstractC1601L6u.A0f(this).A02;
                                    c5832MwG = new C5832MwG();
                                    c5832MwG.A03 = strA0f2;
                                    c5832MwG.A01 = str4;
                                    c5832MwG.A04 = z3;
                                    c5832MwG.A00 = num2;
                                    c5832MwG.A02 = str5;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    statusComposerViewModelA06 = A06(this);
                                    if (statusComposerViewModelA06.A04 == null) {
                                        list = c2425Lbm.A03;
                                        if (list != null) {
                                            listA1O = QJb.A1O(list);
                                        } else {
                                            listA1O = null;
                                        }
                                        NotesAudienceControlType notesAudienceControlType4 = c2425Lbm.A00;
                                        NotesAudienceListType notesAudienceListType2 = c2425Lbm.A01;
                                        String str6 = c2425Lbm.A02;
                                        csz.A0n(notesAudienceControlType4);
                                        csz.A0g(str6);
                                        C2425Lbm c2425Lbm3 = new C2425Lbm();
                                        c2425Lbm3.A00 = notesAudienceControlType4;
                                        c2425Lbm3.A01 = notesAudienceListType2;
                                        c2425Lbm3.A03 = listA1O;
                                        c2425Lbm3.A02 = str6;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        C4321MKs c4321MKs2 = new C4321MKs();
                                        c4321MKs2.A01 = c5832MwG;
                                        c4321MKs2.A02 = c2425Lbm3;
                                        c4321MKs2.A00 = j;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        statusComposerViewModelA06.A04 = c4321MKs2;
                                        A0K(c5832MwG, false);
                                        return;
                                    }
                                    return;
                                }
                                AbstractC1600L6t.A1E();
                            }
                        }
                    } else {
                        interfaceC6666NQlA04 = A04(interfaceC6667NQm);
                        if (interfaceC6666NQlA04 instanceof C5823Mw7) {
                            c5823Mw7 = (C5823Mw7) interfaceC6666NQlA04;
                            if (!z) {
                                c5823Mw7 = null;
                                A0Y(this, c2425Lbm);
                            }
                        } else {
                            c5823Mw7 = null;
                            A0Y(this, c2425Lbm);
                        }
                        r7 = (4aA) this.A0r.getValue();
                        r6 = 2bM.A0t;
                        statusComposerFragmentConfig = this.A0C;
                        if (statusComposerFragmentConfig == null) {
                            csz.A0x("config");
                        } else {
                            r5 = statusComposerFragmentConfig.A01;
                            r3 = 2lG.A1q;
                            fbUserSessionImpl = this.A06;
                            if (fbUserSessionImpl == null) {
                                18k.A1I();
                            } else {
                                4aA.A05(r3, statusComposerFragmentConfig.A00, r5, r6, r7, 18l.A0Z(fbUserSessionImpl.A00), (Long) null, (Long) null, (Long) null);
                                c2524Lds = this.A09;
                                if (c2524Lds != null) {
                                    j = c2524Lds.A02.A00;
                                    if (c5823Mw7 == null) {
                                        A0Z(this, c2425Lbm, j);
                                        AbstractC1603L6w.A19(this);
                                        A0O(this);
                                        return;
                                    }
                                    String str7 = c5823Mw7.A00;
                                    boolean z4 = c5823Mw7.A01;
                                    String strA0f3 = 18l.A0f();
                                    Integer num3 = 0Rv.A00;
                                    String str8 = AbstractC1601L6u.A0f(this).A02;
                                    c5832MwG = new C5832MwG();
                                    c5832MwG.A03 = strA0f3;
                                    c5832MwG.A01 = str7;
                                    c5832MwG.A04 = z4;
                                    c5832MwG.A00 = num3;
                                    c5832MwG.A02 = str8;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    statusComposerViewModelA06 = A06(this);
                                    if (statusComposerViewModelA06.A04 == null) {
                                        list = c2425Lbm.A03;
                                        if (list != null) {
                                            listA1O = QJb.A1O(list);
                                        } else {
                                            listA1O = null;
                                        }
                                        NotesAudienceControlType notesAudienceControlType5 = c2425Lbm.A00;
                                        NotesAudienceListType notesAudienceListType3 = c2425Lbm.A01;
                                        String str9 = c2425Lbm.A02;
                                        csz.A0n(notesAudienceControlType5);
                                        csz.A0g(str9);
                                        C2425Lbm c2425Lbm4 = new C2425Lbm();
                                        c2425Lbm4.A00 = notesAudienceControlType5;
                                        c2425Lbm4.A01 = notesAudienceListType3;
                                        c2425Lbm4.A03 = listA1O;
                                        c2425Lbm4.A02 = str9;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        C4321MKs c4321MKs3 = new C4321MKs();
                                        c4321MKs3.A01 = c5832MwG;
                                        c4321MKs3.A02 = c2425Lbm4;
                                        c4321MKs3.A00 = j;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        statusComposerViewModelA06.A04 = c4321MKs3;
                                        A0K(c5832MwG, false);
                                        return;
                                    }
                                    return;
                                }
                                AbstractC1600L6t.A1E();
                            }
                        }
                    }
                }
            }
        } else if (c2523LdqA0k.A07) {
            c2425Lbm = c2523LdqA0k.A03;
            if (c2425Lbm != null) {
                interfaceC6667NQm = c2523LdqA0k.A01;
                notesAudienceControlType = c2425Lbm.A00;
                notesAudienceControlType2 = NotesAudienceControlType.CLOSE_FRIENDS;
                if (notesAudienceControlType == notesAudienceControlType2) {
                    if (A06(this).A02 == notesAudienceControlType2) {
                    }
                }
                if (z) {
                    interfaceC6666NQlA04 = A04(interfaceC6667NQm);
                    if (interfaceC6666NQlA04 instanceof C5823Mw7) {
                        c5823Mw7 = (C5823Mw7) interfaceC6666NQlA04;
                        if (!z) {
                            c5823Mw7 = null;
                            A0Y(this, c2425Lbm);
                        }
                    } else {
                        c5823Mw7 = null;
                        A0Y(this, c2425Lbm);
                    }
                    r7 = (4aA) this.A0r.getValue();
                    r6 = 2bM.A0t;
                    statusComposerFragmentConfig = this.A0C;
                    if (statusComposerFragmentConfig == null) {
                        csz.A0x("config");
                    } else {
                        r5 = statusComposerFragmentConfig.A01;
                        r3 = 2lG.A1q;
                        fbUserSessionImpl = this.A06;
                        if (fbUserSessionImpl == null) {
                            18k.A1I();
                        } else {
                            4aA.A05(r3, statusComposerFragmentConfig.A00, r5, r6, r7, 18l.A0Z(fbUserSessionImpl.A00), (Long) null, (Long) null, (Long) null);
                            c2524Lds = this.A09;
                            if (c2524Lds != null) {
                                j = c2524Lds.A02.A00;
                                if (c5823Mw7 == null) {
                                    A0Z(this, c2425Lbm, j);
                                    AbstractC1603L6w.A19(this);
                                    A0O(this);
                                    return;
                                }
                                String str10 = c5823Mw7.A00;
                                boolean z5 = c5823Mw7.A01;
                                String strA0f4 = 18l.A0f();
                                Integer num4 = 0Rv.A00;
                                String str11 = AbstractC1601L6u.A0f(this).A02;
                                c5832MwG = new C5832MwG();
                                c5832MwG.A03 = strA0f4;
                                c5832MwG.A01 = str10;
                                c5832MwG.A04 = z5;
                                c5832MwG.A00 = num4;
                                c5832MwG.A02 = str11;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                statusComposerViewModelA06 = A06(this);
                                if (statusComposerViewModelA06.A04 == null) {
                                    list = c2425Lbm.A03;
                                    if (list != null) {
                                        listA1O = QJb.A1O(list);
                                    } else {
                                        listA1O = null;
                                    }
                                    NotesAudienceControlType notesAudienceControlType6 = c2425Lbm.A00;
                                    NotesAudienceListType notesAudienceListType4 = c2425Lbm.A01;
                                    String str12 = c2425Lbm.A02;
                                    csz.A0n(notesAudienceControlType6);
                                    csz.A0g(str12);
                                    C2425Lbm c2425Lbm5 = new C2425Lbm();
                                    c2425Lbm5.A00 = notesAudienceControlType6;
                                    c2425Lbm5.A01 = notesAudienceListType4;
                                    c2425Lbm5.A03 = listA1O;
                                    c2425Lbm5.A02 = str12;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C4321MKs c4321MKs4 = new C4321MKs();
                                    c4321MKs4.A01 = c5832MwG;
                                    c4321MKs4.A02 = c2425Lbm5;
                                    c4321MKs4.A00 = j;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    statusComposerViewModelA06.A04 = c4321MKs4;
                                    A0K(c5832MwG, false);
                                    return;
                                }
                                return;
                            }
                            AbstractC1600L6t.A1E();
                        }
                    }
                } else {
                    interfaceC6666NQlA04 = A04(interfaceC6667NQm);
                    if (interfaceC6666NQlA04 instanceof C5823Mw7) {
                        c5823Mw7 = (C5823Mw7) interfaceC6666NQlA04;
                        if (!z) {
                            c5823Mw7 = null;
                            A0Y(this, c2425Lbm);
                        }
                    } else {
                        c5823Mw7 = null;
                        A0Y(this, c2425Lbm);
                    }
                    r7 = (4aA) this.A0r.getValue();
                    r6 = 2bM.A0t;
                    statusComposerFragmentConfig = this.A0C;
                    if (statusComposerFragmentConfig == null) {
                        csz.A0x("config");
                    } else {
                        r5 = statusComposerFragmentConfig.A01;
                        r3 = 2lG.A1q;
                        fbUserSessionImpl = this.A06;
                        if (fbUserSessionImpl == null) {
                            18k.A1I();
                        } else {
                            4aA.A05(r3, statusComposerFragmentConfig.A00, r5, r6, r7, 18l.A0Z(fbUserSessionImpl.A00), (Long) null, (Long) null, (Long) null);
                            c2524Lds = this.A09;
                            if (c2524Lds != null) {
                                j = c2524Lds.A02.A00;
                                if (c5823Mw7 == null) {
                                    A0Z(this, c2425Lbm, j);
                                    AbstractC1603L6w.A19(this);
                                    A0O(this);
                                    return;
                                }
                                String str13 = c5823Mw7.A00;
                                boolean z6 = c5823Mw7.A01;
                                String strA0f5 = 18l.A0f();
                                Integer num5 = 0Rv.A00;
                                String str14 = AbstractC1601L6u.A0f(this).A02;
                                c5832MwG = new C5832MwG();
                                c5832MwG.A03 = strA0f5;
                                c5832MwG.A01 = str13;
                                c5832MwG.A04 = z6;
                                c5832MwG.A00 = num5;
                                c5832MwG.A02 = str14;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                statusComposerViewModelA06 = A06(this);
                                if (statusComposerViewModelA06.A04 == null) {
                                    list = c2425Lbm.A03;
                                    if (list != null) {
                                        listA1O = QJb.A1O(list);
                                    } else {
                                        listA1O = null;
                                    }
                                    NotesAudienceControlType notesAudienceControlType7 = c2425Lbm.A00;
                                    NotesAudienceListType notesAudienceListType5 = c2425Lbm.A01;
                                    String str15 = c2425Lbm.A02;
                                    csz.A0n(notesAudienceControlType7);
                                    csz.A0g(str15);
                                    C2425Lbm c2425Lbm6 = new C2425Lbm();
                                    c2425Lbm6.A00 = notesAudienceControlType7;
                                    c2425Lbm6.A01 = notesAudienceListType5;
                                    c2425Lbm6.A03 = listA1O;
                                    c2425Lbm6.A02 = str15;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C4321MKs c4321MKs5 = new C4321MKs();
                                    c4321MKs5.A01 = c5832MwG;
                                    c4321MKs5.A02 = c2425Lbm6;
                                    c4321MKs5.A00 = j;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    statusComposerViewModelA06.A04 = c4321MKs5;
                                    A0K(c5832MwG, false);
                                    return;
                                }
                                return;
                            }
                            AbstractC1600L6t.A1E();
                        }
                    }
                }
            } else {
                NotesSettingsCreationController notesSettingsCreationController3 = this.A0A;
                if (notesSettingsCreationController3 == null) {
                    csz.A0x("notesSettingsCreationController");
                } else {
                    Context context3 = this.A00;
                    if (context3 == null) {
                        AbstractC1600L6t.A1A();
                    } else {
                        C2422Lbj c2422LbjA04 = notesSettingsCreationController3.A04(context3, true);
                        NotesAudienceControlType notesAudienceControlTypeA01 = c2422LbjA04.A01;
                        if (notesAudienceControlTypeA01 != null) {
                            notesSettingsCreationController = this.A0A;
                            if (notesSettingsCreationController == null) {
                                csz.A0x("notesSettingsCreationController");
                            } else {
                                c2425Lbm = MS9.A00(notesAudienceControlTypeA01, notesSettingsCreationController, c2422LbjA04.A02);
                                interfaceC6667NQm = c2523LdqA0k.A01;
                                notesAudienceControlType = c2425Lbm.A00;
                                notesAudienceControlType2 = NotesAudienceControlType.CLOSE_FRIENDS;
                                if (notesAudienceControlType == notesAudienceControlType2) {
                                    if (A06(this).A02 == notesAudienceControlType2) {
                                    }
                                }
                                if (z) {
                                    interfaceC6666NQlA04 = A04(interfaceC6667NQm);
                                    if (interfaceC6666NQlA04 instanceof C5823Mw7) {
                                        c5823Mw7 = (C5823Mw7) interfaceC6666NQlA04;
                                        if (!z) {
                                            c5823Mw7 = null;
                                            A0Y(this, c2425Lbm);
                                        }
                                    } else {
                                        c5823Mw7 = null;
                                        A0Y(this, c2425Lbm);
                                    }
                                    r7 = (4aA) this.A0r.getValue();
                                    r6 = 2bM.A0t;
                                    statusComposerFragmentConfig = this.A0C;
                                    if (statusComposerFragmentConfig == null) {
                                        csz.A0x("config");
                                    } else {
                                        r5 = statusComposerFragmentConfig.A01;
                                        r3 = 2lG.A1q;
                                        fbUserSessionImpl = this.A06;
                                        if (fbUserSessionImpl == null) {
                                            18k.A1I();
                                        } else {
                                            4aA.A05(r3, statusComposerFragmentConfig.A00, r5, r6, r7, 18l.A0Z(fbUserSessionImpl.A00), (Long) null, (Long) null, (Long) null);
                                            c2524Lds = this.A09;
                                            if (c2524Lds != null) {
                                                j = c2524Lds.A02.A00;
                                                if (c5823Mw7 == null) {
                                                    A0Z(this, c2425Lbm, j);
                                                    AbstractC1603L6w.A19(this);
                                                    A0O(this);
                                                    return;
                                                }
                                                String str16 = c5823Mw7.A00;
                                                boolean z7 = c5823Mw7.A01;
                                                String strA0f6 = 18l.A0f();
                                                Integer num6 = 0Rv.A00;
                                                String str17 = AbstractC1601L6u.A0f(this).A02;
                                                c5832MwG = new C5832MwG();
                                                c5832MwG.A03 = strA0f6;
                                                c5832MwG.A01 = str16;
                                                c5832MwG.A04 = z7;
                                                c5832MwG.A00 = num6;
                                                c5832MwG.A02 = str17;
                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                statusComposerViewModelA06 = A06(this);
                                                if (statusComposerViewModelA06.A04 == null) {
                                                    list = c2425Lbm.A03;
                                                    if (list != null) {
                                                        listA1O = QJb.A1O(list);
                                                    } else {
                                                        listA1O = null;
                                                    }
                                                    NotesAudienceControlType notesAudienceControlType8 = c2425Lbm.A00;
                                                    NotesAudienceListType notesAudienceListType6 = c2425Lbm.A01;
                                                    String str18 = c2425Lbm.A02;
                                                    csz.A0n(notesAudienceControlType8);
                                                    csz.A0g(str18);
                                                    C2425Lbm c2425Lbm7 = new C2425Lbm();
                                                    c2425Lbm7.A00 = notesAudienceControlType8;
                                                    c2425Lbm7.A01 = notesAudienceListType6;
                                                    c2425Lbm7.A03 = listA1O;
                                                    c2425Lbm7.A02 = str18;
                                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    C4321MKs c4321MKs6 = new C4321MKs();
                                                    c4321MKs6.A01 = c5832MwG;
                                                    c4321MKs6.A02 = c2425Lbm7;
                                                    c4321MKs6.A00 = j;
                                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    statusComposerViewModelA06.A04 = c4321MKs6;
                                                    A0K(c5832MwG, false);
                                                    return;
                                                }
                                                return;
                                            }
                                            AbstractC1600L6t.A1E();
                                        }
                                    }
                                } else {
                                    interfaceC6666NQlA04 = A04(interfaceC6667NQm);
                                    if (interfaceC6666NQlA04 instanceof C5823Mw7) {
                                        c5823Mw7 = (C5823Mw7) interfaceC6666NQlA04;
                                        if (!z) {
                                            c5823Mw7 = null;
                                            A0Y(this, c2425Lbm);
                                        }
                                    } else {
                                        c5823Mw7 = null;
                                        A0Y(this, c2425Lbm);
                                    }
                                    r7 = (4aA) this.A0r.getValue();
                                    r6 = 2bM.A0t;
                                    statusComposerFragmentConfig = this.A0C;
                                    if (statusComposerFragmentConfig == null) {
                                        csz.A0x("config");
                                    } else {
                                        r5 = statusComposerFragmentConfig.A01;
                                        r3 = 2lG.A1q;
                                        fbUserSessionImpl = this.A06;
                                        if (fbUserSessionImpl == null) {
                                            18k.A1I();
                                        } else {
                                            4aA.A05(r3, statusComposerFragmentConfig.A00, r5, r6, r7, 18l.A0Z(fbUserSessionImpl.A00), (Long) null, (Long) null, (Long) null);
                                            c2524Lds = this.A09;
                                            if (c2524Lds != null) {
                                                j = c2524Lds.A02.A00;
                                                if (c5823Mw7 == null) {
                                                    A0Z(this, c2425Lbm, j);
                                                    AbstractC1603L6w.A19(this);
                                                    A0O(this);
                                                    return;
                                                }
                                                String str19 = c5823Mw7.A00;
                                                boolean z8 = c5823Mw7.A01;
                                                String strA0f7 = 18l.A0f();
                                                Integer num7 = 0Rv.A00;
                                                String str110 = AbstractC1601L6u.A0f(this).A02;
                                                c5832MwG = new C5832MwG();
                                                c5832MwG.A03 = strA0f7;
                                                c5832MwG.A01 = str19;
                                                c5832MwG.A04 = z8;
                                                c5832MwG.A00 = num7;
                                                c5832MwG.A02 = str110;
                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                statusComposerViewModelA06 = A06(this);
                                                if (statusComposerViewModelA06.A04 == null) {
                                                    list = c2425Lbm.A03;
                                                    if (list != null) {
                                                        listA1O = QJb.A1O(list);
                                                    } else {
                                                        listA1O = null;
                                                    }
                                                    NotesAudienceControlType notesAudienceControlType9 = c2425Lbm.A00;
                                                    NotesAudienceListType notesAudienceListType7 = c2425Lbm.A01;
                                                    String str111 = c2425Lbm.A02;
                                                    csz.A0n(notesAudienceControlType9);
                                                    csz.A0g(str111);
                                                    C2425Lbm c2425Lbm8 = new C2425Lbm();
                                                    c2425Lbm8.A00 = notesAudienceControlType9;
                                                    c2425Lbm8.A01 = notesAudienceListType7;
                                                    c2425Lbm8.A03 = listA1O;
                                                    c2425Lbm8.A02 = str111;
                                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    C4321MKs c4321MKs7 = new C4321MKs();
                                                    c4321MKs7.A01 = c5832MwG;
                                                    c4321MKs7.A02 = c2425Lbm8;
                                                    c4321MKs7.A00 = j;
                                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    statusComposerViewModelA06.A04 = c4321MKs7;
                                                    A0K(c5832MwG, false);
                                                    return;
                                                }
                                                return;
                                            }
                                            AbstractC1600L6t.A1E();
                                        }
                                    }
                                }
                            }
                        } else {
                            NotesSettingsCreationController notesSettingsCreationController4 = this.A0A;
                            if (notesSettingsCreationController4 == null) {
                                csz.A0x("notesSettingsCreationController");
                            } else {
                                notesAudienceControlTypeA01 = NotesSettingsCreationController.A01(notesSettingsCreationController4);
                                19I.A0F(this.A0k);
                                if (this.A06 == null) {
                                    18k.A1I();
                                } else {
                                    if (!18k.A1Y(1B2.A06(), 2378185531402890769L) && notesAudienceControlTypeA01 == NotesAudienceControlType.CONTACTS) {
                                        notesAudienceControlTypeA01 = NotesAudienceControlType.FRIENDS;
                                    }
                                    notesSettingsCreationController = this.A0A;
                                    if (notesSettingsCreationController == null) {
                                        csz.A0x("notesSettingsCreationController");
                                    } else {
                                        c2425Lbm = MS9.A00(notesAudienceControlTypeA01, notesSettingsCreationController, c2422LbjA04.A02);
                                        interfaceC6667NQm = c2523LdqA0k.A01;
                                        notesAudienceControlType = c2425Lbm.A00;
                                        notesAudienceControlType2 = NotesAudienceControlType.CLOSE_FRIENDS;
                                        if (notesAudienceControlType == notesAudienceControlType2) {
                                            if (A06(this).A02 == notesAudienceControlType2) {
                                            }
                                        }
                                        if (z) {
                                            interfaceC6666NQlA04 = A04(interfaceC6667NQm);
                                            if (interfaceC6666NQlA04 instanceof C5823Mw7) {
                                                c5823Mw7 = (C5823Mw7) interfaceC6666NQlA04;
                                                if (!z) {
                                                    c5823Mw7 = null;
                                                    A0Y(this, c2425Lbm);
                                                }
                                            } else {
                                                c5823Mw7 = null;
                                                A0Y(this, c2425Lbm);
                                            }
                                            r7 = (4aA) this.A0r.getValue();
                                            r6 = 2bM.A0t;
                                            statusComposerFragmentConfig = this.A0C;
                                            if (statusComposerFragmentConfig == null) {
                                                csz.A0x("config");
                                            } else {
                                                r5 = statusComposerFragmentConfig.A01;
                                                r3 = 2lG.A1q;
                                                fbUserSessionImpl = this.A06;
                                                if (fbUserSessionImpl == null) {
                                                    18k.A1I();
                                                } else {
                                                    4aA.A05(r3, statusComposerFragmentConfig.A00, r5, r6, r7, 18l.A0Z(fbUserSessionImpl.A00), (Long) null, (Long) null, (Long) null);
                                                    c2524Lds = this.A09;
                                                    if (c2524Lds != null) {
                                                        j = c2524Lds.A02.A00;
                                                        if (c5823Mw7 == null) {
                                                            A0Z(this, c2425Lbm, j);
                                                            AbstractC1603L6w.A19(this);
                                                            A0O(this);
                                                            return;
                                                        }
                                                        String str112 = c5823Mw7.A00;
                                                        boolean z9 = c5823Mw7.A01;
                                                        String strA0f8 = 18l.A0f();
                                                        Integer num8 = 0Rv.A00;
                                                        String str113 = AbstractC1601L6u.A0f(this).A02;
                                                        c5832MwG = new C5832MwG();
                                                        c5832MwG.A03 = strA0f8;
                                                        c5832MwG.A01 = str112;
                                                        c5832MwG.A04 = z9;
                                                        c5832MwG.A00 = num8;
                                                        c5832MwG.A02 = str113;
                                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        statusComposerViewModelA06 = A06(this);
                                                        if (statusComposerViewModelA06.A04 == null) {
                                                            list = c2425Lbm.A03;
                                                            if (list != null) {
                                                                listA1O = QJb.A1O(list);
                                                            } else {
                                                                listA1O = null;
                                                            }
                                                            NotesAudienceControlType notesAudienceControlType10 = c2425Lbm.A00;
                                                            NotesAudienceListType notesAudienceListType8 = c2425Lbm.A01;
                                                            String str114 = c2425Lbm.A02;
                                                            csz.A0n(notesAudienceControlType10);
                                                            csz.A0g(str114);
                                                            C2425Lbm c2425Lbm9 = new C2425Lbm();
                                                            c2425Lbm9.A00 = notesAudienceControlType10;
                                                            c2425Lbm9.A01 = notesAudienceListType8;
                                                            c2425Lbm9.A03 = listA1O;
                                                            c2425Lbm9.A02 = str114;
                                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            C4321MKs c4321MKs8 = new C4321MKs();
                                                            c4321MKs8.A01 = c5832MwG;
                                                            c4321MKs8.A02 = c2425Lbm9;
                                                            c4321MKs8.A00 = j;
                                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            statusComposerViewModelA06.A04 = c4321MKs8;
                                                            A0K(c5832MwG, false);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    AbstractC1600L6t.A1E();
                                                }
                                            }
                                        } else {
                                            interfaceC6666NQlA04 = A04(interfaceC6667NQm);
                                            if (interfaceC6666NQlA04 instanceof C5823Mw7) {
                                                c5823Mw7 = (C5823Mw7) interfaceC6666NQlA04;
                                                if (!z) {
                                                    c5823Mw7 = null;
                                                    A0Y(this, c2425Lbm);
                                                }
                                            } else {
                                                c5823Mw7 = null;
                                                A0Y(this, c2425Lbm);
                                            }
                                            r7 = (4aA) this.A0r.getValue();
                                            r6 = 2bM.A0t;
                                            statusComposerFragmentConfig = this.A0C;
                                            if (statusComposerFragmentConfig == null) {
                                                csz.A0x("config");
                                            } else {
                                                r5 = statusComposerFragmentConfig.A01;
                                                r3 = 2lG.A1q;
                                                fbUserSessionImpl = this.A06;
                                                if (fbUserSessionImpl == null) {
                                                    18k.A1I();
                                                } else {
                                                    4aA.A05(r3, statusComposerFragmentConfig.A00, r5, r6, r7, 18l.A0Z(fbUserSessionImpl.A00), (Long) null, (Long) null, (Long) null);
                                                    c2524Lds = this.A09;
                                                    if (c2524Lds != null) {
                                                        j = c2524Lds.A02.A00;
                                                        if (c5823Mw7 == null) {
                                                            A0Z(this, c2425Lbm, j);
                                                            AbstractC1603L6w.A19(this);
                                                            A0O(this);
                                                            return;
                                                        }
                                                        String str115 = c5823Mw7.A00;
                                                        boolean z10 = c5823Mw7.A01;
                                                        String strA0f9 = 18l.A0f();
                                                        Integer num9 = 0Rv.A00;
                                                        String str116 = AbstractC1601L6u.A0f(this).A02;
                                                        c5832MwG = new C5832MwG();
                                                        c5832MwG.A03 = strA0f9;
                                                        c5832MwG.A01 = str115;
                                                        c5832MwG.A04 = z10;
                                                        c5832MwG.A00 = num9;
                                                        c5832MwG.A02 = str116;
                                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        statusComposerViewModelA06 = A06(this);
                                                        if (statusComposerViewModelA06.A04 == null) {
                                                            list = c2425Lbm.A03;
                                                            if (list != null) {
                                                                listA1O = QJb.A1O(list);
                                                            } else {
                                                                listA1O = null;
                                                            }
                                                            NotesAudienceControlType notesAudienceControlType11 = c2425Lbm.A00;
                                                            NotesAudienceListType notesAudienceListType9 = c2425Lbm.A01;
                                                            String str117 = c2425Lbm.A02;
                                                            csz.A0n(notesAudienceControlType11);
                                                            csz.A0g(str117);
                                                            C2425Lbm c2425Lbm10 = new C2425Lbm();
                                                            c2425Lbm10.A00 = notesAudienceControlType11;
                                                            c2425Lbm10.A01 = notesAudienceListType9;
                                                            c2425Lbm10.A03 = listA1O;
                                                            c2425Lbm10.A02 = str117;
                                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            C4321MKs c4321MKs9 = new C4321MKs();
                                                            c4321MKs9.A01 = c5832MwG;
                                                            c4321MKs9.A02 = c2425Lbm10;
                                                            c4321MKs9.A00 = j;
                                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            statusComposerViewModelA06.A04 = c4321MKs9;
                                                            A0K(c5832MwG, false);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    AbstractC1600L6t.A1E();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            NotesSettingsCreationController notesSettingsCreationController5 = this.A0A;
            if (notesSettingsCreationController5 == null) {
                csz.A0x("notesSettingsCreationController");
            } else {
                C2524Lds c2524Lds3 = this.A09;
                if (c2524Lds3 == null) {
                    csz.A0x("viewDataModel");
                } else {
                    NotesAudienceControlType notesAudienceControlTypeA02 = c2524Lds3.A02.A01;
                    if (notesAudienceControlTypeA02 == null) {
                        notesAudienceControlTypeA02 = NotesSettingsCreationController.A01(notesSettingsCreationController5);
                        19I.A0F(this.A0k);
                        if (this.A06 == null) {
                            18k.A1I();
                        } else {
                            if (!18k.A1Y(1B2.A06(), 2378185531402890769L) && notesAudienceControlTypeA02 == NotesAudienceControlType.CONTACTS) {
                                notesAudienceControlTypeA02 = NotesAudienceControlType.FRIENDS;
                            }
                            c2524Lds2 = this.A09;
                            if (c2524Lds2 == null) {
                                csz.A0x("viewDataModel");
                            } else {
                                c2425Lbm = MS9.A00(notesAudienceControlTypeA02, notesSettingsCreationController5, c2524Lds2.A02.A02);
                                interfaceC6667NQm = c2523LdqA0k.A01;
                                notesAudienceControlType = c2425Lbm.A00;
                                notesAudienceControlType2 = NotesAudienceControlType.CLOSE_FRIENDS;
                                if (notesAudienceControlType == notesAudienceControlType2) {
                                    if (A06(this).A02 == notesAudienceControlType2) {
                                    }
                                }
                                if (z) {
                                    interfaceC6666NQlA04 = A04(interfaceC6667NQm);
                                    if (interfaceC6666NQlA04 instanceof C5823Mw7) {
                                        c5823Mw7 = (C5823Mw7) interfaceC6666NQlA04;
                                        if (!z) {
                                            c5823Mw7 = null;
                                            A0Y(this, c2425Lbm);
                                        }
                                    } else {
                                        c5823Mw7 = null;
                                        A0Y(this, c2425Lbm);
                                    }
                                    r7 = (4aA) this.A0r.getValue();
                                    r6 = 2bM.A0t;
                                    statusComposerFragmentConfig = this.A0C;
                                    if (statusComposerFragmentConfig == null) {
                                        csz.A0x("config");
                                    } else {
                                        r5 = statusComposerFragmentConfig.A01;
                                        r3 = 2lG.A1q;
                                        fbUserSessionImpl = this.A06;
                                        if (fbUserSessionImpl == null) {
                                            18k.A1I();
                                        } else {
                                            4aA.A05(r3, statusComposerFragmentConfig.A00, r5, r6, r7, 18l.A0Z(fbUserSessionImpl.A00), (Long) null, (Long) null, (Long) null);
                                            c2524Lds = this.A09;
                                            if (c2524Lds != null) {
                                                j = c2524Lds.A02.A00;
                                                if (c5823Mw7 == null) {
                                                    A0Z(this, c2425Lbm, j);
                                                    AbstractC1603L6w.A19(this);
                                                    A0O(this);
                                                    return;
                                                }
                                                String str118 = c5823Mw7.A00;
                                                boolean z11 = c5823Mw7.A01;
                                                String strA0f10 = 18l.A0f();
                                                Integer num10 = 0Rv.A00;
                                                String str119 = AbstractC1601L6u.A0f(this).A02;
                                                c5832MwG = new C5832MwG();
                                                c5832MwG.A03 = strA0f10;
                                                c5832MwG.A01 = str118;
                                                c5832MwG.A04 = z11;
                                                c5832MwG.A00 = num10;
                                                c5832MwG.A02 = str119;
                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                statusComposerViewModelA06 = A06(this);
                                                if (statusComposerViewModelA06.A04 == null) {
                                                    list = c2425Lbm.A03;
                                                    if (list != null) {
                                                        listA1O = QJb.A1O(list);
                                                    } else {
                                                        listA1O = null;
                                                    }
                                                    NotesAudienceControlType notesAudienceControlType12 = c2425Lbm.A00;
                                                    NotesAudienceListType notesAudienceListType10 = c2425Lbm.A01;
                                                    String str1110 = c2425Lbm.A02;
                                                    csz.A0n(notesAudienceControlType12);
                                                    csz.A0g(str1110);
                                                    C2425Lbm c2425Lbm11 = new C2425Lbm();
                                                    c2425Lbm11.A00 = notesAudienceControlType12;
                                                    c2425Lbm11.A01 = notesAudienceListType10;
                                                    c2425Lbm11.A03 = listA1O;
                                                    c2425Lbm11.A02 = str1110;
                                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    C4321MKs c4321MKs10 = new C4321MKs();
                                                    c4321MKs10.A01 = c5832MwG;
                                                    c4321MKs10.A02 = c2425Lbm11;
                                                    c4321MKs10.A00 = j;
                                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    statusComposerViewModelA06.A04 = c4321MKs10;
                                                    A0K(c5832MwG, false);
                                                    return;
                                                }
                                                return;
                                            }
                                            AbstractC1600L6t.A1E();
                                        }
                                    }
                                } else {
                                    interfaceC6666NQlA04 = A04(interfaceC6667NQm);
                                    if (interfaceC6666NQlA04 instanceof C5823Mw7) {
                                        c5823Mw7 = (C5823Mw7) interfaceC6666NQlA04;
                                        if (!z) {
                                            c5823Mw7 = null;
                                            A0Y(this, c2425Lbm);
                                        }
                                    } else {
                                        c5823Mw7 = null;
                                        A0Y(this, c2425Lbm);
                                    }
                                    r7 = (4aA) this.A0r.getValue();
                                    r6 = 2bM.A0t;
                                    statusComposerFragmentConfig = this.A0C;
                                    if (statusComposerFragmentConfig == null) {
                                        csz.A0x("config");
                                    } else {
                                        r5 = statusComposerFragmentConfig.A01;
                                        r3 = 2lG.A1q;
                                        fbUserSessionImpl = this.A06;
                                        if (fbUserSessionImpl == null) {
                                            18k.A1I();
                                        } else {
                                            4aA.A05(r3, statusComposerFragmentConfig.A00, r5, r6, r7, 18l.A0Z(fbUserSessionImpl.A00), (Long) null, (Long) null, (Long) null);
                                            c2524Lds = this.A09;
                                            if (c2524Lds != null) {
                                                j = c2524Lds.A02.A00;
                                                if (c5823Mw7 == null) {
                                                    A0Z(this, c2425Lbm, j);
                                                    AbstractC1603L6w.A19(this);
                                                    A0O(this);
                                                    return;
                                                }
                                                String str1111 = c5823Mw7.A00;
                                                boolean z12 = c5823Mw7.A01;
                                                String strA0f11 = 18l.A0f();
                                                Integer num11 = 0Rv.A00;
                                                String str1112 = AbstractC1601L6u.A0f(this).A02;
                                                c5832MwG = new C5832MwG();
                                                c5832MwG.A03 = strA0f11;
                                                c5832MwG.A01 = str1111;
                                                c5832MwG.A04 = z12;
                                                c5832MwG.A00 = num11;
                                                c5832MwG.A02 = str1112;
                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                statusComposerViewModelA06 = A06(this);
                                                if (statusComposerViewModelA06.A04 == null) {
                                                    list = c2425Lbm.A03;
                                                    if (list != null) {
                                                        listA1O = QJb.A1O(list);
                                                    } else {
                                                        listA1O = null;
                                                    }
                                                    NotesAudienceControlType notesAudienceControlType13 = c2425Lbm.A00;
                                                    NotesAudienceListType notesAudienceListType11 = c2425Lbm.A01;
                                                    String str1113 = c2425Lbm.A02;
                                                    csz.A0n(notesAudienceControlType13);
                                                    csz.A0g(str1113);
                                                    C2425Lbm c2425Lbm12 = new C2425Lbm();
                                                    c2425Lbm12.A00 = notesAudienceControlType13;
                                                    c2425Lbm12.A01 = notesAudienceListType11;
                                                    c2425Lbm12.A03 = listA1O;
                                                    c2425Lbm12.A02 = str1113;
                                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    C4321MKs c4321MKs11 = new C4321MKs();
                                                    c4321MKs11.A01 = c5832MwG;
                                                    c4321MKs11.A02 = c2425Lbm12;
                                                    c4321MKs11.A00 = j;
                                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    statusComposerViewModelA06.A04 = c4321MKs11;
                                                    A0K(c5832MwG, false);
                                                    return;
                                                }
                                                return;
                                            }
                                            AbstractC1600L6t.A1E();
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        c2524Lds2 = this.A09;
                        if (c2524Lds2 == null) {
                            csz.A0x("viewDataModel");
                        } else {
                            c2425Lbm = MS9.A00(notesAudienceControlTypeA02, notesSettingsCreationController5, c2524Lds2.A02.A02);
                            interfaceC6667NQm = c2523LdqA0k.A01;
                            notesAudienceControlType = c2425Lbm.A00;
                            notesAudienceControlType2 = NotesAudienceControlType.CLOSE_FRIENDS;
                            if (notesAudienceControlType == notesAudienceControlType2) {
                                if (A06(this).A02 == notesAudienceControlType2) {
                                }
                            }
                            if (z) {
                                interfaceC6666NQlA04 = A04(interfaceC6667NQm);
                                if (interfaceC6666NQlA04 instanceof C5823Mw7) {
                                    c5823Mw7 = (C5823Mw7) interfaceC6666NQlA04;
                                    if (!z) {
                                        c5823Mw7 = null;
                                        A0Y(this, c2425Lbm);
                                    }
                                } else {
                                    c5823Mw7 = null;
                                    A0Y(this, c2425Lbm);
                                }
                                r7 = (4aA) this.A0r.getValue();
                                r6 = 2bM.A0t;
                                statusComposerFragmentConfig = this.A0C;
                                if (statusComposerFragmentConfig == null) {
                                    csz.A0x("config");
                                } else {
                                    r5 = statusComposerFragmentConfig.A01;
                                    r3 = 2lG.A1q;
                                    fbUserSessionImpl = this.A06;
                                    if (fbUserSessionImpl == null) {
                                        18k.A1I();
                                    } else {
                                        4aA.A05(r3, statusComposerFragmentConfig.A00, r5, r6, r7, 18l.A0Z(fbUserSessionImpl.A00), (Long) null, (Long) null, (Long) null);
                                        c2524Lds = this.A09;
                                        if (c2524Lds != null) {
                                            j = c2524Lds.A02.A00;
                                            if (c5823Mw7 == null) {
                                                A0Z(this, c2425Lbm, j);
                                                AbstractC1603L6w.A19(this);
                                                A0O(this);
                                                return;
                                            }
                                            String str1114 = c5823Mw7.A00;
                                            boolean z13 = c5823Mw7.A01;
                                            String strA0f12 = 18l.A0f();
                                            Integer num12 = 0Rv.A00;
                                            String str1115 = AbstractC1601L6u.A0f(this).A02;
                                            c5832MwG = new C5832MwG();
                                            c5832MwG.A03 = strA0f12;
                                            c5832MwG.A01 = str1114;
                                            c5832MwG.A04 = z13;
                                            c5832MwG.A00 = num12;
                                            c5832MwG.A02 = str1115;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            statusComposerViewModelA06 = A06(this);
                                            if (statusComposerViewModelA06.A04 == null) {
                                                list = c2425Lbm.A03;
                                                if (list != null) {
                                                    listA1O = QJb.A1O(list);
                                                } else {
                                                    listA1O = null;
                                                }
                                                NotesAudienceControlType notesAudienceControlType14 = c2425Lbm.A00;
                                                NotesAudienceListType notesAudienceListType12 = c2425Lbm.A01;
                                                String str1116 = c2425Lbm.A02;
                                                csz.A0n(notesAudienceControlType14);
                                                csz.A0g(str1116);
                                                C2425Lbm c2425Lbm13 = new C2425Lbm();
                                                c2425Lbm13.A00 = notesAudienceControlType14;
                                                c2425Lbm13.A01 = notesAudienceListType12;
                                                c2425Lbm13.A03 = listA1O;
                                                c2425Lbm13.A02 = str1116;
                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                C4321MKs c4321MKs12 = new C4321MKs();
                                                c4321MKs12.A01 = c5832MwG;
                                                c4321MKs12.A02 = c2425Lbm13;
                                                c4321MKs12.A00 = j;
                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                statusComposerViewModelA06.A04 = c4321MKs12;
                                                A0K(c5832MwG, false);
                                                return;
                                            }
                                            return;
                                        }
                                        AbstractC1600L6t.A1E();
                                    }
                                }
                            } else {
                                interfaceC6666NQlA04 = A04(interfaceC6667NQm);
                                if (interfaceC6666NQlA04 instanceof C5823Mw7) {
                                    c5823Mw7 = (C5823Mw7) interfaceC6666NQlA04;
                                    if (!z) {
                                        c5823Mw7 = null;
                                        A0Y(this, c2425Lbm);
                                    }
                                } else {
                                    c5823Mw7 = null;
                                    A0Y(this, c2425Lbm);
                                }
                                r7 = (4aA) this.A0r.getValue();
                                r6 = 2bM.A0t;
                                statusComposerFragmentConfig = this.A0C;
                                if (statusComposerFragmentConfig == null) {
                                    csz.A0x("config");
                                } else {
                                    r5 = statusComposerFragmentConfig.A01;
                                    r3 = 2lG.A1q;
                                    fbUserSessionImpl = this.A06;
                                    if (fbUserSessionImpl == null) {
                                        18k.A1I();
                                    } else {
                                        4aA.A05(r3, statusComposerFragmentConfig.A00, r5, r6, r7, 18l.A0Z(fbUserSessionImpl.A00), (Long) null, (Long) null, (Long) null);
                                        c2524Lds = this.A09;
                                        if (c2524Lds != null) {
                                            j = c2524Lds.A02.A00;
                                            if (c5823Mw7 == null) {
                                                A0Z(this, c2425Lbm, j);
                                                AbstractC1603L6w.A19(this);
                                                A0O(this);
                                                return;
                                            }
                                            String str1117 = c5823Mw7.A00;
                                            boolean z14 = c5823Mw7.A01;
                                            String strA0f13 = 18l.A0f();
                                            Integer num13 = 0Rv.A00;
                                            String str1118 = AbstractC1601L6u.A0f(this).A02;
                                            c5832MwG = new C5832MwG();
                                            c5832MwG.A03 = strA0f13;
                                            c5832MwG.A01 = str1117;
                                            c5832MwG.A04 = z14;
                                            c5832MwG.A00 = num13;
                                            c5832MwG.A02 = str1118;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            statusComposerViewModelA06 = A06(this);
                                            if (statusComposerViewModelA06.A04 == null) {
                                                list = c2425Lbm.A03;
                                                if (list != null) {
                                                    listA1O = QJb.A1O(list);
                                                } else {
                                                    listA1O = null;
                                                }
                                                NotesAudienceControlType notesAudienceControlType15 = c2425Lbm.A00;
                                                NotesAudienceListType notesAudienceListType13 = c2425Lbm.A01;
                                                String str1119 = c2425Lbm.A02;
                                                csz.A0n(notesAudienceControlType15);
                                                csz.A0g(str1119);
                                                C2425Lbm c2425Lbm14 = new C2425Lbm();
                                                c2425Lbm14.A00 = notesAudienceControlType15;
                                                c2425Lbm14.A01 = notesAudienceListType13;
                                                c2425Lbm14.A03 = listA1O;
                                                c2425Lbm14.A02 = str1119;
                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                C4321MKs c4321MKs13 = new C4321MKs();
                                                c4321MKs13.A01 = c5832MwG;
                                                c4321MKs13.A02 = c2425Lbm14;
                                                c4321MKs13.A00 = j;
                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                statusComposerViewModelA06.A04 = c4321MKs13;
                                                A0K(c5832MwG, false);
                                                return;
                                            }
                                            return;
                                        }
                                        AbstractC1600L6t.A1E();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    private final void A0g(Runnable runnable, String str, boolean z) {
        if (!z) {
            runnable.run();
            return;
        }
        A0i();
        RunnableC6269N8w runnableC6269N8w = new RunnableC6269N8w(this);
        MYX myx = this.A0o;
        MLB mlb = new MLB();
        mlb.A01 = runnable;
        mlb.A02 = runnableC6269N8w;
        mlb.A03 = str;
        mlb.A00 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        myx.A02 = mlb;
        19I.A06(this.A0Z).A07(runnableC6269N8w, 800L);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:15:0x003d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x0057  */
    private final void A0h(boolean z) throws 0S4 {
        InputMethodManager inputMethodManager;
        LithoView lithoView;
        C2524Lds c2524Lds;
        A0i();
        MYX myx = this.A0o;
        myx.A00++;
        myx.A03 = 0Rv.A00;
        Dhh.A1I(A06(this).A0r, z ? MBL.AWAITING_SURFACE_COMPLETION : MBL.IDLE);
        A0N(this);
        1Pz r1 = A02(this);
        if (r1 == null) {
            inputMethodManager = this.A04;
            if (inputMethodManager == null) {
                AbstractC1600L6t.A1G();
            } else {
                lithoView = this.A08;
                if (lithoView == null) {
                    csz.A0x("lithoView");
                } else {
                    Fv7.A19(lithoView, inputMethodManager);
                    c2524Lds = this.A09;
                    if (c2524Lds == null) {
                        A0H(C2524Lds.A03(c2524Lds, null, null, null, null, null, 49151, false, false, false, false), this);
                        return;
                    }
                    AbstractC1600L6t.A1E();
                }
            }
        } else {
            LithoView lithoView2 = this.A08;
            if (lithoView2 == null) {
                csz.A0x("lithoView");
            } else {
                APp.A08(lithoView2.A0B, r1);
                inputMethodManager = this.A04;
                if (inputMethodManager == null) {
                    AbstractC1600L6t.A1G();
                } else {
                    lithoView = this.A08;
                    if (lithoView == null) {
                        csz.A0x("lithoView");
                    } else {
                        Fv7.A19(lithoView, inputMethodManager);
                        c2524Lds = this.A09;
                        if (c2524Lds == null) {
                            A0H(C2524Lds.A03(c2524Lds, null, null, null, null, null, 49151, false, false, false, false), this);
                            return;
                        }
                        AbstractC1600L6t.A1E();
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    private final boolean A0i() {
        MYX myx = this.A0o;
        MLB mlb = myx.A02;
        if (mlb == null) {
            return false;
        }
        myx.A02 = null;
        Runnable runnable = mlb.A00;
        if (runnable != null) {
            19I.A06(this.A0Z).A04(runnable);
        }
        19I.A06(this.A0Z).A04(mlb.A02);
        String str = mlb.A03;
        if (str == null) {
            return true;
        }
        A06(this).A0h(str);
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    private final boolean A0j() throws 0S4 {
        if (A02(this) == null) {
            return false;
        }
        LithoView lithoView = this.A08;
        if (lithoView != null) {
            return lithoView.findFocus() instanceof EditText;
        }
        Fv3.A18();
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    private final boolean A0o() throws 0S4 {
        if (A06(this).A0G.size() < 3) {
            return false;
        }
        Context context = this.A00;
        if (context == null) {
            AbstractC1600L6t.A1A();
            throw 0S4.createAndThrow();
        }
        A0c(this, context.getString(2132038413));
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:103:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:106:0x0307 A[LOOP:0: B:104:0x0301->B:106:0x0307, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x031e A[LOOP:1: B:108:0x0318->B:110:0x031e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x032c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0332  */
    /* JADX WARN: Code duplicated, block: B:117:0x0335  */
    /* JADX WARN: Code duplicated, block: B:119:0x0339  */
    /* JADX WARN: Code duplicated, block: B:120:0x033e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0342  */
    /* JADX WARN: Code duplicated, block: B:124:0x0356  */
    /* JADX WARN: Code duplicated, block: B:126:0x035a  */
    /* JADX WARN: Code duplicated, block: B:129:0x036e A[LOOP:2: B:127:0x0368->B:129:0x036e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x039c  */
    /* JADX WARN: Code duplicated, block: B:134:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:138:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:142:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:144:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:145:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:147:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:153:0x041d  */
    /* JADX WARN: Code duplicated, block: B:154:0x0422  */
    /* JADX WARN: Code duplicated, block: B:156:0x042a  */
    /* JADX WARN: Code duplicated, block: B:159:0x0436  */
    /* JADX WARN: Code duplicated, block: B:162:0x0447  */
    /* JADX WARN: Code duplicated, block: B:164:0x0452  */
    /* JADX WARN: Code duplicated, block: B:165:0x0457 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:174:0x03c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x03b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x017f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0188  */
    /* JADX WARN: Code duplicated, block: B:49:0x018d  */
    /* JADX WARN: Code duplicated, block: B:51:0x019b  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:57:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:63:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:64:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:65:0x0201  */
    /* JADX WARN: Code duplicated, block: B:67:0x0213  */
    /* JADX WARN: Code duplicated, block: B:83:0x0286  */
    /* JADX WARN: Code duplicated, block: B:85:0x028a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0299  */
    /* JADX WARN: Code duplicated, block: B:89:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:90:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:92:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:93:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:95:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:97:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:99:0x02ea  */
    public void A1e(Bundle bundle) throws 0S4 {
        Parcelable.Creator creator;
        StatusComposerFragmentConfig statusComposerFragmentConfig;
        0YG parentFragmentManager;
        String[] strArr;
        int i;
        C5332Mmc c5332MmcA0f;
        StatusComposerFragmentConfig statusComposerFragmentConfig2;
        MsgrNoteEntryPoint msgrNoteEntryPoint;
        String strA0f;
        EnumC4240MHp enumC4240MHpA03;
        StatusComposerFragmentConfig statusComposerFragmentConfig3;
        List<String> list;
        StatusComposerViewModel statusComposerViewModelA06;
        ArrayList arrayListA02;
        5Jf r0;
        ArrayList arrayListA0z;
        StatusComposerFragmentConfig statusComposerFragmentConfig4;
        Note note;
        List list2;
        StatusComposerViewModel statusComposerViewModelA07;
        ArrayList arrayListA0z2;
        Iterator it;
        List listA1S;
        ArrayList arrayListA0z3;
        Iterator it2;
        List listA1S2;
        5Jf r1;
        0ry r2;
        0ry r3;
        5yS r4;
        long j;
        2OW r5;
        FbUserSession fbUserSession;
        0ry r6;
        FbUserSession fbUserSession2;
        FbUserSession fbUserSession3;
        5yS r7;
        long j2;
        5yS r8;
        long j3;
        MKH mkh = new MKH();
        mkh.A01 = bundle != null ? 18m.A1K(bundle.getBoolean("pending_close_friends_status_share") ? 1 : 0, false) : false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = mkh;
        this.A06 = Fv8.A0E(this);
        this.A00 = requireContext();
        Bundle bundle2 = ((Fragment) this).mArguments;
        if (bundle2 != null) {
            Parcelable parcelable = (Parcelable) 081.A01(bundle2, Parcelable.class, "config_key");
            Object objA0z = AbstractC1601L6u.A0z(StatusComposerFragmentConfig.class);
            if (!(objA0z instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0z) == null) {
                throw AbstractC1603L6w.A0i(StatusComposerFragmentConfig.class);
            }
            StatusComposerFragmentConfig statusComposerFragmentConfig5 = (StatusComposerFragmentConfig) ((Parcelable) 0Da.A01(creator, parcelable, StatusComposerFragmentConfig.class));
            if (statusComposerFragmentConfig5 != null) {
                this.A0C = statusComposerFragmentConfig5;
                StatusComposerViewModel statusComposerViewModelA08 = A06(this);
                FbUserSession fbUserSession4 = this.A06;
                if (fbUserSession4 == null) {
                    18k.A1I();
                } else {
                    StatusComposerFragmentConfig statusComposerFragmentConfig6 = this.A0C;
                    if (statusComposerFragmentConfig6 == null) {
                        csz.A0x("config");
                    } else {
                        Integer num = statusComposerFragmentConfig6.A04;
                        boolean z = statusComposerFragmentConfig6.A0C;
                        String str = statusComposerFragmentConfig6.A07;
                        if (statusComposerViewModelA08.A00 == null) {
                            statusComposerViewModelA08.A00 = fbUserSession4;
                            statusComposerViewModelA08.A05 = (C5332Mmc) 1DJ.A06(fbUserSession4, 131423);
                            statusComposerViewModelA08.A0B = num;
                            if (str == null || !StatusComposerViewModel.A10.values().contains(str)) {
                                str = null;
                            }
                            statusComposerViewModelA08.A0C = str;
                            StatusElementModel.StatusActivityElementModel statusActivityElementModelA00 = StatusComposerViewModel.A00(statusComposerViewModelA08);
                            statusComposerViewModelA08.A06 = statusActivityElementModelA00;
                            statusComposerViewModelA08.A0G = Collections.singletonList(statusActivityElementModelA00);
                            19I.A0H(statusComposerViewModelA08.A0k);
                            if (statusComposerViewModelA08.A00 == null) {
                                csz.A0x("fbUserSession");
                            } else {
                                int iA09 = 18k.A09(1B2.A06(), 72624284908062785L);
                                aaE aae = (aaE) QJb.A0w(aaE.A01, 1KD.A00);
                                19I.A0F(statusComposerViewModelA08.A0m);
                                if (statusComposerViewModelA08.A00 == null) {
                                    csz.A0x("fbUserSession");
                                } else {
                                    boolean zA04 = 2OW.A04((0ry) 19I.A0F(statusComposerViewModelA08.A0g));
                                    Yoq yoq = statusComposerViewModelA08.A0t;
                                    C2518LdT c2518LdT = (C2518LdT) yoq.getValue();
                                    List list3 = c2518LdT.A07;
                                    List list4 = c2518LdT.A08;
                                    List list5 = c2518LdT.A06;
                                    StatusElementType statusElementType = c2518LdT.A03;
                                    StatusElementModel statusElementModel = c2518LdT.A02;
                                    boolean z2 = c2518LdT.A0A;
                                    boolean z3 = c2518LdT.A0B;
                                    boolean z4 = c2518LdT.A0E;
                                    boolean z5 = c2518LdT.A0F;
                                    boolean z6 = c2518LdT.A0D;
                                    boolean z7 = c2518LdT.A0H;
                                    boolean z8 = c2518LdT.A0C;
                                    Long l = c2518LdT.A05;
                                    Float f = c2518LdT.A04;
                                    boolean z9 = c2518LdT.A09;
                                    18m.A1A(list3, list4, list5);
                                    Dhg.A1K(yoq, (Object) null, new C2518LdT(aae, statusElementModel, statusElementType, f, l, list3, list4, list5, iA09, z2, z3, z4, zA04, z5, z6, z7, z8, z9));
                                    if (z) {
                                        19I.A0F(statusComposerViewModelA08.A0m);
                                        if (statusComposerViewModelA08.A00 == null) {
                                            csz.A0x("fbUserSession");
                                        } else {
                                            r2 = (0ry) 19I.A0F(statusComposerViewModelA08.A0g);
                                            csz.A0q(r2, 1);
                                            r3 = 0ry.A05;
                                            r4 = 1B2.A06();
                                            if (r2 == r3) {
                                                j = 72342728332030070L;
                                            } else {
                                                j = 72342522176417179L;
                                            }
                                            if (18k.A1Y(r4, j)) {
                                                0Bb r9 = new 0Bb(new 0Jq[]{new C5972MyZ(statusComposerViewModelA08, 1)});
                                                09n.A00();
                                                0iV.A03(0ZN.A00(), r9);
                                                statusComposerViewModelA08.A09 = r9;
                                            }
                                            r5 = (2OW) 19I.A0F(statusComposerViewModelA08.A0m);
                                            fbUserSession = statusComposerViewModelA08.A00;
                                            if (fbUserSession == null) {
                                                csz.A0x("fbUserSession");
                                            } else {
                                                r6 = (0ry) 19I.A0F(statusComposerViewModelA08.A0g);
                                                csz.A0q(r6, 1);
                                                if (!r5.A0E(fbUserSession, r6)) {
                                                    19I.A0F(statusComposerViewModelA08.A0m);
                                                    fbUserSession2 = statusComposerViewModelA08.A00;
                                                    if (fbUserSession2 == null) {
                                                        csz.A0x("fbUserSession");
                                                    } else {
                                                        if (2OW.A03(fbUserSession2, (0ry) 19I.A0F(statusComposerViewModelA08.A0g))) {
                                                            190.A03(213722);
                                                            fbUserSession3 = statusComposerViewModelA08.A00;
                                                            if (fbUserSession3 == null) {
                                                                csz.A0x("fbUserSession");
                                                            } else {
                                                                NotesNuxStatusManager notesNuxStatusManager = new NotesNuxStatusManager();
                                                                notesNuxStatusManager.A00 = fbUserSession3;
                                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                1G9.A07(new NHp(notesNuxStatusManager, statusComposerViewModelA08, (5Bx) null, 1), ViewModelKt.getViewModelScope(statusComposerViewModelA08));
                                                            }
                                                        } else {
                                                            Dhg.A1J(statusComposerViewModelA08.A0q, true);
                                                        }
                                                        StatusComposerViewModel.A06(statusComposerViewModelA08);
                                                        7Ce r10 = CoroutineExceptionHandler.Key;
                                                        L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchProfilePhoto$$inlined$CoroutineExceptionHandler$1(r10)), LifecycleOwnerKt.getLifecycleScope(this), 77);
                                                        L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchActionButtonIcons$$inlined$CoroutineExceptionHandler$1(r10)), LifecycleOwnerKt.getLifecycleScope(this), 76);
                                                        if (bundle == null) {
                                                            statusComposerFragmentConfig4 = this.A0C;
                                                            if (statusComposerFragmentConfig4 == null) {
                                                                csz.A0x("config");
                                                            } else {
                                                                note = statusComposerFragmentConfig4.A03;
                                                                if (note != null) {
                                                                    statusComposerViewModelA07 = A06(this);
                                                                    if (!list2.isEmpty()) {
                                                                        arrayListA0z2 = 001.A0z();
                                                                        it = list2.iterator();
                                                                        while (it.hasNext()) {
                                                                            7Bt.A1U(arrayListA0z2, it);
                                                                        }
                                                                        listA1S = QJb.A1S(arrayListA0z2, 3);
                                                                        arrayListA0z3 = 001.A0z();
                                                                        it2 = list2.iterator();
                                                                        while (it2.hasNext()) {
                                                                            AbstractC1604L6x.A1X(arrayListA0z3, it2);
                                                                        }
                                                                        listA1S2 = QJb.A1S(arrayListA0z3, 3);
                                                                        if (listA1S2.isEmpty()) {
                                                                            r1 = statusComposerViewModelA07.A0N;
                                                                            if (r1 != null) {
                                                                                r1.AUe((CancellationException) null);
                                                                            }
                                                                            statusComposerViewModelA07.A0G = listA1S2;
                                                                            statusComposerViewModelA07.A0H = listA1S;
                                                                            statusComposerViewModelA07.A0W = false;
                                                                            statusComposerViewModelA07.A07 = null;
                                                                            statusComposerViewModelA07.A08 = null;
                                                                            StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                            StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                        } else {
                                                                            r1 = statusComposerViewModelA07.A0N;
                                                                            if (r1 != null) {
                                                                                r1.AUe((CancellationException) null);
                                                                            }
                                                                            statusComposerViewModelA07.A0G = listA1S2;
                                                                            statusComposerViewModelA07.A0H = listA1S;
                                                                            statusComposerViewModelA07.A0W = false;
                                                                            statusComposerViewModelA07.A07 = null;
                                                                            statusComposerViewModelA07.A08 = null;
                                                                            StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                            StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                        }
                                                                    }
                                                                }
                                                                if (bundle != null) {
                                                                    statusComposerFragmentConfig = this.A0C;
                                                                    if (statusComposerFragmentConfig == null) {
                                                                        csz.A0x("config");
                                                                    } else {
                                                                        if (statusComposerFragmentConfig.A0C) {
                                                                            this.A0O = true;
                                                                        }
                                                                        parentFragmentManager = getParentFragmentManager();
                                                                        19I.A0H(this.A0n);
                                                                        strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                        i = 0;
                                                                        do {
                                                                            parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                            i++;
                                                                        } while (i < 2);
                                                                        c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                        statusComposerFragmentConfig2 = this.A0C;
                                                                        if (statusComposerFragmentConfig2 == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                            String str2 = statusComposerFragmentConfig2.A05;
                                                                            strA0f = statusComposerFragmentConfig2.A06;
                                                                            if (strA0f == null) {
                                                                                strA0f = 18l.A0f();
                                                                            }
                                                                            c5332MmcA0f.A02 = strA0f;
                                                                            enumC4240MHpA03 = C5332Mmc.A03(str2);
                                                                            if (enumC4240MHpA03 == null) {
                                                                                enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                            }
                                                                            c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                            c5332MmcA0f.A04 = false;
                                                                            c5332MmcA0f.A05 = false;
                                                                            c5332MmcA0f.A03 = false;
                                                                            if (!this.A0K) {
                                                                                return;
                                                                            }
                                                                            this.A0K = true;
                                                                            19I.A0H(this.A0d);
                                                                            if (this.A06 == null) {
                                                                                return;
                                                                            } else {
                                                                                18k.A1I();
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    statusComposerFragmentConfig3 = this.A0C;
                                                                    if (statusComposerFragmentConfig3 == null) {
                                                                        csz.A0x("config");
                                                                    } else {
                                                                        list = statusComposerFragmentConfig3.A08;
                                                                        if (list != null) {
                                                                            this.A0O = true;
                                                                            statusComposerViewModelA06 = A06(this);
                                                                            arrayListA02 = 39B.A02(list);
                                                                            for (String str3 : list) {
                                                                                0V3[] r11 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                            }
                                                                            if (!arrayListA02.isEmpty()) {
                                                                                r0 = statusComposerViewModelA06.A0N;
                                                                                if (r0 != null) {
                                                                                    r0.AUe((CancellationException) null);
                                                                                }
                                                                                List listA1S3 = QJb.A1S(arrayListA02, 3);
                                                                                List list6 = statusComposerViewModelA06.A0G;
                                                                                arrayListA0z = 001.A0z();
                                                                                for (Object obj : list6) {
                                                                                    if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                        arrayListA0z.add(obj);
                                                                                    }
                                                                                }
                                                                                statusComposerViewModelA06.A0G = QJb.A1D(listA1S3, arrayListA0z);
                                                                                statusComposerViewModelA06.A0W = false;
                                                                                statusComposerViewModelA06.A07 = null;
                                                                                statusComposerViewModelA06.A08 = null;
                                                                                StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S3, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                            }
                                                                        }
                                                                        statusComposerFragmentConfig = this.A0C;
                                                                        if (statusComposerFragmentConfig == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            if (statusComposerFragmentConfig.A0C) {
                                                                                this.A0O = true;
                                                                            }
                                                                            parentFragmentManager = getParentFragmentManager();
                                                                            19I.A0H(this.A0n);
                                                                            strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                            i = 0;
                                                                            do {
                                                                                parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                i++;
                                                                            } while (i < 2);
                                                                            c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                            statusComposerFragmentConfig2 = this.A0C;
                                                                            if (statusComposerFragmentConfig2 == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                String str4 = statusComposerFragmentConfig2.A05;
                                                                                strA0f = statusComposerFragmentConfig2.A06;
                                                                                if (strA0f == null) {
                                                                                    strA0f = 18l.A0f();
                                                                                }
                                                                                c5332MmcA0f.A02 = strA0f;
                                                                                enumC4240MHpA03 = C5332Mmc.A03(str4);
                                                                                if (enumC4240MHpA03 == null) {
                                                                                    enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                }
                                                                                c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                c5332MmcA0f.A04 = false;
                                                                                c5332MmcA0f.A05 = false;
                                                                                c5332MmcA0f.A03 = false;
                                                                                if (!this.A0K) {
                                                                                    return;
                                                                                }
                                                                                this.A0K = true;
                                                                                19I.A0H(this.A0d);
                                                                                if (this.A06 == null) {
                                                                                    return;
                                                                                } else {
                                                                                    18k.A1I();
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else if (bundle != null) {
                                                            statusComposerFragmentConfig = this.A0C;
                                                            if (statusComposerFragmentConfig == null) {
                                                                csz.A0x("config");
                                                            } else {
                                                                if (statusComposerFragmentConfig.A0C) {
                                                                    this.A0O = true;
                                                                }
                                                                parentFragmentManager = getParentFragmentManager();
                                                                19I.A0H(this.A0n);
                                                                strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                i = 0;
                                                                do {
                                                                    parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                    i++;
                                                                } while (i < 2);
                                                                c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                statusComposerFragmentConfig2 = this.A0C;
                                                                if (statusComposerFragmentConfig2 == null) {
                                                                    csz.A0x("config");
                                                                } else {
                                                                    msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                    String str5 = statusComposerFragmentConfig2.A05;
                                                                    strA0f = statusComposerFragmentConfig2.A06;
                                                                    if (strA0f == null) {
                                                                        strA0f = 18l.A0f();
                                                                    }
                                                                    c5332MmcA0f.A02 = strA0f;
                                                                    enumC4240MHpA03 = C5332Mmc.A03(str5);
                                                                    if (enumC4240MHpA03 == null) {
                                                                        enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                    }
                                                                    c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                    c5332MmcA0f.A04 = false;
                                                                    c5332MmcA0f.A05 = false;
                                                                    c5332MmcA0f.A03 = false;
                                                                    if (!this.A0K) {
                                                                        return;
                                                                    }
                                                                    this.A0K = true;
                                                                    19I.A0H(this.A0d);
                                                                    if (this.A06 == null) {
                                                                        return;
                                                                    } else {
                                                                        18k.A1I();
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            statusComposerFragmentConfig3 = this.A0C;
                                                            if (statusComposerFragmentConfig3 == null) {
                                                                csz.A0x("config");
                                                            } else {
                                                                list = statusComposerFragmentConfig3.A08;
                                                                if (list != null) {
                                                                    this.A0O = true;
                                                                    statusComposerViewModelA06 = A06(this);
                                                                    arrayListA02 = 39B.A02(list);
                                                                    while (r1.hasNext()) {
                                                                        0V3[] r12 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                        arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                    }
                                                                    if (!arrayListA02.isEmpty()) {
                                                                        r0 = statusComposerViewModelA06.A0N;
                                                                        if (r0 != null) {
                                                                            r0.AUe((CancellationException) null);
                                                                        }
                                                                        List listA1S4 = QJb.A1S(arrayListA02, 3);
                                                                        List list7 = statusComposerViewModelA06.A0G;
                                                                        arrayListA0z = 001.A0z();
                                                                        while (r2.hasNext()) {
                                                                            if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                arrayListA0z.add(obj);
                                                                            }
                                                                        }
                                                                        statusComposerViewModelA06.A0G = QJb.A1D(listA1S4, arrayListA0z);
                                                                        statusComposerViewModelA06.A0W = false;
                                                                        statusComposerViewModelA06.A07 = null;
                                                                        statusComposerViewModelA06.A08 = null;
                                                                        StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                        StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                        1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S4, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                    }
                                                                }
                                                                statusComposerFragmentConfig = this.A0C;
                                                                if (statusComposerFragmentConfig == null) {
                                                                    csz.A0x("config");
                                                                } else {
                                                                    if (statusComposerFragmentConfig.A0C) {
                                                                        this.A0O = true;
                                                                    }
                                                                    parentFragmentManager = getParentFragmentManager();
                                                                    19I.A0H(this.A0n);
                                                                    strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                    i = 0;
                                                                    do {
                                                                        parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                        i++;
                                                                    } while (i < 2);
                                                                    c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                    statusComposerFragmentConfig2 = this.A0C;
                                                                    if (statusComposerFragmentConfig2 == null) {
                                                                        csz.A0x("config");
                                                                    } else {
                                                                        msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                        String str6 = statusComposerFragmentConfig2.A05;
                                                                        strA0f = statusComposerFragmentConfig2.A06;
                                                                        if (strA0f == null) {
                                                                            strA0f = 18l.A0f();
                                                                        }
                                                                        c5332MmcA0f.A02 = strA0f;
                                                                        enumC4240MHpA03 = C5332Mmc.A03(str6);
                                                                        if (enumC4240MHpA03 == null) {
                                                                            enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                        }
                                                                        c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                        c5332MmcA0f.A04 = false;
                                                                        c5332MmcA0f.A05 = false;
                                                                        c5332MmcA0f.A03 = false;
                                                                        if (!this.A0K) {
                                                                            return;
                                                                        }
                                                                        this.A0K = true;
                                                                        19I.A0H(this.A0d);
                                                                        if (this.A06 == null) {
                                                                            return;
                                                                        } else {
                                                                            18k.A1I();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    19I.A0F(statusComposerViewModelA08.A0m);
                                                    fbUserSession2 = statusComposerViewModelA08.A00;
                                                    if (fbUserSession2 == null) {
                                                        csz.A0x("fbUserSession");
                                                    } else {
                                                        if (2OW.A03(fbUserSession2, (0ry) 19I.A0F(statusComposerViewModelA08.A0g))) {
                                                            Dhg.A1J(statusComposerViewModelA08.A0q, true);
                                                        } else {
                                                            190.A03(213722);
                                                            fbUserSession3 = statusComposerViewModelA08.A00;
                                                            if (fbUserSession3 == null) {
                                                                csz.A0x("fbUserSession");
                                                            } else {
                                                                NotesNuxStatusManager notesNuxStatusManager2 = new NotesNuxStatusManager();
                                                                notesNuxStatusManager2.A00 = fbUserSession3;
                                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                1G9.A07(new NHp(notesNuxStatusManager2, statusComposerViewModelA08, (5Bx) null, 1), ViewModelKt.getViewModelScope(statusComposerViewModelA08));
                                                            }
                                                        }
                                                        StatusComposerViewModel.A06(statusComposerViewModelA08);
                                                        7Ce r13 = CoroutineExceptionHandler.Key;
                                                        L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchProfilePhoto$$inlined$CoroutineExceptionHandler$1(r13)), LifecycleOwnerKt.getLifecycleScope(this), 77);
                                                        L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchActionButtonIcons$$inlined$CoroutineExceptionHandler$1(r13)), LifecycleOwnerKt.getLifecycleScope(this), 76);
                                                        if (bundle == null) {
                                                            statusComposerFragmentConfig4 = this.A0C;
                                                            if (statusComposerFragmentConfig4 == null) {
                                                                csz.A0x("config");
                                                            } else {
                                                                note = statusComposerFragmentConfig4.A03;
                                                                if (note != null) {
                                                                    statusComposerViewModelA07 = A06(this);
                                                                    if (!list2.isEmpty()) {
                                                                        arrayListA0z2 = 001.A0z();
                                                                        it = list2.iterator();
                                                                        while (it.hasNext()) {
                                                                            7Bt.A1U(arrayListA0z2, it);
                                                                        }
                                                                        listA1S = QJb.A1S(arrayListA0z2, 3);
                                                                        arrayListA0z3 = 001.A0z();
                                                                        it2 = list2.iterator();
                                                                        while (it2.hasNext()) {
                                                                            AbstractC1604L6x.A1X(arrayListA0z3, it2);
                                                                        }
                                                                        listA1S2 = QJb.A1S(arrayListA0z3, 3);
                                                                        if (listA1S2.isEmpty()) {
                                                                            r1 = statusComposerViewModelA07.A0N;
                                                                            if (r1 != null) {
                                                                                r1.AUe((CancellationException) null);
                                                                            }
                                                                            statusComposerViewModelA07.A0G = listA1S2;
                                                                            statusComposerViewModelA07.A0H = listA1S;
                                                                            statusComposerViewModelA07.A0W = false;
                                                                            statusComposerViewModelA07.A07 = null;
                                                                            statusComposerViewModelA07.A08 = null;
                                                                            StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                            StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                        } else {
                                                                            r1 = statusComposerViewModelA07.A0N;
                                                                            if (r1 != null) {
                                                                                r1.AUe((CancellationException) null);
                                                                            }
                                                                            statusComposerViewModelA07.A0G = listA1S2;
                                                                            statusComposerViewModelA07.A0H = listA1S;
                                                                            statusComposerViewModelA07.A0W = false;
                                                                            statusComposerViewModelA07.A07 = null;
                                                                            statusComposerViewModelA07.A08 = null;
                                                                            StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                            StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                        }
                                                                    }
                                                                }
                                                                if (bundle != null) {
                                                                    statusComposerFragmentConfig = this.A0C;
                                                                    if (statusComposerFragmentConfig == null) {
                                                                        csz.A0x("config");
                                                                    } else {
                                                                        if (statusComposerFragmentConfig.A0C) {
                                                                            this.A0O = true;
                                                                        }
                                                                        parentFragmentManager = getParentFragmentManager();
                                                                        19I.A0H(this.A0n);
                                                                        strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                        i = 0;
                                                                        do {
                                                                            parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                            i++;
                                                                        } while (i < 2);
                                                                        c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                        statusComposerFragmentConfig2 = this.A0C;
                                                                        if (statusComposerFragmentConfig2 == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                            String str7 = statusComposerFragmentConfig2.A05;
                                                                            strA0f = statusComposerFragmentConfig2.A06;
                                                                            if (strA0f == null) {
                                                                                strA0f = 18l.A0f();
                                                                            }
                                                                            c5332MmcA0f.A02 = strA0f;
                                                                            enumC4240MHpA03 = C5332Mmc.A03(str7);
                                                                            if (enumC4240MHpA03 == null) {
                                                                                enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                            }
                                                                            c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                            c5332MmcA0f.A04 = false;
                                                                            c5332MmcA0f.A05 = false;
                                                                            c5332MmcA0f.A03 = false;
                                                                            if (!this.A0K) {
                                                                                return;
                                                                            }
                                                                            this.A0K = true;
                                                                            19I.A0H(this.A0d);
                                                                            if (this.A06 == null) {
                                                                                return;
                                                                            } else {
                                                                                18k.A1I();
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    statusComposerFragmentConfig3 = this.A0C;
                                                                    if (statusComposerFragmentConfig3 == null) {
                                                                        csz.A0x("config");
                                                                    } else {
                                                                        list = statusComposerFragmentConfig3.A08;
                                                                        if (list != null) {
                                                                            this.A0O = true;
                                                                            statusComposerViewModelA06 = A06(this);
                                                                            arrayListA02 = 39B.A02(list);
                                                                            while (r1.hasNext()) {
                                                                                0V3[] r14 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                            }
                                                                            if (!arrayListA02.isEmpty()) {
                                                                                r0 = statusComposerViewModelA06.A0N;
                                                                                if (r0 != null) {
                                                                                    r0.AUe((CancellationException) null);
                                                                                }
                                                                                List listA1S5 = QJb.A1S(arrayListA02, 3);
                                                                                List list8 = statusComposerViewModelA06.A0G;
                                                                                arrayListA0z = 001.A0z();
                                                                                while (r2.hasNext()) {
                                                                                    if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                        arrayListA0z.add(obj);
                                                                                    }
                                                                                }
                                                                                statusComposerViewModelA06.A0G = QJb.A1D(listA1S5, arrayListA0z);
                                                                                statusComposerViewModelA06.A0W = false;
                                                                                statusComposerViewModelA06.A07 = null;
                                                                                statusComposerViewModelA06.A08 = null;
                                                                                StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S5, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                            }
                                                                        }
                                                                        statusComposerFragmentConfig = this.A0C;
                                                                        if (statusComposerFragmentConfig == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            if (statusComposerFragmentConfig.A0C) {
                                                                                this.A0O = true;
                                                                            }
                                                                            parentFragmentManager = getParentFragmentManager();
                                                                            19I.A0H(this.A0n);
                                                                            strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                            i = 0;
                                                                            do {
                                                                                parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                i++;
                                                                            } while (i < 2);
                                                                            c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                            statusComposerFragmentConfig2 = this.A0C;
                                                                            if (statusComposerFragmentConfig2 == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                String str8 = statusComposerFragmentConfig2.A05;
                                                                                strA0f = statusComposerFragmentConfig2.A06;
                                                                                if (strA0f == null) {
                                                                                    strA0f = 18l.A0f();
                                                                                }
                                                                                c5332MmcA0f.A02 = strA0f;
                                                                                enumC4240MHpA03 = C5332Mmc.A03(str8);
                                                                                if (enumC4240MHpA03 == null) {
                                                                                    enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                }
                                                                                c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                c5332MmcA0f.A04 = false;
                                                                                c5332MmcA0f.A05 = false;
                                                                                c5332MmcA0f.A03 = false;
                                                                                if (!this.A0K) {
                                                                                    return;
                                                                                }
                                                                                this.A0K = true;
                                                                                19I.A0H(this.A0d);
                                                                                if (this.A06 == null) {
                                                                                    return;
                                                                                } else {
                                                                                    18k.A1I();
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else if (bundle != null) {
                                                            statusComposerFragmentConfig = this.A0C;
                                                            if (statusComposerFragmentConfig == null) {
                                                                csz.A0x("config");
                                                            } else {
                                                                if (statusComposerFragmentConfig.A0C) {
                                                                    this.A0O = true;
                                                                }
                                                                parentFragmentManager = getParentFragmentManager();
                                                                19I.A0H(this.A0n);
                                                                strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                i = 0;
                                                                do {
                                                                    parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                    i++;
                                                                } while (i < 2);
                                                                c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                statusComposerFragmentConfig2 = this.A0C;
                                                                if (statusComposerFragmentConfig2 == null) {
                                                                    csz.A0x("config");
                                                                } else {
                                                                    msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                    String str9 = statusComposerFragmentConfig2.A05;
                                                                    strA0f = statusComposerFragmentConfig2.A06;
                                                                    if (strA0f == null) {
                                                                        strA0f = 18l.A0f();
                                                                    }
                                                                    c5332MmcA0f.A02 = strA0f;
                                                                    enumC4240MHpA03 = C5332Mmc.A03(str9);
                                                                    if (enumC4240MHpA03 == null) {
                                                                        enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                    }
                                                                    c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                    c5332MmcA0f.A04 = false;
                                                                    c5332MmcA0f.A05 = false;
                                                                    c5332MmcA0f.A03 = false;
                                                                    if (!this.A0K) {
                                                                        return;
                                                                    }
                                                                    this.A0K = true;
                                                                    19I.A0H(this.A0d);
                                                                    if (this.A06 == null) {
                                                                        return;
                                                                    } else {
                                                                        18k.A1I();
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            statusComposerFragmentConfig3 = this.A0C;
                                                            if (statusComposerFragmentConfig3 == null) {
                                                                csz.A0x("config");
                                                            } else {
                                                                list = statusComposerFragmentConfig3.A08;
                                                                if (list != null) {
                                                                    this.A0O = true;
                                                                    statusComposerViewModelA06 = A06(this);
                                                                    arrayListA02 = 39B.A02(list);
                                                                    while (r1.hasNext()) {
                                                                        0V3[] r15 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                        arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                    }
                                                                    if (!arrayListA02.isEmpty()) {
                                                                        r0 = statusComposerViewModelA06.A0N;
                                                                        if (r0 != null) {
                                                                            r0.AUe((CancellationException) null);
                                                                        }
                                                                        List listA1S6 = QJb.A1S(arrayListA02, 3);
                                                                        List list9 = statusComposerViewModelA06.A0G;
                                                                        arrayListA0z = 001.A0z();
                                                                        while (r2.hasNext()) {
                                                                            if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                arrayListA0z.add(obj);
                                                                            }
                                                                        }
                                                                        statusComposerViewModelA06.A0G = QJb.A1D(listA1S6, arrayListA0z);
                                                                        statusComposerViewModelA06.A0W = false;
                                                                        statusComposerViewModelA06.A07 = null;
                                                                        statusComposerViewModelA06.A08 = null;
                                                                        StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                        StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                        1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S6, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                    }
                                                                }
                                                                statusComposerFragmentConfig = this.A0C;
                                                                if (statusComposerFragmentConfig == null) {
                                                                    csz.A0x("config");
                                                                } else {
                                                                    if (statusComposerFragmentConfig.A0C) {
                                                                        this.A0O = true;
                                                                    }
                                                                    parentFragmentManager = getParentFragmentManager();
                                                                    19I.A0H(this.A0n);
                                                                    strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                    i = 0;
                                                                    do {
                                                                        parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                        i++;
                                                                    } while (i < 2);
                                                                    c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                    statusComposerFragmentConfig2 = this.A0C;
                                                                    if (statusComposerFragmentConfig2 == null) {
                                                                        csz.A0x("config");
                                                                    } else {
                                                                        msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                        String str10 = statusComposerFragmentConfig2.A05;
                                                                        strA0f = statusComposerFragmentConfig2.A06;
                                                                        if (strA0f == null) {
                                                                            strA0f = 18l.A0f();
                                                                        }
                                                                        c5332MmcA0f.A02 = strA0f;
                                                                        enumC4240MHpA03 = C5332Mmc.A03(str10);
                                                                        if (enumC4240MHpA03 == null) {
                                                                            enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                        }
                                                                        c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                        c5332MmcA0f.A04 = false;
                                                                        c5332MmcA0f.A05 = false;
                                                                        c5332MmcA0f.A03 = false;
                                                                        if (!this.A0K) {
                                                                            return;
                                                                        }
                                                                        this.A0K = true;
                                                                        19I.A0H(this.A0d);
                                                                        if (this.A06 == null) {
                                                                            return;
                                                                        } else {
                                                                            18k.A1I();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        0ry r16 = (0ry) 19I.A0F(statusComposerViewModelA08.A0g);
                                        0ry r17 = 0ry.A05;
                                        19I.A0F(statusComposerViewModelA08.A0m);
                                        FbUserSession fbUserSession5 = statusComposerViewModelA08.A00;
                                        if (r16 == r17) {
                                            if (fbUserSession5 == null) {
                                                csz.A0x("fbUserSession");
                                            } else {
                                                r8 = 1B2.A06();
                                                j3 = 72342728328097864L;
                                                if (18k.A1Y(r8, j3)) {
                                                    statusComposerViewModelA08.A08 = StatusElementType.ACTIVITY;
                                                    statusComposerViewModelA08.A07 = statusComposerViewModelA08.A06;
                                                    19I.A0F(statusComposerViewModelA08.A0m);
                                                    if (statusComposerViewModelA08.A00 == null) {
                                                        csz.A0x("fbUserSession");
                                                    } else {
                                                        r2 = (0ry) 19I.A0F(statusComposerViewModelA08.A0g);
                                                        csz.A0q(r2, 1);
                                                        r3 = 0ry.A05;
                                                        r4 = 1B2.A06();
                                                        if (r2 == r3) {
                                                            j = 72342728332030070L;
                                                        } else {
                                                            j = 72342522176417179L;
                                                        }
                                                        if (18k.A1Y(r4, j)) {
                                                            0Bb r18 = new 0Bb(new 0Jq[]{new C5972MyZ(statusComposerViewModelA08, 1)});
                                                            09n.A00();
                                                            0iV.A03(0ZN.A00(), r18);
                                                            statusComposerViewModelA08.A09 = r18;
                                                        }
                                                        r5 = (2OW) 19I.A0F(statusComposerViewModelA08.A0m);
                                                        fbUserSession = statusComposerViewModelA08.A00;
                                                        if (fbUserSession == null) {
                                                            csz.A0x("fbUserSession");
                                                        } else {
                                                            r6 = (0ry) 19I.A0F(statusComposerViewModelA08.A0g);
                                                            csz.A0q(r6, 1);
                                                            if (!r5.A0E(fbUserSession, r6)) {
                                                                19I.A0F(statusComposerViewModelA08.A0m);
                                                                fbUserSession2 = statusComposerViewModelA08.A00;
                                                                if (fbUserSession2 == null) {
                                                                    csz.A0x("fbUserSession");
                                                                } else {
                                                                    if (2OW.A03(fbUserSession2, (0ry) 19I.A0F(statusComposerViewModelA08.A0g))) {
                                                                        Dhg.A1J(statusComposerViewModelA08.A0q, true);
                                                                    } else {
                                                                        190.A03(213722);
                                                                        fbUserSession3 = statusComposerViewModelA08.A00;
                                                                        if (fbUserSession3 == null) {
                                                                            csz.A0x("fbUserSession");
                                                                        } else {
                                                                            NotesNuxStatusManager notesNuxStatusManager3 = new NotesNuxStatusManager();
                                                                            notesNuxStatusManager3.A00 = fbUserSession3;
                                                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            1G9.A07(new NHp(notesNuxStatusManager3, statusComposerViewModelA08, (5Bx) null, 1), ViewModelKt.getViewModelScope(statusComposerViewModelA08));
                                                                        }
                                                                    }
                                                                    StatusComposerViewModel.A06(statusComposerViewModelA08);
                                                                    7Ce r19 = CoroutineExceptionHandler.Key;
                                                                    L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchProfilePhoto$$inlined$CoroutineExceptionHandler$1(r19)), LifecycleOwnerKt.getLifecycleScope(this), 77);
                                                                    L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchActionButtonIcons$$inlined$CoroutineExceptionHandler$1(r19)), LifecycleOwnerKt.getLifecycleScope(this), 76);
                                                                    if (bundle == null) {
                                                                        statusComposerFragmentConfig4 = this.A0C;
                                                                        if (statusComposerFragmentConfig4 == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            note = statusComposerFragmentConfig4.A03;
                                                                            if (note != null) {
                                                                                statusComposerViewModelA07 = A06(this);
                                                                                if (!list2.isEmpty()) {
                                                                                    arrayListA0z2 = 001.A0z();
                                                                                    it = list2.iterator();
                                                                                    while (it.hasNext()) {
                                                                                        7Bt.A1U(arrayListA0z2, it);
                                                                                    }
                                                                                    listA1S = QJb.A1S(arrayListA0z2, 3);
                                                                                    arrayListA0z3 = 001.A0z();
                                                                                    it2 = list2.iterator();
                                                                                    while (it2.hasNext()) {
                                                                                        AbstractC1604L6x.A1X(arrayListA0z3, it2);
                                                                                    }
                                                                                    listA1S2 = QJb.A1S(arrayListA0z3, 3);
                                                                                    if (listA1S2.isEmpty()) {
                                                                                        r1 = statusComposerViewModelA07.A0N;
                                                                                        if (r1 != null) {
                                                                                            r1.AUe((CancellationException) null);
                                                                                        }
                                                                                        statusComposerViewModelA07.A0G = listA1S2;
                                                                                        statusComposerViewModelA07.A0H = listA1S;
                                                                                        statusComposerViewModelA07.A0W = false;
                                                                                        statusComposerViewModelA07.A07 = null;
                                                                                        statusComposerViewModelA07.A08 = null;
                                                                                        StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                                        StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                                    } else {
                                                                                        r1 = statusComposerViewModelA07.A0N;
                                                                                        if (r1 != null) {
                                                                                            r1.AUe((CancellationException) null);
                                                                                        }
                                                                                        statusComposerViewModelA07.A0G = listA1S2;
                                                                                        statusComposerViewModelA07.A0H = listA1S;
                                                                                        statusComposerViewModelA07.A0W = false;
                                                                                        statusComposerViewModelA07.A07 = null;
                                                                                        statusComposerViewModelA07.A08 = null;
                                                                                        StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                                        StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (bundle != null) {
                                                                                statusComposerFragmentConfig = this.A0C;
                                                                                if (statusComposerFragmentConfig == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    if (statusComposerFragmentConfig.A0C) {
                                                                                        this.A0O = true;
                                                                                    }
                                                                                    parentFragmentManager = getParentFragmentManager();
                                                                                    19I.A0H(this.A0n);
                                                                                    strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                    i = 0;
                                                                                    do {
                                                                                        parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                        i++;
                                                                                    } while (i < 2);
                                                                                    c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                    statusComposerFragmentConfig2 = this.A0C;
                                                                                    if (statusComposerFragmentConfig2 == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                        String str11 = statusComposerFragmentConfig2.A05;
                                                                                        strA0f = statusComposerFragmentConfig2.A06;
                                                                                        if (strA0f == null) {
                                                                                            strA0f = 18l.A0f();
                                                                                        }
                                                                                        c5332MmcA0f.A02 = strA0f;
                                                                                        enumC4240MHpA03 = C5332Mmc.A03(str11);
                                                                                        if (enumC4240MHpA03 == null) {
                                                                                            enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                        }
                                                                                        c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                        c5332MmcA0f.A04 = false;
                                                                                        c5332MmcA0f.A05 = false;
                                                                                        c5332MmcA0f.A03 = false;
                                                                                        if (!this.A0K) {
                                                                                            return;
                                                                                        }
                                                                                        this.A0K = true;
                                                                                        19I.A0H(this.A0d);
                                                                                        if (this.A06 == null) {
                                                                                            return;
                                                                                        } else {
                                                                                            18k.A1I();
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                statusComposerFragmentConfig3 = this.A0C;
                                                                                if (statusComposerFragmentConfig3 == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    list = statusComposerFragmentConfig3.A08;
                                                                                    if (list != null) {
                                                                                        this.A0O = true;
                                                                                        statusComposerViewModelA06 = A06(this);
                                                                                        arrayListA02 = 39B.A02(list);
                                                                                        while (r1.hasNext()) {
                                                                                            0V3[] r110 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                            arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                                        }
                                                                                        if (!arrayListA02.isEmpty()) {
                                                                                            r0 = statusComposerViewModelA06.A0N;
                                                                                            if (r0 != null) {
                                                                                                r0.AUe((CancellationException) null);
                                                                                            }
                                                                                            List listA1S7 = QJb.A1S(arrayListA02, 3);
                                                                                            List list10 = statusComposerViewModelA06.A0G;
                                                                                            arrayListA0z = 001.A0z();
                                                                                            while (r2.hasNext()) {
                                                                                                if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                                    arrayListA0z.add(obj);
                                                                                                }
                                                                                            }
                                                                                            statusComposerViewModelA06.A0G = QJb.A1D(listA1S7, arrayListA0z);
                                                                                            statusComposerViewModelA06.A0W = false;
                                                                                            statusComposerViewModelA06.A07 = null;
                                                                                            statusComposerViewModelA06.A08 = null;
                                                                                            StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                            StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                            1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S7, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                                        }
                                                                                    }
                                                                                    statusComposerFragmentConfig = this.A0C;
                                                                                    if (statusComposerFragmentConfig == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        if (statusComposerFragmentConfig.A0C) {
                                                                                            this.A0O = true;
                                                                                        }
                                                                                        parentFragmentManager = getParentFragmentManager();
                                                                                        19I.A0H(this.A0n);
                                                                                        strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                        i = 0;
                                                                                        do {
                                                                                            parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                            i++;
                                                                                        } while (i < 2);
                                                                                        c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                        statusComposerFragmentConfig2 = this.A0C;
                                                                                        if (statusComposerFragmentConfig2 == null) {
                                                                                            csz.A0x("config");
                                                                                        } else {
                                                                                            msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                            String str12 = statusComposerFragmentConfig2.A05;
                                                                                            strA0f = statusComposerFragmentConfig2.A06;
                                                                                            if (strA0f == null) {
                                                                                                strA0f = 18l.A0f();
                                                                                            }
                                                                                            c5332MmcA0f.A02 = strA0f;
                                                                                            enumC4240MHpA03 = C5332Mmc.A03(str12);
                                                                                            if (enumC4240MHpA03 == null) {
                                                                                                enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                            }
                                                                                            c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                            c5332MmcA0f.A04 = false;
                                                                                            c5332MmcA0f.A05 = false;
                                                                                            c5332MmcA0f.A03 = false;
                                                                                            if (!this.A0K) {
                                                                                                return;
                                                                                            }
                                                                                            this.A0K = true;
                                                                                            19I.A0H(this.A0d);
                                                                                            if (this.A06 == null) {
                                                                                                return;
                                                                                            } else {
                                                                                                18k.A1I();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (bundle != null) {
                                                                        statusComposerFragmentConfig = this.A0C;
                                                                        if (statusComposerFragmentConfig == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            if (statusComposerFragmentConfig.A0C) {
                                                                                this.A0O = true;
                                                                            }
                                                                            parentFragmentManager = getParentFragmentManager();
                                                                            19I.A0H(this.A0n);
                                                                            strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                            i = 0;
                                                                            do {
                                                                                parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                i++;
                                                                            } while (i < 2);
                                                                            c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                            statusComposerFragmentConfig2 = this.A0C;
                                                                            if (statusComposerFragmentConfig2 == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                String str13 = statusComposerFragmentConfig2.A05;
                                                                                strA0f = statusComposerFragmentConfig2.A06;
                                                                                if (strA0f == null) {
                                                                                    strA0f = 18l.A0f();
                                                                                }
                                                                                c5332MmcA0f.A02 = strA0f;
                                                                                enumC4240MHpA03 = C5332Mmc.A03(str13);
                                                                                if (enumC4240MHpA03 == null) {
                                                                                    enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                }
                                                                                c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                c5332MmcA0f.A04 = false;
                                                                                c5332MmcA0f.A05 = false;
                                                                                c5332MmcA0f.A03 = false;
                                                                                if (!this.A0K) {
                                                                                    return;
                                                                                }
                                                                                this.A0K = true;
                                                                                19I.A0H(this.A0d);
                                                                                if (this.A06 == null) {
                                                                                    return;
                                                                                } else {
                                                                                    18k.A1I();
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        statusComposerFragmentConfig3 = this.A0C;
                                                                        if (statusComposerFragmentConfig3 == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            list = statusComposerFragmentConfig3.A08;
                                                                            if (list != null) {
                                                                                this.A0O = true;
                                                                                statusComposerViewModelA06 = A06(this);
                                                                                arrayListA02 = 39B.A02(list);
                                                                                while (r1.hasNext()) {
                                                                                    0V3[] r111 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                    arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                                }
                                                                                if (!arrayListA02.isEmpty()) {
                                                                                    r0 = statusComposerViewModelA06.A0N;
                                                                                    if (r0 != null) {
                                                                                        r0.AUe((CancellationException) null);
                                                                                    }
                                                                                    List listA1S8 = QJb.A1S(arrayListA02, 3);
                                                                                    List list11 = statusComposerViewModelA06.A0G;
                                                                                    arrayListA0z = 001.A0z();
                                                                                    while (r2.hasNext()) {
                                                                                        if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                            arrayListA0z.add(obj);
                                                                                        }
                                                                                    }
                                                                                    statusComposerViewModelA06.A0G = QJb.A1D(listA1S8, arrayListA0z);
                                                                                    statusComposerViewModelA06.A0W = false;
                                                                                    statusComposerViewModelA06.A07 = null;
                                                                                    statusComposerViewModelA06.A08 = null;
                                                                                    StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                    StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                    1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S8, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                                }
                                                                            }
                                                                            statusComposerFragmentConfig = this.A0C;
                                                                            if (statusComposerFragmentConfig == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                if (statusComposerFragmentConfig.A0C) {
                                                                                    this.A0O = true;
                                                                                }
                                                                                parentFragmentManager = getParentFragmentManager();
                                                                                19I.A0H(this.A0n);
                                                                                strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                i = 0;
                                                                                do {
                                                                                    parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                    i++;
                                                                                } while (i < 2);
                                                                                c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                statusComposerFragmentConfig2 = this.A0C;
                                                                                if (statusComposerFragmentConfig2 == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                    String str14 = statusComposerFragmentConfig2.A05;
                                                                                    strA0f = statusComposerFragmentConfig2.A06;
                                                                                    if (strA0f == null) {
                                                                                        strA0f = 18l.A0f();
                                                                                    }
                                                                                    c5332MmcA0f.A02 = strA0f;
                                                                                    enumC4240MHpA03 = C5332Mmc.A03(str14);
                                                                                    if (enumC4240MHpA03 == null) {
                                                                                        enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                    }
                                                                                    c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                    c5332MmcA0f.A04 = false;
                                                                                    c5332MmcA0f.A05 = false;
                                                                                    c5332MmcA0f.A03 = false;
                                                                                    if (!this.A0K) {
                                                                                        return;
                                                                                    }
                                                                                    this.A0K = true;
                                                                                    19I.A0H(this.A0d);
                                                                                    if (this.A06 == null) {
                                                                                        return;
                                                                                    } else {
                                                                                        18k.A1I();
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                19I.A0F(statusComposerViewModelA08.A0m);
                                                                fbUserSession2 = statusComposerViewModelA08.A00;
                                                                if (fbUserSession2 == null) {
                                                                    csz.A0x("fbUserSession");
                                                                } else {
                                                                    if (2OW.A03(fbUserSession2, (0ry) 19I.A0F(statusComposerViewModelA08.A0g))) {
                                                                        Dhg.A1J(statusComposerViewModelA08.A0q, true);
                                                                    } else {
                                                                        190.A03(213722);
                                                                        fbUserSession3 = statusComposerViewModelA08.A00;
                                                                        if (fbUserSession3 == null) {
                                                                            csz.A0x("fbUserSession");
                                                                        } else {
                                                                            NotesNuxStatusManager notesNuxStatusManager4 = new NotesNuxStatusManager();
                                                                            notesNuxStatusManager4.A00 = fbUserSession3;
                                                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            1G9.A07(new NHp(notesNuxStatusManager4, statusComposerViewModelA08, (5Bx) null, 1), ViewModelKt.getViewModelScope(statusComposerViewModelA08));
                                                                        }
                                                                    }
                                                                    StatusComposerViewModel.A06(statusComposerViewModelA08);
                                                                    7Ce r112 = CoroutineExceptionHandler.Key;
                                                                    L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchProfilePhoto$$inlined$CoroutineExceptionHandler$1(r112)), LifecycleOwnerKt.getLifecycleScope(this), 77);
                                                                    L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchActionButtonIcons$$inlined$CoroutineExceptionHandler$1(r112)), LifecycleOwnerKt.getLifecycleScope(this), 76);
                                                                    if (bundle == null) {
                                                                        statusComposerFragmentConfig4 = this.A0C;
                                                                        if (statusComposerFragmentConfig4 == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            note = statusComposerFragmentConfig4.A03;
                                                                            if (note != null) {
                                                                                statusComposerViewModelA07 = A06(this);
                                                                                if (!list2.isEmpty()) {
                                                                                    arrayListA0z2 = 001.A0z();
                                                                                    it = list2.iterator();
                                                                                    while (it.hasNext()) {
                                                                                        7Bt.A1U(arrayListA0z2, it);
                                                                                    }
                                                                                    listA1S = QJb.A1S(arrayListA0z2, 3);
                                                                                    arrayListA0z3 = 001.A0z();
                                                                                    it2 = list2.iterator();
                                                                                    while (it2.hasNext()) {
                                                                                        AbstractC1604L6x.A1X(arrayListA0z3, it2);
                                                                                    }
                                                                                    listA1S2 = QJb.A1S(arrayListA0z3, 3);
                                                                                    if (listA1S2.isEmpty()) {
                                                                                        r1 = statusComposerViewModelA07.A0N;
                                                                                        if (r1 != null) {
                                                                                            r1.AUe((CancellationException) null);
                                                                                        }
                                                                                        statusComposerViewModelA07.A0G = listA1S2;
                                                                                        statusComposerViewModelA07.A0H = listA1S;
                                                                                        statusComposerViewModelA07.A0W = false;
                                                                                        statusComposerViewModelA07.A07 = null;
                                                                                        statusComposerViewModelA07.A08 = null;
                                                                                        StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                                        StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                                    } else {
                                                                                        r1 = statusComposerViewModelA07.A0N;
                                                                                        if (r1 != null) {
                                                                                            r1.AUe((CancellationException) null);
                                                                                        }
                                                                                        statusComposerViewModelA07.A0G = listA1S2;
                                                                                        statusComposerViewModelA07.A0H = listA1S;
                                                                                        statusComposerViewModelA07.A0W = false;
                                                                                        statusComposerViewModelA07.A07 = null;
                                                                                        statusComposerViewModelA07.A08 = null;
                                                                                        StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                                        StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (bundle != null) {
                                                                                statusComposerFragmentConfig = this.A0C;
                                                                                if (statusComposerFragmentConfig == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    if (statusComposerFragmentConfig.A0C) {
                                                                                        this.A0O = true;
                                                                                    }
                                                                                    parentFragmentManager = getParentFragmentManager();
                                                                                    19I.A0H(this.A0n);
                                                                                    strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                    i = 0;
                                                                                    do {
                                                                                        parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                        i++;
                                                                                    } while (i < 2);
                                                                                    c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                    statusComposerFragmentConfig2 = this.A0C;
                                                                                    if (statusComposerFragmentConfig2 == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                        String str15 = statusComposerFragmentConfig2.A05;
                                                                                        strA0f = statusComposerFragmentConfig2.A06;
                                                                                        if (strA0f == null) {
                                                                                            strA0f = 18l.A0f();
                                                                                        }
                                                                                        c5332MmcA0f.A02 = strA0f;
                                                                                        enumC4240MHpA03 = C5332Mmc.A03(str15);
                                                                                        if (enumC4240MHpA03 == null) {
                                                                                            enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                        }
                                                                                        c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                        c5332MmcA0f.A04 = false;
                                                                                        c5332MmcA0f.A05 = false;
                                                                                        c5332MmcA0f.A03 = false;
                                                                                        if (!this.A0K) {
                                                                                            return;
                                                                                        }
                                                                                        this.A0K = true;
                                                                                        19I.A0H(this.A0d);
                                                                                        if (this.A06 == null) {
                                                                                            return;
                                                                                        } else {
                                                                                            18k.A1I();
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                statusComposerFragmentConfig3 = this.A0C;
                                                                                if (statusComposerFragmentConfig3 == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    list = statusComposerFragmentConfig3.A08;
                                                                                    if (list != null) {
                                                                                        this.A0O = true;
                                                                                        statusComposerViewModelA06 = A06(this);
                                                                                        arrayListA02 = 39B.A02(list);
                                                                                        while (r1.hasNext()) {
                                                                                            0V3[] r113 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                            arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                                        }
                                                                                        if (!arrayListA02.isEmpty()) {
                                                                                            r0 = statusComposerViewModelA06.A0N;
                                                                                            if (r0 != null) {
                                                                                                r0.AUe((CancellationException) null);
                                                                                            }
                                                                                            List listA1S9 = QJb.A1S(arrayListA02, 3);
                                                                                            List list12 = statusComposerViewModelA06.A0G;
                                                                                            arrayListA0z = 001.A0z();
                                                                                            while (r2.hasNext()) {
                                                                                                if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                                    arrayListA0z.add(obj);
                                                                                                }
                                                                                            }
                                                                                            statusComposerViewModelA06.A0G = QJb.A1D(listA1S9, arrayListA0z);
                                                                                            statusComposerViewModelA06.A0W = false;
                                                                                            statusComposerViewModelA06.A07 = null;
                                                                                            statusComposerViewModelA06.A08 = null;
                                                                                            StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                            StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                            1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S9, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                                        }
                                                                                    }
                                                                                    statusComposerFragmentConfig = this.A0C;
                                                                                    if (statusComposerFragmentConfig == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        if (statusComposerFragmentConfig.A0C) {
                                                                                            this.A0O = true;
                                                                                        }
                                                                                        parentFragmentManager = getParentFragmentManager();
                                                                                        19I.A0H(this.A0n);
                                                                                        strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                        i = 0;
                                                                                        do {
                                                                                            parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                            i++;
                                                                                        } while (i < 2);
                                                                                        c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                        statusComposerFragmentConfig2 = this.A0C;
                                                                                        if (statusComposerFragmentConfig2 == null) {
                                                                                            csz.A0x("config");
                                                                                        } else {
                                                                                            msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                            String str16 = statusComposerFragmentConfig2.A05;
                                                                                            strA0f = statusComposerFragmentConfig2.A06;
                                                                                            if (strA0f == null) {
                                                                                                strA0f = 18l.A0f();
                                                                                            }
                                                                                            c5332MmcA0f.A02 = strA0f;
                                                                                            enumC4240MHpA03 = C5332Mmc.A03(str16);
                                                                                            if (enumC4240MHpA03 == null) {
                                                                                                enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                            }
                                                                                            c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                            c5332MmcA0f.A04 = false;
                                                                                            c5332MmcA0f.A05 = false;
                                                                                            c5332MmcA0f.A03 = false;
                                                                                            if (!this.A0K) {
                                                                                                return;
                                                                                            }
                                                                                            this.A0K = true;
                                                                                            19I.A0H(this.A0d);
                                                                                            if (this.A06 == null) {
                                                                                                return;
                                                                                            } else {
                                                                                                18k.A1I();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (bundle != null) {
                                                                        statusComposerFragmentConfig = this.A0C;
                                                                        if (statusComposerFragmentConfig == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            if (statusComposerFragmentConfig.A0C) {
                                                                                this.A0O = true;
                                                                            }
                                                                            parentFragmentManager = getParentFragmentManager();
                                                                            19I.A0H(this.A0n);
                                                                            strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                            i = 0;
                                                                            do {
                                                                                parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                i++;
                                                                            } while (i < 2);
                                                                            c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                            statusComposerFragmentConfig2 = this.A0C;
                                                                            if (statusComposerFragmentConfig2 == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                String str17 = statusComposerFragmentConfig2.A05;
                                                                                strA0f = statusComposerFragmentConfig2.A06;
                                                                                if (strA0f == null) {
                                                                                    strA0f = 18l.A0f();
                                                                                }
                                                                                c5332MmcA0f.A02 = strA0f;
                                                                                enumC4240MHpA03 = C5332Mmc.A03(str17);
                                                                                if (enumC4240MHpA03 == null) {
                                                                                    enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                }
                                                                                c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                c5332MmcA0f.A04 = false;
                                                                                c5332MmcA0f.A05 = false;
                                                                                c5332MmcA0f.A03 = false;
                                                                                if (!this.A0K) {
                                                                                    return;
                                                                                }
                                                                                this.A0K = true;
                                                                                19I.A0H(this.A0d);
                                                                                if (this.A06 == null) {
                                                                                    return;
                                                                                } else {
                                                                                    18k.A1I();
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        statusComposerFragmentConfig3 = this.A0C;
                                                                        if (statusComposerFragmentConfig3 == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            list = statusComposerFragmentConfig3.A08;
                                                                            if (list != null) {
                                                                                this.A0O = true;
                                                                                statusComposerViewModelA06 = A06(this);
                                                                                arrayListA02 = 39B.A02(list);
                                                                                while (r1.hasNext()) {
                                                                                    0V3[] r114 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                    arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                                }
                                                                                if (!arrayListA02.isEmpty()) {
                                                                                    r0 = statusComposerViewModelA06.A0N;
                                                                                    if (r0 != null) {
                                                                                        r0.AUe((CancellationException) null);
                                                                                    }
                                                                                    List listA1S10 = QJb.A1S(arrayListA02, 3);
                                                                                    List list13 = statusComposerViewModelA06.A0G;
                                                                                    arrayListA0z = 001.A0z();
                                                                                    while (r2.hasNext()) {
                                                                                        if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                            arrayListA0z.add(obj);
                                                                                        }
                                                                                    }
                                                                                    statusComposerViewModelA06.A0G = QJb.A1D(listA1S10, arrayListA0z);
                                                                                    statusComposerViewModelA06.A0W = false;
                                                                                    statusComposerViewModelA06.A07 = null;
                                                                                    statusComposerViewModelA06.A08 = null;
                                                                                    StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                    StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                    1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S10, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                                }
                                                                            }
                                                                            statusComposerFragmentConfig = this.A0C;
                                                                            if (statusComposerFragmentConfig == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                if (statusComposerFragmentConfig.A0C) {
                                                                                    this.A0O = true;
                                                                                }
                                                                                parentFragmentManager = getParentFragmentManager();
                                                                                19I.A0H(this.A0n);
                                                                                strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                i = 0;
                                                                                do {
                                                                                    parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                    i++;
                                                                                } while (i < 2);
                                                                                c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                statusComposerFragmentConfig2 = this.A0C;
                                                                                if (statusComposerFragmentConfig2 == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                    String str18 = statusComposerFragmentConfig2.A05;
                                                                                    strA0f = statusComposerFragmentConfig2.A06;
                                                                                    if (strA0f == null) {
                                                                                        strA0f = 18l.A0f();
                                                                                    }
                                                                                    c5332MmcA0f.A02 = strA0f;
                                                                                    enumC4240MHpA03 = C5332Mmc.A03(str18);
                                                                                    if (enumC4240MHpA03 == null) {
                                                                                        enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                    }
                                                                                    c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                    c5332MmcA0f.A04 = false;
                                                                                    c5332MmcA0f.A05 = false;
                                                                                    c5332MmcA0f.A03 = false;
                                                                                    if (!this.A0K) {
                                                                                        return;
                                                                                    }
                                                                                    this.A0K = true;
                                                                                    19I.A0H(this.A0d);
                                                                                    if (this.A06 == null) {
                                                                                        return;
                                                                                    } else {
                                                                                        18k.A1I();
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    19I.A0F(statusComposerViewModelA08.A0m);
                                                    if (statusComposerViewModelA08.A00 == null) {
                                                        csz.A0x("fbUserSession");
                                                    } else {
                                                        if (2OW.A05((0ry) 19I.A0F(statusComposerViewModelA08.A0g))) {
                                                            statusComposerViewModelA08.A08 = StatusElementType.ACTIVITY;
                                                            statusComposerViewModelA08.A07 = statusComposerViewModelA08.A06;
                                                        }
                                                        19I.A0F(statusComposerViewModelA08.A0m);
                                                        if (statusComposerViewModelA08.A00 == null) {
                                                            csz.A0x("fbUserSession");
                                                        } else {
                                                            r2 = (0ry) 19I.A0F(statusComposerViewModelA08.A0g);
                                                            csz.A0q(r2, 1);
                                                            r3 = 0ry.A05;
                                                            r4 = 1B2.A06();
                                                            if (r2 == r3) {
                                                                j = 72342728332030070L;
                                                            } else {
                                                                j = 72342522176417179L;
                                                            }
                                                            if (18k.A1Y(r4, j)) {
                                                                0Bb r115 = new 0Bb(new 0Jq[]{new C5972MyZ(statusComposerViewModelA08, 1)});
                                                                09n.A00();
                                                                0iV.A03(0ZN.A00(), r115);
                                                                statusComposerViewModelA08.A09 = r115;
                                                            }
                                                            r5 = (2OW) 19I.A0F(statusComposerViewModelA08.A0m);
                                                            fbUserSession = statusComposerViewModelA08.A00;
                                                            if (fbUserSession == null) {
                                                                csz.A0x("fbUserSession");
                                                            } else {
                                                                r6 = (0ry) 19I.A0F(statusComposerViewModelA08.A0g);
                                                                csz.A0q(r6, 1);
                                                                if (!r5.A0E(fbUserSession, r6) && r5.A0N(r6) && 2OW.A03(fbUserSession, r6)) {
                                                                    1Dr r20 = 1Dr.A09;
                                                                    csz.A0b(r20);
                                                                    if (2OW.A00(r6, r20) != MDI.PRIVACY_PICKER) {
                                                                        19I.A0F(statusComposerViewModelA08.A0m);
                                                                        fbUserSession2 = statusComposerViewModelA08.A00;
                                                                        if (fbUserSession2 == null) {
                                                                            csz.A0x("fbUserSession");
                                                                        } else {
                                                                            if (2OW.A03(fbUserSession2, (0ry) 19I.A0F(statusComposerViewModelA08.A0g))) {
                                                                                Dhg.A1J(statusComposerViewModelA08.A0q, true);
                                                                            } else {
                                                                                190.A03(213722);
                                                                                fbUserSession3 = statusComposerViewModelA08.A00;
                                                                                if (fbUserSession3 == null) {
                                                                                    csz.A0x("fbUserSession");
                                                                                } else {
                                                                                    NotesNuxStatusManager notesNuxStatusManager5 = new NotesNuxStatusManager();
                                                                                    notesNuxStatusManager5.A00 = fbUserSession3;
                                                                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                    1G9.A07(new NHp(notesNuxStatusManager5, statusComposerViewModelA08, (5Bx) null, 1), ViewModelKt.getViewModelScope(statusComposerViewModelA08));
                                                                                }
                                                                            }
                                                                            StatusComposerViewModel.A06(statusComposerViewModelA08);
                                                                            7Ce r116 = CoroutineExceptionHandler.Key;
                                                                            L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchProfilePhoto$$inlined$CoroutineExceptionHandler$1(r116)), LifecycleOwnerKt.getLifecycleScope(this), 77);
                                                                            L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchActionButtonIcons$$inlined$CoroutineExceptionHandler$1(r116)), LifecycleOwnerKt.getLifecycleScope(this), 76);
                                                                            if (bundle == null) {
                                                                                statusComposerFragmentConfig4 = this.A0C;
                                                                                if (statusComposerFragmentConfig4 == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    note = statusComposerFragmentConfig4.A03;
                                                                                    if (note != null) {
                                                                                        statusComposerViewModelA07 = A06(this);
                                                                                        if (!list2.isEmpty()) {
                                                                                            arrayListA0z2 = 001.A0z();
                                                                                            it = list2.iterator();
                                                                                            while (it.hasNext()) {
                                                                                                7Bt.A1U(arrayListA0z2, it);
                                                                                            }
                                                                                            listA1S = QJb.A1S(arrayListA0z2, 3);
                                                                                            arrayListA0z3 = 001.A0z();
                                                                                            it2 = list2.iterator();
                                                                                            while (it2.hasNext()) {
                                                                                                AbstractC1604L6x.A1X(arrayListA0z3, it2);
                                                                                            }
                                                                                            listA1S2 = QJb.A1S(arrayListA0z3, 3);
                                                                                            if (listA1S2.isEmpty()) {
                                                                                                r1 = statusComposerViewModelA07.A0N;
                                                                                                if (r1 != null) {
                                                                                                    r1.AUe((CancellationException) null);
                                                                                                }
                                                                                                statusComposerViewModelA07.A0G = listA1S2;
                                                                                                statusComposerViewModelA07.A0H = listA1S;
                                                                                                statusComposerViewModelA07.A0W = false;
                                                                                                statusComposerViewModelA07.A07 = null;
                                                                                                statusComposerViewModelA07.A08 = null;
                                                                                                StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                                                StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                                            } else {
                                                                                                r1 = statusComposerViewModelA07.A0N;
                                                                                                if (r1 != null) {
                                                                                                    r1.AUe((CancellationException) null);
                                                                                                }
                                                                                                statusComposerViewModelA07.A0G = listA1S2;
                                                                                                statusComposerViewModelA07.A0H = listA1S;
                                                                                                statusComposerViewModelA07.A0W = false;
                                                                                                statusComposerViewModelA07.A07 = null;
                                                                                                statusComposerViewModelA07.A08 = null;
                                                                                                StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                                                StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    if (bundle != null) {
                                                                                        statusComposerFragmentConfig = this.A0C;
                                                                                        if (statusComposerFragmentConfig == null) {
                                                                                            csz.A0x("config");
                                                                                        } else {
                                                                                            if (statusComposerFragmentConfig.A0C) {
                                                                                                this.A0O = true;
                                                                                            }
                                                                                            parentFragmentManager = getParentFragmentManager();
                                                                                            19I.A0H(this.A0n);
                                                                                            strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                            i = 0;
                                                                                            do {
                                                                                                parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                                i++;
                                                                                            } while (i < 2);
                                                                                            c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                            statusComposerFragmentConfig2 = this.A0C;
                                                                                            if (statusComposerFragmentConfig2 == null) {
                                                                                                csz.A0x("config");
                                                                                            } else {
                                                                                                msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                                String str19 = statusComposerFragmentConfig2.A05;
                                                                                                strA0f = statusComposerFragmentConfig2.A06;
                                                                                                if (strA0f == null) {
                                                                                                    strA0f = 18l.A0f();
                                                                                                }
                                                                                                c5332MmcA0f.A02 = strA0f;
                                                                                                enumC4240MHpA03 = C5332Mmc.A03(str19);
                                                                                                if (enumC4240MHpA03 == null) {
                                                                                                    enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                                }
                                                                                                c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                                c5332MmcA0f.A04 = false;
                                                                                                c5332MmcA0f.A05 = false;
                                                                                                c5332MmcA0f.A03 = false;
                                                                                                if (!this.A0K) {
                                                                                                    return;
                                                                                                }
                                                                                                this.A0K = true;
                                                                                                19I.A0H(this.A0d);
                                                                                                if (this.A06 == null) {
                                                                                                    return;
                                                                                                } else {
                                                                                                    18k.A1I();
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        statusComposerFragmentConfig3 = this.A0C;
                                                                                        if (statusComposerFragmentConfig3 == null) {
                                                                                            csz.A0x("config");
                                                                                        } else {
                                                                                            list = statusComposerFragmentConfig3.A08;
                                                                                            if (list != null) {
                                                                                                this.A0O = true;
                                                                                                statusComposerViewModelA06 = A06(this);
                                                                                                arrayListA02 = 39B.A02(list);
                                                                                                while (r1.hasNext()) {
                                                                                                    0V3[] r117 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                                    arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                                                }
                                                                                                if (!arrayListA02.isEmpty()) {
                                                                                                    r0 = statusComposerViewModelA06.A0N;
                                                                                                    if (r0 != null) {
                                                                                                        r0.AUe((CancellationException) null);
                                                                                                    }
                                                                                                    List listA1S11 = QJb.A1S(arrayListA02, 3);
                                                                                                    List list14 = statusComposerViewModelA06.A0G;
                                                                                                    arrayListA0z = 001.A0z();
                                                                                                    while (r2.hasNext()) {
                                                                                                        if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                                            arrayListA0z.add(obj);
                                                                                                        }
                                                                                                    }
                                                                                                    statusComposerViewModelA06.A0G = QJb.A1D(listA1S11, arrayListA0z);
                                                                                                    statusComposerViewModelA06.A0W = false;
                                                                                                    statusComposerViewModelA06.A07 = null;
                                                                                                    statusComposerViewModelA06.A08 = null;
                                                                                                    StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                                    StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                                    1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S11, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                                                }
                                                                                            }
                                                                                            statusComposerFragmentConfig = this.A0C;
                                                                                            if (statusComposerFragmentConfig == null) {
                                                                                                csz.A0x("config");
                                                                                            } else {
                                                                                                if (statusComposerFragmentConfig.A0C) {
                                                                                                    this.A0O = true;
                                                                                                }
                                                                                                parentFragmentManager = getParentFragmentManager();
                                                                                                19I.A0H(this.A0n);
                                                                                                strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                                i = 0;
                                                                                                do {
                                                                                                    parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                                    i++;
                                                                                                } while (i < 2);
                                                                                                c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                                statusComposerFragmentConfig2 = this.A0C;
                                                                                                if (statusComposerFragmentConfig2 == null) {
                                                                                                    csz.A0x("config");
                                                                                                } else {
                                                                                                    msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                                    String str110 = statusComposerFragmentConfig2.A05;
                                                                                                    strA0f = statusComposerFragmentConfig2.A06;
                                                                                                    if (strA0f == null) {
                                                                                                        strA0f = 18l.A0f();
                                                                                                    }
                                                                                                    c5332MmcA0f.A02 = strA0f;
                                                                                                    enumC4240MHpA03 = C5332Mmc.A03(str110);
                                                                                                    if (enumC4240MHpA03 == null) {
                                                                                                        enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                                    }
                                                                                                    c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                                    c5332MmcA0f.A04 = false;
                                                                                                    c5332MmcA0f.A05 = false;
                                                                                                    c5332MmcA0f.A03 = false;
                                                                                                    if (!this.A0K) {
                                                                                                        return;
                                                                                                    }
                                                                                                    this.A0K = true;
                                                                                                    19I.A0H(this.A0d);
                                                                                                    if (this.A06 == null) {
                                                                                                        return;
                                                                                                    } else {
                                                                                                        18k.A1I();
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else if (bundle != null) {
                                                                                statusComposerFragmentConfig = this.A0C;
                                                                                if (statusComposerFragmentConfig == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    if (statusComposerFragmentConfig.A0C) {
                                                                                        this.A0O = true;
                                                                                    }
                                                                                    parentFragmentManager = getParentFragmentManager();
                                                                                    19I.A0H(this.A0n);
                                                                                    strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                    i = 0;
                                                                                    do {
                                                                                        parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                        i++;
                                                                                    } while (i < 2);
                                                                                    c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                    statusComposerFragmentConfig2 = this.A0C;
                                                                                    if (statusComposerFragmentConfig2 == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                        String str111 = statusComposerFragmentConfig2.A05;
                                                                                        strA0f = statusComposerFragmentConfig2.A06;
                                                                                        if (strA0f == null) {
                                                                                            strA0f = 18l.A0f();
                                                                                        }
                                                                                        c5332MmcA0f.A02 = strA0f;
                                                                                        enumC4240MHpA03 = C5332Mmc.A03(str111);
                                                                                        if (enumC4240MHpA03 == null) {
                                                                                            enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                        }
                                                                                        c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                        c5332MmcA0f.A04 = false;
                                                                                        c5332MmcA0f.A05 = false;
                                                                                        c5332MmcA0f.A03 = false;
                                                                                        if (!this.A0K) {
                                                                                            return;
                                                                                        }
                                                                                        this.A0K = true;
                                                                                        19I.A0H(this.A0d);
                                                                                        if (this.A06 == null) {
                                                                                            return;
                                                                                        } else {
                                                                                            18k.A1I();
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                statusComposerFragmentConfig3 = this.A0C;
                                                                                if (statusComposerFragmentConfig3 == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    list = statusComposerFragmentConfig3.A08;
                                                                                    if (list != null) {
                                                                                        this.A0O = true;
                                                                                        statusComposerViewModelA06 = A06(this);
                                                                                        arrayListA02 = 39B.A02(list);
                                                                                        while (r1.hasNext()) {
                                                                                            0V3[] r118 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                            arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                                        }
                                                                                        if (!arrayListA02.isEmpty()) {
                                                                                            r0 = statusComposerViewModelA06.A0N;
                                                                                            if (r0 != null) {
                                                                                                r0.AUe((CancellationException) null);
                                                                                            }
                                                                                            List listA1S12 = QJb.A1S(arrayListA02, 3);
                                                                                            List list15 = statusComposerViewModelA06.A0G;
                                                                                            arrayListA0z = 001.A0z();
                                                                                            while (r2.hasNext()) {
                                                                                                if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                                    arrayListA0z.add(obj);
                                                                                                }
                                                                                            }
                                                                                            statusComposerViewModelA06.A0G = QJb.A1D(listA1S12, arrayListA0z);
                                                                                            statusComposerViewModelA06.A0W = false;
                                                                                            statusComposerViewModelA06.A07 = null;
                                                                                            statusComposerViewModelA06.A08 = null;
                                                                                            StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                            StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                            1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S12, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                                        }
                                                                                    }
                                                                                    statusComposerFragmentConfig = this.A0C;
                                                                                    if (statusComposerFragmentConfig == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        if (statusComposerFragmentConfig.A0C) {
                                                                                            this.A0O = true;
                                                                                        }
                                                                                        parentFragmentManager = getParentFragmentManager();
                                                                                        19I.A0H(this.A0n);
                                                                                        strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                        i = 0;
                                                                                        do {
                                                                                            parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                            i++;
                                                                                        } while (i < 2);
                                                                                        c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                        statusComposerFragmentConfig2 = this.A0C;
                                                                                        if (statusComposerFragmentConfig2 == null) {
                                                                                            csz.A0x("config");
                                                                                        } else {
                                                                                            msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                            String str112 = statusComposerFragmentConfig2.A05;
                                                                                            strA0f = statusComposerFragmentConfig2.A06;
                                                                                            if (strA0f == null) {
                                                                                                strA0f = 18l.A0f();
                                                                                            }
                                                                                            c5332MmcA0f.A02 = strA0f;
                                                                                            enumC4240MHpA03 = C5332Mmc.A03(str112);
                                                                                            if (enumC4240MHpA03 == null) {
                                                                                                enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                            }
                                                                                            c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                            c5332MmcA0f.A04 = false;
                                                                                            c5332MmcA0f.A05 = false;
                                                                                            c5332MmcA0f.A03 = false;
                                                                                            if (!this.A0K) {
                                                                                                return;
                                                                                            }
                                                                                            this.A0K = true;
                                                                                            19I.A0H(this.A0d);
                                                                                            if (this.A06 == null) {
                                                                                                return;
                                                                                            } else {
                                                                                                18k.A1I();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        int iOrdinal = r6.ordinal();
                                                                        if (iOrdinal == 1) {
                                                                            r7 = 1B2.A06();
                                                                            j2 = 72344369004429423L;
                                                                        } else if (iOrdinal == 0) {
                                                                            r7 = 1B2.A06();
                                                                            j2 = 72343325327374017L;
                                                                        } else {
                                                                            19I.A0F(statusComposerViewModelA08.A0m);
                                                                            fbUserSession2 = statusComposerViewModelA08.A00;
                                                                            if (fbUserSession2 == null) {
                                                                                csz.A0x("fbUserSession");
                                                                            } else {
                                                                                if (2OW.A03(fbUserSession2, (0ry) 19I.A0F(statusComposerViewModelA08.A0g))) {
                                                                                    Dhg.A1J(statusComposerViewModelA08.A0q, true);
                                                                                } else {
                                                                                    190.A03(213722);
                                                                                    fbUserSession3 = statusComposerViewModelA08.A00;
                                                                                    if (fbUserSession3 == null) {
                                                                                        csz.A0x("fbUserSession");
                                                                                    } else {
                                                                                        NotesNuxStatusManager notesNuxStatusManager6 = new NotesNuxStatusManager();
                                                                                        notesNuxStatusManager6.A00 = fbUserSession3;
                                                                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                        1G9.A07(new NHp(notesNuxStatusManager6, statusComposerViewModelA08, (5Bx) null, 1), ViewModelKt.getViewModelScope(statusComposerViewModelA08));
                                                                                    }
                                                                                }
                                                                                StatusComposerViewModel.A06(statusComposerViewModelA08);
                                                                                7Ce r119 = CoroutineExceptionHandler.Key;
                                                                                L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchProfilePhoto$$inlined$CoroutineExceptionHandler$1(r119)), LifecycleOwnerKt.getLifecycleScope(this), 77);
                                                                                L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchActionButtonIcons$$inlined$CoroutineExceptionHandler$1(r119)), LifecycleOwnerKt.getLifecycleScope(this), 76);
                                                                                if (bundle == null) {
                                                                                    statusComposerFragmentConfig4 = this.A0C;
                                                                                    if (statusComposerFragmentConfig4 == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        note = statusComposerFragmentConfig4.A03;
                                                                                        if (note != null) {
                                                                                            statusComposerViewModelA07 = A06(this);
                                                                                            if (!list2.isEmpty()) {
                                                                                                arrayListA0z2 = 001.A0z();
                                                                                                it = list2.iterator();
                                                                                                while (it.hasNext()) {
                                                                                                    7Bt.A1U(arrayListA0z2, it);
                                                                                                }
                                                                                                listA1S = QJb.A1S(arrayListA0z2, 3);
                                                                                                arrayListA0z3 = 001.A0z();
                                                                                                it2 = list2.iterator();
                                                                                                while (it2.hasNext()) {
                                                                                                    AbstractC1604L6x.A1X(arrayListA0z3, it2);
                                                                                                }
                                                                                                listA1S2 = QJb.A1S(arrayListA0z3, 3);
                                                                                                if (listA1S2.isEmpty()) {
                                                                                                    r1 = statusComposerViewModelA07.A0N;
                                                                                                    if (r1 != null) {
                                                                                                        r1.AUe((CancellationException) null);
                                                                                                    }
                                                                                                    statusComposerViewModelA07.A0G = listA1S2;
                                                                                                    statusComposerViewModelA07.A0H = listA1S;
                                                                                                    statusComposerViewModelA07.A0W = false;
                                                                                                    statusComposerViewModelA07.A07 = null;
                                                                                                    statusComposerViewModelA07.A08 = null;
                                                                                                    StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                                                    StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                                                } else {
                                                                                                    r1 = statusComposerViewModelA07.A0N;
                                                                                                    if (r1 != null) {
                                                                                                        r1.AUe((CancellationException) null);
                                                                                                    }
                                                                                                    statusComposerViewModelA07.A0G = listA1S2;
                                                                                                    statusComposerViewModelA07.A0H = listA1S;
                                                                                                    statusComposerViewModelA07.A0W = false;
                                                                                                    statusComposerViewModelA07.A07 = null;
                                                                                                    statusComposerViewModelA07.A08 = null;
                                                                                                    StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                                                    StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (bundle != null) {
                                                                                            statusComposerFragmentConfig = this.A0C;
                                                                                            if (statusComposerFragmentConfig == null) {
                                                                                                csz.A0x("config");
                                                                                            } else {
                                                                                                if (statusComposerFragmentConfig.A0C) {
                                                                                                    this.A0O = true;
                                                                                                }
                                                                                                parentFragmentManager = getParentFragmentManager();
                                                                                                19I.A0H(this.A0n);
                                                                                                strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                                i = 0;
                                                                                                do {
                                                                                                    parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                                    i++;
                                                                                                } while (i < 2);
                                                                                                c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                                statusComposerFragmentConfig2 = this.A0C;
                                                                                                if (statusComposerFragmentConfig2 == null) {
                                                                                                    csz.A0x("config");
                                                                                                } else {
                                                                                                    msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                                    String str113 = statusComposerFragmentConfig2.A05;
                                                                                                    strA0f = statusComposerFragmentConfig2.A06;
                                                                                                    if (strA0f == null) {
                                                                                                        strA0f = 18l.A0f();
                                                                                                    }
                                                                                                    c5332MmcA0f.A02 = strA0f;
                                                                                                    enumC4240MHpA03 = C5332Mmc.A03(str113);
                                                                                                    if (enumC4240MHpA03 == null) {
                                                                                                        enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                                    }
                                                                                                    c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                                    c5332MmcA0f.A04 = false;
                                                                                                    c5332MmcA0f.A05 = false;
                                                                                                    c5332MmcA0f.A03 = false;
                                                                                                    if (!this.A0K) {
                                                                                                        return;
                                                                                                    }
                                                                                                    this.A0K = true;
                                                                                                    19I.A0H(this.A0d);
                                                                                                    if (this.A06 == null) {
                                                                                                        return;
                                                                                                    } else {
                                                                                                        18k.A1I();
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            statusComposerFragmentConfig3 = this.A0C;
                                                                                            if (statusComposerFragmentConfig3 == null) {
                                                                                                csz.A0x("config");
                                                                                            } else {
                                                                                                list = statusComposerFragmentConfig3.A08;
                                                                                                if (list != null) {
                                                                                                    this.A0O = true;
                                                                                                    statusComposerViewModelA06 = A06(this);
                                                                                                    arrayListA02 = 39B.A02(list);
                                                                                                    while (r1.hasNext()) {
                                                                                                        0V3[] r1110 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                                        arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                                                    }
                                                                                                    if (!arrayListA02.isEmpty()) {
                                                                                                        r0 = statusComposerViewModelA06.A0N;
                                                                                                        if (r0 != null) {
                                                                                                            r0.AUe((CancellationException) null);
                                                                                                        }
                                                                                                        List listA1S13 = QJb.A1S(arrayListA02, 3);
                                                                                                        List list16 = statusComposerViewModelA06.A0G;
                                                                                                        arrayListA0z = 001.A0z();
                                                                                                        while (r2.hasNext()) {
                                                                                                            if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                                                arrayListA0z.add(obj);
                                                                                                            }
                                                                                                        }
                                                                                                        statusComposerViewModelA06.A0G = QJb.A1D(listA1S13, arrayListA0z);
                                                                                                        statusComposerViewModelA06.A0W = false;
                                                                                                        statusComposerViewModelA06.A07 = null;
                                                                                                        statusComposerViewModelA06.A08 = null;
                                                                                                        StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                                        StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                                        1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S13, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                                                    }
                                                                                                }
                                                                                                statusComposerFragmentConfig = this.A0C;
                                                                                                if (statusComposerFragmentConfig == null) {
                                                                                                    csz.A0x("config");
                                                                                                } else {
                                                                                                    if (statusComposerFragmentConfig.A0C) {
                                                                                                        this.A0O = true;
                                                                                                    }
                                                                                                    parentFragmentManager = getParentFragmentManager();
                                                                                                    19I.A0H(this.A0n);
                                                                                                    strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                                    i = 0;
                                                                                                    do {
                                                                                                        parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                                        i++;
                                                                                                    } while (i < 2);
                                                                                                    c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                                    statusComposerFragmentConfig2 = this.A0C;
                                                                                                    if (statusComposerFragmentConfig2 == null) {
                                                                                                        csz.A0x("config");
                                                                                                    } else {
                                                                                                        msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                                        String str114 = statusComposerFragmentConfig2.A05;
                                                                                                        strA0f = statusComposerFragmentConfig2.A06;
                                                                                                        if (strA0f == null) {
                                                                                                            strA0f = 18l.A0f();
                                                                                                        }
                                                                                                        c5332MmcA0f.A02 = strA0f;
                                                                                                        enumC4240MHpA03 = C5332Mmc.A03(str114);
                                                                                                        if (enumC4240MHpA03 == null) {
                                                                                                            enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                                        }
                                                                                                        c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                                        c5332MmcA0f.A04 = false;
                                                                                                        c5332MmcA0f.A05 = false;
                                                                                                        c5332MmcA0f.A03 = false;
                                                                                                        if (!this.A0K) {
                                                                                                            return;
                                                                                                        }
                                                                                                        this.A0K = true;
                                                                                                        19I.A0H(this.A0d);
                                                                                                        if (this.A06 == null) {
                                                                                                            return;
                                                                                                        } else {
                                                                                                            18k.A1I();
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else if (bundle != null) {
                                                                                    statusComposerFragmentConfig = this.A0C;
                                                                                    if (statusComposerFragmentConfig == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        if (statusComposerFragmentConfig.A0C) {
                                                                                            this.A0O = true;
                                                                                        }
                                                                                        parentFragmentManager = getParentFragmentManager();
                                                                                        19I.A0H(this.A0n);
                                                                                        strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                        i = 0;
                                                                                        do {
                                                                                            parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                            i++;
                                                                                        } while (i < 2);
                                                                                        c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                        statusComposerFragmentConfig2 = this.A0C;
                                                                                        if (statusComposerFragmentConfig2 == null) {
                                                                                            csz.A0x("config");
                                                                                        } else {
                                                                                            msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                            String str115 = statusComposerFragmentConfig2.A05;
                                                                                            strA0f = statusComposerFragmentConfig2.A06;
                                                                                            if (strA0f == null) {
                                                                                                strA0f = 18l.A0f();
                                                                                            }
                                                                                            c5332MmcA0f.A02 = strA0f;
                                                                                            enumC4240MHpA03 = C5332Mmc.A03(str115);
                                                                                            if (enumC4240MHpA03 == null) {
                                                                                                enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                            }
                                                                                            c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                            c5332MmcA0f.A04 = false;
                                                                                            c5332MmcA0f.A05 = false;
                                                                                            c5332MmcA0f.A03 = false;
                                                                                            if (!this.A0K) {
                                                                                                return;
                                                                                            }
                                                                                            this.A0K = true;
                                                                                            19I.A0H(this.A0d);
                                                                                            if (this.A06 == null) {
                                                                                                return;
                                                                                            } else {
                                                                                                18k.A1I();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    statusComposerFragmentConfig3 = this.A0C;
                                                                                    if (statusComposerFragmentConfig3 == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        list = statusComposerFragmentConfig3.A08;
                                                                                        if (list != null) {
                                                                                            this.A0O = true;
                                                                                            statusComposerViewModelA06 = A06(this);
                                                                                            arrayListA02 = 39B.A02(list);
                                                                                            while (r1.hasNext()) {
                                                                                                0V3[] r1111 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                                arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                                            }
                                                                                            if (!arrayListA02.isEmpty()) {
                                                                                                r0 = statusComposerViewModelA06.A0N;
                                                                                                if (r0 != null) {
                                                                                                    r0.AUe((CancellationException) null);
                                                                                                }
                                                                                                List listA1S14 = QJb.A1S(arrayListA02, 3);
                                                                                                List list17 = statusComposerViewModelA06.A0G;
                                                                                                arrayListA0z = 001.A0z();
                                                                                                while (r2.hasNext()) {
                                                                                                    if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                                        arrayListA0z.add(obj);
                                                                                                    }
                                                                                                }
                                                                                                statusComposerViewModelA06.A0G = QJb.A1D(listA1S14, arrayListA0z);
                                                                                                statusComposerViewModelA06.A0W = false;
                                                                                                statusComposerViewModelA06.A07 = null;
                                                                                                statusComposerViewModelA06.A08 = null;
                                                                                                StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                                StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                                1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S14, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                                            }
                                                                                        }
                                                                                        statusComposerFragmentConfig = this.A0C;
                                                                                        if (statusComposerFragmentConfig == null) {
                                                                                            csz.A0x("config");
                                                                                        } else {
                                                                                            if (statusComposerFragmentConfig.A0C) {
                                                                                                this.A0O = true;
                                                                                            }
                                                                                            parentFragmentManager = getParentFragmentManager();
                                                                                            19I.A0H(this.A0n);
                                                                                            strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                            i = 0;
                                                                                            do {
                                                                                                parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                                i++;
                                                                                            } while (i < 2);
                                                                                            c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                            statusComposerFragmentConfig2 = this.A0C;
                                                                                            if (statusComposerFragmentConfig2 == null) {
                                                                                                csz.A0x("config");
                                                                                            } else {
                                                                                                msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                                String str116 = statusComposerFragmentConfig2.A05;
                                                                                                strA0f = statusComposerFragmentConfig2.A06;
                                                                                                if (strA0f == null) {
                                                                                                    strA0f = 18l.A0f();
                                                                                                }
                                                                                                c5332MmcA0f.A02 = strA0f;
                                                                                                enumC4240MHpA03 = C5332Mmc.A03(str116);
                                                                                                if (enumC4240MHpA03 == null) {
                                                                                                    enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                                }
                                                                                                c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                                c5332MmcA0f.A04 = false;
                                                                                                c5332MmcA0f.A05 = false;
                                                                                                c5332MmcA0f.A03 = false;
                                                                                                if (!this.A0K) {
                                                                                                    return;
                                                                                                }
                                                                                                this.A0K = true;
                                                                                                19I.A0H(this.A0d);
                                                                                                if (this.A06 == null) {
                                                                                                    return;
                                                                                                } else {
                                                                                                    18k.A1I();
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        if (18k.A1Y(r7, j2)) {
                                                                            Dhg.A1J(statusComposerViewModelA08.A0q, true);
                                                                            statusComposerViewModelA08.A0R = true;
                                                                            statusComposerViewModelA08.A0a = true;
                                                                            StatusComposerViewModel.A08(statusComposerViewModelA08);
                                                                        } else {
                                                                            19I.A0F(statusComposerViewModelA08.A0m);
                                                                            fbUserSession2 = statusComposerViewModelA08.A00;
                                                                            if (fbUserSession2 == null) {
                                                                                csz.A0x("fbUserSession");
                                                                            } else if (2OW.A03(fbUserSession2, (0ry) 19I.A0F(statusComposerViewModelA08.A0g))) {
                                                                                Dhg.A1J(statusComposerViewModelA08.A0q, true);
                                                                            } else {
                                                                                190.A03(213722);
                                                                                fbUserSession3 = statusComposerViewModelA08.A00;
                                                                                if (fbUserSession3 == null) {
                                                                                    csz.A0x("fbUserSession");
                                                                                } else {
                                                                                    NotesNuxStatusManager notesNuxStatusManager7 = new NotesNuxStatusManager();
                                                                                    notesNuxStatusManager7.A00 = fbUserSession3;
                                                                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                    1G9.A07(new NHp(notesNuxStatusManager7, statusComposerViewModelA08, (5Bx) null, 1), ViewModelKt.getViewModelScope(statusComposerViewModelA08));
                                                                                }
                                                                            }
                                                                        }
                                                                        StatusComposerViewModel.A06(statusComposerViewModelA08);
                                                                        7Ce r1112 = CoroutineExceptionHandler.Key;
                                                                        L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchProfilePhoto$$inlined$CoroutineExceptionHandler$1(r1112)), LifecycleOwnerKt.getLifecycleScope(this), 77);
                                                                        L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchActionButtonIcons$$inlined$CoroutineExceptionHandler$1(r1112)), LifecycleOwnerKt.getLifecycleScope(this), 76);
                                                                        if (bundle == null) {
                                                                            statusComposerFragmentConfig4 = this.A0C;
                                                                            if (statusComposerFragmentConfig4 == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                note = statusComposerFragmentConfig4.A03;
                                                                                if (note != null) {
                                                                                    statusComposerViewModelA07 = A06(this);
                                                                                    if (!list2.isEmpty()) {
                                                                                        arrayListA0z2 = 001.A0z();
                                                                                        it = list2.iterator();
                                                                                        while (it.hasNext()) {
                                                                                            7Bt.A1U(arrayListA0z2, it);
                                                                                        }
                                                                                        listA1S = QJb.A1S(arrayListA0z2, 3);
                                                                                        arrayListA0z3 = 001.A0z();
                                                                                        it2 = list2.iterator();
                                                                                        while (it2.hasNext()) {
                                                                                            AbstractC1604L6x.A1X(arrayListA0z3, it2);
                                                                                        }
                                                                                        listA1S2 = QJb.A1S(arrayListA0z3, 3);
                                                                                        if (listA1S2.isEmpty()) {
                                                                                            r1 = statusComposerViewModelA07.A0N;
                                                                                            if (r1 != null) {
                                                                                                r1.AUe((CancellationException) null);
                                                                                            }
                                                                                            statusComposerViewModelA07.A0G = listA1S2;
                                                                                            statusComposerViewModelA07.A0H = listA1S;
                                                                                            statusComposerViewModelA07.A0W = false;
                                                                                            statusComposerViewModelA07.A07 = null;
                                                                                            statusComposerViewModelA07.A08 = null;
                                                                                            StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                                            StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                                        } else {
                                                                                            r1 = statusComposerViewModelA07.A0N;
                                                                                            if (r1 != null) {
                                                                                                r1.AUe((CancellationException) null);
                                                                                            }
                                                                                            statusComposerViewModelA07.A0G = listA1S2;
                                                                                            statusComposerViewModelA07.A0H = listA1S;
                                                                                            statusComposerViewModelA07.A0W = false;
                                                                                            statusComposerViewModelA07.A07 = null;
                                                                                            statusComposerViewModelA07.A08 = null;
                                                                                            StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                                            StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (bundle != null) {
                                                                                    statusComposerFragmentConfig = this.A0C;
                                                                                    if (statusComposerFragmentConfig == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        if (statusComposerFragmentConfig.A0C) {
                                                                                            this.A0O = true;
                                                                                        }
                                                                                        parentFragmentManager = getParentFragmentManager();
                                                                                        19I.A0H(this.A0n);
                                                                                        strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                        i = 0;
                                                                                        do {
                                                                                            parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                            i++;
                                                                                        } while (i < 2);
                                                                                        c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                        statusComposerFragmentConfig2 = this.A0C;
                                                                                        if (statusComposerFragmentConfig2 == null) {
                                                                                            csz.A0x("config");
                                                                                        } else {
                                                                                            msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                            String str117 = statusComposerFragmentConfig2.A05;
                                                                                            strA0f = statusComposerFragmentConfig2.A06;
                                                                                            if (strA0f == null) {
                                                                                                strA0f = 18l.A0f();
                                                                                            }
                                                                                            c5332MmcA0f.A02 = strA0f;
                                                                                            enumC4240MHpA03 = C5332Mmc.A03(str117);
                                                                                            if (enumC4240MHpA03 == null) {
                                                                                                enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                            }
                                                                                            c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                            c5332MmcA0f.A04 = false;
                                                                                            c5332MmcA0f.A05 = false;
                                                                                            c5332MmcA0f.A03 = false;
                                                                                            if (!this.A0K) {
                                                                                                return;
                                                                                            }
                                                                                            this.A0K = true;
                                                                                            19I.A0H(this.A0d);
                                                                                            if (this.A06 == null) {
                                                                                                return;
                                                                                            } else {
                                                                                                18k.A1I();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    statusComposerFragmentConfig3 = this.A0C;
                                                                                    if (statusComposerFragmentConfig3 == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        list = statusComposerFragmentConfig3.A08;
                                                                                        if (list != null) {
                                                                                            this.A0O = true;
                                                                                            statusComposerViewModelA06 = A06(this);
                                                                                            arrayListA02 = 39B.A02(list);
                                                                                            while (r1.hasNext()) {
                                                                                                0V3[] r1113 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                                arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                                            }
                                                                                            if (!arrayListA02.isEmpty()) {
                                                                                                r0 = statusComposerViewModelA06.A0N;
                                                                                                if (r0 != null) {
                                                                                                    r0.AUe((CancellationException) null);
                                                                                                }
                                                                                                List listA1S15 = QJb.A1S(arrayListA02, 3);
                                                                                                List list18 = statusComposerViewModelA06.A0G;
                                                                                                arrayListA0z = 001.A0z();
                                                                                                while (r2.hasNext()) {
                                                                                                    if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                                        arrayListA0z.add(obj);
                                                                                                    }
                                                                                                }
                                                                                                statusComposerViewModelA06.A0G = QJb.A1D(listA1S15, arrayListA0z);
                                                                                                statusComposerViewModelA06.A0W = false;
                                                                                                statusComposerViewModelA06.A07 = null;
                                                                                                statusComposerViewModelA06.A08 = null;
                                                                                                StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                                StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                                1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S15, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                                            }
                                                                                        }
                                                                                        statusComposerFragmentConfig = this.A0C;
                                                                                        if (statusComposerFragmentConfig == null) {
                                                                                            csz.A0x("config");
                                                                                        } else {
                                                                                            if (statusComposerFragmentConfig.A0C) {
                                                                                                this.A0O = true;
                                                                                            }
                                                                                            parentFragmentManager = getParentFragmentManager();
                                                                                            19I.A0H(this.A0n);
                                                                                            strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                            i = 0;
                                                                                            do {
                                                                                                parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                                i++;
                                                                                            } while (i < 2);
                                                                                            c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                            statusComposerFragmentConfig2 = this.A0C;
                                                                                            if (statusComposerFragmentConfig2 == null) {
                                                                                                csz.A0x("config");
                                                                                            } else {
                                                                                                msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                                String str118 = statusComposerFragmentConfig2.A05;
                                                                                                strA0f = statusComposerFragmentConfig2.A06;
                                                                                                if (strA0f == null) {
                                                                                                    strA0f = 18l.A0f();
                                                                                                }
                                                                                                c5332MmcA0f.A02 = strA0f;
                                                                                                enumC4240MHpA03 = C5332Mmc.A03(str118);
                                                                                                if (enumC4240MHpA03 == null) {
                                                                                                    enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                                }
                                                                                                c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                                c5332MmcA0f.A04 = false;
                                                                                                c5332MmcA0f.A05 = false;
                                                                                                c5332MmcA0f.A03 = false;
                                                                                                if (!this.A0K) {
                                                                                                    return;
                                                                                                }
                                                                                                this.A0K = true;
                                                                                                19I.A0H(this.A0d);
                                                                                                if (this.A06 == null) {
                                                                                                    return;
                                                                                                } else {
                                                                                                    18k.A1I();
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else if (bundle != null) {
                                                                            statusComposerFragmentConfig = this.A0C;
                                                                            if (statusComposerFragmentConfig == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                if (statusComposerFragmentConfig.A0C) {
                                                                                    this.A0O = true;
                                                                                }
                                                                                parentFragmentManager = getParentFragmentManager();
                                                                                19I.A0H(this.A0n);
                                                                                strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                i = 0;
                                                                                do {
                                                                                    parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                    i++;
                                                                                } while (i < 2);
                                                                                c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                statusComposerFragmentConfig2 = this.A0C;
                                                                                if (statusComposerFragmentConfig2 == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                    String str119 = statusComposerFragmentConfig2.A05;
                                                                                    strA0f = statusComposerFragmentConfig2.A06;
                                                                                    if (strA0f == null) {
                                                                                        strA0f = 18l.A0f();
                                                                                    }
                                                                                    c5332MmcA0f.A02 = strA0f;
                                                                                    enumC4240MHpA03 = C5332Mmc.A03(str119);
                                                                                    if (enumC4240MHpA03 == null) {
                                                                                        enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                    }
                                                                                    c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                    c5332MmcA0f.A04 = false;
                                                                                    c5332MmcA0f.A05 = false;
                                                                                    c5332MmcA0f.A03 = false;
                                                                                    if (!this.A0K) {
                                                                                        return;
                                                                                    }
                                                                                    this.A0K = true;
                                                                                    19I.A0H(this.A0d);
                                                                                    if (this.A06 == null) {
                                                                                        return;
                                                                                    } else {
                                                                                        18k.A1I();
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            statusComposerFragmentConfig3 = this.A0C;
                                                                            if (statusComposerFragmentConfig3 == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                list = statusComposerFragmentConfig3.A08;
                                                                                if (list != null) {
                                                                                    this.A0O = true;
                                                                                    statusComposerViewModelA06 = A06(this);
                                                                                    arrayListA02 = 39B.A02(list);
                                                                                    while (r1.hasNext()) {
                                                                                        0V3[] r1114 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                        arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                                    }
                                                                                    if (!arrayListA02.isEmpty()) {
                                                                                        r0 = statusComposerViewModelA06.A0N;
                                                                                        if (r0 != null) {
                                                                                            r0.AUe((CancellationException) null);
                                                                                        }
                                                                                        List listA1S16 = QJb.A1S(arrayListA02, 3);
                                                                                        List list19 = statusComposerViewModelA06.A0G;
                                                                                        arrayListA0z = 001.A0z();
                                                                                        while (r2.hasNext()) {
                                                                                            if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                                arrayListA0z.add(obj);
                                                                                            }
                                                                                        }
                                                                                        statusComposerViewModelA06.A0G = QJb.A1D(listA1S16, arrayListA0z);
                                                                                        statusComposerViewModelA06.A0W = false;
                                                                                        statusComposerViewModelA06.A07 = null;
                                                                                        statusComposerViewModelA06.A08 = null;
                                                                                        StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                        StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                        1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S16, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                                    }
                                                                                }
                                                                                statusComposerFragmentConfig = this.A0C;
                                                                                if (statusComposerFragmentConfig == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    if (statusComposerFragmentConfig.A0C) {
                                                                                        this.A0O = true;
                                                                                    }
                                                                                    parentFragmentManager = getParentFragmentManager();
                                                                                    19I.A0H(this.A0n);
                                                                                    strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                    i = 0;
                                                                                    do {
                                                                                        parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                        i++;
                                                                                    } while (i < 2);
                                                                                    c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                    statusComposerFragmentConfig2 = this.A0C;
                                                                                    if (statusComposerFragmentConfig2 == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                        String str1110 = statusComposerFragmentConfig2.A05;
                                                                                        strA0f = statusComposerFragmentConfig2.A06;
                                                                                        if (strA0f == null) {
                                                                                            strA0f = 18l.A0f();
                                                                                        }
                                                                                        c5332MmcA0f.A02 = strA0f;
                                                                                        enumC4240MHpA03 = C5332Mmc.A03(str1110);
                                                                                        if (enumC4240MHpA03 == null) {
                                                                                            enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                        }
                                                                                        c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                        c5332MmcA0f.A04 = false;
                                                                                        c5332MmcA0f.A05 = false;
                                                                                        c5332MmcA0f.A03 = false;
                                                                                        if (!this.A0K) {
                                                                                            return;
                                                                                        }
                                                                                        this.A0K = true;
                                                                                        19I.A0H(this.A0d);
                                                                                        if (this.A06 == null) {
                                                                                            return;
                                                                                        } else {
                                                                                            18k.A1I();
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    19I.A0F(statusComposerViewModelA08.A0m);
                                                                    fbUserSession2 = statusComposerViewModelA08.A00;
                                                                    if (fbUserSession2 == null) {
                                                                        csz.A0x("fbUserSession");
                                                                    } else {
                                                                        if (2OW.A03(fbUserSession2, (0ry) 19I.A0F(statusComposerViewModelA08.A0g))) {
                                                                            Dhg.A1J(statusComposerViewModelA08.A0q, true);
                                                                        } else {
                                                                            190.A03(213722);
                                                                            fbUserSession3 = statusComposerViewModelA08.A00;
                                                                            if (fbUserSession3 == null) {
                                                                                csz.A0x("fbUserSession");
                                                                            } else {
                                                                                NotesNuxStatusManager notesNuxStatusManager8 = new NotesNuxStatusManager();
                                                                                notesNuxStatusManager8.A00 = fbUserSession3;
                                                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                1G9.A07(new NHp(notesNuxStatusManager8, statusComposerViewModelA08, (5Bx) null, 1), ViewModelKt.getViewModelScope(statusComposerViewModelA08));
                                                                            }
                                                                        }
                                                                        StatusComposerViewModel.A06(statusComposerViewModelA08);
                                                                        7Ce r1115 = CoroutineExceptionHandler.Key;
                                                                        L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchProfilePhoto$$inlined$CoroutineExceptionHandler$1(r1115)), LifecycleOwnerKt.getLifecycleScope(this), 77);
                                                                        L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchActionButtonIcons$$inlined$CoroutineExceptionHandler$1(r1115)), LifecycleOwnerKt.getLifecycleScope(this), 76);
                                                                        if (bundle == null) {
                                                                            statusComposerFragmentConfig4 = this.A0C;
                                                                            if (statusComposerFragmentConfig4 == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                note = statusComposerFragmentConfig4.A03;
                                                                                if (note != null && (list2 = note.A0R) != null) {
                                                                                    statusComposerViewModelA07 = A06(this);
                                                                                    if (!list2.isEmpty()) {
                                                                                        arrayListA0z2 = 001.A0z();
                                                                                        it = list2.iterator();
                                                                                        while (it.hasNext()) {
                                                                                            7Bt.A1U(arrayListA0z2, it);
                                                                                        }
                                                                                        listA1S = QJb.A1S(arrayListA0z2, 3);
                                                                                        arrayListA0z3 = 001.A0z();
                                                                                        it2 = list2.iterator();
                                                                                        while (it2.hasNext()) {
                                                                                            AbstractC1604L6x.A1X(arrayListA0z3, it2);
                                                                                        }
                                                                                        listA1S2 = QJb.A1S(arrayListA0z3, 3);
                                                                                        if (listA1S2.isEmpty() || !listA1S.isEmpty()) {
                                                                                            r1 = statusComposerViewModelA07.A0N;
                                                                                            if (r1 != null) {
                                                                                                r1.AUe((CancellationException) null);
                                                                                            }
                                                                                            statusComposerViewModelA07.A0G = listA1S2;
                                                                                            statusComposerViewModelA07.A0H = listA1S;
                                                                                            statusComposerViewModelA07.A0W = false;
                                                                                            statusComposerViewModelA07.A07 = null;
                                                                                            statusComposerViewModelA07.A08 = null;
                                                                                            StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                                            StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (bundle != null) {
                                                                                    statusComposerFragmentConfig = this.A0C;
                                                                                    if (statusComposerFragmentConfig == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        if (statusComposerFragmentConfig.A0C) {
                                                                                            this.A0O = true;
                                                                                        }
                                                                                        parentFragmentManager = getParentFragmentManager();
                                                                                        19I.A0H(this.A0n);
                                                                                        strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                        i = 0;
                                                                                        do {
                                                                                            parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                            i++;
                                                                                        } while (i < 2);
                                                                                        c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                        statusComposerFragmentConfig2 = this.A0C;
                                                                                        if (statusComposerFragmentConfig2 == null) {
                                                                                            csz.A0x("config");
                                                                                        } else {
                                                                                            msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                            String str1111 = statusComposerFragmentConfig2.A05;
                                                                                            strA0f = statusComposerFragmentConfig2.A06;
                                                                                            if (strA0f == null) {
                                                                                                strA0f = 18l.A0f();
                                                                                            }
                                                                                            c5332MmcA0f.A02 = strA0f;
                                                                                            enumC4240MHpA03 = C5332Mmc.A03(str1111);
                                                                                            if (enumC4240MHpA03 == null) {
                                                                                                enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                            }
                                                                                            c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                            c5332MmcA0f.A04 = false;
                                                                                            c5332MmcA0f.A05 = false;
                                                                                            c5332MmcA0f.A03 = false;
                                                                                            if (!this.A0K) {
                                                                                                return;
                                                                                            }
                                                                                            this.A0K = true;
                                                                                            19I.A0H(this.A0d);
                                                                                            if (this.A06 == null) {
                                                                                                return;
                                                                                            } else {
                                                                                                18k.A1I();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    statusComposerFragmentConfig3 = this.A0C;
                                                                                    if (statusComposerFragmentConfig3 == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        list = statusComposerFragmentConfig3.A08;
                                                                                        if (list != null) {
                                                                                            this.A0O = true;
                                                                                            statusComposerViewModelA06 = A06(this);
                                                                                            arrayListA02 = 39B.A02(list);
                                                                                            while (r1.hasNext()) {
                                                                                                0V3[] r1116 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                                arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                                            }
                                                                                            if (!arrayListA02.isEmpty()) {
                                                                                                r0 = statusComposerViewModelA06.A0N;
                                                                                                if (r0 != null) {
                                                                                                    r0.AUe((CancellationException) null);
                                                                                                }
                                                                                                List listA1S17 = QJb.A1S(arrayListA02, 3);
                                                                                                List list110 = statusComposerViewModelA06.A0G;
                                                                                                arrayListA0z = 001.A0z();
                                                                                                while (r2.hasNext()) {
                                                                                                    if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                                        arrayListA0z.add(obj);
                                                                                                    }
                                                                                                }
                                                                                                statusComposerViewModelA06.A0G = QJb.A1D(listA1S17, arrayListA0z);
                                                                                                statusComposerViewModelA06.A0W = false;
                                                                                                statusComposerViewModelA06.A07 = null;
                                                                                                statusComposerViewModelA06.A08 = null;
                                                                                                StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                                StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                                1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S17, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                                            }
                                                                                        }
                                                                                        statusComposerFragmentConfig = this.A0C;
                                                                                        if (statusComposerFragmentConfig == null) {
                                                                                            csz.A0x("config");
                                                                                        } else {
                                                                                            if (statusComposerFragmentConfig.A0C) {
                                                                                                this.A0O = true;
                                                                                            }
                                                                                            parentFragmentManager = getParentFragmentManager();
                                                                                            19I.A0H(this.A0n);
                                                                                            strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                            i = 0;
                                                                                            do {
                                                                                                parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                                i++;
                                                                                            } while (i < 2);
                                                                                            c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                            statusComposerFragmentConfig2 = this.A0C;
                                                                                            if (statusComposerFragmentConfig2 == null) {
                                                                                                csz.A0x("config");
                                                                                            } else {
                                                                                                msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                                String str1112 = statusComposerFragmentConfig2.A05;
                                                                                                strA0f = statusComposerFragmentConfig2.A06;
                                                                                                if (strA0f == null) {
                                                                                                    strA0f = 18l.A0f();
                                                                                                }
                                                                                                c5332MmcA0f.A02 = strA0f;
                                                                                                enumC4240MHpA03 = C5332Mmc.A03(str1112);
                                                                                                if (enumC4240MHpA03 == null) {
                                                                                                    enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                                }
                                                                                                c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                                c5332MmcA0f.A04 = false;
                                                                                                c5332MmcA0f.A05 = false;
                                                                                                c5332MmcA0f.A03 = false;
                                                                                                if (!this.A0K) {
                                                                                                    return;
                                                                                                }
                                                                                                this.A0K = true;
                                                                                                19I.A0H(this.A0d);
                                                                                                if (this.A06 == null) {
                                                                                                    return;
                                                                                                } else {
                                                                                                    18k.A1I();
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else if (bundle != null) {
                                                                            statusComposerFragmentConfig = this.A0C;
                                                                            if (statusComposerFragmentConfig == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                if (statusComposerFragmentConfig.A0C) {
                                                                                    this.A0O = true;
                                                                                }
                                                                                parentFragmentManager = getParentFragmentManager();
                                                                                19I.A0H(this.A0n);
                                                                                strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                i = 0;
                                                                                do {
                                                                                    parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                    i++;
                                                                                } while (i < 2);
                                                                                c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                statusComposerFragmentConfig2 = this.A0C;
                                                                                if (statusComposerFragmentConfig2 == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                    String str1113 = statusComposerFragmentConfig2.A05;
                                                                                    strA0f = statusComposerFragmentConfig2.A06;
                                                                                    if (strA0f == null) {
                                                                                        strA0f = 18l.A0f();
                                                                                    }
                                                                                    c5332MmcA0f.A02 = strA0f;
                                                                                    enumC4240MHpA03 = C5332Mmc.A03(str1113);
                                                                                    if (enumC4240MHpA03 == null) {
                                                                                        enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                    }
                                                                                    c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                    c5332MmcA0f.A04 = false;
                                                                                    c5332MmcA0f.A05 = false;
                                                                                    c5332MmcA0f.A03 = false;
                                                                                    if (!this.A0K) {
                                                                                        return;
                                                                                    }
                                                                                    this.A0K = true;
                                                                                    19I.A0H(this.A0d);
                                                                                    if (this.A06 == null) {
                                                                                        return;
                                                                                    } else {
                                                                                        18k.A1I();
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            statusComposerFragmentConfig3 = this.A0C;
                                                                            if (statusComposerFragmentConfig3 == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                list = statusComposerFragmentConfig3.A08;
                                                                                if (list != null) {
                                                                                    this.A0O = true;
                                                                                    statusComposerViewModelA06 = A06(this);
                                                                                    arrayListA02 = 39B.A02(list);
                                                                                    while (r1.hasNext()) {
                                                                                        0V3[] r1117 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                        arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                                    }
                                                                                    if (!arrayListA02.isEmpty()) {
                                                                                        r0 = statusComposerViewModelA06.A0N;
                                                                                        if (r0 != null) {
                                                                                            r0.AUe((CancellationException) null);
                                                                                        }
                                                                                        List listA1S18 = QJb.A1S(arrayListA02, 3);
                                                                                        List list111 = statusComposerViewModelA06.A0G;
                                                                                        arrayListA0z = 001.A0z();
                                                                                        while (r2.hasNext()) {
                                                                                            if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                                arrayListA0z.add(obj);
                                                                                            }
                                                                                        }
                                                                                        statusComposerViewModelA06.A0G = QJb.A1D(listA1S18, arrayListA0z);
                                                                                        statusComposerViewModelA06.A0W = false;
                                                                                        statusComposerViewModelA06.A07 = null;
                                                                                        statusComposerViewModelA06.A08 = null;
                                                                                        StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                        StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                        1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S18, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                                    }
                                                                                }
                                                                                statusComposerFragmentConfig = this.A0C;
                                                                                if (statusComposerFragmentConfig == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    if (statusComposerFragmentConfig.A0C) {
                                                                                        this.A0O = true;
                                                                                    }
                                                                                    parentFragmentManager = getParentFragmentManager();
                                                                                    19I.A0H(this.A0n);
                                                                                    strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                    i = 0;
                                                                                    do {
                                                                                        parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                        i++;
                                                                                    } while (i < 2);
                                                                                    c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                    statusComposerFragmentConfig2 = this.A0C;
                                                                                    if (statusComposerFragmentConfig2 == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                        String str1114 = statusComposerFragmentConfig2.A05;
                                                                                        strA0f = statusComposerFragmentConfig2.A06;
                                                                                        if (strA0f == null) {
                                                                                            strA0f = 18l.A0f();
                                                                                        }
                                                                                        c5332MmcA0f.A02 = strA0f;
                                                                                        enumC4240MHpA03 = C5332Mmc.A03(str1114);
                                                                                        if (enumC4240MHpA03 == null) {
                                                                                            enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                        }
                                                                                        c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                        c5332MmcA0f.A04 = false;
                                                                                        c5332MmcA0f.A05 = false;
                                                                                        c5332MmcA0f.A03 = false;
                                                                                        if (!this.A0K) {
                                                                                            return;
                                                                                        }
                                                                                        this.A0K = true;
                                                                                        19I.A0H(this.A0d);
                                                                                        if (this.A06 == null) {
                                                                                            return;
                                                                                        } else {
                                                                                            18k.A1I();
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (fbUserSession5 == null) {
                                            csz.A0x("fbUserSession");
                                        } else {
                                            r8 = 1B2.A06();
                                            j3 = 72342522171305318L;
                                            if (18k.A1Y(r8, j3)) {
                                                19I.A0F(statusComposerViewModelA08.A0m);
                                                if (statusComposerViewModelA08.A00 == null) {
                                                    csz.A0x("fbUserSession");
                                                } else {
                                                    if (2OW.A05((0ry) 19I.A0F(statusComposerViewModelA08.A0g))) {
                                                        statusComposerViewModelA08.A08 = StatusElementType.ACTIVITY;
                                                        statusComposerViewModelA08.A07 = statusComposerViewModelA08.A06;
                                                    }
                                                    19I.A0F(statusComposerViewModelA08.A0m);
                                                    if (statusComposerViewModelA08.A00 == null) {
                                                        csz.A0x("fbUserSession");
                                                    } else {
                                                        r2 = (0ry) 19I.A0F(statusComposerViewModelA08.A0g);
                                                        csz.A0q(r2, 1);
                                                        r3 = 0ry.A05;
                                                        r4 = 1B2.A06();
                                                        if (r2 == r3) {
                                                            j = 72342728332030070L;
                                                        } else {
                                                            j = 72342522176417179L;
                                                        }
                                                        if (18k.A1Y(r4, j)) {
                                                            0Bb r1118 = new 0Bb(new 0Jq[]{new C5972MyZ(statusComposerViewModelA08, 1)});
                                                            09n.A00();
                                                            0iV.A03(0ZN.A00(), r1118);
                                                            statusComposerViewModelA08.A09 = r1118;
                                                        }
                                                        r5 = (2OW) 19I.A0F(statusComposerViewModelA08.A0m);
                                                        fbUserSession = statusComposerViewModelA08.A00;
                                                        if (fbUserSession == null) {
                                                            csz.A0x("fbUserSession");
                                                        } else {
                                                            r6 = (0ry) 19I.A0F(statusComposerViewModelA08.A0g);
                                                            csz.A0q(r6, 1);
                                                            if (!r5.A0E(fbUserSession, r6)) {
                                                                19I.A0F(statusComposerViewModelA08.A0m);
                                                                fbUserSession2 = statusComposerViewModelA08.A00;
                                                                if (fbUserSession2 == null) {
                                                                    csz.A0x("fbUserSession");
                                                                } else {
                                                                    if (2OW.A03(fbUserSession2, (0ry) 19I.A0F(statusComposerViewModelA08.A0g))) {
                                                                        Dhg.A1J(statusComposerViewModelA08.A0q, true);
                                                                    } else {
                                                                        190.A03(213722);
                                                                        fbUserSession3 = statusComposerViewModelA08.A00;
                                                                        if (fbUserSession3 == null) {
                                                                            csz.A0x("fbUserSession");
                                                                        } else {
                                                                            NotesNuxStatusManager notesNuxStatusManager9 = new NotesNuxStatusManager();
                                                                            notesNuxStatusManager9.A00 = fbUserSession3;
                                                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            1G9.A07(new NHp(notesNuxStatusManager9, statusComposerViewModelA08, (5Bx) null, 1), ViewModelKt.getViewModelScope(statusComposerViewModelA08));
                                                                        }
                                                                    }
                                                                    StatusComposerViewModel.A06(statusComposerViewModelA08);
                                                                    7Ce r1119 = CoroutineExceptionHandler.Key;
                                                                    L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchProfilePhoto$$inlined$CoroutineExceptionHandler$1(r1119)), LifecycleOwnerKt.getLifecycleScope(this), 77);
                                                                    L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchActionButtonIcons$$inlined$CoroutineExceptionHandler$1(r1119)), LifecycleOwnerKt.getLifecycleScope(this), 76);
                                                                    if (bundle == null) {
                                                                        statusComposerFragmentConfig4 = this.A0C;
                                                                        if (statusComposerFragmentConfig4 == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            note = statusComposerFragmentConfig4.A03;
                                                                            if (note != null) {
                                                                                statusComposerViewModelA07 = A06(this);
                                                                                if (!list2.isEmpty()) {
                                                                                    arrayListA0z2 = 001.A0z();
                                                                                    it = list2.iterator();
                                                                                    while (it.hasNext()) {
                                                                                        7Bt.A1U(arrayListA0z2, it);
                                                                                    }
                                                                                    listA1S = QJb.A1S(arrayListA0z2, 3);
                                                                                    arrayListA0z3 = 001.A0z();
                                                                                    it2 = list2.iterator();
                                                                                    while (it2.hasNext()) {
                                                                                        AbstractC1604L6x.A1X(arrayListA0z3, it2);
                                                                                    }
                                                                                    listA1S2 = QJb.A1S(arrayListA0z3, 3);
                                                                                    if (listA1S2.isEmpty()) {
                                                                                        r1 = statusComposerViewModelA07.A0N;
                                                                                        if (r1 != null) {
                                                                                            r1.AUe((CancellationException) null);
                                                                                        }
                                                                                        statusComposerViewModelA07.A0G = listA1S2;
                                                                                        statusComposerViewModelA07.A0H = listA1S;
                                                                                        statusComposerViewModelA07.A0W = false;
                                                                                        statusComposerViewModelA07.A07 = null;
                                                                                        statusComposerViewModelA07.A08 = null;
                                                                                        StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                                        StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                                    } else {
                                                                                        r1 = statusComposerViewModelA07.A0N;
                                                                                        if (r1 != null) {
                                                                                            r1.AUe((CancellationException) null);
                                                                                        }
                                                                                        statusComposerViewModelA07.A0G = listA1S2;
                                                                                        statusComposerViewModelA07.A0H = listA1S;
                                                                                        statusComposerViewModelA07.A0W = false;
                                                                                        statusComposerViewModelA07.A07 = null;
                                                                                        statusComposerViewModelA07.A08 = null;
                                                                                        StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                                        StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (bundle != null) {
                                                                                statusComposerFragmentConfig = this.A0C;
                                                                                if (statusComposerFragmentConfig == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    if (statusComposerFragmentConfig.A0C) {
                                                                                        this.A0O = true;
                                                                                    }
                                                                                    parentFragmentManager = getParentFragmentManager();
                                                                                    19I.A0H(this.A0n);
                                                                                    strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                    i = 0;
                                                                                    do {
                                                                                        parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                        i++;
                                                                                    } while (i < 2);
                                                                                    c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                    statusComposerFragmentConfig2 = this.A0C;
                                                                                    if (statusComposerFragmentConfig2 == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                        String str1115 = statusComposerFragmentConfig2.A05;
                                                                                        strA0f = statusComposerFragmentConfig2.A06;
                                                                                        if (strA0f == null) {
                                                                                            strA0f = 18l.A0f();
                                                                                        }
                                                                                        c5332MmcA0f.A02 = strA0f;
                                                                                        enumC4240MHpA03 = C5332Mmc.A03(str1115);
                                                                                        if (enumC4240MHpA03 == null) {
                                                                                            enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                        }
                                                                                        c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                        c5332MmcA0f.A04 = false;
                                                                                        c5332MmcA0f.A05 = false;
                                                                                        c5332MmcA0f.A03 = false;
                                                                                        if (!this.A0K) {
                                                                                            return;
                                                                                        }
                                                                                        this.A0K = true;
                                                                                        19I.A0H(this.A0d);
                                                                                        if (this.A06 == null) {
                                                                                            return;
                                                                                        } else {
                                                                                            18k.A1I();
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                statusComposerFragmentConfig3 = this.A0C;
                                                                                if (statusComposerFragmentConfig3 == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    list = statusComposerFragmentConfig3.A08;
                                                                                    if (list != null) {
                                                                                        this.A0O = true;
                                                                                        statusComposerViewModelA06 = A06(this);
                                                                                        arrayListA02 = 39B.A02(list);
                                                                                        while (r1.hasNext()) {
                                                                                            0V3[] r11110 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                            arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                                        }
                                                                                        if (!arrayListA02.isEmpty()) {
                                                                                            r0 = statusComposerViewModelA06.A0N;
                                                                                            if (r0 != null) {
                                                                                                r0.AUe((CancellationException) null);
                                                                                            }
                                                                                            List listA1S19 = QJb.A1S(arrayListA02, 3);
                                                                                            List list112 = statusComposerViewModelA06.A0G;
                                                                                            arrayListA0z = 001.A0z();
                                                                                            while (r2.hasNext()) {
                                                                                                if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                                    arrayListA0z.add(obj);
                                                                                                }
                                                                                            }
                                                                                            statusComposerViewModelA06.A0G = QJb.A1D(listA1S19, arrayListA0z);
                                                                                            statusComposerViewModelA06.A0W = false;
                                                                                            statusComposerViewModelA06.A07 = null;
                                                                                            statusComposerViewModelA06.A08 = null;
                                                                                            StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                            StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                            1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S19, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                                        }
                                                                                    }
                                                                                    statusComposerFragmentConfig = this.A0C;
                                                                                    if (statusComposerFragmentConfig == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        if (statusComposerFragmentConfig.A0C) {
                                                                                            this.A0O = true;
                                                                                        }
                                                                                        parentFragmentManager = getParentFragmentManager();
                                                                                        19I.A0H(this.A0n);
                                                                                        strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                        i = 0;
                                                                                        do {
                                                                                            parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                            i++;
                                                                                        } while (i < 2);
                                                                                        c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                        statusComposerFragmentConfig2 = this.A0C;
                                                                                        if (statusComposerFragmentConfig2 == null) {
                                                                                            csz.A0x("config");
                                                                                        } else {
                                                                                            msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                            String str1116 = statusComposerFragmentConfig2.A05;
                                                                                            strA0f = statusComposerFragmentConfig2.A06;
                                                                                            if (strA0f == null) {
                                                                                                strA0f = 18l.A0f();
                                                                                            }
                                                                                            c5332MmcA0f.A02 = strA0f;
                                                                                            enumC4240MHpA03 = C5332Mmc.A03(str1116);
                                                                                            if (enumC4240MHpA03 == null) {
                                                                                                enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                            }
                                                                                            c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                            c5332MmcA0f.A04 = false;
                                                                                            c5332MmcA0f.A05 = false;
                                                                                            c5332MmcA0f.A03 = false;
                                                                                            if (!this.A0K) {
                                                                                                return;
                                                                                            }
                                                                                            this.A0K = true;
                                                                                            19I.A0H(this.A0d);
                                                                                            if (this.A06 == null) {
                                                                                                return;
                                                                                            } else {
                                                                                                18k.A1I();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (bundle != null) {
                                                                        statusComposerFragmentConfig = this.A0C;
                                                                        if (statusComposerFragmentConfig == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            if (statusComposerFragmentConfig.A0C) {
                                                                                this.A0O = true;
                                                                            }
                                                                            parentFragmentManager = getParentFragmentManager();
                                                                            19I.A0H(this.A0n);
                                                                            strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                            i = 0;
                                                                            do {
                                                                                parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                i++;
                                                                            } while (i < 2);
                                                                            c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                            statusComposerFragmentConfig2 = this.A0C;
                                                                            if (statusComposerFragmentConfig2 == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                String str1117 = statusComposerFragmentConfig2.A05;
                                                                                strA0f = statusComposerFragmentConfig2.A06;
                                                                                if (strA0f == null) {
                                                                                    strA0f = 18l.A0f();
                                                                                }
                                                                                c5332MmcA0f.A02 = strA0f;
                                                                                enumC4240MHpA03 = C5332Mmc.A03(str1117);
                                                                                if (enumC4240MHpA03 == null) {
                                                                                    enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                }
                                                                                c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                c5332MmcA0f.A04 = false;
                                                                                c5332MmcA0f.A05 = false;
                                                                                c5332MmcA0f.A03 = false;
                                                                                if (!this.A0K) {
                                                                                    return;
                                                                                }
                                                                                this.A0K = true;
                                                                                19I.A0H(this.A0d);
                                                                                if (this.A06 == null) {
                                                                                    return;
                                                                                } else {
                                                                                    18k.A1I();
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        statusComposerFragmentConfig3 = this.A0C;
                                                                        if (statusComposerFragmentConfig3 == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            list = statusComposerFragmentConfig3.A08;
                                                                            if (list != null) {
                                                                                this.A0O = true;
                                                                                statusComposerViewModelA06 = A06(this);
                                                                                arrayListA02 = 39B.A02(list);
                                                                                while (r1.hasNext()) {
                                                                                    0V3[] r11111 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                    arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                                }
                                                                                if (!arrayListA02.isEmpty()) {
                                                                                    r0 = statusComposerViewModelA06.A0N;
                                                                                    if (r0 != null) {
                                                                                        r0.AUe((CancellationException) null);
                                                                                    }
                                                                                    List listA1S110 = QJb.A1S(arrayListA02, 3);
                                                                                    List list113 = statusComposerViewModelA06.A0G;
                                                                                    arrayListA0z = 001.A0z();
                                                                                    while (r2.hasNext()) {
                                                                                        if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                            arrayListA0z.add(obj);
                                                                                        }
                                                                                    }
                                                                                    statusComposerViewModelA06.A0G = QJb.A1D(listA1S110, arrayListA0z);
                                                                                    statusComposerViewModelA06.A0W = false;
                                                                                    statusComposerViewModelA06.A07 = null;
                                                                                    statusComposerViewModelA06.A08 = null;
                                                                                    StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                    StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                    1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S110, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                                }
                                                                            }
                                                                            statusComposerFragmentConfig = this.A0C;
                                                                            if (statusComposerFragmentConfig == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                if (statusComposerFragmentConfig.A0C) {
                                                                                    this.A0O = true;
                                                                                }
                                                                                parentFragmentManager = getParentFragmentManager();
                                                                                19I.A0H(this.A0n);
                                                                                strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                i = 0;
                                                                                do {
                                                                                    parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                    i++;
                                                                                } while (i < 2);
                                                                                c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                statusComposerFragmentConfig2 = this.A0C;
                                                                                if (statusComposerFragmentConfig2 == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                    String str1118 = statusComposerFragmentConfig2.A05;
                                                                                    strA0f = statusComposerFragmentConfig2.A06;
                                                                                    if (strA0f == null) {
                                                                                        strA0f = 18l.A0f();
                                                                                    }
                                                                                    c5332MmcA0f.A02 = strA0f;
                                                                                    enumC4240MHpA03 = C5332Mmc.A03(str1118);
                                                                                    if (enumC4240MHpA03 == null) {
                                                                                        enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                    }
                                                                                    c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                    c5332MmcA0f.A04 = false;
                                                                                    c5332MmcA0f.A05 = false;
                                                                                    c5332MmcA0f.A03 = false;
                                                                                    if (!this.A0K) {
                                                                                        return;
                                                                                    }
                                                                                    this.A0K = true;
                                                                                    19I.A0H(this.A0d);
                                                                                    if (this.A06 == null) {
                                                                                        return;
                                                                                    } else {
                                                                                        18k.A1I();
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                19I.A0F(statusComposerViewModelA08.A0m);
                                                                fbUserSession2 = statusComposerViewModelA08.A00;
                                                                if (fbUserSession2 == null) {
                                                                    csz.A0x("fbUserSession");
                                                                } else {
                                                                    if (2OW.A03(fbUserSession2, (0ry) 19I.A0F(statusComposerViewModelA08.A0g))) {
                                                                        Dhg.A1J(statusComposerViewModelA08.A0q, true);
                                                                    } else {
                                                                        190.A03(213722);
                                                                        fbUserSession3 = statusComposerViewModelA08.A00;
                                                                        if (fbUserSession3 == null) {
                                                                            csz.A0x("fbUserSession");
                                                                        } else {
                                                                            NotesNuxStatusManager notesNuxStatusManager10 = new NotesNuxStatusManager();
                                                                            notesNuxStatusManager10.A00 = fbUserSession3;
                                                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            1G9.A07(new NHp(notesNuxStatusManager10, statusComposerViewModelA08, (5Bx) null, 1), ViewModelKt.getViewModelScope(statusComposerViewModelA08));
                                                                        }
                                                                    }
                                                                    StatusComposerViewModel.A06(statusComposerViewModelA08);
                                                                    7Ce r11112 = CoroutineExceptionHandler.Key;
                                                                    L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchProfilePhoto$$inlined$CoroutineExceptionHandler$1(r11112)), LifecycleOwnerKt.getLifecycleScope(this), 77);
                                                                    L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchActionButtonIcons$$inlined$CoroutineExceptionHandler$1(r11112)), LifecycleOwnerKt.getLifecycleScope(this), 76);
                                                                    if (bundle == null) {
                                                                        statusComposerFragmentConfig4 = this.A0C;
                                                                        if (statusComposerFragmentConfig4 == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            note = statusComposerFragmentConfig4.A03;
                                                                            if (note != null) {
                                                                                statusComposerViewModelA07 = A06(this);
                                                                                if (!list2.isEmpty()) {
                                                                                    arrayListA0z2 = 001.A0z();
                                                                                    it = list2.iterator();
                                                                                    while (it.hasNext()) {
                                                                                        7Bt.A1U(arrayListA0z2, it);
                                                                                    }
                                                                                    listA1S = QJb.A1S(arrayListA0z2, 3);
                                                                                    arrayListA0z3 = 001.A0z();
                                                                                    it2 = list2.iterator();
                                                                                    while (it2.hasNext()) {
                                                                                        AbstractC1604L6x.A1X(arrayListA0z3, it2);
                                                                                    }
                                                                                    listA1S2 = QJb.A1S(arrayListA0z3, 3);
                                                                                    if (listA1S2.isEmpty()) {
                                                                                        r1 = statusComposerViewModelA07.A0N;
                                                                                        if (r1 != null) {
                                                                                            r1.AUe((CancellationException) null);
                                                                                        }
                                                                                        statusComposerViewModelA07.A0G = listA1S2;
                                                                                        statusComposerViewModelA07.A0H = listA1S;
                                                                                        statusComposerViewModelA07.A0W = false;
                                                                                        statusComposerViewModelA07.A07 = null;
                                                                                        statusComposerViewModelA07.A08 = null;
                                                                                        StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                                        StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                                    } else {
                                                                                        r1 = statusComposerViewModelA07.A0N;
                                                                                        if (r1 != null) {
                                                                                            r1.AUe((CancellationException) null);
                                                                                        }
                                                                                        statusComposerViewModelA07.A0G = listA1S2;
                                                                                        statusComposerViewModelA07.A0H = listA1S;
                                                                                        statusComposerViewModelA07.A0W = false;
                                                                                        statusComposerViewModelA07.A07 = null;
                                                                                        statusComposerViewModelA07.A08 = null;
                                                                                        StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                                        StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (bundle != null) {
                                                                                statusComposerFragmentConfig = this.A0C;
                                                                                if (statusComposerFragmentConfig == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    if (statusComposerFragmentConfig.A0C) {
                                                                                        this.A0O = true;
                                                                                    }
                                                                                    parentFragmentManager = getParentFragmentManager();
                                                                                    19I.A0H(this.A0n);
                                                                                    strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                    i = 0;
                                                                                    do {
                                                                                        parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                        i++;
                                                                                    } while (i < 2);
                                                                                    c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                    statusComposerFragmentConfig2 = this.A0C;
                                                                                    if (statusComposerFragmentConfig2 == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                        String str1119 = statusComposerFragmentConfig2.A05;
                                                                                        strA0f = statusComposerFragmentConfig2.A06;
                                                                                        if (strA0f == null) {
                                                                                            strA0f = 18l.A0f();
                                                                                        }
                                                                                        c5332MmcA0f.A02 = strA0f;
                                                                                        enumC4240MHpA03 = C5332Mmc.A03(str1119);
                                                                                        if (enumC4240MHpA03 == null) {
                                                                                            enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                        }
                                                                                        c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                        c5332MmcA0f.A04 = false;
                                                                                        c5332MmcA0f.A05 = false;
                                                                                        c5332MmcA0f.A03 = false;
                                                                                        if (!this.A0K) {
                                                                                            return;
                                                                                        }
                                                                                        this.A0K = true;
                                                                                        19I.A0H(this.A0d);
                                                                                        if (this.A06 == null) {
                                                                                            return;
                                                                                        } else {
                                                                                            18k.A1I();
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                statusComposerFragmentConfig3 = this.A0C;
                                                                                if (statusComposerFragmentConfig3 == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    list = statusComposerFragmentConfig3.A08;
                                                                                    if (list != null) {
                                                                                        this.A0O = true;
                                                                                        statusComposerViewModelA06 = A06(this);
                                                                                        arrayListA02 = 39B.A02(list);
                                                                                        while (r1.hasNext()) {
                                                                                            0V3[] r11113 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                            arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                                        }
                                                                                        if (!arrayListA02.isEmpty()) {
                                                                                            r0 = statusComposerViewModelA06.A0N;
                                                                                            if (r0 != null) {
                                                                                                r0.AUe((CancellationException) null);
                                                                                            }
                                                                                            List listA1S111 = QJb.A1S(arrayListA02, 3);
                                                                                            List list114 = statusComposerViewModelA06.A0G;
                                                                                            arrayListA0z = 001.A0z();
                                                                                            while (r2.hasNext()) {
                                                                                                if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                                    arrayListA0z.add(obj);
                                                                                                }
                                                                                            }
                                                                                            statusComposerViewModelA06.A0G = QJb.A1D(listA1S111, arrayListA0z);
                                                                                            statusComposerViewModelA06.A0W = false;
                                                                                            statusComposerViewModelA06.A07 = null;
                                                                                            statusComposerViewModelA06.A08 = null;
                                                                                            StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                            StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                            1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S111, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                                        }
                                                                                    }
                                                                                    statusComposerFragmentConfig = this.A0C;
                                                                                    if (statusComposerFragmentConfig == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        if (statusComposerFragmentConfig.A0C) {
                                                                                            this.A0O = true;
                                                                                        }
                                                                                        parentFragmentManager = getParentFragmentManager();
                                                                                        19I.A0H(this.A0n);
                                                                                        strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                        i = 0;
                                                                                        do {
                                                                                            parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                            i++;
                                                                                        } while (i < 2);
                                                                                        c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                        statusComposerFragmentConfig2 = this.A0C;
                                                                                        if (statusComposerFragmentConfig2 == null) {
                                                                                            csz.A0x("config");
                                                                                        } else {
                                                                                            msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                            String str11110 = statusComposerFragmentConfig2.A05;
                                                                                            strA0f = statusComposerFragmentConfig2.A06;
                                                                                            if (strA0f == null) {
                                                                                                strA0f = 18l.A0f();
                                                                                            }
                                                                                            c5332MmcA0f.A02 = strA0f;
                                                                                            enumC4240MHpA03 = C5332Mmc.A03(str11110);
                                                                                            if (enumC4240MHpA03 == null) {
                                                                                                enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                            }
                                                                                            c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                            c5332MmcA0f.A04 = false;
                                                                                            c5332MmcA0f.A05 = false;
                                                                                            c5332MmcA0f.A03 = false;
                                                                                            if (!this.A0K) {
                                                                                                return;
                                                                                            }
                                                                                            this.A0K = true;
                                                                                            19I.A0H(this.A0d);
                                                                                            if (this.A06 == null) {
                                                                                                return;
                                                                                            } else {
                                                                                                18k.A1I();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (bundle != null) {
                                                                        statusComposerFragmentConfig = this.A0C;
                                                                        if (statusComposerFragmentConfig == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            if (statusComposerFragmentConfig.A0C) {
                                                                                this.A0O = true;
                                                                            }
                                                                            parentFragmentManager = getParentFragmentManager();
                                                                            19I.A0H(this.A0n);
                                                                            strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                            i = 0;
                                                                            do {
                                                                                parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                i++;
                                                                            } while (i < 2);
                                                                            c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                            statusComposerFragmentConfig2 = this.A0C;
                                                                            if (statusComposerFragmentConfig2 == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                String str11111 = statusComposerFragmentConfig2.A05;
                                                                                strA0f = statusComposerFragmentConfig2.A06;
                                                                                if (strA0f == null) {
                                                                                    strA0f = 18l.A0f();
                                                                                }
                                                                                c5332MmcA0f.A02 = strA0f;
                                                                                enumC4240MHpA03 = C5332Mmc.A03(str11111);
                                                                                if (enumC4240MHpA03 == null) {
                                                                                    enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                }
                                                                                c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                c5332MmcA0f.A04 = false;
                                                                                c5332MmcA0f.A05 = false;
                                                                                c5332MmcA0f.A03 = false;
                                                                                if (!this.A0K) {
                                                                                    return;
                                                                                }
                                                                                this.A0K = true;
                                                                                19I.A0H(this.A0d);
                                                                                if (this.A06 == null) {
                                                                                    return;
                                                                                } else {
                                                                                    18k.A1I();
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        statusComposerFragmentConfig3 = this.A0C;
                                                                        if (statusComposerFragmentConfig3 == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            list = statusComposerFragmentConfig3.A08;
                                                                            if (list != null) {
                                                                                this.A0O = true;
                                                                                statusComposerViewModelA06 = A06(this);
                                                                                arrayListA02 = 39B.A02(list);
                                                                                while (r1.hasNext()) {
                                                                                    0V3[] r11114 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                    arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                                }
                                                                                if (!arrayListA02.isEmpty()) {
                                                                                    r0 = statusComposerViewModelA06.A0N;
                                                                                    if (r0 != null) {
                                                                                        r0.AUe((CancellationException) null);
                                                                                    }
                                                                                    List listA1S112 = QJb.A1S(arrayListA02, 3);
                                                                                    List list115 = statusComposerViewModelA06.A0G;
                                                                                    arrayListA0z = 001.A0z();
                                                                                    while (r2.hasNext()) {
                                                                                        if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                            arrayListA0z.add(obj);
                                                                                        }
                                                                                    }
                                                                                    statusComposerViewModelA06.A0G = QJb.A1D(listA1S112, arrayListA0z);
                                                                                    statusComposerViewModelA06.A0W = false;
                                                                                    statusComposerViewModelA06.A07 = null;
                                                                                    statusComposerViewModelA06.A08 = null;
                                                                                    StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                    StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                    1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S112, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                                }
                                                                            }
                                                                            statusComposerFragmentConfig = this.A0C;
                                                                            if (statusComposerFragmentConfig == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                if (statusComposerFragmentConfig.A0C) {
                                                                                    this.A0O = true;
                                                                                }
                                                                                parentFragmentManager = getParentFragmentManager();
                                                                                19I.A0H(this.A0n);
                                                                                strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                i = 0;
                                                                                do {
                                                                                    parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                    i++;
                                                                                } while (i < 2);
                                                                                c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                statusComposerFragmentConfig2 = this.A0C;
                                                                                if (statusComposerFragmentConfig2 == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                    String str11112 = statusComposerFragmentConfig2.A05;
                                                                                    strA0f = statusComposerFragmentConfig2.A06;
                                                                                    if (strA0f == null) {
                                                                                        strA0f = 18l.A0f();
                                                                                    }
                                                                                    c5332MmcA0f.A02 = strA0f;
                                                                                    enumC4240MHpA03 = C5332Mmc.A03(str11112);
                                                                                    if (enumC4240MHpA03 == null) {
                                                                                        enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                    }
                                                                                    c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                    c5332MmcA0f.A04 = false;
                                                                                    c5332MmcA0f.A05 = false;
                                                                                    c5332MmcA0f.A03 = false;
                                                                                    if (!this.A0K) {
                                                                                        return;
                                                                                    }
                                                                                    this.A0K = true;
                                                                                    19I.A0H(this.A0d);
                                                                                    if (this.A06 == null) {
                                                                                        return;
                                                                                    } else {
                                                                                        18k.A1I();
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                statusComposerViewModelA08.A08 = StatusElementType.ACTIVITY;
                                                statusComposerViewModelA08.A07 = statusComposerViewModelA08.A06;
                                                19I.A0F(statusComposerViewModelA08.A0m);
                                                if (statusComposerViewModelA08.A00 == null) {
                                                    csz.A0x("fbUserSession");
                                                } else {
                                                    r2 = (0ry) 19I.A0F(statusComposerViewModelA08.A0g);
                                                    csz.A0q(r2, 1);
                                                    r3 = 0ry.A05;
                                                    r4 = 1B2.A06();
                                                    if (r2 == r3) {
                                                        j = 72342728332030070L;
                                                    } else {
                                                        j = 72342522176417179L;
                                                    }
                                                    if (18k.A1Y(r4, j)) {
                                                        0Bb r11115 = new 0Bb(new 0Jq[]{new C5972MyZ(statusComposerViewModelA08, 1)});
                                                        09n.A00();
                                                        0iV.A03(0ZN.A00(), r11115);
                                                        statusComposerViewModelA08.A09 = r11115;
                                                    }
                                                    r5 = (2OW) 19I.A0F(statusComposerViewModelA08.A0m);
                                                    fbUserSession = statusComposerViewModelA08.A00;
                                                    if (fbUserSession == null) {
                                                        csz.A0x("fbUserSession");
                                                    } else {
                                                        r6 = (0ry) 19I.A0F(statusComposerViewModelA08.A0g);
                                                        csz.A0q(r6, 1);
                                                        if (!r5.A0E(fbUserSession, r6)) {
                                                            19I.A0F(statusComposerViewModelA08.A0m);
                                                            fbUserSession2 = statusComposerViewModelA08.A00;
                                                            if (fbUserSession2 == null) {
                                                                csz.A0x("fbUserSession");
                                                            } else {
                                                                if (2OW.A03(fbUserSession2, (0ry) 19I.A0F(statusComposerViewModelA08.A0g))) {
                                                                    Dhg.A1J(statusComposerViewModelA08.A0q, true);
                                                                } else {
                                                                    190.A03(213722);
                                                                    fbUserSession3 = statusComposerViewModelA08.A00;
                                                                    if (fbUserSession3 == null) {
                                                                        csz.A0x("fbUserSession");
                                                                    } else {
                                                                        NotesNuxStatusManager notesNuxStatusManager11 = new NotesNuxStatusManager();
                                                                        notesNuxStatusManager11.A00 = fbUserSession3;
                                                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        1G9.A07(new NHp(notesNuxStatusManager11, statusComposerViewModelA08, (5Bx) null, 1), ViewModelKt.getViewModelScope(statusComposerViewModelA08));
                                                                    }
                                                                }
                                                                StatusComposerViewModel.A06(statusComposerViewModelA08);
                                                                7Ce r11116 = CoroutineExceptionHandler.Key;
                                                                L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchProfilePhoto$$inlined$CoroutineExceptionHandler$1(r11116)), LifecycleOwnerKt.getLifecycleScope(this), 77);
                                                                L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchActionButtonIcons$$inlined$CoroutineExceptionHandler$1(r11116)), LifecycleOwnerKt.getLifecycleScope(this), 76);
                                                                if (bundle == null) {
                                                                    statusComposerFragmentConfig4 = this.A0C;
                                                                    if (statusComposerFragmentConfig4 == null) {
                                                                        csz.A0x("config");
                                                                    } else {
                                                                        note = statusComposerFragmentConfig4.A03;
                                                                        if (note != null) {
                                                                            statusComposerViewModelA07 = A06(this);
                                                                            if (!list2.isEmpty()) {
                                                                                arrayListA0z2 = 001.A0z();
                                                                                it = list2.iterator();
                                                                                while (it.hasNext()) {
                                                                                    7Bt.A1U(arrayListA0z2, it);
                                                                                }
                                                                                listA1S = QJb.A1S(arrayListA0z2, 3);
                                                                                arrayListA0z3 = 001.A0z();
                                                                                it2 = list2.iterator();
                                                                                while (it2.hasNext()) {
                                                                                    AbstractC1604L6x.A1X(arrayListA0z3, it2);
                                                                                }
                                                                                listA1S2 = QJb.A1S(arrayListA0z3, 3);
                                                                                if (listA1S2.isEmpty()) {
                                                                                    r1 = statusComposerViewModelA07.A0N;
                                                                                    if (r1 != null) {
                                                                                        r1.AUe((CancellationException) null);
                                                                                    }
                                                                                    statusComposerViewModelA07.A0G = listA1S2;
                                                                                    statusComposerViewModelA07.A0H = listA1S;
                                                                                    statusComposerViewModelA07.A0W = false;
                                                                                    statusComposerViewModelA07.A07 = null;
                                                                                    statusComposerViewModelA07.A08 = null;
                                                                                    StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                                    StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                                } else {
                                                                                    r1 = statusComposerViewModelA07.A0N;
                                                                                    if (r1 != null) {
                                                                                        r1.AUe((CancellationException) null);
                                                                                    }
                                                                                    statusComposerViewModelA07.A0G = listA1S2;
                                                                                    statusComposerViewModelA07.A0H = listA1S;
                                                                                    statusComposerViewModelA07.A0W = false;
                                                                                    statusComposerViewModelA07.A07 = null;
                                                                                    statusComposerViewModelA07.A08 = null;
                                                                                    StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                                    StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                                }
                                                                            }
                                                                        }
                                                                        if (bundle != null) {
                                                                            statusComposerFragmentConfig = this.A0C;
                                                                            if (statusComposerFragmentConfig == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                if (statusComposerFragmentConfig.A0C) {
                                                                                    this.A0O = true;
                                                                                }
                                                                                parentFragmentManager = getParentFragmentManager();
                                                                                19I.A0H(this.A0n);
                                                                                strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                i = 0;
                                                                                do {
                                                                                    parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                    i++;
                                                                                } while (i < 2);
                                                                                c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                statusComposerFragmentConfig2 = this.A0C;
                                                                                if (statusComposerFragmentConfig2 == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                    String str11113 = statusComposerFragmentConfig2.A05;
                                                                                    strA0f = statusComposerFragmentConfig2.A06;
                                                                                    if (strA0f == null) {
                                                                                        strA0f = 18l.A0f();
                                                                                    }
                                                                                    c5332MmcA0f.A02 = strA0f;
                                                                                    enumC4240MHpA03 = C5332Mmc.A03(str11113);
                                                                                    if (enumC4240MHpA03 == null) {
                                                                                        enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                    }
                                                                                    c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                    c5332MmcA0f.A04 = false;
                                                                                    c5332MmcA0f.A05 = false;
                                                                                    c5332MmcA0f.A03 = false;
                                                                                    if (!this.A0K) {
                                                                                        return;
                                                                                    }
                                                                                    this.A0K = true;
                                                                                    19I.A0H(this.A0d);
                                                                                    if (this.A06 == null) {
                                                                                        return;
                                                                                    } else {
                                                                                        18k.A1I();
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            statusComposerFragmentConfig3 = this.A0C;
                                                                            if (statusComposerFragmentConfig3 == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                list = statusComposerFragmentConfig3.A08;
                                                                                if (list != null) {
                                                                                    this.A0O = true;
                                                                                    statusComposerViewModelA06 = A06(this);
                                                                                    arrayListA02 = 39B.A02(list);
                                                                                    while (r1.hasNext()) {
                                                                                        0V3[] r11117 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                        arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                                    }
                                                                                    if (!arrayListA02.isEmpty()) {
                                                                                        r0 = statusComposerViewModelA06.A0N;
                                                                                        if (r0 != null) {
                                                                                            r0.AUe((CancellationException) null);
                                                                                        }
                                                                                        List listA1S113 = QJb.A1S(arrayListA02, 3);
                                                                                        List list116 = statusComposerViewModelA06.A0G;
                                                                                        arrayListA0z = 001.A0z();
                                                                                        while (r2.hasNext()) {
                                                                                            if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                                arrayListA0z.add(obj);
                                                                                            }
                                                                                        }
                                                                                        statusComposerViewModelA06.A0G = QJb.A1D(listA1S113, arrayListA0z);
                                                                                        statusComposerViewModelA06.A0W = false;
                                                                                        statusComposerViewModelA06.A07 = null;
                                                                                        statusComposerViewModelA06.A08 = null;
                                                                                        StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                        StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                        1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S113, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                                    }
                                                                                }
                                                                                statusComposerFragmentConfig = this.A0C;
                                                                                if (statusComposerFragmentConfig == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    if (statusComposerFragmentConfig.A0C) {
                                                                                        this.A0O = true;
                                                                                    }
                                                                                    parentFragmentManager = getParentFragmentManager();
                                                                                    19I.A0H(this.A0n);
                                                                                    strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                    i = 0;
                                                                                    do {
                                                                                        parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                        i++;
                                                                                    } while (i < 2);
                                                                                    c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                    statusComposerFragmentConfig2 = this.A0C;
                                                                                    if (statusComposerFragmentConfig2 == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                        String str11114 = statusComposerFragmentConfig2.A05;
                                                                                        strA0f = statusComposerFragmentConfig2.A06;
                                                                                        if (strA0f == null) {
                                                                                            strA0f = 18l.A0f();
                                                                                        }
                                                                                        c5332MmcA0f.A02 = strA0f;
                                                                                        enumC4240MHpA03 = C5332Mmc.A03(str11114);
                                                                                        if (enumC4240MHpA03 == null) {
                                                                                            enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                        }
                                                                                        c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                        c5332MmcA0f.A04 = false;
                                                                                        c5332MmcA0f.A05 = false;
                                                                                        c5332MmcA0f.A03 = false;
                                                                                        if (!this.A0K) {
                                                                                            return;
                                                                                        }
                                                                                        this.A0K = true;
                                                                                        19I.A0H(this.A0d);
                                                                                        if (this.A06 == null) {
                                                                                            return;
                                                                                        } else {
                                                                                            18k.A1I();
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else if (bundle != null) {
                                                                    statusComposerFragmentConfig = this.A0C;
                                                                    if (statusComposerFragmentConfig == null) {
                                                                        csz.A0x("config");
                                                                    } else {
                                                                        if (statusComposerFragmentConfig.A0C) {
                                                                            this.A0O = true;
                                                                        }
                                                                        parentFragmentManager = getParentFragmentManager();
                                                                        19I.A0H(this.A0n);
                                                                        strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                        i = 0;
                                                                        do {
                                                                            parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                            i++;
                                                                        } while (i < 2);
                                                                        c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                        statusComposerFragmentConfig2 = this.A0C;
                                                                        if (statusComposerFragmentConfig2 == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                            String str11115 = statusComposerFragmentConfig2.A05;
                                                                            strA0f = statusComposerFragmentConfig2.A06;
                                                                            if (strA0f == null) {
                                                                                strA0f = 18l.A0f();
                                                                            }
                                                                            c5332MmcA0f.A02 = strA0f;
                                                                            enumC4240MHpA03 = C5332Mmc.A03(str11115);
                                                                            if (enumC4240MHpA03 == null) {
                                                                                enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                            }
                                                                            c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                            c5332MmcA0f.A04 = false;
                                                                            c5332MmcA0f.A05 = false;
                                                                            c5332MmcA0f.A03 = false;
                                                                            if (!this.A0K) {
                                                                                return;
                                                                            }
                                                                            this.A0K = true;
                                                                            19I.A0H(this.A0d);
                                                                            if (this.A06 == null) {
                                                                                return;
                                                                            } else {
                                                                                18k.A1I();
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    statusComposerFragmentConfig3 = this.A0C;
                                                                    if (statusComposerFragmentConfig3 == null) {
                                                                        csz.A0x("config");
                                                                    } else {
                                                                        list = statusComposerFragmentConfig3.A08;
                                                                        if (list != null) {
                                                                            this.A0O = true;
                                                                            statusComposerViewModelA06 = A06(this);
                                                                            arrayListA02 = 39B.A02(list);
                                                                            while (r1.hasNext()) {
                                                                                0V3[] r11118 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                            }
                                                                            if (!arrayListA02.isEmpty()) {
                                                                                r0 = statusComposerViewModelA06.A0N;
                                                                                if (r0 != null) {
                                                                                    r0.AUe((CancellationException) null);
                                                                                }
                                                                                List listA1S114 = QJb.A1S(arrayListA02, 3);
                                                                                List list117 = statusComposerViewModelA06.A0G;
                                                                                arrayListA0z = 001.A0z();
                                                                                while (r2.hasNext()) {
                                                                                    if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                        arrayListA0z.add(obj);
                                                                                    }
                                                                                }
                                                                                statusComposerViewModelA06.A0G = QJb.A1D(listA1S114, arrayListA0z);
                                                                                statusComposerViewModelA06.A0W = false;
                                                                                statusComposerViewModelA06.A07 = null;
                                                                                statusComposerViewModelA06.A08 = null;
                                                                                StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S114, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                            }
                                                                        }
                                                                        statusComposerFragmentConfig = this.A0C;
                                                                        if (statusComposerFragmentConfig == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            if (statusComposerFragmentConfig.A0C) {
                                                                                this.A0O = true;
                                                                            }
                                                                            parentFragmentManager = getParentFragmentManager();
                                                                            19I.A0H(this.A0n);
                                                                            strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                            i = 0;
                                                                            do {
                                                                                parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                i++;
                                                                            } while (i < 2);
                                                                            c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                            statusComposerFragmentConfig2 = this.A0C;
                                                                            if (statusComposerFragmentConfig2 == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                String str11116 = statusComposerFragmentConfig2.A05;
                                                                                strA0f = statusComposerFragmentConfig2.A06;
                                                                                if (strA0f == null) {
                                                                                    strA0f = 18l.A0f();
                                                                                }
                                                                                c5332MmcA0f.A02 = strA0f;
                                                                                enumC4240MHpA03 = C5332Mmc.A03(str11116);
                                                                                if (enumC4240MHpA03 == null) {
                                                                                    enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                }
                                                                                c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                c5332MmcA0f.A04 = false;
                                                                                c5332MmcA0f.A05 = false;
                                                                                c5332MmcA0f.A03 = false;
                                                                                if (!this.A0K) {
                                                                                    return;
                                                                                }
                                                                                this.A0K = true;
                                                                                19I.A0H(this.A0d);
                                                                                if (this.A06 == null) {
                                                                                    return;
                                                                                } else {
                                                                                    18k.A1I();
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            19I.A0F(statusComposerViewModelA08.A0m);
                                                            fbUserSession2 = statusComposerViewModelA08.A00;
                                                            if (fbUserSession2 == null) {
                                                                csz.A0x("fbUserSession");
                                                            } else {
                                                                if (2OW.A03(fbUserSession2, (0ry) 19I.A0F(statusComposerViewModelA08.A0g))) {
                                                                    Dhg.A1J(statusComposerViewModelA08.A0q, true);
                                                                } else {
                                                                    190.A03(213722);
                                                                    fbUserSession3 = statusComposerViewModelA08.A00;
                                                                    if (fbUserSession3 == null) {
                                                                        csz.A0x("fbUserSession");
                                                                    } else {
                                                                        NotesNuxStatusManager notesNuxStatusManager12 = new NotesNuxStatusManager();
                                                                        notesNuxStatusManager12.A00 = fbUserSession3;
                                                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        1G9.A07(new NHp(notesNuxStatusManager12, statusComposerViewModelA08, (5Bx) null, 1), ViewModelKt.getViewModelScope(statusComposerViewModelA08));
                                                                    }
                                                                }
                                                                StatusComposerViewModel.A06(statusComposerViewModelA08);
                                                                7Ce r11119 = CoroutineExceptionHandler.Key;
                                                                L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchProfilePhoto$$inlined$CoroutineExceptionHandler$1(r11119)), LifecycleOwnerKt.getLifecycleScope(this), 77);
                                                                L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchActionButtonIcons$$inlined$CoroutineExceptionHandler$1(r11119)), LifecycleOwnerKt.getLifecycleScope(this), 76);
                                                                if (bundle == null) {
                                                                    statusComposerFragmentConfig4 = this.A0C;
                                                                    if (statusComposerFragmentConfig4 == null) {
                                                                        csz.A0x("config");
                                                                    } else {
                                                                        note = statusComposerFragmentConfig4.A03;
                                                                        if (note != null) {
                                                                            statusComposerViewModelA07 = A06(this);
                                                                            if (!list2.isEmpty()) {
                                                                                arrayListA0z2 = 001.A0z();
                                                                                it = list2.iterator();
                                                                                while (it.hasNext()) {
                                                                                    7Bt.A1U(arrayListA0z2, it);
                                                                                }
                                                                                listA1S = QJb.A1S(arrayListA0z2, 3);
                                                                                arrayListA0z3 = 001.A0z();
                                                                                it2 = list2.iterator();
                                                                                while (it2.hasNext()) {
                                                                                    AbstractC1604L6x.A1X(arrayListA0z3, it2);
                                                                                }
                                                                                listA1S2 = QJb.A1S(arrayListA0z3, 3);
                                                                                if (listA1S2.isEmpty()) {
                                                                                    r1 = statusComposerViewModelA07.A0N;
                                                                                    if (r1 != null) {
                                                                                        r1.AUe((CancellationException) null);
                                                                                    }
                                                                                    statusComposerViewModelA07.A0G = listA1S2;
                                                                                    statusComposerViewModelA07.A0H = listA1S;
                                                                                    statusComposerViewModelA07.A0W = false;
                                                                                    statusComposerViewModelA07.A07 = null;
                                                                                    statusComposerViewModelA07.A08 = null;
                                                                                    StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                                    StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                                } else {
                                                                                    r1 = statusComposerViewModelA07.A0N;
                                                                                    if (r1 != null) {
                                                                                        r1.AUe((CancellationException) null);
                                                                                    }
                                                                                    statusComposerViewModelA07.A0G = listA1S2;
                                                                                    statusComposerViewModelA07.A0H = listA1S;
                                                                                    statusComposerViewModelA07.A0W = false;
                                                                                    statusComposerViewModelA07.A07 = null;
                                                                                    statusComposerViewModelA07.A08 = null;
                                                                                    StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                                                    StatusComposerViewModel.A06(statusComposerViewModelA07);
                                                                                }
                                                                            }
                                                                        }
                                                                        if (bundle != null) {
                                                                            statusComposerFragmentConfig = this.A0C;
                                                                            if (statusComposerFragmentConfig == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                if (statusComposerFragmentConfig.A0C) {
                                                                                    this.A0O = true;
                                                                                }
                                                                                parentFragmentManager = getParentFragmentManager();
                                                                                19I.A0H(this.A0n);
                                                                                strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                i = 0;
                                                                                do {
                                                                                    parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                    i++;
                                                                                } while (i < 2);
                                                                                c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                statusComposerFragmentConfig2 = this.A0C;
                                                                                if (statusComposerFragmentConfig2 == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                    String str11117 = statusComposerFragmentConfig2.A05;
                                                                                    strA0f = statusComposerFragmentConfig2.A06;
                                                                                    if (strA0f == null) {
                                                                                        strA0f = 18l.A0f();
                                                                                    }
                                                                                    c5332MmcA0f.A02 = strA0f;
                                                                                    enumC4240MHpA03 = C5332Mmc.A03(str11117);
                                                                                    if (enumC4240MHpA03 == null) {
                                                                                        enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                    }
                                                                                    c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                    c5332MmcA0f.A04 = false;
                                                                                    c5332MmcA0f.A05 = false;
                                                                                    c5332MmcA0f.A03 = false;
                                                                                    if (!this.A0K) {
                                                                                        return;
                                                                                    }
                                                                                    this.A0K = true;
                                                                                    19I.A0H(this.A0d);
                                                                                    if (this.A06 == null) {
                                                                                        return;
                                                                                    } else {
                                                                                        18k.A1I();
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            statusComposerFragmentConfig3 = this.A0C;
                                                                            if (statusComposerFragmentConfig3 == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                list = statusComposerFragmentConfig3.A08;
                                                                                if (list != null) {
                                                                                    this.A0O = true;
                                                                                    statusComposerViewModelA06 = A06(this);
                                                                                    arrayListA02 = 39B.A02(list);
                                                                                    while (r1.hasNext()) {
                                                                                        0V3[] r111110 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                        arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                                    }
                                                                                    if (!arrayListA02.isEmpty()) {
                                                                                        r0 = statusComposerViewModelA06.A0N;
                                                                                        if (r0 != null) {
                                                                                            r0.AUe((CancellationException) null);
                                                                                        }
                                                                                        List listA1S115 = QJb.A1S(arrayListA02, 3);
                                                                                        List list118 = statusComposerViewModelA06.A0G;
                                                                                        arrayListA0z = 001.A0z();
                                                                                        while (r2.hasNext()) {
                                                                                            if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                                arrayListA0z.add(obj);
                                                                                            }
                                                                                        }
                                                                                        statusComposerViewModelA06.A0G = QJb.A1D(listA1S115, arrayListA0z);
                                                                                        statusComposerViewModelA06.A0W = false;
                                                                                        statusComposerViewModelA06.A07 = null;
                                                                                        statusComposerViewModelA06.A08 = null;
                                                                                        StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                        StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                        1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S115, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                                    }
                                                                                }
                                                                                statusComposerFragmentConfig = this.A0C;
                                                                                if (statusComposerFragmentConfig == null) {
                                                                                    csz.A0x("config");
                                                                                } else {
                                                                                    if (statusComposerFragmentConfig.A0C) {
                                                                                        this.A0O = true;
                                                                                    }
                                                                                    parentFragmentManager = getParentFragmentManager();
                                                                                    19I.A0H(this.A0n);
                                                                                    strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                                    i = 0;
                                                                                    do {
                                                                                        parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                        i++;
                                                                                    } while (i < 2);
                                                                                    c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                                    statusComposerFragmentConfig2 = this.A0C;
                                                                                    if (statusComposerFragmentConfig2 == null) {
                                                                                        csz.A0x("config");
                                                                                    } else {
                                                                                        msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                        String str11118 = statusComposerFragmentConfig2.A05;
                                                                                        strA0f = statusComposerFragmentConfig2.A06;
                                                                                        if (strA0f == null) {
                                                                                            strA0f = 18l.A0f();
                                                                                        }
                                                                                        c5332MmcA0f.A02 = strA0f;
                                                                                        enumC4240MHpA03 = C5332Mmc.A03(str11118);
                                                                                        if (enumC4240MHpA03 == null) {
                                                                                            enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                        }
                                                                                        c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                        c5332MmcA0f.A04 = false;
                                                                                        c5332MmcA0f.A05 = false;
                                                                                        c5332MmcA0f.A03 = false;
                                                                                        if (!this.A0K) {
                                                                                            return;
                                                                                        }
                                                                                        this.A0K = true;
                                                                                        19I.A0H(this.A0d);
                                                                                        if (this.A06 == null) {
                                                                                            return;
                                                                                        } else {
                                                                                            18k.A1I();
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else if (bundle != null) {
                                                                    statusComposerFragmentConfig = this.A0C;
                                                                    if (statusComposerFragmentConfig == null) {
                                                                        csz.A0x("config");
                                                                    } else {
                                                                        if (statusComposerFragmentConfig.A0C) {
                                                                            this.A0O = true;
                                                                        }
                                                                        parentFragmentManager = getParentFragmentManager();
                                                                        19I.A0H(this.A0n);
                                                                        strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                        i = 0;
                                                                        do {
                                                                            parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                            i++;
                                                                        } while (i < 2);
                                                                        c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                        statusComposerFragmentConfig2 = this.A0C;
                                                                        if (statusComposerFragmentConfig2 == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                            String str11119 = statusComposerFragmentConfig2.A05;
                                                                            strA0f = statusComposerFragmentConfig2.A06;
                                                                            if (strA0f == null) {
                                                                                strA0f = 18l.A0f();
                                                                            }
                                                                            c5332MmcA0f.A02 = strA0f;
                                                                            enumC4240MHpA03 = C5332Mmc.A03(str11119);
                                                                            if (enumC4240MHpA03 == null) {
                                                                                enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                            }
                                                                            c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                            c5332MmcA0f.A04 = false;
                                                                            c5332MmcA0f.A05 = false;
                                                                            c5332MmcA0f.A03 = false;
                                                                            if (!this.A0K) {
                                                                                return;
                                                                            }
                                                                            this.A0K = true;
                                                                            19I.A0H(this.A0d);
                                                                            if (this.A06 == null) {
                                                                                return;
                                                                            } else {
                                                                                18k.A1I();
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    statusComposerFragmentConfig3 = this.A0C;
                                                                    if (statusComposerFragmentConfig3 == null) {
                                                                        csz.A0x("config");
                                                                    } else {
                                                                        list = statusComposerFragmentConfig3.A08;
                                                                        if (list != null) {
                                                                            this.A0O = true;
                                                                            statusComposerViewModelA06 = A06(this);
                                                                            arrayListA02 = 39B.A02(list);
                                                                            while (r1.hasNext()) {
                                                                                0V3[] r111111 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                                                arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                                            }
                                                                            if (!arrayListA02.isEmpty()) {
                                                                                r0 = statusComposerViewModelA06.A0N;
                                                                                if (r0 != null) {
                                                                                    r0.AUe((CancellationException) null);
                                                                                }
                                                                                List listA1S116 = QJb.A1S(arrayListA02, 3);
                                                                                List list119 = statusComposerViewModelA06.A0G;
                                                                                arrayListA0z = 001.A0z();
                                                                                while (r2.hasNext()) {
                                                                                    if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                                                        arrayListA0z.add(obj);
                                                                                    }
                                                                                }
                                                                                statusComposerViewModelA06.A0G = QJb.A1D(listA1S116, arrayListA0z);
                                                                                statusComposerViewModelA06.A0W = false;
                                                                                statusComposerViewModelA06.A07 = null;
                                                                                statusComposerViewModelA06.A08 = null;
                                                                                StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                                                StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                                                1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S116, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                                            }
                                                                        }
                                                                        statusComposerFragmentConfig = this.A0C;
                                                                        if (statusComposerFragmentConfig == null) {
                                                                            csz.A0x("config");
                                                                        } else {
                                                                            if (statusComposerFragmentConfig.A0C) {
                                                                                this.A0O = true;
                                                                            }
                                                                            parentFragmentManager = getParentFragmentManager();
                                                                            19I.A0H(this.A0n);
                                                                            strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                                            i = 0;
                                                                            do {
                                                                                parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                                                i++;
                                                                            } while (i < 2);
                                                                            c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                                            statusComposerFragmentConfig2 = this.A0C;
                                                                            if (statusComposerFragmentConfig2 == null) {
                                                                                csz.A0x("config");
                                                                            } else {
                                                                                msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                                                String str111110 = statusComposerFragmentConfig2.A05;
                                                                                strA0f = statusComposerFragmentConfig2.A06;
                                                                                if (strA0f == null) {
                                                                                    strA0f = 18l.A0f();
                                                                                }
                                                                                c5332MmcA0f.A02 = strA0f;
                                                                                enumC4240MHpA03 = C5332Mmc.A03(str111110);
                                                                                if (enumC4240MHpA03 == null) {
                                                                                    enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                                                }
                                                                                c5332MmcA0f.A00 = enumC4240MHpA03;
                                                                                c5332MmcA0f.A04 = false;
                                                                                c5332MmcA0f.A05 = false;
                                                                                c5332MmcA0f.A03 = false;
                                                                                if (!this.A0K) {
                                                                                    return;
                                                                                }
                                                                                this.A0K = true;
                                                                                19I.A0H(this.A0d);
                                                                                if (this.A06 == null) {
                                                                                    return;
                                                                                } else {
                                                                                    18k.A1I();
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            7Ce r111112 = CoroutineExceptionHandler.Key;
                            L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchProfilePhoto$$inlined$CoroutineExceptionHandler$1(r111112)), LifecycleOwnerKt.getLifecycleScope(this), 77);
                            L8I.A0S(this, 1Et.A02(1EX.A00(), new StatusComposerFragment$prefetchActionButtonIcons$$inlined$CoroutineExceptionHandler$1(r111112)), LifecycleOwnerKt.getLifecycleScope(this), 76);
                            if (bundle == null) {
                                statusComposerFragmentConfig4 = this.A0C;
                                if (statusComposerFragmentConfig4 == null) {
                                    csz.A0x("config");
                                } else {
                                    note = statusComposerFragmentConfig4.A03;
                                    if (note != null) {
                                        statusComposerViewModelA07 = A06(this);
                                        if (!list2.isEmpty()) {
                                            arrayListA0z2 = 001.A0z();
                                            it = list2.iterator();
                                            while (it.hasNext()) {
                                                7Bt.A1U(arrayListA0z2, it);
                                            }
                                            listA1S = QJb.A1S(arrayListA0z2, 3);
                                            arrayListA0z3 = 001.A0z();
                                            it2 = list2.iterator();
                                            while (it2.hasNext()) {
                                                AbstractC1604L6x.A1X(arrayListA0z3, it2);
                                            }
                                            listA1S2 = QJb.A1S(arrayListA0z3, 3);
                                            if (listA1S2.isEmpty()) {
                                                r1 = statusComposerViewModelA07.A0N;
                                                if (r1 != null) {
                                                    r1.AUe((CancellationException) null);
                                                }
                                                statusComposerViewModelA07.A0G = listA1S2;
                                                statusComposerViewModelA07.A0H = listA1S;
                                                statusComposerViewModelA07.A0W = false;
                                                statusComposerViewModelA07.A07 = null;
                                                statusComposerViewModelA07.A08 = null;
                                                StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                StatusComposerViewModel.A06(statusComposerViewModelA07);
                                            } else {
                                                r1 = statusComposerViewModelA07.A0N;
                                                if (r1 != null) {
                                                    r1.AUe((CancellationException) null);
                                                }
                                                statusComposerViewModelA07.A0G = listA1S2;
                                                statusComposerViewModelA07.A0H = listA1S;
                                                statusComposerViewModelA07.A0W = false;
                                                statusComposerViewModelA07.A07 = null;
                                                statusComposerViewModelA07.A08 = null;
                                                StatusComposerViewModel.A04(statusComposerViewModelA07);
                                                StatusComposerViewModel.A06(statusComposerViewModelA07);
                                            }
                                        }
                                    }
                                    if (bundle != null) {
                                        statusComposerFragmentConfig = this.A0C;
                                        if (statusComposerFragmentConfig == null) {
                                            csz.A0x("config");
                                        } else {
                                            if (statusComposerFragmentConfig.A0C) {
                                                this.A0O = true;
                                            }
                                            parentFragmentManager = getParentFragmentManager();
                                            19I.A0H(this.A0n);
                                            strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                            i = 0;
                                            do {
                                                parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                i++;
                                            } while (i < 2);
                                            c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                            statusComposerFragmentConfig2 = this.A0C;
                                            if (statusComposerFragmentConfig2 == null) {
                                                csz.A0x("config");
                                            } else {
                                                msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                String str111111 = statusComposerFragmentConfig2.A05;
                                                strA0f = statusComposerFragmentConfig2.A06;
                                                if (strA0f == null) {
                                                    strA0f = 18l.A0f();
                                                }
                                                c5332MmcA0f.A02 = strA0f;
                                                enumC4240MHpA03 = C5332Mmc.A03(str111111);
                                                if (enumC4240MHpA03 == null) {
                                                    enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                }
                                                c5332MmcA0f.A00 = enumC4240MHpA03;
                                                c5332MmcA0f.A04 = false;
                                                c5332MmcA0f.A05 = false;
                                                c5332MmcA0f.A03 = false;
                                                if (!this.A0K) {
                                                    return;
                                                }
                                                this.A0K = true;
                                                19I.A0H(this.A0d);
                                                if (this.A06 == null) {
                                                    return;
                                                } else {
                                                    18k.A1I();
                                                }
                                            }
                                        }
                                    } else {
                                        statusComposerFragmentConfig3 = this.A0C;
                                        if (statusComposerFragmentConfig3 == null) {
                                            csz.A0x("config");
                                        } else {
                                            list = statusComposerFragmentConfig3.A08;
                                            if (list != null) {
                                                this.A0O = true;
                                                statusComposerViewModelA06 = A06(this);
                                                arrayListA02 = 39B.A02(list);
                                                while (r1.hasNext()) {
                                                    0V3[] r111113 = StatusElementModel.StatusPhotoElementModel.A0A;
                                                    arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                                }
                                                if (!arrayListA02.isEmpty()) {
                                                    r0 = statusComposerViewModelA06.A0N;
                                                    if (r0 != null) {
                                                        r0.AUe((CancellationException) null);
                                                    }
                                                    List listA1S117 = QJb.A1S(arrayListA02, 3);
                                                    List list1110 = statusComposerViewModelA06.A0G;
                                                    arrayListA0z = 001.A0z();
                                                    while (r2.hasNext()) {
                                                        if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                            arrayListA0z.add(obj);
                                                        }
                                                    }
                                                    statusComposerViewModelA06.A0G = QJb.A1D(listA1S117, arrayListA0z);
                                                    statusComposerViewModelA06.A0W = false;
                                                    statusComposerViewModelA06.A07 = null;
                                                    statusComposerViewModelA06.A08 = null;
                                                    StatusComposerViewModel.A04(statusComposerViewModelA06);
                                                    StatusComposerViewModel.A06(statusComposerViewModelA06);
                                                    1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S117, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                                }
                                            }
                                            statusComposerFragmentConfig = this.A0C;
                                            if (statusComposerFragmentConfig == null) {
                                                csz.A0x("config");
                                            } else {
                                                if (statusComposerFragmentConfig.A0C) {
                                                    this.A0O = true;
                                                }
                                                parentFragmentManager = getParentFragmentManager();
                                                19I.A0H(this.A0n);
                                                strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                                i = 0;
                                                do {
                                                    parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                                    i++;
                                                } while (i < 2);
                                                c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                                statusComposerFragmentConfig2 = this.A0C;
                                                if (statusComposerFragmentConfig2 == null) {
                                                    csz.A0x("config");
                                                } else {
                                                    msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                                    String str111112 = statusComposerFragmentConfig2.A05;
                                                    strA0f = statusComposerFragmentConfig2.A06;
                                                    if (strA0f == null) {
                                                        strA0f = 18l.A0f();
                                                    }
                                                    c5332MmcA0f.A02 = strA0f;
                                                    enumC4240MHpA03 = C5332Mmc.A03(str111112);
                                                    if (enumC4240MHpA03 == null) {
                                                        enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                                    }
                                                    c5332MmcA0f.A00 = enumC4240MHpA03;
                                                    c5332MmcA0f.A04 = false;
                                                    c5332MmcA0f.A05 = false;
                                                    c5332MmcA0f.A03 = false;
                                                    if (!this.A0K) {
                                                        return;
                                                    }
                                                    this.A0K = true;
                                                    19I.A0H(this.A0d);
                                                    if (this.A06 == null) {
                                                        return;
                                                    } else {
                                                        18k.A1I();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (bundle != null) {
                                statusComposerFragmentConfig = this.A0C;
                                if (statusComposerFragmentConfig == null) {
                                    csz.A0x("config");
                                } else {
                                    if (statusComposerFragmentConfig.A0C) {
                                        this.A0O = true;
                                    }
                                    parentFragmentManager = getParentFragmentManager();
                                    19I.A0H(this.A0n);
                                    strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                    i = 0;
                                    do {
                                        parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                        i++;
                                    } while (i < 2);
                                    c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                    statusComposerFragmentConfig2 = this.A0C;
                                    if (statusComposerFragmentConfig2 == null) {
                                        csz.A0x("config");
                                    } else {
                                        msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                        String str111113 = statusComposerFragmentConfig2.A05;
                                        strA0f = statusComposerFragmentConfig2.A06;
                                        if (strA0f == null) {
                                            strA0f = 18l.A0f();
                                        }
                                        c5332MmcA0f.A02 = strA0f;
                                        enumC4240MHpA03 = C5332Mmc.A03(str111113);
                                        if (enumC4240MHpA03 == null) {
                                            enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                        }
                                        c5332MmcA0f.A00 = enumC4240MHpA03;
                                        c5332MmcA0f.A04 = false;
                                        c5332MmcA0f.A05 = false;
                                        c5332MmcA0f.A03 = false;
                                        if (!this.A0K) {
                                            return;
                                        }
                                        this.A0K = true;
                                        19I.A0H(this.A0d);
                                        if (this.A06 == null) {
                                            return;
                                        } else {
                                            18k.A1I();
                                        }
                                    }
                                }
                            } else {
                                statusComposerFragmentConfig3 = this.A0C;
                                if (statusComposerFragmentConfig3 == null) {
                                    csz.A0x("config");
                                } else {
                                    list = statusComposerFragmentConfig3.A08;
                                    if (list != null) {
                                        this.A0O = true;
                                        statusComposerViewModelA06 = A06(this);
                                        arrayListA02 = 39B.A02(list);
                                        while (r1.hasNext()) {
                                            0V3[] r111114 = StatusElementModel.StatusPhotoElementModel.A0A;
                                            arrayListA02.add(new StatusElementModel.StatusPhotoElementModel((Integer) null, (Integer) null, (Integer) null, str3, str3, (String) null, (String) null, (String) null, (String) null, 18l.A0f()));
                                        }
                                        if (!arrayListA02.isEmpty()) {
                                            r0 = statusComposerViewModelA06.A0N;
                                            if (r0 != null) {
                                                r0.AUe((CancellationException) null);
                                            }
                                            List listA1S118 = QJb.A1S(arrayListA02, 3);
                                            List list1111 = statusComposerViewModelA06.A0G;
                                            arrayListA0z = 001.A0z();
                                            while (r2.hasNext()) {
                                                if (!(obj instanceof StatusElementModel.StatusActivityElementModel)) {
                                                    arrayListA0z.add(obj);
                                                }
                                            }
                                            statusComposerViewModelA06.A0G = QJb.A1D(listA1S118, arrayListA0z);
                                            statusComposerViewModelA06.A0W = false;
                                            statusComposerViewModelA06.A07 = null;
                                            statusComposerViewModelA06.A08 = null;
                                            StatusComposerViewModel.A04(statusComposerViewModelA06);
                                            StatusComposerViewModel.A06(statusComposerViewModelA06);
                                            1G9.A07(new StatusComposerViewModel$addPrefilledPhotos$2(statusComposerViewModelA06, listA1S118, null), ViewModelKt.getViewModelScope(statusComposerViewModelA06));
                                        }
                                    }
                                    statusComposerFragmentConfig = this.A0C;
                                    if (statusComposerFragmentConfig == null) {
                                        csz.A0x("config");
                                    } else {
                                        if (statusComposerFragmentConfig.A0C) {
                                            this.A0O = true;
                                        }
                                        parentFragmentManager = getParentFragmentManager();
                                        19I.A0H(this.A0n);
                                        strArr = new String[]{"NotesPreferenceFragment", "share_with_audience_request_key"};
                                        i = 0;
                                        do {
                                            parentFragmentManager.A1P(new C5478MqX(this, 12), this, strArr[i]);
                                            i++;
                                        } while (i < 2);
                                        c5332MmcA0f = AbstractC1601L6u.A0f(this);
                                        statusComposerFragmentConfig2 = this.A0C;
                                        if (statusComposerFragmentConfig2 == null) {
                                            csz.A0x("config");
                                        } else {
                                            msgrNoteEntryPoint = statusComposerFragmentConfig2.A02;
                                            String str111114 = statusComposerFragmentConfig2.A05;
                                            strA0f = statusComposerFragmentConfig2.A06;
                                            if (strA0f == null) {
                                                strA0f = 18l.A0f();
                                            }
                                            c5332MmcA0f.A02 = strA0f;
                                            enumC4240MHpA03 = C5332Mmc.A03(str111114);
                                            if (enumC4240MHpA03 == null) {
                                                enumC4240MHpA03 = C5332Mmc.A02(msgrNoteEntryPoint);
                                            }
                                            c5332MmcA0f.A00 = enumC4240MHpA03;
                                            c5332MmcA0f.A04 = false;
                                            c5332MmcA0f.A05 = false;
                                            c5332MmcA0f.A03 = false;
                                            if (!this.A0K) {
                                                return;
                                            }
                                            this.A0K = true;
                                            19I.A0H(this.A0d);
                                            if (this.A06 == null) {
                                                return;
                                            } else {
                                                18k.A1I();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                throw 0S4.createAndThrow();
            }
        }
        throw 001.A0P();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:27:0x0043  */
    public final void A1j(boolean z) throws 0S4 {
        boolean z2;
        String str;
        this.A0N = z;
        if (z) {
            if (((Fragment) this).mView != null) {
                StatusComposerViewModel statusComposerViewModelA06 = A06(this);
                if (statusComposerViewModelA06.A0U && statusComposerViewModelA06.A01 == AudienceType.A04 && (str = statusComposerViewModelA06.A0D) != null) {
                    StatusComposerViewModel.A0B(statusComposerViewModelA06, str);
                }
                this.A0D = null;
                C2519LdU c2519LdUA0j = AbstractC1602L6v.A0j(this);
                if (!c2519LdUA0j.A0K) {
                    z2 = c2519LdUA0j.A0D;
                }
                Boolean bool = this.A0D;
                Boolean boolValueOf = Boolean.valueOf(z2);
                if (!boolValueOf.equals(bool)) {
                    this.A0D = boolValueOf;
                    Function1 function1 = this.A0G;
                    if (function1 != null) {
                        function1.invoke(boolValueOf);
                    }
                }
            }
        } else if (this.A08 != null) {
            A09();
        }
        1ON r1 = this.A0S;
        if (r1 != null) {
            r1.EJN(z ? 0Rv.A00 : 0Rv.A01);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public boolean EPP() throws 0S4 {
        boolean z = A06(this).A0Y;
        StatusComposerViewModel statusComposerViewModelA06 = A06(this);
        if (z) {
            statusComposerViewModelA06.A0j(true);
            return true;
        }
        if (QJb.A1f(Arrays.asList(StatusElementType.ACTIVITY, StatusElementType.EMOJI), ((C2518LdT) statusComposerViewModelA06.A0y.getValue()).A03)) {
            A0d(this, false);
            return true;
        }
        A0C();
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:36:0x013d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0144  */
    /* JADX WARN: Code duplicated, block: B:41:0x014d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0177  */
    /* JADX WARN: Code duplicated, block: B:49:0x018f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0194  */
    /* JADX WARN: Code duplicated, block: B:51:0x019b  */
    /* JADX WARN: Code duplicated, block: B:53:0x019f  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:62:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:69:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:72:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:74:0x0203  */
    /* JADX WARN: Code duplicated, block: B:76:0x0209  */
    /* JADX WARN: Code duplicated, block: B:77:0x020e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0220  */
    /* JADX WARN: Code duplicated, block: B:80:0x0224  */
    /* JADX WARN: Code duplicated, block: B:81:0x0229  */
    /* JADX WARN: Code duplicated, block: B:83:0x0239  */
    /* JADX WARN: Code duplicated, block: B:84:0x023e  */
    /* JADX WARN: Code duplicated, block: B:86:0x024d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0252  */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws 0S4 {
        String str;
        FragmentActivity activity;
        FragmentActivity activity2;
        boolean zA1W;
        Context contextRequireContext;
        Context contextA06;
        20b r1;
        StatusComposerFragmentConfig statusComposerFragmentConfig;
        StatusComposerFragmentConfig statusComposerFragmentConfig2;
        LithoView lithoView;
        LithoView lithoView2;
        2Bt r2;
        LithoView lithoView3;
        FrameLayout frameLayout;
        LithoView lithoView4;
        2OW r3;
        Integer num;
        Window window;
        String str2;
        int iA02 = 05s.A02(1893007611);
        this.A0Q = 19I.A01(this.A0c);
        this.A0W = false;
        0MK r5 = this.A0i.A00;
        MZW mzw = (MZW) r5.get();
        if (this.A06 == null) {
            csz.A0x("fbUserSession");
        } else {
            AbstractC1602L6v.A0n(mzw.A00).markerStart(971374593);
            MZW mzw2 = (MZW) r5.get();
            0V3 r4 = this.A0t;
            EnumC4240MHp enumC4240MHp = ((C5332Mmc) r4.getValue()).A00;
            if (enumC4240MHp == null || (str = enumC4240MHp.mValue) == null) {
                str = "";
            }
            csz.A0q(str, 0);
            AbstractC1602L6v.A0n(mzw2.A00).markerAnnotate(971374593, "entry_point", str);
            MZW mzw3 = (MZW) r5.get();
            String str3 = ((C5332Mmc) r4.getValue()).A02;
            if (str3 == null) {
                str3 = "";
            }
            AbstractC1602L6v.A0n(mzw3.A00).markerAnnotate(971374593, "session_id", str3);
            MZW mzw4 = (MZW) r5.get();
            0ry r6 = (0ry) 19I.A0F(this.A0e);
            csz.A0q(r6, 0);
            QuickPerformanceLogger quickPerformanceLoggerA0n = AbstractC1602L6v.A0n(mzw4.A00);
            String strName = r6.name();
            Locale locale = Locale.ROOT;
            quickPerformanceLoggerA0n.markerAnnotate(971374593, "app_family", strName.toLowerCase(locale));
            if (bundle != null) {
                activity = getActivity();
                if (activity != null) {
                    activity.setRequestedOrientation(1);
                }
                activity2 = getActivity();
                if (activity2 != null && (window = activity2.getWindow()) != null) {
                    window.setSoftInputMode(16);
                }
                this.A04 = HqF.A05(this);
                MigColorScheme migColorSchemeA0H = 18m.A0H();
                1cf r7 = new 1cf();
                r7.A01 = false;
                zA1W = Fv9.A1W(r7, migColorSchemeA0H, true);
                contextRequireContext = requireContext();
                if (zA1W) {
                    contextA06 = 1k7.A02(contextRequireContext);
                } else {
                    contextA06 = 1k7.A02.A06(contextRequireContext);
                }
                LithoView lithoView5 = new LithoView(contextA06, (AttributeSet) null);
                this.A08 = lithoView5;
                r1 = ComponentTree.A05(lithoView5.A0B);
                statusComposerFragmentConfig = this.A0C;
                if (statusComposerFragmentConfig == null) {
                    csz.A0x("config");
                } else {
                    if (statusComposerFragmentConfig.A0A) {
                        if (this.A0N) {
                            num = 0Rv.A00;
                        } else {
                            num = 0Rv.A01;
                        }
                        1ON r0 = new 1ON(num);
                        this.A0S = r0;
                        r1.A07 = r0;
                    } else {
                        r1.A07 = new 4o0(this);
                        r1.A02 = this;
                    }
                    statusComposerFragmentConfig2 = this.A0C;
                    if (statusComposerFragmentConfig2 == null) {
                        csz.A0x("config");
                    } else if (statusComposerFragmentConfig2.A0A) {
                        boolean z = 04s.isAnimationDisabled;
                        lithoView = this.A08;
                        if (lithoView == null) {
                            csz.A0x("lithoView");
                        } else {
                            09k r8 = 04s.A00(lithoView.A0B.A03.A01);
                            r8.A03(false);
                            r1.A01(r8.A00);
                            lithoView2 = this.A08;
                            if (lithoView2 == null) {
                                csz.A0x("lithoView");
                            } else {
                                AbstractC1600L6t.A1S(r1, lithoView2);
                                r2 = (2Bt) 195.A02(131097);
                                lithoView3 = this.A08;
                                if (lithoView3 == null) {
                                    csz.A0x("lithoView");
                                } else {
                                    r2.A01(lithoView3, this, "notes_creation");
                                    frameLayout = new FrameLayout(contextA06);
                                    lithoView4 = this.A08;
                                    if (lithoView4 == null) {
                                        AbstractC1601L6u.A1K(frameLayout, lithoView4, -1);
                                        this.A05 = frameLayout;
                                        05s.A08(-1753589765, iA02);
                                        return frameLayout;
                                    }
                                    csz.A0x("lithoView");
                                }
                            }
                        }
                    } else {
                        r3 = (2OW) 19I.A0F(this.A0k);
                        if (this.A06 == null) {
                            csz.A0x("fbUserSession");
                        } else if (r3.A0N((0ry) 19I.A0F(this.A0e))) {
                            19I.A0F(this.A0k);
                            if (this.A06 == null) {
                                csz.A0x("fbUserSession");
                            } else if (2OW.A04((0ry) 19I.A0F(this.A0e))) {
                                boolean z2 = 04s.isAnimationDisabled;
                                lithoView = this.A08;
                                if (lithoView == null) {
                                    csz.A0x("lithoView");
                                } else {
                                    09k r9 = 04s.A00(lithoView.A0B.A03.A01);
                                    r9.A03(false);
                                    r1.A01(r9.A00);
                                    lithoView2 = this.A08;
                                    if (lithoView2 == null) {
                                        csz.A0x("lithoView");
                                    } else {
                                        AbstractC1600L6t.A1S(r1, lithoView2);
                                        r2 = (2Bt) 195.A02(131097);
                                        lithoView3 = this.A08;
                                        if (lithoView3 == null) {
                                            csz.A0x("lithoView");
                                        } else {
                                            r2.A01(lithoView3, this, "notes_creation");
                                            frameLayout = new FrameLayout(contextA06);
                                            lithoView4 = this.A08;
                                            if (lithoView4 == null) {
                                                AbstractC1601L6u.A1K(frameLayout, lithoView4, -1);
                                                this.A05 = frameLayout;
                                                05s.A08(-1753589765, iA02);
                                                return frameLayout;
                                            }
                                            csz.A0x("lithoView");
                                        }
                                    }
                                }
                            } else {
                                lithoView2 = this.A08;
                                if (lithoView2 == null) {
                                    csz.A0x("lithoView");
                                } else {
                                    AbstractC1600L6t.A1S(r1, lithoView2);
                                    r2 = (2Bt) 195.A02(131097);
                                    lithoView3 = this.A08;
                                    if (lithoView3 == null) {
                                        csz.A0x("lithoView");
                                    } else {
                                        r2.A01(lithoView3, this, "notes_creation");
                                        frameLayout = new FrameLayout(contextA06);
                                        lithoView4 = this.A08;
                                        if (lithoView4 == null) {
                                            AbstractC1601L6u.A1K(frameLayout, lithoView4, -1);
                                            this.A05 = frameLayout;
                                            05s.A08(-1753589765, iA02);
                                            return frameLayout;
                                        }
                                        csz.A0x("lithoView");
                                    }
                                }
                            }
                        } else {
                            lithoView2 = this.A08;
                            if (lithoView2 == null) {
                                csz.A0x("lithoView");
                            } else {
                                AbstractC1600L6t.A1S(r1, lithoView2);
                                r2 = (2Bt) 195.A02(131097);
                                lithoView3 = this.A08;
                                if (lithoView3 == null) {
                                    csz.A0x("lithoView");
                                } else {
                                    r2.A01(lithoView3, this, "notes_creation");
                                    frameLayout = new FrameLayout(contextA06);
                                    lithoView4 = this.A08;
                                    if (lithoView4 == null) {
                                        AbstractC1601L6u.A1K(frameLayout, lithoView4, -1);
                                        this.A05 = frameLayout;
                                        05s.A08(-1753589765, iA02);
                                        return frameLayout;
                                    }
                                    csz.A0x("lithoView");
                                }
                            }
                        }
                    }
                }
            } else {
                StatusComposerFragmentConfig statusComposerFragmentConfig3 = this.A0C;
                if (statusComposerFragmentConfig3 == null) {
                    csz.A0x("config");
                } else if (statusComposerFragmentConfig3.A0A) {
                    activity = getActivity();
                    if (activity != null) {
                        activity.setRequestedOrientation(1);
                    }
                    activity2 = getActivity();
                    if (activity2 != null) {
                        window.setSoftInputMode(16);
                    }
                    this.A04 = HqF.A05(this);
                    MigColorScheme migColorSchemeA0H2 = 18m.A0H();
                    1cf r10 = new 1cf();
                    r10.A01 = false;
                    zA1W = Fv9.A1W(r10, migColorSchemeA0H2, true);
                    contextRequireContext = requireContext();
                    if (zA1W) {
                        contextA06 = 1k7.A02(contextRequireContext);
                    } else {
                        contextA06 = 1k7.A02.A06(contextRequireContext);
                    }
                    LithoView lithoView6 = new LithoView(contextA06, (AttributeSet) null);
                    this.A08 = lithoView6;
                    r1 = ComponentTree.A05(lithoView6.A0B);
                    statusComposerFragmentConfig = this.A0C;
                    if (statusComposerFragmentConfig == null) {
                        csz.A0x("config");
                    } else {
                        if (statusComposerFragmentConfig.A0A) {
                            if (this.A0N) {
                                num = 0Rv.A00;
                            } else {
                                num = 0Rv.A01;
                            }
                            1ON r11 = new 1ON(num);
                            this.A0S = r11;
                            r1.A07 = r11;
                        } else {
                            r1.A07 = new 4o0(this);
                            r1.A02 = this;
                        }
                        statusComposerFragmentConfig2 = this.A0C;
                        if (statusComposerFragmentConfig2 == null) {
                            csz.A0x("config");
                        } else if (statusComposerFragmentConfig2.A0A) {
                            r3 = (2OW) 19I.A0F(this.A0k);
                            if (this.A06 == null) {
                                csz.A0x("fbUserSession");
                            } else if (r3.A0N((0ry) 19I.A0F(this.A0e))) {
                                19I.A0F(this.A0k);
                                if (this.A06 == null) {
                                    csz.A0x("fbUserSession");
                                } else if (2OW.A04((0ry) 19I.A0F(this.A0e))) {
                                    boolean z3 = 04s.isAnimationDisabled;
                                    lithoView = this.A08;
                                    if (lithoView == null) {
                                        csz.A0x("lithoView");
                                    } else {
                                        09k r12 = 04s.A00(lithoView.A0B.A03.A01);
                                        r12.A03(false);
                                        r1.A01(r12.A00);
                                        lithoView2 = this.A08;
                                        if (lithoView2 == null) {
                                            csz.A0x("lithoView");
                                        } else {
                                            AbstractC1600L6t.A1S(r1, lithoView2);
                                            r2 = (2Bt) 195.A02(131097);
                                            lithoView3 = this.A08;
                                            if (lithoView3 == null) {
                                                csz.A0x("lithoView");
                                            } else {
                                                r2.A01(lithoView3, this, "notes_creation");
                                                frameLayout = new FrameLayout(contextA06);
                                                lithoView4 = this.A08;
                                                if (lithoView4 == null) {
                                                    AbstractC1601L6u.A1K(frameLayout, lithoView4, -1);
                                                    this.A05 = frameLayout;
                                                    05s.A08(-1753589765, iA02);
                                                    return frameLayout;
                                                }
                                                csz.A0x("lithoView");
                                            }
                                        }
                                    }
                                } else {
                                    lithoView2 = this.A08;
                                    if (lithoView2 == null) {
                                        csz.A0x("lithoView");
                                    } else {
                                        AbstractC1600L6t.A1S(r1, lithoView2);
                                        r2 = (2Bt) 195.A02(131097);
                                        lithoView3 = this.A08;
                                        if (lithoView3 == null) {
                                            csz.A0x("lithoView");
                                        } else {
                                            r2.A01(lithoView3, this, "notes_creation");
                                            frameLayout = new FrameLayout(contextA06);
                                            lithoView4 = this.A08;
                                            if (lithoView4 == null) {
                                                AbstractC1601L6u.A1K(frameLayout, lithoView4, -1);
                                                this.A05 = frameLayout;
                                                05s.A08(-1753589765, iA02);
                                                return frameLayout;
                                            }
                                            csz.A0x("lithoView");
                                        }
                                    }
                                }
                            } else {
                                lithoView2 = this.A08;
                                if (lithoView2 == null) {
                                    csz.A0x("lithoView");
                                } else {
                                    AbstractC1600L6t.A1S(r1, lithoView2);
                                    r2 = (2Bt) 195.A02(131097);
                                    lithoView3 = this.A08;
                                    if (lithoView3 == null) {
                                        csz.A0x("lithoView");
                                    } else {
                                        r2.A01(lithoView3, this, "notes_creation");
                                        frameLayout = new FrameLayout(contextA06);
                                        lithoView4 = this.A08;
                                        if (lithoView4 == null) {
                                            AbstractC1601L6u.A1K(frameLayout, lithoView4, -1);
                                            this.A05 = frameLayout;
                                            05s.A08(-1753589765, iA02);
                                            return frameLayout;
                                        }
                                        csz.A0x("lithoView");
                                    }
                                }
                            }
                        } else {
                            boolean z4 = 04s.isAnimationDisabled;
                            lithoView = this.A08;
                            if (lithoView == null) {
                                csz.A0x("lithoView");
                            } else {
                                09k r13 = 04s.A00(lithoView.A0B.A03.A01);
                                r13.A03(false);
                                r1.A01(r13.A00);
                                lithoView2 = this.A08;
                                if (lithoView2 == null) {
                                    csz.A0x("lithoView");
                                } else {
                                    AbstractC1600L6t.A1S(r1, lithoView2);
                                    r2 = (2Bt) 195.A02(131097);
                                    lithoView3 = this.A08;
                                    if (lithoView3 == null) {
                                        csz.A0x("lithoView");
                                    } else {
                                        r2.A01(lithoView3, this, "notes_creation");
                                        frameLayout = new FrameLayout(contextA06);
                                        lithoView4 = this.A08;
                                        if (lithoView4 == null) {
                                            AbstractC1601L6u.A1K(frameLayout, lithoView4, -1);
                                            this.A05 = frameLayout;
                                            05s.A08(-1753589765, iA02);
                                            return frameLayout;
                                        }
                                        csz.A0x("lithoView");
                                    }
                                }
                            }
                        }
                    }
                } else {
                    C5028Mff c5028Mff = this.A0u;
                    FbUserSession fbUserSession = this.A06;
                    if (fbUserSession == null) {
                        csz.A0x("fbUserSession");
                    } else {
                        EnumC4240MHp enumC4240MHp2 = ((C5332Mmc) r4.getValue()).A00;
                        if (enumC4240MHp2 == null || (str2 = enumC4240MHp2.mValue) == null) {
                            str2 = "";
                        }
                        String str4 = ((C5332Mmc) r4.getValue()).A02;
                        String str5 = str4 != null ? str4 : "";
                        0ry r15 = (0ry) 19I.A0F(this.A0e);
                        csz.A0q(str2, 1);
                        csz.A0g(r15);
                        if (!c5028Mff.A01) {
                            c5028Mff.A01 = true;
                            5IS r14 = (5IS) 19I.A0F(c5028Mff.A02);
                            5de r16 = 5IS.A00(r14, fbUserSession, (String) null, 971383888, ((0J1) r14.A01.DRE()).now(), true, true);
                            r16.EGK("entry_point", str2);
                            r16.EGK("session_id", str5);
                            r16.EGK("app_family", r15.name().toLowerCase(locale));
                            r16.A9v("profile_pic_render");
                            r16.A9v("notes_bubble_render");
                            r16.A9v("element_bar_render");
                            c5028Mff.A00 = r16;
                        }
                        activity = getActivity();
                        if (activity != null) {
                            activity.setRequestedOrientation(1);
                        }
                        activity2 = getActivity();
                        if (activity2 != null) {
                            window.setSoftInputMode(16);
                        }
                        this.A04 = HqF.A05(this);
                        MigColorScheme migColorSchemeA0H3 = 18m.A0H();
                        1cf r17 = new 1cf();
                        r17.A01 = false;
                        zA1W = Fv9.A1W(r17, migColorSchemeA0H3, true);
                        contextRequireContext = requireContext();
                        if (zA1W) {
                            contextA06 = 1k7.A02(contextRequireContext);
                        } else {
                            contextA06 = 1k7.A02.A06(contextRequireContext);
                        }
                        LithoView lithoView7 = new LithoView(contextA06, (AttributeSet) null);
                        this.A08 = lithoView7;
                        r1 = ComponentTree.A05(lithoView7.A0B);
                        statusComposerFragmentConfig = this.A0C;
                        if (statusComposerFragmentConfig == null) {
                            csz.A0x("config");
                        } else {
                            if (statusComposerFragmentConfig.A0A) {
                                if (this.A0N) {
                                    num = 0Rv.A00;
                                } else {
                                    num = 0Rv.A01;
                                }
                                1ON r18 = new 1ON(num);
                                this.A0S = r18;
                                r1.A07 = r18;
                            } else {
                                r1.A07 = new 4o0(this);
                                r1.A02 = this;
                            }
                            statusComposerFragmentConfig2 = this.A0C;
                            if (statusComposerFragmentConfig2 == null) {
                                csz.A0x("config");
                            } else if (statusComposerFragmentConfig2.A0A) {
                                r3 = (2OW) 19I.A0F(this.A0k);
                                if (this.A06 == null) {
                                    csz.A0x("fbUserSession");
                                } else if (r3.A0N((0ry) 19I.A0F(this.A0e))) {
                                    19I.A0F(this.A0k);
                                    if (this.A06 == null) {
                                        csz.A0x("fbUserSession");
                                    } else if (2OW.A04((0ry) 19I.A0F(this.A0e))) {
                                        boolean z5 = 04s.isAnimationDisabled;
                                        lithoView = this.A08;
                                        if (lithoView == null) {
                                            csz.A0x("lithoView");
                                        } else {
                                            09k r19 = 04s.A00(lithoView.A0B.A03.A01);
                                            r19.A03(false);
                                            r1.A01(r19.A00);
                                            lithoView2 = this.A08;
                                            if (lithoView2 == null) {
                                                csz.A0x("lithoView");
                                            } else {
                                                AbstractC1600L6t.A1S(r1, lithoView2);
                                                r2 = (2Bt) 195.A02(131097);
                                                lithoView3 = this.A08;
                                                if (lithoView3 == null) {
                                                    csz.A0x("lithoView");
                                                } else {
                                                    r2.A01(lithoView3, this, "notes_creation");
                                                    frameLayout = new FrameLayout(contextA06);
                                                    lithoView4 = this.A08;
                                                    if (lithoView4 == null) {
                                                        AbstractC1601L6u.A1K(frameLayout, lithoView4, -1);
                                                        this.A05 = frameLayout;
                                                        05s.A08(-1753589765, iA02);
                                                        return frameLayout;
                                                    }
                                                    csz.A0x("lithoView");
                                                }
                                            }
                                        }
                                    } else {
                                        lithoView2 = this.A08;
                                        if (lithoView2 == null) {
                                            csz.A0x("lithoView");
                                        } else {
                                            AbstractC1600L6t.A1S(r1, lithoView2);
                                            r2 = (2Bt) 195.A02(131097);
                                            lithoView3 = this.A08;
                                            if (lithoView3 == null) {
                                                csz.A0x("lithoView");
                                            } else {
                                                r2.A01(lithoView3, this, "notes_creation");
                                                frameLayout = new FrameLayout(contextA06);
                                                lithoView4 = this.A08;
                                                if (lithoView4 == null) {
                                                    AbstractC1601L6u.A1K(frameLayout, lithoView4, -1);
                                                    this.A05 = frameLayout;
                                                    05s.A08(-1753589765, iA02);
                                                    return frameLayout;
                                                }
                                                csz.A0x("lithoView");
                                            }
                                        }
                                    }
                                } else {
                                    lithoView2 = this.A08;
                                    if (lithoView2 == null) {
                                        csz.A0x("lithoView");
                                    } else {
                                        AbstractC1600L6t.A1S(r1, lithoView2);
                                        r2 = (2Bt) 195.A02(131097);
                                        lithoView3 = this.A08;
                                        if (lithoView3 == null) {
                                            csz.A0x("lithoView");
                                        } else {
                                            r2.A01(lithoView3, this, "notes_creation");
                                            frameLayout = new FrameLayout(contextA06);
                                            lithoView4 = this.A08;
                                            if (lithoView4 == null) {
                                                AbstractC1601L6u.A1K(frameLayout, lithoView4, -1);
                                                this.A05 = frameLayout;
                                                05s.A08(-1753589765, iA02);
                                                return frameLayout;
                                            }
                                            csz.A0x("lithoView");
                                        }
                                    }
                                }
                            } else {
                                boolean z6 = 04s.isAnimationDisabled;
                                lithoView = this.A08;
                                if (lithoView == null) {
                                    csz.A0x("lithoView");
                                } else {
                                    09k r110 = 04s.A00(lithoView.A0B.A03.A01);
                                    r110.A03(false);
                                    r1.A01(r110.A00);
                                    lithoView2 = this.A08;
                                    if (lithoView2 == null) {
                                        csz.A0x("lithoView");
                                    } else {
                                        AbstractC1600L6t.A1S(r1, lithoView2);
                                        r2 = (2Bt) 195.A02(131097);
                                        lithoView3 = this.A08;
                                        if (lithoView3 == null) {
                                            csz.A0x("lithoView");
                                        } else {
                                            r2.A01(lithoView3, this, "notes_creation");
                                            frameLayout = new FrameLayout(contextA06);
                                            lithoView4 = this.A08;
                                            if (lithoView4 == null) {
                                                AbstractC1601L6u.A1K(frameLayout, lithoView4, -1);
                                                this.A05 = frameLayout;
                                                05s.A08(-1753589765, iA02);
                                                return frameLayout;
                                            }
                                            csz.A0x("lithoView");
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    public void onDestroy() {
        Window window;
        int iA02 = 05s.A02(1235019750);
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setRequestedOrientation(-1);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (window = activity2.getWindow()) != null) {
            window.clearFlags(16);
        }
        05s.A08(1857430277, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onDestroyView() throws 0S4 {
        ComponentTree componentTree;
        Window window;
        View decorView;
        ViewTreeObserver viewTreeObserver;
        int iA02 = 05s.A02(414036155);
        5Jf r0 = this.A0I;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        this.A0I = null;
        5Jf r1 = this.A0H;
        if (r1 != null) {
            r1.AUe((CancellationException) null);
        }
        this.A0H = null;
        this.A0J = false;
        this.A0L = false;
        C5028Mff c5028Mff = this.A0u;
        9B9 r2 = c5028Mff.A00;
        if (r2 != null) {
            r2.E9E();
        }
        c5028Mff.A00 = null;
        C5484Mqd c5484Mqd = this.A0U;
        if (c5484Mqd != null) {
            c5484Mqd.A00();
        }
        this.A0U = null;
        MYX myx = this.A0o;
        myx.A00++;
        myx.A03 = 0Rv.A00;
        ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener = this.A02;
        if (onWindowFocusChangeListener != null) {
            this.A02 = null;
            A0D(onWindowFocusChangeListener, this);
        }
        if (A0i()) {
            A06(this).A0W();
        }
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        A0N(this);
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.A01;
        if (onGlobalLayoutListener != null) {
            FragmentActivity activity = getActivity();
            if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null && (viewTreeObserver = decorView.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
            this.A01 = null;
        }
        LithoView lithoView = this.A07;
        if (lithoView != null && (componentTree = lithoView.A01) != null) {
            componentTree.A0S();
        }
        this.A07 = null;
        this.A05 = null;
        1ON r3 = this.A0S;
        if (r3 != null) {
            r3.EJN(0Rv.A0C);
        }
        this.A0S = null;
        05s.A08(-1160879340, iA02);
    }

    public void onDetach() {
        int iA02 = 05s.A02(1254514819);
        this.A0G = null;
        super.onDetach();
        05s.A08(64954821, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onPause() throws 0S4 {
        int i;
        FragmentActivity activity;
        Window window;
        View decorView;
        int iA02 = 05s.A02(-651002375);
        super/*androidx.fragment.app.Fragment*/.onPause();
        C5028Mff c5028Mff = this.A0u;
        9B9 r0 = c5028Mff.A00;
        if (r0 != null) {
            r0.E9E();
        }
        c5028Mff.A00 = null;
        if (this.A08 != null && this.A04 != null) {
            A09();
            LithoView lithoView = this.A08;
            if (lithoView == null) {
                Fv3.A18();
            } else {
                IBinder windowToken = lithoView.getWindowToken();
                if (windowToken == null && ((activity = getActivity()) == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null || (windowToken = decorView.getWindowToken()) == null)) {
                    i = 958144704;
                } else {
                    InputMethodManager inputMethodManager = this.A04;
                    if (inputMethodManager == null) {
                        AbstractC1600L6t.A1G();
                    } else {
                        inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
                        i = 240750874;
                    }
                }
            }
            throw 0S4.createAndThrow();
        }
        i = -356469646;
        05s.A08(i, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onResume() throws 0S4 {
        Window window;
        int i;
        C4321MKs c4321MKs;
        C5832MwG c5832MwG;
        int iA02 = 05s.A02(-1226757374);
        super/*androidx.fragment.app.Fragment*/.onResume();
        MYX myx = this.A0o;
        if (myx.A01 == null && myx.A02 == null && (c4321MKs = A06(this).A04) != null && (c5832MwG = c4321MKs.A01) != null) {
            A0K(c5832MwG, true);
        }
        StatusComposerViewModel statusComposerViewModelA06 = A06(this);
        boolean z = statusComposerViewModelA06.A0X;
        statusComposerViewModelA06.A0X = false;
        if (z) {
            AbstractC1603L6w.A19(this);
            A0O(this);
        }
        StatusElementType statusElementType = AbstractC1602L6v.A0i(this).A03;
        StatusElementType statusElementType2 = StatusElementType.EMOJI;
        FragmentActivity activity = getActivity();
        if (statusElementType == statusElementType2) {
            if (activity != null && (window = activity.getWindow()) != null) {
                i = 48;
                window.setSoftInputMode(i);
            }
        } else if (activity != null && (window = activity.getWindow()) != null) {
            i = 16;
            window.setSoftInputMode(i);
        }
        05s.A08(-752391815, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    public void onSaveInstanceState(Bundle bundle) throws 0S4 {
        boolean z;
        csz.A0n(bundle);
        MKH mkh = this.A0B;
        if (mkh == null) {
            csz.A0x("pendingCloseFriendsStatusShareRestoration");
            throw 0S4.createAndThrow();
        }
        C4321MKs c4321MKs = A06(this).A04;
        if (c4321MKs != null) {
            z = c4321MKs.A01 != null;
        }
        bundle.putBoolean("pending_close_friends_status_share", z || (mkh.A01 && (!mkh.A00 || A06(this).A02 == NotesAudienceControlType.CLOSE_FRIENDS)));
        super.onSaveInstanceState(bundle);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:100:0x0247  */
    /* JADX WARN: Code duplicated, block: B:103:0x0253  */
    /* JADX WARN: Code duplicated, block: B:104:0x0258  */
    /* JADX WARN: Code duplicated, block: B:106:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:109:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:129:0x035d  */
    /* JADX WARN: Code duplicated, block: B:136:0x037a A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:56:0x0114  */
    /* JADX WARN: Code duplicated, block: B:57:0x0119  */
    /* JADX WARN: Code duplicated, block: B:59:0x0120  */
    /* JADX WARN: Code duplicated, block: B:60:0x0125  */
    /* JADX WARN: Code duplicated, block: B:62:0x0166  */
    /* JADX WARN: Code duplicated, block: B:64:0x016a  */
    /* JADX WARN: Code duplicated, block: B:65:0x016f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0174  */
    /* JADX WARN: Code duplicated, block: B:70:0x0181  */
    /* JADX WARN: Code duplicated, block: B:75:0x018f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0194  */
    /* JADX WARN: Code duplicated, block: B:77:0x0196  */
    /* JADX WARN: Code duplicated, block: B:79:0x019a  */
    /* JADX WARN: Code duplicated, block: B:80:0x019f  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:97:0x0212  */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x016f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x01f7, please report this as an issue */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        Context context;
        StatusComposerViewModel statusComposerViewModelA06;
        boolean z;
        Long lValueOf;
        NotesSettingsCreationController notesSettingsCreationController;
        Context context2;
        C2422Lbj c2422LbjA04;
        StatusComposerFragmentConfig statusComposerFragmentConfig;
        C2422Lbj c2422Lbj;
        List listA08;
        NotesAudienceControlType notesAudienceControlType;
        C2425Lbm c2425LbmA00;
        NotesAudienceControlType notesAudienceControlType2;
        boolean z2;
        Yoq yoq;
        FbUserSession fbUserSession;
        1Eu r2;
        C2524Lds c2524Lds;
        FragmentActivity activity;
        Window window;
        View decorView;
        boolean z3;
        NotesSettingsCreationController notesSettingsCreationController2;
        StatusComposerFragmentConfig statusComposerFragmentConfig2;
        boolean z4;
        0YG r10;
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        C5332Mmc c5332MmcA0f = AbstractC1601L6u.A0f(this);
        EnumC4243MHs enumC4243MHs = EnumC4243MHs.A05;
        EnumC4240MHp enumC4240MHp = c5332MmcA0f.A00;
        String str = c5332MmcA0f.A02;
        if (str != null) {
            0K2 r1 = C5332Mmc.A01(c5332MmcA0f);
            if (r1.isSampled()) {
                AbstractC1602L6v.A1F(enumC4243MHs, r1, str);
                if (enumC4240MHp != null) {
                    Fv3.A1J(enumC4240MHp, r1);
                }
                r1.EAs();
            }
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (r10 = activity2.DCY()) != null) {
            0MK r0 = this.A0d.A00;
            r0.get();
            r0.get();
            String[] strArr = {"music_picker_result_key", "music_notes_snippet_editor_result_key", "status_media_viewer_result_key"};
            int i = 0;
            do {
                r10.A1P(new C5478MqX(this, 12), this, strArr[i]);
                i++;
            } while (i < 3);
        }
        this.A0R = 2C2.A00(view);
        19I.A0H(this.A0n);
        FbUserSession fbUserSession2 = this.A06;
        if (fbUserSession2 == null) {
            csz.A0x("fbUserSession");
        } else {
            InputMethodManager inputMethodManager = this.A04;
            if (inputMethodManager == null) {
                AbstractC1600L6t.A1G();
            } else {
                5KX r3 = this.A0R;
                if (r3 == null) {
                    csz.A0x("contentViewManager");
                } else {
                    190.A03(213747);
                    this.A0A = new NotesSettingsCreationController(inputMethodManager, this, fbUserSession2, r3);
                    MKH mkh = this.A0B;
                    if (mkh == null) {
                        csz.A0x("pendingCloseFriendsStatusShareRestoration");
                    } else {
                        if (mkh.A01 && !mkh.A00) {
                            mkh.A00 = true;
                            A06(this).A02 = NotesAudienceControlType.CLOSE_FRIENDS;
                            if (A06(this).A0l()) {
                                StatusComposerViewModel statusComposerViewModelA07 = A06(this);
                                statusComposerViewModelA07.A0U = true;
                                statusComposerViewModelA07.A01 = AudienceType.A02;
                                StatusComposerViewModel.A06(statusComposerViewModelA07);
                            }
                        }
                        NotesAudienceControlType notesAudienceControlType3 = A06(this).A02;
                        if (notesAudienceControlType3 == null) {
                            190.A03(213748);
                            if (this.A06 == null) {
                                csz.A0x("fbUserSession");
                            } else {
                                context = this.A00;
                                if (context == null) {
                                    csz.A0x("context");
                                } else {
                                    C6611NOi c6611NOiA03 = C6611NOi.A03(this, 52);
                                    C4689MZw c4689MZw = new C4689MZw();
                                    c4689MZw.A00 = this;
                                    c4689MZw.A03 = c6611NOiA03;
                                    c4689MZw.A01 = new bJi(context, this);
                                    c4689MZw.A02 = new RequestPermissionsConfig(2, 0, (String) null, (String) null, 001.A0z(), true, true);
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    this.A0V = c4689MZw;
                                    statusComposerViewModelA06 = A06(this);
                                    if (bundle != null) {
                                        C4692MZz c4692MZz = statusComposerViewModelA06.A0o;
                                        C2523Ldq c2523Ldq = (C2523Ldq) c4692MZz.A03.getValue();
                                        if (z || c2523Ldq.A09) {
                                            lValueOf = null;
                                        } else {
                                            lValueOf = Long.valueOf(c4692MZz.A01);
                                        }
                                        notesSettingsCreationController = this.A0A;
                                        if (notesSettingsCreationController == null) {
                                            csz.A0x("notesSettingsCreationController");
                                        } else {
                                            context2 = this.A00;
                                            if (context2 == null) {
                                                csz.A0x("context");
                                            } else {
                                                c2422LbjA04 = notesSettingsCreationController.A04(context2, true);
                                                statusComposerFragmentConfig = this.A0C;
                                                if (statusComposerFragmentConfig == null) {
                                                    csz.A0x("config");
                                                } else {
                                                    C2524Lds c2524Lds2 = new C2524Lds(statusComposerFragmentConfig.A00, statusComposerFragmentConfig.A01, c2422LbjA04, null, null, null, null, false, false, false, false, false, false, false, false, false);
                                                    this.A09 = c2524Lds2;
                                                    c2422Lbj = c2524Lds2.A02;
                                                    listA08 = A08(this);
                                                    StatusComposerViewModel statusComposerViewModelA08 = A06(this);
                                                    notesAudienceControlType = c2422Lbj.A01;
                                                    if (notesAudienceControlType != null) {
                                                        notesSettingsCreationController2 = this.A0A;
                                                        if (notesSettingsCreationController2 == null) {
                                                            csz.A0x("notesSettingsCreationController");
                                                        } else {
                                                            c2425LbmA00 = MS9.A00(notesAudienceControlType, notesSettingsCreationController2, c2422Lbj.A02);
                                                        }
                                                    } else {
                                                        c2425LbmA00 = null;
                                                    }
                                                    notesAudienceControlType2 = c2422Lbj.A01;
                                                    if (notesAudienceControlType2 != null) {
                                                        z2 = listA08.contains(notesAudienceControlType2);
                                                    }
                                                    csz.A0q(listA08, 1);
                                                    yoq = statusComposerViewModelA08.A0o.A03;
                                                    if (!((C2523Ldq) yoq.getValue()).A09) {
                                                        C2523Ldq c2523Ldq2 = (C2523Ldq) yoq.getValue();
                                                        List listA1O = QJb.A1O(listA08);
                                                        InterfaceC6667NQm interfaceC6667NQm = c2523Ldq2.A01;
                                                        InterfaceC6671NQq interfaceC6671NQq = c2523Ldq2.A04;
                                                        long j = c2523Ldq2.A00;
                                                        NTO nto = c2523Ldq2.A02;
                                                        boolean z5 = c2523Ldq2.A06;
                                                        boolean z6 = c2523Ldq2.A08;
                                                        4HX.A0z(1, 2, listA1O, interfaceC6667NQm, interfaceC6671NQq);
                                                        Dhg.A1K(yoq, (Object) null, new C2523Ldq(interfaceC6667NQm, nto, c2425LbmA00, interfaceC6671NQq, listA1O, j, z5, z2, true, z6));
                                                    }
                                                    if (this.A0T == null) {
                                                        A0A();
                                                    }
                                                    19I.A0H(this.A0a);
                                                    fbUserSession = this.A06;
                                                    if (fbUserSession == null) {
                                                        csz.A0x("fbUserSession");
                                                    } else {
                                                        C5783MvT.A00(this, fbUserSession).A01(AbstractC1600L6t.A13(this, 24), C6559NMh.A02(this, 82));
                                                        getChildFragmentManager().A1P(new C5478MqX(this, 10), getViewLifecycleOwner(), "status_voice_recorder_result");
                                                        getChildFragmentManager().A1P(new C5478MqX(this, 11), getViewLifecycleOwner(), "status_close_friends_picker_result_request_key");
                                                        LifecycleCoroutineScope lifecycleCoroutineScopeA09 = Fv4.A09(this);
                                                        C6448NHv c6448NHv = new C6448NHv(this, lValueOf, (5Bx) null);
                                                        r2 = 1Eu.A00;
                                                        1G9.A06(r2, c6448NHv, lifecycleCoroutineScopeA09);
                                                        c2524Lds = this.A09;
                                                        if (c2524Lds != null) {
                                                            AbstractC1600L6t.A1E();
                                                        } else {
                                                            A0H(c2524Lds, this);
                                                            A0R(this);
                                                            A0P(this);
                                                            A0Q(this);
                                                            L8I.A0S(this, r2, Fv4.A09(this), 72);
                                                            L8I.A0S(this, r2, Fv9.A0H(this, r2, NIB.A02(this, null, 72), LifecycleOwnerKt.getLifecycleScope(this)), 73);
                                                            1G9.A06(r2, NIB.A02(this, null, 73), Fv4.A09(this));
                                                            L8I.A0S(this, r2, Fv4.A09(this), 75);
                                                            activity = getActivity();
                                                            if (activity != null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
                                                                return;
                                                            }
                                                            19I.A0F(this.A0k);
                                                            if (this.A06 == null) {
                                                                csz.A0x("fbUserSession");
                                                            } else {
                                                                boolean zA1Y = 18k.A1Y(1B2.A06(), 72342522174254467L);
                                                                19I.A0F(this.A0k);
                                                                if (this.A06 != null) {
                                                                    boolean z7 = true;
                                                                    if (2OW.A05((0ry) 19I.A0F(this.A0e))) {
                                                                        19I.A0F(this.A0k);
                                                                        if (this.A06 == null) {
                                                                            csz.A0x("fbUserSession");
                                                                        } else {
                                                                            0ry r4 = (0ry) 19I.A0F(this.A0e);
                                                                            csz.A0q(r4, 1);
                                                                            z3 = 18k.A1Y(1B2.A06(), r4 == 0ry.A05 ? 72342728335962263L : 72342522181463490L);
                                                                        }
                                                                    }
                                                                    if (!zA1Y && !z3) {
                                                                        z7 = false;
                                                                    }
                                                                    this.A01 = new ViewTreeObserverOnGlobalLayoutListenerC5461MqG(decorView, this, z7, zA1Y);
                                                                    decorView.getViewTreeObserver().addOnGlobalLayoutListener(this.A01);
                                                                    return;
                                                                }
                                                                csz.A0x("fbUserSession");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        statusComposerFragmentConfig2 = this.A0C;
                                        if (statusComposerFragmentConfig2 == null) {
                                            csz.A0x("config");
                                        } else {
                                            z = statusComposerFragmentConfig2.A03 == null;
                                            C4692MZz c4692MZz2 = statusComposerViewModelA06.A0o;
                                            C2523Ldq c2523Ldq3 = (C2523Ldq) c4692MZz2.A03.getValue();
                                            if (z) {
                                                lValueOf = null;
                                            } else {
                                                lValueOf = null;
                                            }
                                            notesSettingsCreationController = this.A0A;
                                            if (notesSettingsCreationController == null) {
                                                csz.A0x("notesSettingsCreationController");
                                            } else {
                                                context2 = this.A00;
                                                if (context2 == null) {
                                                    csz.A0x("context");
                                                } else {
                                                    c2422LbjA04 = notesSettingsCreationController.A04(context2, true);
                                                    statusComposerFragmentConfig = this.A0C;
                                                    if (statusComposerFragmentConfig == null) {
                                                        csz.A0x("config");
                                                    } else {
                                                        C2524Lds c2524Lds3 = new C2524Lds(statusComposerFragmentConfig.A00, statusComposerFragmentConfig.A01, c2422LbjA04, null, null, null, null, false, false, false, false, false, false, false, false, false);
                                                        this.A09 = c2524Lds3;
                                                        c2422Lbj = c2524Lds3.A02;
                                                        listA08 = A08(this);
                                                        StatusComposerViewModel statusComposerViewModelA09 = A06(this);
                                                        notesAudienceControlType = c2422Lbj.A01;
                                                        if (notesAudienceControlType != null) {
                                                            notesSettingsCreationController2 = this.A0A;
                                                            if (notesSettingsCreationController2 == null) {
                                                                csz.A0x("notesSettingsCreationController");
                                                            } else {
                                                                c2425LbmA00 = MS9.A00(notesAudienceControlType, notesSettingsCreationController2, c2422Lbj.A02);
                                                            }
                                                        } else {
                                                            c2425LbmA00 = null;
                                                        }
                                                        notesAudienceControlType2 = c2422Lbj.A01;
                                                        if (notesAudienceControlType2 != null) {
                                                            if (listA08.contains(notesAudienceControlType2)) {
                                                            }
                                                        }
                                                        csz.A0q(listA08, 1);
                                                        yoq = statusComposerViewModelA09.A0o.A03;
                                                        if (!((C2523Ldq) yoq.getValue()).A09) {
                                                            C2523Ldq c2523Ldq4 = (C2523Ldq) yoq.getValue();
                                                            List listA1O2 = QJb.A1O(listA08);
                                                            InterfaceC6667NQm interfaceC6667NQm2 = c2523Ldq4.A01;
                                                            InterfaceC6671NQq interfaceC6671NQq2 = c2523Ldq4.A04;
                                                            long j2 = c2523Ldq4.A00;
                                                            NTO nto2 = c2523Ldq4.A02;
                                                            boolean z8 = c2523Ldq4.A06;
                                                            boolean z9 = c2523Ldq4.A08;
                                                            4HX.A0z(1, 2, listA1O2, interfaceC6667NQm2, interfaceC6671NQq2);
                                                            Dhg.A1K(yoq, (Object) null, new C2523Ldq(interfaceC6667NQm2, nto2, c2425LbmA00, interfaceC6671NQq2, listA1O2, j2, z8, z2, true, z9));
                                                        }
                                                        if (this.A0T == null) {
                                                            A0A();
                                                        }
                                                        19I.A0H(this.A0a);
                                                        fbUserSession = this.A06;
                                                        if (fbUserSession == null) {
                                                            csz.A0x("fbUserSession");
                                                        } else {
                                                            C5783MvT.A00(this, fbUserSession).A01(AbstractC1600L6t.A13(this, 24), C6559NMh.A02(this, 82));
                                                            getChildFragmentManager().A1P(new C5478MqX(this, 10), getViewLifecycleOwner(), "status_voice_recorder_result");
                                                            getChildFragmentManager().A1P(new C5478MqX(this, 11), getViewLifecycleOwner(), "status_close_friends_picker_result_request_key");
                                                            LifecycleCoroutineScope lifecycleCoroutineScopeA010 = Fv4.A09(this);
                                                            C6448NHv c6448NHv2 = new C6448NHv(this, lValueOf, (5Bx) null);
                                                            r2 = 1Eu.A00;
                                                            1G9.A06(r2, c6448NHv2, lifecycleCoroutineScopeA010);
                                                            c2524Lds = this.A09;
                                                            if (c2524Lds != null) {
                                                                A0H(c2524Lds, this);
                                                                A0R(this);
                                                                A0P(this);
                                                                A0Q(this);
                                                                L8I.A0S(this, r2, Fv4.A09(this), 72);
                                                                L8I.A0S(this, r2, Fv9.A0H(this, r2, NIB.A02(this, null, 72), LifecycleOwnerKt.getLifecycleScope(this)), 73);
                                                                1G9.A06(r2, NIB.A02(this, null, 73), Fv4.A09(this));
                                                                L8I.A0S(this, r2, Fv4.A09(this), 75);
                                                                activity = getActivity();
                                                                if (activity != null) {
                                                                    return;
                                                                } else {
                                                                    return;
                                                                }
                                                            }
                                                            AbstractC1600L6t.A1E();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            NotesSettingsCreationController notesSettingsCreationController3 = this.A0A;
                            if (notesSettingsCreationController3 == null) {
                                csz.A0x("notesSettingsCreationController");
                            } else {
                                if (!notesSettingsCreationController3.A0A(notesAudienceControlType3)) {
                                    StatusComposerViewModel statusComposerViewModelA010 = A06(this);
                                    if (statusComposerViewModelA010.A02 != null) {
                                        z4 = statusComposerViewModelA010.A01 == AudienceType.A02;
                                    }
                                    statusComposerViewModelA010.A02 = null;
                                    if (z4) {
                                        statusComposerViewModelA010.A0U = false;
                                        statusComposerViewModelA010.A01 = MVF.A00;
                                        StatusComposerViewModel.A06(statusComposerViewModelA010);
                                    }
                                }
                                190.A03(213748);
                                if (this.A06 == null) {
                                    csz.A0x("fbUserSession");
                                } else {
                                    context = this.A00;
                                    if (context == null) {
                                        csz.A0x("context");
                                    } else {
                                        C6611NOi c6611NOiA04 = C6611NOi.A03(this, 52);
                                        C4689MZw c4689MZw2 = new C4689MZw();
                                        c4689MZw2.A00 = this;
                                        c4689MZw2.A03 = c6611NOiA04;
                                        c4689MZw2.A01 = new bJi(context, this);
                                        c4689MZw2.A02 = new RequestPermissionsConfig(2, 0, (String) null, (String) null, 001.A0z(), true, true);
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        this.A0V = c4689MZw2;
                                        statusComposerViewModelA06 = A06(this);
                                        if (bundle != null) {
                                            C4692MZz c4692MZz3 = statusComposerViewModelA06.A0o;
                                            C2523Ldq c2523Ldq5 = (C2523Ldq) c4692MZz3.A03.getValue();
                                            if (z) {
                                                lValueOf = null;
                                            } else {
                                                lValueOf = null;
                                            }
                                            notesSettingsCreationController = this.A0A;
                                            if (notesSettingsCreationController == null) {
                                                csz.A0x("notesSettingsCreationController");
                                            } else {
                                                context2 = this.A00;
                                                if (context2 == null) {
                                                    csz.A0x("context");
                                                } else {
                                                    c2422LbjA04 = notesSettingsCreationController.A04(context2, true);
                                                    statusComposerFragmentConfig = this.A0C;
                                                    if (statusComposerFragmentConfig == null) {
                                                        csz.A0x("config");
                                                    } else {
                                                        C2524Lds c2524Lds4 = new C2524Lds(statusComposerFragmentConfig.A00, statusComposerFragmentConfig.A01, c2422LbjA04, null, null, null, null, false, false, false, false, false, false, false, false, false);
                                                        this.A09 = c2524Lds4;
                                                        c2422Lbj = c2524Lds4.A02;
                                                        listA08 = A08(this);
                                                        StatusComposerViewModel statusComposerViewModelA011 = A06(this);
                                                        notesAudienceControlType = c2422Lbj.A01;
                                                        if (notesAudienceControlType != null) {
                                                            notesSettingsCreationController2 = this.A0A;
                                                            if (notesSettingsCreationController2 == null) {
                                                                csz.A0x("notesSettingsCreationController");
                                                            } else {
                                                                c2425LbmA00 = MS9.A00(notesAudienceControlType, notesSettingsCreationController2, c2422Lbj.A02);
                                                            }
                                                        } else {
                                                            c2425LbmA00 = null;
                                                        }
                                                        notesAudienceControlType2 = c2422Lbj.A01;
                                                        if (notesAudienceControlType2 != null) {
                                                            if (listA08.contains(notesAudienceControlType2)) {
                                                            }
                                                        }
                                                        csz.A0q(listA08, 1);
                                                        yoq = statusComposerViewModelA011.A0o.A03;
                                                        if (!((C2523Ldq) yoq.getValue()).A09) {
                                                            C2523Ldq c2523Ldq6 = (C2523Ldq) yoq.getValue();
                                                            List listA1O3 = QJb.A1O(listA08);
                                                            InterfaceC6667NQm interfaceC6667NQm3 = c2523Ldq6.A01;
                                                            InterfaceC6671NQq interfaceC6671NQq3 = c2523Ldq6.A04;
                                                            long j3 = c2523Ldq6.A00;
                                                            NTO nto3 = c2523Ldq6.A02;
                                                            boolean z10 = c2523Ldq6.A06;
                                                            boolean z11 = c2523Ldq6.A08;
                                                            4HX.A0z(1, 2, listA1O3, interfaceC6667NQm3, interfaceC6671NQq3);
                                                            Dhg.A1K(yoq, (Object) null, new C2523Ldq(interfaceC6667NQm3, nto3, c2425LbmA00, interfaceC6671NQq3, listA1O3, j3, z10, z2, true, z11));
                                                        }
                                                        if (this.A0T == null) {
                                                            A0A();
                                                        }
                                                        19I.A0H(this.A0a);
                                                        fbUserSession = this.A06;
                                                        if (fbUserSession == null) {
                                                            csz.A0x("fbUserSession");
                                                        } else {
                                                            C5783MvT.A00(this, fbUserSession).A01(AbstractC1600L6t.A13(this, 24), C6559NMh.A02(this, 82));
                                                            getChildFragmentManager().A1P(new C5478MqX(this, 10), getViewLifecycleOwner(), "status_voice_recorder_result");
                                                            getChildFragmentManager().A1P(new C5478MqX(this, 11), getViewLifecycleOwner(), "status_close_friends_picker_result_request_key");
                                                            LifecycleCoroutineScope lifecycleCoroutineScopeA011 = Fv4.A09(this);
                                                            C6448NHv c6448NHv3 = new C6448NHv(this, lValueOf, (5Bx) null);
                                                            r2 = 1Eu.A00;
                                                            1G9.A06(r2, c6448NHv3, lifecycleCoroutineScopeA011);
                                                            c2524Lds = this.A09;
                                                            if (c2524Lds != null) {
                                                                A0H(c2524Lds, this);
                                                                A0R(this);
                                                                A0P(this);
                                                                A0Q(this);
                                                                L8I.A0S(this, r2, Fv4.A09(this), 72);
                                                                L8I.A0S(this, r2, Fv9.A0H(this, r2, NIB.A02(this, null, 72), LifecycleOwnerKt.getLifecycleScope(this)), 73);
                                                                1G9.A06(r2, NIB.A02(this, null, 73), Fv4.A09(this));
                                                                L8I.A0S(this, r2, Fv4.A09(this), 75);
                                                                activity = getActivity();
                                                                if (activity != null) {
                                                                    return;
                                                                } else {
                                                                    return;
                                                                }
                                                            }
                                                            AbstractC1600L6t.A1E();
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            statusComposerFragmentConfig2 = this.A0C;
                                            if (statusComposerFragmentConfig2 == null) {
                                                csz.A0x("config");
                                            } else {
                                                if (statusComposerFragmentConfig2.A03 == null) {
                                                }
                                                C4692MZz c4692MZz4 = statusComposerViewModelA06.A0o;
                                                C2523Ldq c2523Ldq7 = (C2523Ldq) c4692MZz4.A03.getValue();
                                                if (z) {
                                                    lValueOf = null;
                                                } else {
                                                    lValueOf = null;
                                                }
                                                notesSettingsCreationController = this.A0A;
                                                if (notesSettingsCreationController == null) {
                                                    csz.A0x("notesSettingsCreationController");
                                                } else {
                                                    context2 = this.A00;
                                                    if (context2 == null) {
                                                        csz.A0x("context");
                                                    } else {
                                                        c2422LbjA04 = notesSettingsCreationController.A04(context2, true);
                                                        statusComposerFragmentConfig = this.A0C;
                                                        if (statusComposerFragmentConfig == null) {
                                                            csz.A0x("config");
                                                        } else {
                                                            C2524Lds c2524Lds5 = new C2524Lds(statusComposerFragmentConfig.A00, statusComposerFragmentConfig.A01, c2422LbjA04, null, null, null, null, false, false, false, false, false, false, false, false, false);
                                                            this.A09 = c2524Lds5;
                                                            c2422Lbj = c2524Lds5.A02;
                                                            listA08 = A08(this);
                                                            StatusComposerViewModel statusComposerViewModelA012 = A06(this);
                                                            notesAudienceControlType = c2422Lbj.A01;
                                                            if (notesAudienceControlType != null) {
                                                                notesSettingsCreationController2 = this.A0A;
                                                                if (notesSettingsCreationController2 == null) {
                                                                    csz.A0x("notesSettingsCreationController");
                                                                } else {
                                                                    c2425LbmA00 = MS9.A00(notesAudienceControlType, notesSettingsCreationController2, c2422Lbj.A02);
                                                                }
                                                            } else {
                                                                c2425LbmA00 = null;
                                                            }
                                                            notesAudienceControlType2 = c2422Lbj.A01;
                                                            if (notesAudienceControlType2 != null) {
                                                                if (listA08.contains(notesAudienceControlType2)) {
                                                                }
                                                            }
                                                            csz.A0q(listA08, 1);
                                                            yoq = statusComposerViewModelA012.A0o.A03;
                                                            if (!((C2523Ldq) yoq.getValue()).A09) {
                                                                C2523Ldq c2523Ldq8 = (C2523Ldq) yoq.getValue();
                                                                List listA1O4 = QJb.A1O(listA08);
                                                                InterfaceC6667NQm interfaceC6667NQm4 = c2523Ldq8.A01;
                                                                InterfaceC6671NQq interfaceC6671NQq4 = c2523Ldq8.A04;
                                                                long j4 = c2523Ldq8.A00;
                                                                NTO nto4 = c2523Ldq8.A02;
                                                                boolean z12 = c2523Ldq8.A06;
                                                                boolean z13 = c2523Ldq8.A08;
                                                                4HX.A0z(1, 2, listA1O4, interfaceC6667NQm4, interfaceC6671NQq4);
                                                                Dhg.A1K(yoq, (Object) null, new C2523Ldq(interfaceC6667NQm4, nto4, c2425LbmA00, interfaceC6671NQq4, listA1O4, j4, z12, z2, true, z13));
                                                            }
                                                            if (this.A0T == null) {
                                                                A0A();
                                                            }
                                                            19I.A0H(this.A0a);
                                                            fbUserSession = this.A06;
                                                            if (fbUserSession == null) {
                                                                csz.A0x("fbUserSession");
                                                            } else {
                                                                C5783MvT.A00(this, fbUserSession).A01(AbstractC1600L6t.A13(this, 24), C6559NMh.A02(this, 82));
                                                                getChildFragmentManager().A1P(new C5478MqX(this, 10), getViewLifecycleOwner(), "status_voice_recorder_result");
                                                                getChildFragmentManager().A1P(new C5478MqX(this, 11), getViewLifecycleOwner(), "status_close_friends_picker_result_request_key");
                                                                LifecycleCoroutineScope lifecycleCoroutineScopeA012 = Fv4.A09(this);
                                                                C6448NHv c6448NHv4 = new C6448NHv(this, lValueOf, (5Bx) null);
                                                                r2 = 1Eu.A00;
                                                                1G9.A06(r2, c6448NHv4, lifecycleCoroutineScopeA012);
                                                                c2524Lds = this.A09;
                                                                if (c2524Lds != null) {
                                                                    A0H(c2524Lds, this);
                                                                    A0R(this);
                                                                    A0P(this);
                                                                    A0Q(this);
                                                                    L8I.A0S(this, r2, Fv4.A09(this), 72);
                                                                    L8I.A0S(this, r2, Fv9.A0H(this, r2, NIB.A02(this, null, 72), LifecycleOwnerKt.getLifecycleScope(this)), 73);
                                                                    1G9.A06(r2, NIB.A02(this, null, 73), Fv4.A09(this));
                                                                    L8I.A0S(this, r2, Fv4.A09(this), 75);
                                                                    activity = getActivity();
                                                                    if (activity != null) {
                                                                        return;
                                                                    } else {
                                                                        return;
                                                                    }
                                                                }
                                                                AbstractC1600L6t.A1E();
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }
}
