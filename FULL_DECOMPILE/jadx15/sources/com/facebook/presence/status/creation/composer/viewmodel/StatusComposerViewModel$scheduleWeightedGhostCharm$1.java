package com.facebook.presence.status.creation.composer.viewmodel;

import X.02y;
import X.04M;
import X.0K2;
import X.0Rv;
import X.0S4;
import X.0Up;
import X.0V3;
import X.0ry;
import X.18k;
import X.18l;
import X.19I;
import X.1B2;
import X.1HI;
import X.1KD;
import X.1Nf;
import X.1nX;
import X.1yl;
import X.2OW;
import X.39B;
import X.5Bx;
import X.5yS;
import X.7Br;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.C5332Mmc;
import X.EnumC4243MHs;
import X.MBM;
import X.MHS;
import X.MS7;
import X.MS8;
import X.QJb;
import X.Vuz;
import X.csz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.data.model.StatusElementType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel$scheduleWeightedGhostCharm$1", f = "StatusComposerViewModel.kt", l = {1141}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class StatusComposerViewModel$scheduleWeightedGhostCharm$1 extends Vuz implements fum {
    public final /* synthetic */ boolean $excludeMusic;
    public final /* synthetic */ boolean $excludePhoto;
    public final /* synthetic */ boolean $excludeText;
    public final /* synthetic */ Function0 $onNoCharmInserted;
    public int label;
    public final /* synthetic */ StatusComposerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusComposerViewModel$scheduleWeightedGhostCharm$1(StatusComposerViewModel statusComposerViewModel, 5Bx r3, Function0 function0, boolean z, boolean z2, boolean z3) {
        super(2, r3);
        this.this$0 = statusComposerViewModel;
        this.$onNoCharmInserted = function0;
        this.$excludePhoto = z;
        this.$excludeMusic = z2;
        this.$excludeText = z3;
    }

    public final 5Bx create(Object obj, 5Bx r9) {
        return new StatusComposerViewModel$scheduleWeightedGhostCharm$1(this.this$0, r9, this.$onNoCharmInserted, this.$excludePhoto, this.$excludeMusic, this.$excludeText);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:117:0x0226  */
    /* JADX WARN: Code duplicated, block: B:139:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:141:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:33:0x009d  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:57:0x0116  */
    /* JADX WARN: Code duplicated, block: B:59:0x0124  */
    /* JADX WARN: Code duplicated, block: B:66:0x014a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0174  */
    /* JADX WARN: Code duplicated, block: B:76:0x017f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0197  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a5  */
    public final Object invokeSuspend(Object obj) throws 0S4, 0Up {
        Function0 function0;
        Object objA0z;
        Object obj2;
        int iOrdinal;
        StatusComposerViewModel statusComposerViewModel;
        StatusElementType statusElementType;
        C5332Mmc c5332Mmc;
        EnumC4243MHs enumC4243MHs;
        5yS r4;
        long j;
        MBM mbm;
        0ry r0;
        long j2;
        5yS r5;
        long j3;
        MBM mbm2;
        0ry r1;
        long j4;
        5yS r6;
        long j5;
        MBM mbm3;
        0ry r2;
        long j6;
        1HI r3 = 1HI.A02;
        int i = this.label;
        if (i == 0) {
            04M.A01(obj);
            this.label = 1;
            if (1yl.A01(this, 375L) == r3) {
                return r3;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        if (StatusComposerViewModel.A0H(this.this$0)) {
            boolean z = this.$excludePhoto;
            StatusComposerViewModel statusComposerViewModel2 = this.this$0;
            boolean z2 = this.$excludeMusic;
            boolean z3 = this.$excludeText;
            1nX r7 = 39B.A05();
            if (!z) {
                2OW r8 = (2OW) 19I.A0F(statusComposerViewModel2.A0m);
                FbUserSession fbUserSession = statusComposerViewModel2.A00;
                if (fbUserSession == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                0ry r9 = (0ry) 19I.A0F(statusComposerViewModel2.A0g);
                csz.A0q(r9, 1);
                0ry r10 = 0ry.A05;
                if (r9 == r10) {
                    if (2OW.A01()) {
                        r6 = 1B2.A06();
                        j5 = 72342728335437970L;
                        if (18k.A1Y(r6, j5)) {
                            mbm3 = MBM.PHOTO;
                            19I.A0F(statusComposerViewModel2.A0m);
                            if (statusComposerViewModel2.A00 == null) {
                                csz.A0x("fbUserSession");
                                throw 0S4.createAndThrow();
                            }
                            r2 = (0ry) 19I.A0F(statusComposerViewModel2.A0g);
                            5yS r11 = 18k.A0X(r2, 1);
                            if (r2 == r10) {
                                j6 = 72624203312269302L;
                            } else {
                                j6 = 72623997157836708L;
                            }
                            18l.A1P(mbm3, 7Br.A0v(18k.A09(r11, j6)), r7);
                        }
                    }
                } else if (r8.A09(fbUserSession)) {
                    r6 = 1B2.A06();
                    j5 = 72342522180808124L;
                    if (18k.A1Y(r6, j5)) {
                        mbm3 = MBM.PHOTO;
                        19I.A0F(statusComposerViewModel2.A0m);
                        if (statusComposerViewModel2.A00 == null) {
                            csz.A0x("fbUserSession");
                            throw 0S4.createAndThrow();
                        }
                        r2 = (0ry) 19I.A0F(statusComposerViewModel2.A0g);
                        5yS r12 = 18k.A0X(r2, 1);
                        if (r2 == r10) {
                            j6 = 72624203312269302L;
                        } else {
                            j6 = 72623997157836708L;
                        }
                        18l.A1P(mbm3, 7Br.A0v(18k.A09(r12, j6)), r7);
                    }
                }
            }
            if (!z2 && !StatusComposerViewModel.A0L(statusComposerViewModel2)) {
                2OW r13 = (2OW) 19I.A0F(statusComposerViewModel2.A0m);
                FbUserSession fbUserSession2 = statusComposerViewModel2.A00;
                if (fbUserSession2 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                0ry r14 = (0ry) 19I.A0F(statusComposerViewModel2.A0g);
                csz.A0q(r14, 1);
                0ry r15 = 0ry.A05;
                if (r14 == r15) {
                    if (2OW.A01()) {
                        r5 = 1B2.A06();
                        j3 = 72342728335372433L;
                        if (18k.A1Y(r5, j3)) {
                            mbm2 = MBM.MUSIC;
                            19I.A0F(statusComposerViewModel2.A0m);
                            if (statusComposerViewModel2.A00 == null) {
                                csz.A0x("fbUserSession");
                                throw 0S4.createAndThrow();
                            }
                            r1 = (0ry) 19I.A0F(statusComposerViewModel2.A0g);
                            5yS r16 = 18k.A0X(r1, 1);
                            if (r1 == r15) {
                                j4 = 72624203312203765L;
                            } else {
                                j4 = 72623997157771171L;
                            }
                            18l.A1P(mbm2, 7Br.A0v(18k.A09(r16, j4)), r7);
                        }
                    }
                } else if (r13.A09(fbUserSession2)) {
                    r5 = 1B2.A06();
                    j3 = 72342522172747126L;
                    if (18k.A1Y(r5, j3)) {
                        mbm2 = MBM.MUSIC;
                        19I.A0F(statusComposerViewModel2.A0m);
                        if (statusComposerViewModel2.A00 == null) {
                            csz.A0x("fbUserSession");
                            throw 0S4.createAndThrow();
                        }
                        r1 = (0ry) 19I.A0F(statusComposerViewModel2.A0g);
                        5yS r17 = 18k.A0X(r1, 1);
                        if (r1 == r15) {
                            j4 = 72624203312203765L;
                        } else {
                            j4 = 72623997157771171L;
                        }
                        18l.A1P(mbm2, 7Br.A0v(18k.A09(r17, j4)), r7);
                    }
                }
            }
            if (!z3) {
                2OW r18 = (2OW) 19I.A0F(statusComposerViewModel2.A0m);
                FbUserSession fbUserSession3 = statusComposerViewModel2.A00;
                if (fbUserSession3 == null) {
                    csz.A0x("fbUserSession");
                    throw 0S4.createAndThrow();
                }
                0ry r19 = (0ry) 19I.A0F(statusComposerViewModel2.A0g);
                csz.A0q(r19, 1);
                0ry r20 = 0ry.A05;
                if (r19 == r20) {
                    if (2OW.A01()) {
                        r4 = 1B2.A06();
                        j = 72342728331112555L;
                        if (18k.A1Y(r4, j)) {
                            mbm = MBM.TEXT;
                            19I.A0F(statusComposerViewModel2.A0m);
                            if (statusComposerViewModel2.A00 == null) {
                                csz.A0x("fbUserSession");
                                throw 0S4.createAndThrow();
                            }
                            r0 = (0ry) 19I.A0F(statusComposerViewModel2.A0g);
                            5yS r21 = 18k.A0X(r0, 1);
                            if (r0 == r20) {
                                j2 = 72624203312334839L;
                            } else {
                                j2 = 72623997157902245L;
                            }
                            18l.A1P(mbm, 7Br.A0v(18k.A09(r21, j2)), r7);
                        }
                    }
                } else if (r18.A09(fbUserSession3)) {
                    r4 = 1B2.A06();
                    j = 72342522174385541L;
                    if (18k.A1Y(r4, j)) {
                        mbm = MBM.TEXT;
                        19I.A0F(statusComposerViewModel2.A0m);
                        if (statusComposerViewModel2.A00 == null) {
                            csz.A0x("fbUserSession");
                            throw 0S4.createAndThrow();
                        }
                        r0 = (0ry) 19I.A0F(statusComposerViewModel2.A0g);
                        5yS r22 = 18k.A0X(r0, 1);
                        if (r0 == r20) {
                            j2 = 72624203312334839L;
                        } else {
                            j2 = 72623997157902245L;
                        }
                        18l.A1P(mbm, 7Br.A0v(18k.A09(r22, j2)), r7);
                    }
                }
            }
            1nX r23 = 39B.A07(r7);
            if (!r23.isEmpty()) {
                Iterator it = r23.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    int iA0D = AbstractC1602L6v.A0D(18k.A1B(it));
                    if (iA0D < 0) {
                        iA0D = 0;
                    }
                    i2 += iA0D;
                }
                if (i2 <= 0) {
                    objA0z = QJb.A0w(r23, 1KD.A00);
                } else {
                    int iA05 = 1KD.A01.A05(i2);
                    Iterator it2 = r23.iterator();
                    do {
                        if (it2.hasNext()) {
                            02y r24 = 18k.A1B(it2);
                            obj2 = r24.first;
                            int iA0D2 = AbstractC1602L6v.A0D(r24);
                            if (iA0D2 < 0) {
                                iA0D2 = 0;
                            }
                            iA05 -= iA0D2;
                        } else {
                            objA0z = QJb.A0z(r23);
                        }
                    } while (iA05 >= 0);
                }
                obj2 = ((02y) objA0z).first;
                break;
            }
            obj2 = null;
            MBM mbm4 = (MBM) obj2;
            if (mbm4 == null || (iOrdinal = mbm4.ordinal()) == -1) {
                function0 = this.$onNoCharmInserted;
                if (function0 != null) {
                    function0.invoke();
                }
            } else {
                if (iOrdinal == 0) {
                    statusComposerViewModel = this.this$0;
                    statusElementType = StatusElementType.MEDIA;
                } else if (iOrdinal == 1) {
                    statusComposerViewModel = this.this$0;
                    statusElementType = StatusElementType.MUSIC;
                } else {
                    if (iOrdinal != 2) {
                        throw 18k.A1A();
                    }
                    StatusComposerViewModel.A0A(this.this$0, 0Rv.A01);
                }
                Integer num = 0Rv.A01;
                ArrayList arrayListA1F = QJb.A1F(statusComposerViewModel.A0G);
                0V3[] r25 = StatusElementModel.StatusActivityElementModel.A0B;
                arrayListA1F.add(new StatusElementModel.StatusActivityElementModel(statusElementType, num, (Integer) null, (String) null, (String) null, (String) null, (String) null, 18l.A0f(), (List) null, true, false));
                StatusComposerViewModel.A0D(statusComposerViewModel, arrayListA1F);
                MS7 ms7 = MS7.$redex_init_class;
                if (statusElementType.ordinal() != 1) {
                    c5332Mmc = statusComposerViewModel.A05;
                    if (c5332Mmc == null) {
                        csz.A0x("statusCreationLogger");
                        throw 0S4.createAndThrow();
                    }
                    enumC4243MHs = EnumC4243MHs.A0O;
                } else {
                    c5332Mmc = statusComposerViewModel.A05;
                    if (c5332Mmc == null) {
                        csz.A0x("statusCreationLogger");
                        throw 0S4.createAndThrow();
                    }
                    enumC4243MHs = EnumC4243MHs.A0K;
                }
                MS8 ms8 = MS8.$redex_init_class;
                MHS mhs = MHS.AFTER_ELEMENT_ADD;
                String str = c5332Mmc.A02;
                if (str != null) {
                    0K2 r26 = 1Nf.A00(c5332Mmc.A01).A5Z("status_creation");
                    if (r26.isSampled()) {
                        AbstractC1602L6v.A1F(enumC4243MHs, r26, str);
                        AbstractC1601L6u.A1N(mhs, r26);
                    }
                }
            }
        } else {
            function0 = this.$onNoCharmInserted;
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Unit.INSTANCE;
    }
}
