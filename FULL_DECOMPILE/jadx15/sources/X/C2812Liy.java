package X;

import android.graphics.drawable.Drawable;
import com.facebook.litho.LithoView;
import com.meta.foa.hostapp.bottomsheet.FoaNativeMigBottomSheetFragment;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Liy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2812Liy extends 1NX {
    public C6209N6n A00;
    public Function1 A01;
    public Fuk A02;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r14) throws 0S4 {
        Object objInvoke;
        Object objInvoke2;
        csz.A0q(r14, 0);
        r14.A09(-262132856, 0);
        try {
            C5341Mml c5341Mml = (C5341Mml) 4a9.A01(r14, this.A02);
            r14.A07();
            MGY mgy = c5341Mml.A09;
            Integer numA0N = mgy != null ? AbstractC5346Mmq.A0N(r14, mgy, null) : null;
            Drawable drawableA08 = c5341Mml.A01;
            if (drawableA08 == null) {
                drawableA08 = numA0N != null ? Fv3.A08(numA0N.intValue()) : null;
            }
            boolean z = c5341Mml.A0L;
            C6209N6n c6209N6n = this.A00;
            InterfaceC7004NbZ interfaceC7004NbZ = c6209N6n.A00;
            r14.A09(-262132855, 0);
            C6570NMs.A01(r14, interfaceC7004NbZ, drawableA08, new Object[]{drawableA08}, 169);
            r14.A07();
            1PS r12 = r14.A0D;
            Object objA0L = r12.A0L(7HR.class);
            if (objA0L == null) {
                throw 001.A0P();
            }
            7HR r5 = (7HR) objA0L;
            20X r3 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            if (z) {
                if (interfaceC7004NbZ instanceof C6024MzY) {
                    arrayListA0z.add(new C3246Lpy(c5341Mml, c6209N6n));
                } else if (interfaceC7004NbZ instanceof C6023MzX) {
                    C6023MzX c6023MzX = (C6023MzX) interfaceC7004NbZ;
                    NTI nti = r5.A01;
                    csz.A0q(c6023MzX, 1);
                    C5110MhA c5110MhAA00 = C5110MhA.A00("metaai_bottomsheet_header_action_button");
                    LinkedHashMap linkedHashMapA13 = 18k.A13();
                    linkedHashMapA13.put(C4729Mah.class, new C6554NMc(29, c5110MhAA00, c5341Mml, nti, c6209N6n, r12));
                    LFT lft = c6023MzX.A00;
                    if (lft == null) {
                        throw 001.A0Q("Must be attached to a fragment to close!");
                    }
                    java.util.Map mapA0I = 4NS.A0I(linkedHashMapA13);
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Function0 function0 = (Function0) mapA0I.get(C4729Mah.class);
                    if (function0 != null && (objInvoke2 = function0.invoke()) != null && (objInvoke2 instanceof C4729Mah)) {
                        C4729Mah c4729Mah = (C4729Mah) objInvoke2;
                        C5173MiC c5173MiC = lft.A00;
                        if (c5173MiC == null) {
                            csz.A0x("mdsConfig");
                            throw 0S4.createAndThrow();
                        }
                        HAu hAu = c4729Mah.A00;
                        if (hAu instanceof M3h) {
                            hAu = c5173MiC.A01;
                        }
                        lft.A00 = new C5173MiC(c5173MiC.A00, hAu, c5173MiC.A02, c5173MiC.A03);
                        LFT.A02(lft);
                        LFT.A01(lft);
                    }
                } else if (interfaceC7004NbZ instanceof C6022MzW) {
                    C6022MzW c6022MzW = (C6022MzW) interfaceC7004NbZ;
                    NTI nti2 = r5.A01;
                    csz.A0q(c6022MzW, 1);
                    C5110MhA c5110MhAA01 = C5110MhA.A00("metaai_bottomsheet_header_action_button");
                    LinkedHashMap linkedHashMapA14 = 18k.A13();
                    linkedHashMapA14.put(C4728Mag.class, new C6554NMc(28, c5110MhAA01, c5341Mml, nti2, c6209N6n, r12));
                    java.util.Map mapA0I2 = 4NS.A0I(linkedHashMapA14);
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Function0 function1 = (Function0) mapA0I2.get(C4727Maf.class);
                    if (function1 != null && (objInvoke = function1.invoke()) != null && (objInvoke instanceof C4727Maf)) {
                        C4727Maf c4727Maf = (C4727Maf) objInvoke;
                        FoaNativeMigBottomSheetFragment foaNativeMigBottomSheetFragment = c6022MzW.A01;
                        if (foaNativeMigBottomSheetFragment == null) {
                            throw 001.A0Q("Must be attached to a fragment to update!");
                        }
                        MND mnd = foaNativeMigBottomSheetFragment.A02;
                        if (mnd == null) {
                            csz.A0x("mdsConfig");
                            throw 0S4.createAndThrow();
                        }
                        HAu hAu2 = c4727Maf.A00;
                        if (hAu2 instanceof M3g) {
                            hAu2 = mnd.A01;
                        }
                        AbstractC4513MSq abstractC4513MSq = mnd.A00;
                        MND mnd2 = new MND();
                        mnd2.A00 = abstractC4513MSq;
                        mnd2.A01 = hAu2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        foaNativeMigBottomSheetFragment.A02 = mnd2;
                        if (hAu2 != null) {
                            LithoView lithoView = foaNativeMigBottomSheetFragment.A01;
                            if (lithoView == null) {
                                csz.A0x("headerLithoView");
                                throw 0S4.createAndThrow();
                            }
                            lithoView.A12(new HL3(hAu2, 12).Ac0(lithoView.A0B, foaNativeMigBottomSheetFragment.A1r()));
                        }
                    }
                }
            }
            Object objInvoke3 = this.A01.invoke(c6209N6n);
            if (objInvoke3 != null) {
                arrayListA0z.add(objInvoke3);
            }
            return Fv5.A0d(r3, arrayListA0z, false);
        } catch (Throwable th) {
            r14.A07();
            throw th;
        }
    }
}
