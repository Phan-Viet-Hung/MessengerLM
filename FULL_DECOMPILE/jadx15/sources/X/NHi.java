package X;

import android.graphics.RectF;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbpay.w3c.api.FbW3CSrcDecryptHelper;
import com.facebook.hatch.host.entrycontext.FbMuseEntryContextHandoff;
import com.facebook.messaging.homebase.HomebaseDashboardViewModel;
import com.facebook.messaging.homebase.repository.HomebaseRepository;
import com.fbpay.w3c.security.SecurityProviderEphemeral;
import com.google.common.util.concurrent.SettableFuture;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHi extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;
    public final String A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHi(WUN wun, HomebaseDashboardViewModel homebaseDashboardViewModel, String str, String str2, 5Bx r6) {
        super(2, r6);
        this.$t = 3;
        this.A05 = homebaseDashboardViewModel;
        this.A07 = str;
        this.A06 = str2;
        this.A04 = wun;
    }

    public final 5Bx create(Object obj, 5Bx r11) {
        Object obj2;
        Object obj3;
        String str;
        String str2;
        Object obj4;
        Object obj5;
        int i;
        switch (this.$t) {
            case 0:
                obj3 = this.A05;
                str = this.A07;
                obj2 = this.A04;
                obj4 = this.A01;
                str2 = this.A06;
                obj5 = this.A02;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                obj3 = this.A05;
                str = this.A07;
                obj2 = this.A04;
                obj4 = this.A01;
                str2 = this.A06;
                obj5 = this.A02;
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj2 = this.A04;
                obj3 = this.A05;
                str = this.A07;
                str2 = this.A06;
                obj4 = this.A01;
                obj5 = this.A02;
                i = 2;
                break;
            case 3:
                return new NHi((WUN) this.A04, (HomebaseDashboardViewModel) this.A05, this.A07, this.A06, r11);
            default:
                str = this.A07;
                obj5 = this.A02;
                obj4 = this.A01;
                str2 = this.A06;
                obj2 = this.A04;
                obj3 = this.A05;
                i = 4;
                break;
        }
        return new NHi(obj5, obj2, obj3, obj4, str, str2, r11, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:146:0x0430  */
    /* JADX WARN: Code duplicated, block: B:148:0x0446 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:149:0x0447  */
    public final Object invokeSuspend(Object obj) throws 0Up {
        Object objAgM;
        WUN wun;
        HomebaseDashboardViewModel homebaseDashboardViewModel;
        String str;
        Function1 function1;
        Object value;
        Object value2;
        Object value3;
        C5344Mmo c5344Mmo;
        String str2;
        Object objA00 = obj;
        try {
            switch (this.$t) {
                case 0:
                    1HI r1 = 1HI.A02;
                    int i = this.A00;
                    if (i != 0) {
                        if (i == 1) {
                            04M.A01(objA00);
                        } else {
                            if (i != 2) {
                                throw 18k.A0i();
                            }
                            04M.A01(objA00);
                        }
                        ((SettableFuture) this.A02).set((String) objA00);
                    } else {
                        04M.A01(objA00);
                        Wkt wkt = (Wkt) this.A05;
                        XWs xWs = wkt.A07;
                        String str3 = this.A07;
                        Wkv wkv = (Wkv) this.A04;
                        WUq wUq = wkt.A01;
                        SecurityProviderEphemeral securityProviderEphemeral = wUq.A00;
                        csz.A0t(securityProviderEphemeral, "null cannot be cast to non-null type com.fbpay.w3c.security.SecurityProviderEphemeral");
                        String str4 = wUq.A01;
                        csz.A0t(str4, 18j.A00(0));
                        SettableFuture settableFutureA00 = XRQ.A00(xWs, securityProviderEphemeral, wkv, str3, str4, new YVe(wkt, 0));
                        this.A00 = 1;
                        objA00 = 4li.A00(settableFutureA00, this);
                        if (objA00 == r1) {
                            return r1;
                        }
                    }
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    Wkt wkt2 = (Wkt) this.A05;
                    XWs xWs2 = wkt2.A07;
                    SecurityProviderEphemeral securityProviderEphemeral2 = wkt2.A01.A00;
                    csz.A0t(securityProviderEphemeral2, "null cannot be cast to non-null type com.fbpay.w3c.security.SecurityProviderEphemeral");
                    String str5 = this.A06;
                    Wkv wkv2 = (Wkv) this.A04;
                    boolean zA03 = ((1Fr) 190.A03(180249)).A03();
                    this.A03 = null;
                    this.A00 = 2;
                    objA00 = 1G9.A00(this, 1EX.A00(), new FbW3CSrcDecryptHelper.performQuery.2(fbUserSession, xWs2, securityProviderEphemeral2, wkv2, (String) objA00, str5, (5Bx) null, zA03));
                    if (objA00 == r1) {
                        return r1;
                    }
                    ((SettableFuture) this.A02).set((String) objA00);
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                    1HI r2 = 1HI.A02;
                    int i2 = this.A00;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            04M.A01(objA00);
                        } else {
                            if (i2 != 2) {
                                throw 18k.A0i();
                            }
                            04M.A01(objA00);
                        }
                        ((SettableFuture) this.A02).set((String) objA00);
                    } else {
                        04M.A01(objA00);
                        Wkt wkt3 = (Wkt) this.A05;
                        XWs xWs3 = wkt3.A07;
                        String str6 = this.A07;
                        Wkv wkv3 = (Wkv) this.A04;
                        WUq wUq2 = wkt3.A01;
                        SecurityProviderEphemeral securityProviderEphemeral3 = wUq2.A00;
                        csz.A0t(securityProviderEphemeral3, "null cannot be cast to non-null type com.fbpay.w3c.security.SecurityProviderEphemeral");
                        String str7 = wUq2.A01;
                        csz.A0t(str7, 18j.A00(0));
                        SettableFuture settableFutureA01 = XRQ.A00(xWs3, securityProviderEphemeral3, wkv3, str6, str7, new YVe(wkt3, 1));
                        this.A00 = 1;
                        objA00 = 4li.A00(settableFutureA01, this);
                        if (objA00 == r2) {
                            return r2;
                        }
                    }
                    FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                    Wkt wkt4 = (Wkt) this.A05;
                    XWs xWs4 = wkt4.A07;
                    SecurityProviderEphemeral securityProviderEphemeral4 = wkt4.A01.A00;
                    csz.A0t(securityProviderEphemeral4, "null cannot be cast to non-null type com.fbpay.w3c.security.SecurityProviderEphemeral");
                    String str8 = this.A06;
                    Wkv wkv4 = (Wkv) this.A04;
                    boolean zA04 = ((1Fr) 190.A03(180249)).A03();
                    this.A03 = null;
                    this.A00 = 2;
                    objA00 = 1G9.A00(this, 1EX.A00(), new FbW3CSrcDecryptHelper.performSwapQuery.2(fbUserSession2, xWs4, securityProviderEphemeral4, wkv4, str8, (String) objA00, (5Bx) null, zA04));
                    if (objA00 == r2) {
                        return r2;
                    }
                    ((SettableFuture) this.A02).set((String) objA00);
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    1HI r3 = 1HI.A02;
                    int i3 = this.A00;
                    if (i3 == 0) {
                        04M.A01(objA00);
                        function1 = (Function1) this.A04;
                        FbMuseEntryContextHandoff fbMuseEntryContextHandoff = (FbMuseEntryContextHandoff) this.A05;
                        String str9 = this.A07;
                        String str10 = this.A06;
                        Function0 function0 = (Function0) this.A01;
                        Function3 function3 = (Function3) this.A02;
                        this.A03 = function1;
                        this.A00 = 1;
                        objA00 = FbMuseEntryContextHandoff.A00(fbMuseEntryContextHandoff, str9, str10, this, function0, function3);
                        if (objA00 == r3) {
                            return r3;
                        }
                    } else {
                        if (i3 != 1) {
                            throw 18k.A0i();
                        }
                        function1 = (Function1) this.A03;
                        04M.A01(objA00);
                    }
                    return function1.invoke(objA00);
                case 3:
                    1HI r4 = 1HI.A02;
                    int i4 = this.A00;
                    if (i4 != 0) {
                        if (i4 == 1) {
                            04M.A01(objA00);
                            objAgM = ((04J) objA00).value;
                        } else if (i4 == 2) {
                            objAgM = this.A01;
                            04M.A01(objA00);
                            wun = (WUN) this.A04;
                            homebaseDashboardViewModel = (HomebaseDashboardViewModel) this.A05;
                            str = this.A07;
                            if (04J.A00(objAgM) != null && wun != null) {
                                if (HomebaseDashboardViewModel.A0b(homebaseDashboardViewModel, wun.A02.A00)) {
                                    homebaseDashboardViewModel.A0Q.remove(wun.A02);
                                } else {
                                    HomebaseDashboardViewModel.A0J(wun, homebaseDashboardViewModel, str, wun.A03.A08);
                                    this.A01 = objAgM;
                                    this.A02 = homebaseDashboardViewModel;
                                    this.A03 = null;
                                    this.A00 = 3;
                                    if (HomebaseDashboardViewModel.A07(homebaseDashboardViewModel, this) == r4) {
                                        return r4;
                                    }
                                }
                            }
                        } else {
                            homebaseDashboardViewModel = (HomebaseDashboardViewModel) this.A02;
                            04M.A01(objA00);
                        }
                        HomebaseDashboardViewModel.A0I(Wa4.A00, homebaseDashboardViewModel);
                    } else {
                        04M.A01(objA00);
                        HomebaseRepository homebaseRepository = ((HomebaseDashboardViewModel) this.A05).A09;
                        String str11 = this.A07;
                        String str12 = this.A06;
                        this.A00 = 1;
                        objAgM = homebaseRepository.AgM(str11, str12, this);
                        if (objAgM == r4) {
                            return r4;
                        }
                    }
                    WUN wun2 = (WUN) this.A04;
                    HomebaseDashboardViewModel homebaseDashboardViewModel2 = (HomebaseDashboardViewModel) this.A05;
                    if ((!(objAgM instanceof 04K)) && wun2 != null && HomebaseDashboardViewModel.A0b(homebaseDashboardViewModel2, wun2.A02.A00)) {
                        this.A01 = objAgM;
                        this.A02 = null;
                        this.A00 = 2;
                        if (HomebaseDashboardViewModel.A07(homebaseDashboardViewModel2, this) == r4) {
                            return r4;
                        }
                    }
                    wun = (WUN) this.A04;
                    homebaseDashboardViewModel = (HomebaseDashboardViewModel) this.A05;
                    str = this.A07;
                    if (04J.A00(objAgM) != null) {
                        if (HomebaseDashboardViewModel.A0b(homebaseDashboardViewModel, wun.A02.A00)) {
                            homebaseDashboardViewModel.A0Q.remove(wun.A02);
                        } else {
                            HomebaseDashboardViewModel.A0J(wun, homebaseDashboardViewModel, str, wun.A03.A08);
                            this.A01 = objAgM;
                            this.A02 = homebaseDashboardViewModel;
                            this.A03 = null;
                            this.A00 = 3;
                            if (HomebaseDashboardViewModel.A07(homebaseDashboardViewModel, this) == r4) {
                                return r4;
                            }
                            HomebaseDashboardViewModel.A0I(Wa4.A00, homebaseDashboardViewModel);
                        }
                    }
                    break;
                default:
                    1HI r5 = 1HI.A02;
                    int i5 = this.A00;
                    try {
                        if (i5 == 0) {
                            04M.A01(objA00);
                            String str13 = this.A07;
                            RectF rectF = (RectF) this.A02;
                            C5344Mmo c5344Mmo2 = (C5344Mmo) this.A01;
                            int i6 = c5344Mmo2.A01;
                            int i7 = c5344Mmo2.A00;
                            String str14 = this.A06;
                            csz.A0n(str13);
                            csz.A0q(rectF, 1);
                            csz.A0h(str14);
                            MPO mpo = new MPO();
                            mpo.A04 = str13;
                            mpo.A02 = rectF;
                            mpo.A01 = i6;
                            mpo.A00 = i7;
                            mpo.A03 = str14;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            NRD nrd = (NRD) this.A04;
                            this.A03 = null;
                            this.A00 = 1;
                            3CK r6 = 1GE.A00;
                            objA00 = 1G9.A00(this, 7Mr.A01, new NID(mpo, (C6083N1h) nrd, (5Bx) null, 8));
                            if (objA00 == r5) {
                                return r5;
                            }
                        } else {
                            if (i5 != 1) {
                                throw 18k.A0i();
                            }
                            04M.A01(objA00);
                        }
                        AbstractC4265MIo abstractC4265MIo = (AbstractC4265MIo) objA00;
                        if (abstractC4265MIo instanceof C3931M4w) {
                            C4422MOx c4422MOx = (C4422MOx) ((C3931M4w) abstractC4265MIo).A00;
                            String str15 = c4422MOx.A03;
                            String str16 = c4422MOx.A02;
                            if (str16 == null) {
                                str16 = "";
                            }
                            C5084Mgi c5084Mgi = (C5084Mgi) this.A05;
                            String str17 = this.A06;
                            c5084Mgi.A0B = str17;
                            RectF rectF2 = (RectF) this.A02;
                            c5084Mgi.A01 = rectF2;
                            Iterator it = ((C5344Mmo) this.A01).A0G.iterator();
                            int i8 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    RectF rectF3 = (RectF) it.next();
                                    if (rectF3.left != rectF2.left || rectF3.top != rectF2.top || rectF3.right != rectF2.right || rectF3.bottom != rectF2.bottom) {
                                        i8++;
                                    }
                                } else {
                                    i8 = -1;
                                }
                            }
                            if (i8 >= 0) {
                                c5084Mgi.A0C.put(7Br.A0v(i8), str17);
                            }
                            String str18 = c4422MOx.A01;
                            String str19 = c4422MOx.A00;
                            MCF mcf = MCF.IMAGE;
                            C5344Mmo c5344Mmo3 = (C5344Mmo) this.A01;
                            ImagineGeneratedMedia imagineGeneratedMedia = new ImagineGeneratedMedia(mcf, MGL.FACE_SWAP, null, null, null, null, str15, str16, "", null, str18, str19, null, null, null, null, null, null, null, 001.A0z(), 02y.A00(7Br.A0v(c5344Mmo3.A01), 7Br.A0v(c5344Mmo3.A00)), false, false);
                            C5145Mhk c5145MhkA00 = c5084Mgi.A0A.A00();
                            c5084Mgi.A0A.A01(new C5145Mhk(imagineGeneratedMedia, c5145MhkA00 != null ? c5145MhkA00.A00 : null, 0Rv.A00, null, null, null, true));
                            Yoq yoq = c5084Mgi.A0K;
                            do {
                                value3 = yoq.getValue();
                                c5344Mmo = (C5344Mmo) value3;
                                str2 = str16;
                                if (str16 == null) {
                                    str2 = c5344Mmo.A0D;
                                }
                            } while (!yoq.AYl(value3, C5344Mmo.A00(null, null, null, null, null, null, c5344Mmo, null, null, str15, str16, null, null, str15, str2, null, null, null, null, 0, 0, -939524124, 15, true, true, false, false, false, false, false, false, false, false, false, false)));
                            C5318MmN c5318MmN = c5084Mgi.A05;
                            if (c5318MmN != null) {
                                java.util.Map mapA00 = C5318MmN.A00(c5318MmN);
                                mapA00.put("media_id", str16);
                                if (str18 != null) {
                                    mapA00.put("response_id", str18);
                                }
                                C5318MmN.A04(c5318MmN, "face_swap_generation_success");
                            }
                            c5084Mgi.A0F.invoke();
                        } else {
                            if (!(abstractC4265MIo instanceof C3930M4v)) {
                                throw 18k.A1A();
                            }
                            C5084Mgi c5084Mgi2 = (C5084Mgi) this.A05;
                            Yoq yoq2 = c5084Mgi2.A0K;
                            do {
                                value2 = yoq2.getValue();
                            } while (!yoq2.AYl(value2, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value2, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, -134217729, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                            MNT mnt = (MNT) ((C3930M4v) abstractC4265MIo).A00;
                            String str20 = mnt.A00;
                            boolean z = mnt.A01;
                            0sS.A0E("FaceSwapDebug", 0SF.A1N("generateFaceSwap failed: msg='", str20, "', retryable=", z));
                            C5318MmN c5318MmN2 = c5084Mgi2.A05;
                            if (c5318MmN2 != null) {
                                String str21 = str20;
                                if (str20.length() == 0) {
                                    str21 = "Unknown error";
                                }
                                csz.A0n(str21);
                                C5318MmN.A03(c5318MmN2, str21, z);
                                C5318MmN.A04(c5318MmN2, "face_swap_generation_failure");
                            }
                            c5084Mgi2.A09.A01();
                            if (str20.length() == 0) {
                                str20 = "Face swap failed. Please try again.";
                            }
                            C5081Mge c5081Mge = c5084Mgi2.A08;
                            if (c5081Mge != null) {
                                c5081Mge.A01(new C5108Mh8(str20, z ? new C6553NMb((RectF) this.A02, c5084Mgi2, this.A06, 22) : null));
                            }
                        }
                    } catch (Exception e) {
                        C5084Mgi c5084Mgi3 = (C5084Mgi) this.A05;
                        Yoq yoq3 = c5084Mgi3.A0K;
                        do {
                            value = yoq3.getValue();
                        } while (!yoq3.AYl(value, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, -134217729, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                        0sS.A0H("FaceSwapDebug", "generateFaceSwap exception", e);
                        C5318MmN c5318MmN3 = c5084Mgi3.A05;
                        if (c5318MmN3 != null) {
                            String message = e.getMessage();
                            if (message == null) {
                                message = "Unknown error";
                            }
                            csz.A0n(message);
                            C5318MmN.A03(c5318MmN3, message, true);
                            C5318MmN.A04(c5318MmN3, "face_swap_generation_failure");
                        }
                        C5081Mge c5081Mge2 = c5084Mgi3.A08;
                        if (c5081Mge2 != null) {
                            String message2 = e.getMessage();
                            c5081Mge2.A01(new C5108Mh8(0SF.A0b("Face swap error: ", message2 != null ? message2 : "Unknown error"), new C6553NMb(this.A02, c5084Mgi3, this.A06, 23)));
                        }
                    }
                    break;
            }
        } catch (Exception e2) {
            ((3Bl) this.A02).setException(e2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHi(Object obj, Object obj2, Object obj3, Object obj4, String str, String str2, 5Bx r8, int i) {
        super(2, r8);
        this.$t = i;
        this.A07 = str;
        this.A02 = obj;
        this.A01 = obj4;
        this.A06 = str2;
        this.A04 = obj2;
        this.A05 = obj3;
    }
}
