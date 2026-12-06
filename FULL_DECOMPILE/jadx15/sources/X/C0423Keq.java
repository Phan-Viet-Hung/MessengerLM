package X;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.homebase.calendars.HomebaseCalendarConnectionSetupKt;
import com.facebook.messaging.homebase.calendars.HomebaseCalendarPickerFragment;
import com.facebook.messaging.homebase.repository.HomebaseRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.initparams.model.ComposerFocusOnLoad;
import com.facebook.xapp.messaging.threadview.initparams.model.ComposerInitialTextMetadata;
import com.facebook.xapp.messaging.threadview.initparams.model.ComposerShouldFocusOnLoadMetadata;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Keq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0423Keq extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public final String A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0423Keq(Object obj, String str, String str2, 5Bx r5, int i) {
        super(2, r5);
        this.$t = i;
        this.A01 = obj;
        this.A03 = str;
        this.A02 = str2;
    }

    public final 5Bx create(Object obj, 5Bx r10) {
        Object obj2;
        String str;
        String str2;
        int i;
        switch (this.$t) {
            case 0:
                C0423Keq c0423Keq = new C0423Keq(this.A02, this.A03, r10);
                c0423Keq.A01 = obj;
                return c0423Keq;
            case TonePalette.NEUTRAL /* 1 */:
                obj2 = this.A01;
                str = this.A03;
                str2 = this.A02;
                i = 1;
                break;
            default:
                obj2 = this.A01;
                str = this.A03;
                str2 = this.A02;
                i = 2;
                break;
        }
        return new C0423Keq(obj2, str, str2, r10, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final Object invokeSuspend(Object obj) throws 0S4 {
        Intent intentAd5;
        Object objA1C;
        Object objFZE = obj;
        switch (this.$t) {
            case 0:
                InterfaceC0793Kpi interfaceC0793Kpi = (InterfaceC0793Kpi) this.A01;
                1HI r4 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(objFZE);
                } else {
                    04M.A01(objFZE);
                    String str = this.A02;
                    String str2 = this.A03;
                    this.A01 = null;
                    this.A00 = 1;
                    if (interfaceC0793Kpi.FVw(str, str2, this) == r4) {
                        return r4;
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                1HI r5 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(objFZE);
                } else {
                    04M.A01(objFZE);
                    WIn wIn = (WIn) this.A01;
                    String str3 = this.A03;
                    this.A00 = 1;
                    HomebaseRepository homebaseRepository = wIn.A07;
                    if (homebaseRepository == null) {
                        csz.A0x("homebaseRepository");
                        throw 0S4.createAndThrow();
                    }
                    objFZE = homebaseRepository.FZE(str3, this);
                    if (objFZE == r5) {
                        return r5;
                    }
                }
                ThreadKey threadKey = (ThreadKey) objFZE;
                if (threadKey == null) {
                    0sS.A0F(000.A00(416), "Could not resolve the Homebase dashboard thread");
                    WIn.A0A((WIn) this.A01, Wa4.A00);
                    return Unit.INSTANCE;
                }
                Fragment fragment = (Fragment) this.A01;
                if (fragment.isAdded()) {
                    K45 k45 = (K45) Fv6.A13(fragment, 115305);
                    String str4 = this.A02;
                    if (str4 == null || str4.length() == 0) {
                        FbUserSession fbUserSession = ((WIn) this.A01).A00;
                        if (fbUserSession == null) {
                            csz.A0x("fbUserSession");
                            throw 0S4.createAndThrow();
                        }
                        k45.A05(fbUserSession, threadKey, "homebase_dashboard_selector");
                    } else {
                        if (threadKey.A1G() || ((1jD) 195.A02(98964)).A01(threadKey)) {
                            InterfaceC0713KoQ interfaceC0713KoQ = (InterfaceC0713KoQ) 190.A03(98485);
                            Context contextRequireContext = ((Fragment) this.A01).requireContext();
                            FbUserSession fbUserSession2 = ((WIn) this.A01).A00;
                            if (fbUserSession2 == null) {
                                csz.A0x("fbUserSession");
                                throw 0S4.createAndThrow();
                            }
                            2hp r3 = HeterogeneousMap.A00();
                            2P6 r2 = ComposerInitialTextMetadata.A01;
                            ComposerInitialTextMetadata composerInitialTextMetadata = new ComposerInitialTextMetadata();
                            composerInitialTextMetadata.A00 = str4;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            r3.A03(r2, composerInitialTextMetadata);
                            intentAd5 = interfaceC0713KoQ.Ad5(contextRequireContext, fbUserSession2, threadKey, 2hp.A00(r3, ComposerShouldFocusOnLoadMetadata.A01, new ComposerShouldFocusOnLoadMetadata(ComposerFocusOnLoad.A02)));
                            intentAd5.putExtra("trigger", "homebase_dashboard_selector");
                        } else {
                            if (((WIn) this.A01).A00 == null) {
                                csz.A0x("fbUserSession");
                                throw 0S4.createAndThrow();
                            }
                            intentAd5 = K45.A00(threadKey, (MessageDeepLinkInfo) null, (7HF) null, k45, "homebase_dashboard_selector", false);
                            intentAd5.putExtra("show_composer", true);
                            intentAd5.putExtra("focus_compose", true);
                            intentAd5.putExtra(4HV.A00(18), str4);
                        }
                        7Bt.A0g(((WIn) this.A01).A0Q).A0A(((Fragment) this.A01).requireContext(), intentAd5);
                    }
                }
                break;
            default:
                1HI r1 = 1HI.A02;
                try {
                    try {
                        if (this.A00 != 0) {
                            objA1C = Dhg.A0d(objFZE, objFZE);
                        } else {
                            04M.A01(objFZE);
                            HomebaseCalendarPickerFragment homebaseCalendarPickerFragment = (HomebaseCalendarPickerFragment) this.A01;
                            Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                            HomebaseRepository homebaseRepository2 = homebaseCalendarPickerFragment.A02;
                            if (homebaseRepository2 == null) {
                                csz.A0x("repository");
                                throw 0S4.createAndThrow();
                            }
                            String str5 = this.A03;
                            String str6 = this.A02;
                            boolean z = homebaseCalendarPickerFragment.A09.A03;
                            boolean zA1T = 001.A1T(homebaseCalendarPickerFragment.A04);
                            C0575Kks c0575Kks = new C0575Kks(str6, homebaseCalendarPickerFragment, 6);
                            this.A00 = 1;
                            objA1C = HomebaseCalendarConnectionSetupKt.A00(homebaseRepository2, str5, str6, this, c0575Kks, z, zA1T);
                            if (objA1C == r1) {
                                return r1;
                            }
                        }
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Exception e2) {
                        objA1C = 4HW.A1C(e2);
                    }
                    HomebaseCalendarPickerFragment homebaseCalendarPickerFragment2 = (HomebaseCalendarPickerFragment) this.A01;
                    Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                    homebaseCalendarPickerFragment2.A07 = null;
                    homebaseCalendarPickerFragment2.A1I(true);
                    if (!(!(objA1C instanceof 04K))) {
                        Throwable thA00 = 04J.A00(objA1C);
                        dzW dzw = thA00 instanceof dzW ? (dzW) thA00 : null;
                        if (dzw != null) {
                            HomebaseCalendarPickerFragment homebaseCalendarPickerFragment3 = (HomebaseCalendarPickerFragment) this.A01;
                            CPG cpg = dzw.connection;
                            String str7 = cpg.A03;
                            homebaseCalendarPickerFragment3.A04 = str7;
                            homebaseCalendarPickerFragment3.A09.A01 = str7;
                            String str8 = cpg.A04;
                            if (str8 == null) {
                                str8 = str7;
                            }
                            csz.A0q(str7, 0);
                            csz.A0q(str8, 1);
                            IoZ ioZ = new IoZ();
                            ioZ.A00 = str7;
                            ioZ.A01 = str8;
                            ioZ.A02 = false;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            List listSingletonList = Collections.singletonList(ioZ);
                            C2537LeL c2537LeL = new C2537LeL();
                            c2537LeL.A00 = listSingletonList;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            homebaseCalendarPickerFragment3.A01 = c2537LeL;
                        }
                        0sS.A0I(AbstractC1599L6s.A00(80), "Google Calendar connection failed", 04J.A00(objA1C));
                        Context context = ((Fragment) this.A01).getContext();
                        if (context != null) {
                            ANR.A17(context, ((HomebaseCalendarPickerFragment) this.A01).A04 != null ? 2132025994 : 2132025990, 0);
                        }
                        HomebaseCalendarPickerFragment.A05((HomebaseCalendarPickerFragment) this.A01);
                    } else {
                        HomebaseCalendarPickerFragment homebaseCalendarPickerFragment4 = (HomebaseCalendarPickerFragment) this.A01;
                        homebaseCalendarPickerFragment4.A1P();
                        Function0 function0 = homebaseCalendarPickerFragment4.A06;
                        homebaseCalendarPickerFragment4.A06 = null;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                } catch (Throwable th) {
                    HomebaseCalendarPickerFragment homebaseCalendarPickerFragment5 = (HomebaseCalendarPickerFragment) this.A01;
                    Gq9 gq11 = MigBottomSheetDialogFragment.A00;
                    homebaseCalendarPickerFragment5.A07 = null;
                    homebaseCalendarPickerFragment5.A1I(true);
                    throw th;
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0423Keq(String str, String str2, 5Bx r4) {
        super(2, r4);
        this.$t = 0;
        this.A02 = str;
        this.A03 = str2;
    }
}
