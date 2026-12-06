package X;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.meta.metaai.voicecard.core.impl.fragment.VoiceCardFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LCe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1735LCe extends Fragment {
    public static final String __redex_internal_original_name = "FoaContainerFragment";
    public NR7 A00;
    public NR8 A01;
    public InterfaceC6707NSb A02;
    public Boolean A03;
    public String A04;
    public Function0 A05;
    public boolean A06;
    public final 0V3 A07;
    public final 0V3 A08;
    public final 0V3 A09;

    public AbstractC1735LCe() {
        L7G l7gA03 = L7G.A03(this, 155);
        Integer num = 0Rv.A0C;
        this.A09 = L7G.A02(num, l7gA03, 130);
        this.A08 = L7G.A02(num, L7G.A03(this, 154), 130);
        this.A07 = L7G.A02(num, L7G.A03(this, 152), 130);
    }

    public static final Bundle A0A(NR7 nr7, NR8 nr8, InterfaceC6707NSb interfaceC6707NSb) {
        csz.A0n(interfaceC6707NSb);
        csz.A0o(nr7);
        Bundle bundleA06 = 001.A06();
        if (nr7 instanceof Parcelable) {
            bundleA06.putParcelable("fragment_props", (Parcelable) nr7);
        } else {
            T0J.A00(bundleA06, nr7, "fragment_props");
        }
        if (nr8 != null) {
            T0J.A00(bundleA06, nr8, "bottomsheet_container");
        }
        T0J.A00(bundleA06, interfaceC6707NSb, "session");
        return bundleA06;
    }

    public static final NR7 A0B(Bundle bundle) {
        NR7 nr7;
        NR7 nr8 = null;
        Parcelable parcelable = bundle != null ? bundle.getParcelable("fragment_props") : null;
        if ((parcelable instanceof NR7) && (nr7 = (NR7) parcelable) != null) {
            return nr7;
        }
        if (bundle != null) {
            int i = bundle.getInt("fragment_props", -1);
            Object objA01 = T3R.A01(i);
            nr8 = objA01 instanceof NR7 ? (NR7) objA01 : null;
            T3R.A04(Integer.valueOf(i));
        }
        return nr8;
    }

    public static C6055N0d A0C(AbstractC1735LCe abstractC1735LCe) {
        NR8 nr8A0E = abstractC1735LCe.A0E();
        csz.A0t(nr8A0E, "null cannot be cast to non-null type com.meta.metaai.shared.container.MetaAiContainer");
        return (C6055N0d) nr8A0E;
    }

    public NR7 A0D() {
        0V3 r4 = this.A08;
        if (r4.getValue() == null) {
            boolean z = this.A06;
            Boolean bool = this.A03;
            int i = requireArguments().getInt("fragment_props", -1);
            Object objA01 = T3R.A01(i);
            if (!(objA01 instanceof NR7)) {
                objA01 = null;
            }
            int i2 = requireArguments().getInt("bottomsheet_container", -1);
            Object objA02 = T3R.A02(NR8.class, Integer.valueOf(i2));
            int i3 = requireArguments().getInt("session", -1);
            Object objA03 = T3R.A02(InterfaceC6707NSb.class, Integer.valueOf(i3));
            boolean zA1T = 001.A1T(objA01);
            boolean zA1T2 = 001.A1T(objA02);
            boolean z2 = objA03 != null;
            StringBuilder sbA0s = 001.A0s(i, "BloksDataStorage info:\n\tProps key: ");
            sbA0s.append(" (exists: ");
            sbA0s.append(zA1T);
            sbA0s.append(")\n\tContainer key: ");
            sbA0s.append(i2);
            sbA0s.append(" (exists: ");
            sbA0s.append(zA1T2);
            sbA0s.append(")\n\tSession key: ");
            sbA0s.append(i3);
            sbA0s.append(" (exists: ");
            sbA0s.append(z2);
            String strA0j = 001.A0j(")\n", sbA0s);
            StringBuilder sbA0u = 18l.A0u("Props: null. Is fragment state restored: ", z);
            sbA0u.append(". Is BloksDataStorage cleared: ");
            sbA0u.append(bool);
            0sS.A0E(__redex_internal_original_name, 18n.A0W(".\n ", strA0j, sbA0u));
        }
        NR7 nr7 = (NR7) r4.getValue();
        if (nr7 != null) {
            return nr7;
        }
        throw 001.A0P();
    }

    public final NR8 A0E() {
        NR8 nr8 = this.A01;
        if (nr8 != null) {
            return nr8;
        }
        NR8 nr9 = (NR8) T3R.A03(NR8.class, Integer.valueOf(requireArguments().getInt("bottomsheet_container", -1)));
        this.A01 = nr9;
        return nr9;
    }

    public InterfaceC6707NSb A0F() {
        InterfaceC6707NSb interfaceC6707NSbA0n = AbstractC1601L6u.A0n(this);
        if (interfaceC6707NSbA0n != null) {
            return interfaceC6707NSbA0n;
        }
        throw 001.A0P();
    }

    public String A0G() {
        if (this instanceof C3899M3p) {
            return "LoginScreen";
        }
        if (this instanceof M8P) {
            return M8P.__redex_internal_original_name;
        }
        if (this instanceof VoiceCardFragment) {
            return "VoiceCardLauncher";
        }
        if (this instanceof C3903M3t) {
            return C3903M3t.__redex_internal_original_name;
        }
        if (this instanceof C3909M3z) {
            return C3909M3z.__redex_internal_original_name;
        }
        if (this instanceof M44) {
            return M44.__redex_internal_original_name;
        }
        if (this instanceof C3908M3y) {
            return C3908M3y.__redex_internal_original_name;
        }
        if (this instanceof M46) {
            return M46.__redex_internal_original_name;
        }
        if (this instanceof M43) {
            return "TaskManagementLauncher";
        }
        if (this instanceof C3905M3v) {
            return "TaskLongPressLauncher";
        }
        if (this instanceof M42) {
            return "TaskLauncher";
        }
        if (this instanceof C3900M3q) {
            return C3900M3q.__redex_internal_original_name;
        }
        if (this instanceof C3902M3s) {
            return C3902M3s.__redex_internal_original_name;
        }
        if (this instanceof C3904M3u) {
            N0V n0v = (N0V) ((NR7) this.A08.getValue());
            return n0v != null ? n0v.A01 : C3904M3u.__redex_internal_original_name;
        }
        if (this instanceof M45) {
            return "FutureMomentsLauncher";
        }
        if (this instanceof M40) {
            return "EditScheduledMessageLauncher";
        }
        if (this instanceof C3906M3w) {
            return ((C3906M3w) this).A00;
        }
        if (this instanceof C3901M3r) {
            return C3901M3r.__redex_internal_original_name;
        }
        if (this instanceof M41) {
            return "ArtifactLauncher";
        }
        if (this instanceof C4014M8l) {
            return "WriteWithAILauncher";
        }
        if (this instanceof M8R) {
            return ((M8R) this).A00;
        }
        if (this instanceof M8Q) {
            return ((M8Q) this).A00;
        }
        if (this instanceof C4003M8a) {
            return C4003M8a.__redex_internal_original_name;
        }
        if (this instanceof M8U) {
            return ((M8U) this).A00;
        }
        if (this instanceof M8Z) {
            return M8Z.__redex_internal_original_name;
        }
        if (this instanceof M8T) {
            return "PromptSheetFragment";
        }
        if (this instanceof C4015M8m) {
            return C4015M8m.__redex_internal_original_name;
        }
        if (this instanceof M8Y) {
            return M8Y.__redex_internal_original_name;
        }
        if (this instanceof C4013M8k) {
            return "MetaAIPersonalizationTransparencyLauncher";
        }
        if (this instanceof M8O) {
            return M8O.__redex_internal_original_name;
        }
        if (this instanceof M6z) {
            return ((M6z) this).A00;
        }
        if (this instanceof M8W) {
            return "Meta Ai App Install Fragment";
        }
        if (this instanceof M8X) {
            return M8E.__redex_internal_original_name;
        }
        if (this instanceof C4005M8c) {
            return C4005M8c.__redex_internal_original_name;
        }
        if (this instanceof C4007M8e) {
            return ((C4007M8e) this).A07;
        }
        if (this instanceof C4009M8g) {
            return C4009M8g.__redex_internal_original_name;
        }
        if (this instanceof C4006M8d) {
            return ((C4006M8d) this).A06;
        }
        if (this instanceof C4008M8f) {
            return C4008M8f.__redex_internal_original_name;
        }
        if (this instanceof C3965M6j) {
            return C3965M6j.__redex_internal_original_name;
        }
        if (this instanceof C3969M6n) {
            return ((C3969M6n) this).A08;
        }
        if (this instanceof C3964M6i) {
            return C3964M6i.__redex_internal_original_name;
        }
        if (this instanceof C3968M6m) {
            return ((C3968M6m) this).A0A;
        }
        if (this instanceof C3967M6l) {
            return ((C3967M6l) this).A07;
        }
        if (this instanceof C3966M6k) {
            return C3966M6k.__redex_internal_original_name;
        }
        if (this instanceof C4004M8b) {
            return C4004M8b.__redex_internal_original_name;
        }
        if (this instanceof M8V) {
            return ((M8V) this).A00;
        }
        if (this instanceof C4012M8j) {
            return ((C4012M8j) this).A00;
        }
        return this instanceof C4011M8i ? ((C4011M8i) this).A00 : ((M8S) this).A02;
    }

    public void A0H(Bundle bundle) {
        Object value = this.A09.getValue();
        if (value != null) {
            bundle.putInt("session", T3R.A00(value));
        }
        NR7 nr7 = (NR7) this.A08.getValue();
        if (nr7 instanceof Parcelable) {
            Parcelable parcelable = (Parcelable) nr7;
            if (parcelable != null) {
                bundle.putParcelable("fragment_props", parcelable);
            }
        } else if (nr7 != null) {
            T0J.A00(bundle, nr7, "fragment_props");
        }
        String str = (String) this.A07.getValue();
        if (str != null) {
            bundle.putString("screen_id", str);
        }
    }

    public boolean A0I() {
        return false;
    }

    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(1401743246);
        super.onCreate(bundle);
        this.A06 = 001.A1T(bundle);
        if (this.A03 == null) {
            L7G l7gA03 = L7G.A03(this, 153);
            this.A05 = l7gA03;
            synchronized (T3R.A02) {
                T3R.A03.add(l7gA03);
            }
            this.A03 = false;
        }
        this.A00 = A0B(bundle);
        if (bundle != null) {
            if (A0E() == null) {
                this.A01 = (NR8) T3R.A03(NR8.class, Integer.valueOf(bundle.getInt("bottomsheet_container")));
            } else {
                T0J.A02("bottomsheet_container", bundle);
            }
        }
        this.A02 = bundle != null ? (InterfaceC6707NSb) T3R.A03(InterfaceC6707NSb.class, Integer.valueOf(bundle.getInt("session"))) : null;
        this.A04 = bundle != null ? bundle.getString("screen_id") : null;
        05s.A08(-1362345988, iA02);
    }

    public void onDestroy() {
        int iA02 = 05s.A02(1764070342);
        super.onDestroy();
        Function0 function0 = this.A05;
        if (function0 != null) {
            synchronized (T3R.A02) {
                T3R.A03.remove(function0);
            }
        }
        Bundle bundle = ((Fragment) this).mArguments;
        if (bundle != null) {
            T0J.A02("fragment_props", bundle);
            T0J.A02("bottomsheet_container", bundle);
            T0J.A02("session", bundle);
        }
        05s.A08(-1931901228, iA02);
    }

    public void onSaveInstanceState(Bundle bundle) {
        csz.A0n(bundle);
        NR8 nr8A0E = A0E();
        if (nr8A0E != null) {
            bundle.putInt("bottomsheet_container", T3R.A00(nr8A0E));
        }
        A0H(bundle);
    }
}
