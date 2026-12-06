package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.immersiveprofile.viewmodel.ImmersiveProfileViewModel;
import com.facebook.messaging.homebase.HomebaseNuxLauncher;
import com.facebook.messaging.homebase.nux.gate.HomebaseNonCoordinatorNuxGate;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photobucket.presentation.mediagallery.PhotoBucketMomentsPresenter;
import com.facebook.messaging.photobucket.repository.MomentRepositoryImpl;
import com.facebook.messaging.photobucket.threadsettings.dataprovider.InlineMomentsDataProviderImpl;
import com.facebook.messaging.photobucket.threadsettings.dataprovider.InlineMomentsDataProviderImpl$getInlineMomentPreviews$2;
import com.facebook.user.model.User;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Kez, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0426Kez extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0426Kez(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, 5Bx r8, int i) {
        super(2, r8);
        this.$t = i;
        this.A06 = obj4;
        this.A04 = obj2;
        this.A05 = obj3;
        this.A03 = obj;
        this.A01 = obj5;
        this.A02 = obj6;
    }

    public final 5Bx create(Object obj, 5Bx r15) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        int i;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        int i2;
        switch (this.$t) {
            case 0:
                obj2 = this.A06;
                obj6 = this.A04;
                obj5 = this.A05;
                obj3 = this.A03;
                obj7 = this.A01;
                obj4 = this.A02;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                obj2 = this.A06;
                obj3 = this.A03;
                obj4 = this.A02;
                obj5 = this.A05;
                obj6 = this.A04;
                obj7 = this.A01;
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj8 = this.A06;
                obj9 = this.A05;
                obj10 = this.A03;
                obj11 = this.A04;
                i2 = 2;
                return new C0426Kez(obj9, obj10, obj8, obj11, r15, i2);
            case 3:
                1xf r3 = (1xf) this.A01;
                C0426Kez c0426Kez = new C0426Kez((FbUserSession) this.A04, (2D6) this.A05, (JkO) this.A06, r15, (Function1) this.A03, r3);
                c0426Kez.A02 = obj;
                return c0426Kez;
            default:
                obj10 = this.A03;
                obj9 = this.A05;
                obj8 = this.A06;
                obj11 = this.A04;
                i2 = 4;
                return new C0426Kez(obj9, obj10, obj8, obj11, r15, i2);
        }
        return new C0426Kez(obj3, obj6, obj5, obj2, obj7, obj4, r15, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:101:0x019f  */
    /* JADX WARN: Code duplicated, block: B:127:0x027e A[PHI: r4
      0x027e: PHI (r4v13 X.HtJ) = (r4v12 X.HtJ), (r4v17 X.HtJ) binds: [B:31:0x0077, B:17:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:130:0x0282  */
    /* JADX WARN: Code duplicated, block: B:30:0x0075 A[Catch: all -> 0x00b0, TRY_ENTER, TryCatch #0 {all -> 0x00b0, blocks: (B:16:0x0053, B:18:0x0057, B:33:0x007f, B:30:0x0075, B:32:0x0079, B:40:0x008f, B:43:0x0094), top: B:135:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0079 A[Catch: all -> 0x00b0, TryCatch #0 {all -> 0x00b0, blocks: (B:16:0x0053, B:18:0x0057, B:33:0x007f, B:30:0x0075, B:32:0x0079, B:40:0x008f, B:43:0x0094), top: B:135:0x000e }] */
    public final Object invokeSuspend(Object obj) throws Throwable {
        19I r0;
        Function1 function1;
        Boolean bool;
        Object objA0H;
        Throwable thA00;
        Object objA00;
        1G5 r6;
        1G5 r5;
        HtJ htJ;
        Object obj2;
        Object objA01 = obj;
        switch (this.$t) {
            case 0:
                1HI r1 = 1HI.A02;
                int i = this.A00;
                if (i != 0) {
                    if (i != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                    return obj;
                }
                04M.A01(objA01);
                ImmersiveProfileViewModel immersiveProfileViewModel = (ImmersiveProfileViewModel) this.A06;
                8eU r4 = (8eU) this.A04;
                if (r4 == 8eU.A08 || r4 == 8eU.A1A || r4 == 8eU.A13) {
                    FbUserSession fbUserSession = (FbUserSession) this.A05;
                    Context context = (Context) this.A03;
                    ThreadKey threadKey = (ThreadKey) this.A01;
                    User user = (User) this.A02;
                    this.A00 = 1;
                    objA00 = ImmersiveProfileViewModel.A00(context, r4, fbUserSession, immersiveProfileViewModel, threadKey, user, this);
                    return objA00 == r1 ? r1 : objA00;
                }
                Integer num = 0Rv.A0C;
                Ior ior = new Ior();
                ior.A00 = num;
                ior.A01 = false;
                ior.A02 = false;
                ior.A03 = false;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ior;
            case TonePalette.NEUTRAL /* 1 */:
                1HI r2 = 1HI.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    04M.A01(objA01);
                    HomebaseNuxLauncher homebaseNuxLauncher = (HomebaseNuxLauncher) this.A06;
                    FbUserSession fbUserSession2 = (FbUserSession) this.A03;
                    ThreadKey threadKey2 = (ThreadKey) this.A02;
                    this.A00 = 1;
                    objA01 = HomebaseNuxLauncher.A00(fbUserSession2, homebaseNuxLauncher, threadKey2, this);
                    if (objA01 == r2) {
                        return r2;
                    }
                } else {
                    if (i2 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                }
                String str = (String) objA01;
                if (str != null) {
                    0YG r8 = (0YG) this.A04;
                    if (r8.A1W() || r8.A0B) {
                        ANR.A1M(this.A05, str);
                    } else {
                        try {
                            ((HomebaseNonCoordinatorNuxGate) 19I.A0F(((HomebaseNuxLauncher) this.A06).A01)).A01((FbUserSession) this.A03, (ThreadKey) this.A02, str, new KlY(r8, (Function1) this.A05, (fum) this.A01, str, 1));
                        } catch (CancellationException e) {
                            throw e;
                        } catch (Exception e2) {
                            0sS.A0H("HomebaseNuxLauncher", "Failed to continue the Homebase entry flow", e2);
                        }
                    }
                    break;
                } else {
                    0sS.A0F("HomebaseNuxLauncher", "Could not resolve a canonical thread FBID; skipping the owner NUX");
                    function1 = (Function1) this.A05;
                    bool = null;
                    function1.invoke(bool);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                1HI r3 = 1HI.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        objA0H = this.A01;
                        04M.A01(objA01);
                    } else {
                        objA0H = Dhg.A0d(objA01, objA01);
                    }
                    thA00 = 04J.A00(objA0H);
                    if (thA00 != null) {
                        0sS.A0I("PBMomentsPresenter", "Unable to refresh returned gallery moment", thA00);
                    }
                    return Unit.INSTANCE;
                }
                04M.A01(objA01);
                MomentRepositoryImpl momentRepositoryImpl = (MomentRepositoryImpl) ((PhotoBucketMomentsPresenter) this.A06).A0E.getValue();
                String str2 = (String) ((02y) this.A05).second;
                this.A00 = 1;
                objA0H = momentRepositoryImpl.A0H(str2, this);
                if (objA0H == r3) {
                    return r3;
                }
                PhotoBucketMomentsPresenter photoBucketMomentsPresenter = (PhotoBucketMomentsPresenter) this.A06;
                7M1 r7 = (7M1) this.A03;
                Object obj3 = this.A05;
                Object obj4 = this.A04;
                if (!(objA0H instanceof 04K)) {
                    Long lA0w = 7Br.A0w(r7.element);
                    C0600Klr c0600Klr = new C0600Klr(15, obj4, photoBucketMomentsPresenter, objA0H, obj3);
                    this.A01 = objA0H;
                    this.A02 = null;
                    this.A00 = 2;
                    if (PhotoBucketMomentsPresenter.A01((Ioc) null, photoBucketMomentsPresenter, lA0w, this, c0600Klr) == r3) {
                        return r3;
                    }
                }
                thA00 = 04J.A00(objA0H);
                if (thA00 != null) {
                    0sS.A0I("PBMomentsPresenter", "Unable to refresh returned gallery moment", thA00);
                }
                return Unit.INSTANCE;
            case 3:
                Qt3 qt3 = (55j) this.A02;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                if (!(qt3 instanceof Qt3)) {
                    if (qt3 instanceof 5h8) {
                        ((1xf) this.A01).element = true;
                        r0 = ((JkO) this.A06).A00;
                    } else if (!(qt3 instanceof 5wn)) {
                        throw 18k.A1A();
                    }
                    return Unit.INSTANCE;
                }
                ((1xf) this.A01).element = true;
                2D6 r9 = (2D6) qt3.A00;
                r0 = ((JkO) this.A06).A00;
                if (r9 != null) {
                    2Cw r10 = (2Cw) 19I.A0F(r0);
                    FbUserSession fbUserSession3 = (FbUserSession) this.A04;
                    csz.A0q(fbUserSession3, 0);
                    r10.A00.set(false);
                    2Cw.A03(fbUserSession3, r9, r10);
                    function1 = (Function1) this.A03;
                    bool = true;
                }
                function1.invoke(bool);
                return Unit.INSTANCE;
                2Cw r11 = (2Cw) 19I.A0F(r0);
                FbUserSession fbUserSession4 = (FbUserSession) this.A04;
                2D6 r12 = (2D6) this.A05;
                csz.A0q(fbUserSession4, 0);
                csz.A0q(r12, 1);
                r11.A00.set(false);
                2Cw.A03(fbUserSession4, r12, r11);
                function1 = (Function1) this.A03;
                bool = false;
                function1.invoke(bool);
                return Unit.INSTANCE;
            default:
                objA00 = 1HI.A02;
                int i4 = this.A00;
                boolean z = true;
                try {
                    try {
                        if (i4 == 0) {
                            r6 = Dhh.A0v(objA01);
                            r6.element = QJa.A00;
                            try {
                                InlineMomentsDataProviderImpl inlineMomentsDataProviderImpl = (InterfaceC0624Kmp) this.A03;
                                String strA0k = HqA.A0k((ThreadKey) this.A05);
                                this.A01 = r6;
                                this.A02 = r6;
                                this.A00 = 1;
                                objA01 = 1F0.A00(this, new InlineMomentsDataProviderImpl$getInlineMomentPreviews$2(inlineMomentsDataProviderImpl, strA0k, null, 20));
                                if (objA01 != objA00) {
                                    r5 = r6;
                                }
                            } catch (CancellationException e3) {
                                throw e3;
                            } catch (Exception e4) {
                                e = e4;
                                r5 = r6;
                                0sS.A0I("ThreadSettingsLiveData", "Failed to fetch inline moment previews", e);
                                htJ = (HtJ) this.A06;
                                obj2 = this.A04;
                                synchronized (htJ) {
                                    if (htJ.A0s == obj2) {
                                        htJ.A0p = (List) r5.element;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        HtJ.A00(htJ.A04, htJ, 0Rv.A0Y, (Integer) null);
                                    }
                                    return Unit.INSTANCE;
                                }
                            } catch (Throwable th) {
                                th = th;
                                HtJ htJ2 = (HtJ) this.A06;
                                Object obj5 = this.A04;
                                synchronized (htJ2) {
                                    if (htJ2.A0s != obj5) {
                                        z = false;
                                    } else {
                                        htJ2.A0p = (List) r6.element;
                                        htJ2.A0w = false;
                                    }
                                }
                                if (!z) {
                                    throw th;
                                }
                                HtJ.A00(htJ2.A04, htJ2, 0Rv.A0Y, (Integer) null);
                                throw th;
                            }
                        }
                        if (i4 != 1) {
                            throw 18k.A0i();
                        }
                        r6 = (1G5) this.A02;
                        r5 = (1G5) this.A01;
                        try {
                            04M.A01(objA01);
                        } catch (CancellationException e5) {
                            throw e5;
                        } catch (Exception e6) {
                            e = e6;
                            0sS.A0I("ThreadSettingsLiveData", "Failed to fetch inline moment previews", e);
                            htJ = (HtJ) this.A06;
                            obj2 = this.A04;
                            synchronized (htJ) {
                                if (htJ.A0s == obj2) {
                                    htJ.A0p = (List) r5.element;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    HtJ.A00(htJ.A04, htJ, 0Rv.A0Y, (Integer) null);
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        r6.element = objA01;
                        htJ = (HtJ) this.A06;
                        Object obj6 = this.A04;
                        synchronized (htJ) {
                            if (htJ.A0s == obj6) {
                                htJ.A0p = (List) r5.element;
                                htJ.A0w = false;
                            } else {
                                z = false;
                            }
                            if (z) {
                                HtJ.A00(htJ.A04, htJ, 0Rv.A0Y, (Integer) null);
                            }
                            return Unit.INSTANCE;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0426Kez(FbUserSession fbUserSession, 2D6 r3, JkO jkO, 5Bx r5, Function1 function1, 1xf r7) {
        super(2, r5);
        this.$t = 3;
        this.A01 = r7;
        this.A06 = jkO;
        this.A04 = fbUserSession;
        this.A05 = r3;
        this.A03 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0426Kez(Object obj, Object obj2, Object obj3, Object obj4, 5Bx r6, int i) {
        super(2, r6);
        this.$t = i;
        this.A03 = obj2;
        this.A05 = obj;
        this.A06 = obj3;
        this.A04 = obj4;
    }
}
