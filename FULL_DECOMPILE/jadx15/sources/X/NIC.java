package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.rsys.audio.gen.AudioApi;
import com.facebook.rsys.audio.gen.AudioMetrics;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NIC extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIC(Object obj, 5Bx r3, Object obj2, int i) {
        super(2, r3);
        this.$t = i;
        this.A01 = obj;
        this.A02 = obj2;
    }

    public static Object A00(Object obj, NIC nic) {
        04M.A01(obj);
        return nic.A03;
    }

    public static Object A01(NIC nic, fum fumVar, Scg scg) {
        csz.A0t(scg, Fv2.A00(1));
        nic.A01 = null;
        nic.A02 = null;
        nic.A00 = 1;
        return 1wa.A00(nic, fumVar, scg);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078 A[PHI: r8
      0x0078: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String) binds: [B:20:0x0042, B:27:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x0092  */
    /* JADX WARN: Code duplicated, block: B:43:0x0096  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:50:0x00af  */
    public static final 1HI A02(C4340MLl c4340MLl, 5Bx r10) {
        NGU ngu;
        C5166Mi5 c5166Mi5;
        Db7 db7;
        int audioLevel;
        Db7 db8;
        AudioApi audioApi;
        AudioMetrics audioMetricsCreateAudioMetrics;
        AudioApi audioApi2;
        long j;
        CallParticipant callParticipant;
        AudioApi audioApi3;
        if (r10 instanceof NGU) {
            ngu = (NGU) r10;
            if (ngu.$t == 1) {
                int i = ngu.A02;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngu.A02 = i - Integer.MIN_VALUE;
                } else {
                    ngu = new NGU(r10);
                }
            } else {
                ngu = new NGU(r10);
            }
        } else {
            ngu = new NGU(r10);
        }
        Object obj = ngu.A04;
        1HI r4 = 1HI.A02;
        int i2 = ngu.A02;
        if (i2 != 0) {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            c4340MLl = (C4340MLl) ngu.A03;
        }
        04M.A01(obj);
        do {
            Db7 db9 = c4340MLl.A02.A0D;
            int audioLevel2 = (db9 == null || (audioApi3 = (AudioApi) db9.B0A(AudioApi.CONVERTER)) == null) ? 0 : audioApi3.getAudioLevel("0", 9);
            String str = c4340MLl.A04;
            if (str != null) {
                c5166Mi5 = c4340MLl.A02;
                db7 = c5166Mi5.A0D;
                if (db7 != null || (audioApi2 = (AudioApi) db7.B0A(AudioApi.CONVERTER)) == null) {
                    audioLevel = 0;
                } else {
                    audioLevel = audioApi2.getAudioLevel(str, 1);
                    if (audioLevel <= 0) {
                    }
                }
                if (c4340MLl.A09) {
                    db8 = c5166Mi5.A0D;
                    if (db8 != null || (audioApi = (AudioApi) db8.B0A(AudioApi.CONVERTER)) == null || (audioMetricsCreateAudioMetrics = audioApi.createAudioMetrics(str, 1)) == null) {
                        audioLevel = 0;
                    } else {
                        audioLevel = audioMetricsCreateAudioMetrics.getAudioLevel();
                    }
                }
            } else {
                CallModel callModelA0V = ANT.A0V(c4340MLl.A03);
                str = (callModelA0V == null || (callParticipant = callModelA0V.selfParticipant) == null) ? null : callParticipant.userId;
                c4340MLl.A04 = str;
                if (str == null) {
                    audioLevel = 0;
                } else {
                    c5166Mi5 = c4340MLl.A02;
                    db7 = c5166Mi5.A0D;
                    if (db7 != null) {
                        audioLevel = 0;
                        if (c4340MLl.A09) {
                            db8 = c5166Mi5.A0D;
                            if (db8 != null) {
                                audioLevel = 0;
                            } else {
                                audioLevel = 0;
                            }
                        }
                    } else {
                        audioLevel = 0;
                        if (c4340MLl.A09) {
                            db8 = c5166Mi5.A0D;
                            if (db8 != null) {
                                audioLevel = 0;
                            } else {
                                audioLevel = 0;
                            }
                        }
                    }
                }
            }
            Yoq yoq = c4340MLl.A08;
            C2386Lb9 c2386Lb9 = new C2386Lb9();
            c2386Lb9.A00 = audioLevel2;
            c2386Lb9.A01 = audioLevel;
            AbstractC1602L6v.A1P(yoq, c2386Lb9);
            j = c4340MLl.A01;
            ngu.A03 = c4340MLl;
            ngu.A00 = audioLevel2;
            ngu.A01 = audioLevel;
            ngu.A02 = 1;
        } while (1yl.A01(ngu, j) != r4);
        return r4;
    }

    public static void A03(NIC nic, int i) {
        nic.A01 = null;
        nic.A02 = null;
        nic.A00 = i;
    }

    public final 5Bx create(Object obj, 5Bx r11) {
        Object obj2;
        int i;
        Object obj3;
        Object obj4;
        Object obj5;
        int i2;
        Object obj6;
        Object obj7;
        int i3;
        Object obj8;
        Object obj9;
        int i4;
        Object obj10;
        Object obj11;
        int i5;
        NIC nic;
        NIC nic2;
        Object obj12;
        int i6;
        switch (this.$t) {
            case 0:
                obj5 = this.A03;
                obj4 = this.A01;
                obj3 = this.A02;
                i2 = 0;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case TonePalette.NEUTRAL /* 1 */:
                obj12 = this.A03;
                i6 = 1;
                return new NIC(obj12, r11, i6);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj12 = this.A03;
                i6 = 2;
                return new NIC(obj12, r11, i6);
            case 3:
                obj12 = this.A03;
                i6 = 3;
                return new NIC(obj12, r11, i6);
            case 4:
                obj12 = this.A03;
                i6 = 4;
                return new NIC(obj12, r11, i6);
            case 5:
                obj10 = this.A03;
                obj11 = this.A01;
                i5 = 5;
                nic = new NIC(obj11, obj10, r11, i5);
                nic.A02 = obj;
                return nic;
            case 6:
                obj12 = this.A03;
                i6 = 6;
                return new NIC(obj12, r11, i6);
            case 7:
                obj10 = this.A03;
                obj11 = this.A01;
                i5 = 7;
                nic = new NIC(obj11, obj10, r11, i5);
                nic.A02 = obj;
                return nic;
            case 8:
                return new NIC(this.A01, r11, this.A02, 8);
            case 9:
                obj2 = this.A03;
                i = 9;
                NIC nic3 = new NIC(obj2, r11, i);
                nic3.A01 = obj;
                return nic3;
            case 10:
                obj12 = this.A03;
                i6 = 10;
                return new NIC(obj12, r11, i6);
            case 11:
                obj3 = this.A02;
                obj4 = this.A01;
                obj5 = this.A03;
                i2 = 11;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case 12:
                obj6 = this.A03;
                obj7 = this.A01;
                i3 = 12;
                return new NIC(obj7, obj6, r11, i3);
            case 13:
                obj5 = this.A03;
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 13;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case 14:
                obj2 = this.A03;
                i = 14;
                NIC nic4 = new NIC(obj2, r11, i);
                nic4.A01 = obj;
                return nic4;
            case 15:
                obj6 = this.A03;
                obj7 = this.A01;
                i3 = 15;
                return new NIC(obj7, obj6, r11, i3);
            case 16:
                nic2 = new NIC(this.A01, r11, this.A02, 16);
                nic2.A03 = obj;
                return nic2;
            case 17:
                obj5 = this.A03;
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 17;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case 18:
                obj6 = this.A03;
                obj7 = this.A01;
                i3 = 18;
                return new NIC(obj7, obj6, r11, i3);
            case 19:
                obj2 = this.A03;
                i = 19;
                NIC nic5 = new NIC(obj2, r11, i);
                nic5.A01 = obj;
                return nic5;
            case 20:
                obj5 = this.A03;
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 20;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case 21:
                obj2 = this.A03;
                i = 21;
                NIC nic6 = new NIC(obj2, r11, i);
                nic6.A01 = obj;
                return nic6;
            case 22:
                obj2 = this.A03;
                i = 22;
                NIC nic7 = new NIC(obj2, r11, i);
                nic7.A01 = obj;
                return nic7;
            case 23:
                obj2 = this.A03;
                i = 23;
                NIC nic8 = new NIC(obj2, r11, i);
                nic8.A01 = obj;
                return nic8;
            case 24:
                obj2 = this.A03;
                i = 24;
                NIC nic9 = new NIC(obj2, r11, i);
                nic9.A01 = obj;
                return nic9;
            case 25:
                obj12 = this.A03;
                i6 = 25;
                return new NIC(obj12, r11, i6);
            case 26:
                obj5 = this.A03;
                obj4 = this.A01;
                obj3 = this.A02;
                i2 = 26;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case 27:
                obj3 = this.A02;
                obj4 = this.A01;
                obj5 = this.A03;
                i2 = 27;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case 28:
                nic2 = new NIC(this.A01, r11, this.A02, 28);
                nic2.A03 = obj;
                return nic2;
            case 29:
                obj3 = this.A02;
                obj4 = this.A01;
                obj5 = this.A03;
                i2 = 29;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case 30:
                obj2 = this.A03;
                i = 30;
                NIC nic10 = new NIC(obj2, r11, i);
                nic10.A01 = obj;
                return nic10;
            case 31:
                obj2 = this.A03;
                i = 31;
                NIC nic11 = new NIC(obj2, r11, i);
                nic11.A01 = obj;
                return nic11;
            case 32:
                obj5 = this.A03;
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 32;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case 33:
                obj6 = this.A03;
                obj7 = this.A01;
                i3 = 33;
                return new NIC(obj7, obj6, r11, i3);
            case 34:
                obj8 = this.A01;
                obj9 = this.A03;
                i4 = 34;
                nic = new NIC(obj8, obj9, r11, i4);
                nic.A02 = obj;
                return nic;
            case 35:
                obj12 = this.A03;
                i6 = 35;
                return new NIC(obj12, r11, i6);
            case 36:
                obj12 = this.A03;
                i6 = 36;
                return new NIC(obj12, r11, i6);
            case 37:
                obj12 = this.A03;
                i6 = 37;
                return new NIC(obj12, r11, i6);
            case 38:
                obj12 = this.A03;
                i6 = 38;
                return new NIC(obj12, r11, i6);
            case 39:
                obj10 = this.A03;
                obj11 = this.A01;
                i5 = 39;
                nic = new NIC(obj11, obj10, r11, i5);
                nic.A02 = obj;
                return nic;
            case 40:
                obj3 = this.A02;
                obj5 = this.A03;
                obj4 = this.A01;
                i2 = 40;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case 41:
                obj5 = this.A03;
                obj4 = this.A01;
                obj3 = this.A02;
                i2 = 41;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case 42:
                obj3 = this.A02;
                obj4 = this.A01;
                obj5 = this.A03;
                i2 = 42;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case 43:
                obj4 = this.A01;
                obj5 = this.A03;
                obj3 = this.A02;
                i2 = 43;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                obj2 = this.A03;
                i = 44;
                NIC nic12 = new NIC(obj2, r11, i);
                nic12.A01 = obj;
                return nic12;
            case 45:
                return new NIC(this.A01, this.A03, r11, 45);
            case 46:
                obj4 = this.A01;
                obj5 = this.A03;
                obj3 = this.A02;
                i2 = 46;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case 47:
                obj6 = this.A03;
                obj7 = this.A01;
                i3 = 47;
                return new NIC(obj7, obj6, r11, i3);
            case 48:
                obj5 = this.A03;
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 48;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case 49:
                obj10 = this.A03;
                obj11 = this.A01;
                i5 = 49;
                nic = new NIC(obj11, obj10, r11, i5);
                nic.A02 = obj;
                return nic;
            case 50:
                obj5 = this.A03;
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 50;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case 51:
                obj6 = this.A03;
                obj7 = this.A01;
                i3 = 51;
                return new NIC(obj7, obj6, r11, i3);
            case 52:
                obj6 = this.A03;
                obj7 = this.A01;
                i3 = 52;
                return new NIC(obj7, obj6, r11, i3);
            case 53:
                obj8 = this.A01;
                obj9 = this.A03;
                i4 = 53;
                nic = new NIC(obj8, obj9, r11, i4);
                nic.A02 = obj;
                return nic;
            case 54:
                obj3 = this.A02;
                obj4 = this.A01;
                obj5 = this.A03;
                i2 = 54;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case 55:
                obj3 = this.A02;
                obj4 = this.A01;
                obj5 = this.A03;
                i2 = 55;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case 56:
                obj3 = this.A02;
                obj4 = this.A01;
                obj5 = this.A03;
                i2 = 56;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case 57:
                obj6 = this.A03;
                obj7 = this.A01;
                i3 = 57;
                return new NIC(obj7, obj6, r11, i3);
            case 58:
                obj5 = this.A03;
                obj4 = this.A01;
                obj3 = this.A02;
                i2 = 58;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case 59:
                obj3 = this.A02;
                obj4 = this.A01;
                obj5 = this.A03;
                i2 = 59;
                return new NIC(obj4, obj3, obj5, r11, i2);
            case 60:
                obj12 = this.A03;
                i6 = 60;
                return new NIC(obj12, r11, i6);
            case 61:
                obj2 = this.A03;
                i = 61;
                NIC nic13 = new NIC(obj2, r11, i);
                nic13.A01 = obj;
                return nic13;
            case 62:
                obj2 = this.A03;
                i = 62;
                NIC nic14 = new NIC(obj2, r11, i);
                nic14.A01 = obj;
                return nic14;
            default:
                obj12 = this.A03;
                i6 = 63;
                return new NIC(obj12, r11, i6);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        5Bx r5;
        Object obj3;
        int i;
        NIC nic;
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                r5 = (5Bx) obj2;
                obj3 = this.A03;
                i = 1;
                nic = new NIC(obj3, r5, i);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r5 = (5Bx) obj2;
                obj3 = this.A03;
                i = 2;
                nic = new NIC(obj3, r5, i);
                break;
            case 3:
                r5 = (5Bx) obj2;
                obj3 = this.A03;
                i = 3;
                nic = new NIC(obj3, r5, i);
                break;
            case 4:
                r5 = (5Bx) obj2;
                obj3 = this.A03;
                i = 4;
                nic = new NIC(obj3, r5, i);
                break;
            case 6:
                r5 = (5Bx) obj2;
                obj3 = this.A03;
                i = 6;
                nic = new NIC(obj3, r5, i);
                break;
            case 10:
                r5 = (5Bx) obj2;
                obj3 = this.A03;
                i = 10;
                nic = new NIC(obj3, r5, i);
                break;
            case 25:
                r5 = (5Bx) obj2;
                obj3 = this.A03;
                i = 25;
                nic = new NIC(obj3, r5, i);
                break;
            case 35:
                r5 = (5Bx) obj2;
                obj3 = this.A03;
                i = 35;
                nic = new NIC(obj3, r5, i);
                break;
            case 36:
                r5 = (5Bx) obj2;
                obj3 = this.A03;
                i = 36;
                nic = new NIC(obj3, r5, i);
                break;
            case 37:
                r5 = (5Bx) obj2;
                obj3 = this.A03;
                i = 37;
                nic = new NIC(obj3, r5, i);
                break;
            case 38:
                r5 = (5Bx) obj2;
                obj3 = this.A03;
                i = 38;
                nic = new NIC(obj3, r5, i);
                break;
            case 60:
                r5 = (5Bx) obj2;
                obj3 = this.A03;
                i = 60;
                nic = new NIC(obj3, r5, i);
                break;
            case 63:
                r5 = (5Bx) obj2;
                obj3 = this.A03;
                i = 63;
                nic = new NIC(obj3, r5, i);
                break;
            default:
                nic = (NIC) 18k.A1C(obj2, obj, this);
                break;
        }
        return nic.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:1003:0x1555 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1005:0x1542 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:100:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:1016:0x1661 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1018:0x164e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x075b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:270:0x075c A[DONT_INVERT, PHI: r1 r3 r7 r8 r9
      0x075c: PHI (r1v365 int) = (r1v359 int), (r1v368 int) binds: [B:265:0x0733, B:262:0x070a] A[DONT_GENERATE, DONT_INLINE]
      0x075c: PHI (r3v78 X.1HI) = (r3v77 X.1HI), (r3v81 X.1HI) binds: [B:265:0x0733, B:262:0x070a] A[DONT_GENERATE, DONT_INLINE]
      0x075c: PHI (r7v45 int) = (r7v44 int), (r7v46 int) binds: [B:265:0x0733, B:262:0x070a] A[DONT_GENERATE, DONT_INLINE]
      0x075c: PHI (r8v32 int) = (r8v31 int), (r8v35 int) binds: [B:265:0x0733, B:262:0x070a] A[DONT_GENERATE, DONT_INLINE]
      0x075c: PHI (r9v17 X.Sen) = (r9v16 X.Sen), (r9v21 X.Sen) binds: [B:265:0x0733, B:262:0x070a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:271:0x075e  */
    /* JADX WARN: Code duplicated, block: B:308:0x081b  */
    /* JADX WARN: Code duplicated, block: B:329:0x0884  */
    /* JADX WARN: Code duplicated, block: B:331:0x0891  */
    /* JADX WARN: Code duplicated, block: B:333:0x0899  */
    /* JADX WARN: Code duplicated, block: B:335:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:337:0x08b2  */
    /* JADX WARN: Code duplicated, block: B:427:0x0a4f A[Catch: Exception -> 0x0a5f, TryCatch #0 {Exception -> 0x0a5f, blocks: (B:398:0x09ea, B:399:0x09ed, B:400:0x09f7, B:402:0x09fd, B:404:0x0a07, B:405:0x0a0b, B:407:0x0a17, B:409:0x0a21, B:411:0x0a25, B:413:0x0a29, B:415:0x0a2f, B:417:0x0a35, B:419:0x0a3b, B:421:0x0a41, B:423:0x0a45, B:425:0x0a49, B:428:0x0a54, B:427:0x0a4f, B:387:0x09b9, B:389:0x09c1, B:390:0x09c4, B:391:0x09c8, B:392:0x09c9, B:394:0x09d7, B:395:0x09db), top: B:952:0x09a9 }] */
    /* JADX WARN: Code duplicated, block: B:851:0x1475  */
    /* JADX WARN: Code duplicated, block: B:855:0x14ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:856:0x14ad A[PHI: r3 r7 r8
      0x14ad: PHI (r3v109 X.1HI) = (r3v11 X.1HI), (r3v110 X.1HI) binds: [B:850:0x1473, B:23:0x0090] A[DONT_GENERATE, DONT_INLINE]
      0x14ad: PHI (r7v61 int) = (r7v4 int), (r7v62 int) binds: [B:850:0x1473, B:23:0x0090] A[DONT_GENERATE, DONT_INLINE]
      0x14ad: PHI (r8v45 X.Sen) = (r8v5 X.Sen), (r8v47 X.Sen) binds: [B:850:0x1473, B:23:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:874:0x1522  */
    /* JADX WARN: Code duplicated, block: B:878:0x1548  */
    /* JADX WARN: Code duplicated, block: B:88:0x0205  */
    /* JADX WARN: Code duplicated, block: B:919:0x162e  */
    /* JADX WARN: Code duplicated, block: B:923:0x1654  */
    /* JADX WARN: Code duplicated, block: B:93:0x0223 A[LOOP:2: B:91:0x021d->B:93:0x0223, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:971:0x0215 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:973:0x01ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x02b0  */
    /* JADX WARN: Instruction removed from duplicated block: B:98:0x02b0, please report this as an issue */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v13 java.lang.Object, still in use, count: 2, list:
          (r4v13 java.lang.Object) from 0x151e: PHI (r4 I:??) = (r4v9 java.lang.Object), (r4v13 java.lang.Object) binds: [B:881:0x1559, B:1000:0x151e] A[DONT_GENERATE, DONT_INLINE]
          (r4v13 java.lang.Object) from 0x1516: CHECK_CAST (X.MhK) (r4v13 java.lang.Object)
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
    public final java.lang.Object invokeSuspend(java.lang.Object r46) {
        /*
            Method dump skipped, instruction units count: 6012
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NIC.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIC(Object obj, Object obj2, Object obj3, 5Bx r5, int i) {
        super(2, r5);
        this.$t = i;
        this.A03 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public NIC(Object obj, Object obj2, 5Bx r4, int i) {
        super(2, r4);
        this.$t = i;
        this.A03 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public NIC(Object obj, 5Bx r3, int i) {
        super(2, r3);
        this.$t = i;
        this.A03 = obj;
    }
}
