package X;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import androidx.lifecycle.LifecycleOwner;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotSearchService;
import com.facebook.messaging.closefriendsfeed.data.CloseFriendsFeedAudienceManager;
import com.facebook.messaging.closefriendsfeed.fragment.CloseFriendsFeedFragmentNavigation;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NHy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6451NHy extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public final Object A04;
    public final String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6451NHy(Object obj, String str, 5Bx r4, int i) {
        super(2, r4);
        this.$t = i;
        this.A04 = obj;
        this.A05 = str;
    }

    public final 5Bx create(Object obj, 5Bx r13) {
        Object obj2;
        Object obj3;
        String str;
        int i;
        Object obj4;
        String str2;
        int i2;
        Object obj5;
        String str3;
        Object obj6;
        int i3;
        switch (this.$t) {
            case 0:
                obj2 = this.A04;
                obj3 = this.A01;
                str = this.A05;
                i = 0;
                C6451NHy c6451NHy = new C6451NHy(obj3, obj2, str, r13, i);
                c6451NHy.A02 = obj;
                return c6451NHy;
            case TonePalette.NEUTRAL /* 1 */:
                obj5 = this.A04;
                str3 = this.A05;
                obj6 = this.A01;
                i3 = 1;
                return new C6451NHy(obj6, obj5, str3, r13, i3);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj4 = this.A04;
                str2 = this.A05;
                i2 = 2;
                C6451NHy c6451NHy2 = new C6451NHy(obj4, str2, r13, i2);
                c6451NHy2.A01 = obj;
                return c6451NHy2;
            case 3:
                obj4 = this.A04;
                str2 = this.A05;
                i2 = 3;
                C6451NHy c6451NHy3 = new C6451NHy(obj4, str2, r13, i2);
                c6451NHy3.A01 = obj;
                return c6451NHy3;
            case 4:
                Object obj7 = this.A02;
                String str4 = this.A05;
                C6451NHy c6451NHy4 = new C6451NHy(this.A01, obj7, this.A04, str4, r13, 4);
                c6451NHy4.A03 = obj;
                return c6451NHy4;
            case 5:
                obj2 = this.A04;
                obj3 = this.A01;
                str = this.A05;
                i = 5;
                C6451NHy c6451NHy5 = new C6451NHy(obj3, obj2, str, r13, i);
                c6451NHy5.A02 = obj;
                return c6451NHy5;
            case 6:
                obj5 = this.A04;
                str3 = this.A05;
                obj6 = this.A01;
                i3 = 6;
                return new C6451NHy(obj6, obj5, str3, r13, i3);
            case 7:
                return new C6451NHy(this.A01, this.A02, this.A04, this.A05, r13, 7);
            default:
                obj6 = this.A01;
                str3 = this.A05;
                obj5 = this.A04;
                i3 = 8;
                return new C6451NHy(obj6, obj5, str3, r13, i3);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:156:0x041a A[Catch: Exception -> 0x045f, CancellationException -> 0x04e2, TRY_ENTER, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x04e2, Exception -> 0x045f, blocks: (B:152:0x040d, B:153:0x0410, B:156:0x041a, B:158:0x044f, B:159:0x045b, B:25:0x00bc, B:26:0x00bf, B:28:0x00cd, B:30:0x00d3, B:32:0x00dd, B:149:0x03fc, B:33:0x00e8, B:22:0x00a2), top: B:190:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:159:0x045b A[Catch: Exception -> 0x045f, CancellationException -> 0x04e2, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x04e2, Exception -> 0x045f, blocks: (B:152:0x040d, B:153:0x0410, B:156:0x041a, B:158:0x044f, B:159:0x045b, B:25:0x00bc, B:26:0x00bf, B:28:0x00cd, B:30:0x00d3, B:32:0x00dd, B:149:0x03fc, B:33:0x00e8, B:22:0x00a2), top: B:190:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:88:0x024c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x024d  */
    public final Object invokeSuspend(Object obj) throws 0S4 {
        1HI r1;
        C5330Mma c5330Mma;
        String str;
        Object value;
        Object objCollect;
        C5140Mhf c5140MhfA02;
        C5140Mhf c5140MhfA03;
        ImagineGeneratedMedia imagineGeneratedMedia;
        Yoq yoq;
        Object value2;
        ImagineGeneratedMedia imagineGeneratedMedia2;
        1HI r2;
        C2419Lbg c2419Lbg;
        C2459LcQ c2459LcQ;
        boolean zA1V;
        CloseFriendsFeedFragmentNavigation closeFriendsFeedFragmentNavigation;
        1G5 r4;
        long j;
        Object objA00 = obj;
        switch (this.$t) {
            case 0:
                Sen sen = (Sen) this.A02;
                r1 = 1HI.A02;
                int i = this.A00;
                if (i == 0) {
                    04M.A01(objA00);
                    MM7 mm7 = (MM7) this.A04;
                    UgcAiBotSearchService ugcAiBotSearchService = mm7.A03;
                    FbUserSession fbUserSession = mm7.A00;
                    String str2 = this.A05;
                    this.A02 = sen;
                    this.A00 = 1;
                    objA00 = ugcAiBotSearchService.A00(fbUserSession, str2, this);
                    if (objA00 == r1) {
                        return r1;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw 18k.A0i();
                        }
                        04M.A01(objA00);
                        return Unit.INSTANCE;
                    }
                    04M.A01(objA00);
                }
                this.A02 = null;
                this.A03 = null;
                this.A00 = 2;
                objCollect = sen.emit(objA00, this);
                if (objCollect == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                1HI r3 = 1HI.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    04M.A01(objA00);
                    LCg lCg = (LCg) this.A04;
                    MM7 mm8 = lCg.A03;
                    Context contextA08 = Dhg.A08(lCg.A00);
                    String str3 = this.A05;
                    LifecycleOwner lifecycleOwner = (LifecycleOwner) this.A01;
                    csz.A0q(str3, 1);
                    csz.A0f(lifecycleOwner);
                    1fT r5 = 1wL.A02(new C2501LdC(QJa.A00, true, false), Fv5.A17(lifecycleOwner), new 1wR(new C6452NHz(contextA08, mm8, str3, null, false)), 1wI.A01);
                    NIB nibA02 = NIB.A02(lCg, null, 14);
                    this.A02 = null;
                    this.A03 = null;
                    this.A00 = 1;
                    if (1wa.A00(this, nibA02, r5) == r3) {
                        return r3;
                    }
                } else {
                    if (i2 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA00);
                }
                throw Fv4.A0g();
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Object obj2 = this.A01;
                r2 = 1HI.A02;
                int i3 = this.A00;
                try {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            04M.A01(objA00);
                        } else {
                            if (i3 != 2) {
                                throw 18k.A0i();
                            }
                            c2419Lbg = (C2419Lbg) this.A03;
                            c2459LcQ = (C2459LcQ) this.A02;
                            04M.A01(objA00);
                        }
                        zA1V = 001.A1V(objA00);
                        closeFriendsFeedFragmentNavigation = (CloseFriendsFeedFragmentNavigation) this.A04;
                        if (zA1V) {
                            ArrayList arrayListA1E = QJb.A1E(this.A05, c2419Lbg.A03);
                            String str4 = c2419Lbg.A01;
                            String str5 = c2419Lbg.A02;
                            String str6 = c2419Lbg.A00;
                            csz.A0n(str4);
                            csz.A0q(str5, 1);
                            csz.A0q(str6, 2);
                            C2419Lbg c2419Lbg2 = new C2419Lbg();
                            c2419Lbg2.A01 = str4;
                            c2419Lbg2.A02 = str5;
                            c2419Lbg2.A00 = str6;
                            c2419Lbg2.A03 = arrayListA1E;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            Boolean bool = c2459LcQ.A01;
                            C3829LzR c3829LzR = new C3829LzR();
                            c3829LzR.A00 = c2419Lbg2;
                            c3829LzR.A01 = bool;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            1HN r6 = new 1HN((5Jf) null);
                            r6.A0P(c3829LzR);
                            closeFriendsFeedFragmentNavigation.A0c = r6;
                        } else {
                            CloseFriendsFeedFragmentNavigation.A0D(closeFriendsFeedFragmentNavigation);
                        }
                        return Unit.INSTANCE;
                    }
                    04M.A01(objA00);
                    CloseFriendsFeedFragmentNavigation closeFriendsFeedFragmentNavigation2 = (CloseFriendsFeedFragmentNavigation) this.A04;
                    CloseFriendsFeedAudienceManager closeFriendsFeedAudienceManager = (CloseFriendsFeedAudienceManager) 19I.A0F(closeFriendsFeedFragmentNavigation2.A03);
                    FbUserSession fbUserSession2 = closeFriendsFeedFragmentNavigation2.A01;
                    this.A01 = obj2;
                    this.A00 = 1;
                    objA00 = closeFriendsFeedAudienceManager.A02(fbUserSession2, this);
                    if (objA00 == r2) {
                        return r2;
                    }
                    C2459LcQ c2459LcQ2 = (C2459LcQ) objA00;
                    CloseFriendsFeedFragmentNavigation closeFriendsFeedFragmentNavigation3 = (CloseFriendsFeedFragmentNavigation) this.A04;
                    Boolean bool2 = c2459LcQ2.A01;
                    closeFriendsFeedFragmentNavigation3.A0R = bool2;
                    c2419Lbg = c2459LcQ2.A00;
                    if (c2419Lbg == null) {
                        CloseFriendsFeedFragmentNavigation.A0D(closeFriendsFeedFragmentNavigation3);
                        return Unit.INSTANCE;
                    }
                    List list = c2419Lbg.A03;
                    String str7 = this.A05;
                    if (list.contains(str7)) {
                        C3829LzR c3829LzR2 = new C3829LzR();
                        c3829LzR2.A00 = c2419Lbg;
                        c3829LzR2.A01 = bool2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        1HN r7 = new 1HN((5Jf) null);
                        r7.A0P(c3829LzR2);
                        closeFriendsFeedFragmentNavigation3.A0c = r7;
                        return Unit.INSTANCE;
                    }
                    CloseFriendsFeedAudienceManager closeFriendsFeedAudienceManager2 = (CloseFriendsFeedAudienceManager) 19I.A0F(closeFriendsFeedFragmentNavigation3.A03);
                    FbUserSession fbUserSession3 = closeFriendsFeedFragmentNavigation3.A01;
                    this.A01 = null;
                    this.A02 = c2459LcQ2;
                    this.A03 = c2419Lbg;
                    this.A00 = 2;
                    Object objA01 = CloseFriendsFeedAudienceManager.A00(fbUserSession3, c2419Lbg, closeFriendsFeedAudienceManager2, Collections.singletonList(str7), QJa.A00, this);
                    if (objA01 != r2) {
                        c2459LcQ = c2459LcQ2;
                        objA00 = objA01;
                        zA1V = 001.A1V(objA00);
                        closeFriendsFeedFragmentNavigation = (CloseFriendsFeedFragmentNavigation) this.A04;
                        if (zA1V) {
                            ArrayList arrayListA1E2 = QJb.A1E(this.A05, c2419Lbg.A03);
                            String str8 = c2419Lbg.A01;
                            String str9 = c2419Lbg.A02;
                            String str10 = c2419Lbg.A00;
                            csz.A0n(str8);
                            csz.A0q(str9, 1);
                            csz.A0q(str10, 2);
                            C2419Lbg c2419Lbg3 = new C2419Lbg();
                            c2419Lbg3.A01 = str8;
                            c2419Lbg3.A02 = str9;
                            c2419Lbg3.A00 = str10;
                            c2419Lbg3.A03 = arrayListA1E2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            Boolean bool3 = c2459LcQ.A01;
                            C3829LzR c3829LzR3 = new C3829LzR();
                            c3829LzR3.A00 = c2419Lbg3;
                            c3829LzR3.A01 = bool3;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            1HN r8 = new 1HN((5Jf) null);
                            r8.A0P(c3829LzR3);
                            closeFriendsFeedFragmentNavigation.A0c = r8;
                        } else {
                            CloseFriendsFeedFragmentNavigation.A0D(closeFriendsFeedFragmentNavigation);
                        }
                        return Unit.INSTANCE;
                    }
                    return r2;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    0sS.A0O("CloseFriendsFeedNav", e2, "Failed to add post author to Close Friends");
                    CloseFriendsFeedFragmentNavigation.A0D((CloseFriendsFeedFragmentNavigation) this.A04);
                }
                break;
            case 3:
                Object obj3 = this.A01;
                1HI r9 = 1HI.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 == 1) {
                        04M.A01(objA00);
                    } else {
                        if (i4 != 2) {
                            throw 18k.A0i();
                        }
                        04M.A01(objA00);
                    }
                    N16 n16 = (N16) objA00;
                    1X1.A01(n16.getClass());
                    return n16.A01;
                }
                04M.A01(objA00);
                3CK r10 = 1EX.A00();
                csz.A0a(r10);
                NHX nhx = new NHX(this.A04, this.A05, null, 22);
                this.A01 = obj3;
                this.A00 = 1;
                objA00 = 1G9.A00(this, r10, nhx);
                if (objA00 == r9) {
                    return r9;
                }
                Bitmap bitmap = (Bitmap) objA00;
                if (bitmap == null) {
                    0sS.A0E("DropInRepository", 0SF.A0b("uploadImage: FAILED - Bitmap loading returned null for URI: ", this.A05));
                    return null;
                }
                bitmap.getWidth();
                bitmap.getHeight();
                bitmap.getConfig();
                aVt avt = aVt.A00;
                3CK r11 = 1EX.A00();
                csz.A0a(r11);
                NIC nic = new NIC(bitmap, avt, this.A04, null, 50);
                this.A01 = null;
                this.A02 = null;
                this.A03 = null;
                this.A00 = 2;
                objA00 = 1G9.A00(this, r11, nic);
                if (objA00 == r9) {
                    return r9;
                }
                N16 n17 = (N16) objA00;
                1X1.A01(n17.getClass());
                return n17.A01;
            case 4:
                5zU r12 = (5zU) this.A03;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA00);
                List list2 = (List) this.A02;
                String str11 = this.A05;
                C1744LCw c1744LCw = (C1744LCw) this.A04;
                Object obj4 = this.A01;
                int i5 = 0;
                for (Object obj5 : list2) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    String str12 = (String) obj5;
                    MCF mcf = MCF.IMAGE;
                    ImagineEditCanvasParams imagineEditCanvasParams = c1744LCw.A04;
                    EditCanvasMediaParams editCanvasMediaParams = imagineEditCanvasParams.A02;
                    Integer num = editCanvasMediaParams.A04;
                    Integer num2 = editCanvasMediaParams.A02;
                    c1744LCw.A03.A07(new C5140Mhf(N4R.A00, null, new ImagineGeneratedMedia(mcf, MGL.IMAGINE, null, null, null, null, str12, "", str11, null, null, null, null, null, null, null, null, imagineEditCanvasParams.A0A, null, 001.A0z(), (num == null || num2 == null) ? ImagineNetworkService.A0E : 02y.A00(num, num2), false, false), null, str11, 002.A0n(i5)), 7Br.A0v(i5));
                    1G9.A01(0Rv.A00, 1Eu.A00, new C6444NGs(obj4, c1744LCw, str12, null, i5, 1), r12);
                    i5 = i6;
                }
                return Unit.INSTANCE;
            case 5:
                Object obj6 = this.A02;
                r1 = 1HI.A02;
                int i7 = this.A00;
                if (i7 == 0) {
                    04M.A01(objA00);
                    c5330Mma = (C5330Mma) this.A04;
                    str = c5330Mma.A04.A06;
                    if (str == null || str.length() == 0) {
                        Application application = c5330Mma.A00;
                        String str13 = AbstractC1600L6t.A0n(c5330Mma.A0H).A0B;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        this.A02 = obj6;
                        this.A00 = 1;
                        objA00 = AbstractC5322MmR.A05(application, str13, this, jElapsedRealtime);
                        if (objA00 == r1) {
                            return r1;
                        }
                    }
                    C6353NCc c6353NCcA01 = ((ImagineEditCanvasRepository) this.A01).A01(c5330Mma.A04.A01, str, C5330Mma.A00(c5330Mma), this.A05, c5330Mma.A0B);
                    C6357NCg c6357NCg = new C6357NCg(c5330Mma, 4);
                    this.A02 = null;
                    this.A03 = null;
                    this.A00 = 3;
                    objCollect = c6353NCcA01.collect(c6357NCg, this);
                    if (objCollect == r1) {
                        return r1;
                    }
                    return Unit.INSTANCE;
                }
                if (i7 != 1) {
                    if (i7 == 2) {
                        04M.A01(objA00);
                    } else {
                        04M.A01(objA00);
                    }
                    return Unit.INSTANCE;
                }
                04M.A01(objA00);
                c5140MhfA02 = ((ImagineEditCanvasRepository) this.A01).A02();
                if (c5140MhfA02 != null || (imagineGeneratedMedia2 = c5140MhfA02.A02) == null) {
                    str = null;
                } else {
                    str = imagineGeneratedMedia2.A08;
                }
                ImagineEditCanvasRepository imagineEditCanvasRepository = (ImagineEditCanvasRepository) this.A01;
                c5330Mma = (C5330Mma) this.A04;
                c5140MhfA03 = imagineEditCanvasRepository.A02();
                if (c5140MhfA03 != null && (imagineGeneratedMedia = c5140MhfA03.A02) != null) {
                    c5330Mma.A06.A02(C6613NOk.A04(imagineGeneratedMedia, 160));
                    yoq = c5330Mma.A0H;
                    do {
                        value2 = yoq.getValue();
                    } while (!yoq.AYl(value2, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value2, null, null, null, imagineGeneratedMedia.A08, null, null, null, null, null, null, null, null, 0, 0, -3, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                }
                C6353NCc c6353NCcA02 = ((ImagineEditCanvasRepository) this.A01).A01(c5330Mma.A04.A01, str, C5330Mma.A00(c5330Mma), this.A05, c5330Mma.A0B);
                C6357NCg c6357NCg2 = new C6357NCg(c5330Mma, 4);
                this.A02 = null;
                this.A03 = null;
                this.A00 = 3;
                objCollect = c6353NCcA02.collect(c6357NCg2, this);
                if (objCollect == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
                C5330Mma c5330Mma2 = (C5330Mma) this.A04;
                if (objA00 == null) {
                    Yoq yoq2 = c5330Mma2.A0H;
                    do {
                        value = yoq2.getValue();
                    } while (!yoq2.AYl(value, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value, null, 0Rv.A0N, null, null, null, null, null, null, null, null, null, null, 0, 0, -131073, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                } else {
                    1Gc r13 = 1G9.A04(1GE.A00, NIA.A01(objA00, this.A01, null, 87), c5330Mma2.A0D);
                    c5330Mma2.A0F = r13;
                    if (r13 != null) {
                        this.A02 = null;
                        this.A03 = null;
                        this.A00 = 2;
                        if (r13.E80(this) == r1) {
                            return r1;
                        }
                    }
                    c5140MhfA02 = ((ImagineEditCanvasRepository) this.A01).A02();
                    if (c5140MhfA02 != null) {
                        str = null;
                    } else {
                        str = null;
                    }
                    ImagineEditCanvasRepository imagineEditCanvasRepository2 = (ImagineEditCanvasRepository) this.A01;
                    c5330Mma = (C5330Mma) this.A04;
                    c5140MhfA03 = imagineEditCanvasRepository2.A02();
                    if (c5140MhfA03 != null) {
                        c5330Mma.A06.A02(C6613NOk.A04(imagineGeneratedMedia, 160));
                        yoq = c5330Mma.A0H;
                        do {
                            value2 = yoq.getValue();
                        } while (!yoq.AYl(value2, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value2, null, null, null, imagineGeneratedMedia.A08, null, null, null, null, null, null, null, null, 0, 0, -3, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                    }
                    C6353NCc c6353NCcA03 = ((ImagineEditCanvasRepository) this.A01).A01(c5330Mma.A04.A01, str, C5330Mma.A00(c5330Mma), this.A05, c5330Mma.A0B);
                    C6357NCg c6357NCg3 = new C6357NCg(c5330Mma, 4);
                    this.A02 = null;
                    this.A03 = null;
                    this.A00 = 3;
                    objCollect = c6353NCcA03.collect(c6357NCg3, this);
                    if (objCollect == r1) {
                        return r1;
                    }
                }
                return Unit.INSTANCE;
            case 6:
                1HI r14 = 1HI.A02;
                int i8 = this.A00;
                if (i8 != 0) {
                    if (i8 == 1) {
                        04M.A01(objA00);
                    } else {
                        if (i8 != 2) {
                            throw 18k.A0i();
                        }
                        04M.A01(objA00);
                    }
                    ScheduleMessageViewModel.A02((ScheduleMessageViewModel) this.A04);
                    return Unit.INSTANCE;
                }
                04M.A01(objA00);
                ScheduleMessageViewModel scheduleMessageViewModel = (ScheduleMessageViewModel) this.A04;
                String str14 = this.A05;
                this.A00 = 1;
                objA00 = ScheduleMessageViewModel.A00(scheduleMessageViewModel, str14, this);
                if (objA00 == r14) {
                    return r14;
                }
                List list3 = (List) objA00;
                C5165Mi4 c5165Mi4 = (C5165Mi4) this.A01;
                if (c5165Mi4 != null) {
                    ((ScheduleMessageViewModel) this.A04).A06(c5165Mi4);
                }
                ArrayList arrayListA0z = 001.A0z();
                for (Object obj7 : list3) {
                    if (((C5165Mi4) obj7).A01 == 0Rv.A00) {
                        arrayListA0z.add(obj7);
                    }
                }
                ScheduleMessageViewModel scheduleMessageViewModel2 = (ScheduleMessageViewModel) this.A04;
                this.A02 = null;
                this.A03 = null;
                this.A00 = 2;
                if (ScheduleMessageViewModel.A01(scheduleMessageViewModel2, arrayListA0z, this) == r14) {
                    return r14;
                }
                ScheduleMessageViewModel.A02((ScheduleMessageViewModel) this.A04);
                return Unit.INSTANCE;
            case 7:
                int i9 = this.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA00);
                    return Unit.INSTANCE;
                }
                04M.A01(objA00);
                Object objA0q = 18k.A0q(((AbstractC4687MZq) this.A04).A02);
                Objects.requireNonNull(objA0q);
                throw AbstractC1603L6w.A0j(objA0q);
            default:
                r2 = 1HI.A02;
                int i10 = this.A00;
                if (i10 == 0) {
                    r4 = Dhh.A0v(objA00);
                    String str15 = ((C4738Maq) Fv3.A0w(this.A01)).A00;
                    r4.element = str15;
                    String str16 = this.A05;
                    csz.A0q(str16, 0);
                    csz.A0q(str15, 1);
                    if (!str16.startsWith(str15)) {
                        r4.element = QJX.A0c(str16, (CharSequence) r4.element);
                        ((2Vu) this.A01).A04(C6609NOg.A01(r4, 54));
                    }
                } else {
                    if (i10 != 1) {
                        throw 18k.A0i();
                    }
                    r4 = (1G5) this.A02;
                    04M.A01(objA00);
                }
                do {
                    int length = ((String) r4.element).length();
                    String str17 = this.A05;
                    if (length >= str17.length()) {
                        return Unit.INSTANCE;
                    }
                    String strSubstring = str17.substring(0, length + 1);
                    r4.element = strSubstring;
                    NOJ.A00((2Vu) this.A01, strSubstring, 27);
                    C3300Lqq c3300Lqq = (C3300Lqq) this.A04;
                    Set set = C3300Lqq.A03;
                    j = c3300Lqq.A00;
                    this.A02 = r4;
                    this.A03 = null;
                    this.A00 = 1;
                } while (1yl.A01(this, j) != r2);
                return r2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6451NHy(Object obj, Object obj2, Object obj3, String str, 5Bx r6, int i) {
        super(2, r6);
        this.$t = i;
        this.A04 = obj3;
        this.A05 = str;
        this.A01 = obj;
        this.A02 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6451NHy(Object obj, Object obj2, String str, 5Bx r5, int i) {
        super(2, r5);
        this.$t = i;
        this.A04 = obj2;
        this.A01 = obj;
        this.A05 = str;
    }
}
