package com.facebook.rp.platform.ui.participant.video.surfaceview;

import X.001;
import X.04M;
import X.18k;
import X.18l;
import X.1G5;
import X.1G9;
import X.1HI;
import X.1xf;
import X.4de;
import X.4nq;
import X.4sK;
import X.5Bx;
import X.7Br;
import X.HqR;
import X.HqV;
import X.IoM;
import X.Kf3;
import X.KlA;
import X.Vuz;
import X.bIt;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.webrtc.EglBase;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.rp.platform.ui.participant.video.surfaceview.SurfaceViewVideoViewController$startRenderingAsync$1", f = "SurfaceViewVideoViewController.kt", l = {288, 292, 294, 299, 338, 315, 327, 338, 338}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class SurfaceViewVideoViewController$startRenderingAsync$1 extends Vuz implements fum {
    public final /* synthetic */ IoM $asyncConfig;
    public final /* synthetic */ long $startIntentGeneration;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public int label;
    public final /* synthetic */ SurfaceViewVideoViewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SurfaceViewVideoViewController$startRenderingAsync$1(IoM ioM, SurfaceViewVideoViewController surfaceViewVideoViewController, 5Bx r4, long j) {
        super(2, r4);
        this.this$0 = surfaceViewVideoViewController;
        this.$asyncConfig = ioM;
        this.$startIntentGeneration = j;
    }

    public final 5Bx create(Object obj, 5Bx r8) {
        return new SurfaceViewVideoViewController$startRenderingAsync$1(this.$asyncConfig, this.this$0, r8, this.$startIntentGeneration);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0170 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0166  */
    /* JADX WARN: Code duplicated, block: B:55:0x018f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0199 A[Catch: all -> 0x01c8, CancellationException -> 0x01ca, TRY_ENTER, TryCatch #13 {CancellationException -> 0x01ca, all -> 0x01c8, blocks: (B:50:0x0168, B:60:0x0199), top: B:116:0x0168 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x020b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0259  */
    /* JADX WARN: Code duplicated, block: B:86:0x0295 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:98:0x02ff A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [int] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.1xf] */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.1xf] */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.1xf] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39 */
    public final Object invokeSuspend(Object obj) throws Throwable {
        1xf r9;
        1xf r7;
        1G5 r4;
        1xf r3;
        1xf r2;
        1xf r1;
        SurfaceViewVideoViewController surfaceViewVideoViewController;
        IoM ioM;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        4nq r6;
        Kf3 kf3;
        4nq r5;
        Kf3 kf4;
        int i;
        EglBase eglBase;
        Object eglBaseContext;
        1xf r0;
        1xf r8;
        boolean zA1V;
        SurfaceViewVideoViewController surfaceViewVideoViewController2;
        4sK r12;
        1xf r10;
        Object objA01 = obj;
        1HI r11 = 1HI.A02;
        1xf r13 = this.label;
        try {
            try {
                switch (r13) {
                    case 0:
                        04M.A01(objA01);
                        1xf r14 = new 1xf();
                        r1 = new 1xf();
                        r2 = new 1xf();
                        r3 = new 1xf();
                        r4 = 7Br.A1D();
                        r7 = new 1xf();
                        r9 = new 1xf();
                        synchronized (bIt.class) {
                            eglBase = bIt.A01;
                            if (eglBase == null) {
                                eglBase = null;
                            } else {
                                bIt.A00++;
                            }
                        }
                        try {
                            18l.A1V(001.A1T(eglBase), this.this$0.A0E);
                            break;
                        } catch (Throwable th) {
                            4de.A00.A04("SurfaceViewVideoViewController", "Remote video EGL reuse callback failed", th);
                        }
                        if (eglBase != null) {
                            r14.element = true;
                            eglBaseContext = eglBase.getEglBaseContext();
                            r0 = r14;
                        } else {
                            4sK r15 = this.$asyncConfig.A00;
                            HqR hqR = new HqR(r14, this.this$0, (5Bx) null, 78);
                            this.L$0 = r14;
                            this.L$1 = r1;
                            this.L$2 = r2;
                            this.L$3 = r3;
                            this.L$4 = r4;
                            this.L$5 = r7;
                            this.L$6 = r9;
                            this.L$7 = null;
                            this.label = 1;
                            objA01 = 1G9.A00(this, r15, hqR);
                            r8 = r14;
                            if (objA01 == r11) {
                                return r11;
                            }
                            eglBaseContext = (EglBase.Context) objA01;
                            r0 = r8;
                        }
                        SurfaceViewVideoViewController surfaceViewVideoViewController3 = this.this$0;
                        HqV hqV = new HqV(surfaceViewVideoViewController3, 58);
                        this.L$0 = r0;
                        this.L$1 = r1;
                        this.L$2 = r2;
                        this.L$3 = r3;
                        this.L$4 = r4;
                        this.L$5 = r7;
                        this.L$6 = r9;
                        this.L$7 = null;
                        this.L$8 = eglBaseContext;
                        this.label = 2;
                        objA01 = SurfaceViewVideoViewController.A03(surfaceViewVideoViewController3, this, hqV);
                        r13 = r0;
                        if (objA01 == r11) {
                            return r11;
                        }
                        try {
                            zA1V = 001.A1V(objA01);
                            surfaceViewVideoViewController2 = this.this$0;
                            if (zA1V) {
                                1xf r17 = r9;
                                1xf r16 = r1;
                                KlA klA = new KlA(2, surfaceViewVideoViewController2, r16, r17, r2, r3, eglBaseContext, r4);
                                this.L$0 = r13;
                                this.L$1 = r1;
                                this.L$2 = r2;
                                this.L$3 = r3;
                                this.L$4 = r4;
                                this.L$5 = r7;
                                this.L$6 = r9;
                                this.L$7 = null;
                                this.L$8 = null;
                                this.label = 4;
                                r13 = SurfaceViewVideoViewController.A03(surfaceViewVideoViewController2, this, klA);
                                if (r13 == r11) {
                                    return r11;
                                }
                            } else {
                                try {
                                    r12 = this.$asyncConfig.A00;
                                    this.L$0 = r13;
                                    this.L$1 = r1;
                                    this.L$2 = r2;
                                    this.L$3 = r3;
                                    this.L$4 = r4;
                                    this.L$5 = r7;
                                    this.L$6 = r9;
                                    this.L$7 = null;
                                    this.L$8 = null;
                                    this.label = 3;
                                    r10 = r13;
                                    if (SurfaceViewVideoViewController.A04(this, r12) == r11) {
                                        return r11;
                                    }
                                    r10.element = false;
                                } catch (Throwable th2) {
                                    th = th2;
                                    r13.element = false;
                                    throw th;
                                }
                            }
                            r5 = 4nq.A00;
                            kf4 = new Kf3(this.$asyncConfig, this.this$0, null, r7, r9, this.$startIntentGeneration);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.L$8 = null;
                            i = 5;
                        } catch (CancellationException e) {
                            e = e;
                            r7.element = true;
                            surfaceViewVideoViewController = this.this$0;
                            ioM = this.$asyncConfig;
                            z = r13.element;
                            z2 = r1.element;
                            z3 = r2.element;
                            z4 = r3.element;
                            str = (String) r4.element;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = r7;
                            this.L$6 = r9;
                            this.L$7 = e;
                            this.L$8 = null;
                            this.label = 6;
                            if (SurfaceViewVideoViewController.A01(ioM, surfaceViewVideoViewController, str, e, this, z, z2, z3, z4) == r11) {
                                return r11;
                            }
                            throw e;
                        } catch (Throwable th3) {
                            th = th3;
                            r7.element = true;
                            SurfaceViewVideoViewController surfaceViewVideoViewController4 = this.this$0;
                            IoM ioM2 = this.$asyncConfig;
                            boolean z5 = r13.element;
                            boolean z6 = r1.element;
                            boolean z7 = r2.element;
                            boolean z8 = r3.element;
                            String str2 = (String) r4.element;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = r7;
                            this.L$6 = r9;
                            this.L$7 = null;
                            this.L$8 = null;
                            this.label = 7;
                            objA01 = SurfaceViewVideoViewController.A01(ioM2, surfaceViewVideoViewController4, str2, th, this, z5, z6, z7, z8);
                            if (objA01 == r11) {
                                return r11;
                            }
                            try {
                                4de.A00.A04("SurfaceViewVideoViewController", "Failed to initialize remote video renderer", (Throwable) objA01);
                                r5 = 4nq.A00;
                                kf4 = new Kf3(this.$asyncConfig, this.this$0, null, r7, r9, this.$startIntentGeneration);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.L$7 = null;
                                i = 8;
                            } catch (Throwable th4) {
                                th = th4;
                                r6 = 4nq.A00;
                                kf3 = new Kf3(this.$asyncConfig, this.this$0, null, r7, r9, this.$startIntentGeneration);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.L$7 = th;
                                this.L$8 = null;
                                this.label = 9;
                                if (1G9.A00(this, r6, kf3) == r11) {
                                    return r11;
                                }
                                throw th;
                            }
                        }
                        this.label = i;
                        if (1G9.A00(this, r5, kf4) == r11) {
                            return r11;
                        }
                        return Unit.INSTANCE;
                    case TonePalette.NEUTRAL /* 1 */:
                        r9 = (1xf) this.L$6;
                        r7 = (1xf) this.L$5;
                        r4 = (1G5) this.L$4;
                        r3 = (1xf) this.L$3;
                        r2 = (1xf) this.L$2;
                        r1 = (1xf) this.L$1;
                        1xf r18 = (1xf) this.L$0;
                        04M.A01(objA01);
                        r8 = r18;
                        eglBaseContext = (EglBase.Context) objA01;
                        r0 = r8;
                        SurfaceViewVideoViewController surfaceViewVideoViewController5 = this.this$0;
                        HqV hqV2 = new HqV(surfaceViewVideoViewController5, 58);
                        this.L$0 = r0;
                        this.L$1 = r1;
                        this.L$2 = r2;
                        this.L$3 = r3;
                        this.L$4 = r4;
                        this.L$5 = r7;
                        this.L$6 = r9;
                        this.L$7 = null;
                        this.L$8 = eglBaseContext;
                        this.label = 2;
                        objA01 = SurfaceViewVideoViewController.A03(surfaceViewVideoViewController5, this, hqV2);
                        r13 = r0;
                        if (objA01 == r11) {
                            return r11;
                        }
                        zA1V = 001.A1V(objA01);
                        surfaceViewVideoViewController2 = this.this$0;
                        if (zA1V) {
                            r12 = this.$asyncConfig.A00;
                            this.L$0 = r13;
                            this.L$1 = r1;
                            this.L$2 = r2;
                            this.L$3 = r3;
                            this.L$4 = r4;
                            this.L$5 = r7;
                            this.L$6 = r9;
                            this.L$7 = null;
                            this.L$8 = null;
                            this.label = 3;
                            r10 = r13;
                            if (SurfaceViewVideoViewController.A04(this, r12) == r11) {
                                return r11;
                            }
                            r10.element = false;
                        } else {
                            1xf r19 = r9;
                            1xf r110 = r1;
                            KlA klA2 = new KlA(2, surfaceViewVideoViewController2, r110, r19, r2, r3, eglBaseContext, r4);
                            this.L$0 = r13;
                            this.L$1 = r1;
                            this.L$2 = r2;
                            this.L$3 = r3;
                            this.L$4 = r4;
                            this.L$5 = r7;
                            this.L$6 = r9;
                            this.L$7 = null;
                            this.L$8 = null;
                            this.label = 4;
                            r13 = SurfaceViewVideoViewController.A03(surfaceViewVideoViewController2, this, klA2);
                            if (r13 == r11) {
                                return r11;
                            }
                        }
                        r5 = 4nq.A00;
                        kf4 = new Kf3(this.$asyncConfig, this.this$0, null, r7, r9, this.$startIntentGeneration);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        i = 5;
                        this.label = i;
                        if (1G9.A00(this, r5, kf4) == r11) {
                            return r11;
                        }
                        return Unit.INSTANCE;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                        eglBaseContext = this.L$8;
                        r9 = (1xf) this.L$6;
                        r7 = (1xf) this.L$5;
                        r4 = (1G5) this.L$4;
                        r3 = (1xf) this.L$3;
                        r2 = (1xf) this.L$2;
                        r1 = (1xf) this.L$1;
                        r13 = (1xf) this.L$0;
                        try {
                            04M.A01(objA01);
                            r13 = r13;
                            zA1V = 001.A1V(objA01);
                            surfaceViewVideoViewController2 = this.this$0;
                            if (zA1V) {
                                r12 = this.$asyncConfig.A00;
                                this.L$0 = r13;
                                this.L$1 = r1;
                                this.L$2 = r2;
                                this.L$3 = r3;
                                this.L$4 = r4;
                                this.L$5 = r7;
                                this.L$6 = r9;
                                this.L$7 = null;
                                this.L$8 = null;
                                this.label = 3;
                                r10 = r13;
                                if (SurfaceViewVideoViewController.A04(this, r12) == r11) {
                                    return r11;
                                }
                                r10.element = false;
                            } else {
                                1xf r111 = r9;
                                1xf r112 = r1;
                                KlA klA3 = new KlA(2, surfaceViewVideoViewController2, r112, r111, r2, r3, eglBaseContext, r4);
                                this.L$0 = r13;
                                this.L$1 = r1;
                                this.L$2 = r2;
                                this.L$3 = r3;
                                this.L$4 = r4;
                                this.L$5 = r7;
                                this.L$6 = r9;
                                this.L$7 = null;
                                this.L$8 = null;
                                this.label = 4;
                                r13 = SurfaceViewVideoViewController.A03(surfaceViewVideoViewController2, this, klA3);
                                if (r13 == r11) {
                                    return r11;
                                }
                            }
                            r5 = 4nq.A00;
                            kf4 = new Kf3(this.$asyncConfig, this.this$0, null, r7, r9, this.$startIntentGeneration);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.L$8 = null;
                            i = 5;
                        } catch (CancellationException e2) {
                            e = e2;
                            r7.element = true;
                            surfaceViewVideoViewController = this.this$0;
                            ioM = this.$asyncConfig;
                            z = r13.element;
                            z2 = r1.element;
                            z3 = r2.element;
                            z4 = r3.element;
                            str = (String) r4.element;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = r7;
                            this.L$6 = r9;
                            this.L$7 = e;
                            this.L$8 = null;
                            this.label = 6;
                            if (SurfaceViewVideoViewController.A01(ioM, surfaceViewVideoViewController, str, e, this, z, z2, z3, z4) == r11) {
                                return r11;
                            }
                            throw e;
                        } catch (Throwable th5) {
                            th = th5;
                            r7.element = true;
                            SurfaceViewVideoViewController surfaceViewVideoViewController6 = this.this$0;
                            IoM ioM3 = this.$asyncConfig;
                            boolean z9 = r13.element;
                            boolean z10 = r1.element;
                            boolean z11 = r2.element;
                            boolean z12 = r3.element;
                            String str3 = (String) r4.element;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = r7;
                            this.L$6 = r9;
                            this.L$7 = null;
                            this.L$8 = null;
                            this.label = 7;
                            objA01 = SurfaceViewVideoViewController.A01(ioM3, surfaceViewVideoViewController6, str3, th, this, z9, z10, z11, z12);
                            if (objA01 == r11) {
                                return r11;
                            }
                            4de.A00.A04("SurfaceViewVideoViewController", "Failed to initialize remote video renderer", (Throwable) objA01);
                            r5 = 4nq.A00;
                            kf4 = new Kf3(this.$asyncConfig, this.this$0, null, r7, r9, this.$startIntentGeneration);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            i = 8;
                            this.label = i;
                            if (1G9.A00(this, r5, kf4) == r11) {
                                return r11;
                            }
                            return Unit.INSTANCE;
                        }
                        this.label = i;
                        if (1G9.A00(this, r5, kf4) == r11) {
                            return r11;
                        }
                        return Unit.INSTANCE;
                    case 3:
                        r9 = (1xf) this.L$6;
                        r7 = (1xf) this.L$5;
                        r13 = (1xf) this.L$0;
                        try {
                            04M.A01(objA01);
                            r10 = r13;
                            r10.element = false;
                            r5 = 4nq.A00;
                            kf4 = new Kf3(this.$asyncConfig, this.this$0, null, r7, r9, this.$startIntentGeneration);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.L$8 = null;
                            i = 5;
                            this.label = i;
                            if (1G9.A00(this, r5, kf4) == r11) {
                                return r11;
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th6) {
                            th = th6;
                            r13.element = false;
                            throw th;
                        }
                    case 4:
                        r9 = (1xf) this.L$6;
                        r7 = (1xf) this.L$5;
                        r4 = (1G5) this.L$4;
                        r3 = (1xf) this.L$3;
                        r2 = (1xf) this.L$2;
                        r1 = (1xf) this.L$1;
                        r13 = (1xf) this.L$0;
                        try {
                            04M.A01(objA01);
                            r5 = 4nq.A00;
                            kf4 = new Kf3(this.$asyncConfig, this.this$0, null, r7, r9, this.$startIntentGeneration);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.L$8 = null;
                            i = 5;
                        } catch (CancellationException e3) {
                            e = e3;
                            r7.element = true;
                            surfaceViewVideoViewController = this.this$0;
                            ioM = this.$asyncConfig;
                            z = r13.element;
                            z2 = r1.element;
                            z3 = r2.element;
                            z4 = r3.element;
                            str = (String) r4.element;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = r7;
                            this.L$6 = r9;
                            this.L$7 = e;
                            this.L$8 = null;
                            this.label = 6;
                            if (SurfaceViewVideoViewController.A01(ioM, surfaceViewVideoViewController, str, e, this, z, z2, z3, z4) == r11) {
                                return r11;
                            }
                            throw e;
                        } catch (Throwable th7) {
                            th = th7;
                            r7.element = true;
                            SurfaceViewVideoViewController surfaceViewVideoViewController7 = this.this$0;
                            IoM ioM4 = this.$asyncConfig;
                            boolean z13 = r13.element;
                            boolean z14 = r1.element;
                            boolean z15 = r2.element;
                            boolean z16 = r3.element;
                            String str4 = (String) r4.element;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = r7;
                            this.L$6 = r9;
                            this.L$7 = null;
                            this.L$8 = null;
                            this.label = 7;
                            objA01 = SurfaceViewVideoViewController.A01(ioM4, surfaceViewVideoViewController7, str4, th, this, z13, z14, z15, z16);
                            if (objA01 == r11) {
                                return r11;
                            }
                            4de.A00.A04("SurfaceViewVideoViewController", "Failed to initialize remote video renderer", (Throwable) objA01);
                            r5 = 4nq.A00;
                            kf4 = new Kf3(this.$asyncConfig, this.this$0, null, r7, r9, this.$startIntentGeneration);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            i = 8;
                        }
                        this.label = i;
                        if (1G9.A00(this, r5, kf4) == r11) {
                            return r11;
                        }
                        return Unit.INSTANCE;
                    case 5:
                    case 8:
                        04M.A01(objA01);
                        return Unit.INSTANCE;
                    case 6:
                        e = (Throwable) this.L$7;
                        04M.A01(objA01);
                        throw e;
                    case 7:
                        r9 = (1xf) this.L$6;
                        r7 = (1xf) this.L$5;
                        04M.A01(objA01);
                        4de.A00.A04("SurfaceViewVideoViewController", "Failed to initialize remote video renderer", (Throwable) objA01);
                        r5 = 4nq.A00;
                        kf4 = new Kf3(this.$asyncConfig, this.this$0, null, r7, r9, this.$startIntentGeneration);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        i = 8;
                        this.label = i;
                        if (1G9.A00(this, r5, kf4) == r11) {
                            return r11;
                        }
                        return Unit.INSTANCE;
                    case 9:
                        Throwable th8 = (Throwable) this.L$7;
                        04M.A01(objA01);
                        throw th8;
                    default:
                        throw 18k.A0i();
                }
            } catch (Throwable th9) {
                th = th9;
                r6 = 4nq.A00;
                kf3 = new Kf3(this.$asyncConfig, this.this$0, null, r7, r9, this.$startIntentGeneration);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.L$5 = null;
                this.L$6 = null;
                this.L$7 = th;
                this.L$8 = null;
                this.label = 9;
                if (1G9.A00(this, r6, kf3) == r11) {
                    return r11;
                }
                throw th;
            }
        } catch (CancellationException e4) {
            e = e4;
        } catch (Throwable th10) {
            th = th10;
        }
    }
}
