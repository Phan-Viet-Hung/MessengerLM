package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.presence.status.viewer.StatusViewerBottomSheetFragment;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NIB extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIB(C5843MwR c5843MwR, StatusViewerBottomSheetFragment statusViewerBottomSheetFragment, 5Bx r4, int i) {
        super(2, r4);
        this.$t = i;
        if (84 - i != 0) {
            this.A01 = statusViewerBottomSheetFragment;
            this.A02 = c5843MwR;
        } else {
            this.A02 = c5843MwR;
            this.A01 = statusViewerBottomSheetFragment;
        }
    }

    public static Object A00(Object obj, NIB nib) {
        04M.A01(obj);
        return nib.A02;
    }

    public static Object A01(Object obj, NIB nib, 4HU r5, int i) {
        C6367NCr c6367NCr = new C6367NCr(obj, i);
        nib.A01 = null;
        nib.A00 = 1;
        return r5.collect(c6367NCr, nib);
    }

    public static NIB A02(Object obj, 5Bx r2, int i) {
        return new NIB(obj, r2, i);
    }

    public static void A03(Object obj, Object obj2, 5zU r4, int i) {
        1G9.A06(1Eu.A00, new NIB(obj, obj2, (5Bx) null, i), r4);
    }

    public final 5Bx create(Object obj, 5Bx r6) {
        Object obj2;
        int i;
        Object obj3;
        Object obj4;
        int i2;
        Object obj5;
        int i3;
        Object obj6;
        int i4;
        Object obj7;
        Object obj8;
        int i5;
        switch (this.$t) {
            case 0:
                obj2 = this.A02;
                i = 0;
                NIB nibA02 = A02(obj2, r6, i);
                nibA02.A01 = obj;
                return nibA02;
            case TonePalette.NEUTRAL /* 1 */:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 1;
                return new NIB(obj3, obj4, r6, i2);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 2;
                return new NIB(obj3, obj4, r6, i2);
            case 3:
                obj2 = this.A02;
                i = 3;
                NIB nibA03 = A02(obj2, r6, i);
                nibA03.A01 = obj;
                return nibA03;
            case 4:
                obj2 = this.A02;
                i = 4;
                NIB nibA04 = A02(obj2, r6, i);
                nibA04.A01 = obj;
                return nibA04;
            case 5:
                obj2 = this.A02;
                i = 5;
                NIB nibA05 = A02(obj2, r6, i);
                nibA05.A01 = obj;
                return nibA05;
            case 6:
                obj2 = this.A02;
                i = 6;
                NIB nibA06 = A02(obj2, r6, i);
                nibA06.A01 = obj;
                return nibA06;
            case 7:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 7;
                return new NIB(obj8, obj7, r6, i5);
            case 8:
                obj2 = this.A02;
                i = 8;
                NIB nibA07 = A02(obj2, r6, i);
                nibA07.A01 = obj;
                return nibA07;
            case 9:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 9;
                return new NIB(obj8, obj7, r6, i5);
            case 10:
                obj2 = this.A02;
                i = 10;
                NIB nibA08 = A02(obj2, r6, i);
                nibA08.A01 = obj;
                return nibA08;
            case 11:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 11;
                return new NIB(obj8, obj7, r6, i5);
            case 12:
                obj2 = this.A02;
                i = 12;
                NIB nibA09 = A02(obj2, r6, i);
                nibA09.A01 = obj;
                return nibA09;
            case 13:
                obj2 = this.A02;
                i = 13;
                NIB nibA010 = A02(obj2, r6, i);
                nibA010.A01 = obj;
                return nibA010;
            case 14:
                obj2 = this.A02;
                i = 14;
                NIB nibA011 = A02(obj2, r6, i);
                nibA011.A01 = obj;
                return nibA011;
            case 15:
                obj2 = this.A02;
                i = 15;
                NIB nibA012 = A02(obj2, r6, i);
                nibA012.A01 = obj;
                return nibA012;
            case 16:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 16;
                return new NIB(obj8, obj7, r6, i5);
            case 17:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 17;
                return new NIB(obj8, obj7, r6, i5);
            case 18:
                obj2 = this.A02;
                i = 18;
                NIB nibA013 = A02(obj2, r6, i);
                nibA013.A01 = obj;
                return nibA013;
            case 19:
                obj5 = this.A02;
                i3 = 19;
                return A02(obj5, r6, i3);
            case 20:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 20;
                return new NIB(obj8, obj7, r6, i5);
            case 21:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 21;
                return new NIB(obj8, obj7, r6, i5);
            case 22:
                obj2 = this.A02;
                i = 22;
                NIB nibA014 = A02(obj2, r6, i);
                nibA014.A01 = obj;
                return nibA014;
            case 23:
                obj2 = this.A02;
                i = 23;
                NIB nibA015 = A02(obj2, r6, i);
                nibA015.A01 = obj;
                return nibA015;
            case 24:
                obj5 = this.A02;
                i3 = 24;
                return A02(obj5, r6, i3);
            case 25:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 25;
                return new NIB(obj3, obj4, r6, i2);
            case 26:
                obj2 = this.A02;
                i = 26;
                NIB nibA016 = A02(obj2, r6, i);
                nibA016.A01 = obj;
                return nibA016;
            case 27:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 27;
                return new NIB(obj3, obj4, r6, i2);
            case 28:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 28;
                return new NIB(obj3, obj4, r6, i2);
            case 29:
                obj5 = this.A02;
                i3 = 29;
                return A02(obj5, r6, i3);
            case 30:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 30;
                return new NIB(obj3, obj4, r6, i2);
            case 31:
                obj2 = this.A02;
                i = 31;
                NIB nibA017 = A02(obj2, r6, i);
                nibA017.A01 = obj;
                return nibA017;
            case 32:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 32;
                return new NIB(obj3, obj4, r6, i2);
            case 33:
                obj5 = this.A02;
                i3 = 33;
                return A02(obj5, r6, i3);
            case 34:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 34;
                return new NIB(obj8, obj7, r6, i5);
            case 35:
                obj2 = this.A02;
                i = 35;
                NIB nibA018 = A02(obj2, r6, i);
                nibA018.A01 = obj;
                return nibA018;
            case 36:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 36;
                return new NIB(obj3, obj4, r6, i2);
            case 37:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 37;
                return new NIB(obj3, obj4, r6, i2);
            case 38:
                obj2 = this.A02;
                i = 38;
                NIB nibA019 = A02(obj2, r6, i);
                nibA019.A01 = obj;
                return nibA019;
            case 39:
                obj2 = this.A02;
                i = 39;
                NIB nibA0110 = A02(obj2, r6, i);
                nibA0110.A01 = obj;
                return nibA0110;
            case 40:
                obj2 = this.A02;
                i = 40;
                NIB nibA0111 = A02(obj2, r6, i);
                nibA0111.A01 = obj;
                return nibA0111;
            case 41:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 41;
                return new NIB(obj8, obj7, r6, i5);
            case 42:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 42;
                return new NIB(obj8, obj7, r6, i5);
            case 43:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 43;
                return new NIB(obj8, obj7, r6, i5);
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                obj6 = this.A01;
                i4 = 44;
                NIB nib = new NIB(r6, obj6, i4);
                nib.A02 = obj;
                return nib;
            case 45:
                obj2 = this.A02;
                i = 45;
                NIB nibA0112 = A02(obj2, r6, i);
                nibA0112.A01 = obj;
                return nibA0112;
            case 46:
                obj2 = this.A02;
                i = 46;
                NIB nibA0113 = A02(obj2, r6, i);
                nibA0113.A01 = obj;
                return nibA0113;
            case 47:
                obj2 = this.A02;
                i = 47;
                NIB nibA0114 = A02(obj2, r6, i);
                nibA0114.A01 = obj;
                return nibA0114;
            case 48:
                obj2 = this.A02;
                i = 48;
                NIB nibA0115 = A02(obj2, r6, i);
                nibA0115.A01 = obj;
                return nibA0115;
            case 49:
                obj2 = this.A02;
                i = 49;
                NIB nibA0116 = A02(obj2, r6, i);
                nibA0116.A01 = obj;
                return nibA0116;
            case 50:
                obj2 = this.A02;
                i = 50;
                NIB nibA0117 = A02(obj2, r6, i);
                nibA0117.A01 = obj;
                return nibA0117;
            case 51:
                obj2 = this.A02;
                i = 51;
                NIB nibA0118 = A02(obj2, r6, i);
                nibA0118.A01 = obj;
                return nibA0118;
            case 52:
                obj6 = this.A01;
                i4 = 52;
                NIB nib2 = new NIB(r6, obj6, i4);
                nib2.A02 = obj;
                return nib2;
            case 53:
                obj2 = this.A02;
                i = 53;
                NIB nibA0119 = A02(obj2, r6, i);
                nibA0119.A01 = obj;
                return nibA0119;
            case 54:
                obj2 = this.A02;
                i = 54;
                NIB nibA01110 = A02(obj2, r6, i);
                nibA01110.A01 = obj;
                return nibA01110;
            case 55:
                obj2 = this.A02;
                i = 55;
                NIB nibA01111 = A02(obj2, r6, i);
                nibA01111.A01 = obj;
                return nibA01111;
            case 56:
                obj6 = this.A01;
                i4 = 56;
                NIB nib3 = new NIB(r6, obj6, i4);
                nib3.A02 = obj;
                return nib3;
            case 57:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 57;
                return new NIB(obj8, obj7, r6, i5);
            case 58:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 58;
                return new NIB(obj8, obj7, r6, i5);
            case 59:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 59;
                return new NIB(obj8, obj7, r6, i5);
            case 60:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 60;
                return new NIB(obj3, obj4, r6, i2);
            case 61:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 61;
                return new NIB(obj8, obj7, r6, i5);
            case 62:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 62;
                return new NIB(obj8, obj7, r6, i5);
            case 63:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 63;
                return new NIB(obj3, obj4, r6, i2);
            case 64:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 64;
                return new NIB(obj3, obj4, r6, i2);
            case 65:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 65;
                return new NIB(obj3, obj4, r6, i2);
            case 66:
                obj5 = this.A02;
                i3 = 66;
                return A02(obj5, r6, i3);
            case 67:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 67;
                return new NIB(obj8, obj7, r6, i5);
            case 68:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 68;
                return new NIB(obj8, obj7, r6, i5);
            case 69:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 69;
                return new NIB(obj8, obj7, r6, i5);
            case 70:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 70;
                return new NIB(obj8, obj7, r6, i5);
            case 71:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 71;
                return new NIB(obj3, obj4, r6, i2);
            case 72:
                obj5 = this.A02;
                i3 = 72;
                return A02(obj5, r6, i3);
            case 73:
                obj5 = this.A02;
                i3 = 73;
                return A02(obj5, r6, i3);
            case 74:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 74;
                return new NIB(obj8, obj7, r6, i5);
            case 75:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 75;
                return new NIB(obj3, obj4, r6, i2);
            case 76:
                obj3 = this.A01;
                obj4 = this.A02;
                i2 = 76;
                return new NIB(obj3, obj4, r6, i2);
            case 77:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 77;
                return new NIB(obj8, obj7, r6, i5);
            case 78:
                obj2 = this.A02;
                i = 78;
                NIB nibA01112 = A02(obj2, r6, i);
                nibA01112.A01 = obj;
                return nibA01112;
            case 79:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 79;
                return new NIB(obj8, obj7, r6, i5);
            case 80:
                obj2 = this.A02;
                i = 80;
                NIB nibA01113 = A02(obj2, r6, i);
                nibA01113.A01 = obj;
                return nibA01113;
            case 81:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 81;
                return new NIB(obj8, obj7, r6, i5);
            case 82:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 82;
                return new NIB(obj8, obj7, r6, i5);
            case 83:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 83;
                return new NIB(obj8, obj7, r6, i5);
            case 84:
                return new NIB((C5843MwR) this.A02, (StatusViewerBottomSheetFragment) this.A01, r6, 84);
            case 85:
                return new NIB((C5843MwR) this.A02, (StatusViewerBottomSheetFragment) this.A01, r6, 85);
            default:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 86;
                return new NIB(obj8, obj7, r6, i5);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0V2 */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws 0S4, 0Up, 0V2 {
        5Bx r4;
        Object obj3;
        int i;
        NIB nibA02;
        switch (this.$t) {
            case 0:
                18k.A1C(obj2, (Object) null, this).invokeSuspend(Unit.INSTANCE);
                throw 0S4.createAndThrow();
            case 19:
                r4 = (5Bx) obj2;
                obj3 = this.A02;
                i = 19;
                break;
            case 24:
                r4 = (5Bx) obj2;
                obj3 = this.A02;
                i = 24;
                break;
            case 29:
                r4 = (5Bx) obj2;
                obj3 = this.A02;
                i = 29;
                break;
            case 33:
                r4 = (5Bx) obj2;
                obj3 = this.A02;
                i = 33;
                break;
            case 66:
                r4 = (5Bx) obj2;
                obj3 = this.A02;
                i = 66;
                break;
            case 72:
                r4 = (5Bx) obj2;
                obj3 = this.A02;
                i = 72;
                break;
            case 73:
                r4 = (5Bx) obj2;
                obj3 = this.A02;
                i = 73;
                break;
            default:
                nibA02 = (NIB) 18k.A1C(obj2, obj, this);
                return nibA02.invokeSuspend(Unit.INSTANCE);
        }
        nibA02 = A02(obj3, r4, i);
        return nibA02.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0V2 */
    /* JADX WARN: Code duplicated, block: B:26:0x006c A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x006a -> B:23:0x004f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x0043
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r36) throws X.0S4, X.0Up, X.0V2 {
        /*
            Method dump skipped, instruction units count: 5724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NIB.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIB(Object obj, Object obj2, 5Bx r4, int i) {
        super(2, r4);
        this.$t = i;
        this.A02 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIB(5Bx r2, Object obj, int i) {
        super(2, r2);
        this.$t = i;
        this.A01 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIB(Object obj, 5Bx r3, int i) {
        super(2, r3);
        this.$t = i;
        this.A02 = obj;
    }
}
