package X;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.montage.model.art.EffectMetaData;
import com.facebook.messaging.quicksnap.creation.audiencedial.audience.repository.MsgrQuicksnapAudienceOptionRepository;
import com.facebook.messaging.quicksnap.creation.audiencedial.sharewith.MsgrQuicksnapShareWithRowSource;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceType;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.ui.NotesSettingsCreationController;
import com.facebook.presence.note.ui.shared.NotesCreationScreenInfoManager;
import com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel;
import com.facebook.stickers.model.Sticker;
import com.meta.hatch.ui.settings.permissions.HatchPermissionViewModelsKt;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NHv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6448NHv extends Vuz implements fum {
    public final int $t;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public boolean A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6448NHv(MsgrQuicksnapShareWithRowSource msgrQuicksnapShareWithRowSource, 5Bx r3, boolean z) {
        super(2, r3);
        this.$t = 1;
        this.A05 = msgrQuicksnapShareWithRowSource;
        this.A04 = z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final 5Bx create(Object obj, 5Bx r12) throws 0S4 {
        int i;
        Object obj2;
        Object obj3;
        Object obj4;
        boolean z;
        int i2;
        switch (this.$t) {
            case 0:
                obj2 = this.A05;
                obj4 = this.A02;
                obj3 = this.A03;
                i = this.A00;
                z = this.A04;
                i2 = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                C6448NHv c6448NHv = new C6448NHv((MsgrQuicksnapShareWithRowSource) this.A05, r12, this.A04);
                c6448NHv.A02 = obj;
                return c6448NHv;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return new C6448NHv((C1791LFi) this.A05, (Long) this.A02, r12);
            case 3:
                i = this.A00;
                obj2 = this.A05;
                obj3 = this.A03;
                obj4 = this.A02;
                z = this.A04;
                i2 = 3;
                break;
            default:
                super/*X.5oG*/.create(obj, r12);
                throw 0S4.createAndThrow();
        }
        return new C6448NHv(obj2, obj4, obj3, r12, i, i2, z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
                return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
            default:
                return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:126:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:127:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:129:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:131:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:137:0x031a A[Catch: Exception -> 0x0358, TryCatch #2 {Exception -> 0x0358, blocks: (B:64:0x0197, B:135:0x0310, B:137:0x031a, B:138:0x0321, B:139:0x0322, B:141:0x032a, B:143:0x0330, B:144:0x0333, B:146:0x0347), top: B:182:0x0193 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0322 A[Catch: Exception -> 0x0358, TryCatch #2 {Exception -> 0x0358, blocks: (B:64:0x0197, B:135:0x0310, B:137:0x031a, B:138:0x0321, B:139:0x0322, B:141:0x032a, B:143:0x0330, B:144:0x0333, B:146:0x0347), top: B:182:0x0193 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x032a A[Catch: Exception -> 0x0358, TryCatch #2 {Exception -> 0x0358, blocks: (B:64:0x0197, B:135:0x0310, B:137:0x031a, B:138:0x0321, B:139:0x0322, B:141:0x032a, B:143:0x0330, B:144:0x0333, B:146:0x0347), top: B:182:0x0193 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0330 A[Catch: Exception -> 0x0358, TryCatch #2 {Exception -> 0x0358, blocks: (B:64:0x0197, B:135:0x0310, B:137:0x031a, B:138:0x0321, B:139:0x0322, B:141:0x032a, B:143:0x0330, B:144:0x0333, B:146:0x0347), top: B:182:0x0193 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0333 A[Catch: Exception -> 0x0358, TryCatch #2 {Exception -> 0x0358, blocks: (B:64:0x0197, B:135:0x0310, B:137:0x031a, B:138:0x0321, B:139:0x0322, B:141:0x032a, B:143:0x0330, B:144:0x0333, B:146:0x0347), top: B:182:0x0193 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0347 A[Catch: Exception -> 0x0358, TryCatch #2 {Exception -> 0x0358, blocks: (B:64:0x0197, B:135:0x0310, B:137:0x031a, B:138:0x0321, B:139:0x0322, B:141:0x032a, B:143:0x0330, B:144:0x0333, B:146:0x0347), top: B:182:0x0193 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0357 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:157:0x0378  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:98:0x023a  */
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objA00;
        C1791LFi c1791LFi;
        boolean z;
        int i;
        boolean z2;
        NotesSettingsCreationController notesSettingsCreationController;
        Object objA02;
        C2524Lds c2524Lds;
        Object objA0T = obj;
        switch (this.$t) {
            case 0:
                1HI r2 = 1HI.A02;
                int i2 = this.A01;
                Enum r8 = null;
                try {
                    if (i2 == 0) {
                        04M.A01(objA0T);
                        3CK r7 = 1EX.A00();
                        cBE cbe = new cBE((EffectItem) this.A03, (bhO) this.A05, (5Bx) null, 11);
                        this.A01 = 1;
                        objA0T = 1G9.A00(this, r7, cbe);
                        if (objA0T == r2) {
                            return r2;
                        }
                    } else {
                        if (i2 != 1) {
                            throw 18k.A0i();
                        }
                        04M.A01(objA0T);
                    }
                    r8 = (aYu) objA0T;
                    break;
                } catch (Throwable unused) {
                }
                bhO bho = (bhO) this.A05;
                FbUserSession fbUserSession = bho.A02;
                CompositionInfo compositionInfo = (CompositionInfo) this.A02;
                EffectItem effectItem = (EffectItem) this.A03;
                int i3 = this.A00;
                if (r8 == null) {
                    r8 = aYu.A06;
                }
                boolean z3 = this.A04;
                int iOrdinal = r8.ordinal();
                if (iOrdinal == 4) {
                    bgm bgmVar = new bgm(bho, compositionInfo, effectItem, i3, z3);
                    if (i3 == 1) {
                        bho.A07 = bgmVar;
                    } else {
                        bho.A08 = bgmVar;
                    }
                    ((C3Z) 1DJ.A06(fbUserSession, 66232)).A00.A07.A03(bgmVar);
                } else if (iOrdinal == 3) {
                    if (((BaseItem) effectItem).A07 != null) {
                        EffectMetaData effectMetaData = effectItem.A0G;
                        Uri uri = null;
                        Sticker sticker = null;
                        if (effectMetaData != null) {
                            sticker = effectMetaData.A01;
                            uri = effectMetaData.A00;
                        }
                        EffectMetaData effectMetaData2 = new EffectMetaData();
                        effectMetaData2.A01 = sticker;
                        effectMetaData2.A00 = uri;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        Cxx cxx = new Cxx(effectItem);
                        cxx.A0K = effectMetaData2;
                        effectItem = new EffectItem(cxx);
                    }
                    aZb azb = bho.A00 == i3 ? aZb.A03 : aZb.A02;
                    bho.A00 = i3;
                    if (i3 == 1) {
                        if (z3) {
                            bhO.A02(fbUserSession, bho);
                            bho.A0D = effectItem;
                            bho.A0A = compositionInfo;
                        } else {
                            bhO.A01(fbUserSession, bho);
                            bho.A0C = effectItem;
                            bho.A09 = compositionInfo;
                        }
                        bho.A07 = null;
                    } else {
                        bhO.A03(fbUserSession, bho);
                        bho.A0E = effectItem;
                        bho.A0B = compositionInfo;
                        bho.A08 = null;
                    }
                    bhO.A00(fbUserSession, azb, bho, effectItem, i3, z3);
                    bho.A06.A00.A0m();
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                5zU r9 = (5zU) this.A02;
                1HI r3 = 1HI.A02;
                int i4 = this.A01;
                if (i4 == 0) {
                    04M.A01(objA0T);
                    MsgrQuicksnapShareWithRowSource msgrQuicksnapShareWithRowSource = (MsgrQuicksnapShareWithRowSource) this.A05;
                    5Bx r6 = Fv6.A16(msgrQuicksnapShareWithRowSource.A09);
                    Dhi.A1E(msgrQuicksnapShareWithRowSource.A0A, r6, false);
                    msgrQuicksnapShareWithRowSource.A00 = 0;
                    int iA00 = 001.A00(((MsgrQuicksnapAudienceOptionRepository) 19I.A0F(msgrQuicksnapShareWithRowSource.A02)).A0D.getValue());
                    3Bf r10 = 3Bd.A00(r6);
                    if (this.A04) {
                        1G9.A07(new SUJ(msgrQuicksnapShareWithRowSource, r6, r10, 40), r9);
                    } else {
                        ((MsgrQuicksnapAudienceOptionRepository) 19I.A0F(msgrQuicksnapShareWithRowSource.A02)).A05();
                        ((MsgrQuicksnapAudienceOptionRepository) 19I.A0F(msgrQuicksnapShareWithRowSource.A02)).A06();
                    }
                    1G9.A07(new SUF(msgrQuicksnapShareWithRowSource, r6, 19), r9);
                    39f r4 = 1wn.A01(new MsgrQuicksnapShareWithRowSource.observeRows.1.3(msgrQuicksnapShareWithRowSource, r6, iA00, this.A04), ((Rxb) msgrQuicksnapShareWithRowSource.A07.getValue()).A0N, r10, msgrQuicksnapShareWithRowSource.A0A, ((MsgrQuicksnapAudienceOptionRepository) 19I.A0F(msgrQuicksnapShareWithRowSource.A02)).A0D);
                    C6367NCr c6367NCrA00 = C6367NCr.A00(r9, 25);
                    this.A02 = r6;
                    this.A03 = r6;
                    this.A00 = iA00;
                    this.A01 = 1;
                    if (r4.collect(c6367NCrA00, this) == r3) {
                        return r3;
                    }
                } else {
                    if (i4 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA0T);
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                1HI r5 = 1HI.A02;
                int i5 = this.A01;
                try {
                    try {
                        if (i5 != 0) {
                            if (i5 != 1) {
                                04M.A01(objA0T);
                            } else {
                                z2 = this.A04;
                                04M.A01(objA0T);
                            }
                            c1791LFi = (C1791LFi) this.A05;
                            if (((Fragment) c1791LFi).mView != null) {
                                C1791LFi.A0R(c1791LFi);
                            }
                        } else {
                            04M.A01(objA0T);
                            if (this.A02 != null) {
                                C1791LFi c1791LFi2 = (C1791LFi) this.A05;
                                CallerContext callerContext = C1791LFi.A0x;
                                2OW r11 = (2OW) 19I.A0F(c1791LFi2.A0k);
                                FbUserSession fbUserSession2 = c1791LFi2.A06;
                                if (fbUserSession2 == null) {
                                    18k.A1I();
                                } else if (r11.A0E(fbUserSession2, (0ry) 19I.A0F(c1791LFi2.A0e))) {
                                    NotesSettingsCreationController notesSettingsCreationController2 = c1791LFi2.A0A;
                                    if (notesSettingsCreationController2 == null) {
                                        csz.A0x("notesSettingsCreationController");
                                    } else if (notesSettingsCreationController2.A08().contains(NotesAudienceControlType.CLOSE_FRIENDS)) {
                                        NotesSettingsCreationController notesSettingsCreationController3 = c1791LFi2.A0A;
                                        if (notesSettingsCreationController3 == null) {
                                            csz.A0x("notesSettingsCreationController");
                                        } else {
                                            boolean zA03 = NotesSettingsCreationController.A03(notesSettingsCreationController3);
                                            if (notesSettingsCreationController3.A00 == null) {
                                                z = zA03 ? false : true;
                                            }
                                            if (z) {
                                                if (002.A0o((C1791LFi.A06(c1791LFi2).A0o.A01 > 001.A04(this.A02) ? 1 : (C1791LFi.A06(c1791LFi2).A0o.A01 == 001.A04(this.A02) ? 0 : -1)))) {
                                                    StatusComposerViewModel statusComposerViewModelA06 = C1791LFi.A06(c1791LFi2);
                                                    Rnc rnc = (Rnc) 19I.A0F(statusComposerViewModelA06.A0i);
                                                    FbUserSession fbUserSession3 = statusComposerViewModelA06.A00;
                                                    if (fbUserSession3 == null) {
                                                        18k.A1I();
                                                    } else {
                                                        if (001.A1T(rnc.A02(fbUserSession3, R4O.A04))) {
                                                            i = C1791LFi.A06(c1791LFi2).A0l() ? 1 : 0;
                                                        }
                                                        if (i == 0) {
                                                            StatusComposerViewModel statusComposerViewModelA07 = C1791LFi.A06(c1791LFi2);
                                                            long jA04 = 001.A04(this.A02);
                                                            if (statusComposerViewModelA07.A0q.Dvg() || !StatusComposerViewModel.A0I(statusComposerViewModelA07)) {
                                                                z2 = false;
                                                            } else {
                                                                C4692MZz c4692MZz = statusComposerViewModelA07.A0o;
                                                                if (c4692MZz.A01 == jA04) {
                                                                    Yoq yoq = c4692MZz.A03;
                                                                    yoq.Fpa(C2523Ldq.A00(null, null, (C2523Ldq) yoq.getValue(), null, 511, 0L, false, true));
                                                                }
                                                                z2 = ((C2523Ldq) statusComposerViewModelA07.A0v.getValue()).A08;
                                                            }
                                                            StatusComposerViewModel statusComposerViewModelA08 = C1791LFi.A06(c1791LFi2);
                                                            this.A03 = null;
                                                            this.A00 = i;
                                                            this.A04 = z2;
                                                            this.A01 = 1;
                                                            objA0T = statusComposerViewModelA08.A0T(this);
                                                            if (objA0T == r5) {
                                                                return r5;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                throw 0S4.createAndThrow();
                            }
                            C1791LFi c1791LFi3 = (C1791LFi) this.A05;
                            CallerContext callerContext2 = C1791LFi.A0x;
                            notesSettingsCreationController = c1791LFi3.A0A;
                            if (notesSettingsCreationController == null) {
                                csz.A0x("notesSettingsCreationController");
                                throw 0S4.createAndThrow();
                            }
                            this.A03 = null;
                            this.A01 = 2;
                            if (notesSettingsCreationController.A00 != null || NotesSettingsCreationController.A03(notesSettingsCreationController)) {
                                19I.A0H(notesSettingsCreationController.A09);
                                if (18k.A1Y(1B2.A06(), 72339876474261924L) || (objA02 = ((NotesCreationScreenInfoManager) 18k.A0q(notesSettingsCreationController.A0C)).A02(this)) != r5) {
                                    objA02 = Unit.INSTANCE;
                                }
                            } else {
                                objA02 = Unit.INSTANCE;
                            }
                            if (objA02 == r5) {
                                return r5;
                            }
                            c1791LFi = (C1791LFi) this.A05;
                            if (((Fragment) c1791LFi).mView != null) {
                                C1791LFi.A0R(c1791LFi);
                            }
                        }
                        boolean zA1V = 001.A1V(objA0T);
                        C1791LFi c1791LFi4 = (C1791LFi) this.A05;
                        C1791LFi.A06(c1791LFi4).A0o.A00();
                        if (zA1V) {
                            if (002.A0o((C1791LFi.A06(c1791LFi4).A0o.A01 > 001.A04(this.A02) ? 1 : (C1791LFi.A06(c1791LFi4).A0o.A01 == 001.A04(this.A02) ? 0 : -1)))) {
                                NotesSettingsCreationController notesSettingsCreationController4 = c1791LFi4.A0A;
                                if (notesSettingsCreationController4 == null) {
                                    csz.A0x("notesSettingsCreationController");
                                } else {
                                    NotesAudienceControlType notesAudienceControlType = NotesAudienceControlType.CLOSE_FRIENDS;
                                    if (notesSettingsCreationController4.A0A(notesAudienceControlType)) {
                                        C1791LFi.A06(c1791LFi4).A02 = notesAudienceControlType;
                                        if (C1791LFi.A06(c1791LFi4).A0l()) {
                                            StatusComposerViewModel statusComposerViewModelA09 = C1791LFi.A06(c1791LFi4);
                                            statusComposerViewModelA09.A0U = true;
                                            statusComposerViewModelA09.A01 = AudienceType.A02;
                                            StatusComposerViewModel.A06(statusComposerViewModelA09);
                                        }
                                    } else if (z2) {
                                        c2524Lds = c1791LFi4.A09;
                                        if (c2524Lds == null) {
                                            AbstractC1600L6t.A1E();
                                        } else {
                                            C1791LFi.A0H(c2524Lds, c1791LFi4);
                                        }
                                    }
                                    C1791LFi c1791LFi5 = (C1791LFi) this.A05;
                                    CallerContext callerContext3 = C1791LFi.A0x;
                                    notesSettingsCreationController = c1791LFi5.A0A;
                                    if (notesSettingsCreationController == null) {
                                        csz.A0x("notesSettingsCreationController");
                                        throw 0S4.createAndThrow();
                                    }
                                    this.A03 = null;
                                    this.A01 = 2;
                                    if (notesSettingsCreationController.A00 != null) {
                                        19I.A0H(notesSettingsCreationController.A09);
                                        if (18k.A1Y(1B2.A06(), 72339876474261924L)) {
                                            objA02 = Unit.INSTANCE;
                                        } else {
                                            objA02 = Unit.INSTANCE;
                                        }
                                    } else {
                                        19I.A0H(notesSettingsCreationController.A09);
                                        if (18k.A1Y(1B2.A06(), 72339876474261924L)) {
                                            objA02 = Unit.INSTANCE;
                                        } else {
                                            objA02 = Unit.INSTANCE;
                                        }
                                    }
                                    if (objA02 == r5) {
                                        return r5;
                                    }
                                    c1791LFi = (C1791LFi) this.A05;
                                    if (((Fragment) c1791LFi).mView != null) {
                                        C1791LFi.A0R(c1791LFi);
                                    }
                                }
                                throw 0S4.createAndThrow();
                            }
                            if (z2) {
                                c2524Lds = c1791LFi4.A09;
                                if (c2524Lds == null) {
                                    AbstractC1600L6t.A1E();
                                    throw 0S4.createAndThrow();
                                }
                                C1791LFi.A0H(c2524Lds, c1791LFi4);
                            }
                            C1791LFi c1791LFi6 = (C1791LFi) this.A05;
                            CallerContext callerContext4 = C1791LFi.A0x;
                            notesSettingsCreationController = c1791LFi6.A0A;
                            if (notesSettingsCreationController == null) {
                                csz.A0x("notesSettingsCreationController");
                                throw 0S4.createAndThrow();
                            }
                            this.A03 = null;
                            this.A01 = 2;
                            if (notesSettingsCreationController.A00 != null) {
                                19I.A0H(notesSettingsCreationController.A09);
                                if (18k.A1Y(1B2.A06(), 72339876474261924L)) {
                                    objA02 = Unit.INSTANCE;
                                } else {
                                    objA02 = Unit.INSTANCE;
                                }
                            } else {
                                19I.A0H(notesSettingsCreationController.A09);
                                if (18k.A1Y(1B2.A06(), 72339876474261924L)) {
                                    objA02 = Unit.INSTANCE;
                                } else {
                                    objA02 = Unit.INSTANCE;
                                }
                            }
                            if (objA02 == r5) {
                                return r5;
                            }
                            c1791LFi = (C1791LFi) this.A05;
                            if (((Fragment) c1791LFi).mView != null) {
                                C1791LFi.A0R(c1791LFi);
                            }
                        } else {
                            if (z2) {
                                c2524Lds = c1791LFi4.A09;
                                if (c2524Lds == null) {
                                    AbstractC1600L6t.A1E();
                                    throw 0S4.createAndThrow();
                                }
                                C1791LFi.A0H(c2524Lds, c1791LFi4);
                            }
                            C1791LFi c1791LFi7 = (C1791LFi) this.A05;
                            CallerContext callerContext5 = C1791LFi.A0x;
                            notesSettingsCreationController = c1791LFi7.A0A;
                            if (notesSettingsCreationController == null) {
                                csz.A0x("notesSettingsCreationController");
                                throw 0S4.createAndThrow();
                            }
                            this.A03 = null;
                            this.A01 = 2;
                            if (notesSettingsCreationController.A00 != null) {
                                19I.A0H(notesSettingsCreationController.A09);
                                if (18k.A1Y(1B2.A06(), 72339876474261924L)) {
                                    objA02 = Unit.INSTANCE;
                                } else {
                                    objA02 = Unit.INSTANCE;
                                }
                            } else {
                                19I.A0H(notesSettingsCreationController.A09);
                                if (18k.A1Y(1B2.A06(), 72339876474261924L)) {
                                    objA02 = Unit.INSTANCE;
                                } else {
                                    objA02 = Unit.INSTANCE;
                                }
                            }
                            if (objA02 == r5) {
                                return r5;
                            }
                            c1791LFi = (C1791LFi) this.A05;
                            if (((Fragment) c1791LFi).mView != null) {
                                C1791LFi.A0R(c1791LFi);
                            }
                        }
                    } catch (Throwable th) {
                        C1791LFi.A06((C1791LFi) this.A05).A0o.A00();
                        throw th;
                    }
                } catch (Exception e) {
                    if (e instanceof CancellationException) {
                        throw e;
                    }
                    0sS.A0H(C1791LFi.__redex_internal_original_name, "Failed fetching creation screen info", e);
                    if (C1791LFi.A06((C1791LFi) this.A05).A02 != null) {
                    }
                    return Unit.INSTANCE;
                }
                break;
            case 3:
                1HI r12 = 1HI.A02;
                int i6 = this.A01;
                if (i6 == 0) {
                    04M.A01(objA0T);
                    FYV fyv = new FYV(this.A05, this.A02, (5Bx) null, 6, this.A04);
                    this.A01 = 1;
                    objA00 = HatchPermissionViewModelsKt.A00(fyv, this);
                    if (objA00 == r12) {
                        return r12;
                    }
                } else {
                    if (i6 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA0T);
                    objA00 = ((04J) objA0T).value;
                }
                int i7 = this.A00;
                Dlk dlk = (Dlk) this.A05;
                if (i7 == dlk.A00) {
                    Yoq yoq2 = dlk.A02;
                    boolean z4 = objA00 instanceof 04K;
                    E5f e5f = (E5f) (z4 ? null : objA00);
                    if (e5f == null) {
                        e5f = ((E5z) this.A03).A00;
                    }
                    yoq2.Fpa(E5z.A00(e5f, false, false, ((E5z) this.A03).A01, z4));
                }
                break;
            default:
                return null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6448NHv(Object obj, Object obj2, Object obj3, 5Bx r5, int i, int i2, boolean z) {
        super(2, r5);
        this.$t = i2;
        this.A05 = obj;
        this.A02 = obj2;
        this.A03 = obj3;
        this.A00 = i;
        this.A04 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6448NHv(C1791LFi c1791LFi, Long l, 5Bx r4) {
        super(2, r4);
        this.$t = 2;
        this.A02 = l;
        this.A05 = c1791LFi;
    }
}
