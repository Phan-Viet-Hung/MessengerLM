package X;

import android.net.Uri;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummarySingletonRepository;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rp.platform.metaai.rsys.voicestate.VisualCanvas;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIAskMetaAiViewModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NII extends Vuz implements Function3 {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NII(Object obj, Object obj2, 5Bx r4, int i) {
        super(3, r4);
        this.$t = i;
        this.A03 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0004. Please report as an issue. */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        Object obj5;
        int i;
        NII nii;
        Object obj6;
        int i2;
        Object obj7;
        Object obj8;
        int i3;
        5Bx r7 = (5Bx) obj3;
        switch (this.$t) {
            case 0:
                obj6 = this.A03;
                i2 = 0;
                nii = new NII(obj6, r7, i2);
                nii.A01 = obj;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                obj7 = this.A03;
                obj8 = this.A01;
                i3 = 1;
                nii = new NII(obj7, obj8, r7, i3);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj7 = this.A03;
                obj8 = this.A01;
                i3 = 2;
                nii = new NII(obj7, obj8, r7, i3);
                break;
            case 3:
                obj6 = this.A03;
                i2 = 3;
                nii = new NII(obj6, r7, i2);
                nii.A01 = obj;
                break;
            case 4:
                obj6 = this.A03;
                i2 = 4;
                nii = new NII(obj6, r7, i2);
                nii.A01 = obj;
                break;
            case 5:
                obj6 = this.A03;
                i2 = 5;
                nii = new NII(obj6, r7, i2);
                nii.A01 = obj;
                break;
            case 6:
                obj6 = this.A03;
                i2 = 6;
                nii = new NII(obj6, r7, i2);
                nii.A01 = obj;
                break;
            case 7:
                obj4 = this.A01;
                obj5 = this.A03;
                i = 7;
                nii = new NII(obj5, obj4, r7, i);
                break;
            case 8:
                obj4 = this.A01;
                obj5 = this.A03;
                i = 8;
                nii = new NII(obj5, obj4, r7, i);
                break;
            case 9:
                obj4 = this.A01;
                obj5 = this.A03;
                i = 9;
                nii = new NII(obj5, obj4, r7, i);
                break;
            default:
                obj7 = this.A03;
                obj8 = this.A01;
                i3 = 10;
                nii = new NII(obj7, obj8, r7, i3);
                break;
        }
        nii.A02 = obj2;
        return nii.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:124:0x027b  */
    /* JADX WARN: Code duplicated, block: B:138:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:172:0x0368  */
    /* JADX WARN: Code duplicated, block: B:249:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:252:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:274:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:67:0x0184 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x0185  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f5  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) throws 0Up {
        boolean z;
        C5148Mhn c5148Mhn;
        N1O n1o;
        Integer num;
        C4751Mb3 c4751Mb3;
        MCE mce;
        Integer num2;
        Integer num3;
        C5154Mht c5154Mht;
        String strA0h;
        MAJ maj;
        String str;
        String str2;
        String str3;
        MGI mgi;
        C4751Mb3 c4751Mb4;
        8Jm r1;
        gNi gni;
        C5325MmU c5325MmU;
        Object obj2;
        Object obj3;
        8Jm r2;
        1ww r0;
        1HI r6;
        Object objA05;
        Sen sen;
        int i;
        C5808Mvs c5808Mvs;
        C5235MkF c5235MkF;
        short s;
        Object value;
        Object value2;
        M77 m77;
        short s2;
        Object value3;
        switch (this.$t) {
            case 0:
                C5338Mmi c5338Mmi = (C5338Mmi) this.A01;
                C2478Lcm c2478Lcm = (C2478Lcm) this.A02;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                LDK ldk = (LDK) this.A03;
                Lc4 lc4 = (Lc4) ldk.A0D.getValue();
                N1O n1o2 = lc4.A04;
                AbstractC4520MSx abstractC4520MSx = c5338Mmi.A08;
                boolean z2 = abstractC4520MSx instanceof C3912M4c;
                boolean z3 = abstractC4520MSx instanceof C3914M4e;
                NRC nrc = c5338Mmi.A0A;
                N1O n1o3 = null;
                N1O n1o4 = nrc instanceof N1O ? (N1O) nrc : null;
                if (!z3) {
                    if (z2) {
                        n1o3 = n1o4;
                    } else {
                        n1o3 = n1o2;
                        if (n1o4 != null) {
                            n1o3 = n1o4;
                        }
                    }
                }
                boolean z4 = true;
                boolean z5 = csz.areEqual(abstractC4520MSx, C3910M4a.A00) || (LDK.A00(ldk).A0e && AbstractC4947MeH.A01(c5338Mmi.A08) && !c5338Mmi.A0W);
                C2495Ld6 c2495Ld6A00 = LDK.A00(ldk);
                if (!c2495Ld6A00.A0e) {
                    z = c2495Ld6A00.A0f;
                }
                C2495Ld6 c2495Ld6A01 = LDK.A00(ldk);
                1y8 r3 = ldk.A08;
                FbUserSession fbUserSession = ldk.A03;
                boolean z6 = false;
                csz.A0q(fbUserSession, 0);
                if (r3.A0c(fbUserSession)) {
                    boolean z7 = c2495Ld6A01.A0e;
                    String str4 = c2495Ld6A01.A0D;
                    Collection<GBF> collectionValues = c2495Ld6A01.A0U.values();
                    ArrayList arrayListA02 = 39B.A02(collectionValues);
                    for (GBF gbf : collectionValues) {
                        String str5 = gbf.A01;
                        String str6 = gbf.A02;
                        csz.A0q(str5, 0);
                        csz.A0q(str6, 1);
                        MNH mnh = new MNH();
                        mnh.A00 = str5;
                        mnh.A01 = str6;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA02.add(mnh);
                    }
                    boolean zA1Y = 18k.A1Y(1B2.A09(), c2495Ld6A01.A0g ? 36316856204995934L : 36316856204930397L);
                    boolean zA0d = 1Y8.A0d();
                    boolean zA0m = 1Y8.A0m(str4);
                    C4732Mak c4732Mak = new C4732Mak();
                    c4732Mak.A00 = zA0m;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c5148Mhn = new C5148Mhn(c4732Mak, arrayListA02, 28, z7, zA1Y, zA0d);
                } else {
                    c5148Mhn = new C5148Mhn(null, 0 == true ? 1 : 0, 1023, z6, z6, z6);
                }
                C2495Ld6 c2495Ld6A02 = LDK.A00(ldk);
                C5154Mht c5154Mht2 = lc4.A03;
                String str7 = null;
                if (c5154Mht2 != null && (c4751Mb4 = c5154Mht2.A00) != null && c4751Mb4.A00 == 0Rv.A00) {
                    str7 = c4751Mb4.A01;
                }
                1y8 r4 = ldk.A08;
                FbUserSession fbUserSession2 = ldk.A03;
                csz.A0n(fbUserSession2);
                if (r4.A0c(fbUserSession2)) {
                    ThreadKey threadKey = c2495Ld6A02.A0B;
                    String strA0j = 18m.A0j(threadKey);
                    Integer num4 = threadKey.A1B() ? 0Rv.A00 : c2495Ld6A02.A0Y ? 0Rv.A0C : 0Rv.A01;
                    Uri uri = c2495Ld6A02.A02;
                    String strValueOf = String.valueOf(uri);
                    String.valueOf(uri);
                    String strValueOf2 = String.valueOf(c2495Ld6A02.A04);
                    java.util.Map map = c2495Ld6A02.A0U;
                    LinkedHashMap linkedHashMapA14 = 7Bt.A14(map);
                    Iterator itA17 = 001.A17(map);
                    while (itA17.hasNext()) {
                        java.util.Map.Entry entryA1A = 001.A1A(itA17);
                        linkedHashMapA14.put(entryA1A.getKey(), ((GBF) entryA1A.getValue()).A00.toString());
                    }
                    String str8 = c2495Ld6A02.A0D;
                    AbstractC4520MSx abstractC4520MSx2 = c5338Mmi.A08;
                    VisualCanvas visualCanvas = c5338Mmi.A02;
                    boolean z8 = abstractC4520MSx2 instanceof C3912M4c;
                    boolean z9 = abstractC4520MSx2 instanceof C3914M4e;
                    NRC nrc2 = c5338Mmi.A0A;
                    N1O n1o5 = nrc2 instanceof N1O ? (N1O) nrc2 : null;
                    if (z9) {
                        n1o = null;
                    } else if (z8) {
                        n1o = n1o5;
                    } else {
                        n1o = n1o3;
                        if (n1o5 != null) {
                            n1o = n1o5;
                        }
                    }
                    Integer numA1Q = null;
                    String str9 = n1o != null ? n1o.A00 : null;
                    if (abstractC4520MSx2 instanceof C3910M4a) {
                        num = 0Rv.A00;
                    } else if (abstractC4520MSx2 instanceof M4Z) {
                        num = 0Rv.A01;
                    } else if (abstractC4520MSx2 instanceof C3911M4b) {
                        num = 0Rv.A0C;
                    } else if (abstractC4520MSx2 instanceof C3913M4d) {
                        num = 0Rv.A0N;
                    } else if (z8) {
                        num = 0Rv.A0Y;
                    } else if (z9) {
                        num = 0Rv.A0j;
                    } else {
                        if (!(abstractC4520MSx2 instanceof M4Y)) {
                            throw 18k.A1A();
                        }
                        num = 0Rv.A0u;
                    }
                    Integer num5 = 0Rv.A00;
                    if (num4 == num5) {
                        if (visualCanvas != null) {
                            str = visualCanvas.backgroundVideoUrl;
                            str2 = visualCanvas.backgroundImageUrl;
                        } else {
                            str = null;
                            str2 = null;
                        }
                        if (!c5338Mmi.A0W) {
                            c4751Mb3 = new C4751Mb3(strValueOf2, num5);
                        } else if (str != null) {
                            c4751Mb3 = new C4751Mb3(str, 0Rv.A01);
                        } else {
                            c4751Mb3 = str2 != null ? new C4751Mb3(str2, num5) : new C4751Mb3(strValueOf, num5);
                        }
                    } else if (1Y8.A0m(str8)) {
                        c4751Mb3 = null;
                    } else {
                        String str10 = c5338Mmi.A0I;
                        if (num4 != 0Rv.A0C) {
                            str7 = (String) linkedHashMapA14.get(str10);
                            if (str7 != null) {
                                strValueOf2 = str7;
                            }
                        } else {
                            if (str9 != null && str9.length() != 0) {
                                str7 = str9;
                            } else if (str7 == null || str7.length() == 0 || str7.equals(strValueOf2)) {
                                str7 = (String) linkedHashMapA14.get(str10);
                                if (str7 != null) {
                                }
                            } else if (str9 != null) {
                                str7 = str9;
                            }
                            strValueOf2 = str7;
                        }
                        c4751Mb3 = new C4751Mb3(strValueOf2, num5);
                    }
                    C4751Mb3 c4751Mb5 = str9 != null ? new C4751Mb3(str9, num5) : null;
                    if (visualCanvas == null || (maj = visualCanvas.avatarAnimation) == null) {
                        mce = null;
                        if (visualCanvas == null) {
                            num2 = null;
                            num3 = null;
                        }
                        String str11 = c5338Mmi.A0I;
                        c5154Mht = new C5154Mht();
                        c5154Mht.A08 = strA0j;
                        c5154Mht.A06 = num;
                        c5154Mht.A00 = c4751Mb3;
                        c5154Mht.A01 = c4751Mb5;
                        c5154Mht.A02 = mce;
                        c5154Mht.A03 = num2;
                        c5154Mht.A05 = num3;
                        c5154Mht.A04 = numA1Q;
                        c5154Mht.A07 = str11;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        int iOrdinal = maj.ordinal();
                        if (iOrdinal == 0) {
                            mce = MCE.PIP;
                        } else if (iOrdinal == 1) {
                            mce = MCE.PIP_OUT;
                        } else if (iOrdinal == 2) {
                            mce = MCE.HIDE_FADE;
                        } else {
                            if (iOrdinal != 3) {
                                throw 18k.A1A();
                            }
                            mce = MCE.IDLE;
                        }
                    }
                    num2 = visualCanvas.currentChapterIndex;
                    num3 = visualCanvas.totalChapters;
                    java.util.Map map2 = visualCanvas.currentFacts;
                    if (map2 != null && (strA0h = 001.A0h("score", map2)) != null) {
                        numA1Q = Skh.A1Q(strA0h);
                    }
                    String str12 = c5338Mmi.A0I;
                    c5154Mht = new C5154Mht();
                    c5154Mht.A08 = strA0j;
                    c5154Mht.A06 = num;
                    c5154Mht.A00 = c4751Mb3;
                    c5154Mht.A01 = c4751Mb5;
                    c5154Mht.A02 = mce;
                    c5154Mht.A03 = num2;
                    c5154Mht.A05 = num3;
                    c5154Mht.A04 = numA1Q;
                    c5154Mht.A07 = str12;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    c5154Mht = null;
                }
                boolean zA1f = (c2478Lcm == null || c2478Lcm.A04 != null || (str3 = c2478Lcm.A02) == null || str3.length() == 0 || (mgi = c2478Lcm.A00) == null) ? false : QJb.A1f(18r.A0O(new MGI[]{MGI.IN_REVIEW, MGI.REJECTED, MGI.SAFETY_WARNING, MGI.TAKEN_DOWN}), mgi);
                if (!ldk.A07.A00() || LDK.A00(ldk).A0U.isEmpty()) {
                    z4 = false;
                } else if (LDK.A00(ldk).A00 > 1) {
                    csz.A0q(ldk.A03, 0);
                    if (1Y8.A0d()) {
                        z4 = false;
                    }
                }
                C2495Ld6 c2495Ld6 = lc4.A01;
                csz.A0n(c2495Ld6);
                Lc4 lc5 = new Lc4();
                lc5.A01 = c2495Ld6;
                lc5.A05 = c5338Mmi;
                lc5.A02 = c5148Mhn;
                lc5.A03 = c5154Mht;
                lc5.A07 = z;
                lc5.A04 = n1o3;
                lc5.A09 = zA1f;
                lc5.A00 = c2478Lcm;
                lc5.A08 = z4;
                lc5.A06 = z5;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return lc5;
            case TonePalette.NEUTRAL /* 1 */:
                Throwable th = (Throwable) this.A02;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                MetaAiThreadSummaryRepository metaAiThreadSummaryRepository = (MetaAiThreadSummaryRepository) this.A03;
                C5235MkF c5235MkF2 = metaAiThreadSummaryRepository.A08;
                if (th == null) {
                    C5235MkF.A00(c5235MkF2, "last_token_received");
                } else {
                    c5235MkF2.A03(th);
                }
                if (((1xf) this.A01).element) {
                    c5235MkF = metaAiThreadSummaryRepository.A08;
                    C5235MkF.A00(c5235MkF, "summary_request_end");
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Throwable th2 = (Throwable) this.A02;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                MetaAiThreadSummarySingletonRepository metaAiThreadSummarySingletonRepository = (MetaAiThreadSummarySingletonRepository) this.A03;
                C5235MkF c5235MkF3 = metaAiThreadSummarySingletonRepository.A08;
                if (th2 == null) {
                    C5235MkF.A00(c5235MkF3, "last_token_received");
                } else {
                    c5235MkF3.A03(th2);
                }
                if (((1xf) this.A01).element) {
                    c5235MkF = metaAiThreadSummarySingletonRepository.A08;
                    C5235MkF.A00(c5235MkF, "summary_request_end");
                }
                return Unit.INSTANCE;
            case 3:
                sen = (Sen) this.A01;
                Throwable th3 = (Throwable) this.A02;
                r6 = 1HI.A02;
                i = 1;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    ((YAE) this.A03).A00.softReport("OxygenInstallSDK_UnexpectedException", th3);
                    c5808Mvs = new C5808Mvs();
                    this.A01 = null;
                    this.A02 = null;
                    this.A00 = i;
                    objA05 = sen.emit(c5808Mvs, this);
                    if (objA05 == r6) {
                        return r6;
                    }
                } else {
                    04M.A01(obj);
                }
                return Unit.INSTANCE;
            case 4:
                sen = (Sen) this.A01;
                Throwable th4 = (Throwable) this.A02;
                r6 = 1HI.A02;
                i = 1;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    ((WDG) this.A03).A0B.softReport("OxygenInstallSDK_UnexpectedException", th4);
                    c5808Mvs = null;
                    this.A01 = null;
                    this.A02 = null;
                    this.A00 = i;
                    objA05 = sen.emit(c5808Mvs, this);
                    if (objA05 == r6) {
                        return r6;
                    }
                } else {
                    04M.A01(obj);
                }
                return Unit.INSTANCE;
            case 5:
                NotesAudienceControlType notesAudienceControlType = (NotesAudienceControlType) this.A01;
                List list = (List) this.A02;
                r6 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    NotesCreationFragment notesCreationFragment = (NotesCreationFragment) this.A03;
                    this.A01 = null;
                    this.A02 = null;
                    this.A00 = 1;
                    objA05 = NotesCreationFragment.A05(notesAudienceControlType, notesCreationFragment, list, this);
                    if (objA05 == r6) {
                        return r6;
                    }
                } else {
                    04M.A01(obj);
                }
                return Unit.INSTANCE;
            case 6:
                Object obj4 = this.A01;
                C2448LcF c2448LcF = (C2448LcF) this.A02;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                boolean z10 = true;
                if (obj4 instanceof C2549LeX) {
                    1F0.A05(AbstractC1600L6t.A16(((MLX) this.A03).A03));
                } else if (c2448LcF != null) {
                    MLX mlx = (MLX) this.A03;
                    boolean zA1X = 18n.A1X(((C4342MLn) ((MetaAiRsysSdkRealTimeSession) mlx.A02).A0U.getValue()).A07);
                    if (c2448LcF.A00 && zA1X) {
                        r0 = mlx.A02;
                        z10 = false;
                    } else if (c2448LcF.A01 && !zA1X) {
                        r0 = mlx.A02;
                    }
                    r0.Ff6(z10);
                }
                return Unit.INSTANCE;
            case 7:
                obj2 = this.A02;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                if (obj2 == null) {
                    obj3 = ((1G5) this.A01).element;
                    if ((obj3 instanceof 8Jm) && (r2 = (8Jm) obj3) != null && (gni = (gNi) r2.A00) != null) {
                        c5325MmU = (C5325MmU) this.A03;
                        c5325MmU.A03.A02(gni.A01);
                        c5325MmU.A03.A03(gni.A01);
                    }
                }
                return Unit.INSTANCE;
            case 8:
                Object obj5 = this.A02;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                if (obj5 == null) {
                    Object obj6 = ((1G5) this.A01).element;
                    if ((obj6 instanceof 8Jm) && (r1 = (8Jm) obj6) != null && (gni = (gNi) r1.A00) != null) {
                        c5325MmU = (C5325MmU) this.A03;
                        c5325MmU.A03.A03(gni.A01);
                    }
                }
                return Unit.INSTANCE;
            case 9:
                obj2 = this.A02;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                if (obj2 == null) {
                    obj3 = ((1G5) this.A01).element;
                    if (obj3 instanceof 8Jm) {
                        c5325MmU = (C5325MmU) this.A03;
                        c5325MmU.A03.A02(gni.A01);
                        c5325MmU.A03.A03(gni.A01);
                    }
                }
                return Unit.INSTANCE;
            default:
                Throwable th5 = (Throwable) this.A02;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                DeterministicThreadAIAskMetaAiViewModel deterministicThreadAIAskMetaAiViewModel = (DeterministicThreadAIAskMetaAiViewModel) this.A03;
                C5278Ml5 c5278Ml5 = deterministicThreadAIAskMetaAiViewModel.A02;
                if (th5 != null) {
                    if (th5 instanceof CancellationException) {
                        s2 = 4;
                    } else {
                        String message = th5.getMessage();
                        if (message == null) {
                            message = "Missing error message";
                        }
                        C5278Ml5.A01(c5278Ml5, "query_failure_reason", message);
                        s2 = 3;
                    }
                    C5278Ml5.A02(c5278Ml5, s2);
                    Yoq yoq = deterministicThreadAIAskMetaAiViewModel.A06;
                    do {
                        value3 = yoq.getValue();
                    } while (!C4754Mb6.A00((C4754Mb6) value3, new M78(), value3, yoq));
                } else {
                    C5278Ml5.A00(c5278Ml5, "last_token_received");
                    String str13 = (String) ((1G5) this.A01).element;
                    C5278Ml5 c5278Ml6 = deterministicThreadAIAskMetaAiViewModel.A02;
                    if (str13 != null) {
                        C5278Ml5.A00(c5278Ml6, "last_token_rendered");
                        C5278Ml5.A02(c5278Ml6, (short) 2);
                        Yoq yoq2 = deterministicThreadAIAskMetaAiViewModel.A06;
                        do {
                            value2 = yoq2.getValue();
                            String str14 = deterministicThreadAIAskMetaAiViewModel.A05.A05;
                            csz.A0n(str14);
                            m77 = new M77();
                            m77.A00 = str14;
                            m77.A01 = str13;
                        } while (!C4754Mb6.A00((C4754Mb6) value2, m77, value2, yoq2));
                    } else {
                        Exception exc = new Exception("Stream completed without response data");
                        if (exc instanceof CancellationException) {
                            s = 4;
                        } else {
                            String message2 = exc.getMessage();
                            if (message2 == null) {
                                message2 = "Missing error message";
                            }
                            C5278Ml5.A01(c5278Ml6, "query_failure_reason", message2);
                            s = 3;
                        }
                        C5278Ml5.A02(c5278Ml6, s);
                        Yoq yoq3 = deterministicThreadAIAskMetaAiViewModel.A06;
                        do {
                            value = yoq3.getValue();
                        } while (!C4754Mb6.A00((C4754Mb6) value, new M78(), value, yoq3));
                    }
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public NII(Object obj, 5Bx r3, int i) {
        super(3, r3);
        this.$t = i;
        this.A03 = obj;
    }
}
