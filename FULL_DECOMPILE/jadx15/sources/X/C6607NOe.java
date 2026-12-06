package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NOe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6607NOe extends Vuw implements Function1 {
    public final int $t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6607NOe(int i) {
        super(1);
        this.$t = i;
    }

    public static 1Rt A00(1Rt r2) {
        return 20Y.A0U(r2, new C6607NOe(28));
    }

    public static C6607NOe A01() {
        return new C6607NOe(30);
    }

    public static C6607NOe A02(int i) {
        return new C6607NOe(i);
    }

    public static void A03(2Vu r1, int i) {
        r1.A04(new C6607NOe(i));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        float fMax;
        List list;
        switch (this.$t) {
            case 0:
                1xS r5 = (1xS) obj;
                csz.A0n(r5);
                C4430MPf c4430MPf = (C4430MPf) r5.A01;
                return (c4430MPf != null ? 001.A0w("preset:", c4430MPf.A02) : 001.A0s(r5.A00, "glimmer:")).toString();
            case TonePalette.NEUTRAL /* 1 */:
                1xS r6 = (1xS) obj;
                csz.A0n(r6);
                return ((MPx) r6.A01).A04;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 7:
            case 11:
            case 12:
            case 17:
            case 22:
            case 23:
            case 38:
                return 001.A0M();
            case 3:
            case 4:
            case 5:
            case 6:
            case 8:
            case 21:
                return 001.A0L();
            case 9:
                return "";
            case 10:
            case 16:
            case 26:
            case 27:
            case 29:
            case 43:
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
            case 45:
            case 46:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 57:
            case 58:
                return Unit.INSTANCE;
            case 13:
                MNZ mnz = (MNZ) obj;
                if (mnz == null || (list = mnz.A01) == null) {
                    return null;
                }
                ArrayList arrayListA02 = 39B.A02(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    18l.A1P(mnz, it.next(), arrayListA02);
                }
                return arrayListA02;
            case 14:
                csz.A0n(obj);
                return obj;
            case 15:
                ((Number) obj).doubleValue();
                return Unit.INSTANCE;
            case 18:
                csz.A0n(obj);
                return obj;
            case 19:
            case 34:
            case 36:
            case 39:
            case 61:
                return Fv3.A0t(001.A1V(obj));
            case 20:
                MC7 mc7 = (MC7) obj;
                csz.A0n(mc7);
                return mc7.name();
            case 24:
                C5142Mhh c5142Mhh = (C5142Mhh) obj;
                csz.A0n(c5142Mhh);
                return Boolean.valueOf(c5142Mhh.A00 instanceof M7A);
            case 25:
                C5142Mhh c5142Mhh2 = (C5142Mhh) obj;
                csz.A0n(c5142Mhh2);
                return Boolean.valueOf(c5142Mhh2.A05);
            case 28:
                1R2 r7 = (1R2) obj;
                csz.A0q(r7, 0);
                r7.A01().getParent().requestDisallowInterceptTouchEvent(true);
                return false;
            case 30:
                InterfaceC6716NSk interfaceC6716NSk = (InterfaceC6716NSk) obj;
                csz.A0n(interfaceC6716NSk);
                interfaceC6716NSk.ErJ();
                return Unit.INSTANCE;
            case 31:
                1Rt r8 = (1Rt) obj;
                csz.A0q(r8, 0);
                return new C3291Lqh(r8, C6214N6s.A00, false);
            case 32:
                NRA nra = (NRA) obj;
                csz.A0n(nra);
                if (nra instanceof N1D) {
                    N1D n1d = (N1D) nra;
                    fMax = Math.max(n1d.A01, n1d.A00);
                } else {
                    fMax = 0.0f;
                }
                return Float.valueOf(fMax);
            case 33:
                C4760MbC c4760MbC = (C4760MbC) obj;
                csz.A0n(c4760MbC);
                return c4760MbC.A01;
            case 35:
                AbstractC1601L6u.A0u(C3509LuD.A03).A03();
                return Unit.INSTANCE;
            case 37:
                1xS r9 = (1xS) obj;
                csz.A0n(r9);
                C5152Mhr c5152Mhr = ((N6F) r9.A01).A06;
                String str = c5152Mhr.A05;
                return Integer.valueOf(str != null ? str.hashCode() : c5152Mhr.hashCode());
            case 40:
                AoM aoMA0u = AbstractC1601L6u.A0u(0Rv.A05);
                aoMA0u.A08("quiz_cover");
                aoMA0u.A03();
                return Unit.INSTANCE;
            case 41:
                AoM aoMA0u2 = AbstractC1601L6u.A0u(0Rv.A05);
                aoMA0u2.A08("quiz_host");
                aoMA0u2.A03();
                return Unit.INSTANCE;
            case 42:
                AoM aoMA0u3 = AbstractC1601L6u.A0u(0Rv.A05);
                aoMA0u3.A08("quiz_session");
                aoMA0u3.A03();
                return Unit.INSTANCE;
            case 48:
                4go r10 = (4go) obj;
                csz.A0n(r10);
                r10.A0C = true;
                r10.A0A = true;
                return Unit.INSTANCE;
            case 53:
                csz.A0n(obj);
                return Integer.valueOf(obj.hashCode());
            case 55:
                csz.A0n((Object) null);
                throw 0S4.createAndThrow();
            case 56:
                1xS r11 = (1xS) obj;
                csz.A0n(r11);
                return ((MQ9) r11.A01).A07;
            case 59:
                B1W b1w = (B1W) obj;
                csz.A0n(b1w);
                return 3C9.A0F("", b1w.A00().length());
            case 60:
                C4436MPl c4436MPl = (C4436MPl) obj;
                csz.A0n(c4436MPl);
                return c4436MPl.A03;
            case 62:
                B1W b1w2 = (B1W) obj;
                csz.A0n(b1w2);
                int i = ((5lX) b1w2.A02()).A00;
                int i2 = ((5lX) b1w2.A02()).A01;
                String strA0y = 18k.A0y(b1w2.A01(), 3);
                csz.A0f(strA0y);
                C4405MOg c4405MOg = new C4405MOg();
                c4405MOg.A01 = i;
                c4405MOg.A00 = i2;
                c4405MOg.A02 = strA0y;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4405MOg;
            case 63:
                csz.A0n(obj);
                return obj;
            case 64:
                NTA nta = (NTA) obj;
                csz.A0n(nta);
                return Integer.valueOf(nta.getId());
            case 65:
                csz.A0n(obj);
                return obj;
            case 66:
                return Dhj.A0i(Byte.valueOf(((Number) obj).byteValue()));
            case 67:
                return Dhj.A0i(Integer.valueOf(((Number) obj).byteValue() & 255));
            case 68:
                csz.A0n(obj);
                return null;
            case 69:
                csz.A0n(obj);
                return obj;
            case 70:
                csz.A0n(obj);
                return obj;
            default:
                return null;
        }
    }
}
