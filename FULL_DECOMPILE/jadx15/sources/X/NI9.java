package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NI9 extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI9(Object obj, Object obj2, 5Bx r4, int i) {
        super(2, r4);
        this.$t = i;
        this.A04 = obj2;
        this.A01 = obj;
    }

    public static void A00(NI9 ni9, int i) {
        ni9.A02 = null;
        ni9.A03 = null;
        ni9.A00 = i;
    }

    public final 5Bx create(Object obj, 5Bx r13) {
        Object obj2;
        Object obj3;
        int i;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        int i2;
        NI9 ni9;
        Object obj8;
        int i3;
        Object obj9;
        Object obj10;
        int i4;
        Object obj11;
        Object obj12;
        int i5;
        Object obj13;
        Object obj14;
        Object obj15;
        int i6;
        switch (this.$t) {
            case 0:
                obj11 = this.A04;
                obj12 = this.A01;
                i5 = 0;
                NI9 ni10 = new NI9(obj12, obj11, r13, i5);
                ni10.A02 = obj;
                return ni10;
            case TonePalette.NEUTRAL /* 1 */:
                obj11 = this.A04;
                obj12 = this.A01;
                i5 = 1;
                NI9 ni11 = new NI9(obj12, obj11, r13, i5);
                ni11.A02 = obj;
                return ni11;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj11 = this.A04;
                obj12 = this.A01;
                i5 = 2;
                NI9 ni12 = new NI9(obj12, obj11, r13, i5);
                ni12.A02 = obj;
                return ni12;
            case 3:
                obj9 = this.A04;
                obj10 = this.A01;
                i4 = 3;
                return new NI9(obj10, obj9, r13, i4);
            case 4:
                obj9 = this.A04;
                obj10 = this.A01;
                i4 = 4;
                return new NI9(obj10, obj9, r13, i4);
            case 5:
                obj9 = this.A04;
                obj10 = this.A01;
                i4 = 5;
                return new NI9(obj10, obj9, r13, i4);
            case 6:
                obj9 = this.A04;
                obj10 = this.A01;
                i4 = 6;
                return new NI9(obj10, obj9, r13, i4);
            case 7:
                obj6 = this.A03;
                obj4 = this.A04;
                obj7 = this.A02;
                obj5 = this.A01;
                i2 = 7;
                return new NI9(obj5, obj7, obj6, obj4, r13, i2);
            case 8:
                obj7 = this.A02;
                obj4 = this.A04;
                obj6 = this.A03;
                obj5 = this.A01;
                i2 = 8;
                return new NI9(obj5, obj7, obj6, obj4, r13, i2);
            case 9:
                obj7 = this.A02;
                obj6 = this.A03;
                obj4 = this.A04;
                obj5 = this.A01;
                i2 = 9;
                return new NI9(obj5, obj7, obj6, obj4, r13, i2);
            case 10:
                obj7 = this.A02;
                obj4 = this.A04;
                obj6 = this.A03;
                obj5 = this.A01;
                i2 = 10;
                return new NI9(obj5, obj7, obj6, obj4, r13, i2);
            case 11:
                obj15 = this.A04;
                obj14 = this.A01;
                obj13 = this.A02;
                i6 = 11;
                NI9 ni13 = new NI9(obj14, obj13, obj15, r13, i6);
                ni13.A03 = obj;
                return ni13;
            case 12:
                obj15 = this.A04;
                obj14 = this.A01;
                obj13 = this.A02;
                i6 = 12;
                NI9 ni14 = new NI9(obj14, obj13, obj15, r13, i6);
                ni14.A03 = obj;
                return ni14;
            case 13:
                obj4 = this.A04;
                obj6 = this.A03;
                obj5 = this.A01;
                obj7 = this.A02;
                i2 = 13;
                return new NI9(obj5, obj7, obj6, obj4, r13, i2);
            case 14:
                obj8 = this.A04;
                i3 = 14;
                return new NI9(obj8, r13, i3);
            case 15:
                Object obj16 = this.A04;
                return new NI9(this.A01, this.A02, obj16, r13, 15);
            case 16:
                obj13 = this.A02;
                obj14 = this.A01;
                obj15 = this.A04;
                i6 = 16;
                NI9 ni15 = new NI9(obj14, obj13, obj15, r13, i6);
                ni15.A03 = obj;
                return ni15;
            case 17:
                obj13 = this.A02;
                obj14 = this.A01;
                obj15 = this.A04;
                i6 = 17;
                NI9 ni16 = new NI9(obj14, obj13, obj15, r13, i6);
                ni16.A03 = obj;
                return ni16;
            case 18:
                obj2 = this.A01;
                obj3 = this.A04;
                i = 18;
                return new NI9(obj2, obj3, r13, i);
            case 19:
                obj6 = this.A03;
                obj5 = this.A01;
                obj7 = this.A02;
                obj4 = this.A04;
                i2 = 19;
                return new NI9(obj5, obj7, obj6, obj4, r13, i2);
            case 20:
                obj7 = this.A02;
                obj4 = this.A04;
                obj5 = this.A01;
                obj6 = this.A03;
                i2 = 20;
                return new NI9(obj5, obj7, obj6, obj4, r13, i2);
            case 21:
                obj4 = this.A04;
                obj5 = this.A01;
                obj7 = this.A02;
                obj6 = this.A03;
                i2 = 21;
                return new NI9(obj5, obj7, obj6, obj4, r13, i2);
            case 22:
                obj4 = this.A04;
                obj5 = this.A01;
                obj7 = this.A02;
                obj6 = this.A03;
                i2 = 22;
                return new NI9(obj5, obj7, obj6, obj4, r13, i2);
            case 23:
                obj9 = this.A04;
                obj10 = this.A01;
                i4 = 23;
                return new NI9(obj10, obj9, r13, i4);
            case 24:
                obj8 = this.A04;
                i3 = 24;
                return new NI9(obj8, r13, i3);
            case 25:
                obj4 = this.A04;
                obj7 = this.A02;
                obj5 = this.A01;
                obj6 = this.A03;
                i2 = 25;
                return new NI9(obj5, obj7, obj6, obj4, r13, i2);
            case 26:
                NI9 ni17 = new NI9(this.A04, r13, 26);
                ni17.A01 = obj;
                return ni17;
            case 27:
                ni9 = new NI9(this.A01, this.A02, r13, this.A03, 27);
                ni9.A04 = obj;
                return ni9;
            case 28:
                ni9 = new NI9(this.A01, this.A02, r13, this.A03, 28);
                ni9.A04 = obj;
                return ni9;
            case 29:
                obj15 = this.A04;
                obj13 = this.A02;
                obj14 = this.A01;
                i6 = 29;
                NI9 ni18 = new NI9(obj14, obj13, obj15, r13, i6);
                ni18.A03 = obj;
                return ni18;
            case 30:
                obj4 = this.A04;
                obj5 = this.A01;
                obj6 = this.A03;
                obj7 = this.A02;
                i2 = 30;
                return new NI9(obj5, obj7, obj6, obj4, r13, i2);
            case 31:
                obj13 = this.A02;
                obj14 = this.A01;
                obj15 = this.A04;
                i6 = 31;
                NI9 ni19 = new NI9(obj14, obj13, obj15, r13, i6);
                ni19.A03 = obj;
                return ni19;
            case 32:
                obj2 = this.A01;
                obj3 = this.A04;
                i = 32;
                return new NI9(obj2, obj3, r13, i);
            default:
                obj15 = this.A04;
                obj13 = this.A02;
                obj14 = this.A01;
                i6 = 33;
                NI9 ni110 = new NI9(obj14, obj13, obj15, r13, i6);
                ni110.A03 = obj;
                return ni110;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        5Bx r5;
        Object obj3;
        int i;
        NI9 ni9;
        switch (this.$t) {
            case 14:
                r5 = (5Bx) obj2;
                obj3 = this.A04;
                i = 14;
                ni9 = new NI9(obj3, r5, i);
                break;
            case 24:
                r5 = (5Bx) obj2;
                obj3 = this.A04;
                i = 24;
                ni9 = new NI9(obj3, r5, i);
                break;
            default:
                ni9 = (NI9) 18k.A1C(obj2, obj, this);
                break;
        }
        return ni9.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0V2 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:120:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:138:0x0311  */
    /* JADX WARN: Code duplicated, block: B:141:0x0326  */
    /* JADX WARN: Code duplicated, block: B:142:0x0333  */
    /* JADX WARN: Code duplicated, block: B:144:0x0344  */
    /* JADX WARN: Code duplicated, block: B:170:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:239:0x055b A[Catch: Exception -> 0x0585, CancellationException -> 0x0591, TryCatch #22 {CancellationException -> 0x0591, Exception -> 0x0585, blocks: (B:236:0x0552, B:237:0x0555, B:239:0x055b, B:240:0x0562, B:245:0x056d, B:247:0x057c, B:225:0x0504, B:226:0x0507, B:228:0x0513, B:230:0x0516, B:232:0x051e, B:233:0x0528, B:222:0x04ee), top: B:729:0x04df }] */
    /* JADX WARN: Code duplicated, block: B:243:0x0568  */
    /* JADX WARN: Code duplicated, block: B:244:0x056b  */
    /* JADX WARN: Code duplicated, block: B:247:0x057c A[Catch: Exception -> 0x0585, CancellationException -> 0x0591, TRY_LEAVE, TryCatch #22 {CancellationException -> 0x0591, Exception -> 0x0585, blocks: (B:236:0x0552, B:237:0x0555, B:239:0x055b, B:240:0x0562, B:245:0x056d, B:247:0x057c, B:225:0x0504, B:226:0x0507, B:228:0x0513, B:230:0x0516, B:232:0x051e, B:233:0x0528, B:222:0x04ee), top: B:729:0x04df }] */
    /* JADX WARN: Code duplicated, block: B:266:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:315:0x06d5 A[PHI: r9
      0x06d5: PHI (r9v13 int) = (r9v6 int), (r9v6 int), (r9v17 int), (r9v17 int) binds: [B:314:0x06d0, B:301:0x06ad, B:304:0x06c2, B:306:0x06c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:321:0x0702 A[Catch: all -> 0x070a, TRY_LEAVE, TryCatch #11 {all -> 0x070a, blocks: (B:319:0x06fc, B:321:0x0702), top: B:712:0x06fc, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:332:0x071c  */
    /* JADX WARN: Code duplicated, block: B:334:0x0720  */
    /* JADX WARN: Code duplicated, block: B:336:0x0724  */
    /* JADX WARN: Code duplicated, block: B:357:0x0787  */
    /* JADX WARN: Code duplicated, block: B:358:0x0789 A[Catch: OutOfMemoryError -> 0x07de, IOException | RuntimeException -> 0x07e1, all -> 0x0824, TRY_LEAVE, TryCatch #16 {IOException | RuntimeException -> 0x07e1, blocks: (B:355:0x077c, B:358:0x0789, B:360:0x0796, B:360:0x0796, B:362:0x079b, B:362:0x079b, B:363:0x079f, B:363:0x079f, B:371:0x07da, B:371:0x07da, B:372:0x07dd, B:372:0x07dd), top: B:720:0x077c }] */
    /* JADX WARN: Code duplicated, block: B:362:0x079b A[Catch: OutOfMemoryError -> 0x07de, IOException | RuntimeException -> 0x07e1, IOException | RuntimeException -> 0x07e1, all -> 0x0824, TryCatch #16 {IOException | RuntimeException -> 0x07e1, blocks: (B:355:0x077c, B:358:0x0789, B:360:0x0796, B:360:0x0796, B:362:0x079b, B:362:0x079b, B:363:0x079f, B:363:0x079f, B:371:0x07da, B:371:0x07da, B:372:0x07dd, B:372:0x07dd), top: B:720:0x077c }] */
    /* JADX WARN: Code duplicated, block: B:363:0x079f A[Catch: OutOfMemoryError -> 0x07de, IOException | RuntimeException -> 0x07e1, IOException | RuntimeException -> 0x07e1, all -> 0x0824, TRY_LEAVE, TryCatch #16 {IOException | RuntimeException -> 0x07e1, blocks: (B:355:0x077c, B:358:0x0789, B:360:0x0796, B:360:0x0796, B:362:0x079b, B:362:0x079b, B:363:0x079f, B:363:0x079f, B:371:0x07da, B:371:0x07da, B:372:0x07dd, B:372:0x07dd), top: B:720:0x077c }] */
    /* JADX WARN: Code duplicated, block: B:366:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:401:0x0810  */
    /* JADX WARN: Code duplicated, block: B:403:0x0818  */
    /* JADX WARN: Code duplicated, block: B:404:0x081b  */
    /* JADX WARN: Code duplicated, block: B:478:0x0942  */
    /* JADX WARN: Code duplicated, block: B:480:0x0954  */
    /* JADX WARN: Code duplicated, block: B:510:0x09e7 A[Catch: Exception -> 0x0a4c, TryCatch #3 {Exception -> 0x0a4c, blocks: (B:494:0x0991, B:520:0x0a1d, B:521:0x0a20, B:522:0x0a26, B:524:0x0a2e, B:526:0x0a32, B:527:0x0a47, B:528:0x0a4b, B:507:0x09da, B:508:0x09dd, B:510:0x09e7, B:512:0x09f1, B:515:0x0a07, B:516:0x0a14, B:518:0x0a18, B:519:0x0a1c, B:501:0x09c7, B:502:0x09ca, B:496:0x0999, B:498:0x09b2, B:504:0x09cd), top: B:701:0x0987 }] */
    /* JADX WARN: Code duplicated, block: B:512:0x09f1 A[Catch: Exception -> 0x0a4c, TryCatch #3 {Exception -> 0x0a4c, blocks: (B:494:0x0991, B:520:0x0a1d, B:521:0x0a20, B:522:0x0a26, B:524:0x0a2e, B:526:0x0a32, B:527:0x0a47, B:528:0x0a4b, B:507:0x09da, B:508:0x09dd, B:510:0x09e7, B:512:0x09f1, B:515:0x0a07, B:516:0x0a14, B:518:0x0a18, B:519:0x0a1c, B:501:0x09c7, B:502:0x09ca, B:496:0x0999, B:498:0x09b2, B:504:0x09cd), top: B:701:0x0987 }] */
    /* JADX WARN: Code duplicated, block: B:514:0x0a06 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:515:0x0a07 A[Catch: Exception -> 0x0a4c, TryCatch #3 {Exception -> 0x0a4c, blocks: (B:494:0x0991, B:520:0x0a1d, B:521:0x0a20, B:522:0x0a26, B:524:0x0a2e, B:526:0x0a32, B:527:0x0a47, B:528:0x0a4b, B:507:0x09da, B:508:0x09dd, B:510:0x09e7, B:512:0x09f1, B:515:0x0a07, B:516:0x0a14, B:518:0x0a18, B:519:0x0a1c, B:501:0x09c7, B:502:0x09ca, B:496:0x0999, B:498:0x09b2, B:504:0x09cd), top: B:701:0x0987 }] */
    /* JADX WARN: Code duplicated, block: B:516:0x0a14 A[Catch: Exception -> 0x0a4c, TryCatch #3 {Exception -> 0x0a4c, blocks: (B:494:0x0991, B:520:0x0a1d, B:521:0x0a20, B:522:0x0a26, B:524:0x0a2e, B:526:0x0a32, B:527:0x0a47, B:528:0x0a4b, B:507:0x09da, B:508:0x09dd, B:510:0x09e7, B:512:0x09f1, B:515:0x0a07, B:516:0x0a14, B:518:0x0a18, B:519:0x0a1c, B:501:0x09c7, B:502:0x09ca, B:496:0x0999, B:498:0x09b2, B:504:0x09cd), top: B:701:0x0987 }] */
    /* JADX WARN: Code duplicated, block: B:518:0x0a18 A[Catch: Exception -> 0x0a4c, TryCatch #3 {Exception -> 0x0a4c, blocks: (B:494:0x0991, B:520:0x0a1d, B:521:0x0a20, B:522:0x0a26, B:524:0x0a2e, B:526:0x0a32, B:527:0x0a47, B:528:0x0a4b, B:507:0x09da, B:508:0x09dd, B:510:0x09e7, B:512:0x09f1, B:515:0x0a07, B:516:0x0a14, B:518:0x0a18, B:519:0x0a1c, B:501:0x09c7, B:502:0x09ca, B:496:0x0999, B:498:0x09b2, B:504:0x09cd), top: B:701:0x0987 }] */
    /* JADX WARN: Code duplicated, block: B:524:0x0a2e A[Catch: Exception -> 0x0a4c, TryCatch #3 {Exception -> 0x0a4c, blocks: (B:494:0x0991, B:520:0x0a1d, B:521:0x0a20, B:522:0x0a26, B:524:0x0a2e, B:526:0x0a32, B:527:0x0a47, B:528:0x0a4b, B:507:0x09da, B:508:0x09dd, B:510:0x09e7, B:512:0x09f1, B:515:0x0a07, B:516:0x0a14, B:518:0x0a18, B:519:0x0a1c, B:501:0x09c7, B:502:0x09ca, B:496:0x0999, B:498:0x09b2, B:504:0x09cd), top: B:701:0x0987 }] */
    /* JADX WARN: Code duplicated, block: B:526:0x0a32 A[Catch: Exception -> 0x0a4c, TryCatch #3 {Exception -> 0x0a4c, blocks: (B:494:0x0991, B:520:0x0a1d, B:521:0x0a20, B:522:0x0a26, B:524:0x0a2e, B:526:0x0a32, B:527:0x0a47, B:528:0x0a4b, B:507:0x09da, B:508:0x09dd, B:510:0x09e7, B:512:0x09f1, B:515:0x0a07, B:516:0x0a14, B:518:0x0a18, B:519:0x0a1c, B:501:0x09c7, B:502:0x09ca, B:496:0x0999, B:498:0x09b2, B:504:0x09cd), top: B:701:0x0987 }] */
    /* JADX WARN: Code duplicated, block: B:527:0x0a47 A[Catch: Exception -> 0x0a4c, TryCatch #3 {Exception -> 0x0a4c, blocks: (B:494:0x0991, B:520:0x0a1d, B:521:0x0a20, B:522:0x0a26, B:524:0x0a2e, B:526:0x0a32, B:527:0x0a47, B:528:0x0a4b, B:507:0x09da, B:508:0x09dd, B:510:0x09e7, B:512:0x09f1, B:515:0x0a07, B:516:0x0a14, B:518:0x0a18, B:519:0x0a1c, B:501:0x09c7, B:502:0x09ca, B:496:0x0999, B:498:0x09b2, B:504:0x09cd), top: B:701:0x0987 }] */
    /* JADX WARN: Code duplicated, block: B:591:0x0b75  */
    /* JADX WARN: Code duplicated, block: B:594:0x0b7a  */
    /* JADX WARN: Code duplicated, block: B:694:0x0dea A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:698:0x0767 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:703:0x06e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:706:0x075e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:712:0x06fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:739:0x0736 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:740:0x0736 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:742:0x0736 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x0898, code lost:
    
        if (X.AbstractC1602L6v.A1Z(r21.A01) != false) goto L452;
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x08bc, code lost:
    
        if (X.AbstractC1602L6v.A1Z(r21.A01) != false) goto L452;
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x08be, code lost:
    
        r21.A00 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x08c6, code lost:
    
        if (X.1yl.A01(r21, 200) != r1) goto L456;
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x08c8, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x096f, code lost:
    
        if (r6.collect(r2, r21) == r1) goto L483;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:142:0x0333, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:315:0x06d5, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 3664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NI9.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI9(Object obj, Object obj2, Object obj3, Object obj4, 5Bx r6, int i) {
        super(2, r6);
        this.$t = i;
        this.A03 = obj3;
        this.A04 = obj4;
        this.A02 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI9(Object obj, 5Bx r3, int i) {
        super(2, r3);
        this.$t = i;
        this.A04 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI9(Object obj, Object obj2, 5Bx r4, Object obj3, int i) {
        super(2, r4);
        this.$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A03 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI9(Object obj, Object obj2, Object obj3, 5Bx r5, int i) {
        super(2, r5);
        this.$t = i;
        this.A04 = obj3;
        this.A02 = obj2;
        this.A01 = obj;
    }
}
