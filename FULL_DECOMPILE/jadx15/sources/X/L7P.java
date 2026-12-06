package X;

import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.emoji.quickemojipicker.controller.QuickEmojiPickerController;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7P extends Vuw implements fum {
    public final int $t;
    public final Object A00;
    public final boolean A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7P(int i, Object obj, boolean z) {
        super(2);
        this.$t = i;
        this.A01 = z;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws 0S4 {
        Object obj3;
        Object value;
        Yod yodA02;
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        EnumC4147MDq enumC4147MDq;
        boolean z5;
        C3458LtO ivu;
        switch (this.$t) {
            case 0:
                int iA00 = 001.A00(obj);
                Iq6 iq6 = (Iq6) obj2;
                csz.A0o(iq6);
                if (this.A01) {
                    Yoq yoq = ((Iv0) this.A00).A02.A08;
                    ArrayList arrayListA1F = QJb.A1F(((IqR) yoq.getValue()).A02);
                    boolean z6 = !iq6.A02;
                    String str2 = iq6.A00;
                    String str3 = iq6.A01;
                    csz.A0n(str2);
                    csz.A0o(str3);
                    arrayListA1F.set(iA00, new Iq6(str2, str3, z6));
                    do {
                        value = yoq.getValue();
                        IqR iqR = (IqR) value;
                        yodA02 = EyS.A02(arrayListA1F);
                        z = iqR.A04;
                        z2 = iqR.A05;
                        str = iqR.A01;
                        z3 = iqR.A07;
                        z4 = iqR.A03;
                        enumC4147MDq = iqR.A00;
                        z5 = iqR.A06;
                        csz.A0g(yodA02);
                        csz.A0j(enumC4147MDq);
                    } while (!yoq.AYl(value, new IqR(enumC4147MDq, str, yodA02, z, z2, z3, z4, z5)));
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                long jA04 = 001.A04(obj);
                OnI onI = (OnI) this.A00;
                String str4 = (String) onI.A00.invoke();
                OoO ooO = (OoO) onI.A01.invoke();
                boolean z7 = this.A01;
                onI.A03.invoke(Boolean.valueOf(z7), ooO.A00(str4, new cFJ(onI, obj2, str4, 0, jA04, z7)).A00);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                TbR tbR = (TbR) obj;
                csz.A0n(tbR);
                fum fumVar = ((QuickEmojiPickerController) this.A00).A0n;
                if (fumVar != null) {
                    fumVar.invoke(tbR.A00(this.A01), obj2);
                }
                break;
            case 3:
                IoZ ioZ = (IoZ) obj2;
                csz.A0o(ioZ);
                C3167Loh c3167Loh = (C3167Loh) this.A00;
                FbUserSession fbUserSession = c3167Loh.A01;
                MigColorScheme migColorScheme = c3167Loh.A04;
                boolean zAreEqual = csz.areEqual(ioZ.A00, c3167Loh.A05);
                boolean z8 = !this.A01;
                Function1 function1 = c3167Loh.A0B;
                4HX.A1Q(fbUserSession, migColorScheme, function1);
                ivu = new Ivu();
                ((Ivu) ivu).A00 = fbUserSession;
                ((Ivu) ivu).A02 = migColorScheme;
                ((Ivu) ivu).A01 = ioZ;
                ((Ivu) ivu).A05 = zAreEqual;
                ((Ivu) ivu).A04 = z8;
                ((Ivu) ivu).A03 = function1;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ivu;
            case 4:
                View view = (View) obj2;
                boolean zA1Q = 18m.A1Q(obj, view);
                if (this.A01) {
                    ViewOnClickListenerC5443Mpy.A00(view, this.A00, 34);
                    view.setClickable(zA1Q);
                } else {
                    view.setOnClickListener(null);
                    view.setClickable(false);
                }
                return AbstractC1600L6t.A0a(L7G.A03(view, 71));
            case 5:
                boolean z9 = this.A01;
                C1745LCx c1745LCx = ((C4022M8t) this.A00).A0B;
                if (!z9) {
                    if (c1745LCx == null) {
                        csz.A0x("editViewModel");
                        throw 0S4.createAndThrow();
                    }
                    c1745LCx.A08();
                } else {
                    if (c1745LCx == null) {
                        csz.A0x("editViewModel");
                        throw 0S4.createAndThrow();
                    }
                    c1745LCx.A07();
                }
                break;
            case 6:
                ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) obj;
                int iA01 = 001.A00(obj2);
                csz.A0q(imagineGeneratedMedia, 0);
                C3475Ltf c3475Ltf = (C3475Ltf) this.A00;
                Function1 function2 = c3475Ltf.A0A;
                if (c3475Ltf.A0C || !this.A01) {
                    N2U n2u = new N2U();
                    n2u.A01 = imagineGeneratedMedia;
                    n2u.A02 = false;
                    n2u.A00 = iA01;
                    n2u.A03 = false;
                    obj3 = n2u;
                } else {
                    N2G n2g = new N2G();
                    n2g.A00 = imagineGeneratedMedia;
                    obj3 = n2g;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function2.invoke(obj3);
                break;
            default:
                InterfaceC6703NRx interfaceC6703NRx = (InterfaceC6703NRx) obj2;
                csz.A0o(interfaceC6703NRx);
                C3160Loa c3160Loa = (C3160Loa) this.A00;
                C4406MOh c4406MOh = c3160Loa.A02;
                int i = c4406MOh.A01;
                int i2 = c4406MOh.A00;
                boolean z10 = this.A01;
                boolean z11 = c3160Loa.A0A;
                boolean z12 = c3160Loa.A0B;
                boolean z13 = c3160Loa.A0C;
                InterfaceC6702NRw interfaceC6702NRw = c3160Loa.A01;
                String str5 = c3160Loa.A05;
                fum fumVar2 = c3160Loa.A06;
                fum fumVar3 = c3160Loa.A07;
                ivu = new C3458LtO();
                ivu.A03 = interfaceC6703NRx;
                ivu.A01 = i;
                ivu.A00 = i2;
                ivu.A0A = z10;
                ivu.A07 = z11;
                ivu.A08 = z12;
                ivu.A09 = z13;
                ivu.A02 = interfaceC6702NRw;
                ivu.A04 = str5;
                ivu.A05 = fumVar2;
                ivu.A06 = fumVar3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ivu;
        }
        return Unit.INSTANCE;
    }
}
