package X;

import android.graphics.Bitmap;
import app.hushmessenger.extension.TonePalette;
import com.facebook.cameracore.ardelivery.model.ARCapabilityMinVersionModeling;
import com.facebook.cameracore.ardelivery.model.AREffectAsyncAsset;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.model.SparkVisionCapability;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import com.meta.metaai.components.voice.viewmodel.LinkAwareSupportToastScheduler;
import com.meta.metaai.task.core.data.TaskRepository;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHk extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHk(Object obj, Object obj2, Object obj3, 5Bx r5, int i) {
        super(2, r5);
        this.$t = i;
        this.A08 = obj2;
        this.A07 = obj3;
        this.A06 = obj;
    }

    public final 5Bx create(Object obj, 5Bx r13) {
        Object obj2;
        Object obj3;
        Object obj4;
        int i;
        switch (this.$t) {
            case 0:
                1G5 r6 = (1G5) this.A04;
                NHk nHk = new NHk((LinkAwareSupportToastScheduler) this.A08, r13, (1xf) this.A02, r6, (1G5) this.A03, (1G5) this.A01, (1G5) this.A07, (1G5) this.A06);
                nHk.A05 = obj;
                return nHk;
            case TonePalette.NEUTRAL /* 1 */:
                NHk nHk2 = new NHk(this.A06, this.A08, this.A07, r13, 1);
                nHk2.A01 = obj;
                return nHk2;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj2 = this.A08;
                obj4 = this.A06;
                obj3 = this.A07;
                i = 2;
                break;
            case 3:
                obj2 = this.A08;
                obj3 = this.A07;
                obj4 = this.A06;
                i = 3;
                break;
            default:
                obj2 = this.A08;
                obj3 = this.A07;
                obj4 = this.A06;
                i = 4;
                break;
        }
        return new NHk(obj4, obj2, obj3, r13, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:134:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:217:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:221:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:223:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:253:0x0696 A[Catch: all -> 0x073c, TryCatch #2 {all -> 0x073c, IOException -> 0x068a, blocks: (B:248:0x0683, B:249:0x0686, B:251:0x0691, B:253:0x0696, B:255:0x069d, B:257:0x06a5, B:259:0x06ab, B:260:0x06b2, B:262:0x06b8, B:264:0x06c3, B:266:0x06c9, B:267:0x06cc, B:268:0x06cf, B:272:0x06eb, B:274:0x06f2, B:276:0x070d, B:278:0x0713, B:279:0x0716, B:280:0x0719, B:271:0x06dc, B:282:0x0723, B:283:0x0728, B:287:0x0733, B:290:0x0736, B:291:0x0737, B:270:0x06d5, B:245:0x0670, B:250:0x068a, B:284:0x0729, B:286:0x0730), top: B:297:0x0627 }] */
    /* JADX WARN: Code duplicated, block: B:270:0x06d5 A[Catch: all -> 0x073c, TryCatch #2 {all -> 0x073c, IOException -> 0x068a, blocks: (B:248:0x0683, B:249:0x0686, B:251:0x0691, B:253:0x0696, B:255:0x069d, B:257:0x06a5, B:259:0x06ab, B:260:0x06b2, B:262:0x06b8, B:264:0x06c3, B:266:0x06c9, B:267:0x06cc, B:268:0x06cf, B:272:0x06eb, B:274:0x06f2, B:276:0x070d, B:278:0x0713, B:279:0x0716, B:280:0x0719, B:271:0x06dc, B:282:0x0723, B:283:0x0728, B:287:0x0733, B:290:0x0736, B:291:0x0737, B:270:0x06d5, B:245:0x0670, B:250:0x068a, B:284:0x0729, B:286:0x0730), top: B:297:0x0627 }] */
    /* JADX WARN: Code duplicated, block: B:272:0x06eb A[Catch: all -> 0x073c, LOOP:17: B:272:0x06eb->B:279:0x0716, LOOP_START, PHI: r12
      0x06eb: PHI (r12v2 int) = (r12v0 int), (r12v3 int) binds: [B:269:0x06d3, B:279:0x0716] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x073c, IOException -> 0x068a, blocks: (B:248:0x0683, B:249:0x0686, B:251:0x0691, B:253:0x0696, B:255:0x069d, B:257:0x06a5, B:259:0x06ab, B:260:0x06b2, B:262:0x06b8, B:264:0x06c3, B:266:0x06c9, B:267:0x06cc, B:268:0x06cf, B:272:0x06eb, B:274:0x06f2, B:276:0x070d, B:278:0x0713, B:279:0x0716, B:280:0x0719, B:271:0x06dc, B:282:0x0723, B:283:0x0728, B:287:0x0733, B:290:0x0736, B:291:0x0737, B:270:0x06d5, B:245:0x0670, B:250:0x068a, B:284:0x0729, B:286:0x0730), top: B:297:0x0627 }] */
    /* JADX WARN: Code duplicated, block: B:274:0x06f2 A[Catch: all -> 0x073c, TryCatch #2 {all -> 0x073c, IOException -> 0x068a, blocks: (B:248:0x0683, B:249:0x0686, B:251:0x0691, B:253:0x0696, B:255:0x069d, B:257:0x06a5, B:259:0x06ab, B:260:0x06b2, B:262:0x06b8, B:264:0x06c3, B:266:0x06c9, B:267:0x06cc, B:268:0x06cf, B:272:0x06eb, B:274:0x06f2, B:276:0x070d, B:278:0x0713, B:279:0x0716, B:280:0x0719, B:271:0x06dc, B:282:0x0723, B:283:0x0728, B:287:0x0733, B:290:0x0736, B:291:0x0737, B:270:0x06d5, B:245:0x0670, B:250:0x068a, B:284:0x0729, B:286:0x0730), top: B:297:0x0627 }] */
    /* JADX WARN: Code duplicated, block: B:276:0x070d A[Catch: all -> 0x073c, TryCatch #2 {all -> 0x073c, IOException -> 0x068a, blocks: (B:248:0x0683, B:249:0x0686, B:251:0x0691, B:253:0x0696, B:255:0x069d, B:257:0x06a5, B:259:0x06ab, B:260:0x06b2, B:262:0x06b8, B:264:0x06c3, B:266:0x06c9, B:267:0x06cc, B:268:0x06cf, B:272:0x06eb, B:274:0x06f2, B:276:0x070d, B:278:0x0713, B:279:0x0716, B:280:0x0719, B:271:0x06dc, B:282:0x0723, B:283:0x0728, B:287:0x0733, B:290:0x0736, B:291:0x0737, B:270:0x06d5, B:245:0x0670, B:250:0x068a, B:284:0x0729, B:286:0x0730), top: B:297:0x0627 }] */
    /* JADX WARN: Code duplicated, block: B:278:0x0713 A[Catch: all -> 0x073c, LOOP:18: B:275:0x070b->B:278:0x0713, LOOP_END, TryCatch #2 {all -> 0x073c, IOException -> 0x068a, blocks: (B:248:0x0683, B:249:0x0686, B:251:0x0691, B:253:0x0696, B:255:0x069d, B:257:0x06a5, B:259:0x06ab, B:260:0x06b2, B:262:0x06b8, B:264:0x06c3, B:266:0x06c9, B:267:0x06cc, B:268:0x06cf, B:272:0x06eb, B:274:0x06f2, B:276:0x070d, B:278:0x0713, B:279:0x0716, B:280:0x0719, B:271:0x06dc, B:282:0x0723, B:283:0x0728, B:287:0x0733, B:290:0x0736, B:291:0x0737, B:270:0x06d5, B:245:0x0670, B:250:0x068a, B:284:0x0729, B:286:0x0730), top: B:297:0x0627 }] */
    /* JADX WARN: Code duplicated, block: B:286:0x0730 A[Catch: all -> 0x0735, Merged into TryCatch #2 {all -> 0x073c, IOException -> 0x068a, blocks: (B:248:0x0683, B:249:0x0686, B:251:0x0691, B:253:0x0696, B:255:0x069d, B:257:0x06a5, B:259:0x06ab, B:260:0x06b2, B:262:0x06b8, B:264:0x06c3, B:266:0x06c9, B:267:0x06cc, B:268:0x06cf, B:272:0x06eb, B:274:0x06f2, B:276:0x070d, B:278:0x0713, B:279:0x0716, B:280:0x0719, B:271:0x06dc, B:282:0x0723, B:283:0x0728, B:287:0x0733, B:290:0x0736, B:291:0x0737, B:270:0x06d5, B:245:0x0670, B:250:0x068a, B:284:0x0729, B:286:0x0730), top: B:297:0x0627 }, TRY_LEAVE] */
    /* JADX WARN: Code duplicated, block: B:299:0x0729 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:? A[LOOP:9: B:127:0x03be->B:333:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:0x0719 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:353:0x0716 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.Frn] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r2v67 */
    public final Object invokeSuspend(Object obj) throws 0S4 {
        MNP mnp;
        MNO mno;
        C4678MZb c4678MZb;
        C4678MZb c4678MZb2;
        int i;
        C4658MYg c4658MYg;
        Function1 function1;
        MOE moe;
        Frn frn;
        C3912M4c c3912M4c;
        1G5 r2;
        long jA09;
        C4417MOs c4417MOs;
        B1W b1wA01;
        TaskViewModel taskViewModel;
        C4816Mc8 c4816Mc8A00;
        1X3 r4;
        Function0 function0;
        Object value;
        N7E n7e;
        List listSingletonList;
        Yoq yoq;
        Object value2;
        N7F n7f;
        InterfaceC6798NVt interfaceC6798NVtB0v;
        InterfaceC6922NaD interfaceC6922NaDBZW;
        InterfaceC6921NaC interfaceC6921NaCB8G;
        InterfaceC6974Nb3 interfaceC6974Nb3CWJ;
        VersionedCapability versionedCapabilityFromServerValue;
        TaskViewModel taskViewModel2;
        C4816Mc8 c4816Mc8A01;
        Function1 function2;
        Object value3;
        N7E n7e2;
        Object value4;
        N7G n7g;
        Object objInvoke = obj;
        switch (this.$t) {
            case 0:
                C5338Mmi c5338Mmi = (C5338Mmi) this.A05;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objInvoke);
                String str = c5338Mmi.A0H;
                List list = c5338Mmi.A0M;
                AbstractC4520MSx abstractC4520MSx = c5338Mmi.A08;
                if (!(abstractC4520MSx instanceof C3914M4e) && !(abstractC4520MSx instanceof M4Y)) {
                    if (((1G5) this.A04).element == null && !list.isEmpty()) {
                        ((1G5) this.A04).element = 7Br.A0w(((LinkAwareSupportToastScheduler) this.A08).A00.now());
                        ((1G5) this.A03).element = 7Br.A0w(((C4417MOs) list.get(0)).A03);
                    }
                    Object obj2 = null;
                    if (((1G5) this.A01).element == null && str != null && (b1wA01 = 19A.A01(str, LinkAwareSupportToastScheduler.A01)) != null) {
                        1G5 r7 = (1G5) this.A01;
                        1G5 r3 = (1G5) this.A06;
                        r7.element = 7Br.A0v(((5lX) b1wA01.A02()).A00);
                        r3.element = str;
                    }
                    Number number = (Number) ((1G5) this.A01).element;
                    if (number == null) {
                        c3912M4c = C3912M4c.A00;
                        if (csz.areEqual(abstractC4520MSx, c3912M4c)) {
                            ((1xf) this.A02).element = true;
                        }
                        if (((1xf) this.A02).element) {
                        }
                        return false;
                    }
                    Number number2 = (Number) ((1G5) this.A04).element;
                    Number number3 = (Number) ((1G5) this.A03).element;
                    if (number2 != null && number3 != null) {
                        for (Object obj3 : list) {
                            C4417MOs c4417MOs2 = (C4417MOs) obj3;
                            int i2 = c4417MOs2.A01;
                            int iIntValue = number.intValue();
                            if (i2 <= iIntValue && c4417MOs2.A00 > iIntValue) {
                                obj2 = obj3;
                                c4417MOs = (C4417MOs) obj2;
                                if (c4417MOs != null) {
                                    long jNow = ((LinkAwareSupportToastScheduler) this.A08).A00.now();
                                    long jLongValue = c4417MOs.A03 - number3.longValue();
                                    long jLongValue2 = jNow - number2.longValue();
                                    r2 = (1G5) this.A07;
                                    jA09 = 1Zw.A09(jLongValue - jLongValue2, 8000L);
                                }
                            }
                        }
                        c4417MOs = (C4417MOs) obj2;
                        if (c4417MOs != null) {
                            long jNow2 = ((LinkAwareSupportToastScheduler) this.A08).A00.now();
                            long jLongValue3 = c4417MOs.A03 - number3.longValue();
                            long jLongValue4 = jNow2 - number2.longValue();
                            r2 = (1G5) this.A07;
                            jA09 = 1Zw.A09(jLongValue3 - jLongValue4, 8000L);
                        }
                    }
                    if (str == null || str.equals(((1G5) this.A06).element)) {
                        c3912M4c = C3912M4c.A00;
                        if (csz.areEqual(abstractC4520MSx, c3912M4c)) {
                            ((1xf) this.A02).element = true;
                        }
                        if (((1xf) this.A02).element || csz.areEqual(abstractC4520MSx, c3912M4c)) {
                            return false;
                        }
                    }
                    r2 = (1G5) this.A07;
                    jA09 = 0;
                    r2.element = 7Br.A0w(jA09);
                }
                return true;
            case TonePalette.NEUTRAL /* 1 */:
                5zU r1 = (5zU) this.A01;
                1HI r5 = 1HI.A02;
                Frn frn2 = this.A00;
                Bitmap bitmap = null;
                try {
                    if (frn2 != 0) {
                        if (frn2 != 1) {
                            moe = (MOE) this.A04;
                            c4658MYg = (C4658MYg) this.A03;
                            Frn frn3 = (Frn) this.A02;
                            04M.A01(objInvoke);
                            frn2 = frn3;
                        } else {
                            moe = (MOE) this.A05;
                            c4658MYg = (C4658MYg) this.A04;
                            function1 = (Function1) this.A03;
                            Frn frn4 = (Frn) this.A02;
                            04M.A01(objInvoke);
                            frn = frn4;
                        }
                        bitmap = (Bitmap) objInvoke;
                        frn2 = frn2;
                        1F0.A06(r1);
                        if (bitmap != null) {
                            int i3 = 0;
                            if (bitmap.hasAlpha() || bitmap.getConfig() != Bitmap.Config.ARGB_8888 || bitmap.getWidth() <= 0) {
                                mnp = new MNP();
                                mnp.A01 = 0;
                            } else {
                                int width = bitmap.getWidth();
                                int[] iArr = new int[width];
                                for (int i4 = 0; i4 < bitmap.getHeight(); i4++) {
                                    bitmap.getPixels(iArr, 0, width, 0, i4, width, 1);
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 < width) {
                                            if ((iArr[i5] >>> 24) == 0) {
                                                i5++;
                                            } else if (i4 == bitmap.getHeight()) {
                                                mnp = new MNP();
                                                mnp.A01 = 0;
                                            } else {
                                                while (i3 < bitmap.getHeight() - i4) {
                                                    bitmap.getPixels(iArr, 0, width, 0, (bitmap.getHeight() - i3) - 1, width, 1);
                                                    i = 0;
                                                    while (true) {
                                                        if (i < width) {
                                                            i3++;
                                                        } else if ((iArr[i] >>> 24) == 0) {
                                                            i++;
                                                        } else {
                                                            mnp = new MNP();
                                                            mnp.A01 = i4;
                                                        }
                                                    }
                                                }
                                                mnp = new MNP();
                                                mnp.A01 = i4;
                                            }
                                        }
                                    }
                                }
                                if (i4 == bitmap.getHeight()) {
                                    mnp = new MNP();
                                    mnp.A01 = 0;
                                } else {
                                    while (i3 < bitmap.getHeight() - i4) {
                                        bitmap.getPixels(iArr, 0, width, 0, (bitmap.getHeight() - i3) - 1, width, 1);
                                        i = 0;
                                        while (true) {
                                            if (i < width) {
                                                i3++;
                                            } else if ((iArr[i] >>> 24) == 0) {
                                                i++;
                                            } else {
                                                mnp = new MNP();
                                                mnp.A01 = i4;
                                            }
                                        }
                                    }
                                    mnp = new MNP();
                                    mnp.A01 = i4;
                                }
                            }
                            mnp.A00 = i3;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            mno = new MNO();
                            mno.A00 = bitmap;
                            mno.A01 = mnp;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            1F0.A06(r1);
                            c4678MZb = c4658MYg.A00;
                            synchronized (c4678MZb) {
                                c4678MZb.A00(mno, moe);
                                c4678MZb2 = c4658MYg.A01;
                                if (c4678MZb2 != null) {
                                    c4678MZb2.A00(mno, moe);
                                }
                                break;
                            }
                        }
                        return bitmap;
                    }
                    04M.A01(objInvoke);
                    c4658MYg = (C4658MYg) this.A08;
                    Frn frn5 = c4658MYg.A04;
                    function1 = (Function1) this.A07;
                    moe = (MOE) this.A06;
                    this.A01 = r1;
                    this.A02 = frn5;
                    this.A03 = function1;
                    this.A04 = c4658MYg;
                    this.A05 = moe;
                    this.A00 = 1;
                    Object objA5T = frn5.A5T(this);
                    frn = frn5;
                    if (objA5T == r5) {
                        return r5;
                    }
                    this.A01 = r1;
                    this.A02 = frn;
                    this.A03 = c4658MYg;
                    this.A04 = moe;
                    this.A05 = null;
                    this.A00 = 2;
                    objInvoke = function1.invoke(this);
                    frn2 = frn;
                    if (objInvoke == r5) {
                        return r5;
                    }
                    bitmap = (Bitmap) objInvoke;
                    frn2 = frn2;
                    break;
                } catch (IOException unused) {
                    0sS.A0F("InlineLatexBitmapCache", "Failed to load inline LaTeX image");
                    frn2 = frn2;
                } finally {
                    frn2.release();
                }
                1F0.A06(r1);
                if (bitmap != null) {
                    int i6 = 0;
                    if (bitmap.hasAlpha()) {
                        mnp = new MNP();
                        mnp.A01 = 0;
                    } else {
                        mnp = new MNP();
                        mnp.A01 = 0;
                    }
                    mnp.A00 = i6;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    mno = new MNO();
                    mno.A00 = bitmap;
                    mno.A01 = mnp;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    1F0.A06(r1);
                    c4678MZb = c4658MYg.A00;
                    synchronized (c4678MZb) {
                        c4678MZb.A00(mno, moe);
                        c4678MZb2 = c4658MYg.A01;
                        if (c4678MZb2 != null) {
                            c4678MZb2.A00(mno, moe);
                        }
                        break;
                    }
                }
                return bitmap;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                1HI r6 = 1HI.A02;
                int i7 = this.A00;
                if (i7 == 0) {
                    04M.A01(objInvoke);
                    bkg bkgVar = (bkg) this.A08;
                    InterfaceC6707NSb interfaceC6707NSb = bkgVar.A04;
                    csz.A0q(interfaceC6707NSb, 0);
                    java.util.Map mapA00 = BMQ.A00(bkgVar.A00, (BRo) 1DJ.A06(interfaceC6707NSb, 213041));
                    csz.A0a(mapA00);
                    1bk r8 = C5P.A00(mapA00);
                    GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                    csz.A0q(bkgVar.A04, 0);
                    C3916M4g c3916M4g = C3916M4g.A00;
                    graphQlQueryParamSetA0Q.A06("id", 18k.A1Y(1B2.A09(), 36318793212704702L) ? "514103198082567" : "1508018619809563");
                    graphQlQueryParamSetA0Q.A01(r8, ANQ.A00(132));
                    1ck r9 = 7Br.A0O(graphQlQueryParamSetA0Q, new 1cj(C2217LWg.class, "FBMEmuEffectQuery", (String) null, "fbandroid", NK9.A00, -105963528, 0, 2501093043L, 2501093043L, false));
                    ((3D3) r9).A03 = 18k.A0J(18l.A0N(bkgVar.A04, 0), 36600268189537581L);
                    r9.A06(18k.A0J(18l.A0N(bkgVar.A04, 0), 36600268189603118L));
                    Mm8.A02(EnumC4244MHt.A0k, (Mm8) this.A06);
                    SettableFuture settableFutureA00 = 34p.A00(7Bt.A0W(interfaceC6707NSb), r9);
                    this.A01 = null;
                    this.A02 = null;
                    this.A03 = null;
                    this.A04 = null;
                    this.A05 = null;
                    this.A00 = 1;
                    objInvoke = 4li.A00(settableFutureA00, this);
                    if (objInvoke == r6) {
                        return r6;
                    }
                } else {
                    if (i7 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objInvoke);
                }
                Mm8 mm8 = (Mm8) this.A06;
                Mm8.A02(EnumC4244MHt.A0j, mm8);
                InterfaceC6799NVu interfaceC6799NVu = (InterfaceC6799NVu) ((63B) objInvoke).Cue();
                if (interfaceC6799NVu == null || (interfaceC6798NVtB0v = interfaceC6799NVu.B0v()) == null || (interfaceC6922NaDBZW = interfaceC6798NVtB0v.BZW()) == null || (interfaceC6921NaCB8G = interfaceC6922NaDBZW.B8G()) == null || (interfaceC6974Nb3CWJ = interfaceC6921NaCB8G.CWJ()) == null) {
                    ((Function1) this.A07).invoke(M63.A00);
                } else {
                    ARRequestAsset.CompressionMethod compressionMethodFromString = interfaceC6974Nb3CWJ.BK7() != null ? ARRequestAsset.CompressionMethod.fromString(String.valueOf(interfaceC6974Nb3CWJ.BK7())) : ARRequestAsset.CompressionMethod.ZIP;
                    ImmutableList<InterfaceC6920NaB> immutableListBZY = interfaceC6974Nb3CWJ.BZY();
                    ArrayList arrayListA02 = 39B.A02(immutableListBZY);
                    for (InterfaceC6920NaB interfaceC6920NaB : immutableListBZY) {
                        String id = interfaceC6920NaB.getId();
                        if (id == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        String strBBt = interfaceC6920NaB.BBt();
                        if (strBBt == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        ImmutableList immutableListDAA = interfaceC6920NaB.DAA();
                        String uri = interfaceC6920NaB.getUri();
                        if (uri == null) {
                            throw 001.A0Q("Required value was null.");
                        }
                        arrayListA02.add(new AREffectAsyncAsset(id, strBBt, immutableListDAA, uri, compressionMethodFromString, false));
                    }
                    String name = interfaceC6922NaDBZW.getName();
                    if (name == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    String uri2 = interfaceC6974Nb3CWJ.getUri();
                    if (uri2 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    String id2 = interfaceC6922NaDBZW.getId();
                    if (id2 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    String id3 = interfaceC6921NaCB8G.getId();
                    if (id3 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    String strCA8 = interfaceC6974Nb3CWJ.CA8();
                    if (strCA8 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    long jBkY = interfaceC6974Nb3CWJ.BkY();
                    long jDNJ = interfaceC6974Nb3CWJ.DNJ();
                    csz.A0p(compressionMethodFromString);
                    ImmutableList<InterfaceC6869NYm> immutableListBEL = interfaceC6921NaCB8G.BEL();
                    ArrayList arrayListA0z = 001.A0z();
                    for (InterfaceC6869NYm interfaceC6869NYm : immutableListBEL) {
                        String strBEM = interfaceC6869NYm.BEM();
                        if (strBEM != null && (versionedCapabilityFromServerValue = VersionedCapability.fromServerValue(strBEM)) != null) {
                            arrayListA0z.add(new ARCapabilityMinVersionModeling(versionedCapabilityFromServerValue, interfaceC6869NYm.CIB()));
                        }
                    }
                    String strBBt2 = interfaceC6974Nb3CWJ.BBt();
                    if (strBBt2 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    String strC8f = interfaceC6921NaCB8G.C8f();
                    if (strC8f == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    boolean zDxj = interfaceC6974Nb3CWJ.Dxj();
                    boolean zDR1 = interfaceC6922NaDBZW.DR1();
                    bkg bkgVar2 = (bkg) this.A08;
                    cs2 cs2Var = bkgVar2.A01;
                    if (cs2Var == null) {
                        csz.A0x("arEffectController");
                        throw 0S4.createAndThrow();
                    }
                    CrP crP = bkgVar2.A03;
                    csz.A0a(crP);
                    Function1 function3 = (Function1) this.A07;
                    csz.A0g(mm8);
                    csz.A0h(function3);
                    b2f b2fVar = new b2f();
                    b2fVar.A03 = false;
                    b2fVar.A02 = false;
                    b2fVar.A00 = false;
                    b2fVar.A01 = false;
                    cs2Var.FhE(ARRequestAsset.A00(compressionMethodFromString, (SparkVisionCapability) null, name, "ignoredFilename", uri2, id2, id3, strCA8, (String) null, strBBt2, strC8f, arrayListA0z, arrayListA02, jBkY, jDNJ, false, false, zDxj, zDR1), b2fVar, new C5542MrZ(mm8, function3), crP, id2);
                }
                return Unit.INSTANCE;
            case 3:
                1HI r10 = 1HI.A02;
                int i8 = this.A00;
                if (i8 == 0) {
                    04M.A01(objInvoke);
                    taskViewModel = (TaskViewModel) this.A08;
                    c4816Mc8A00 = C5308Mm6.A00(taskViewModel.A07);
                    if (c4816Mc8A00 != null) {
                        r4 = (1X3) this.A07;
                        function0 = (Function0) this.A06;
                        Calendar calendar = Calendar.getInstance();
                        long time = c4816Mc8A00.A05.getTime();
                        long time2 = calendar.getTime().getTime();
                        Yoq yoq2 = taskViewModel.A06;
                        if (time < time2) {
                            do {
                            } while (!C5287MlS.A01(0Rv.A0N, yoq2.getValue(), C6562NMk.A04(r4, 131), function0, yoq2));
                        } else {
                            do {
                                value = yoq2.getValue();
                                n7e = new N7E();
                                n7e.A00 = 2132029827;
                            } while (!AbstractC1600L6t.A1a(value, n7e, yoq2));
                            TaskRepository taskRepository = taskViewModel.A03;
                            String strA01 = (taskViewModel.A0D() && 001.A1W(c4816Mc8A00.A02, MB7.ALL_CHAT_MEMBERS)) ? taskViewModel.A04.A09 : taskViewModel.A04.A01();
                            this.A01 = taskViewModel;
                            this.A02 = r4;
                            this.A03 = function0;
                            this.A04 = c4816Mc8A00;
                            this.A05 = null;
                            this.A00 = 1;
                            objInvoke = taskRepository.A06(c4816Mc8A00, strA01, this);
                            if (objInvoke == r10) {
                                return r10;
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i8 != 1) {
                    throw 18k.A0i();
                }
                c4816Mc8A00 = (C4816Mc8) this.A04;
                function0 = (Function0) this.A03;
                r4 = (1X3) this.A02;
                taskViewModel = (TaskViewModel) this.A01;
                04M.A01(objInvoke);
                String str2 = (String) objInvoke;
                if (str2 != null) {
                    Yoq yoq3 = taskViewModel.A07;
                    boolean z = ((C5308Mm6) yoq3.getValue()).A05 instanceof C4033M9e;
                    MUP mup = ((C5308Mm6) yoq3.getValue()).A05;
                    if (z) {
                        csz.A0t(mup, "null cannot be cast to non-null type com.meta.metaai.task.core.viewmodel.TaskManagementState.Active");
                        List<InterfaceC6718NSm> list2 = ((C4033M9e) mup).A00;
                        ArrayList arrayListA0z2 = 001.A0z();
                        for (InterfaceC6718NSm interfaceC6718NSm : list2) {
                            if (interfaceC6718NSm instanceof N7D) {
                                arrayListA0z2.add(((N7D) interfaceC6718NSm).A01);
                            }
                        }
                        listSingletonList = QJb.A1E(new C4816Mc8(c4816Mc8A00.A01, c4816Mc8A00.A02, str2, c4816Mc8A00.A04, c4816Mc8A00.A05, c4816Mc8A00.A00), arrayListA0z2);
                    } else {
                        if (mup instanceof C4034M9f) {
                            listSingletonList = Collections.singletonList(new C4816Mc8(c4816Mc8A00.A01, c4816Mc8A00.A02, str2, c4816Mc8A00.A04, c4816Mc8A00.A05, c4816Mc8A00.A00));
                        }
                        while (!yoq3.AYl(yoq3.getValue(), C5308Mm6.A01(null, null, null, null, null, AbstractC1600L6t.A0q(yoq3), null, null, 1019, false))) {
                        }
                        yoq = taskViewModel.A06;
                        do {
                            value2 = yoq.getValue();
                            n7f = new N7F();
                            n7f.A00 = str2;
                        } while (!AbstractC1600L6t.A1a(value2, n7f, yoq));
                        r4.invoke(str2, Boolean.valueOf(c4816Mc8A00.A02 == MB7.ALL_CHAT_MEMBERS), c4816Mc8A00.A01.toString(), c4816Mc8A00.A04);
                    }
                    TaskViewModel.A08(taskViewModel, listSingletonList);
                    while (!yoq3.AYl(yoq3.getValue(), C5308Mm6.A01(null, null, null, null, null, AbstractC1600L6t.A0q(yoq3), null, null, 1019, false))) {
                    }
                    yoq = taskViewModel.A06;
                    do {
                        value2 = yoq.getValue();
                        n7f = new N7F();
                        n7f.A00 = str2;
                    } while (!AbstractC1600L6t.A1a(value2, n7f, yoq));
                    r4.invoke(str2, Boolean.valueOf(c4816Mc8A00.A02 == MB7.ALL_CHAT_MEMBERS), c4816Mc8A00.A01.toString(), c4816Mc8A00.A04);
                } else {
                    Yoq yoq4 = taskViewModel.A06;
                    do {
                    } while (!C5287MlS.A01(0Rv.A00, yoq4.getValue(), C6562NMk.A04(r4, 132), function0, yoq4));
                    function0.invoke();
                }
                return Unit.INSTANCE;
            default:
                1HI r11 = 1HI.A02;
                int i9 = this.A00;
                if (i9 == 0) {
                    04M.A01(objInvoke);
                    taskViewModel2 = (TaskViewModel) this.A08;
                    c4816Mc8A01 = C5308Mm6.A00(taskViewModel2.A07);
                    if (c4816Mc8A01 != null) {
                        function2 = (Function1) this.A07;
                        function0 = (Function0) this.A06;
                        Calendar calendar2 = Calendar.getInstance();
                        long time3 = c4816Mc8A01.A05.getTime();
                        long time4 = calendar2.getTime().getTime();
                        Yoq yoq5 = taskViewModel2.A06;
                        if (time3 < time4) {
                            do {
                            } while (!C5287MlS.A01(0Rv.A0Y, yoq5.getValue(), C6562NMk.A04(function2, 133), function0, yoq5));
                        } else {
                            do {
                                value3 = yoq5.getValue();
                                n7e2 = new N7E();
                                n7e2.A00 = 2132029871;
                            } while (!AbstractC1600L6t.A1a(value3, n7e2, yoq5));
                            TaskRepository taskRepository2 = taskViewModel2.A03;
                            this.A01 = taskViewModel2;
                            this.A02 = function2;
                            this.A03 = function0;
                            this.A04 = c4816Mc8A01;
                            this.A05 = null;
                            this.A00 = 1;
                            objInvoke = taskRepository2.A07(c4816Mc8A01, this);
                            if (objInvoke == r11) {
                                return r11;
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i9 != 1) {
                    throw 18k.A0i();
                }
                c4816Mc8A01 = (C4816Mc8) this.A04;
                function0 = (Function0) this.A03;
                function2 = (Function1) this.A02;
                taskViewModel2 = (TaskViewModel) this.A01;
                04M.A01(objInvoke);
                02y r12 = (02y) objInvoke;
                if (001.A1V(r12.first)) {
                    Yoq yoq6 = taskViewModel2.A07;
                    if (((C5308Mm6) yoq6.getValue()).A05 != null) {
                        List<Object> listA00 = MUP.A00(yoq6);
                        ArrayList arrayListA03 = 39B.A02(listA00);
                        for (Object n7d : listA00) {
                            if (n7d instanceof N7D) {
                                N7D n7d2 = (N7D) n7d;
                                if (n7d2.A01.A03.equals(c4816Mc8A01.A03)) {
                                    n7d = new N7D(c4816Mc8A01, n7d2.A00, n7d2.A02);
                                }
                            }
                            arrayListA03.add(n7d);
                        }
                        do {
                        } while (!yoq6.AYl(yoq6.getValue(), C5308Mm6.A01(null, null, null, null, new C4033M9e(arrayListA03), AbstractC1600L6t.A0q(yoq6), null, null, 1018, false)));
                    }
                    while (!AbstractC1602L6v.A1a(taskViewModel2.A06)) {
                    }
                    18l.A1V(c4816Mc8A01.A02 == MB7.ALL_CHAT_MEMBERS, function2);
                } else {
                    Yoq yoq7 = taskViewModel2.A06;
                    do {
                        value4 = yoq7.getValue();
                        C5287MlS c5287MlS = new C5287MlS(0Rv.A0C, (String) r12.second, C6562NMk.A04(function2, 134), function0);
                        n7g = new N7G();
                        n7g.A00 = c5287MlS;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } while (!yoq7.AYl(value4, n7g));
                    function0.invoke();
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHk(LinkAwareSupportToastScheduler linkAwareSupportToastScheduler, 5Bx r3, 1xf r4, 1G5 r5, 1G5 r6, 1G5 r7, 1G5 r8, 1G5 r9) {
        super(2, r3);
        this.$t = 0;
        this.A04 = r5;
        this.A08 = linkAwareSupportToastScheduler;
        this.A03 = r6;
        this.A01 = r7;
        this.A07 = r8;
        this.A06 = r9;
        this.A02 = r4;
    }
}
