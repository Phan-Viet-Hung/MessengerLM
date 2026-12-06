package X;

import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.msys.thread.aibot.nullstate.creator.AiBotThreadNullStateCreator;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceType;
import com.facebook.presence.note.ui.nux.model.NuxStatus;
import com.facebook.presence.note.ui.shared.NotesNuxStatusManager;
import com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel;
import com.meta.metaai.imagine.creation.impl.data.EmuFlashRepository;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHp extends Vuz implements fum {
    public final int $t;
    public int A00;
    public int A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHp(ImagineGenerationImageRepository imagineGenerationImageRepository, 5Bx r3, int i, int i2) {
        super(2, r3);
        this.$t = i2;
        this.A03 = imagineGenerationImageRepository;
        this.A00 = i;
    }

    public final 5Bx create(Object obj, 5Bx r11) {
        ImagineGenerationImageRepository imagineGenerationImageRepository;
        int i;
        int i2;
        Object obj2;
        Object obj3;
        int i3;
        int i4;
        switch (this.$t) {
            case 0:
                obj2 = this.A03;
                obj3 = this.A02;
                i3 = this.A00;
                i4 = 0;
                return new NHp(obj3, obj2, r11, i3, i4);
            case TonePalette.NEUTRAL /* 1 */:
                return new NHp(this.A02, this.A03, r11, 1);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj2 = this.A03;
                obj3 = this.A02;
                i3 = this.A00;
                i4 = 2;
                return new NHp(obj3, obj2, r11, i3, i4);
            case 3:
                imagineGenerationImageRepository = (ImagineGenerationImageRepository) this.A03;
                i = this.A00;
                i2 = 3;
                break;
            case 4:
                imagineGenerationImageRepository = (ImagineGenerationImageRepository) this.A03;
                i = this.A00;
                i2 = 4;
                break;
            case 5:
                obj2 = this.A03;
                obj3 = this.A02;
                i3 = this.A00;
                i4 = 5;
                return new NHp(obj3, obj2, r11, i3, i4);
            case 6:
                return new NHp(this.A02, this.A03, r11, 6);
            default:
                obj2 = this.A03;
                obj3 = this.A02;
                i3 = this.A00;
                i4 = 7;
                return new NHp(obj3, obj2, r11, i3, i4);
        }
        NHp nHp = new NHp(imagineGenerationImageRepository, r11, i, i2);
        nHp.A02 = obj;
        return nHp;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:55:0x00eb A[Catch: Exception -> 0x0429, CancellationException -> 0x0440, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0440, blocks: (B:42:0x00a9, B:47:0x00c4, B:48:0x00c7, B:49:0x00cd, B:51:0x00d4, B:53:0x00e7, B:55:0x00eb, B:68:0x01ef, B:44:0x00b0), top: B:159:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:62:0x0105  */
    /* JADX WARN: Code duplicated, block: B:65:0x0112  */
    /* JADX WARN: Code duplicated, block: B:67:0x0124  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:73:0x020a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0219  */
    /* JADX WARN: Code duplicated, block: B:77:0x0221  */
    /* JADX WARN: Code duplicated, block: B:85:0x024d  */
    /* JADX WARN: Code duplicated, block: B:91:0x025e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0266  */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v6 */
    public final Object invokeSuspend(Object obj) throws Exception {
        Object value;
        C4792Mbj c4792MbjA01;
        Object value2;
        C4792Mbj c4792MbjA02;
        Object next;
        ?? r10;
        StatusComposerViewModel statusComposerViewModel;
        2OW r5;
        FbUserSession fbUserSession;
        0ry r1;
        boolean z;
        FbUserSession fbUserSession2;
        Yoq yoq;
        C2519LdU c2519LdU;
        boolean z2;
        boolean zA0O;
        NotesNuxStatusManager notesNuxStatusManager;
        EnumC4131MDa enumC4131MDa;
        FbUserSessionImpl fbUserSessionImpl;
        int iIncrementAndGet;
        Object objA01 = obj;
        switch (this.$t) {
            case 0:
                if (this.A01 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                AiBotThreadNullStateCreator aiBotThreadNullStateCreator = (AiBotThreadNullStateCreator) this.A03;
                aiBotThreadNullStateCreator.A0Z = QJb.A1S((Iterable) this.A02, this.A00);
                int iMax = Math.max(0, this.A00 - 7Br.A08(this.A02));
                aiBotThreadNullStateCreator.A00 = iMax;
                LCY lcy = aiBotThreadNullStateCreator.A0P;
                if (lcy != null) {
                    lcy.A0P(true, iMax);
                }
                AiBotThreadNullStateCreator.A07(aiBotThreadNullStateCreator, false);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                1HI r13 = 1HI.A02;
                int i = this.A01;
                try {
                    try {
                        try {
                            if (i == 0) {
                                04M.A01(objA01);
                                NotesNuxStatusManager notesNuxStatusManager2 = (NotesNuxStatusManager) this.A02;
                                List listSingletonList = Collections.singletonList(EnumC4131MDa.STATUS_COMPOSER_FIRST_OPEN);
                                this.A01 = 1;
                                objA01 = notesNuxStatusManager2.A01(listSingletonList, this);
                                if (objA01 == r13) {
                                    return r13;
                                }
                            } else if (i != 1) {
                                04M.A01(objA01);
                            } else {
                                04M.A01(objA01);
                            }
                            Iterator it = ((Iterable) objA01).iterator();
                            do {
                                next = null;
                                if (it.hasNext()) {
                                    next = it.next();
                                }
                                NuxStatus nuxStatus = (NuxStatus) next;
                                r10 = nuxStatus != null ? nuxStatus.A01 : 1;
                                statusComposerViewModel = (StatusComposerViewModel) this.A03;
                                Boolean boolValueOf = Boolean.valueOf((boolean) r10);
                                statusComposerViewModel.A0A = boolValueOf;
                                if (r10 != 0) {
                                    fbUserSessionImpl = statusComposerViewModel.A00;
                                    if (fbUserSessionImpl == null) {
                                        18k.A1I();
                                        throw 0S4.createAndThrow();
                                    }
                                    StatusComposerViewModel.A11 = fbUserSessionImpl.A00;
                                }
                                Dhg.A1J(statusComposerViewModel.A0q, boolValueOf);
                                if (r10 == 0) {
                                    r5 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                                    fbUserSession = statusComposerViewModel.A00;
                                    if (fbUserSession == null) {
                                        csz.A0x("fbUserSession");
                                        throw 0S4.createAndThrow();
                                    }
                                    r1 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
                                    csz.A0q(r1, 1);
                                    if (!r5.A0E(fbUserSession, r1) && r5.A0N(r1) && 2OW.A03(fbUserSession, r1)) {
                                        1Dr r0 = 1Dr.A09;
                                        csz.A0b(r0);
                                        z = 2OW.A00(r1, r0) == MDI.PRIVACY_PICKER;
                                    }
                                    if (z && !statusComposerViewModel.A0R) {
                                        190.A03(213722);
                                        fbUserSession2 = statusComposerViewModel.A00;
                                        if (fbUserSession2 == null) {
                                            csz.A0x("fbUserSession");
                                            throw 0S4.createAndThrow();
                                        }
                                        NotesNuxStatusManager notesNuxStatusManager3 = new NotesNuxStatusManager();
                                        notesNuxStatusManager3.A00 = fbUserSession2;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        NIB.A03(notesNuxStatusManager3, statusComposerViewModel, ViewModelKt.getViewModelScope(statusComposerViewModel), 75);
                                    }
                                } else {
                                    yoq = statusComposerViewModel.A0u;
                                    c2519LdU = (C2519LdU) yoq.getValue();
                                    z2 = c2519LdU.A0M;
                                    zA0O = StatusComposerViewModel.A0O(statusComposerViewModel, z2);
                                    if (zA0O != c2519LdU.A0e) {
                                        boolean z3 = c2519LdU.A0T;
                                        boolean z4 = c2519LdU.A0P;
                                        String str = c2519LdU.A06;
                                        boolean z5 = c2519LdU.A0S;
                                        boolean z6 = c2519LdU.A0Q;
                                        boolean z7 = c2519LdU.A0U;
                                        boolean z8 = c2519LdU.A0I;
                                        boolean z9 = c2519LdU.A0N;
                                        boolean z10 = c2519LdU.A0V;
                                        boolean z11 = c2519LdU.A0R;
                                        boolean z12 = c2519LdU.A0L;
                                        boolean z13 = c2519LdU.A0K;
                                        boolean z14 = c2519LdU.A0E;
                                        boolean z15 = c2519LdU.A0D;
                                        boolean z16 = c2519LdU.A0H;
                                        boolean z17 = c2519LdU.A0F;
                                        boolean z18 = c2519LdU.A0G;
                                        boolean z19 = c2519LdU.A0B;
                                        boolean z20 = c2519LdU.A0O;
                                        boolean z21 = c2519LdU.A0C;
                                        Integer num = c2519LdU.A05;
                                        boolean z22 = c2519LdU.A0W;
                                        List list = c2519LdU.A09;
                                        List list2 = c2519LdU.A08;
                                        int i2 = c2519LdU.A00;
                                        int i3 = c2519LdU.A01;
                                        int i4 = c2519LdU.A02;
                                        boolean z23 = c2519LdU.A0J;
                                        boolean z24 = c2519LdU.A0b;
                                        boolean z25 = c2519LdU.A0a;
                                        boolean z26 = c2519LdU.A0c;
                                        boolean z27 = c2519LdU.A0f;
                                        boolean z28 = c2519LdU.A0g;
                                        boolean z29 = c2519LdU.A0h;
                                        boolean z30 = c2519LdU.A0d;
                                        boolean z31 = c2519LdU.A0Y;
                                        boolean z32 = c2519LdU.A0X;
                                        AudienceType audienceType = c2519LdU.A03;
                                        C2379Lb2 c2379Lb2 = c2519LdU.A04;
                                        String str2 = c2519LdU.A07;
                                        boolean z33 = c2519LdU.A0Z;
                                        List list3 = c2519LdU.A0A;
                                        csz.A0q(str, 2);
                                        AbstractC1603L6w.A1Q(num, list, list2, audienceType, list3);
                                        Dhh.A1I(yoq, new C2519LdU(audienceType, c2379Lb2, num, str, str2, list, list2, list3, i2, i3, i4, z3, z4, z2, zA0O, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14, z15, z16, z17, z18, z19, z20, z21, z22, z23, z24, z25, z26, z27, z28, z29, z30, z31, z32, z33));
                                    }
                                    notesNuxStatusManager = (NotesNuxStatusManager) this.A02;
                                    enumC4131MDa = EnumC4131MDa.STATUS_COMPOSER_FIRST_OPEN;
                                    this.A00 = r10;
                                    this.A01 = 2;
                                    if (notesNuxStatusManager.A00(enumC4131MDa, this) == r13) {
                                        return r13;
                                    }
                                }
                                break;
                            } while (!csz.areEqual(((NuxStatus) next).A00, EnumC4131MDa.STATUS_COMPOSER_FIRST_OPEN.value));
                            NuxStatus nuxStatus2 = (NuxStatus) next;
                            if (nuxStatus2 != null) {
                            }
                            statusComposerViewModel = (StatusComposerViewModel) this.A03;
                            Boolean boolValueOf2 = Boolean.valueOf((boolean) r10);
                            statusComposerViewModel.A0A = boolValueOf2;
                            if (r10 != 0) {
                                fbUserSessionImpl = statusComposerViewModel.A00;
                                if (fbUserSessionImpl == null) {
                                    18k.A1I();
                                    throw 0S4.createAndThrow();
                                }
                                StatusComposerViewModel.A11 = fbUserSessionImpl.A00;
                            }
                            Dhg.A1J(statusComposerViewModel.A0q, boolValueOf2);
                            if (r10 == 0) {
                                r5 = (2OW) 19I.A0F(statusComposerViewModel.A0m);
                                fbUserSession = statusComposerViewModel.A00;
                                if (fbUserSession == null) {
                                    csz.A0x("fbUserSession");
                                    throw 0S4.createAndThrow();
                                }
                                r1 = (0ry) 19I.A0F(statusComposerViewModel.A0g);
                                csz.A0q(r1, 1);
                                if (!r5.A0E(fbUserSession, r1)) {
                                }
                                if (z) {
                                    190.A03(213722);
                                    fbUserSession2 = statusComposerViewModel.A00;
                                    if (fbUserSession2 == null) {
                                        csz.A0x("fbUserSession");
                                        throw 0S4.createAndThrow();
                                    }
                                    NotesNuxStatusManager notesNuxStatusManager4 = new NotesNuxStatusManager();
                                    notesNuxStatusManager4.A00 = fbUserSession2;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    NIB.A03(notesNuxStatusManager4, statusComposerViewModel, ViewModelKt.getViewModelScope(statusComposerViewModel), 75);
                                }
                            } else {
                                yoq = statusComposerViewModel.A0u;
                                c2519LdU = (C2519LdU) yoq.getValue();
                                z2 = c2519LdU.A0M;
                                zA0O = StatusComposerViewModel.A0O(statusComposerViewModel, z2);
                                if (zA0O != c2519LdU.A0e) {
                                    boolean z34 = c2519LdU.A0T;
                                    boolean z35 = c2519LdU.A0P;
                                    String str3 = c2519LdU.A06;
                                    boolean z36 = c2519LdU.A0S;
                                    boolean z37 = c2519LdU.A0Q;
                                    boolean z38 = c2519LdU.A0U;
                                    boolean z39 = c2519LdU.A0I;
                                    boolean z40 = c2519LdU.A0N;
                                    boolean z110 = c2519LdU.A0V;
                                    boolean z111 = c2519LdU.A0R;
                                    boolean z112 = c2519LdU.A0L;
                                    boolean z113 = c2519LdU.A0K;
                                    boolean z114 = c2519LdU.A0E;
                                    boolean z115 = c2519LdU.A0D;
                                    boolean z116 = c2519LdU.A0H;
                                    boolean z117 = c2519LdU.A0F;
                                    boolean z118 = c2519LdU.A0G;
                                    boolean z119 = c2519LdU.A0B;
                                    boolean z210 = c2519LdU.A0O;
                                    boolean z211 = c2519LdU.A0C;
                                    Integer num2 = c2519LdU.A05;
                                    boolean z212 = c2519LdU.A0W;
                                    List list4 = c2519LdU.A09;
                                    List list5 = c2519LdU.A08;
                                    int i5 = c2519LdU.A00;
                                    int i6 = c2519LdU.A01;
                                    int i7 = c2519LdU.A02;
                                    boolean z213 = c2519LdU.A0J;
                                    boolean z214 = c2519LdU.A0b;
                                    boolean z215 = c2519LdU.A0a;
                                    boolean z216 = c2519LdU.A0c;
                                    boolean z217 = c2519LdU.A0f;
                                    boolean z218 = c2519LdU.A0g;
                                    boolean z219 = c2519LdU.A0h;
                                    boolean z310 = c2519LdU.A0d;
                                    boolean z311 = c2519LdU.A0Y;
                                    boolean z312 = c2519LdU.A0X;
                                    AudienceType audienceType2 = c2519LdU.A03;
                                    C2379Lb2 c2379Lb3 = c2519LdU.A04;
                                    String str4 = c2519LdU.A07;
                                    boolean z313 = c2519LdU.A0Z;
                                    List list6 = c2519LdU.A0A;
                                    csz.A0q(str3, 2);
                                    AbstractC1603L6w.A1Q(num2, list4, list5, audienceType2, list6);
                                    Dhh.A1I(yoq, new C2519LdU(audienceType2, c2379Lb3, num2, str3, str4, list4, list5, list6, i5, i6, i7, z34, z35, z2, zA0O, z36, z37, z38, z39, z40, z110, z111, z112, z113, z114, z115, z116, z117, z118, z119, z210, z211, z212, z213, z214, z215, z216, z217, z218, z219, z310, z311, z312, z313));
                                }
                                notesNuxStatusManager = (NotesNuxStatusManager) this.A02;
                                enumC4131MDa = EnumC4131MDa.STATUS_COMPOSER_FIRST_OPEN;
                                this.A00 = r10;
                                this.A01 = 2;
                                if (notesNuxStatusManager.A00(enumC4131MDa, this) == r13) {
                                    return r13;
                                }
                            }
                        } catch (CancellationException e) {
                            throw e;
                        }
                    } catch (Exception e2) {
                        0sS.A0I("StatusComposerViewModel", "first-open privacy nux fetch failed", e2);
                        Dhg.A1J(((StatusComposerViewModel) this.A03).A0q, true);
                        return Unit.INSTANCE;
                    }
                } catch (Exception e3) {
                    0sS.A0I("StatusComposerViewModel", "first-open privacy nux record failed", e3);
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (this.A01 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                ImagineGenerationImageRepository imagineGenerationImageRepository = (ImagineGenerationImageRepository) this.A03;
                ImagineNetworkService imagineNetworkService = imagineGenerationImageRepository.A08;
                C4828McK c4828McK = (C4828McK) this.A02;
                return imagineNetworkService.A05(c4828McK.A01, imagineGenerationImageRepository.A07, c4828McK.A04, 18l.A0f(), ((C4828McK) this.A02).A03, this.A00, false);
            case 3:
                02y r8 = (02y) this.A02;
                if (this.A01 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                Yoq yoq2 = ((ImagineGenerationImageRepository) this.A03).A0A;
                int i8 = this.A00;
                do {
                    value2 = yoq2.getValue();
                    C4792Mbj c4792Mbj = (C4792Mbj) value2;
                    if (c4792Mbj == null) {
                        c4792MbjA02 = null;
                    } else {
                        C4828McK c4828McK2 = (C4828McK) r8.first;
                        c4792MbjA02 = ImagineGenerationImageRepository.A01(c4792Mbj, c4828McK2.A02, c4828McK2.A04, (List) r8.second, i8);
                    }
                } while (!yoq2.AYl(value2, c4792MbjA02));
                break;
            case 4:
                02y r9 = (02y) this.A02;
                if (this.A01 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                Yoq yoq3 = ((ImagineGenerationImageRepository) this.A03).A0A;
                int i9 = this.A00;
                do {
                    value = yoq3.getValue();
                    C4792Mbj c4792Mbj2 = (C4792Mbj) value;
                    if (c4792Mbj2 == null) {
                        c4792MbjA01 = null;
                    } else {
                        C4828McK c4828McK3 = (C4828McK) r9.first;
                        c4792MbjA01 = ImagineGenerationImageRepository.A01(c4792Mbj2, c4828McK3.A02, c4828McK3.A04, (List) r9.second, i9);
                    }
                } while (!yoq3.AYl(value, c4792MbjA01));
                break;
            case 5:
                if (this.A01 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
                ImagineGenerationImageRepository imagineGenerationImageRepository2 = (ImagineGenerationImageRepository) this.A03;
                ImagineNetworkService imagineNetworkService2 = imagineGenerationImageRepository2.A08;
                C4828McK c4828McK4 = (C4828McK) this.A02;
                String str5 = c4828McK4.A04;
                ImageAspectRatio imageAspectRatio = imagineGenerationImageRepository2.A07;
                boolean z41 = imagineGenerationImageRepository2.A0J;
                MGL mgl = c4828McK4.A01;
                int i10 = this.A00;
                String strA0f = 18l.A0f();
                String str6 = ((C4828McK) this.A02).A03;
                adW adw = imagineGenerationImageRepository2.A02;
                String str7 = null;
                QZ5 qz5 = new QZ5((1bk) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, str5, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (List) null, (List) null, (DefaultConstructorMarker) null, 524286, 88);
                AbstractC5342Mmm.A0C(qz5, imageAspectRatio);
                qz5.A0F("intent", mgl.value);
                qz5.A0E("num_images", Integer.valueOf(i10));
                AbstractC1603L6w.A1G(qz5, z41 ? 1 : 0);
                1bk r11 = AbstractC1601L6u.A0M();
                if (adw != null) {
                    int iOrdinal = adw.ordinal();
                    str7 = iOrdinal != 4 ? iOrdinal != 5 ? null : "RECEIVER_STICKER_MIMICRY" : "SENDER_STICKER_MIMICRY";
                }
                r11.A0F("sub_entrypoint", str7);
                String strA0m = AbstractC1603L6w.A0m(r11, imagineNetworkService2);
                C5687Mtv c5687MtvA00 = MTK.A00();
                GraphQlQueryParamSet graphQlQueryParamSet = c5687MtvA00.A01;
                graphQlQueryParamSet.A01(qz5, "params");
                AbstractC5295Mlp.A04(graphQlQueryParamSet, imagineNetworkService2, strA0m);
                graphQlQueryParamSet.A06("gen_ai_prompt_submission_event_id", strA0f);
                graphQlQueryParamSet.A01(r11, "entrypoint_params");
                1dx r2 = C5687Mtv.A00(c5687MtvA00);
                r2.setNetworkTimeoutSeconds(imagineNetworkService2.A00);
                return new C6354NCd(imageAspectRatio, str5, str6, strA0f, MU1.A00(imagineNetworkService2.A04.A00(str5), r2), 0);
            case 6:
                1HI r14 = 1HI.A02;
                int i11 = this.A01;
                if (i11 == 0) {
                    04M.A01(objA01);
                    C4717MaU c4717MaU = (C4717MaU) this.A03;
                    iIncrementAndGet = c4717MaU.A02.A01.incrementAndGet();
                    EmuFlashRepository emuFlashRepository = c4717MaU.A01;
                    MOH moh = (MOH) this.A02;
                    this.A00 = iIncrementAndGet;
                    this.A01 = 1;
                    objA01 = emuFlashRepository.A00(moh, this);
                    if (objA01 == r14) {
                        return r14;
                    }
                } else {
                    if (i11 != 1) {
                        throw 18k.A0i();
                    }
                    iIncrementAndGet = this.A00;
                    04M.A01(objA01);
                }
                MOG mog = (MOG) objA01;
                C4717MaU c4717MaU2 = (C4717MaU) this.A03;
                AtomicInteger atomicInteger = c4717MaU2.A02.A00;
                if (iIncrementAndGet > atomicInteger.get()) {
                    atomicInteger.set(iIncrementAndGet);
                    if (mog != null && mog.A01 != null) {
                        while (!AbstractC1601L6u.A1b(mog, c4717MaU2.A03)) {
                        }
                    }
                }
                break;
            default:
                1HI r15 = 1HI.A02;
                int i12 = this.A01;
                if (i12 == 0) {
                    04M.A01(objA01);
                    this.A01 = 1;
                    if (1yl.A01(this, 500L) == r15) {
                        return r15;
                    }
                } else {
                    if (i12 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                }
                Fragment fragment = (Fragment) this.A03;
                if (fragment.isResumed() && fragment.isVisible() && !fragment.mRemoving) {
                    int navigationBarColor = ((Window) this.A02).getNavigationBarColor();
                    int i13 = this.A00;
                    if (navigationBarColor != i13) {
                        ((Window) this.A02).setNavigationBarColor(i13);
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHp(Object obj, Object obj2, 5Bx r4, int i, int i2) {
        super(2, r4);
        this.$t = i2;
        this.A03 = obj2;
        this.A02 = obj;
        this.A00 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHp(Object obj, Object obj2, 5Bx r4, int i) {
        super(2, r4);
        this.$t = i;
        this.A02 = obj;
        this.A03 = obj2;
    }
}
