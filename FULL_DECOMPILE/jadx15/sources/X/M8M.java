package X;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.unifiedintent.MEmuProfileManager;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8M extends AbstractC1734LCd {
    public static final String __redex_internal_original_name = "UnifiedIntentLandingPageFragment";
    public boolean A00;
    public boolean A01;
    public final 0V3 A02 = C6558NMg.A01(this, 137);
    public final 0V3 A03 = C6558NMg.A01(this, 143);
    public final 0V3 A04;

    public M8M() {
        C6558NMg c6558NMgA02 = C6558NMg.A02(this, 144);
        0V3 r3 = 0Uz.A00(0Rv.A0C, C6558NMg.A02(C6558NMg.A02(this, 140), 141));
        this.A04 = AbstractC1602L6v.A0R(r3, C6558NMg.A02(r3, 142), c6558NMgA02, 18k.A1D(C1743LCt.class), 6);
    }

    public static final C4838McU A02(M8M m8m, boolean z) {
        int i;
        ImagineSource imagineSource = AbstractC1603L6w.A0g(C3969M6n.A01(m8m).A0H).A02;
        if (imagineSource.name().startsWith("MSGR_")) {
            i = 2132029386;
        } else {
            i = 2132029771;
            if (imagineSource == ImagineSource.A05) {
                i = 2132029423;
            }
        }
        String string = m8m.getString(i);
        csz.A0p(string);
        Integer num = 0Rv.A01;
        MGY mgy = z ? MGY.A2C : MGY.A1M;
        L7H l7hA02 = L7H.A02(m8m, 112);
        return new C4838McU(null, mgy, z ? MGY.A2U : MGY.A1M, null, MGT.A0G, MGX.A1J, null, MGV.A0Y, string, num, string, l7hA02, z);
    }

    public static final C5161Mi0 A03(M8M m8m) {
        7HS r1 = 7HS.A11;
        MGY mgy = MGY.A1a;
        MGY mgy2 = MGY.A3a;
        C6613NOk c6613NOkA04 = C6613NOk.A04(m8m, 167);
        return new C5161Mi0(r1, mgy, mgy2, null, null, MGV.A02, null, 0Rv.A00, c6613NOkA04, 2132029188);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final void A04(M8M m8m) throws 0Up {
        0V3 r3 = m8m.A04;
        C1743LCt c1743LCt = (C1743LCt) r3.getValue();
        MOI moi = c1743LCt.A0D;
        if (moi.A01 <= moi.A00) {
            C5344Mmo c5344MmoA0n = AbstractC1600L6t.A0n(c1743LCt.A0L);
            if (!c5344MmoA0n.A0V && !c5344MmoA0n.A0Q && !(c5344MmoA0n.A03 instanceof C3929M4u)) {
                if (A07(m8m)) {
                    C3969M6n.A01(m8m).A0Q();
                    return;
                } else {
                    ((C1743LCt) r3.getValue()).A05();
                    return;
                }
            }
        }
        if (m8m.A00) {
            return;
        }
        m8m.A00 = true;
        Context contextRequireContext = m8m.requireContext();
        6wt r1 = AbstractC1600L6t.A0r();
        MEJ.Default.A00();
        AlertDialog.Builder builderA09 = AbstractC1603L6w.A09(contextRequireContext, AbstractC1602L6v.A10(r1));
        C5318MmN c5318MmN = ((C1743LCt) r3.getValue()).A04;
        if (c5318MmN != null) {
            C5318MmN.A01(c5318MmN);
            C5318MmN.A04(c5318MmN, "discard_dialog_shown");
        }
        builderA09.setTitle(2132029454).setMessage(2132029451).setPositiveButton(2132029453, new DialogInterfaceOnClickListenerC5390Mna(m8m, 20)).setNegativeButton(2132029452, new DialogInterfaceOnClickListenerC5390Mna(m8m, 21)).setOnDismissListener(new DialogInterfaceOnDismissListenerC5391Mnb(m8m, 5)).show();
    }

    public static final void A05(M8M m8m) {
        Context context = m8m.getContext();
        if (context != null) {
            LinkedHashMap linkedHashMapA13 = 18k.A13();
            BitSet bitSetA0y = Fv3.A0y(4);
            linkedHashMapA13.put("render_location", "bk_memu_likeness_settings");
            bitSetA0y.set(2);
            linkedHashMapA13.put("auto_save", true);
            bitSetA0y.set(0);
            18l.A1R("show_as_bottom_sheet", linkedHashMapA13, false);
            bitSetA0y.set(3);
            linkedHashMapA13.put("navigation_type", 1L);
            bitSetA0y.set(1);
            linkedHashMapA13.put("should_use_on_privacy_update_native_integration", true);
            linkedHashMapA13.put("on_privacy_update_native_integration", new T06(new fRi(C6612NOj.A03(m8m, 0), 5)));
            if (bitSetA0y.nextClearBit(0) < 4) {
                throw 4HW.A0h();
            }
            LinkedHashMap linkedHashMapA14 = 18k.A13();
            Iterator itA15 = 001.A15(linkedHashMapA13);
            while (itA15.hasNext()) {
                java.util.Map.Entry entryA1A = 001.A1A(itA15);
                4HX.A1U(entryA1A.getKey(), linkedHashMapA14, entryA1A, AbstractC5529MrM.A00);
            }
            new V2k(true, (Integer) null, "com.bloks.www.fb.genai.memu.likeness.privacy_selector", (String) null, (String) null, 4NS.A0I(linkedHashMapA13), linkedHashMapA14, 719983200, 0L, true).FIM(context, AbstractC1603L6w.A0c(context), (ViM[]) Arrays.copyOf(new ViM[0], 0));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:62:0x0132  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v0, types: [X.MGX] */
    /* JADX WARN: Type inference failed for: r28v0, types: [java.lang.CharSequence] */
    public static final void A06(M8M m8m, C5344Mmo c5344Mmo) throws 0Up {
        C5161Mi0 c5161Mi0A03;
        QJa qJaA0E;
        int i;
        String string;
        Integer num;
        String string2;
        String strA0m;
        MGY mgy;
        int i2;
        C4838McU c4838McU;
        Integer num2;
        String string3;
        String strA0m2;
        MGY mgy2;
        int i3;
        7HS r22;
        MGY mgy3;
        MGY mgy4;
        int i4;
        C6613NOk c6613NOkA04;
        MGW mgw;
        int i5;
        int iOrdinal = c5344Mmo.A06.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                boolean z = m8m.A01;
                r22 = 7HS.A0v;
                mgy3 = MGY.A1a;
                mgy4 = MGY.A3a;
                i4 = 168;
                if (z) {
                    i4 = 166;
                }
            } else {
                if (iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 4) {
                    throw 18k.A1A();
                }
                if (A07(m8m)) {
                    r22 = 7HS.A11;
                    mgy3 = MGY.A1a;
                    mgy4 = MGY.A3a;
                    c6613NOkA04 = C6613NOk.A04(m8m, 165);
                    mgw = null;
                    i5 = 2132029188;
                } else {
                    r22 = 7HS.A0v;
                    mgy3 = MGY.A1a;
                    mgy4 = MGY.A3a;
                    i4 = 164;
                }
                c5161Mi0A03 = new C5161Mi0(r22, mgy3, mgy4, mgw, mgw, MGV.A02, mgw, 0Rv.A00, c6613NOkA04, i5);
            }
            c6613NOkA04 = C6613NOk.A04(m8m, i4);
            mgw = null;
            i5 = 2132029181;
            c5161Mi0A03 = new C5161Mi0(r22, mgy3, mgy4, mgw, mgw, MGV.A02, mgw, 0Rv.A00, c6613NOkA04, i5);
        } else {
            c5161Mi0A03 = A03(m8m);
        }
        if (iOrdinal != 0) {
            boolean z2 = false;
            if (iOrdinal == 1) {
                if (!c5344Mmo.A0V && c5344Mmo.A0L) {
                    z2 = true;
                }
                num = 0Rv.A01;
                string2 = m8m.getString(2132029423);
                strA0m = Fv4.A0m(m8m, 2132029423);
                mgy = z2 ? MGY.A2C : MGY.A1M;
                i2 = 110;
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (!c5344Mmo.A0V && c5344Mmo.A0L) {
                        z2 = true;
                    }
                    num = 0Rv.A01;
                    string2 = m8m.getString(2132029423);
                    strA0m = Fv4.A0m(m8m, 2132029423);
                    mgy = z2 ? MGY.A2C : MGY.A1M;
                    i2 = 113;
                } else if (c5344Mmo.A0C != null) {
                    num2 = 0Rv.A01;
                    string3 = m8m.getString(2132029423);
                    strA0m2 = Fv4.A0m(m8m, 2132029423);
                    mgy2 = MGY.A2C;
                    i3 = 111;
                    c4838McU = new C4838McU(null, mgy2, MGY.A2U, null, MGT.A0G, MGX.A1J, null, MGV.A0Y, string3, num2, strA0m2, L7H.A02(m8m, i3), true);
                    qJaA0E = Collections.singletonList(c4838McU);
                } else {
                    qJaA0E = QJa.A00;
                }
            } else if (c5344Mmo.A03 instanceof M4s) {
                num2 = 0Rv.A01;
                string3 = m8m.getString(2132029423);
                strA0m2 = Fv4.A0m(m8m, 2132029423);
                mgy2 = MGY.A2C;
                i3 = 109;
                c4838McU = new C4838McU(null, mgy2, MGY.A2U, null, MGT.A0G, MGX.A1J, null, MGV.A0Y, string3, num2, strA0m2, L7H.A02(m8m, i3), true);
                qJaA0E = Collections.singletonList(c4838McU);
            } else {
                qJaA0E = QJa.A00;
            }
            L7H l7hA02 = L7H.A02(m8m, i2);
            c4838McU = new C4838McU(null, mgy, z2 ? MGY.A2U : MGY.A1M, null, MGT.A0G, MGX.A1J, null, MGV.A0Y, string2, num, strA0m, l7hA02, z2);
            qJaA0E = Collections.singletonList(c4838McU);
        } else {
            qJaA0E = 3Bc.A0E(A02(m8m, c5344Mmo.A0W));
        }
        Integer num3 = AbstractC1603L6w.A0g(C3969M6n.A01(m8m).A0H).A04;
        if (num3 == null || (string = m8m.getString(num3.intValue())) == null) {
            if (iOrdinal == 0) {
                i = 2132029456;
            } else if (iOrdinal == 1) {
                i = 2132029462;
            } else if (iOrdinal != 2) {
                i = 2132029455;
                if (iOrdinal != 3) {
                    i = 2132029468;
                }
            } else {
                i = 2132029450;
            }
            string = m8m.getString(i);
            csz.A0p(string);
        }
        m8m.A0A(C5341Mml.A00(null, null, null, null, AbstractC1600L6t.A0p(m8m.A03), c5161Mi0A03, null, null, string, null, qJaA0E, null, 1073741374, 0L, false, false, true, false, false, false, false));
    }

    public static final boolean A07(M8M m8m) {
        return AbstractC1603L6w.A0g(C3969M6n.A01(m8m).A0H).A03 != null;
    }

    @Override // X.AbstractC1734LCd
    public C5341Mml A0C() {
        return AbstractC1600L6t.A0p(this.A03);
    }

    public void onResume() {
        int iA02 = 05s.A02(-1257751997);
        super.onResume();
        MEmuProfileManager mEmuProfileManager = AbstractC1601L6u.A0s(this).A0B;
        5zU r4 = mEmuProfileManager.A02;
        3CK r0 = 1GE.A00;
        1G9.A06(7Mr.A01, new NIC(mEmuProfileManager, null, 63), r4);
        05s.A08(-1440470545, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        if (AbstractC1601L6u.A0s(this).A00 != null) {
            C3916M4g c3916M4g = C3916M4g.A00;
        }
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        3CK r0 = 1GE.A00;
        4Di r2 = 1vc.A00;
        NIF.A06(this, r2, lifecycleScope, 12);
        NIF.A06(this, r2, LifecycleOwnerKt.getLifecycleScope(this), 13);
        NIF.A06(this, r2, LifecycleOwnerKt.getLifecycleScope(this), 14);
    }
}
