package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.silverstone.deeplink.FbMuseHsdpFacepileActivity;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NIA extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIA(5Bx r2, 1G5 r3) {
        super(2, r2);
        this.$t = 15;
        this.A01 = r3;
    }

    public static Object A00(Object obj, NIA nia) {
        04M.A01(obj);
        return nia.A02;
    }

    public static NIA A01(Object obj, Object obj2, 5Bx r3, int i) {
        return new NIA(obj, obj2, r3, i);
    }

    public static void A02(Object obj, Object obj2, 5zU r4, int i) {
        1G9.A06(1Eu.A00, new NIA(obj, obj2, (5Bx) null, i), r4);
    }

    public final 5Bx create(Object obj, 5Bx r6) {
        Object obj2;
        int i;
        Object obj3;
        int i2;
        Object obj4;
        Object obj5;
        int i3;
        5TU r2;
        2Vu r1;
        int i4;
        Object obj6;
        Object obj7;
        int i5;
        switch (this.$t) {
            case 0:
                obj3 = this.A02;
                i2 = 0;
                return new NIA(obj3, r6, i2);
            case TonePalette.NEUTRAL /* 1 */:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 1;
                return A01(obj4, obj5, r6, i3);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 2;
                return A01(obj7, obj6, r6, i5);
            case 3:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 3;
                return A01(obj7, obj6, r6, i5);
            case 4:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 4;
                return A01(obj7, obj6, r6, i5);
            case 5:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 5;
                return A01(obj7, obj6, r6, i5);
            case 6:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 6;
                return A01(obj7, obj6, r6, i5);
            case 7:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 7;
                return A01(obj7, obj6, r6, i5);
            case 8:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 8;
                return A01(obj4, obj5, r6, i3);
            case 9:
                return new NIA((FbUserSession) this.A01, (FbMuseHsdpFacepileActivity) this.A02, r6, 9);
            case 10:
                return new NIA((FbUserSession) this.A01, (FbMuseHsdpFacepileActivity) this.A02, r6, 10);
            case 11:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 11;
                return A01(obj7, obj6, r6, i5);
            case 12:
                return new NIA((5TU) this.A01, (2Vu) this.A02, r6, 12);
            case 13:
                r2 = (5TU) this.A01;
                r1 = (2Vu) this.A02;
                i4 = 13;
                return new NIA(r2, r1, r6, i4);
            case 14:
                r2 = (5TU) this.A01;
                r1 = (2Vu) this.A02;
                i4 = 14;
                return new NIA(r2, r1, r6, i4);
            case 15:
                NIA nia = new NIA(r6, (1G5) this.A01);
                nia.A02 = obj;
                return nia;
            case 16:
                obj2 = this.A02;
                i = 16;
                NIA nia2 = new NIA(obj2, r6, i);
                nia2.A01 = obj;
                return nia2;
            case 17:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 17;
                return A01(obj4, obj5, r6, i3);
            case 18:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 18;
                return A01(obj7, obj6, r6, i5);
            case 19:
                obj2 = this.A02;
                i = 19;
                NIA nia3 = new NIA(obj2, r6, i);
                nia3.A01 = obj;
                return nia3;
            case 20:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 20;
                return A01(obj7, obj6, r6, i5);
            case 21:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 21;
                return A01(obj7, obj6, r6, i5);
            case 22:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 22;
                return A01(obj7, obj6, r6, i5);
            case 23:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 23;
                return A01(obj7, obj6, r6, i5);
            case 24:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 24;
                return A01(obj4, obj5, r6, i3);
            case 25:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 25;
                return A01(obj4, obj5, r6, i3);
            case 26:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 26;
                return A01(obj4, obj5, r6, i3);
            case 27:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 27;
                return A01(obj4, obj5, r6, i3);
            case 28:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 28;
                return A01(obj7, obj6, r6, i5);
            case 29:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 29;
                return A01(obj7, obj6, r6, i5);
            case 30:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 30;
                return A01(obj7, obj6, r6, i5);
            case 31:
                obj2 = this.A02;
                i = 31;
                NIA nia4 = new NIA(obj2, r6, i);
                nia4.A01 = obj;
                return nia4;
            case 32:
                obj2 = this.A02;
                i = 32;
                NIA nia5 = new NIA(obj2, r6, i);
                nia5.A01 = obj;
                return nia5;
            case 33:
                obj2 = this.A02;
                i = 33;
                NIA nia6 = new NIA(obj2, r6, i);
                nia6.A01 = obj;
                return nia6;
            case 34:
                obj2 = this.A02;
                i = 34;
                NIA nia7 = new NIA(obj2, r6, i);
                nia7.A01 = obj;
                return nia7;
            case 35:
                obj2 = this.A02;
                i = 35;
                NIA nia8 = new NIA(obj2, r6, i);
                nia8.A01 = obj;
                return nia8;
            case 36:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 36;
                return A01(obj7, obj6, r6, i5);
            case 37:
                obj3 = this.A02;
                i2 = 37;
                return new NIA(obj3, r6, i2);
            case 38:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 38;
                return A01(obj7, obj6, r6, i5);
            case 39:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 39;
                return A01(obj7, obj6, r6, i5);
            case 40:
                obj3 = this.A02;
                i2 = 40;
                return new NIA(obj3, r6, i2);
            case 41:
                obj3 = this.A02;
                i2 = 41;
                return new NIA(obj3, r6, i2);
            case 42:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 42;
                return A01(obj7, obj6, r6, i5);
            case 43:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 43;
                return A01(obj7, obj6, r6, i5);
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 44;
                return A01(obj7, obj6, r6, i5);
            case 45:
                obj2 = this.A02;
                i = 45;
                NIA nia9 = new NIA(obj2, r6, i);
                nia9.A01 = obj;
                return nia9;
            case 46:
                obj2 = this.A02;
                i = 46;
                NIA nia10 = new NIA(obj2, r6, i);
                nia10.A01 = obj;
                return nia10;
            case 47:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 47;
                return A01(obj4, obj5, r6, i3);
            case 48:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 48;
                return A01(obj4, obj5, r6, i3);
            case 49:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 49;
                return A01(obj4, obj5, r6, i3);
            case 50:
                obj2 = this.A02;
                i = 50;
                NIA nia11 = new NIA(obj2, r6, i);
                nia11.A01 = obj;
                return nia11;
            case 51:
                obj2 = this.A02;
                i = 51;
                NIA nia12 = new NIA(obj2, r6, i);
                nia12.A01 = obj;
                return nia12;
            case 52:
                obj2 = this.A02;
                i = 52;
                NIA nia13 = new NIA(obj2, r6, i);
                nia13.A01 = obj;
                return nia13;
            case 53:
                obj2 = this.A02;
                i = 53;
                NIA nia14 = new NIA(obj2, r6, i);
                nia14.A01 = obj;
                return nia14;
            case 54:
                obj2 = this.A02;
                i = 54;
                NIA nia15 = new NIA(obj2, r6, i);
                nia15.A01 = obj;
                return nia15;
            case 55:
                obj2 = this.A02;
                i = 55;
                NIA nia16 = new NIA(obj2, r6, i);
                nia16.A01 = obj;
                return nia16;
            case 56:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 56;
                return A01(obj7, obj6, r6, i5);
            case 57:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 57;
                return A01(obj7, obj6, r6, i5);
            case 58:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 58;
                return A01(obj7, obj6, r6, i5);
            case 59:
                obj2 = this.A02;
                i = 59;
                NIA nia17 = new NIA(obj2, r6, i);
                nia17.A01 = obj;
                return nia17;
            case 60:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 60;
                return A01(obj4, obj5, r6, i3);
            case 61:
                obj2 = this.A02;
                i = 61;
                NIA nia18 = new NIA(obj2, r6, i);
                nia18.A01 = obj;
                return nia18;
            case 62:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 62;
                return A01(obj7, obj6, r6, i5);
            case 63:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 63;
                return A01(obj7, obj6, r6, i5);
            case 64:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 64;
                return A01(obj7, obj6, r6, i5);
            case 65:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 65;
                return A01(obj7, obj6, r6, i5);
            case 66:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 66;
                return A01(obj7, obj6, r6, i5);
            case 67:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 67;
                return A01(obj7, obj6, r6, i5);
            case 68:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 68;
                return A01(obj7, obj6, r6, i5);
            case 69:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 69;
                return A01(obj7, obj6, r6, i5);
            case 70:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 70;
                return A01(obj7, obj6, r6, i5);
            case 71:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 71;
                return A01(obj7, obj6, r6, i5);
            case 72:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 72;
                return A01(obj7, obj6, r6, i5);
            case 73:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 73;
                return A01(obj7, obj6, r6, i5);
            case 74:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 74;
                return A01(obj7, obj6, r6, i5);
            case 75:
                obj2 = this.A02;
                i = 75;
                NIA nia19 = new NIA(obj2, r6, i);
                nia19.A01 = obj;
                return nia19;
            case 76:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 76;
                return A01(obj4, obj5, r6, i3);
            case 77:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 77;
                return A01(obj4, obj5, r6, i3);
            case 78:
                obj2 = this.A02;
                i = 78;
                NIA nia110 = new NIA(obj2, r6, i);
                nia110.A01 = obj;
                return nia110;
            case 79:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 79;
                return A01(obj4, obj5, r6, i3);
            case 80:
                obj3 = this.A02;
                i2 = 80;
                return new NIA(obj3, r6, i2);
            case 81:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 81;
                return A01(obj7, obj6, r6, i5);
            case 82:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 82;
                return A01(obj7, obj6, r6, i5);
            case 83:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 83;
                return A01(obj7, obj6, r6, i5);
            case 84:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 84;
                return A01(obj7, obj6, r6, i5);
            case 85:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 85;
                return A01(obj7, obj6, r6, i5);
            case 86:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 86;
                return A01(obj7, obj6, r6, i5);
            case 87:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 87;
                return A01(obj7, obj6, r6, i5);
            case 88:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 88;
                return A01(obj7, obj6, r6, i5);
            case 89:
                obj2 = this.A02;
                i = 89;
                NIA nia111 = new NIA(obj2, r6, i);
                nia111.A01 = obj;
                return nia111;
            default:
                obj6 = this.A02;
                obj7 = this.A01;
                i5 = 90;
                return A01(obj7, obj6, r6, i5);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        5Bx r5;
        Object obj3;
        int i;
        NIA nia;
        switch (this.$t) {
            case 0:
                r5 = (5Bx) obj2;
                obj3 = this.A02;
                i = 0;
                nia = new NIA(obj3, r5, i);
                break;
            case 37:
                r5 = (5Bx) obj2;
                obj3 = this.A02;
                i = 37;
                nia = new NIA(obj3, r5, i);
                break;
            case 40:
                r5 = (5Bx) obj2;
                obj3 = this.A02;
                i = 40;
                nia = new NIA(obj3, r5, i);
                break;
            case 41:
                r5 = (5Bx) obj2;
                obj3 = this.A02;
                i = 41;
                nia = new NIA(obj3, r5, i);
                break;
            case 80:
                r5 = (5Bx) obj2;
                obj3 = this.A02;
                i = 80;
                nia = new NIA(obj3, r5, i);
                break;
            default:
                nia = (NIA) 18k.A1C(obj2, obj, this);
                break;
        }
        return nia.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0V2 */
    /* JADX WARN: Code duplicated, block: B:1002:0x15c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:1043:? A[LOOP:7: B:617:0x0e51->B:1043:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0376 A[PHI: r0 r3
      0x0376: PHI (r0v250 X.Db7) = (r0v244 X.Db7), (r0v248 X.Db7), (r0v253 X.Db7) binds: [B:164:0x036a, B:157:0x0340, B:150:0x0316] A[DONT_GENERATE, DONT_INLINE]
      0x0376: PHI (r3v154 X.NOi) = (r3v152 X.NOi), (r3v153 X.NOi), (r3v155 X.NOi) binds: [B:164:0x036a, B:157:0x0340, B:150:0x0316] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:188:0x0439  */
    /* JADX WARN: Code duplicated, block: B:244:0x055c  */
    /* JADX WARN: Code duplicated, block: B:338:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:341:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:346:0x0807  */
    /* JADX WARN: Code duplicated, block: B:354:0x0841  */
    /* JADX WARN: Code duplicated, block: B:355:0x084b  */
    /* JADX WARN: Code duplicated, block: B:630:0x0e77 A[PHI: r1 r4 r6
      0x0e77: PHI (r1v128 X.1HI) = (r1v127 X.1HI), (r1v129 X.1HI) binds: [B:626:0x0e6e, B:621:0x0e5f] A[DONT_GENERATE, DONT_INLINE]
      0x0e77: PHI (r4v51 java.lang.Object) = (r4v50 java.lang.Object), (r4v55 java.lang.Object) binds: [B:626:0x0e6e, B:621:0x0e5f] A[DONT_GENERATE, DONT_INLINE]
      0x0e77: PHI (r6v23 int) = (r6v22 int), (r6v24 int) binds: [B:626:0x0e6e, B:621:0x0e5f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:632:0x0e82  */
    /* JADX WARN: Code duplicated, block: B:634:0x0e92 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:638:0x0e9a  */
    /* JADX WARN: Code duplicated, block: B:640:0x0e9e  */
    /* JADX WARN: Code duplicated, block: B:744:0x1088 A[PHI: r3
      0x1088: PHI (r3v50 java.lang.String) = (r3v48 java.lang.String), (r3v51 java.lang.String) binds: [B:743:0x1086, B:741:0x1082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:830:0x1289 A[PHI: r3
      0x1289: PHI (r3v32 java.lang.String) = (r3v30 java.lang.String), (r3v33 java.lang.String) binds: [B:829:0x1287, B:827:0x1283] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:875:0x1368  */
    /* JADX WARN: Code duplicated, block: B:878:0x1379  */
    /* JADX WARN: Code duplicated, block: B:948:0x14d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:971:0x151a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:980:0x153d A[PHI: r1
      0x153d: PHI (r1v17 java.lang.Object) = (r1v15 java.lang.Object), (r1v20 java.lang.Object) binds: [B:979:0x153b, B:970:0x1518] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:984:0x1557 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:996:0x1585  */
    /* JADX WARN: Code restructure failed: missing block: B:979:0x153b, code lost:
    
        if (X.1yl.A01(r36, r2) == r1) goto L980;
     */
    /* JADX WARN: Type inference failed for: r3v127, types: [android.view.View, com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r37) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 5838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NIA.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIA(Object obj, Object obj2, 5Bx r4, int i) {
        super(2, r4);
        this.$t = i;
        this.A02 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIA(5TU r2, 2Vu r3, 5Bx r4, int i) {
        super(2, r4);
        this.$t = i;
        if (12 - i != 0) {
            this.A01 = r2;
            this.A02 = r3;
        } else {
            this.A02 = r3;
            this.A01 = r2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIA(FbUserSession fbUserSession, FbMuseHsdpFacepileActivity fbMuseHsdpFacepileActivity, 5Bx r4, int i) {
        super(2, r4);
        this.$t = i;
        if (9 - i != 0) {
            this.A01 = fbUserSession;
            this.A02 = fbMuseHsdpFacepileActivity;
        } else {
            this.A02 = fbMuseHsdpFacepileActivity;
            this.A01 = fbUserSession;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIA(Object obj, 5Bx r3, int i) {
        super(2, r3);
        this.$t = i;
        this.A02 = obj;
    }
}
