package X;

import android.app.Application;
import android.view.View;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.closefriendsfeed.fragment.CloseFriendsFeedTaggedPeopleBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.Collections;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: renamed from: X.NHx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6450NHx extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;
    public final String A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6450NHx(AiBotImmersiveRepository aiBotImmersiveRepository, String str, 5Bx r4, boolean z) {
        super(2, r4);
        this.$t = 0;
        this.A03 = aiBotImmersiveRepository;
        this.A04 = str;
        this.A05 = z;
    }

    public final 5Bx create(Object obj, 5Bx r13) {
        Object obj2;
        Object obj3;
        Object obj4;
        String str;
        boolean z;
        int i;
        switch (this.$t) {
            case 0:
                C6450NHx c6450NHx = new C6450NHx((AiBotImmersiveRepository) this.A03, this.A04, r13, this.A05);
                c6450NHx.A01 = obj;
                return c6450NHx;
            case TonePalette.NEUTRAL /* 1 */:
                obj2 = this.A03;
                obj3 = this.A02;
                str = this.A04;
                obj4 = this.A01;
                z = this.A05;
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj2 = this.A03;
                str = this.A04;
                z = this.A05;
                obj4 = this.A01;
                obj3 = this.A02;
                i = 2;
                break;
            case 3:
                obj2 = this.A03;
                obj3 = this.A02;
                obj4 = this.A01;
                str = this.A04;
                z = this.A05;
                i = 3;
                break;
            default:
                return new C6450NHx((ImagineEditRepository) this.A03, this.A04, r13, (5Jf) this.A01, this.A05);
        }
        return new C6450NHx(obj3, obj2, obj4, str, r13, i, z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0229 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x022a  */
    public final Object invokeSuspend(Object obj) throws Exception {
        1HI r0;
        Object objA02;
        5Jf r1;
        ImagineEditRepository imagineEditRepository;
        ImagineError unknown;
        ImagineGeneratedMedia imagineGeneratedMedia;
        8Jm r7;
        Object objA03 = obj;
        switch (this.$t) {
            case 0:
                Sen sen = (Sen) this.A01;
                r0 = 1HI.A02;
                int i = this.A00;
                if (i != 0) {
                    if (i == 1) {
                        04M.A01(objA03);
                    } else {
                        04M.A01(objA03);
                    }
                    return Unit.INSTANCE;
                }
                04M.A01(objA03);
                AiBotImmersiveRepository aiBotImmersiveRepository = (AiBotImmersiveRepository) this.A03;
                java.util.Map map = aiBotImmersiveRepository.A06;
                String str = this.A04;
                if (map.containsKey(str) && (r1 = (5Jf) aiBotImmersiveRepository.A06.get(str)) != null) {
                    this.A01 = sen;
                    this.A00 = 1;
                    if (r1.E80(this) == r0) {
                        return r0;
                    }
                }
                AiBotImmersiveRepository aiBotImmersiveRepository2 = (AiBotImmersiveRepository) this.A03;
                String str2 = this.A04;
                C2495Ld6 c2495Ld6A00 = aiBotImmersiveRepository2.A03.A00(str2);
                if (c2495Ld6A00 == null || !this.A05) {
                    AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = aiBotImmersiveRepository2.A04;
                    Application applicationA00 = 0ZN.A00();
                    FbUserSession fbUserSession = aiBotImmersiveRepository2.A00;
                    boolean z = this.A05;
                    csz.A0q(fbUserSession, 1);
                    csz.A0q(str2, 2);
                    2Cy r2 = 2Cx.A00(new NH0(applicationA00, fbUserSession, aiBotImmersivePreviewFetchService, str2, null, 1, z));
                    C6358NCh c6358NCh = new C6358NCh(sen, aiBotImmersiveRepository2, 1);
                    this.A01 = null;
                    this.A02 = null;
                    this.A00 = 3;
                    objA02 = r2.collect(c6358NCh, this);
                } else {
                    ((Mm9) 18k.A0n(aiBotImmersiveRepository2.A02)).A07("single_bot_immersive_query_local_cache_hit");
                    C2502LdD c2502LdD = new C2502LdD(C5757Mv3.A00, null, Collections.singletonList(c2495Ld6A00));
                    this.A01 = null;
                    this.A02 = null;
                    this.A00 = 2;
                    objA02 = sen.emit(c2502LdD, this);
                }
                if (objA02 == r0) {
                    return r0;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                1HI r3 = 1HI.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    04M.A01(objA03);
                    G2r g2r = (G2r) this.A03;
                    GtX gtX = (GtX) 18k.A0n(g2r.A01);
                    Fv3.A1D(g2r.A00);
                    String str3 = this.A04;
                    boolean z2 = this.A05;
                    this.A00 = 1;
                    objA03 = gtX.A01.A03(gtX.A00, str3, this, z2);
                    if (objA03 == r3) {
                        return r3;
                    }
                } else {
                    if (i2 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA03);
                }
                C2500LdB c2500LdB = (C2500LdB) objA03;
                Yoq yoq = ((G2r) this.A03).A04;
                do {
                } while (!yoq.AYl(yoq.getValue(), new GDQ(c2500LdB.A00, c2500LdB.A02, c2500LdB.A01, false)));
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA03);
                CloseFriendsFeedTaggedPeopleBottomSheetFragment closeFriendsFeedTaggedPeopleBottomSheetFragment = (CloseFriendsFeedTaggedPeopleBottomSheetFragment) this.A03;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                Set set = closeFriendsFeedTaggedPeopleBottomSheetFragment.A0B;
                String str4 = this.A04;
                set.remove(str4);
                if (this.A05) {
                    Object obj2 = this.A01;
                    View view = ((Fragment) closeFriendsFeedTaggedPeopleBottomSheetFragment).mView;
                    if (view != null) {
                        ((7lk) 19I.A0F(closeFriendsFeedTaggedPeopleBottomSheetFragment.A08)).A04(view, closeFriendsFeedTaggedPeopleBottomSheetFragment.A1r(), Fv4.A0m(closeFriendsFeedTaggedPeopleBottomSheetFragment, obj2 == OcE.A04 ? 2132020980 : 2132020979));
                    }
                } else {
                    CloseFriendsFeedTaggedPeopleBottomSheetFragment.A08(closeFriendsFeedTaggedPeopleBottomSheetFragment, (OcE) this.A02, str4);
                }
                if (((Fragment) closeFriendsFeedTaggedPeopleBottomSheetFragment).mView != null) {
                    closeFriendsFeedTaggedPeopleBottomSheetFragment.A24().A12(CloseFriendsFeedTaggedPeopleBottomSheetFragment.A06(closeFriendsFeedTaggedPeopleBottomSheetFragment));
                }
                return Unit.INSTANCE;
            case 3:
                r0 = 1HI.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA03);
                    return Unit.INSTANCE;
                }
                04M.A01(objA03);
                C5335Mmf c5335Mmf = (C5335Mmf) this.A03;
                String str5 = ((C5289Mld) ((java.util.Map.Entry) this.A02).getValue()).A04;
                Integer num = (Integer) this.A01;
                String str6 = this.A04;
                boolean z3 = this.A05;
                boolean zA00 = AbstractC4945MeF.A00();
                boolean zA01 = AbstractC4945MeF.A01();
                this.A00 = 1;
                objA02 = C5335Mmf.A02(c5335Mmf, num, str5, str6, null, this, false, z3, zA00, zA01);
                if (objA02 == r0) {
                    return r0;
                }
                return Unit.INSTANCE;
            default:
                1HI r4 = 1HI.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 == 1) {
                        04M.A01(objA03);
                    } else {
                        if (i4 != 2) {
                            throw 18k.A0i();
                        }
                        imagineGeneratedMedia = (ImagineGeneratedMedia) this.A02;
                        04M.A01(objA03);
                    }
                    r7 = (afs) objA03;
                    if (r7 instanceof 8Jm) {
                        ((ImagineEditRepository) this.A03).A0C(new C5139Mhe(null, (ImagineGeneratedMedia) r7.A00, imagineGeneratedMedia, this.A04, true, false), null);
                    } else {
                        if (r7 instanceof M4F) {
                            throw 18k.A1A();
                        }
                        imagineEditRepository = (ImagineEditRepository) this.A03;
                        unknown = (ImagineError) ((M4F) r7).A00;
                        ImagineEditRepository.A02(imagineEditRepository, unknown);
                    }
                    return Unit.INSTANCE;
                }
                04M.A01(objA03);
                5Jf r5 = (5Jf) this.A01;
                if (r5 != null && r5.Dta()) {
                    5Jf r6 = (5Jf) this.A01;
                    this.A00 = 1;
                    if (r6.E80(this) == r4) {
                        return r4;
                    }
                }
                imagineEditRepository = (ImagineEditRepository) this.A03;
                Yoq yoq2 = imagineEditRepository.A08;
                if (!AbstractC1603L6w.A0e(yoq2).A01.isEmpty() && (imagineGeneratedMedia = ((C5139Mhe) QJb.A0x(AbstractC1603L6w.A0e(yoq2).A01)).A01) != null) {
                    ImagineNetworkService imagineNetworkService = imagineEditRepository.A05;
                    String str7 = this.A04;
                    boolean z4 = this.A05;
                    this.A02 = imagineGeneratedMedia;
                    this.A00 = 2;
                    objA03 = imagineNetworkService.A0E(imagineGeneratedMedia, str7, this, z4);
                    if (objA03 == r4) {
                        return r4;
                    }
                    r7 = (afs) objA03;
                    if (r7 instanceof 8Jm) {
                        ((ImagineEditRepository) this.A03).A0C(new C5139Mhe(null, (ImagineGeneratedMedia) r7.A00, imagineGeneratedMedia, this.A04, true, false), null);
                    } else {
                        if (r7 instanceof M4F) {
                            throw 18k.A1A();
                        }
                        imagineEditRepository = (ImagineEditRepository) this.A03;
                        unknown = (ImagineError) ((M4F) r7).A00;
                    }
                    return Unit.INSTANCE;
                }
                unknown = new ImagineError.Unknown("Media not found", true);
                ImagineEditRepository.A02(imagineEditRepository, unknown);
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6450NHx(Object obj, Object obj2, Object obj3, String str, 5Bx r6, int i, boolean z) {
        super(2, r6);
        this.$t = i;
        this.A03 = obj2;
        this.A02 = obj;
        this.A04 = str;
        this.A01 = obj3;
        this.A05 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6450NHx(ImagineEditRepository imagineEditRepository, String str, 5Bx r4, 5Jf r5, boolean z) {
        super(2, r4);
        this.$t = 4;
        this.A01 = r5;
        this.A03 = imagineEditRepository;
        this.A04 = str;
        this.A05 = z;
    }
}
