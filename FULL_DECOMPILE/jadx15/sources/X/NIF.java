package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NIF extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIF(int i, 5Bx r3) {
        super(2, r3);
        this.$t = i;
    }

    public static Lifecycle A00(Object obj, NIF nif) {
        04M.A01(obj);
        Lifecycle lifecycle = ((Fragment) nif.A01).getLifecycle();
        csz.A0a(lifecycle);
        return lifecycle;
    }

    public static LifecycleOwner A01(Object obj, NIF nif) {
        04M.A01(obj);
        return ((Fragment) nif.A01).getViewLifecycleOwner();
    }

    public static Object A02(Object obj, NIF nif) {
        04M.A01(obj);
        return nif.A01;
    }

    public static Object A03(Object obj, NIF nif, Scg scg, int i) {
        C6357NCg c6357NCg = new C6357NCg(obj, i);
        nif.A00 = 1;
        return scg.collect(c6357NCg, nif);
    }

    public static Object A04(Object obj, NIF nif, 4HU r4, int i) {
        C6357NCg c6357NCg = new C6357NCg(obj, i);
        nif.A00 = 1;
        return r4.collect(c6357NCg, nif);
    }

    public static NIF A05(Object obj, NIF nif, int i) {
        NIF nif2 = new NIF(obj, null, i);
        nif.A00 = 1;
        return nif2;
    }

    public static void A06(Object obj, 4sK r3, 5zU r4, int i) {
        1G9.A06(r3, new NIF(obj, null, i), r4);
    }

    public static void A07(Object obj, 5zU r3, int i) {
        1G9.A06(1Eu.A00, new NIF(obj, null, i), r3);
    }

    public final 5Bx create(Object obj, 5Bx r5) {
        int i;
        Object obj2;
        int i2;
        switch (this.$t) {
            case 0:
                obj2 = this.A01;
                i2 = 0;
                return new NIF(obj2, r5, i2);
            case TonePalette.NEUTRAL /* 1 */:
                obj2 = this.A01;
                i2 = 1;
                return new NIF(obj2, r5, i2);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj2 = this.A01;
                i2 = 2;
                return new NIF(obj2, r5, i2);
            case 3:
                obj2 = this.A01;
                i2 = 3;
                return new NIF(obj2, r5, i2);
            case 4:
                obj2 = this.A01;
                i2 = 4;
                return new NIF(obj2, r5, i2);
            case 5:
                obj2 = this.A01;
                i2 = 5;
                return new NIF(obj2, r5, i2);
            case 6:
                obj2 = this.A01;
                i2 = 6;
                return new NIF(obj2, r5, i2);
            case 7:
                obj2 = this.A01;
                i2 = 7;
                return new NIF(obj2, r5, i2);
            case 8:
                obj2 = this.A01;
                i2 = 8;
                return new NIF(obj2, r5, i2);
            case 9:
                obj2 = this.A01;
                i2 = 9;
                return new NIF(obj2, r5, i2);
            case 10:
                obj2 = this.A01;
                i2 = 10;
                return new NIF(obj2, r5, i2);
            case 11:
                obj2 = this.A01;
                i2 = 11;
                return new NIF(obj2, r5, i2);
            case 12:
                obj2 = this.A01;
                i2 = 12;
                return new NIF(obj2, r5, i2);
            case 13:
                obj2 = this.A01;
                i2 = 13;
                return new NIF(obj2, r5, i2);
            case 14:
                obj2 = this.A01;
                i2 = 14;
                return new NIF(obj2, r5, i2);
            case 15:
                obj2 = this.A01;
                i2 = 15;
                return new NIF(obj2, r5, i2);
            case 16:
                obj2 = this.A01;
                i2 = 16;
                return new NIF(obj2, r5, i2);
            case 17:
                obj2 = this.A01;
                i2 = 17;
                return new NIF(obj2, r5, i2);
            case 18:
                obj2 = this.A01;
                i2 = 18;
                return new NIF(obj2, r5, i2);
            case 19:
                obj2 = this.A01;
                i2 = 19;
                return new NIF(obj2, r5, i2);
            case 20:
                obj2 = this.A01;
                i2 = 20;
                return new NIF(obj2, r5, i2);
            case 21:
                i = 21;
                break;
            case 22:
                obj2 = this.A01;
                i2 = 22;
                return new NIF(obj2, r5, i2);
            case 23:
                obj2 = this.A01;
                i2 = 23;
                return new NIF(obj2, r5, i2);
            case 24:
                obj2 = this.A01;
                i2 = 24;
                return new NIF(obj2, r5, i2);
            case 25:
                obj2 = this.A01;
                i2 = 25;
                return new NIF(obj2, r5, i2);
            case 26:
                obj2 = this.A01;
                i2 = 26;
                return new NIF(obj2, r5, i2);
            case 27:
                i = 27;
                break;
            case 28:
                obj2 = this.A01;
                i2 = 28;
                return new NIF(obj2, r5, i2);
            case 29:
                obj2 = this.A01;
                i2 = 29;
                return new NIF(obj2, r5, i2);
            case 30:
                obj2 = this.A01;
                i2 = 30;
                return new NIF(obj2, r5, i2);
            case 31:
                obj2 = this.A01;
                i2 = 31;
                return new NIF(obj2, r5, i2);
            case 32:
                obj2 = this.A01;
                i2 = 32;
                return new NIF(obj2, r5, i2);
            case 33:
                obj2 = this.A01;
                i2 = 33;
                return new NIF(obj2, r5, i2);
            case 34:
                obj2 = this.A01;
                i2 = 34;
                return new NIF(obj2, r5, i2);
            case 35:
                obj2 = this.A01;
                i2 = 35;
                return new NIF(obj2, r5, i2);
            case 36:
                obj2 = this.A01;
                i2 = 36;
                return new NIF(obj2, r5, i2);
            case 37:
                obj2 = this.A01;
                i2 = 37;
                return new NIF(obj2, r5, i2);
            case 38:
                obj2 = this.A01;
                i2 = 38;
                return new NIF(obj2, r5, i2);
            case 39:
                obj2 = this.A01;
                i2 = 39;
                return new NIF(obj2, r5, i2);
            case 40:
                obj2 = this.A01;
                i2 = 40;
                return new NIF(obj2, r5, i2);
            case 41:
                obj2 = this.A01;
                i2 = 41;
                return new NIF(obj2, r5, i2);
            case 42:
                obj2 = this.A01;
                i2 = 42;
                return new NIF(obj2, r5, i2);
            case 43:
                obj2 = this.A01;
                i2 = 43;
                return new NIF(obj2, r5, i2);
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                obj2 = this.A01;
                i2 = 44;
                return new NIF(obj2, r5, i2);
            case 45:
                obj2 = this.A01;
                i2 = 45;
                return new NIF(obj2, r5, i2);
            case 46:
                obj2 = this.A01;
                i2 = 46;
                return new NIF(obj2, r5, i2);
            case 47:
                obj2 = this.A01;
                i2 = 47;
                return new NIF(obj2, r5, i2);
            case 48:
                obj2 = this.A01;
                i2 = 48;
                return new NIF(obj2, r5, i2);
            case 49:
                obj2 = this.A01;
                i2 = 49;
                return new NIF(obj2, r5, i2);
            case 50:
                obj2 = this.A01;
                i2 = 50;
                return new NIF(obj2, r5, i2);
            case 51:
                obj2 = this.A01;
                i2 = 51;
                return new NIF(obj2, r5, i2);
            case 52:
                obj2 = this.A01;
                i2 = 52;
                return new NIF(obj2, r5, i2);
            case 53:
                obj2 = this.A01;
                i2 = 53;
                return new NIF(obj2, r5, i2);
            case 54:
                obj2 = this.A01;
                i2 = 54;
                return new NIF(obj2, r5, i2);
            case 55:
                obj2 = this.A01;
                i2 = 55;
                return new NIF(obj2, r5, i2);
            case 56:
                obj2 = this.A01;
                i2 = 56;
                return new NIF(obj2, r5, i2);
            case 57:
                obj2 = this.A01;
                i2 = 57;
                return new NIF(obj2, r5, i2);
            case 58:
                obj2 = this.A01;
                i2 = 58;
                return new NIF(obj2, r5, i2);
            case 59:
                i = 59;
                break;
            case 60:
                i = 60;
                break;
            case 61:
                obj2 = this.A01;
                i2 = 61;
                return new NIF(obj2, r5, i2);
            case 62:
                i = 62;
                break;
            case 63:
                obj2 = this.A01;
                i2 = 63;
                return new NIF(obj2, r5, i2);
            case 64:
                obj2 = this.A01;
                i2 = 64;
                return new NIF(obj2, r5, i2);
            case 65:
                obj2 = this.A01;
                i2 = 65;
                return new NIF(obj2, r5, i2);
            case 66:
                obj2 = this.A01;
                i2 = 66;
                return new NIF(obj2, r5, i2);
            case 67:
                obj2 = this.A01;
                i2 = 67;
                return new NIF(obj2, r5, i2);
            case 68:
                obj2 = this.A01;
                i2 = 68;
                return new NIF(obj2, r5, i2);
            case 69:
                obj2 = this.A01;
                i2 = 69;
                return new NIF(obj2, r5, i2);
            case 70:
                obj2 = this.A01;
                i2 = 70;
                return new NIF(obj2, r5, i2);
            case 71:
                obj2 = this.A01;
                i2 = 71;
                return new NIF(obj2, r5, i2);
            case 72:
                obj2 = this.A01;
                i2 = 72;
                return new NIF(obj2, r5, i2);
            case 73:
                obj2 = this.A01;
                i2 = 73;
                return new NIF(obj2, r5, i2);
            case 74:
                obj2 = this.A01;
                i2 = 74;
                return new NIF(obj2, r5, i2);
            case 75:
                obj2 = this.A01;
                i2 = 75;
                return new NIF(obj2, r5, i2);
            case 76:
                obj2 = this.A01;
                i2 = 76;
                return new NIF(obj2, r5, i2);
            case 77:
                obj2 = this.A01;
                i2 = 77;
                return new NIF(obj2, r5, i2);
            case 78:
                obj2 = this.A01;
                i2 = 78;
                return new NIF(obj2, r5, i2);
            case 79:
                obj2 = this.A01;
                i2 = 79;
                return new NIF(obj2, r5, i2);
            case 80:
                obj2 = this.A01;
                i2 = 80;
                return new NIF(obj2, r5, i2);
            case 81:
                obj2 = this.A01;
                i2 = 81;
                return new NIF(obj2, r5, i2);
            case 82:
                obj2 = this.A01;
                i2 = 82;
                return new NIF(obj2, r5, i2);
            case 83:
                obj2 = this.A01;
                i2 = 83;
                return new NIF(obj2, r5, i2);
            case 84:
                obj2 = this.A01;
                i2 = 84;
                return new NIF(obj2, r5, i2);
            case 85:
                obj2 = this.A01;
                i2 = 85;
                return new NIF(obj2, r5, i2);
            case 86:
                obj2 = this.A01;
                i2 = 86;
                return new NIF(obj2, r5, i2);
            case 87:
                obj2 = this.A01;
                i2 = 87;
                return new NIF(obj2, r5, i2);
            case 88:
                obj2 = this.A01;
                i2 = 88;
                return new NIF(obj2, r5, i2);
            case 89:
                obj2 = this.A01;
                i2 = 89;
                return new NIF(obj2, r5, i2);
            case 90:
                obj2 = this.A01;
                i2 = 90;
                return new NIF(obj2, r5, i2);
            case 91:
                obj2 = this.A01;
                i2 = 91;
                return new NIF(obj2, r5, i2);
            case 92:
                obj2 = this.A01;
                i2 = 92;
                return new NIF(obj2, r5, i2);
            default:
                obj2 = this.A01;
                i2 = 93;
                return new NIF(obj2, r5, i2);
        }
        NIF nif = new NIF(i, r5);
        nif.A01 = obj;
        return nif;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0004. Please report as an issue. */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Object obj3;
        int i;
        int i2;
        NIF nif;
        5Bx r5 = (5Bx) obj2;
        switch (this.$t) {
            case 0:
                obj3 = this.A01;
                i = 0;
                nif = new NIF(obj3, r5, i);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                obj3 = this.A01;
                i = 1;
                nif = new NIF(obj3, r5, i);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj3 = this.A01;
                i = 2;
                nif = new NIF(obj3, r5, i);
                break;
            case 3:
                obj3 = this.A01;
                i = 3;
                nif = new NIF(obj3, r5, i);
                break;
            case 4:
                obj3 = this.A01;
                i = 4;
                nif = new NIF(obj3, r5, i);
                break;
            case 5:
                obj3 = this.A01;
                i = 5;
                nif = new NIF(obj3, r5, i);
                break;
            case 6:
                obj3 = this.A01;
                i = 6;
                nif = new NIF(obj3, r5, i);
                break;
            case 7:
                obj3 = this.A01;
                i = 7;
                nif = new NIF(obj3, r5, i);
                break;
            case 8:
                obj3 = this.A01;
                i = 8;
                nif = new NIF(obj3, r5, i);
                break;
            case 9:
                obj3 = this.A01;
                i = 9;
                nif = new NIF(obj3, r5, i);
                break;
            case 10:
                obj3 = this.A01;
                i = 10;
                nif = new NIF(obj3, r5, i);
                break;
            case 11:
                obj3 = this.A01;
                i = 11;
                nif = new NIF(obj3, r5, i);
                break;
            case 12:
                obj3 = this.A01;
                i = 12;
                nif = new NIF(obj3, r5, i);
                break;
            case 13:
                obj3 = this.A01;
                i = 13;
                nif = new NIF(obj3, r5, i);
                break;
            case 14:
                obj3 = this.A01;
                i = 14;
                nif = new NIF(obj3, r5, i);
                break;
            case 15:
                obj3 = this.A01;
                i = 15;
                nif = new NIF(obj3, r5, i);
                break;
            case 16:
                obj3 = this.A01;
                i = 16;
                nif = new NIF(obj3, r5, i);
                break;
            case 17:
                obj3 = this.A01;
                i = 17;
                nif = new NIF(obj3, r5, i);
                break;
            case 18:
                obj3 = this.A01;
                i = 18;
                nif = new NIF(obj3, r5, i);
                break;
            case 19:
                obj3 = this.A01;
                i = 19;
                nif = new NIF(obj3, r5, i);
                break;
            case 20:
                obj3 = this.A01;
                i = 20;
                nif = new NIF(obj3, r5, i);
                break;
            case 21:
                i2 = 21;
                nif = new NIF(i2, r5);
                nif.A01 = obj;
                break;
            case 22:
                obj3 = this.A01;
                i = 22;
                nif = new NIF(obj3, r5, i);
                break;
            case 23:
                obj3 = this.A01;
                i = 23;
                nif = new NIF(obj3, r5, i);
                break;
            case 24:
                obj3 = this.A01;
                i = 24;
                nif = new NIF(obj3, r5, i);
                break;
            case 25:
                obj3 = this.A01;
                i = 25;
                nif = new NIF(obj3, r5, i);
                break;
            case 26:
                obj3 = this.A01;
                i = 26;
                nif = new NIF(obj3, r5, i);
                break;
            case 27:
                i2 = 27;
                nif = new NIF(i2, r5);
                nif.A01 = obj;
                break;
            case 28:
                obj3 = this.A01;
                i = 28;
                nif = new NIF(obj3, r5, i);
                break;
            case 29:
                obj3 = this.A01;
                i = 29;
                nif = new NIF(obj3, r5, i);
                break;
            case 30:
                obj3 = this.A01;
                i = 30;
                nif = new NIF(obj3, r5, i);
                break;
            case 31:
                obj3 = this.A01;
                i = 31;
                nif = new NIF(obj3, r5, i);
                break;
            case 32:
                obj3 = this.A01;
                i = 32;
                nif = new NIF(obj3, r5, i);
                break;
            case 33:
                obj3 = this.A01;
                i = 33;
                nif = new NIF(obj3, r5, i);
                break;
            case 34:
                obj3 = this.A01;
                i = 34;
                nif = new NIF(obj3, r5, i);
                break;
            case 35:
                obj3 = this.A01;
                i = 35;
                nif = new NIF(obj3, r5, i);
                break;
            case 36:
                obj3 = this.A01;
                i = 36;
                nif = new NIF(obj3, r5, i);
                break;
            case 37:
                obj3 = this.A01;
                i = 37;
                nif = new NIF(obj3, r5, i);
                break;
            case 38:
                obj3 = this.A01;
                i = 38;
                nif = new NIF(obj3, r5, i);
                break;
            case 39:
                obj3 = this.A01;
                i = 39;
                nif = new NIF(obj3, r5, i);
                break;
            case 40:
                obj3 = this.A01;
                i = 40;
                nif = new NIF(obj3, r5, i);
                break;
            case 41:
                obj3 = this.A01;
                i = 41;
                nif = new NIF(obj3, r5, i);
                break;
            case 42:
                obj3 = this.A01;
                i = 42;
                nif = new NIF(obj3, r5, i);
                break;
            case 43:
                obj3 = this.A01;
                i = 43;
                nif = new NIF(obj3, r5, i);
                break;
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                obj3 = this.A01;
                i = 44;
                nif = new NIF(obj3, r5, i);
                break;
            case 45:
                obj3 = this.A01;
                i = 45;
                nif = new NIF(obj3, r5, i);
                break;
            case 46:
                obj3 = this.A01;
                i = 46;
                nif = new NIF(obj3, r5, i);
                break;
            case 47:
                obj3 = this.A01;
                i = 47;
                nif = new NIF(obj3, r5, i);
                break;
            case 48:
                obj3 = this.A01;
                i = 48;
                nif = new NIF(obj3, r5, i);
                break;
            case 49:
                obj3 = this.A01;
                i = 49;
                nif = new NIF(obj3, r5, i);
                break;
            case 50:
                obj3 = this.A01;
                i = 50;
                nif = new NIF(obj3, r5, i);
                break;
            case 51:
                obj3 = this.A01;
                i = 51;
                nif = new NIF(obj3, r5, i);
                break;
            case 52:
                obj3 = this.A01;
                i = 52;
                nif = new NIF(obj3, r5, i);
                break;
            case 53:
                obj3 = this.A01;
                i = 53;
                nif = new NIF(obj3, r5, i);
                break;
            case 54:
                obj3 = this.A01;
                i = 54;
                nif = new NIF(obj3, r5, i);
                break;
            case 55:
                obj3 = this.A01;
                i = 55;
                nif = new NIF(obj3, r5, i);
                break;
            case 56:
                obj3 = this.A01;
                i = 56;
                nif = new NIF(obj3, r5, i);
                break;
            case 57:
                obj3 = this.A01;
                i = 57;
                nif = new NIF(obj3, r5, i);
                break;
            case 58:
                obj3 = this.A01;
                i = 58;
                nif = new NIF(obj3, r5, i);
                break;
            case 59:
                i2 = 59;
                nif = new NIF(i2, r5);
                nif.A01 = obj;
                break;
            case 60:
                i2 = 60;
                nif = new NIF(i2, r5);
                nif.A01 = obj;
                break;
            case 61:
                obj3 = this.A01;
                i = 61;
                nif = new NIF(obj3, r5, i);
                break;
            case 62:
                i2 = 62;
                nif = new NIF(i2, r5);
                nif.A01 = obj;
                break;
            case 63:
                obj3 = this.A01;
                i = 63;
                nif = new NIF(obj3, r5, i);
                break;
            case 64:
                obj3 = this.A01;
                i = 64;
                nif = new NIF(obj3, r5, i);
                break;
            case 65:
                obj3 = this.A01;
                i = 65;
                nif = new NIF(obj3, r5, i);
                break;
            case 66:
                obj3 = this.A01;
                i = 66;
                nif = new NIF(obj3, r5, i);
                break;
            case 67:
                obj3 = this.A01;
                i = 67;
                nif = new NIF(obj3, r5, i);
                break;
            case 68:
                obj3 = this.A01;
                i = 68;
                nif = new NIF(obj3, r5, i);
                break;
            case 69:
                obj3 = this.A01;
                i = 69;
                nif = new NIF(obj3, r5, i);
                break;
            case 70:
                obj3 = this.A01;
                i = 70;
                nif = new NIF(obj3, r5, i);
                break;
            case 71:
                obj3 = this.A01;
                i = 71;
                nif = new NIF(obj3, r5, i);
                break;
            case 72:
                obj3 = this.A01;
                i = 72;
                nif = new NIF(obj3, r5, i);
                break;
            case 73:
                obj3 = this.A01;
                i = 73;
                nif = new NIF(obj3, r5, i);
                break;
            case 74:
                obj3 = this.A01;
                i = 74;
                nif = new NIF(obj3, r5, i);
                break;
            case 75:
                obj3 = this.A01;
                i = 75;
                nif = new NIF(obj3, r5, i);
                break;
            case 76:
                obj3 = this.A01;
                i = 76;
                nif = new NIF(obj3, r5, i);
                break;
            case 77:
                obj3 = this.A01;
                i = 77;
                nif = new NIF(obj3, r5, i);
                break;
            case 78:
                obj3 = this.A01;
                i = 78;
                nif = new NIF(obj3, r5, i);
                break;
            case 79:
                obj3 = this.A01;
                i = 79;
                nif = new NIF(obj3, r5, i);
                break;
            case 80:
                obj3 = this.A01;
                i = 80;
                nif = new NIF(obj3, r5, i);
                break;
            case 81:
                obj3 = this.A01;
                i = 81;
                nif = new NIF(obj3, r5, i);
                break;
            case 82:
                obj3 = this.A01;
                i = 82;
                nif = new NIF(obj3, r5, i);
                break;
            case 83:
                obj3 = this.A01;
                i = 83;
                nif = new NIF(obj3, r5, i);
                break;
            case 84:
                obj3 = this.A01;
                i = 84;
                nif = new NIF(obj3, r5, i);
                break;
            case 85:
                obj3 = this.A01;
                i = 85;
                nif = new NIF(obj3, r5, i);
                break;
            case 86:
                obj3 = this.A01;
                i = 86;
                nif = new NIF(obj3, r5, i);
                break;
            case 87:
                obj3 = this.A01;
                i = 87;
                nif = new NIF(obj3, r5, i);
                break;
            case 88:
                obj3 = this.A01;
                i = 88;
                nif = new NIF(obj3, r5, i);
                break;
            case 89:
                obj3 = this.A01;
                i = 89;
                nif = new NIF(obj3, r5, i);
                break;
            case 90:
                obj3 = this.A01;
                i = 90;
                nif = new NIF(obj3, r5, i);
                break;
            case 91:
                obj3 = this.A01;
                i = 91;
                nif = new NIF(obj3, r5, i);
                break;
            case 92:
                obj3 = this.A01;
                i = 92;
                nif = new NIF(obj3, r5, i);
                break;
            default:
                obj3 = this.A01;
                i = 93;
                nif = new NIF(obj3, r5, i);
                break;
        }
        return nif.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:1000:0x13ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:192:0x0362 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:619:0x0c7b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:622:0x0c89 A[PHI: r4
      0x0c89: PHI (r4v98 java.lang.Object) = (r4v41 java.lang.Object), (r4v99 java.lang.Object) binds: [B:621:0x0c87, B:618:0x0c79] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:849:0x10a7 A[Catch: Exception -> 0x10dd, TryCatch #2 {Exception -> 0x10dd, blocks: (B:841:0x107f, B:842:0x1082, B:843:0x108c, B:845:0x1092, B:847:0x10a3, B:849:0x10a7, B:852:0x10ac, B:853:0x10b2, B:855:0x10c1, B:856:0x10c3, B:838:0x106e), top: B:1014:0x1061 }] */
    /* JADX WARN: Code duplicated, block: B:852:0x10ac A[Catch: Exception -> 0x10dd, TryCatch #2 {Exception -> 0x10dd, blocks: (B:841:0x107f, B:842:0x1082, B:843:0x108c, B:845:0x1092, B:847:0x10a3, B:849:0x10a7, B:852:0x10ac, B:853:0x10b2, B:855:0x10c1, B:856:0x10c3, B:838:0x106e), top: B:1014:0x1061 }] */
    /* JADX WARN: Code duplicated, block: B:855:0x10c1 A[Catch: Exception -> 0x10dd, TryCatch #2 {Exception -> 0x10dd, blocks: (B:841:0x107f, B:842:0x1082, B:843:0x108c, B:845:0x1092, B:847:0x10a3, B:849:0x10a7, B:852:0x10ac, B:853:0x10b2, B:855:0x10c1, B:856:0x10c3, B:838:0x106e), top: B:1014:0x1061 }] */
    /* JADX WARN: Code duplicated, block: B:915:0x11de  */
    /* JADX WARN: Code duplicated, block: B:919:0x11ee A[Catch: Exception -> 0x1225, LOOP:12: B:917:0x11e8->B:919:0x11ee, LOOP_END, TryCatch #6 {Exception -> 0x1225, blocks: (B:901:0x11a8, B:902:0x11ab, B:904:0x11af, B:913:0x11ce, B:916:0x11e0, B:917:0x11e8, B:919:0x11ee, B:920:0x11ff, B:921:0x1207, B:908:0x11b8, B:912:0x11cc, B:911:0x11c9, B:898:0x1197), top: B:1021:0x1171 }] */
    /* JADX WARN: Code duplicated, block: B:954:0x12b5  */
    /* JADX WARN: Code duplicated, block: B:958:0x12c5 A[Catch: Exception -> 0x13f0, LOOP:16: B:956:0x12bf->B:958:0x12c5, LOOP_END, TryCatch #0 {Exception -> 0x13f0, blocks: (B:940:0x127f, B:941:0x1282, B:943:0x1286, B:952:0x12a5, B:955:0x12b7, B:956:0x12bf, B:958:0x12c5, B:959:0x12d6, B:960:0x12de, B:962:0x1302, B:947:0x128f, B:951:0x12a3, B:950:0x12a0, B:937:0x126e), top: B:1011:0x1266 }] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v17 java.lang.Object, still in use, count: 2, list:
          (r4v17 java.lang.Object) from 0x10a3: PHI (r4 I:??) = (r4v14 java.lang.Object), (r4v17 java.lang.Object) binds: [B:851:0x10aa, B:1045:0x10a3] A[DONT_GENERATE, DONT_INLINE]
          (r4v17 java.lang.Object) from 0x1097: CHECK_CAST (X.MPC) (r4v17 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r49) {
        /*
            Method dump skipped, instruction units count: 5354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NIF.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIF(Object obj, 5Bx r3, int i) {
        super(2, r3);
        this.$t = i;
        this.A01 = obj;
    }
}
