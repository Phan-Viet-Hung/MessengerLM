package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.bloks.messenger.activity.MSGBloksActivity;
import com.meta.foa.cds.bottomsheet.MsgCdsBottomSheetFragment;
import com.meta.foa.hostapp.bottomsheet.FoaNativeMigBottomSheetFragment;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MeE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4944MeE {
    public static final void A00(Context context, NR7 nr7, NSY nsy, InterfaceC6707NSb interfaceC6707NSb, Function0 function0) {
        Fv6.A17(0, context, interfaceC6707NSb, nr7);
        A01(context, nr7, nsy, interfaceC6707NSb, function0, false);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void A01(Context context, NR7 nr7, NSY nsy, InterfaceC6707NSb interfaceC6707NSb, Function0 function0, boolean z) {
        Object objInvoke;
        C5173MiC c5173MiC;
        Object objInvoke2;
        AbstractC4513MSq abstractC4513MSq = null;
        SyF syF = Vla.A00;
        String strA00 = SyF.A00();
        if (!strA00.equals("DEFAULT")) {
            if (!strA00.equals("APP")) {
                throw AbstractC1603L6w.A0j(strA00);
            }
            0V3 r1 = N0F.A01;
            AbstractC1600L6t.A0Y(r1).markerStart(1000549915);
            AbstractC1600L6t.A0Y(r1).markerAnnotate(1000549915, L9G.HAS_PREFETCH.key, z);
        }
        1w2.A06(function0, 0);
        String strBM0 = nsy.BM0();
        switch (strBM0.hashCode()) {
            case -2071339946:
                if (strBM0.equals("HostAppFullScreenConfig")) {
                    MO8 mo8 = new MO8();
                    mo8.A00 = nr7;
                    mo8.A01 = interfaceC6707NSb;
                    mo8.A02 = function0;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Function0 function1 = (Function0) ((C6057N0f) nsy).A00.get(C4747Maz.class);
                    if (function1 == null || (objInvoke2 = function1.invoke()) == null || !(objInvoke2 instanceof C4747Maz)) {
                        c5173MiC = null;
                    } else {
                        C4747Maz c4747Maz = (C4747Maz) objInvoke2;
                        c5173MiC = new C5173MiC(c4747Maz.A00, null, null, c4747Maz.A01);
                    }
                    Intent intent = new Intent(context, (Class<?>) MSGBloksActivity.class);
                    Bundle bundleA06 = 001.A06();
                    if (c5173MiC != null) {
                        bundleA06.putBundle("full_screen_config", c5173MiC.A00());
                    }
                    T0J.A00(bundleA06, mo8, "container_args");
                    intent.putExtras(bundleA06);
                    intent.putExtra(000.A00(18), true);
                    intent.putExtra("target_fragment", 6);
                    09n.A00().A0C().A0A(context, intent);
                    return;
                }
                break;
            case -1201384121:
                if (strBM0.equals("FoaBottomSheetContainerConfig")) {
                    C6058N0g c6058N0g = (C6058N0g) nsy;
                    SyJ syJ = c6058N0g.A00;
                    Integer num = syJ.A0O;
                    C4412MOn c4412MOn = new C4412MOn();
                    c4412MOn.A01 = interfaceC6707NSb;
                    c4412MOn.A02 = num;
                    c4412MOn.A00 = nr7;
                    c4412MOn.A03 = function0;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    syF.A05(L9G.CONTAINER_CONFIG_CLASS, "FoaBottomSheetContainerConfig");
                    syF.A05(L9G.KEYBOARD_MODE, UsJ.A02(num));
                    syF.A05(L9G.CONTAINER_TYPE, c6058N0g.A03);
                    L9G l9g = L9G.IS_FULL_SCREEN;
                    Vkp vkp = syJ.A0I;
                    boolean z2 = vkp instanceof T0C;
                    syF.A06(l9g, z2);
                    L9G l9g2 = L9G.HAS_CONTAINER_TRANSITION;
                    UpZ upZ = c6058N0g.A02;
                    syF.A06(l9g2, 001.A1T(upZ));
                    syF.A06(L9G.HAS_PARCELABLE_ARGS, nr7 instanceof Parcelable);
                    syF.A05(L9G.DARK_THEME_CONFIG, syJ.A0J.name());
                    syF.A05(L9G.LAYOUT_TYPE, vkp.getName());
                    if (upZ != null && !z2) {
                        syF.A04(new C4748Mb0(UAk.A05, "Container transition is only supported for full screen"), false);
                        throw 001.A0Q("Container transition is only supported for full screen");
                    }
                    syF.A07(0Rv.A00);
                    try {
                        if (!z2) {
                            MsgCdsBottomSheetFragment msgCdsBottomSheetFragment = new MsgCdsBottomSheetFragment();
                            Bundle bundleA07 = ((Fragment) msgCdsBottomSheetFragment).mArguments;
                            if (bundleA07 == null) {
                                bundleA07 = 001.A06();
                            }
                            UnM.A01(bundleA07, c4412MOn, c6058N0g);
                            msgCdsBottomSheetFragment.setArguments(bundleA07);
                            if (!1WZ.A00(context)) {
                                FragmentActivity fragmentActivityA00 = Ssn.A00(context);
                                if (!(fragmentActivityA00 instanceof FragmentActivity)) {
                                    throw 001.A0Q("Unable to launch CDS bottomsheet dialog fragment without FragmentActivity!");
                                }
                                C5266Mks.A00(msgCdsBottomSheetFragment, fragmentActivityA00, new NKM(C5266Mks.A00, 8), false);
                                return;
                            }
                            NR6 nr6 = c6058N0g.A01;
                            if (!(nr6 instanceof N0C)) {
                                throw 001.A0O(0SF.A0o("Unsupported navigation object set: ", nr6 != null ? 001.A0d(nr6) : null, ". Please use MsgContentViewManagerNavigationObjectSet or MsgFragmentManagerNavigationObjectSet."));
                            }
                            N0C n0c = (N0C) nr6;
                            C5266Mks.A01(msgCdsBottomSheetFragment, n0c.A00, n0c.A01, new NKM(C5266Mks.A00, 9), false);
                            return;
                        }
                        if (1WZ.A00(context)) {
                            6wl r2 = c6058N0g.A01;
                            if (!(r2 instanceof 6wl)) {
                                throw 001.A0O(0SF.A0o("Unsupported navigation object set: ", r2 != null ? 001.A0d(r2) : null, ". Please use MsgFullScreenNavigationObjectSet."));
                            }
                            Intent intentA00 = UTG.A00(context, syJ);
                            UnM.A00(intentA00, c4412MOn, c6058N0g);
                            Rmu.A00(context, intentA00, r2.A00, 000.A00(8), "unknown");
                            0e7.A09(context, intentA00);
                            return;
                        }
                        Intent intentA01 = UTG.A00(context, syJ);
                        UnM.A00(intentA01, c4412MOn, c6058N0g);
                        if (upZ == null) {
                            09n r0 = 09n.A00();
                            csz.A0a(r0);
                            r0.A04().A0A(context, intentA01);
                            return;
                        }
                        Activity activityA00 = Ssn.A00(context);
                        if (!(activityA00 instanceof FragmentActivity)) {
                            throw 001.A0Q("Unable to launch activity with multiple shared element transition without FragmentActivity!");
                        }
                        1Gv[] r3 = upZ.A04;
                        csz.A0f(activityA00);
                        csz.A0g(r3);
                        09n r4 = 09n.A00();
                        csz.A0a(r4);
                        09v r11 = r4.A04();
                        1Gv[] r5 = (1Gv[]) Arrays.copyOf(r3, r3.length);
                        0Ax r12 = 0LN.A02(context, intentA01, r11, 0);
                        Intent intentA02 = 0LN.A00(context, intentA01, r11);
                        if (intentA02 != null) {
                            0LN.A05(context, intentA01, intentA02, r11, r12, 0);
                            context.startActivity(intentA02, 0LN.A01(ec7.A00(activityA00, r5).A01(), ((0LN) r11).A00));
                            return;
                        }
                        return;
                    } catch (IllegalStateException e) {
                        syF.A04(new C4748Mb0(UAk.A06, e.getMessage()), false);
                        throw e;
                    }
                }
                break;
            case -990137315:
                if (strBM0.equals("HostAppBottomSheetConfig")) {
                    FragmentActivity fragmentActivity = (Activity) 02u.A00(context, Activity.class);
                    if (!(fragmentActivity instanceof FragmentActivity)) {
                        throw 001.A0Q("Unable to launch Msgr Host App bottom sheet fragment without FragmentActivity! ");
                    }
                    MO7 mo7 = new MO7();
                    mo7.A00 = nr7;
                    mo7.A01 = interfaceC6707NSb;
                    mo7.A02 = function0;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Function0 function2 = (Function0) ((C6056N0e) nsy).A00.get(C4726Mae.class);
                    boolean z3 = false;
                    if (function2 != null && (objInvoke = function2.invoke()) != null && (objInvoke instanceof C4726Mae)) {
                        abstractC4513MSq = ((C4726Mae) objInvoke).A00;
                        z3 = true;
                    }
                    FoaNativeMigBottomSheetFragment foaNativeMigBottomSheetFragment = new FoaNativeMigBottomSheetFragment();
                    Bundle bundleA08 = 001.A06();
                    if (z3) {
                        Bundle bundleA09 = 001.A06();
                        T0J.A00(bundleA09, abstractC4513MSq, "expand_behavior");
                        bundleA08.putBundle("sheet_config", bundleA09);
                    }
                    T0J.A00(bundleA08, mo7, "container_args");
                    foaNativeMigBottomSheetFragment.setArguments(bundleA08);
                    08j r6 = new 08j(18k.A0N(fragmentActivity));
                    r6.A0X((String) null);
                    foaNativeMigBottomSheetFragment.A1G(r6, (String) null);
                    return;
                }
                break;
        }
        throw AbstractC1603L6w.A0j(strBM0);
    }
}
