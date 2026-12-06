package com.facebook.presence.note.ui.nux.launcher;

import X.001;
import X.05s;
import X.0Rv;
import X.0S4;
import X.1DJ;
import X.AbstractC4854Mcl;
import X.C2469Lcd;
import X.C4350MLv;
import X.C6616NOn;
import X.EnumC4131MDa;
import X.EyS;
import X.Fv8;
import X.G1N;
import X.G1P;
import X.H0C;
import X.L82;
import X.M0T;
import X.M0U;
import X.M0V;
import X.M0X;
import X.M0Y;
import X.ViewOnClickListenerC5437Mps;
import X.ViewOnClickListenerC5443Mpy;
import X.csz;
import X.i9f;
import android.content.Context;
import android.os.Bundle;
import com.facebook.mig.nux.MigNuxBottomSheet;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotesMigNuxBottomSheet extends MigNuxBottomSheet {
    public AbstractC4854Mcl A00;
    public EnumC4131MDa A01;
    public C4350MLv A02;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public G1P A25() throws 0S4 {
        int i;
        Integer num;
        i9f i9fVarA06;
        Object next;
        Object next2;
        String str;
        String str2;
        AbstractC4854Mcl abstractC4854Mcl = this.A00;
        if (abstractC4854Mcl == null) {
            csz.A0x("nuxContent");
            throw 0S4.createAndThrow();
        }
        String strA03 = abstractC4854Mcl.A03(requireContext());
        AbstractC4854Mcl abstractC4854Mcl2 = this.A00;
        if (abstractC4854Mcl2 == null) {
            csz.A0x("nuxContent");
            throw 0S4.createAndThrow();
        }
        H0C h0cA01 = abstractC4854Mcl2.A01();
        AbstractC4854Mcl abstractC4854Mcl3 = this.A00;
        if (abstractC4854Mcl3 == null) {
            csz.A0x("nuxContent");
            throw 0S4.createAndThrow();
        }
        String strA02 = abstractC4854Mcl3.A02(requireContext());
        AbstractC4854Mcl abstractC4854Mcl4 = this.A00;
        ViewOnClickListenerC5443Mpy viewOnClickListenerC5443Mpy = null;
        if (abstractC4854Mcl4 == null) {
            csz.A0x("nuxContent");
            throw 0S4.createAndThrow();
        }
        Context contextRequireContext = requireContext();
        L82 l82A01 = L82.A01(9);
        L82 l82A02 = L82.A01(10);
        if (abstractC4854Mcl4 instanceof M0T) {
            String string = contextRequireContext.getString(2132027080);
            num = 0Rv.A00;
            i9fVarA06 = EyS.A06(new C2469Lcd[]{new C2469Lcd(num, string, C6616NOn.A02(l82A01, abstractC4854Mcl4, 143))});
        } else if (abstractC4854Mcl4 instanceof M0V) {
            String string2 = contextRequireContext.getString(2132027080);
            num = 0Rv.A00;
            i9fVarA06 = EyS.A06(new C2469Lcd[]{new C2469Lcd(num, string2, C6616NOn.A02(l82A01, abstractC4854Mcl4, 144))});
        } else {
            if (abstractC4854Mcl4 instanceof M0Y) {
                i = 2132033246;
            } else if (abstractC4854Mcl4 instanceof M0X) {
                i = 2132033226;
            } else {
                i = abstractC4854Mcl4 instanceof M0U ? 2132033204 : 2132033452;
            }
            String string3 = contextRequireContext.getString(i);
            String string4 = contextRequireContext.getString(2132033413);
            num = 0Rv.A00;
            i9fVarA06 = EyS.A06(new C2469Lcd[]{new C2469Lcd(num, string3, C6616NOn.A02(l82A01, abstractC4854Mcl4, 145)), new C2469Lcd(0Rv.A01, string4, C6616NOn.A02(l82A02, abstractC4854Mcl4, 146))});
        }
        Iterator it = i9fVarA06.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((C2469Lcd) next).A00 != num);
        C2469Lcd c2469Lcd = (C2469Lcd) next;
        Iterator it2 = i9fVarA06.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (((C2469Lcd) next2).A00 != 0Rv.A01);
        C2469Lcd c2469Lcd2 = (C2469Lcd) next2;
        Bundle bundleA06 = 001.A06();
        EnumC4131MDa enumC4131MDa = this.A01;
        if (enumC4131MDa == null) {
            csz.A0x("nuxType");
            throw 0S4.createAndThrow();
        }
        bundleA06.putSerializable("notes_nux_result_type", enumC4131MDa);
        if (c2469Lcd == null || (str = c2469Lcd.A01) == null) {
            str = "";
        }
        ViewOnClickListenerC5437Mps viewOnClickListenerC5437Mps = new ViewOnClickListenerC5437Mps(bundleA06, this, 6);
        if (c2469Lcd2 != null) {
            str2 = c2469Lcd2.A01;
            viewOnClickListenerC5443Mpy = new ViewOnClickListenerC5443Mpy(C6616NOn.A02(bundleA06, this, 147), 30);
        } else {
            str2 = null;
        }
        return new G1P(new G1N(viewOnClickListenerC5437Mps, viewOnClickListenerC5443Mpy, str, str2, true), h0cA01, strA02, (CharSequence) null, strA03, (List) null, true, true);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onCreate(Bundle bundle) throws 0S4 {
        int iA02 = 05s.A02(-435501666);
        super.onCreate(bundle);
        this.A02 = (C4350MLv) 1DJ.A06(Fv8.A0E(this), 131439);
        Serializable serializable = requireArguments().getSerializable("arg_nux_type");
        csz.A0t(serializable, "null cannot be cast to non-null type com.facebook.presence.note.ui.nux.model.NuxType");
        EnumC4131MDa enumC4131MDa = (EnumC4131MDa) serializable;
        this.A01 = enumC4131MDa;
        C4350MLv c4350MLv = this.A02;
        if (c4350MLv == null) {
            csz.A0x("contentFactory");
            throw 0S4.createAndThrow();
        }
        AbstractC4854Mcl abstractC4854MclA00 = c4350MLv.A00(enumC4131MDa);
        if (abstractC4854MclA00 != null) {
            this.A00 = abstractC4854MclA00;
            05s.A08(1297931315, iA02);
        } else {
            IllegalArgumentException illegalArgumentExceptionA0O = 001.A0O("NuxType not supported");
            05s.A08(-1573019571, iA02);
            throw illegalArgumentExceptionA0O;
        }
    }
}
