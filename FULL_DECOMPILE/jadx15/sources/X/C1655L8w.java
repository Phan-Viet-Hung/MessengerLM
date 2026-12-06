package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.L8w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1655L8w extends Vuw implements Function0 {
    public final int $t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1655L8w(int i) {
        super(0);
        this.$t = i;
    }

    public static 2np A00(2Gk r1, int i) {
        2np r0 = 2nn.A00(r1, new C1655L8w(i));
        r1.A07();
        return r0;
    }

    public static C1655L8w A01(int i) {
        return new C1655L8w(i);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 4:
            case 5:
            case 6:
            case 9:
            case 15:
            case 17:
            case 20:
            case 25:
            case 26:
            case 28:
            case 40:
            case 47:
            case 82:
                return 001.A0L();
            case 3:
                return new float[]{0.0f, 0.8f, 0.87f, 0.93f, 1.0f};
            case 7:
                return "on-key-event-listener";
            case 8:
            case 13:
            case 29:
            case 30:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 39:
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
            case 45:
            case 49:
            case 50:
            case 51:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 72:
            case 74:
            case 75:
            case 78:
            case 81:
            case 85:
            case 91:
            case 92:
            case 98:
                return Unit.INSTANCE;
            case 10:
                return 7Bs.A13();
            case 11:
                return "soccer refresh lifecycle";
            case 12:
                return "TextLayoutListener";
            case 14:
                List listA00 = MUA.A00();
                csz.A0n(listA00);
                C4303MKa c4303MKa = new C4303MKa();
                c4303MKa.A00 = listA00;
                c4303MKa.A01 = 4HW.A18();
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4303MKa;
            case 16:
                List listA01 = MUA.A00();
                csz.A0n(listA01);
                C4303MKa c4303MKa2 = new C4303MKa();
                c4303MKa2.A00 = listA01;
                c4303MKa2.A01 = 4HW.A18();
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4303MKa2;
            case 18:
                return 50L;
            case 19:
            case 22:
            case 23:
            case 71:
            case 93:
            case 101:
                return null;
            case 21:
                return QJa.A00;
            case 24:
            case 83:
            case 99:
                return 001.A07();
            case 27:
            case 87:
            case 94:
            case 96:
            case 97:
                return 18l.A0X();
            case 31:
                return "LinearGradientComponent";
            case 38:
                return 1;
            case 41:
                return "IMPLEMENTATION";
            case 42:
                return "NOOP";
            case 43:
                return 1EX.A08();
            case 46:
                0V3 r0 = MW5.A02;
                return Dhh.A10(1EX.A00(), new 1Eg((5Jf) null));
            case 48:
                return new C3900M3q();
            case 52:
                return new C3905M3v();
            case 53:
                return new M42();
            case 64:
                return new C3908M3y();
            case 65:
            case 66:
            case 68:
                return new M46();
            case 67:
                return new M44();
            case 69:
                return new C3909M3z();
            case 70:
                return QJb.A18(3OA.A02, 4);
            case 73:
                return C5735Muh.A00;
            case 76:
                ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                AtomicInteger atomicInteger = new AtomicInteger(0);
                C4817Mc9 c4817Mc9 = new C4817Mc9();
                c4817Mc9.A00 = "";
                c4817Mc9.A02 = "";
                c4817Mc9.A05 = false;
                c4817Mc9.A03 = concurrentLinkedQueue;
                c4817Mc9.A01 = "";
                c4817Mc9.A04 = atomicInteger;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4817Mc9;
            case 77:
                C4738Maq c4738Maq = new C4738Maq();
                c4738Maq.A00 = "";
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4738Maq;
            case 79:
            case 89:
                return 001.A0M();
            case 80:
                return new H2J();
            case 84:
                return new XLx();
            case 86:
            case 95:
                return "";
            case 88:
                return new 62i();
            case 90:
                return new 1PX(18l.A0X());
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                return ANR.A0i();
            default:
                return null;
        }
    }
}
