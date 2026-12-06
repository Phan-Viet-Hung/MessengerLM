package X;

import android.content.Context;
import android.view.View;
import android.view.Window;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOT extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOT(C5168Mi7 c5168Mi7, C4718MaV c4718MaV, String str, Function1 function1) {
        super(1);
        this.$t = 4;
        this.A03 = c4718MaV;
        this.A04 = str;
        this.A00 = c5168Mi7;
        this.A02 = null;
        this.A01 = function1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:24:0x00ab  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0Up {
        View decorView;
        EnumC4226MHb enumC4226MHb;
        Integer num;
        boolean z;
        switch (this.$t) {
            case 0:
                Uic uic = (Uic) obj;
                csz.A0n(uic);
                C3187Lp1 c3187Lp1 = (C3187Lp1) this.A03;
                c3187Lp1.A01.setValue(uic.A00());
                String str = c3187Lp1.A08.A0I().A06.A01;
                String strA00 = uic.A00();
                csz.A0n(c3187Lp1.A08.A0F);
                02y r0 = Xed.A05(strA00, str);
                if (r0 != null) {
                    z = MQY.A00((Integer) r0.first, (Integer) r0.second);
                }
                18l.A1V(z, (Function1) this.A01);
                if (z && this.A04.length() == 0) {
                    001.A07().post(new RunnableC6286N9n((2Gk) this.A02, (1Pz) this.A00));
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                0dB r11 = (0dB) obj;
                r11.A0B((EnumC4218MGt) this.A03, "current_surface");
                r11.A0B(EnumC4230MHf.IMPRESSION, "event");
                r11.A0B((3X9) this.A02, "ref");
                r11.A0F("creation_session_id", this.A04);
                r11.A0B((adu) this.A01, "reason");
                Number number = (Number) this.A00;
                r11.A0E("num_of_close_friends", number != null ? 18m.A0d(number) : null);
                return r11;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                hyk hykVar = (hyk) obj;
                csz.A0n(hykVar);
                ((bJu) this.A03).A03(hykVar, (ahm) this.A01, (ThreadKey) this.A02, this.A04);
                4HW.A1R(this.A00);
                break;
            case 3:
                MCI mci = (MCI) obj;
                csz.A0q(mci, 0);
                if (Dhh.A1Z((AtomicBoolean) this.A00)) {
                    C1747LDa c1747LDa = (C1747LDa) this.A03;
                    EnumC4239MHo enumC4239MHo = EnumC4239MHo.PICK_LOCK_IN_FINISHED;
                    C5333Mmd c5333Mmd = (C5333Mmd) this.A02;
                    int iOrdinal = mci.ordinal();
                    if (iOrdinal == 0) {
                        enumC4226MHb = EnumC4226MHb.COMPLETED;
                        num = null;
                    } else if (iOrdinal != 6) {
                        enumC4226MHb = EnumC4226MHb.CANCELED;
                        switch (iOrdinal) {
                            case TonePalette.NEUTRAL /* 1 */:
                                num = 0Rv.A07;
                                break;
                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                num = 0Rv.A01;
                                break;
                            case 3:
                                num = 0Rv.A0u;
                                break;
                            case 4:
                                num = 0Rv.A0C;
                                break;
                            case 5:
                                num = 0Rv.A1G;
                                break;
                            default:
                                throw 18k.A1A();
                        }
                    } else {
                        enumC4226MHb = EnumC4226MHb.FAILED;
                        num = 0Rv.A0Y;
                    }
                    C1747LDa.A05(enumC4226MHb, enumC4239MHo, (MHW) this.A01, c1747LDa, c5333Mmd, num, this.A04, null);
                }
                break;
            case 4:
                InterfaceC7004NbZ interfaceC7004NbZ = (InterfaceC7004NbZ) obj;
                csz.A0q(interfaceC7004NbZ, 0);
                C4718MaV c4718MaV = (C4718MaV) this.A03;
                C6209N6n c6209N6n = c4718MaV.A03;
                if (c6209N6n == null) {
                    String str2 = this.A04;
                    C5168Mi7 c5168Mi7 = (C5168Mi7) this.A00;
                    Function1 function1 = c4718MaV.A08;
                    C1653L8u c1653L8u = new C1653L8u();
                    C1654L8v c1654L8v = (C1654L8v) this.A02;
                    Function0 function0 = c4718MaV.A06;
                    18m.A1C(str2, c5168Mi7, function1);
                    csz.A0j(function0);
                    c6209N6n = new C6209N6n();
                    c6209N6n.A06 = function1;
                    c6209N6n.A02 = c1653L8u;
                    c6209N6n.A01 = c1654L8v;
                    c6209N6n.A05 = function0;
                    1Vl r2 = new 1Vl();
                    c6209N6n.A03 = r2;
                    c6209N6n.A08 = 002.A0q(c5168Mi7.A01, 48);
                    c6209N6n.A09 = c5168Mi7.A0E;
                    c6209N6n.A00 = interfaceC7004NbZ;
                    if (c5168Mi7.A0C) {
                        MOX mox = new MOX();
                        mox.A02 = str2;
                        mox.A00 = c5168Mi7;
                        mox.A01 = null;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r2.addLast(mox);
                    }
                    Window windowDYt = c6209N6n.A00.DYt();
                    if (windowDYt != null && (decorView = windowDYt.getDecorView()) != null && (c6209N6n.A08 || c6209N6n.A09)) {
                        InterfaceC7004NbZ interfaceC7004NbZ2 = c6209N6n.A00;
                        LCX lcx = new LCX(decorView, interfaceC7004NbZ2 instanceof NT3 ? (NT3) interfaceC7004NbZ2 : null, c6209N6n);
                        08T.A00(decorView, lcx);
                        0R4.A01(decorView, lcx);
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c4718MaV.A03 = c6209N6n;
                    c4718MaV.A05.invoke();
                }
                02y[] r4 = 4HW.A1b(c4718MaV.A01, new C6055N0d(interfaceC7004NbZ), 02y.A00(AbstractC4987Mew.A00, c6209N6n.A02));
                Function1 function2 = (Function1) this.A01;
                Fuk fuk = c4718MaV.A09;
                C6209N6n c6209N6nA00 = C4718MaV.A00(c4718MaV);
                csz.A0n(fuk);
                csz.A0o(function2);
                C2813Liz c2813Liz = new C2813Liz();
                c2813Liz.A02 = fuk;
                c2813Liz.A01 = function2;
                c2813Liz.A00 = c6209N6nA00;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return AbstractC1601L6u.A0Y(c2813Liz, r4);
            default:
                String strA0u = ANR.A0u(obj);
                AoM aoMA00 = AoL.A00(0Rv.A0M);
                AbstractC4953MeN.A01(aoMA00, this.A04);
                C3635LwH c3635LwH = (C3635LwH) this.A03;
                float[] fArr = C3635LwH.A0E;
                aoMA00.A09("entity_type", c3635LwH.A02.name());
                N6L n6l = (N6L) this.A02;
                String str3 = n6l.A0F;
                if (str3 != null) {
                    aoMA00.A09("post_id", str3);
                }
                N6L.A00(aoMA00, n6l);
                aoMA00.A05(c3635LwH.A01);
                aoMA00.A03();
                C5309Mm7 c5309Mm7 = (C5309Mm7) this.A01;
                if (c5309Mm7 != null) {
                    Iterator itA0i = Fv9.A0i(Hq8.class, c5309Mm7);
                    while (itA0i.hasNext() && !Fv9.A1X(Hq8.class, itA0i)) {
                    }
                }
                C5219Mjx c5219Mjx = C5219Mjx.A00;
                Context context = (Context) this.A00;
                InterfaceC6707NSb interfaceC6707NSb = c3635LwH.A00;
                if (c5309Mm7 == null) {
                    C5219Mjx.A00(context, interfaceC6707NSb, 0Rv.A0Y, strA0u);
                } else {
                    c5219Mjx.A01(context, interfaceC6707NSb, 0Rv.A0Y, strA0u, c5309Mm7);
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOT(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        super(1);
        this.$t = i;
        this.A04 = str;
        this.A03 = obj3;
        this.A02 = obj2;
        this.A01 = obj4;
        this.A00 = obj;
    }
}
