package com.meta.metaai.aistudio.home.data;

import X.001;
import X.04M;
import X.18k;
import X.1F0;
import X.1HI;
import X.4NS;
import X.5Bx;
import X.ANM;
import X.C5138Mhd;
import X.C5241MkN;
import X.C5289Mld;
import X.C5335Mmf;
import X.C6436NGe;
import X.EnumC4098MBs;
import X.EyS;
import X.MBW;
import X.MEK;
import X.Sen;
import X.Vuz;
import X.Yod;
import X.Yog;
import X.Yoq;
import X.csz;
import X.fum;
import X.gcE;
import app.hushmessenger.extension.TonePalette;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class AiStudioHomeDataRepository$fetchHomeData$3 implements Sen {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C5335Mmf A01;
    public final /* synthetic */ EnumC4098MBs A02;
    public final /* synthetic */ MBW A03;
    public final /* synthetic */ Integer A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    /* JADX INFO: renamed from: com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$fetchHomeData$3$2, reason: invalid class name */
    @DebugMetadata(c = "com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$fetchHomeData$3$2", f = "AiStudioHomeDataRepository.kt", l = {200, 209}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
    public final class AnonymousClass2 extends Vuz implements fum {
        public final /* synthetic */ String $entryPoint;
        public final /* synthetic */ Integer $fetchCount;
        public final /* synthetic */ int $fetchCountForFeatured;
        public final /* synthetic */ boolean $forceRefresh;
        public final /* synthetic */ C5241MkN $homeData;
        public final /* synthetic */ EnumC4098MBs $homeLayout;
        public final /* synthetic */ boolean $isPrefetch;
        public final /* synthetic */ MBW $source;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$10;
        public Object L$11;
        public Object L$12;
        public Object L$13;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public Object L$5;
        public Object L$6;
        public Object L$7;
        public Object L$8;
        public Object L$9;
        public boolean Z$0;
        public int label;
        public final /* synthetic */ C5335Mmf this$0;

        /* JADX INFO: renamed from: com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$fetchHomeData$3$2$1, reason: invalid class name */
        @DebugMetadata(c = "com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$fetchHomeData$3$2$1", f = "AiStudioHomeDataRepository.kt", l = {164}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
        public final class AnonymousClass1 extends Vuz implements fum {
            public final /* synthetic */ String $entryPoint;
            public final /* synthetic */ int $fetchCountForFeatured;
            public final /* synthetic */ boolean $forceRefresh;
            public final /* synthetic */ boolean $isPrefetch;
            public int label;
            public final /* synthetic */ C5335Mmf this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(C5335Mmf c5335Mmf, String str, 5Bx r4, int i, boolean z, boolean z2) {
                super(2, r4);
                this.this$0 = c5335Mmf;
                this.$fetchCountForFeatured = i;
                this.$entryPoint = str;
                this.$forceRefresh = z;
                this.$isPrefetch = z2;
            }

            public final 5Bx create(Object obj, 5Bx r9) {
                return new AnonymousClass1(this.this$0, this.$entryPoint, r9, this.$fetchCountForFeatured, this.$forceRefresh, this.$isPrefetch);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                1HI r2 = 1HI.A02;
                int i = this.label;
                if (i == 0) {
                    04M.A01(obj);
                    C5335Mmf c5335Mmf = this.this$0;
                    int i2 = this.$fetchCountForFeatured;
                    String str = this.$entryPoint;
                    boolean z = this.$forceRefresh;
                    boolean z2 = this.$isPrefetch;
                    this.label = 1;
                    if (C5335Mmf.A05(c5335Mmf, str, null, this, i2, z, z2) == r2) {
                        return r2;
                    }
                } else {
                    if (i != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C5335Mmf c5335Mmf, EnumC4098MBs enumC4098MBs, MBW mbw, C5241MkN c5241MkN, Integer num, String str, 5Bx r8, int i, boolean z, boolean z2) {
            super(2, r8);
            this.$homeLayout = enumC4098MBs;
            this.$homeData = c5241MkN;
            this.this$0 = c5335Mmf;
            this.$fetchCountForFeatured = i;
            this.$entryPoint = str;
            this.$forceRefresh = z;
            this.$isPrefetch = z2;
            this.$source = mbw;
            this.$fetchCount = num;
        }

        public final 5Bx create(Object obj, 5Bx r13) {
            EnumC4098MBs enumC4098MBs = this.$homeLayout;
            C5241MkN c5241MkN = this.$homeData;
            C5335Mmf c5335Mmf = this.this$0;
            int i = this.$fetchCountForFeatured;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(c5335Mmf, enumC4098MBs, this.$source, c5241MkN, this.$fetchCount, this.$entryPoint, r13, i, this.$forceRefresh, this.$isPrefetch);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0088  */
        /* JADX WARN: Code duplicated, block: B:21:0x009c  */
        /* JADX WARN: Code duplicated, block: B:29:0x00df  */
        /* JADX WARN: Code duplicated, block: B:31:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:32:0x0113  */
        /* JADX WARN: Code duplicated, block: B:33:0x0127  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00dd -> B:15:0x007c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0113 -> B:16:0x007e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instruction units count: 302
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$fetchHomeData$3.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$fetchHomeData$3$3, reason: invalid class name */
    @DebugMetadata(c = "com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$fetchHomeData$3$3", f = "AiStudioHomeDataRepository.kt", l = {246, 255}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
    public final class AnonymousClass3 extends Vuz implements fum {
        public final /* synthetic */ String $entryPoint;
        public final /* synthetic */ Integer $fetchCount;
        public final /* synthetic */ C5241MkN $homeData;
        public final /* synthetic */ boolean $isPrefetch;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$10;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public Object L$5;
        public Object L$6;
        public Object L$7;
        public Object L$8;
        public Object L$9;
        public boolean Z$0;
        public int label;
        public final /* synthetic */ C5335Mmf this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(C5335Mmf c5335Mmf, C5241MkN c5241MkN, Integer num, String str, 5Bx r6, boolean z) {
            super(2, r6);
            this.$homeData = c5241MkN;
            this.this$0 = c5335Mmf;
            this.$fetchCount = num;
            this.$entryPoint = str;
            this.$isPrefetch = z;
        }

        public final 5Bx create(Object obj, 5Bx r9) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, this.$homeData, this.$fetchCount, this.$entryPoint, r9, this.$isPrefetch);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0060  */
        /* JADX WARN: Code duplicated, block: B:19:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:21:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:22:0x00e1  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00a6 -> B:10:0x0054). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00e1 -> B:11:0x0056). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 245
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$fetchHomeData$3.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public AiStudioHomeDataRepository$fetchHomeData$3(C5335Mmf c5335Mmf, EnumC4098MBs enumC4098MBs, MBW mbw, Integer num, String str, int i, boolean z, boolean z2) {
        this.A01 = c5335Mmf;
        this.A02 = enumC4098MBs;
        this.A00 = i;
        this.A05 = str;
        this.A06 = z;
        this.A07 = z2;
        this.A03 = mbw;
        this.A04 = num;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0110  */
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final Object emit(C5241MkN c5241MkN, 5Bx r27) {
        C6436NGe c6436NGeA00;
        Object value;
        ANM anmA07;
        MEK mek;
        C5138Mhd c5138Mhd;
        C5241MkN c5241MkN2 = c5241MkN;
        if (r27 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r27;
            if (c6436NGeA00.$t == 6) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(this, r27, 6);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(this, r27, 6);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(this, r27, 6);
        }
        Object obj = c6436NGeA00.A02;
        1HI r7 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 != 0) {
            if (i2 == 1) {
                c5241MkN2 = (C5241MkN) c6436NGeA00.A01;
                04M.A01(obj);
            } else {
                if (i2 != 2) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
            }
            return Unit.INSTANCE;
        }
        04M.A01(obj);
        C5335Mmf c5335Mmf = this.A01;
        Yoq yoq = c5335Mmf.A04;
        do {
            value = yoq.getValue();
            LinkedHashMap linkedHashMapA0A = 4NS.A0A(((C5241MkN) value).A02);
            Iterator itA17 = 001.A17(c5241MkN2.A02);
            while (itA17.hasNext()) {
                Map.Entry entryA1A = 001.A1A(itA17);
                Object key = entryA1A.getKey();
                C5289Mld c5289Mld = (C5289Mld) entryA1A.getValue();
                C5289Mld c5289Mld2 = (C5289Mld) linkedHashMapA0A.get(key);
                if (c5289Mld2 == null) {
                    c5289Mld2 = c5289Mld;
                }
                String str = c5289Mld.A03;
                MEK mek2 = c5289Mld2.A01;
                String str2 = c5289Mld2.A04;
                gcE gce = c5289Mld2.A00;
                Yod yod = c5289Mld2.A06;
                Yod yod2 = c5289Mld2.A05;
                C5138Mhd c5138Mhd2 = c5289Mld2.A02;
                csz.A0h(yod);
                csz.A0i(yod2);
                linkedHashMapA0A.put(key, new C5289Mld(gce, mek2, c5138Mhd2, str2, str, yod, yod2));
            }
            anmA07 = EyS.A07(linkedHashMapA0A);
            mek = c5241MkN2.A00;
            c5138Mhd = c5241MkN2.A01;
            csz.A0o(anmA07);
        } while (!yoq.AYl(value, new C5241MkN(mek, c5138Mhd, (Yog) anmA07)));
        EnumC4098MBs enumC4098MBs = this.A02;
        int i3 = this.A00;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(c5335Mmf, enumC4098MBs, this.A03, c5241MkN2, this.A04, this.A05, null, i3, this.A06, this.A07);
        c6436NGeA00.A01 = c5241MkN2;
        c6436NGeA00.A00 = 1;
        if (1F0.A00(c6436NGeA00, anonymousClass2) == r7) {
            return r7;
        }
        EnumC4098MBs enumC4098MBs2 = this.A02;
        if (enumC4098MBs2 == EnumC4098MBs.GRID_VERTICAL_SECTIONS || enumC4098MBs2 == EnumC4098MBs.HYBRID || enumC4098MBs2 == EnumC4098MBs.LIST) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.A01, c5241MkN2, this.A04, this.A05, null, this.A07);
            c6436NGeA00.A01 = null;
            c6436NGeA00.A00 = 2;
            if (1F0.A00(c6436NGeA00, anonymousClass3) == r7) {
                return r7;
            }
        }
        return Unit.INSTANCE;
    }
}
