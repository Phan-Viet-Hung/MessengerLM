package X;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.settings.audiencepicker.NotesAudiencePickerFragment$openContactPickerFragment$$inlined$CoroutineExceptionHandler$1;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: renamed from: X.LFg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1789LFg extends 38y implements 5o5 {
    public static final int A0K = View.generateViewId();
    public static final String __redex_internal_original_name = "NotesAudiencePickerFragment";
    public Context A00;
    public InputMethodManager A01;
    public FbUserSession A02;
    public LithoView A03;
    public Nsm A04;
    public MigColorScheme A05;
    public 4aA A06;
    public InterfaceC6728NSw A07;
    public LDJ A08;
    public NotesAudienceControlType A09;
    public 8iT A0A;
    public Function0 A0B;
    public 0YG A0E;
    public 5KX A0F;
    public boolean A0G;
    public Function1 A0D = L82.A01(5);
    public Function1 A0C = L82.A01(4);
    public final Q6b A0J = new C5778MvO(this);
    public final View.OnClickListener A0I = new ViewOnClickListenerC5443Mpy(this, 28);
    public final C4623MWx A0H = new C4623MWx(this);

    private final void A01() {
        0YG r2;
        if (this.A0G) {
            return;
        }
        this.A0G = true;
        Function0 function0 = this.A0B;
        this.A0B = null;
        if (function0 != null) {
            function0.invoke();
            return;
        }
        Bundle bundle = ((Fragment) this).mArguments;
        if (bundle == null || !bundle.getBoolean("report_notes_settings_result") || (r2 = this.A0E) == null) {
            return;
        }
        r2.A1T("NotesPreferenceFragment", 001.A06());
    }

    public static final void A02(C1789LFg c1789LFg) {
        InputMethodManager inputMethodManager = c1789LFg.A01;
        if (inputMethodManager == null) {
            AbstractC1600L6t.A1G();
        } else {
            LithoView lithoView = c1789LFg.A03;
            inputMethodManager.hideSoftInputFromWindow(lithoView != null ? lithoView.getWindowToken() : null, 0);
            LDJ ldj = c1789LFg.A08;
            if (ldj == null) {
                AbstractC1600L6t.A1B();
            } else {
                Fv6.A0E(ldj.A04).A00(ldj.A03, ImmutableList.of());
                Fv6.A0E(ldj.A04).A00(ldj.A01, false);
                5KX r0 = c1789LFg.A0F;
                if (r0 != null) {
                    if (r0.E4M()) {
                        5KX r1 = c1789LFg.A0F;
                        if (r1 == null) {
                            csz.A0x("contentViewManager");
                        } else {
                            r1.FUk(__redex_internal_original_name);
                        }
                    }
                    c1789LFg.A01();
                    return;
                }
                csz.A0x("contentViewManager");
            }
        }
        throw 0S4.createAndThrow();
    }

    public static final void A03(C1789LFg c1789LFg, ImmutableList immutableList) {
        LDJ ldj = c1789LFg.A08;
        if (ldj == null) {
            AbstractC1600L6t.A1B();
            throw 0S4.createAndThrow();
        }
        if (immutableList != null) {
            Fv6.A0E(ldj.A04).A00(ldj.A02, immutableList);
        }
        0YG r3 = 18l.A0E(c1789LFg);
        Nsm nsmA02 = Nsm.A02(OtL.A00(OcM.A03, immutableList, true, true, true, true, false));
        c1789LFg.A04 = nsmA02;
        08j r1 = new 08j(r3);
        r1.A0N(nsmA02, A0K);
        r1.A07();
        Nsm nsm = c1789LFg.A04;
        if (nsm != null) {
            Q6b q6b = c1789LFg.A0J;
            csz.A0q(q6b, 0);
            nsm.A0E = q6b;
        }
        Nsm nsm2 = c1789LFg.A04;
        if (nsm2 != null) {
            View.OnClickListener onClickListener = c1789LFg.A0I;
            csz.A0q(onClickListener, 0);
            nsm2.A02 = onClickListener;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void A1e(Bundle bundle) throws 0S4 {
        NotesAudienceControlType notesAudienceControlTypeA03;
        this.A00 = requireContext();
        FbUserSession fbUserSessionA0E = Fv8.A0E(this);
        this.A02 = fbUserSessionA0E;
        Integer numValueOf = null;
        if (fbUserSessionA0E == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        this.A0A = (8iT) 1DJ.A06(fbUserSessionA0E, 131125);
        Bundle bundle2 = ((Fragment) this).mArguments;
        if (bundle2 != null && bundle2.containsKey("selected_option_tag")) {
            numValueOf = Integer.valueOf(bundle2.getInt("selected_option_tag"));
        }
        NotesAudienceControlType[] notesAudienceControlTypeArrValues = NotesAudienceControlType.values();
        int length = notesAudienceControlTypeArrValues.length;
        int i = 0;
        while (true) {
            if (i < length) {
                notesAudienceControlTypeA03 = notesAudienceControlTypeArrValues[i];
                int i2 = notesAudienceControlTypeA03.value;
                if (numValueOf != null && i2 == numValueOf.intValue()) {
                    break;
                } else {
                    i++;
                }
            } else {
                Bundle bundle3 = ((Fragment) this).mArguments;
                if (bundle3 != null && bundle3.getBoolean("report_notes_settings_result")) {
                    notesAudienceControlTypeA03 = NotesAudienceControlType.CUSTOM;
                    break;
                }
                8iT r2 = this.A0A;
                if (r2 != null) {
                    1Dn r0 = 8iT.A02;
                    notesAudienceControlTypeA03 = r2.A03(false, true);
                    break;
                } else {
                    csz.A0x("notesSharedPreferences");
                    throw 0S4.createAndThrow();
                }
            }
        }
        this.A09 = notesAudienceControlTypeA03;
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        this.A06 = (4aA) 1DJ.A06(fbUserSession, 131104);
        FbUserSession fbUserSession2 = this.A02;
        if (fbUserSession2 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        this.A07 = (InterfaceC6728NSw) 1DJ.A06(fbUserSession2, 100038);
        Context context = this.A00;
        if (context == null) {
            AbstractC1600L6t.A1A();
            throw 0S4.createAndThrow();
        }
        this.A01 = AbstractC1603L6w.A0B(context);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    public boolean EPP() {
        int i;
        LDJ ldj;
        Context context;
        MigColorScheme migColorScheme;
        NotesAudienceControlType notesAudienceControlType = this.A09;
        if (notesAudienceControlType == null) {
            csz.A0x("selectedOptionTag");
        } else {
            NotesAudienceControlType notesAudienceControlType2 = NotesAudienceControlType.CUSTOM;
            4aA r1 = this.A06;
            if (notesAudienceControlType == notesAudienceControlType2) {
                if (r1 == null) {
                    csz.A0x("notesCreationLogger");
                } else {
                    i = 8;
                    r1.A07(i);
                    ldj = this.A08;
                    if (ldj == null) {
                        AbstractC1600L6t.A1B();
                    } else {
                        if (csz.A1A(ldj.A00.getValue())) {
                            A02(this);
                            return true;
                        }
                        190.A03(82008);
                        context = this.A00;
                        if (context == null) {
                            AbstractC1600L6t.A1A();
                        } else {
                            migColorScheme = this.A05;
                            if (migColorScheme == null) {
                                HvU hvU = new HvU(context, migColorScheme);
                                hvU.A0L(2132040045);
                                hvU.A03(2132033279);
                                hvU.A0F(new DialogInterfaceOnClickListenerC5390Mna(this, 4), 2132033277);
                                DialogInterfaceOnClickListenerC5390Mna.A00(hvU, this, 5, 2132033278);
                                Fv4.A12(hvU);
                                return true;
                            }
                            csz.A0x("userColorScheme");
                        }
                    }
                }
            } else if (r1 == null) {
                csz.A0x("notesCreationLogger");
            } else {
                i = 16;
                r1.A07(i);
                ldj = this.A08;
                if (ldj == null) {
                    AbstractC1600L6t.A1B();
                } else {
                    if (csz.A1A(ldj.A00.getValue())) {
                        A02(this);
                        return true;
                    }
                    190.A03(82008);
                    context = this.A00;
                    if (context == null) {
                        AbstractC1600L6t.A1A();
                    } else {
                        migColorScheme = this.A05;
                        if (migColorScheme == null) {
                            HvU hvU2 = new HvU(context, migColorScheme);
                            hvU2.A0L(2132040045);
                            hvU2.A03(2132033279);
                            hvU2.A0F(new DialogInterfaceOnClickListenerC5390Mna(this, 4), 2132033277);
                            DialogInterfaceOnClickListenerC5390Mna.A00(hvU2, this, 5, 2132033278);
                            Fv4.A12(hvU2);
                            return true;
                        }
                        csz.A0x("userColorScheme");
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws 0S4 {
        int iA02 = 05s.A02(1853831451);
        Context context = this.A00;
        if (context == null) {
            csz.A0x("context");
            throw 0S4.createAndThrow();
        }
        LithoView lithoView = new LithoView(new 1PS(context, (1uG) null, (1Pk) null), (AttributeSet) null);
        AbstractC1601L6u.A1I(lithoView, -1, -2);
        this.A03 = lithoView;
        Context context2 = this.A00;
        if (context2 == null) {
            csz.A0x("context");
            throw 0S4.createAndThrow();
        }
        FrameLayout frameLayout = new FrameLayout(context2);
        frameLayout.setId(A0K);
        AbstractC1601L6u.A1H(frameLayout, -1);
        Context context3 = this.A00;
        if (context3 == null) {
            csz.A0x("context");
            throw 0S4.createAndThrow();
        }
        LinearLayout linearLayout = new LinearLayout(context3);
        linearLayout.setOrientation(1);
        linearLayout.addView(this.A03);
        linearLayout.addView(frameLayout);
        this.A08 = (LDJ) new ViewModelProvider(this, new C5516Mr9()).get(18k.A1D(LDJ.class));
        L8I.A0S(this, new NotesAudiencePickerFragment$openContactPickerFragment$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, this), LifecycleOwnerKt.getLifecycleScope(this), 63);
        05s.A08(-1594701930, iA02);
        return linearLayout;
    }

    public void onDestroy() {
        FragmentActivity activity;
        int iA02 = 05s.A02(1248643555);
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        if (((Fragment) this).mRemoving || ((activity = getActivity()) != null && activity.isFinishing())) {
            A01();
        }
        this.A0E = null;
        05s.A08(-907101358, iA02);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0016  */
    public void onDestroyView() {
        boolean z;
        FragmentActivity activity;
        int iA02 = 05s.A02(130930585);
        Bundle bundle = ((Fragment) this).mArguments;
        if (bundle != null) {
            z = bundle.getBoolean("report_notes_settings_result");
        }
        if (z && !((Fragment) this).mRemoving && ((activity = getActivity()) == null || !activity.isFinishing())) {
            this.A0D = L82.A01(2);
            this.A0C = L82.A01(3);
            this.A0B = null;
        }
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        this.A03 = null;
        05s.A08(-304571373, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        this.A0F = 2C2.A00(view);
        this.A0E = getParentFragmentManager();
        this.A05 = 18m.A0H();
        LDJ ldj = this.A08;
        if (ldj == null) {
            AbstractC1600L6t.A1B();
            throw 0S4.createAndThrow();
        }
        ldj.A00.observe(getViewLifecycleOwner(), new C5489Mqi(this, 2));
    }
}
