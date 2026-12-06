package com.facebook.presence.note.ui.creation;

import X.001;
import X.02y;
import X.04M;
import X.04s;
import X.05s;
import X.081;
import X.09k;
import X.0Da;
import X.0MK;
import X.0Rv;
import X.0S4;
import X.0Up;
import X.0V3;
import X.0YG;
import X.18j;
import X.18k;
import X.18l;
import X.18m;
import X.18r;
import X.190;
import X.195;
import X.19H;
import X.19I;
import X.19h;
import X.1B2;
import X.1DJ;
import X.1Dn;
import X.1EX;
import X.1Ef;
import X.1Eu;
import X.1G9;
import X.1Gc;
import X.1HI;
import X.1ON;
import X.1Pz;
import X.1bz;
import X.1cg;
import X.20b;
import X.23E;
import X.2Bt;
import X.2C2;
import X.2Jt;
import X.2aC;
import X.2bM;
import X.2bQ;
import X.2lG;
import X.38y;
import X.39B;
import X.4aA;
import X.4ax;
import X.4o0;
import X.4qu;
import X.55j;
import X.5Bx;
import X.5Jf;
import X.5KX;
import X.5Oq;
import X.5o5;
import X.62z;
import X.6Do;
import X.7Bt;
import X.7lj;
import X.8dc;
import X.8eU;
import X.8iT;
import X.ANR;
import X.APp;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.AbstractC1603L6w;
import X.C1617L7k;
import X.C1664L9f;
import X.C2408LbV;
import X.C2422Lbj;
import X.C2524Lds;
import X.C3415Lsh;
import X.C3619Lw0;
import X.C4318MKp;
import X.C4621MWv;
import X.C4644MXs;
import X.C4710MaM;
import X.C5054Mg8;
import X.C5412MpT;
import X.C5423Mpe;
import X.C5478MqX;
import X.C5783MvT;
import X.C5784MvU;
import X.C5818Mw2;
import X.C5819Mw3;
import X.C5820Mw4;
import X.C5822Mw6;
import X.C6436NGe;
import X.C6437NGf;
import X.C6438NGg;
import X.C6449NHw;
import X.C6559NMh;
import X.C6616NOn;
import X.Dhi;
import X.DialogInterfaceOnClickListenerC5366MnC;
import X.DialogInterfaceOnClickListenerC5381MnR;
import X.DialogInterfaceOnClickListenerC5390Mna;
import X.EnumC4070MAp;
import X.EnumC4071MAr;
import X.EnumC4072MAs;
import X.EnumC4131MDa;
import X.Fv3;
import X.Fv4;
import X.Fv7;
import X.Fv8;
import X.GwK;
import X.HqC;
import X.HqF;
import X.HqM;
import X.HvU;
import X.InterfaceC6657NQc;
import X.InterfaceC6726NSu;
import X.InterfaceC6728NSw;
import X.L75;
import X.L82;
import X.L8I;
import X.L8U;
import X.L8W;
import X.MAq;
import X.MHC;
import X.MHY;
import X.MYD;
import X.NAX;
import X.NGZ;
import X.NHX;
import X.NI8;
import X.NIB;
import X.NIC;
import X.NII;
import X.NSM;
import X.QJC;
import X.QJa;
import X.QJb;
import X.QSE;
import X.QmS;
import X.R4O;
import X.Rf6;
import X.Rnc;
import X.Ro1;
import X.RunnableC6265N8s;
import X.RunnableC6266N8t;
import X.Skh;
import X.ViewTreeObserverOnGlobalLayoutListenerC5460MqF;
import X.Xbk;
import X.XeU;
import X.b1N;
import X.csz;
import X.fvD;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import app.hushmessenger.extension.NoteLimit;
import app.hushmessenger.extension.TonePalette;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.common.model.ResourceCoroutineExtKt;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudiencePickerRow;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceSelection;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceType;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.mentions.NotesMentionsController;
import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.facebook.presence.note.music.musicpicker.MusicPickerBottomSheetFragment;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.presentation.models.NoteBubbleStyle;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.repository.NotesRepository;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.presence.note.settings.ui.NotesSettingsCreationController;
import com.facebook.presence.note.ui.nux.controller.NotesNuxController;
import com.facebook.presence.note.ui.shared.NotesCreationScreenInfoManager;
import com.facebook.presence.note.ui.shared.NotesCreationScreenInfoManager$fetch$$inlined$CoroutineExceptionHandler$1;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotesCreationFragment extends 38y implements 5o5, NSM {
    public Context A00;
    public ViewTreeObserver.OnGlobalLayoutListener A01;
    public InputMethodManager A02;
    public 2lG A03;
    public 8eU A04;
    public MsgrNoteEntryPoint A05;
    public FbUserSession A06;
    public LithoView A07;
    public InterfaceC6726NSu A08;
    public QSE A09;
    public GIFMetadata A0A;
    public Note A0B;
    public NotesMentionsController A0C;
    public C2524Lds A0D;
    public LyricsEntry A0E;
    public MusicData A0F;
    public MusicData A0G;
    public C2408LbV A0H;
    public NotePresentation A0I;
    public NotesSettingsCreationController A0J;
    public MAq A0K;
    public C5423Mpe A0L;
    public NotesCreationScreenInfoManager A0M;
    public Boolean A0N;
    public Integer A0O;
    public Long A0P;
    public Long A0Q;
    public String A0R;
    public String A0S;
    public String A0T;
    public String A0U;
    public String A0V;
    public String A0W;
    public WeakReference A0X;
    public Function0 A0Z;
    public Function1 A0a;
    public Function1 A0b;
    public 5Oq A0c;
    public 5Jf A0d;
    public 5Jf A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public 5KX A0l;
    public 1ON A0m;
    public C4318MKp A0n;
    public 8iT A0o;
    public Boolean A0p;
    public List A0q;
    public boolean A0r;
    public boolean A0s;
    public boolean A0t;
    public boolean A0u;
    public boolean A0v;
    public final Rect A0w;
    public final 19I A0x;
    public final 19I A0y;
    public final 19I A0z;
    public final 19I A10;
    public final 19I A11;
    public final 19I A12;
    public final MYD A15;
    public final C4644MXs A16;
    public final 0V3 A17;
    public final 0V3 A18;
    public final 0V3 A19;
    public final 0V3 A1A;
    public final 0V3 A1B;
    public final 0V3 A1C;
    public final 0V3 A1D;
    public final 0V3 A1E;
    public final 0V3 A1F;
    public final 0V3 A1G;
    public final 0V3 A1H;
    public final AtomicReference A1I;
    public final 19I A13 = 19H.A00(98914);
    public List A0Y = QJa.A00;
    public final 1Pz A14 = new 1Pz();

    public NotesCreationFragment() {
        L82 l82A01 = L82.A01(7);
        MYD myd = new MYD();
        myd.A02 = l82A01;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A15 = myd;
        this.A1I = new AtomicReference();
        this.A0w = new Rect();
        this.A10 = 19h.A00(131433);
        this.A12 = 19h.A00(131435);
        this.A0z = 19h.A00(131434);
        this.A11 = 19H.A00(165492);
        this.A0x = 19h.A00(213745);
        C6559NMh c6559NMhA02 = C6559NMh.A02(this, 6);
        C6559NMh c6559NMhA03 = C6559NMh.A02(this, 8);
        Integer num = 0Rv.A0C;
        0V3 r4 = C6559NMh.A01(num, c6559NMhA03, 9);
        this.A1G = HqM.A00(r4, C6559NMh.A02(r4, 10), c6559NMhA02, 18k.A1D(QSE.class), 139);
        this.A16 = new C4644MXs();
        this.A0O = 0Rv.A01;
        this.A0K = MAq.STANDALONE;
        this.A1E = C6559NMh.A01(num, this, 3);
        this.A19 = L75.A03(num, 156);
        this.A18 = C6559NMh.A01(num, this, 0);
        this.A17 = L75.A03(num, 155);
        this.A1F = C6559NMh.A01(num, this, 5);
        this.A1A = C6559NMh.A01(num, this, 1);
        this.A1B = L75.A03(num, 157);
        this.A1C = L75.A03(num, 158);
        this.A0y = 19H.A00(131441);
        this.A1H = C6559NMh.A01(num, this, 12);
        this.A1D = C6559NMh.A01(num, this, 2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final long A01(NotesCreationFragment notesCreationFragment) throws 0S4 {
        if (notesCreationFragment.A0K == MAq.SOCIAL_MESSENGER) {
            return 86400000L;
        }
        C2524Lds c2524Lds = notesCreationFragment.A0D;
        if (c2524Lds != null) {
            return ((long) c2524Lds.A02.A00) * 3600000;
        }
        AbstractC1600L6t.A1E();
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final QmS A02(NotesCreationFragment notesCreationFragment) throws 0S4, 0Up {
        NotesSettingsCreationController notesSettingsCreationController = notesCreationFragment.A0J;
        if (notesSettingsCreationController == null) {
            AbstractC1600L6t.A17();
            throw 0S4.createAndThrow();
        }
        NotesAudienceControlType notesAudienceControlTypeA01 = NotesSettingsCreationController.A01(notesSettingsCreationController);
        String str = notesCreationFragment.A0U;
        0MK r3 = notesCreationFragment.A0z.A00;
        Rnc rnc = (Rnc) r3.get();
        FbUserSession fbUserSession = notesCreationFragment.A06;
        if (fbUserSession == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        R4O r4o = R4O.A02;
        AudienceType audienceTypeA02 = rnc.A02(fbUserSession, r4o);
        Rnc rnc2 = (Rnc) r3.get();
        FbUserSession fbUserSession2 = notesCreationFragment.A06;
        if (fbUserSession2 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        String strA03 = rnc2.A03(fbUserSession2, r4o);
        if (notesAudienceControlTypeA01 == NotesAudienceControlType.CUSTOM && str == null) {
            audienceTypeA02 = AudienceType.A03;
            strA03 = QJC.A00(202);
        }
        if (audienceTypeA02 == null) {
            audienceTypeA02 = A03(notesAudienceControlTypeA01);
        }
        notesCreationFragment.A1C.getValue();
        FbUserSession fbUserSession3 = notesCreationFragment.A06;
        if (fbUserSession3 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        return new QmS(audienceTypeA02, AudienceType.A05, (AudienceType) null, r4o, (Integer) null, strA03, (String) null, 18k.A1Y(18l.A0M(fbUserSession3), 72339876473475488L), true, true, false, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final AudienceType A03(NotesAudienceControlType notesAudienceControlType) throws 0Up {
        switch (notesAudienceControlType.ordinal()) {
            case -1:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
                return null;
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
                return AudienceType.A05;
            case 4:
                return AudienceType.A06;
            case 5:
                return AudienceType.A02;
            default:
                throw 18k.A1A();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final C2524Lds A04(C2524Lds c2524Lds, C2422Lbj c2422Lbj, NotesAudienceControlType notesAudienceControlType, NotesCreationFragment notesCreationFragment) throws 0S4 {
        NotesAudienceControlType notesAudienceControlTypeA01 = notesAudienceControlType;
        if (notesAudienceControlType == null && (notesAudienceControlTypeA01 = c2422Lbj.A01) == null) {
            NotesSettingsCreationController notesSettingsCreationController = notesCreationFragment.A0J;
            if (notesSettingsCreationController == null) {
                AbstractC1600L6t.A17();
                throw 0S4.createAndThrow();
            }
            notesAudienceControlTypeA01 = NotesSettingsCreationController.A01(notesSettingsCreationController);
        }
        boolean zA1W = 001.A1W(notesAudienceControlTypeA01, NotesAudienceControlType.CUSTOM);
        String str = notesCreationFragment.A0W;
        if (str == null || !zA1W) {
            str = null;
        }
        String str2 = notesCreationFragment.A0V;
        if (str2 == null || !zA1W) {
            str2 = null;
        }
        return C2524Lds.A03(c2524Lds, c2422Lbj, notesAudienceControlTypeA01, str, str2, null, 65520, false, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0096  */
    public static final Object A05(NotesAudienceControlType notesAudienceControlType, NotesCreationFragment notesCreationFragment, List list, 5Bx r11) {
        NGZ ngz;
        if (r11 instanceof NGZ) {
            ngz = (NGZ) r11;
            if (ngz.$t == 4) {
                int i = ngz.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngz.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngz = new NGZ(notesCreationFragment, r11, 4);
                }
            } else {
                ngz = new NGZ(notesCreationFragment, r11, 4);
            }
        } else {
            ngz = new NGZ(notesCreationFragment, r11, 4);
        }
        Object obj = ngz.A03;
        1HI r3 = 1HI.A02;
        int i2 = ngz.A00;
        if (i2 == 0) {
            04M.A01(obj);
            notesCreationFragment.A1C.getValue();
            if (notesCreationFragment.A06 == null) {
                18k.A1I();
            } else if (18k.A1Y(1B2.A06(), 72339876474261924L)) {
                NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0M;
                if (notesCreationScreenInfoManager == null) {
                    AbstractC1600L6t.A18();
                } else {
                    ngz.A01 = null;
                    ngz.A02 = list;
                    ngz.A00 = 1;
                    8iT r0 = notesCreationScreenInfoManager.A02;
                    if (notesAudienceControlType != null) {
                        r0.A04(notesAudienceControlType);
                    } else if (!r0.A06()) {
                        notesCreationScreenInfoManager.A04(NotesAudienceControlType.FRIENDS);
                    }
                    NGZ.A01(ngz, 2);
                    if (A07(notesCreationFragment, list, ngz) == r3) {
                        return r3;
                    }
                    A0S(notesCreationFragment);
                }
            } else {
                NGZ.A01(ngz, 3);
                if (A07(notesCreationFragment, list, ngz) == r3) {
                    return r3;
                }
            }
            throw 0S4.createAndThrow();
        }
        if (i2 == 1) {
            list = (List) ngz.A02;
            04M.A01(obj);
            NGZ.A01(ngz, 2);
            if (A07(notesCreationFragment, list, ngz) == r3) {
                return r3;
            }
            A0S(notesCreationFragment);
        } else if (i2 == 2) {
            04M.A01(obj);
            A0S(notesCreationFragment);
        } else {
            if (i2 != 3) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    /* JADX WARN: Code duplicated, block: B:49:0x009a  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    public static final Object A06(NotesCreationFragment notesCreationFragment, String str, 5Bx r10) throws 0S4 {
        C6437NGf c6437NGfA00;
        ?? A0z;
        FbUserSession fbUserSession;
        AudienceSelection audienceSelection;
        List list;
        ?? r4;
        8iT r2;
        if (r10 instanceof C6437NGf) {
            c6437NGfA00 = (C6437NGf) r10;
            if (c6437NGfA00.$t == 1) {
                int i = c6437NGfA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6437NGfA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6437NGfA00 = C6437NGf.A00(notesCreationFragment, r10, 1);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(notesCreationFragment, r10, 1);
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(notesCreationFragment, r10, 1);
        }
        Object objAQi = c6437NGfA00.A04;
        1HI r5 = 1HI.A02;
        int i2 = c6437NGfA00.A00;
        if (i2 != 0) {
            if (i2 == 1) {
                04M.A01(objAQi);
            } else {
                if (i2 != 2) {
                    throw 18k.A0i();
                }
                List list2 = (List) c6437NGfA00.A02;
                04M.A01(objAQi);
                r4 = list2;
            }
            if (001.A1V(objAQi)) {
                r2 = notesCreationFragment.A0o;
                if (r2 == null) {
                    csz.A0x("notesSharedPreferences");
                    throw 0S4.createAndThrow();
                }
                r2.A05(NotesAudienceListType.ALLOWLIST, r4.size());
                C5818Mw2 c5818Mw2 = new C5818Mw2();
                c5818Mw2.A00 = r4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5818Mw2;
            }
            return C5819Mw3.A00;
        }
        04M.A01(objAQi);
        NotesSettingsCreationController notesSettingsCreationController = notesCreationFragment.A0J;
        if (notesSettingsCreationController != null) {
            if (NotesSettingsCreationController.A01(notesSettingsCreationController) == NotesAudienceControlType.CUSTOM && str == null) {
                A0z = notesCreationFragment.A0q;
                if (A0z == 0) {
                    5Oq r1 = notesCreationFragment.A0c;
                    if (r1 != null) {
                        c6437NGfA00.A01 = null;
                        c6437NGfA00.A00 = 1;
                        objAQi = r1.AQi(c6437NGfA00);
                        if (objAQi == r5) {
                            return r5;
                        }
                    }
                }
                if (!A0z.isEmpty()) {
                    fbUserSession = notesCreationFragment.A06;
                    if (fbUserSession == null) {
                        18k.A1I();
                    } else {
                        InterfaceC6728NSw interfaceC6728NSw = (InterfaceC6728NSw) 1DJ.A06(fbUserSession, 100038);
                        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) A0z);
                        NotesAudienceListType notesAudienceListType = NotesAudienceListType.ALLOWLIST;
                        c6437NGfA00.A01 = null;
                        c6437NGfA00.A02 = A0z;
                        c6437NGfA00.A03 = null;
                        c6437NGfA00.A00 = 2;
                        objAQi = interfaceC6728NSw.G34(notesAudienceListType, immutableListCopyOf, c6437NGfA00);
                        r4 = A0z;
                        if (objAQi == r5) {
                            return r5;
                        }
                        if (001.A1V(objAQi)) {
                            r2 = notesCreationFragment.A0o;
                            if (r2 == null) {
                                r2.A05(NotesAudienceListType.ALLOWLIST, r4.size());
                                C5818Mw2 c5818Mw3 = new C5818Mw2();
                                c5818Mw3.A00 = r4;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return c5818Mw3;
                            }
                            csz.A0x("notesSharedPreferences");
                        }
                    }
                }
                return C5819Mw3.A00;
            }
            return C5820Mw4.A00;
        }
        AbstractC1600L6t.A17();
        throw 0S4.createAndThrow();
        InterfaceC6657NQc interfaceC6657NQc = (InterfaceC6657NQc) objAQi;
        if (interfaceC6657NQc != null && (interfaceC6657NQc instanceof C5784MvU) && (audienceSelection = ((C5784MvU) interfaceC6657NQc).A00) != null && (list = audienceSelection.A05) != null) {
            A0z = 001.A0z();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                HqC.A1W(001.A0n(it), (AbstractCollection) A0z);
            }
            if (!A0z.isEmpty()) {
                fbUserSession = notesCreationFragment.A06;
                if (fbUserSession == null) {
                    18k.A1I();
                } else {
                    InterfaceC6728NSw interfaceC6728NSw2 = (InterfaceC6728NSw) 1DJ.A06(fbUserSession, 100038);
                    ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) A0z);
                    NotesAudienceListType notesAudienceListType2 = NotesAudienceListType.ALLOWLIST;
                    c6437NGfA00.A01 = null;
                    c6437NGfA00.A02 = A0z;
                    c6437NGfA00.A03 = null;
                    c6437NGfA00.A00 = 2;
                    objAQi = interfaceC6728NSw2.G34(notesAudienceListType2, immutableListCopyOf2, c6437NGfA00);
                    r4 = A0z;
                    if (objAQi == r5) {
                        return r5;
                    }
                    if (001.A1V(objAQi)) {
                        r2 = notesCreationFragment.A0o;
                        if (r2 == null) {
                            r2.A05(NotesAudienceListType.ALLOWLIST, r4.size());
                            C5818Mw2 c5818Mw4 = new C5818Mw2();
                            c5818Mw4.A00 = r4;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c5818Mw4;
                        }
                        csz.A0x("notesSharedPreferences");
                    }
                }
                throw 0S4.createAndThrow();
            }
            return C5819Mw3.A00;
        }
        return C5820Mw4.A00;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    /* JADX WARN: Code duplicated, block: B:43:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x009e  */
    public static final Object A07(NotesCreationFragment notesCreationFragment, List list, 5Bx r12) throws 0S4 {
        C6436NGe c6436NGeA00;
        C2524Lds c2524Lds;
        if (r12 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r12;
            if (c6436NGeA00.$t == 0) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(notesCreationFragment, r12, 0);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(notesCreationFragment, r12, 0);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(notesCreationFragment, r12, 0);
        }
        Object objA01 = c6436NGeA00.A02;
        1HI r4 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(objA01);
            if (notesCreationFragment.A0K != MAq.SOCIAL_MESSENGER && notesCreationFragment.A0B == null) {
                NotesNuxController notesNuxController = (NotesNuxController) notesCreationFragment.A1D.getValue();
                EnumC4071MAr enumC4071MAr = EnumC4071MAr.Creation;
                L8W l8wA03 = L8W.A03(notesCreationFragment, 160);
                C6436NGe.A02(c6436NGeA00);
                objA01 = notesNuxController.A01(notesCreationFragment, enumC4071MAr, list, c6436NGeA00, l8wA03);
                if (objA01 == r4) {
                    return r4;
                }
            }
            if (A0g(notesCreationFragment)) {
                A0Q(notesCreationFragment);
            }
            c2524Lds = notesCreationFragment.A0D;
            if (c2524Lds == null) {
                csz.A0x("viewDataModel");
                throw 0S4.createAndThrow();
            }
            A0K(C2524Lds.A03(c2524Lds, null, null, null, null, null, 49151, false, false, false, A0g(notesCreationFragment)), notesCreationFragment);
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw 18k.A0i();
        }
        04M.A01(objA01);
        if (001.A1V(objA01)) {
            C2524Lds c2524Lds2 = notesCreationFragment.A0D;
            if (c2524Lds2 != null) {
                if (!c2524Lds2.A0B && !c2524Lds2.A0C) {
                    InputMethodManager inputMethodManager = notesCreationFragment.A02;
                    if (inputMethodManager == null) {
                        AbstractC1600L6t.A1G();
                    } else {
                        LithoView lithoView = notesCreationFragment.A07;
                        if (lithoView == null) {
                            Fv3.A18();
                        } else {
                            inputMethodManager.hideSoftInputFromWindow(lithoView.getWindowToken(), 0);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            csz.A0x("viewDataModel");
            throw 0S4.createAndThrow();
        }
        if (A0g(notesCreationFragment)) {
            A0Q(notesCreationFragment);
        }
        c2524Lds = notesCreationFragment.A0D;
        if (c2524Lds == null) {
            csz.A0x("viewDataModel");
            throw 0S4.createAndThrow();
        }
        A0K(C2524Lds.A03(c2524Lds, null, null, null, null, null, 49151, false, false, false, A0g(notesCreationFragment)), notesCreationFragment);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final 02y A08() throws 0S4, 0Up {
        AudienceType audienceTypeA03;
        C2524Lds c2524Lds = this.A0D;
        if (c2524Lds != null) {
            NotesAudienceControlType notesAudienceControlTypeA01 = c2524Lds.A03;
            if (notesAudienceControlTypeA01 == null && (notesAudienceControlTypeA01 = c2524Lds.A02.A01) == null) {
                NotesSettingsCreationController notesSettingsCreationController = this.A0J;
                if (notesSettingsCreationController == null) {
                    AbstractC1600L6t.A17();
                } else {
                    notesAudienceControlTypeA01 = NotesSettingsCreationController.A01(notesSettingsCreationController);
                }
            }
            String strA00 = this.A0U;
            if (notesAudienceControlTypeA01 != NotesAudienceControlType.CUSTOM) {
                audienceTypeA03 = A03(notesAudienceControlTypeA01);
                strA00 = null;
            } else if (strA00 != null) {
                audienceTypeA03 = AudienceType.A04;
            } else {
                audienceTypeA03 = AudienceType.A03;
                strA00 = QJC.A00(202);
            }
            return 02y.A00(audienceTypeA03, strA00);
        }
        csz.A0x("viewDataModel");
        throw 0S4.createAndThrow();
    }

    private final void A09() {
        Window window;
        View decorView;
        A0G(48);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            decorView.requestApplyInsets();
        }
        LithoView lithoView = this.A07;
        if (lithoView != null) {
            lithoView.requestApplyInsets();
        }
    }

    private final void A0A() {
        XeU xeU = (XeU) this.A1I.getAndSet(null);
        if (xeU != null) {
            xeU.A06((XeU) null);
        }
    }

    private final void A0B() {
        MYD myd = this.A15;
        GwK gwK = myd.A01;
        myd.A01 = null;
        myd.A00 = null;
        if (gwK != null) {
            gwK.A00();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    private final void A0C() throws 0S4 {
        if (this.A0K == MAq.SOCIAL_MESSENGER) {
            NotesSettingsCreationController notesSettingsCreationController = this.A0J;
            if (notesSettingsCreationController == null) {
                AbstractC1600L6t.A17();
                throw 0S4.createAndThrow();
            }
            NotesAudienceControlType notesAudienceControlTypeA01 = NotesSettingsCreationController.A01(notesSettingsCreationController);
            0MK r6 = this.A0z.A00;
            Rnc rnc = (Rnc) r6.get();
            FbUserSession fbUserSession = this.A06;
            if (fbUserSession == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            R4O r4o = R4O.A02;
            AudienceType audienceTypeA02 = rnc.A02(fbUserSession, r4o);
            Rnc rnc2 = (Rnc) r6.get();
            FbUserSession fbUserSession2 = this.A06;
            if (fbUserSession2 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            String strA03 = rnc2.A03(fbUserSession2, r4o);
            if (strA03 == null || audienceTypeA02 != AudienceType.A04) {
                strA03 = null;
            }
            if (notesAudienceControlTypeA01 != NotesAudienceControlType.CUSTOM || strA03 == null) {
                return;
            }
            this.A0U = strA03;
            Rnc rnc3 = (Rnc) r6.get();
            FbUserSession fbUserSession3 = this.A06;
            if (fbUserSession3 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            this.A0W = Rnc.A00(rnc3).DA3(Rnc.A01(fbUserSession3, r4o, "name"));
            Rnc rnc4 = (Rnc) r6.get();
            FbUserSession fbUserSession4 = this.A06;
            if (fbUserSession4 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            this.A0V = Rnc.A00(rnc4).DA3(Rnc.A01(fbUserSession4, r4o, "icon"));
            this.A0c = 1G9.A02(1Eu.A00, new NHX(this, strA03, null, 15), 1Ef.A01(1EX.A02()));
        }
    }

    private final void A0D() {
        C4318MKp c4318MKp = this.A0n;
        if (c4318MKp != null) {
            String str = c4318MKp.A01;
            Function0 function0 = c4318MKp.A02;
            if (str != null) {
                4ax r2 = (4ax) function0.invoke();
                MsgrNoteEntryPoint msgrNoteEntryPoint = c4318MKp.A00;
                csz.A0o(msgrNoteEntryPoint);
                if (r2.A01 == null) {
                    r2.A01 = str;
                    r2.A00 = msgrNoteEntryPoint;
                }
            } else {
                4ax r7 = (4ax) function0.invoke();
                4ax.A09(c4318MKp.A00, (NoteTypeEnum) null, r7, (Long) null, 0, false, true);
                c4318MKp.A01 = r7.A01;
            }
            this.A0S = c4318MKp.A01;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    private final void A0E() throws 0S4 {
        QJa qJaA1D;
        if (this.A0r) {
            return;
        }
        if (!this.A0g || this.A0t) {
            this.A0r = true;
            A0D();
            C4621MWv c4621MWv = (C4621MWv) this.A1B.getValue();
            if (this.A06 == null) {
                csz.A0x("fbUserSession");
            } else {
                AbstractC1602L6v.A0n(c4621MWv.A00).markerStart(91363306);
                4aA.A03((MHC) null, (MHY) null, (2lG) null, this.A03, this.A04, 2bM.A0s, 2bQ.A0X, AbstractC1601L6u.A0e(this), (Long) null, (Long) null, (Long) null);
                MAq mAq = this.A0K;
                MAq mAq2 = MAq.SOCIAL_MESSENGER;
                boolean z = mAq != mAq2 && this.A0B == null;
                this.A1C.getValue();
                if (this.A06 == null) {
                    csz.A0x("fbUserSession");
                } else if (18k.A1Y(1B2.A06(), 72339876474261924L) || z) {
                    NotesCreationScreenInfoManager notesCreationScreenInfoManager = this.A0M;
                    if (notesCreationScreenInfoManager != null) {
                        if (this.A0K == mAq2) {
                            qJaA1D = QJa.A00;
                        } else {
                            List listA02 = ((NotesNuxController) this.A1D.getValue()).A02(EnumC4071MAr.Creation);
                            EnumC4131MDa enumC4131MDa = EnumC4131MDa.MENTIONS;
                            C2524Lds c2524Lds = this.A0D;
                            if (c2524Lds == null) {
                                AbstractC1600L6t.A1E();
                            } else {
                                qJaA1D = QJb.A1D(18r.A0L(new EnumC4131MDa[]{enumC4131MDa, c2524Lds.A07 ? EnumC4131MDa.MOOD : null}), listA02);
                            }
                        }
                        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
                        NII nii = new NII(this, null, 5);
                        C1617L7k c1617L7kA04 = C1617L7k.A04(this, 168);
                        5Jf r0 = notesCreationScreenInfoManager.A00;
                        if (r0 != null) {
                            r0.AUe((CancellationException) null);
                        }
                        notesCreationScreenInfoManager.A00 = 1G9.A04(new NotesCreationScreenInfoManager$fetch$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, c1617L7kA04), new NI8(notesCreationScreenInfoManager, qJaA1D, nii, null, 2), lifecycleScope);
                        return;
                    }
                    AbstractC1600L6t.A18();
                } else {
                    C2524Lds c2524Lds2 = this.A0D;
                    if (c2524Lds2 != null) {
                        A0K(C2524Lds.A03(c2524Lds2, null, null, null, null, null, 49151, false, false, false, A0g(this)), this);
                        return;
                    }
                    AbstractC1600L6t.A1E();
                }
            }
            throw 0S4.createAndThrow();
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001f  */
    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    private final void A0F() {
        boolean z;
        boolean z2;
        Function1 function1 = this.A0a;
        if (function1 != null) {
            boolean z3 = this.A0g;
            boolean z4 = this.A0t;
            boolean zIsResumed = isResumed();
            C2524Lds c2524Lds = this.A0D;
            if (c2524Lds != null) {
                z = c2524Lds.A0A;
            }
            if (z3 && z4 && zIsResumed) {
                z2 = z;
            }
            if (this.A0s != z2) {
                this.A0s = z2;
                18l.A1V(z2, function1);
            }
        }
    }

    private final void A0G(int i) {
        FragmentActivity activity;
        Window window;
        if (this.A0g || (activity = getActivity()) == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(i);
    }

    public static final void A0H(AudienceSelection audienceSelection, NotesCreationFragment notesCreationFragment) {
        ArrayList arrayListA0z;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0M;
        if (notesCreationScreenInfoManager == null) {
            AbstractC1600L6t.A18();
        } else {
            notesCreationScreenInfoManager.A03();
            Rnc rnc = (Rnc) 19I.A0F(notesCreationFragment.A0z);
            FbUserSession fbUserSession = notesCreationFragment.A06;
            if (fbUserSession == null) {
                18k.A1I();
            } else {
                rnc.A04(fbUserSession, audienceSelection, R4O.A02);
                List list = audienceSelection.A05;
                if (list != null) {
                    arrayListA0z = 001.A0z();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        HqC.A1W(001.A0n(it), arrayListA0z);
                    }
                } else {
                    arrayListA0z = null;
                }
                notesCreationFragment.A0q = arrayListA0z;
                AudienceType audienceType = audienceSelection.A00;
                String str = audienceSelection.A04;
                if (str == null || audienceType != AudienceType.A04) {
                    str = null;
                }
                notesCreationFragment.A0U = str;
                notesCreationFragment.A0W = audienceSelection.A02;
                notesCreationFragment.A0V = audienceSelection.A03;
                notesCreationFragment.A0c = null;
                C5054Mg8 c5054Mg8 = C5054Mg8.A00;
                Context context = notesCreationFragment.A00;
                if (context == null) {
                    AbstractC1600L6t.A1A();
                } else {
                    NotesSettingsCreationController notesSettingsCreationController = notesCreationFragment.A0J;
                    if (notesSettingsCreationController == null) {
                        AbstractC1600L6t.A17();
                    } else {
                        NotesAudienceControlType notesAudienceControlType = c5054Mg8.A00(context, audienceType, notesSettingsCreationController).A00;
                        NIB.A03(notesAudienceControlType, notesCreationFragment, LifecycleOwnerKt.getLifecycleScope(notesCreationFragment), 67);
                        C2524Lds c2524Lds = notesCreationFragment.A0D;
                        if (c2524Lds != null) {
                            A0J(A04(c2524Lds, c2524Lds.A02, notesAudienceControlType, notesCreationFragment), notesCreationFragment);
                            A0S(notesCreationFragment);
                            return;
                        }
                        AbstractC1600L6t.A1E();
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    private final void A0I(C2524Lds c2524Lds) {
        Window window;
        View decorView;
        boolean zA0f = A0f(this);
        A0A();
        A0B();
        A0K(c2524Lds, this);
        if (zA0f) {
            FragmentActivity activity = getActivity();
            if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                decorView.requestApplyInsets();
            }
            LithoView lithoView = this.A07;
            if (lithoView != null) {
                lithoView.requestApplyInsets();
            }
        }
    }

    public static final void A0J(C2524Lds c2524Lds, NotesCreationFragment notesCreationFragment) {
        A0K(c2524Lds, notesCreationFragment);
        QSE qse = notesCreationFragment.A09;
        if (qse == null || !notesCreationFragment.A0h) {
            return;
        }
        02y r0 = notesCreationFragment.A08();
        AudienceType audienceType = (AudienceType) r0.first;
        String str = (String) r0.second;
        QmS qmSA02 = A02(notesCreationFragment);
        boolean z = qmSA02.A09;
        qse.A0A(new QmS(audienceType, qmSA02.A00, qmSA02.A01, qmSA02.A03, qmSA02.A04, str, (String) null, z, true, true, false, false));
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00cf  */
    public static final void A0K(C2524Lds c2524Lds, NotesCreationFragment notesCreationFragment) {
        boolean z;
        InterfaceC6726NSu interfaceC6726NSu;
        boolean zA0f = A0f(notesCreationFragment);
        boolean z2 = c2524Lds.A0A;
        if (z2 && notesCreationFragment.A15.A00 == null) {
            A0Z(notesCreationFragment);
        }
        notesCreationFragment.A0D = c2524Lds;
        if (!zA0f && A0f(notesCreationFragment)) {
            notesCreationFragment.A09();
        }
        notesCreationFragment.A0F();
        if (notesCreationFragment.A0L == null) {
            notesCreationFragment.A0d(true);
        }
        C5423Mpe c5423Mpe = notesCreationFragment.A0L;
        if (c5423Mpe == null) {
            csz.A0x("textWatcher");
        } else {
            c5423Mpe.A01 = new C4710MaM(c2524Lds, notesCreationFragment);
            C5822Mw6 c5822Mw6 = new C5822Mw6(c2524Lds, notesCreationFragment);
            LithoView lithoView = notesCreationFragment.A07;
            if (lithoView == null) {
                Fv3.A18();
            } else {
                FbUserSession fbUserSession = notesCreationFragment.A06;
                if (fbUserSession == null) {
                    18k.A1I();
                } else {
                    MigColorScheme migColorSchemeA0H = 18m.A0H();
                    LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(notesCreationFragment);
                    MusicData musicData = notesCreationFragment.A0G;
                    LyricsEntry lyricsEntry = notesCreationFragment.A0E;
                    GIFMetadata gIFMetadata = notesCreationFragment.A0A;
                    List list = notesCreationFragment.A0Y;
                    boolean z3 = notesCreationFragment.A0i;
                    String str = notesCreationFragment.A0T;
                    if (str == null) {
                        str = "";
                    }
                    MsgrNoteEntryPoint msgrNoteEntryPoint = notesCreationFragment.A05;
                    if (msgrNoteEntryPoint == null) {
                        csz.A0x("entrypoint");
                    } else {
                        MsgrNoteEntryPoint msgrNoteEntryPoint2 = MsgrNoteEntryPoint.A08;
                        String str2 = msgrNoteEntryPoint == msgrNoteEntryPoint2 ? str : null;
                        1Pz r12 = notesCreationFragment.A14;
                        C5412MpT c5412MpT = (C5412MpT) notesCreationFragment.A1H.getValue();
                        C5423Mpe c5423Mpe2 = notesCreationFragment.A0L;
                        if (c5423Mpe2 == null) {
                            csz.A0x("textWatcher");
                        } else {
                            4aA r6 = AbstractC1601L6u.A0e(notesCreationFragment);
                            MsgrNoteEntryPoint msgrNoteEntryPoint3 = notesCreationFragment.A05;
                            if (msgrNoteEntryPoint3 != null) {
                                boolean zA1W = 001.A1W(msgrNoteEntryPoint3, MsgrNoteEntryPoint.A03);
                                boolean zA1W2 = 001.A1W(msgrNoteEntryPoint3, msgrNoteEntryPoint2);
                                8eU r0 = notesCreationFragment.A04;
                                2lG r1 = notesCreationFragment.A03;
                                if (z2) {
                                    z = notesCreationFragment.A15.A00 == EnumC4070MAp.QUICK;
                                }
                                GwK gwK = notesCreationFragment.A15.A01;
                                AtomicReference atomicReference = notesCreationFragment.A1I;
                                QSE qse = notesCreationFragment.A09;
                                C3415Lsh c3415Lsh = null;
                                if (qse != null && notesCreationFragment.A0h && (interfaceC6726NSu = notesCreationFragment.A08) != null) {
                                    02y r2 = notesCreationFragment.A08();
                                    AudienceType audienceType = (AudienceType) r2.first;
                                    String str3 = (String) r2.second;
                                    QJa qJa = (List) ResourceCoroutineExtKt.A01((55j) qse.A0F.getValue());
                                    if (qJa == null) {
                                        qJa = QJa.A00;
                                    }
                                    if (!(qJa instanceof Collection) || !qJa.isEmpty()) {
                                        Iterator it = qJa.iterator();
                                        while (it.hasNext()) {
                                            if (Rf6.A00((AudiencePickerRow) it.next(), audienceType, str3)) {
                                                L8W l8wA03 = L8W.A03(notesCreationFragment, 157);
                                                C6616NOn c6616NOnA02 = C6616NOn.A02(interfaceC6726NSu, notesCreationFragment, 135);
                                                c3415Lsh = new C3415Lsh(audienceType, notesCreationFragment.A0O, str3, qJa, C1664L9f.A03(qse, c6616NOnA02, 28), C1664L9f.A03(qse, l8wA03, 29), L8U.A00(qse, c6616NOnA02, notesCreationFragment, l8wA03, 32), true);
                                                break;
                                            }
                                        }
                                    }
                                }
                                csz.A0o(migColorSchemeA0H);
                                csz.A0l(list);
                                Dhi.A19(r12, c5412MpT);
                                csz.A0q(r6, 17);
                                csz.A0q(atomicReference, 24);
                                C3619Lw0 c3619Lw0 = new C3619Lw0();
                                c3619Lw0.A07 = fbUserSession;
                                c3619Lw0.A0A = migColorSchemeA0H;
                                c3619Lw0.A04 = lifecycleScope;
                                c3619Lw0.A0G = c5822Mw6;
                                c3619Lw0.A0D = c2524Lds;
                                c3619Lw0.A0F = musicData;
                                c3619Lw0.A0E = lyricsEntry;
                                c3619Lw0.A0B = gIFMetadata;
                                c3619Lw0.A0K = list;
                                c3619Lw0.A0N = z3;
                                c3619Lw0.A01 = NoteLimit.raise(c5412MpT, 60);
                                c3619Lw0.A0J = str;
                                c3619Lw0.A0I = str2;
                                c3619Lw0.A09 = r12;
                                c3619Lw0.A02 = c5412MpT;
                                c3619Lw0.A03 = c5423Mpe2;
                                c3619Lw0.A0O = zA1W;
                                c3619Lw0.A0C = r6;
                                c3619Lw0.A00 = 1.0f;
                                c3619Lw0.A0M = zA1W2;
                                c3619Lw0.A06 = r0;
                                c3619Lw0.A05 = r1;
                                c3619Lw0.A0P = z;
                                c3619Lw0.A0H = gwK;
                                c3619Lw0.A0L = atomicReference;
                                c3619Lw0.A08 = c3415Lsh;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView.A12(c3619Lw0);
                                A0b(notesCreationFragment);
                                return;
                            }
                            csz.A0x("entrypoint");
                        }
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0053  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x006e  */
    public static final void A0L(LyricsEntry lyricsEntry, MusicData musicData, NotesCreationFragment notesCreationFragment, long j) {
        C5423Mpe c5423Mpe;
        C2524Lds c2524Lds;
        String str;
        boolean zAreEqual = csz.areEqual(notesCreationFragment.A0E, lyricsEntry);
        notesCreationFragment.A0G = musicData;
        notesCreationFragment.A0Q = Long.valueOf(j);
        notesCreationFragment.A0E = lyricsEntry;
        String strA07 = null;
        notesCreationFragment.A0A = null;
        if (zAreEqual) {
            c5423Mpe = notesCreationFragment.A0L;
            if (c5423Mpe == null) {
                csz.A0x("textWatcher");
            } else {
                c5423Mpe.A05 = false;
                C5423Mpe.A00(c5423Mpe.A00, c5423Mpe);
                c2524Lds = notesCreationFragment.A0D;
                if (c2524Lds != null) {
                    A0K(C2524Lds.A03(c2524Lds, null, null, null, null, null, 64511, false, false, false, false), notesCreationFragment);
                    return;
                }
                AbstractC1600L6t.A1E();
            }
        } else {
            A0O(notesCreationFragment);
            LithoView lithoView = notesCreationFragment.A07;
            if (lithoView == null) {
                csz.A0x("lithoView");
            } else {
                APp.A0B(lithoView.A0B, notesCreationFragment.A14, "");
                if (lyricsEntry != null && (str = lyricsEntry.A02) != null) {
                    strA07 = 2aC.A07(str, 300);
                }
                notesCreationFragment.A0T = strA07;
                if (lyricsEntry == null) {
                    c5423Mpe = notesCreationFragment.A0L;
                    if (c5423Mpe == null) {
                        csz.A0x("textWatcher");
                    } else {
                        c5423Mpe.A05 = false;
                        C5423Mpe.A00(c5423Mpe.A00, c5423Mpe);
                        c2524Lds = notesCreationFragment.A0D;
                        if (c2524Lds != null) {
                            A0K(C2524Lds.A03(c2524Lds, null, null, null, null, null, 64511, false, false, false, false), notesCreationFragment);
                            return;
                        }
                        AbstractC1600L6t.A1E();
                    }
                } else {
                    InputMethodManager inputMethodManager = notesCreationFragment.A02;
                    if (inputMethodManager == null) {
                        AbstractC1600L6t.A1G();
                    } else {
                        LithoView lithoView2 = notesCreationFragment.A07;
                        if (lithoView2 == null) {
                            csz.A0x("lithoView");
                        } else {
                            Fv7.A19(lithoView2, inputMethodManager);
                            c5423Mpe = notesCreationFragment.A0L;
                            if (c5423Mpe == null) {
                                csz.A0x("textWatcher");
                            } else {
                                c5423Mpe.A05 = false;
                                C5423Mpe.A00(c5423Mpe.A00, c5423Mpe);
                                c2524Lds = notesCreationFragment.A0D;
                                if (c2524Lds != null) {
                                    A0K(C2524Lds.A03(c2524Lds, null, null, null, null, null, 64511, false, false, false, false), notesCreationFragment);
                                    return;
                                }
                                AbstractC1600L6t.A1E();
                            }
                        }
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A0M(NotesCreationFragment notesCreationFragment) throws 0S4 {
        FbUserSession fbUserSession = notesCreationFragment.A06;
        if (fbUserSession == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        b1N b1n = (b1N) 1DJ.A06(fbUserSession, 115861);
        FbUserSessionImpl fbUserSessionImpl = notesCreationFragment.A06;
        if (fbUserSessionImpl == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        String str = fbUserSessionImpl.A02;
        ReentrantReadWriteLock.ReadLock lock = b1n.A01.readLock();
        lock.lock();
        try {
            NotePrompt notePrompt = (NotePrompt) b1n.A00.get(str);
            lock.unlock();
            if (notePrompt != null) {
                notesCreationFragment.A17.getValue();
                Context context = notesCreationFragment.A00;
                if (context == null) {
                    AbstractC1600L6t.A1A();
                    throw 0S4.createAndThrow();
                }
                HvU hvUA03 = 7lj.A03(context, 18m.A0H());
                hvUA03.A0L(2132033236);
                hvUA03.A03(2132033235);
                hvUA03.A0F(DialogInterfaceOnClickListenerC5381MnR.A00, 2132033298);
                hvUA03.A0G(new DialogInterfaceOnClickListenerC5366MnC(notesCreationFragment, notePrompt, 2), 2132033202);
                Fv4.A12(hvUA03);
            } else {
                A0a(notesCreationFragment);
            }
            4aA r8 = AbstractC1601L6u.A0e(notesCreationFragment);
            2bM r7 = 2bM.A0s;
            8eU r6 = notesCreationFragment.A04;
            2lG r4 = 2lG.A0A;
            FbUserSessionImpl fbUserSessionImpl2 = notesCreationFragment.A06;
            if (fbUserSessionImpl2 == null) {
                csz.A0x("fbUserSession");
                throw 0S4.createAndThrow();
            }
            4aA.A05(r4, notesCreationFragment.A03, r6, r7, r8, 18l.A0Z(fbUserSessionImpl2.A00), notesCreationFragment.A0P, (Long) null, (Long) null);
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    public static final void A0N(NotesCreationFragment notesCreationFragment) {
        notesCreationFragment.A0G = null;
        notesCreationFragment.A0A = null;
        notesCreationFragment.A0Y = QJa.A00;
        if (notesCreationFragment.A0E != null) {
            notesCreationFragment.A0E = null;
            notesCreationFragment.A0T = "";
        }
        notesCreationFragment.A0Q = null;
        if (notesCreationFragment.A0i) {
            notesCreationFragment.A0i = false;
            notesCreationFragment.A0d(true);
        }
        C5423Mpe c5423Mpe = notesCreationFragment.A0L;
        if (c5423Mpe == null) {
            csz.A0x("textWatcher");
            throw 0S4.createAndThrow();
        }
        c5423Mpe.A05 = true;
        C5423Mpe.A00(c5423Mpe.A00, c5423Mpe);
        C2524Lds c2524Lds = notesCreationFragment.A0D;
        if (c2524Lds == null) {
            csz.A0x("viewDataModel");
            throw 0S4.createAndThrow();
        }
        notesCreationFragment.A0I(C2524Lds.A03(c2524Lds, null, null, null, null, null, 48895, false, false, false, A0f(notesCreationFragment) ? notesCreationFragment.A0f : c2524Lds.A08));
    }

    public static final void A0O(NotesCreationFragment notesCreationFragment) {
        NotesMentionsController notesMentionsController = notesCreationFragment.A0C;
        if (notesMentionsController == null) {
            csz.A0x("mentionsController");
            throw 0S4.createAndThrow();
        }
        List list = notesMentionsController.A03;
        if (list.isEmpty()) {
            return;
        }
        list.clear();
        C5423Mpe c5423Mpe = notesCreationFragment.A0L;
        if (c5423Mpe == null) {
            csz.A0x("textWatcher");
            throw 0S4.createAndThrow();
        }
        QJa qJa = QJa.A00;
        List list2 = c5423Mpe.A0E;
        list2.clear();
        list2.addAll(qJa);
        c5423Mpe.A02 = null;
        C4710MaM c4710MaM = c5423Mpe.A01;
        if (c4710MaM != null) {
            c4710MaM.A00();
        }
        List list3 = ((C5412MpT) notesCreationFragment.A1H.getValue()).A00;
        list3.clear();
        list3.addAll(qJa);
    }

    public static final void A0P(NotesCreationFragment notesCreationFragment) {
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0M;
        if (notesCreationScreenInfoManager == null) {
            AbstractC1600L6t.A18();
        } else {
            notesCreationScreenInfoManager.A03();
            Rnc rnc = (Rnc) 19I.A0F(notesCreationFragment.A0z);
            FbUserSession fbUserSession = notesCreationFragment.A06;
            if (fbUserSession == null) {
                18k.A1I();
            } else {
                rnc.A04(fbUserSession, (AudienceSelection) null, R4O.A02);
                notesCreationFragment.A0W = null;
                notesCreationFragment.A0V = null;
                notesCreationFragment.A0q = null;
                notesCreationFragment.A0U = null;
                notesCreationFragment.A0c = null;
                C4644MXs c4644MXs = notesCreationFragment.A16;
                c4644MXs.A00++;
                c4644MXs.A01 = AbstractC1602L6v.A18(c4644MXs.A01);
                L8I.A0T(notesCreationFragment, LifecycleOwnerKt.getLifecycleScope(notesCreationFragment), 68);
                C2524Lds c2524Lds = notesCreationFragment.A0D;
                if (c2524Lds != null) {
                    A0J(A04(c2524Lds, c2524Lds.A02, NotesAudienceControlType.FRIENDS, notesCreationFragment), notesCreationFragment);
                    return;
                }
                AbstractC1600L6t.A1E();
            }
        }
        throw 0S4.createAndThrow();
    }

    public static final void A0Q(NotesCreationFragment notesCreationFragment) {
        if (notesCreationFragment.A15.A00 == null) {
            LithoView lithoView = notesCreationFragment.A07;
            if (lithoView == null) {
                Fv3.A18();
                throw 0S4.createAndThrow();
            }
            APp.A09(lithoView.A0B, notesCreationFragment.A14);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A0R(NotesCreationFragment notesCreationFragment) throws 0S4 {
        4qu r5 = (4qu) 19I.A0F(notesCreationFragment.A13);
        Context contextRequireContext = notesCreationFragment.requireContext();
        FbUserSession fbUserSession = notesCreationFragment.A06;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        62z r1 = 62z.A02;
        LifecycleOwner viewLifecycleOwner = notesCreationFragment.getViewLifecycleOwner();
        C1617L7k c1617L7kA04 = C1617L7k.A04(notesCreationFragment, 169);
        4qu.A02(contextRequireContext, viewLifecycleOwner, r5, r1.zeroFeatureKey, L75.A04(126), c1617L7kA04, r5.A06(fbUserSession, r1));
    }

    public static final void A0S(NotesCreationFragment notesCreationFragment) {
        if (!notesCreationFragment.A0h) {
            L8I.A0S(notesCreationFragment, new NotesCreationFragment$getNoteSettingsAndUpdateComponent$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, notesCreationFragment), LifecycleOwnerKt.getLifecycleScope(notesCreationFragment), 69);
            return;
        }
        C4644MXs c4644MXs = notesCreationFragment.A16;
        LifecycleCoroutineScope lifecycleCoroutineScopeA09 = Fv4.A09(notesCreationFragment);
        C6438NGg c6438NGg = new C6438NGg(notesCreationFragment, null, 4);
        L8W l8wA03 = L8W.A03(notesCreationFragment, 158);
        L8W l8wA04 = L8W.A03(notesCreationFragment, 159);
        c4644MXs.A00++;
        c4644MXs.A01 = AbstractC1602L6v.A18(c4644MXs.A01);
        c4644MXs.A01 = 1G9.A05(new C6449NHw(c4644MXs, null, c6438NGg, l8wA03, l8wA04, c4644MXs.A00), lifecycleCoroutineScopeA09);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A0T(NotesCreationFragment notesCreationFragment) throws 0S4 {
        FragmentActivity activity;
        Window window;
        View decorView;
        LithoView lithoView = notesCreationFragment.A07;
        if (lithoView == null || notesCreationFragment.A02 == null) {
            return;
        }
        IBinder windowToken = lithoView.getWindowToken();
        if (windowToken == null && ((activity = notesCreationFragment.getActivity()) == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null || (windowToken = decorView.getWindowToken()) == null)) {
            return;
        }
        InputMethodManager inputMethodManager = notesCreationFragment.A02;
        if (inputMethodManager == null) {
            AbstractC1600L6t.A1G();
            throw 0S4.createAndThrow();
        }
        inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        notesCreationFragment.A0u = false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A0U(NotesCreationFragment notesCreationFragment) throws 0S4 {
        String str = notesCreationFragment.A0T;
        if ((str != null && str.length() != 0) || notesCreationFragment.A0G != null || notesCreationFragment.A0A != null) {
            notesCreationFragment.A17.getValue();
            LithoView lithoView = notesCreationFragment.A07;
            if (lithoView == null) {
                Fv3.A18();
                throw 0S4.createAndThrow();
            }
            HvU hvUA03 = 7lj.A03(18l.A08(lithoView), 18m.A0H());
            hvUA03.A0L(2132040046);
            hvUA03.A03(2132033300);
            hvUA03.A0F(new DialogInterfaceOnClickListenerC5390Mna(notesCreationFragment, 10), 2132033298);
            DialogInterfaceOnClickListenerC5390Mna.A00(hvUA03, notesCreationFragment, 11, 2132033299);
            Fv4.A12(hvUA03);
            notesCreationFragment.getParentFragmentManager().A1T("cancel_result_key", 001.A06());
        }
        0V3 r4 = notesCreationFragment.A1A;
        4aA r3 = (4aA) r4.getValue();
        8iT r2 = (8iT) 18k.A0n(r3.A00);
        1Dn r1 = 8iT.A02;
        NotesAudienceControlType notesAudienceControlTypeA03 = r2.A03(false, true);
        4aA.A00(r3);
        4ax.A08((MsgrNoteEntryPoint) null, (NoteTypeEnum) null, 4aA.A00(r3), false, (Long) null, (Long) null, (String) null, 1, 0, 4ax.A00(notesAudienceControlTypeA03), Integer.MIN_VALUE, Integer.MIN_VALUE, false);
        AbstractC1602L6v.A0n(((C4621MWv) notesCreationFragment.A1B.getValue()).A00).markerEnd(91363306, (short) 4);
        4aA r10 = (4aA) r4.getValue();
        2bM r9 = 2bM.A0t;
        8eU r8 = notesCreationFragment.A04;
        2lG r6 = 2lG.A0U;
        FbUserSessionImpl fbUserSessionImpl = notesCreationFragment.A06;
        if (fbUserSessionImpl == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        Long lA0Z = 18l.A0Z(fbUserSessionImpl.A00);
        MusicData musicData = notesCreationFragment.A0G;
        4aA.A05(r6, notesCreationFragment.A03, r8, r9, r10, lA0Z, (Long) null, musicData != null ? Long.valueOf(musicData.A01) : null, (Long) null);
        A0c(notesCreationFragment, A0f(notesCreationFragment));
        notesCreationFragment.getParentFragmentManager().A1T("cancel_result_key", 001.A06());
    }

    public static final void A0V(NotesCreationFragment notesCreationFragment) {
        InputMethodManager inputMethodManager = notesCreationFragment.A02;
        if (inputMethodManager == null) {
            AbstractC1600L6t.A1G();
        } else {
            LithoView lithoView = notesCreationFragment.A07;
            if (lithoView != null) {
                Fv7.A19(lithoView, inputMethodManager);
                ((Executor) 195.A02(16417)).execute(new RunnableC6265N8s(notesCreationFragment));
                return;
            }
            Fv3.A18();
        }
        throw 0S4.createAndThrow();
    }

    public static final void A0W(NotesCreationFragment notesCreationFragment) {
        InputMethodManager inputMethodManager = notesCreationFragment.A02;
        if (inputMethodManager == null) {
            AbstractC1600L6t.A1G();
        } else {
            LithoView lithoView = notesCreationFragment.A07;
            if (lithoView != null) {
                Fv7.A19(lithoView, inputMethodManager);
                Serializable serializable = notesCreationFragment.A04;
                Serializable serializable2 = notesCreationFragment.A03;
                1cg r0 = BaseMigBottomSheetDialogFragment.A00;
                6Do r7 = new 6Do(4);
                L75 l75A04 = L75.A04(137);
                MusicPickerBottomSheetFragment musicPickerBottomSheetFragment = new MusicPickerBottomSheetFragment();
                Bundle bundleA06 = 001.A06();
                bundleA06.putLong("arg_snippet_duration_ms", 30000L);
                bundleA06.putSerializable("arg_original_entrypoint", serializable);
                bundleA06.putSerializable("arg_action_context_button_entrypoint", serializable2);
                bundleA06.putInt("arg_product", 1);
                musicPickerBottomSheetFragment.setArguments(bundleA06);
                musicPickerBottomSheetFragment.A08 = r7;
                musicPickerBottomSheetFragment.A07 = l75A04;
                ((Executor) 195.A02(16417)).execute(new NAX(musicPickerBottomSheetFragment, notesCreationFragment));
                return;
            }
            Fv3.A18();
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A0X(NotesCreationFragment notesCreationFragment) throws 0S4 {
        C2524Lds c2524Lds = notesCreationFragment.A0D;
        if (c2524Lds == null) {
            AbstractC1600L6t.A1E();
        } else {
            A0K(C2524Lds.A03(c2524Lds, null, null, null, null, null, 49151, false, false, false, false), notesCreationFragment);
            NotesSettingsCreationController notesSettingsCreationController = notesCreationFragment.A0J;
            if (notesSettingsCreationController != null) {
                notesSettingsCreationController.A09(notesCreationFragment.A03, notesCreationFragment.A04, null, notesCreationFragment.A0P, false);
                return;
            }
            AbstractC1600L6t.A17();
        }
        throw 0S4.createAndThrow();
    }

    public static final void A0Y(NotesCreationFragment notesCreationFragment) {
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0M;
        if (notesCreationScreenInfoManager == null) {
            AbstractC1600L6t.A18();
        } else {
            notesCreationScreenInfoManager.A03();
            LithoView lithoView = notesCreationFragment.A07;
            if (lithoView != null) {
                APp.A08(lithoView.A0B, notesCreationFragment.A14);
                return;
            }
            Fv3.A18();
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    public static final void A0Z(NotesCreationFragment notesCreationFragment) throws 0S4 {
        EnumC4070MAp enumC4070MAp;
        MYD myd = notesCreationFragment.A15;
        C6559NMh c6559NMhA02 = C6559NMh.A02(notesCreationFragment, 11);
        if (myd.A00 == null) {
            if (Build.VERSION.SDK_INT < 30) {
                enumC4070MAp = EnumC4070MAp.LEGACY;
            } else {
                if (notesCreationFragment.A06 == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                if (18k.A1Y(1B2.A09(), 36321383076414302L)) {
                    enumC4070MAp = EnumC4070MAp.QUICK;
                } else {
                    enumC4070MAp = EnumC4070MAp.LEGACY;
                }
            }
            Xbk xbk = (Xbk) myd.A02.invoke(enumC4070MAp);
            myd.A00 = enumC4070MAp;
            csz.A0n(xbk);
            GwK gwK = new GwK();
            gwK.A00 = xbk;
            gwK.A03 = c6559NMhA02;
            gwK.A02 = 0Rv.A00;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            myd.A01 = gwK;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    public static final void A0a(NotesCreationFragment notesCreationFragment) {
        C2524Lds c2524Lds;
        notesCreationFragment.A0i = true;
        NotesMentionsController notesMentionsController = notesCreationFragment.A0C;
        if (notesMentionsController == null) {
            csz.A0x("mentionsController");
        } else if (ANR.A1Y(notesMentionsController.A03)) {
            A0O(notesCreationFragment);
            LithoView lithoView = notesCreationFragment.A07;
            if (lithoView == null) {
                Fv3.A18();
            } else {
                APp.A0B(lithoView.A0B, notesCreationFragment.A14, "");
                notesCreationFragment.A0d(false);
                c2524Lds = notesCreationFragment.A0D;
                if (c2524Lds == null) {
                    notesCreationFragment.A0I(C2524Lds.A03(c2524Lds, null, null, null, null, null, 63727, false, false, false, false));
                    A0Q(notesCreationFragment);
                    return;
                }
                AbstractC1600L6t.A1E();
            }
        } else {
            notesCreationFragment.A0d(false);
            c2524Lds = notesCreationFragment.A0D;
            if (c2524Lds == null) {
                notesCreationFragment.A0I(C2524Lds.A03(c2524Lds, null, null, null, null, null, 63727, false, false, false, false));
                A0Q(notesCreationFragment);
                return;
            }
            AbstractC1600L6t.A1E();
        }
        throw 0S4.createAndThrow();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002b  */
    public static final void A0b(NotesCreationFragment notesCreationFragment) {
        boolean z;
        C2524Lds c2524Lds;
        String str;
        if (notesCreationFragment.A0t) {
            if (!notesCreationFragment.A0k && (((c2524Lds = notesCreationFragment.A0D) == null || !c2524Lds.A0A) && (((str = notesCreationFragment.A0T) == null || str.length() == 0) && notesCreationFragment.A0G == null && notesCreationFragment.A0A == null))) {
                z = notesCreationFragment.A0Y.isEmpty() ? false : true;
            }
            Function1 function1 = notesCreationFragment.A0b;
            if (function1 != null) {
                Boolean bool = notesCreationFragment.A0N;
                Boolean boolValueOf = Boolean.valueOf(z);
                if (boolValueOf.equals(bool)) {
                    return;
                }
                notesCreationFragment.A0N = boolValueOf;
                function1.invoke(boolValueOf);
            }
        }
    }

    public static final void A0c(NotesCreationFragment notesCreationFragment, boolean z) {
        4aA.A00(AbstractC1601L6u.A0e(notesCreationFragment)).A0E();
        if (notesCreationFragment.A0g) {
            A0T(notesCreationFragment);
            notesCreationFragment.A0A();
            notesCreationFragment.A0B();
            Function0 function0 = notesCreationFragment.A0Z;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        5KX r0 = notesCreationFragment.A0l;
        if (r0 == null) {
            csz.A0x("contentViewManager");
            throw 0S4.createAndThrow();
        }
        if (!r0.E4M()) {
            A0T(notesCreationFragment);
            return;
        }
        if (z) {
            notesCreationFragment.A0A();
            notesCreationFragment.A0B();
            notesCreationFragment.A0u = true;
            notesCreationFragment.A0G(16);
        } else {
            A0T(notesCreationFragment);
        }
        WeakReference weakReference = notesCreationFragment.A0X;
        View view = weakReference != null ? (View) weakReference.get() : null;
        5KX r1 = notesCreationFragment.A0l;
        if (r1 == null) {
            csz.A0x("contentViewManager");
            throw 0S4.createAndThrow();
        }
        r1.FUk("NotesCreationFragment");
        String str = notesCreationFragment.A0R;
        if (view != null && str != null && view.isAttachedToWindow() && view.isShown() && str.equals(7Bt.A0v(view.getContentDescription()))) {
            2Jt.A0B(view);
        }
        notesCreationFragment.A0X = null;
        notesCreationFragment.A0R = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    private final void A0d(boolean z) throws 0S4 {
        FbUserSession fbUserSession = this.A06;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        this.A0L = new C5423Mpe(LifecycleOwnerKt.getLifecycleScope(this), fbUserSession, z);
    }

    public static final boolean A0e(NotesCreationFragment notesCreationFragment) {
        return (!notesCreationFragment.A0g || notesCreationFragment.A0t) && notesCreationFragment.A0A == null && notesCreationFragment.A15.A00 == null;
    }

    public static final boolean A0f(NotesCreationFragment notesCreationFragment) {
        C2524Lds c2524Lds = notesCreationFragment.A0D;
        return c2524Lds != null && c2524Lds.A0A && notesCreationFragment.A15.A00 == EnumC4070MAp.QUICK;
    }

    public static final boolean A0g(NotesCreationFragment notesCreationFragment) {
        return !notesCreationFragment.A0v && A0e(notesCreationFragment);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:33:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:64:0x0145  */
    public void A1e(Bundle bundle) throws 0S4 {
        boolean z;
        MAq mAq;
        Parcelable.Creator creator;
        String string;
        Object next;
        this.A06 = Fv8.A0E(this);
        this.A00 = requireContext();
        190.A03(148268);
        FbUserSession fbUserSession = this.A06;
        if (fbUserSession == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        this.A0C = new NotesMentionsController(fbUserSession);
        FbUserSession fbUserSession2 = this.A06;
        if (fbUserSession2 == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        NotesRepository notesRepository = (NotesRepository) 1DJ.A06(fbUserSession2, 98896);
        FbUserSessionImpl fbUserSessionImpl = this.A06;
        if (fbUserSessionImpl == null) {
            csz.A0x("fbUserSession");
            throw 0S4.createAndThrow();
        }
        Note noteCQr = notesRepository.CQr(Skh.A1S(fbUserSessionImpl.A02));
        this.A0P = noteCQr != null ? Long.valueOf(noteCQr.A05) : null;
        Bundle bundle2 = ((Fragment) this).mArguments;
        Serializable serializable = bundle2 != null ? bundle2.getSerializable("entrypoint_key") : null;
        csz.A0t(serializable, "null cannot be cast to non-null type com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint");
        this.A05 = (MsgrNoteEntryPoint) serializable;
        Bundle bundle3 = ((Fragment) this).mArguments;
        this.A04 = (8eU) (bundle3 != null ? bundle3.getSerializable("original_entrypoint_key") : null);
        Bundle bundle4 = ((Fragment) this).mArguments;
        this.A03 = (2lG) (bundle4 != null ? bundle4.getSerializable("action_context_entrypoint_key") : null);
        this.A0S = 4aA.A00(AbstractC1601L6u.A0e(this)).A01;
        Bundle bundle5 = ((Fragment) this).mArguments;
        this.A0p = Boolean.valueOf(18m.A1V(bundle5 != null ? Boolean.valueOf(bundle5.getBoolean("is_moods_note_entrypoint_key")) : null, true));
        Bundle bundle6 = ((Fragment) this).mArguments;
        if (bundle6 != null) {
            z = bundle6.getBoolean("host_controls_visibility_key");
        }
        this.A0g = z;
        if (z) {
            String string2 = bundle != null ? bundle.getString("creation_session_id_key") : null;
            MsgrNoteEntryPoint msgrNoteEntryPoint = this.A05;
            if (msgrNoteEntryPoint == null) {
                csz.A0x("entrypoint");
                throw 0S4.createAndThrow();
            }
            C6559NMh c6559NMhA02 = C6559NMh.A02(this, 4);
            C4318MKp c4318MKp = new C4318MKp();
            c4318MKp.A00 = msgrNoteEntryPoint;
            c4318MKp.A02 = c6559NMhA02;
            c4318MKp.A01 = string2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0n = c4318MKp;
            this.A0S = string2;
        }
        Bundle bundle7 = ((Fragment) this).mArguments;
        this.A0v = bundle7 != null && bundle7.getBoolean("suppress_initial_text_focus_key");
        Bundle bundle8 = ((Fragment) this).mArguments;
        if (bundle8 == null || (string = bundle8.getString(18j.A00(218))) == null) {
            mAq = MAq.STANDALONE;
        } else {
            Iterator it = MAq.A00.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC1601L6u.A1a((MAq) next, string));
            mAq = (MAq) next;
            if (mAq == null) {
                mAq = MAq.STANDALONE;
            }
        }
        this.A0K = mAq;
        Bundle bundle9 = ((Fragment) this).mArguments;
        if (bundle9 != null) {
            Parcelable parcelable = (Parcelable) 081.A01(bundle9, Parcelable.class, "copied_note_key");
            Object objA0z = AbstractC1601L6u.A0z(Note.class);
            if (!(objA0z instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0z) == null) {
                throw AbstractC1603L6w.A0i(Note.class);
            }
            Note note = (Parcelable) 0Da.A01(creator, parcelable, Note.class);
            if (note != null) {
                this.A0B = note;
            }
        }
        1G9.A06(new NotesCreationFragment$onFragmentCreate$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), NIB.A02(this, null, 66), LifecycleOwnerKt.getLifecycleScope(this));
        this.A1D.getValue();
        NotesNuxController.A00(this);
        0YG parentFragmentManager = getParentFragmentManager();
        String[] strArr = {"NotesPreferenceFragment", "share_with_audience_request_key"};
        int i = 0;
        do {
            parentFragmentManager.A1P(new C5478MqX(this, 6), this, strArr[i]);
            i++;
        } while (i < 2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final void A1j(boolean z) throws 0S4 {
        this.A0t = z;
        A0F();
        if (z && ((Fragment) this).mView != null) {
            A0D();
        }
        1ON r1 = this.A0m;
        if (r1 != null) {
            r1.EJN(z ? 0Rv.A00 : 0Rv.A01);
        }
        if (!z) {
            if (this.A0g) {
                A0T(this);
            }
        } else if (((Fragment) this).mView != null) {
            this.A0N = null;
            A0b(this);
            A0E();
            if (this.A0U != null) {
                A0C();
                5Oq r2 = this.A0c;
                if (r2 != null) {
                    NIB.A03(r2, this, LifecycleOwnerKt.getLifecycleScope(this), 64);
                }
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public boolean EPP() throws 0S4 {
        A0U(this);
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.NSM
    public void Esw(EnumC4131MDa enumC4131MDa, EnumC4072MAs enumC4072MAs) throws 0S4, 0Up {
        C2524Lds c2524Lds = this.A0D;
        if (c2524Lds == null) {
            AbstractC1600L6t.A1E();
            throw 0S4.createAndThrow();
        }
        A0K(C2524Lds.A03(c2524Lds, null, null, null, null, null, 49151, false, false, false, A0e(this)), this);
        if (enumC4072MAs == EnumC4072MAs.Primary) {
            switch (enumC4131MDa.ordinal()) {
                case 0:
                case TonePalette.NEUTRAL /* 1 */:
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                case 6:
                case 9:
                case 10:
                    return;
                case 3:
                    A0V(this);
                    return;
                case 4:
                    A0R(this);
                    return;
                case 5:
                    A0X(this);
                    return;
                case 7:
                    A0M(this);
                    return;
                case 8:
                    L8I.A0T(this, LifecycleOwnerKt.getLifecycleScope(this), 70);
                    A0S(this);
                    break;
                default:
                    throw 18k.A1A();
            }
        } else if (!A0e(this)) {
            return;
        }
        A0Q(this);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws 0S4 {
        int iA02 = 05s.A02(-1315222917);
        if (18m.A1V(this.A0p, true) && this.A15.A00 == null) {
            A0Z(this);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setRequestedOrientation(1);
        }
        A0G(16);
        this.A02 = HqF.A05(this);
        LithoView lithoViewA0K = Fv8.A0K(this);
        this.A07 = lithoViewA0K;
        20b r4 = ComponentTree.A05(lithoViewA0K.A0B);
        if (this.A0g) {
            1ON r0 = new 1ON(this.A0t ? 0Rv.A00 : 0Rv.A01);
            this.A0m = r0;
            r4.A07 = r0;
            boolean z = 04s.isAnimationDisabled;
            LithoView lithoView = this.A07;
            if (lithoView == null) {
                csz.A0x("lithoView");
                throw 0S4.createAndThrow();
            }
            09k r1 = 04s.A00(lithoView.A0B.A03.A01);
            r1.A03(false);
            r4.A01(r1.A00);
        } else {
            r4.A07 = new 4o0(this);
            r4.A02 = this;
        }
        LithoView lithoView2 = this.A07;
        if (lithoView2 == null) {
            csz.A0x("lithoView");
            throw 0S4.createAndThrow();
        }
        AbstractC1600L6t.A1S(r4, lithoView2);
        2Bt r2 = (2Bt) 195.A02(131097);
        LithoView lithoView3 = this.A07;
        if (lithoView3 == null) {
            csz.A0x("lithoView");
            throw 0S4.createAndThrow();
        }
        r2.A01(lithoView3, this, "notes_creation");
        LithoView lithoView4 = this.A07;
        if (lithoView4 == null) {
            csz.A0x("lithoView");
            throw 0S4.createAndThrow();
        }
        05s.A08(-939856445, iA02);
        return lithoView4;
    }

    public void onDestroy() {
        int iA02 = 05s.A02(1752720127);
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setRequestedOrientation(-1);
        }
        A0G(16);
        05s.A08(-730142811, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onDestroyView() throws 0S4 {
        Window window;
        View decorView;
        ViewTreeObserver viewTreeObserver;
        int iA02 = 05s.A02(759343422);
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.A01;
        if (onGlobalLayoutListener != null) {
            FragmentActivity activity = getActivity();
            if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null && (viewTreeObserver = decorView.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
            this.A01 = null;
        }
        boolean zA0f = A0f(this);
        if (this.A0u) {
            A0T(this);
        }
        A0A();
        A0B();
        1ON r1 = this.A0m;
        if (r1 != null) {
            r1.EJN(0Rv.A0C);
        }
        this.A0m = null;
        if (zA0f) {
            A0G(16);
        }
        A0F();
        this.A0X = null;
        this.A0R = null;
        5Jf r0 = this.A0e;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        this.A0e = null;
        5Jf r2 = this.A0d;
        if (r2 != null) {
            r2.AUe((CancellationException) null);
        }
        this.A0d = null;
        C4644MXs c4644MXs = this.A16;
        c4644MXs.A00++;
        c4644MXs.A01 = AbstractC1602L6v.A18(c4644MXs.A01);
        this.A08 = null;
        this.A09 = null;
        this.A0h = false;
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        05s.A08(-708871203, iA02);
    }

    public void onDetach() {
        int iA02 = 05s.A02(1676483400);
        this.A0b = null;
        this.A0a = null;
        super.onDetach();
        05s.A08(437218772, iA02);
    }

    public void onPause() {
        int iA02 = 05s.A02(-1167802178);
        super/*androidx.fragment.app.Fragment*/.onPause();
        if (A0f(this)) {
            A0G(16);
        }
        A0F();
        05s.A08(455907361, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onResume() throws 0S4 {
        int iA02 = 05s.A02(1757620604);
        super/*androidx.fragment.app.Fragment*/.onResume();
        if (A0f(this)) {
            A09();
        } else {
            C2524Lds c2524Lds = this.A0D;
            if (c2524Lds == null) {
                AbstractC1600L6t.A1E();
                throw 0S4.createAndThrow();
            }
            A0G(c2524Lds.A0A ? 48 : 16);
        }
        A0F();
        05s.A08(-1068367277, iA02);
    }

    public void onSaveInstanceState(Bundle bundle) {
        String str;
        csz.A0n(bundle);
        super.onSaveInstanceState(bundle);
        C4318MKp c4318MKp = this.A0n;
        if (c4318MKp == null || (str = c4318MKp.A01) == null) {
            return;
        }
        bundle.putString("creation_session_id_key", str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:101:0x0253  */
    /* JADX WARN: Code duplicated, block: B:103:0x025b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0260  */
    /* JADX WARN: Code duplicated, block: B:106:0x0264  */
    /* JADX WARN: Code duplicated, block: B:107:0x0269  */
    /* JADX WARN: Code duplicated, block: B:108:0x0271  */
    /* JADX WARN: Code duplicated, block: B:110:0x0283  */
    /* JADX WARN: Code duplicated, block: B:112:0x0287  */
    /* JADX WARN: Code duplicated, block: B:113:0x028c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0294  */
    /* JADX WARN: Code duplicated, block: B:116:0x0297  */
    /* JADX WARN: Code duplicated, block: B:118:0x029b  */
    /* JADX WARN: Code duplicated, block: B:119:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:120:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:122:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:126:0x02da  */
    /* JADX WARN: Code duplicated, block: B:127:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:129:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:130:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:132:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:135:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:139:0x0307  */
    /* JADX WARN: Code duplicated, block: B:140:0x030c  */
    /* JADX WARN: Code duplicated, block: B:143:0x031b  */
    /* JADX WARN: Code duplicated, block: B:145:0x0324  */
    /* JADX WARN: Code duplicated, block: B:149:0x032e  */
    /* JADX WARN: Code duplicated, block: B:153:0x0338  */
    /* JADX WARN: Code duplicated, block: B:156:0x034b  */
    /* JADX WARN: Code duplicated, block: B:164:0x036e  */
    /* JADX WARN: Code duplicated, block: B:166:0x0372  */
    /* JADX WARN: Code duplicated, block: B:168:0x0385  */
    /* JADX WARN: Code duplicated, block: B:172:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:45:0x0106  */
    /* JADX WARN: Code duplicated, block: B:46:0x010b  */
    /* JADX WARN: Code duplicated, block: B:47:0x010e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0123  */
    /* JADX WARN: Code duplicated, block: B:50:0x0127  */
    /* JADX WARN: Code duplicated, block: B:51:0x012c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0130  */
    /* JADX WARN: Code duplicated, block: B:54:0x0135  */
    /* JADX WARN: Code duplicated, block: B:56:0x0142  */
    /* JADX WARN: Code duplicated, block: B:57:0x0147  */
    /* JADX WARN: Code duplicated, block: B:59:0x0152  */
    /* JADX WARN: Code duplicated, block: B:60:0x0157  */
    /* JADX WARN: Code duplicated, block: B:62:0x0162  */
    /* JADX WARN: Code duplicated, block: B:63:0x0167  */
    /* JADX WARN: Code duplicated, block: B:65:0x017b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0180  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01db A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x020d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0210  */
    /* JADX WARN: Code duplicated, block: B:90:0x0236  */
    /* JADX WARN: Code duplicated, block: B:93:0x023e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0243  */
    /* JADX WARN: Code duplicated, block: B:96:0x024b  */
    /* JADX WARN: Code duplicated, block: B:98:0x024e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0250  */
    /* JADX WARN: Instruction removed from duplicated block: B:143:0x031b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x01bb, please report this as an issue */
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        boolean z;
        NotesSettingsCreationController notesSettingsCreationController;
        Context context;
        C2422Lbj c2422LbjA04;
        0V3 r7;
        FbUserSession fbUserSession;
        boolean zA06;
        boolean zA00;
        FbUserSession fbUserSession2;
        boolean zA1Y;
        Note note;
        QSE qse;
        5Oq r4;
        FragmentActivity activity;
        Window window;
        View decorView;
        LifecycleOwner viewLifecycleOwner;
        5Jf r2;
        5Jf r3;
        MusicData musicData;
        Note note2;
        int iOrdinal;
        String str;
        C5423Mpe c5423Mpe;
        Note note3;
        String str2;
        LithoView lithoView;
        Note noteA01;
        Note note4;
        Note note5;
        InputMethodManager inputMethodManager;
        LithoView lithoView2;
        NotePresentation notePresentation;
        8dc r8;
        ArrayList arrayListA02;
        NoteBubbleStyle noteBubbleStyle;
        List list;
        FbUserSession fbUserSession3;
        Integer num;
        FbUserSession fbUserSession4;
        0YG r9;
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (r9 = activity2.DCY()) != null) {
            String[] strArr = {"NotesGIFSearchFragment", "music_notes_snippet_editor_result_key", "music_picker_result_key"};
            int i = 0;
            do {
                r9.A1P(new C5478MqX(this, 6), this, strArr[i]);
                i++;
            } while (i < 3);
        }
        this.A0l = 2C2.A00(view);
        190.A03(213747);
        FbUserSession fbUserSession5 = this.A06;
        if (fbUserSession5 == null) {
            csz.A0x("fbUserSession");
        } else {
            InputMethodManager inputMethodManager2 = this.A02;
            if (inputMethodManager2 == null) {
                AbstractC1600L6t.A1G();
            } else {
                5KX r1 = this.A0l;
                if (r1 == null) {
                    csz.A0x("contentViewManager");
                } else {
                    NotesSettingsCreationController notesSettingsCreationController2 = new NotesSettingsCreationController(inputMethodManager2, this, fbUserSession5, r1);
                    this.A0J = notesSettingsCreationController2;
                    MAq mAq = this.A0K;
                    MAq mAq2 = MAq.SOCIAL_MESSENGER;
                    boolean zA1W = 001.A1W(mAq, mAq2);
                    notesSettingsCreationController2.A02 = zA1W;
                    notesSettingsCreationController2.A03 = !zA1W;
                    A0C();
                    FbUserSession fbUserSession6 = this.A06;
                    if (fbUserSession6 == null) {
                        csz.A0x("fbUserSession");
                    } else {
                        this.A0o = (8iT) 1DJ.A06(fbUserSession6, 131125);
                        190.A03(213721);
                        FbUserSession fbUserSession7 = this.A06;
                        if (fbUserSession7 == null) {
                            csz.A0x("fbUserSession");
                        } else {
                            this.A0M = new NotesCreationScreenInfoManager(fbUserSession7);
                            if (this.A0K == mAq2) {
                                19I.A0H(this.A10);
                                19I.A0H(this.A11);
                                if (this.A06 == null) {
                                    csz.A0x("fbUserSession");
                                } else {
                                    z = Ro1.A01(new String[]{"hscroll"});
                                    this.A0h = z;
                                    if (z) {
                                        QSE qse2 = (QSE) this.A1G.getValue();
                                        qse2.A08();
                                        this.A09 = qse2;
                                        fbUserSession3 = this.A06;
                                        if (fbUserSession3 == null) {
                                            csz.A0x("fbUserSession");
                                        } else {
                                            if (((1bz) 1DJ.A06(fbUserSession3, 81967)).A00()) {
                                                num = 0Rv.A00;
                                            } else {
                                                num = 0Rv.A01;
                                            }
                                            this.A0O = num;
                                            19I.A0H(this.A0x);
                                            fbUserSession4 = this.A06;
                                            if (fbUserSession4 == null) {
                                                csz.A0x("fbUserSession");
                                            } else {
                                                C5783MvT c5783MvTA00 = C5783MvT.A00(this, fbUserSession4);
                                                this.A08 = c5783MvTA00;
                                                c5783MvTA00.A01(new fvD(9), C6559NMh.A02(this, 7));
                                                notesSettingsCreationController = this.A0J;
                                                if (notesSettingsCreationController == null) {
                                                    csz.A0x("notesSettingsCreationController");
                                                } else {
                                                    context = this.A00;
                                                    if (context == null) {
                                                        AbstractC1600L6t.A1A();
                                                    } else {
                                                        c2422LbjA04 = notesSettingsCreationController.A04(context, false);
                                                        r7 = this.A1C;
                                                        r7.getValue();
                                                        fbUserSession = this.A06;
                                                        if (fbUserSession == null) {
                                                            csz.A0x("fbUserSession");
                                                        } else {
                                                            zA06 = 23E.A06(fbUserSession, true);
                                                            r7.getValue();
                                                            if (this.A06 == null) {
                                                                csz.A0x("fbUserSession");
                                                            } else {
                                                                zA00 = 23E.A00();
                                                                r7.getValue();
                                                                fbUserSession2 = this.A06;
                                                                if (fbUserSession2 == null) {
                                                                    csz.A0x("fbUserSession");
                                                                } else {
                                                                    zA1Y = 18k.A1Y(18l.A0M(fbUserSession2), 72339876473475488L);
                                                                    r7.getValue();
                                                                    if (this.A06 == null) {
                                                                        C2524Lds c2524Lds = new C2524Lds(this.A03, this.A04, c2422LbjA04, null, null, null, null, zA06, zA00, zA1Y, 18k.A1Y(1B2.A06(), 72339876475441576L), 18m.A1V(this.A0p, true), false, false, false, 001.A1W(this.A0K, mAq2));
                                                                        if (this.A0L == null) {
                                                                            A0d(true);
                                                                        }
                                                                        note = this.A0B;
                                                                        if (note != null) {
                                                                            if (NoteTypeEnum.A01(note.A0B)) {
                                                                                long j = note.A02;
                                                                                String str3 = note.A0L;
                                                                                String str4 = note.A0J;
                                                                                String str5 = note.A0H;
                                                                                boolean z2 = note.A0a;
                                                                                notePresentation = note.A0C;
                                                                                if (notePresentation != null) {
                                                                                    r8 = notePresentation.A01;
                                                                                } else {
                                                                                    r8 = null;
                                                                                }
                                                                                if (r8 == 8dc.A02 || notePresentation == null || (noteBubbleStyle = notePresentation.A00) == null || (list = noteBubbleStyle.A02) == null) {
                                                                                    arrayListA02 = null;
                                                                                } else {
                                                                                    arrayListA02 = 39B.A02(list);
                                                                                    Iterator it = list.iterator();
                                                                                    while (it.hasNext()) {
                                                                                        arrayListA02.add(String.format("#%06X", Arrays.copyOf(001.A1Y(18m.A03(it) & 16777215), 1)));
                                                                                    }
                                                                                }
                                                                                musicData = new MusicData((Long) null, (Long) null, (Long) null, str3, str4, "", (String) null, str5, "", (String) null, (String) null, arrayListA02, j, 0L, z2, false, false);
                                                                            } else {
                                                                                musicData = null;
                                                                            }
                                                                            this.A0F = musicData;
                                                                            note2 = this.A0B;
                                                                            if (note2 == null) {
                                                                                csz.A0x("copiedNote");
                                                                            } else {
                                                                                iOrdinal = note2.A0B.ordinal();
                                                                                if (iOrdinal != 0) {
                                                                                    if (iOrdinal != 2) {
                                                                                        this.A0G = musicData;
                                                                                        this.A0Q = Long.valueOf(note2.A08);
                                                                                        noteA01 = Note.A01(note2, "", (List) null, -9, 127, 0L, false);
                                                                                    } else if (iOrdinal != 1) {
                                                                                        if (iOrdinal == 4) {
                                                                                            this.A0A = note2.A0A;
                                                                                            inputMethodManager = this.A02;
                                                                                            if (inputMethodManager == null) {
                                                                                                AbstractC1600L6t.A1G();
                                                                                            } else {
                                                                                                lithoView2 = this.A07;
                                                                                                if (lithoView2 == null) {
                                                                                                    Fv3.A18();
                                                                                                } else {
                                                                                                    inputMethodManager.hideSoftInputFromWindow(lithoView2.getWindowToken(), 0);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        c5423Mpe = this.A0L;
                                                                                        if (c5423Mpe == null) {
                                                                                            csz.A0x("textWatcher");
                                                                                        } else {
                                                                                            note3 = this.A0B;
                                                                                            if (note3 == null) {
                                                                                                csz.A0x("copiedNote");
                                                                                            } else {
                                                                                                c5423Mpe.A05 = note3.A0B == NoteTypeEnum.A08;
                                                                                                C5423Mpe.A00(c5423Mpe.A00, c5423Mpe);
                                                                                                str2 = this.A0T;
                                                                                                if (str2 != null && str2.length() != 0) {
                                                                                                    lithoView = this.A07;
                                                                                                    if (lithoView == null) {
                                                                                                        Fv3.A18();
                                                                                                    } else {
                                                                                                        lithoView.post(new RunnableC6266N8t(this));
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        this.A0G = musicData;
                                                                                        this.A0Q = Long.valueOf(note2.A08);
                                                                                        if (note2.A0P.isEmpty()) {
                                                                                            note5 = this.A0B;
                                                                                            if (note5 == null) {
                                                                                                csz.A0x("copiedNote");
                                                                                            } else if (note5.A0D.A00(1)) {
                                                                                                note4 = this.A0B;
                                                                                                if (note4 == null) {
                                                                                                    csz.A0x("copiedNote");
                                                                                                } else {
                                                                                                    noteA01 = Note.A01(note4, "", (List) null, -9, 127, 0L, false);
                                                                                                }
                                                                                            } else {
                                                                                                str = note5.A0M;
                                                                                            }
                                                                                        } else {
                                                                                            note4 = this.A0B;
                                                                                            if (note4 == null) {
                                                                                                csz.A0x("copiedNote");
                                                                                            } else {
                                                                                                noteA01 = Note.A01(note4, "", (List) null, -9, 127, 0L, false);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    this.A0B = noteA01;
                                                                                    c5423Mpe = this.A0L;
                                                                                    if (c5423Mpe == null) {
                                                                                        csz.A0x("textWatcher");
                                                                                    } else {
                                                                                        note3 = this.A0B;
                                                                                        if (note3 == null) {
                                                                                            csz.A0x("copiedNote");
                                                                                        } else {
                                                                                            c5423Mpe.A05 = note3.A0B == NoteTypeEnum.A08;
                                                                                            C5423Mpe.A00(c5423Mpe.A00, c5423Mpe);
                                                                                            str2 = this.A0T;
                                                                                            if (str2 != null) {
                                                                                                lithoView = this.A07;
                                                                                                if (lithoView == null) {
                                                                                                    Fv3.A18();
                                                                                                } else {
                                                                                                    lithoView.post(new RunnableC6266N8t(this));
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    str = note2.A0M;
                                                                                }
                                                                                this.A0T = str;
                                                                                c5423Mpe = this.A0L;
                                                                                if (c5423Mpe == null) {
                                                                                    csz.A0x("textWatcher");
                                                                                } else {
                                                                                    note3 = this.A0B;
                                                                                    if (note3 == null) {
                                                                                        csz.A0x("copiedNote");
                                                                                    } else {
                                                                                        c5423Mpe.A05 = note3.A0B == NoteTypeEnum.A08;
                                                                                        C5423Mpe.A00(c5423Mpe.A00, c5423Mpe);
                                                                                        str2 = this.A0T;
                                                                                        if (str2 != null) {
                                                                                            lithoView = this.A07;
                                                                                            if (lithoView == null) {
                                                                                                Fv3.A18();
                                                                                            } else {
                                                                                                lithoView.post(new RunnableC6266N8t(this));
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        A0J(c2524Lds, this);
                                                                        qse = this.A09;
                                                                        if (qse != null) {
                                                                            viewLifecycleOwner = getViewLifecycleOwner();
                                                                            r2 = this.A0e;
                                                                            if (r2 != null || !r2.Dta()) {
                                                                                1Gc r5 = 1G9.A03(0Rv.A01, 1Eu.A00, new NIC(qse, viewLifecycleOwner, this, null, 27), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
                                                                                this.A0e = r5;
                                                                                r5.start();
                                                                            }
                                                                            r3 = this.A0d;
                                                                            if (r3 != null || !r3.Dta()) {
                                                                                InterfaceC6726NSu interfaceC6726NSu = this.A08;
                                                                                this.A0d = interfaceC6726NSu != null ? interfaceC6726NSu.AYO(qse, AbstractC1600L6t.A14(this, 53), AbstractC1600L6t.A13(this, 22)) : null;
                                                                            }
                                                                        }
                                                                        r4 = this.A0c;
                                                                        if (r4 != null) {
                                                                            NIB.A03(r4, this, LifecycleOwnerKt.getLifecycleScope(this), 64);
                                                                        }
                                                                        A0E();
                                                                        A0S(this);
                                                                        if (this.A0g || (activity = getActivity()) == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
                                                                            return;
                                                                        }
                                                                        this.A01 = new ViewTreeObserverOnGlobalLayoutListenerC5460MqF(decorView, this, 1);
                                                                        decorView.getViewTreeObserver().addOnGlobalLayoutListener(this.A01);
                                                                        return;
                                                                    }
                                                                    csz.A0x("fbUserSession");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        notesSettingsCreationController = this.A0J;
                                        if (notesSettingsCreationController == null) {
                                            csz.A0x("notesSettingsCreationController");
                                        } else {
                                            context = this.A00;
                                            if (context == null) {
                                                AbstractC1600L6t.A1A();
                                            } else {
                                                c2422LbjA04 = notesSettingsCreationController.A04(context, false);
                                                r7 = this.A1C;
                                                r7.getValue();
                                                fbUserSession = this.A06;
                                                if (fbUserSession == null) {
                                                    csz.A0x("fbUserSession");
                                                } else {
                                                    zA06 = 23E.A06(fbUserSession, true);
                                                    r7.getValue();
                                                    if (this.A06 == null) {
                                                        csz.A0x("fbUserSession");
                                                    } else {
                                                        zA00 = 23E.A00();
                                                        r7.getValue();
                                                        fbUserSession2 = this.A06;
                                                        if (fbUserSession2 == null) {
                                                            csz.A0x("fbUserSession");
                                                        } else {
                                                            zA1Y = 18k.A1Y(18l.A0M(fbUserSession2), 72339876473475488L);
                                                            r7.getValue();
                                                            if (this.A06 == null) {
                                                                C2524Lds c2524Lds2 = new C2524Lds(this.A03, this.A04, c2422LbjA04, null, null, null, null, zA06, zA00, zA1Y, 18k.A1Y(1B2.A06(), 72339876475441576L), 18m.A1V(this.A0p, true), false, false, false, 001.A1W(this.A0K, mAq2));
                                                                if (this.A0L == null) {
                                                                    A0d(true);
                                                                }
                                                                note = this.A0B;
                                                                if (note != null) {
                                                                    if (NoteTypeEnum.A01(note.A0B)) {
                                                                        long j2 = note.A02;
                                                                        String str6 = note.A0L;
                                                                        String str7 = note.A0J;
                                                                        String str8 = note.A0H;
                                                                        boolean z3 = note.A0a;
                                                                        notePresentation = note.A0C;
                                                                        if (notePresentation != null) {
                                                                            r8 = notePresentation.A01;
                                                                        } else {
                                                                            r8 = null;
                                                                        }
                                                                        if (r8 == 8dc.A02) {
                                                                            arrayListA02 = null;
                                                                        } else {
                                                                            arrayListA02 = null;
                                                                        }
                                                                        musicData = new MusicData((Long) null, (Long) null, (Long) null, str6, str7, "", (String) null, str8, "", (String) null, (String) null, arrayListA02, j2, 0L, z3, false, false);
                                                                    } else {
                                                                        musicData = null;
                                                                    }
                                                                    this.A0F = musicData;
                                                                    note2 = this.A0B;
                                                                    if (note2 == null) {
                                                                        csz.A0x("copiedNote");
                                                                    } else {
                                                                        iOrdinal = note2.A0B.ordinal();
                                                                        if (iOrdinal != 0) {
                                                                            if (iOrdinal != 2) {
                                                                                this.A0G = musicData;
                                                                                this.A0Q = Long.valueOf(note2.A08);
                                                                                noteA01 = Note.A01(note2, "", (List) null, -9, 127, 0L, false);
                                                                            } else if (iOrdinal != 1) {
                                                                                if (iOrdinal == 4) {
                                                                                    this.A0A = note2.A0A;
                                                                                    inputMethodManager = this.A02;
                                                                                    if (inputMethodManager == null) {
                                                                                        AbstractC1600L6t.A1G();
                                                                                    } else {
                                                                                        lithoView2 = this.A07;
                                                                                        if (lithoView2 == null) {
                                                                                            Fv3.A18();
                                                                                        } else {
                                                                                            inputMethodManager.hideSoftInputFromWindow(lithoView2.getWindowToken(), 0);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                c5423Mpe = this.A0L;
                                                                                if (c5423Mpe == null) {
                                                                                    csz.A0x("textWatcher");
                                                                                } else {
                                                                                    note3 = this.A0B;
                                                                                    if (note3 == null) {
                                                                                        csz.A0x("copiedNote");
                                                                                    } else {
                                                                                        c5423Mpe.A05 = note3.A0B == NoteTypeEnum.A08;
                                                                                        C5423Mpe.A00(c5423Mpe.A00, c5423Mpe);
                                                                                        str2 = this.A0T;
                                                                                        if (str2 != null) {
                                                                                            lithoView = this.A07;
                                                                                            if (lithoView == null) {
                                                                                                Fv3.A18();
                                                                                            } else {
                                                                                                lithoView.post(new RunnableC6266N8t(this));
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                this.A0G = musicData;
                                                                                this.A0Q = Long.valueOf(note2.A08);
                                                                                if (note2.A0P.isEmpty()) {
                                                                                    note4 = this.A0B;
                                                                                    if (note4 == null) {
                                                                                        csz.A0x("copiedNote");
                                                                                    } else {
                                                                                        noteA01 = Note.A01(note4, "", (List) null, -9, 127, 0L, false);
                                                                                    }
                                                                                } else {
                                                                                    note5 = this.A0B;
                                                                                    if (note5 == null) {
                                                                                        csz.A0x("copiedNote");
                                                                                    } else if (note5.A0D.A00(1)) {
                                                                                        str = note5.A0M;
                                                                                    } else {
                                                                                        note4 = this.A0B;
                                                                                        if (note4 == null) {
                                                                                            csz.A0x("copiedNote");
                                                                                        } else {
                                                                                            noteA01 = Note.A01(note4, "", (List) null, -9, 127, 0L, false);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            this.A0B = noteA01;
                                                                            c5423Mpe = this.A0L;
                                                                            if (c5423Mpe == null) {
                                                                                csz.A0x("textWatcher");
                                                                            } else {
                                                                                note3 = this.A0B;
                                                                                if (note3 == null) {
                                                                                    csz.A0x("copiedNote");
                                                                                } else {
                                                                                    c5423Mpe.A05 = note3.A0B == NoteTypeEnum.A08;
                                                                                    C5423Mpe.A00(c5423Mpe.A00, c5423Mpe);
                                                                                    str2 = this.A0T;
                                                                                    if (str2 != null) {
                                                                                        lithoView = this.A07;
                                                                                        if (lithoView == null) {
                                                                                            Fv3.A18();
                                                                                        } else {
                                                                                            lithoView.post(new RunnableC6266N8t(this));
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            str = note2.A0M;
                                                                        }
                                                                        this.A0T = str;
                                                                        c5423Mpe = this.A0L;
                                                                        if (c5423Mpe == null) {
                                                                            csz.A0x("textWatcher");
                                                                        } else {
                                                                            note3 = this.A0B;
                                                                            if (note3 == null) {
                                                                                csz.A0x("copiedNote");
                                                                            } else {
                                                                                c5423Mpe.A05 = note3.A0B == NoteTypeEnum.A08;
                                                                                C5423Mpe.A00(c5423Mpe.A00, c5423Mpe);
                                                                                str2 = this.A0T;
                                                                                if (str2 != null) {
                                                                                    lithoView = this.A07;
                                                                                    if (lithoView == null) {
                                                                                        Fv3.A18();
                                                                                    } else {
                                                                                        lithoView.post(new RunnableC6266N8t(this));
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                A0J(c2524Lds2, this);
                                                                qse = this.A09;
                                                                if (qse != null) {
                                                                    viewLifecycleOwner = getViewLifecycleOwner();
                                                                    r2 = this.A0e;
                                                                    if (r2 != null) {
                                                                        1Gc r6 = 1G9.A03(0Rv.A01, 1Eu.A00, new NIC(qse, viewLifecycleOwner, this, null, 27), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
                                                                        this.A0e = r6;
                                                                        r6.start();
                                                                    } else {
                                                                        1Gc r10 = 1G9.A03(0Rv.A01, 1Eu.A00, new NIC(qse, viewLifecycleOwner, this, null, 27), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
                                                                        this.A0e = r10;
                                                                        r10.start();
                                                                    }
                                                                    r3 = this.A0d;
                                                                    if (r3 != null) {
                                                                        InterfaceC6726NSu interfaceC6726NSu2 = this.A08;
                                                                        this.A0d = interfaceC6726NSu2 != null ? interfaceC6726NSu2.AYO(qse, AbstractC1600L6t.A14(this, 53), AbstractC1600L6t.A13(this, 22)) : null;
                                                                    } else {
                                                                        InterfaceC6726NSu interfaceC6726NSu3 = this.A08;
                                                                        this.A0d = interfaceC6726NSu3 != null ? interfaceC6726NSu3.AYO(qse, AbstractC1600L6t.A14(this, 53), AbstractC1600L6t.A13(this, 22)) : null;
                                                                    }
                                                                }
                                                                r4 = this.A0c;
                                                                if (r4 != null) {
                                                                    NIB.A03(r4, this, LifecycleOwnerKt.getLifecycleScope(this), 64);
                                                                }
                                                                A0E();
                                                                A0S(this);
                                                                if (this.A0g) {
                                                                    return;
                                                                } else {
                                                                    return;
                                                                }
                                                            }
                                                            csz.A0x("fbUserSession");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                this.A0h = z;
                                if (z) {
                                    QSE qse3 = (QSE) this.A1G.getValue();
                                    qse3.A08();
                                    this.A09 = qse3;
                                    fbUserSession3 = this.A06;
                                    if (fbUserSession3 == null) {
                                        csz.A0x("fbUserSession");
                                    } else {
                                        if (((1bz) 1DJ.A06(fbUserSession3, 81967)).A00()) {
                                            num = 0Rv.A00;
                                        } else {
                                            num = 0Rv.A01;
                                        }
                                        this.A0O = num;
                                        19I.A0H(this.A0x);
                                        fbUserSession4 = this.A06;
                                        if (fbUserSession4 == null) {
                                            csz.A0x("fbUserSession");
                                        } else {
                                            C5783MvT c5783MvTA01 = C5783MvT.A00(this, fbUserSession4);
                                            this.A08 = c5783MvTA01;
                                            c5783MvTA01.A01(new fvD(9), C6559NMh.A02(this, 7));
                                            notesSettingsCreationController = this.A0J;
                                            if (notesSettingsCreationController == null) {
                                                csz.A0x("notesSettingsCreationController");
                                            } else {
                                                context = this.A00;
                                                if (context == null) {
                                                    AbstractC1600L6t.A1A();
                                                } else {
                                                    c2422LbjA04 = notesSettingsCreationController.A04(context, false);
                                                    r7 = this.A1C;
                                                    r7.getValue();
                                                    fbUserSession = this.A06;
                                                    if (fbUserSession == null) {
                                                        csz.A0x("fbUserSession");
                                                    } else {
                                                        zA06 = 23E.A06(fbUserSession, true);
                                                        r7.getValue();
                                                        if (this.A06 == null) {
                                                            csz.A0x("fbUserSession");
                                                        } else {
                                                            zA00 = 23E.A00();
                                                            r7.getValue();
                                                            fbUserSession2 = this.A06;
                                                            if (fbUserSession2 == null) {
                                                                csz.A0x("fbUserSession");
                                                            } else {
                                                                zA1Y = 18k.A1Y(18l.A0M(fbUserSession2), 72339876473475488L);
                                                                r7.getValue();
                                                                if (this.A06 == null) {
                                                                    C2524Lds c2524Lds3 = new C2524Lds(this.A03, this.A04, c2422LbjA04, null, null, null, null, zA06, zA00, zA1Y, 18k.A1Y(1B2.A06(), 72339876475441576L), 18m.A1V(this.A0p, true), false, false, false, 001.A1W(this.A0K, mAq2));
                                                                    if (this.A0L == null) {
                                                                        A0d(true);
                                                                    }
                                                                    note = this.A0B;
                                                                    if (note != null) {
                                                                        if (NoteTypeEnum.A01(note.A0B)) {
                                                                            long j3 = note.A02;
                                                                            String str9 = note.A0L;
                                                                            String str10 = note.A0J;
                                                                            String str11 = note.A0H;
                                                                            boolean z4 = note.A0a;
                                                                            notePresentation = note.A0C;
                                                                            if (notePresentation != null) {
                                                                                r8 = notePresentation.A01;
                                                                            } else {
                                                                                r8 = null;
                                                                            }
                                                                            if (r8 == 8dc.A02) {
                                                                                arrayListA02 = null;
                                                                            } else {
                                                                                arrayListA02 = null;
                                                                            }
                                                                            musicData = new MusicData((Long) null, (Long) null, (Long) null, str9, str10, "", (String) null, str11, "", (String) null, (String) null, arrayListA02, j3, 0L, z4, false, false);
                                                                        } else {
                                                                            musicData = null;
                                                                        }
                                                                        this.A0F = musicData;
                                                                        note2 = this.A0B;
                                                                        if (note2 == null) {
                                                                            csz.A0x("copiedNote");
                                                                        } else {
                                                                            iOrdinal = note2.A0B.ordinal();
                                                                            if (iOrdinal != 0) {
                                                                                if (iOrdinal != 2) {
                                                                                    this.A0G = musicData;
                                                                                    this.A0Q = Long.valueOf(note2.A08);
                                                                                    noteA01 = Note.A01(note2, "", (List) null, -9, 127, 0L, false);
                                                                                } else if (iOrdinal != 1) {
                                                                                    if (iOrdinal == 4) {
                                                                                        this.A0A = note2.A0A;
                                                                                        inputMethodManager = this.A02;
                                                                                        if (inputMethodManager == null) {
                                                                                            AbstractC1600L6t.A1G();
                                                                                        } else {
                                                                                            lithoView2 = this.A07;
                                                                                            if (lithoView2 == null) {
                                                                                                Fv3.A18();
                                                                                            } else {
                                                                                                inputMethodManager.hideSoftInputFromWindow(lithoView2.getWindowToken(), 0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    c5423Mpe = this.A0L;
                                                                                    if (c5423Mpe == null) {
                                                                                        csz.A0x("textWatcher");
                                                                                    } else {
                                                                                        note3 = this.A0B;
                                                                                        if (note3 == null) {
                                                                                            csz.A0x("copiedNote");
                                                                                        } else {
                                                                                            c5423Mpe.A05 = note3.A0B == NoteTypeEnum.A08;
                                                                                            C5423Mpe.A00(c5423Mpe.A00, c5423Mpe);
                                                                                            str2 = this.A0T;
                                                                                            if (str2 != null) {
                                                                                                lithoView = this.A07;
                                                                                                if (lithoView == null) {
                                                                                                    Fv3.A18();
                                                                                                } else {
                                                                                                    lithoView.post(new RunnableC6266N8t(this));
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    this.A0G = musicData;
                                                                                    this.A0Q = Long.valueOf(note2.A08);
                                                                                    if (note2.A0P.isEmpty()) {
                                                                                        note4 = this.A0B;
                                                                                        if (note4 == null) {
                                                                                            csz.A0x("copiedNote");
                                                                                        } else {
                                                                                            noteA01 = Note.A01(note4, "", (List) null, -9, 127, 0L, false);
                                                                                        }
                                                                                    } else {
                                                                                        note5 = this.A0B;
                                                                                        if (note5 == null) {
                                                                                            csz.A0x("copiedNote");
                                                                                        } else if (note5.A0D.A00(1)) {
                                                                                            str = note5.A0M;
                                                                                        } else {
                                                                                            note4 = this.A0B;
                                                                                            if (note4 == null) {
                                                                                                csz.A0x("copiedNote");
                                                                                            } else {
                                                                                                noteA01 = Note.A01(note4, "", (List) null, -9, 127, 0L, false);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                this.A0B = noteA01;
                                                                                c5423Mpe = this.A0L;
                                                                                if (c5423Mpe == null) {
                                                                                    csz.A0x("textWatcher");
                                                                                } else {
                                                                                    note3 = this.A0B;
                                                                                    if (note3 == null) {
                                                                                        csz.A0x("copiedNote");
                                                                                    } else {
                                                                                        c5423Mpe.A05 = note3.A0B == NoteTypeEnum.A08;
                                                                                        C5423Mpe.A00(c5423Mpe.A00, c5423Mpe);
                                                                                        str2 = this.A0T;
                                                                                        if (str2 != null) {
                                                                                            lithoView = this.A07;
                                                                                            if (lithoView == null) {
                                                                                                Fv3.A18();
                                                                                            } else {
                                                                                                lithoView.post(new RunnableC6266N8t(this));
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                str = note2.A0M;
                                                                            }
                                                                            this.A0T = str;
                                                                            c5423Mpe = this.A0L;
                                                                            if (c5423Mpe == null) {
                                                                                csz.A0x("textWatcher");
                                                                            } else {
                                                                                note3 = this.A0B;
                                                                                if (note3 == null) {
                                                                                    csz.A0x("copiedNote");
                                                                                } else {
                                                                                    c5423Mpe.A05 = note3.A0B == NoteTypeEnum.A08;
                                                                                    C5423Mpe.A00(c5423Mpe.A00, c5423Mpe);
                                                                                    str2 = this.A0T;
                                                                                    if (str2 != null) {
                                                                                        lithoView = this.A07;
                                                                                        if (lithoView == null) {
                                                                                            Fv3.A18();
                                                                                        } else {
                                                                                            lithoView.post(new RunnableC6266N8t(this));
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    A0J(c2524Lds3, this);
                                                                    qse = this.A09;
                                                                    if (qse != null) {
                                                                        viewLifecycleOwner = getViewLifecycleOwner();
                                                                        r2 = this.A0e;
                                                                        if (r2 != null) {
                                                                            1Gc r11 = 1G9.A03(0Rv.A01, 1Eu.A00, new NIC(qse, viewLifecycleOwner, this, null, 27), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
                                                                            this.A0e = r11;
                                                                            r11.start();
                                                                        } else {
                                                                            1Gc r12 = 1G9.A03(0Rv.A01, 1Eu.A00, new NIC(qse, viewLifecycleOwner, this, null, 27), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
                                                                            this.A0e = r12;
                                                                            r12.start();
                                                                        }
                                                                        r3 = this.A0d;
                                                                        if (r3 != null) {
                                                                            InterfaceC6726NSu interfaceC6726NSu4 = this.A08;
                                                                            this.A0d = interfaceC6726NSu4 != null ? interfaceC6726NSu4.AYO(qse, AbstractC1600L6t.A14(this, 53), AbstractC1600L6t.A13(this, 22)) : null;
                                                                        } else {
                                                                            InterfaceC6726NSu interfaceC6726NSu5 = this.A08;
                                                                            this.A0d = interfaceC6726NSu5 != null ? interfaceC6726NSu5.AYO(qse, AbstractC1600L6t.A14(this, 53), AbstractC1600L6t.A13(this, 22)) : null;
                                                                        }
                                                                    }
                                                                    r4 = this.A0c;
                                                                    if (r4 != null) {
                                                                        NIB.A03(r4, this, LifecycleOwnerKt.getLifecycleScope(this), 64);
                                                                    }
                                                                    A0E();
                                                                    A0S(this);
                                                                    if (this.A0g) {
                                                                        return;
                                                                    } else {
                                                                        return;
                                                                    }
                                                                }
                                                                csz.A0x("fbUserSession");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    notesSettingsCreationController = this.A0J;
                                    if (notesSettingsCreationController == null) {
                                        csz.A0x("notesSettingsCreationController");
                                    } else {
                                        context = this.A00;
                                        if (context == null) {
                                            AbstractC1600L6t.A1A();
                                        } else {
                                            c2422LbjA04 = notesSettingsCreationController.A04(context, false);
                                            r7 = this.A1C;
                                            r7.getValue();
                                            fbUserSession = this.A06;
                                            if (fbUserSession == null) {
                                                csz.A0x("fbUserSession");
                                            } else {
                                                zA06 = 23E.A06(fbUserSession, true);
                                                r7.getValue();
                                                if (this.A06 == null) {
                                                    csz.A0x("fbUserSession");
                                                } else {
                                                    zA00 = 23E.A00();
                                                    r7.getValue();
                                                    fbUserSession2 = this.A06;
                                                    if (fbUserSession2 == null) {
                                                        csz.A0x("fbUserSession");
                                                    } else {
                                                        zA1Y = 18k.A1Y(18l.A0M(fbUserSession2), 72339876473475488L);
                                                        r7.getValue();
                                                        if (this.A06 == null) {
                                                            C2524Lds c2524Lds4 = new C2524Lds(this.A03, this.A04, c2422LbjA04, null, null, null, null, zA06, zA00, zA1Y, 18k.A1Y(1B2.A06(), 72339876475441576L), 18m.A1V(this.A0p, true), false, false, false, 001.A1W(this.A0K, mAq2));
                                                            if (this.A0L == null) {
                                                                A0d(true);
                                                            }
                                                            note = this.A0B;
                                                            if (note != null) {
                                                                if (NoteTypeEnum.A01(note.A0B)) {
                                                                    long j4 = note.A02;
                                                                    String str12 = note.A0L;
                                                                    String str13 = note.A0J;
                                                                    String str14 = note.A0H;
                                                                    boolean z5 = note.A0a;
                                                                    notePresentation = note.A0C;
                                                                    if (notePresentation != null) {
                                                                        r8 = notePresentation.A01;
                                                                    } else {
                                                                        r8 = null;
                                                                    }
                                                                    if (r8 == 8dc.A02) {
                                                                        arrayListA02 = null;
                                                                    } else {
                                                                        arrayListA02 = null;
                                                                    }
                                                                    musicData = new MusicData((Long) null, (Long) null, (Long) null, str12, str13, "", (String) null, str14, "", (String) null, (String) null, arrayListA02, j4, 0L, z5, false, false);
                                                                } else {
                                                                    musicData = null;
                                                                }
                                                                this.A0F = musicData;
                                                                note2 = this.A0B;
                                                                if (note2 == null) {
                                                                    csz.A0x("copiedNote");
                                                                } else {
                                                                    iOrdinal = note2.A0B.ordinal();
                                                                    if (iOrdinal != 0) {
                                                                        if (iOrdinal != 2) {
                                                                            this.A0G = musicData;
                                                                            this.A0Q = Long.valueOf(note2.A08);
                                                                            noteA01 = Note.A01(note2, "", (List) null, -9, 127, 0L, false);
                                                                        } else if (iOrdinal != 1) {
                                                                            if (iOrdinal == 4) {
                                                                                this.A0A = note2.A0A;
                                                                                inputMethodManager = this.A02;
                                                                                if (inputMethodManager == null) {
                                                                                    AbstractC1600L6t.A1G();
                                                                                } else {
                                                                                    lithoView2 = this.A07;
                                                                                    if (lithoView2 == null) {
                                                                                        Fv3.A18();
                                                                                    } else {
                                                                                        inputMethodManager.hideSoftInputFromWindow(lithoView2.getWindowToken(), 0);
                                                                                    }
                                                                                }
                                                                            }
                                                                            c5423Mpe = this.A0L;
                                                                            if (c5423Mpe == null) {
                                                                                csz.A0x("textWatcher");
                                                                            } else {
                                                                                note3 = this.A0B;
                                                                                if (note3 == null) {
                                                                                    csz.A0x("copiedNote");
                                                                                } else {
                                                                                    c5423Mpe.A05 = note3.A0B == NoteTypeEnum.A08;
                                                                                    C5423Mpe.A00(c5423Mpe.A00, c5423Mpe);
                                                                                    str2 = this.A0T;
                                                                                    if (str2 != null) {
                                                                                        lithoView = this.A07;
                                                                                        if (lithoView == null) {
                                                                                            Fv3.A18();
                                                                                        } else {
                                                                                            lithoView.post(new RunnableC6266N8t(this));
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            this.A0G = musicData;
                                                                            this.A0Q = Long.valueOf(note2.A08);
                                                                            if (note2.A0P.isEmpty()) {
                                                                                note4 = this.A0B;
                                                                                if (note4 == null) {
                                                                                    csz.A0x("copiedNote");
                                                                                } else {
                                                                                    noteA01 = Note.A01(note4, "", (List) null, -9, 127, 0L, false);
                                                                                }
                                                                            } else {
                                                                                note5 = this.A0B;
                                                                                if (note5 == null) {
                                                                                    csz.A0x("copiedNote");
                                                                                } else if (note5.A0D.A00(1)) {
                                                                                    str = note5.A0M;
                                                                                } else {
                                                                                    note4 = this.A0B;
                                                                                    if (note4 == null) {
                                                                                        csz.A0x("copiedNote");
                                                                                    } else {
                                                                                        noteA01 = Note.A01(note4, "", (List) null, -9, 127, 0L, false);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        this.A0B = noteA01;
                                                                        c5423Mpe = this.A0L;
                                                                        if (c5423Mpe == null) {
                                                                            csz.A0x("textWatcher");
                                                                        } else {
                                                                            note3 = this.A0B;
                                                                            if (note3 == null) {
                                                                                csz.A0x("copiedNote");
                                                                            } else {
                                                                                c5423Mpe.A05 = note3.A0B == NoteTypeEnum.A08;
                                                                                C5423Mpe.A00(c5423Mpe.A00, c5423Mpe);
                                                                                str2 = this.A0T;
                                                                                if (str2 != null) {
                                                                                    lithoView = this.A07;
                                                                                    if (lithoView == null) {
                                                                                        Fv3.A18();
                                                                                    } else {
                                                                                        lithoView.post(new RunnableC6266N8t(this));
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        str = note2.A0M;
                                                                    }
                                                                    this.A0T = str;
                                                                    c5423Mpe = this.A0L;
                                                                    if (c5423Mpe == null) {
                                                                        csz.A0x("textWatcher");
                                                                    } else {
                                                                        note3 = this.A0B;
                                                                        if (note3 == null) {
                                                                            csz.A0x("copiedNote");
                                                                        } else {
                                                                            c5423Mpe.A05 = note3.A0B == NoteTypeEnum.A08;
                                                                            C5423Mpe.A00(c5423Mpe.A00, c5423Mpe);
                                                                            str2 = this.A0T;
                                                                            if (str2 != null) {
                                                                                lithoView = this.A07;
                                                                                if (lithoView == null) {
                                                                                    Fv3.A18();
                                                                                } else {
                                                                                    lithoView.post(new RunnableC6266N8t(this));
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            A0J(c2524Lds4, this);
                                                            qse = this.A09;
                                                            if (qse != null) {
                                                                viewLifecycleOwner = getViewLifecycleOwner();
                                                                r2 = this.A0e;
                                                                if (r2 != null) {
                                                                    1Gc r13 = 1G9.A03(0Rv.A01, 1Eu.A00, new NIC(qse, viewLifecycleOwner, this, null, 27), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
                                                                    this.A0e = r13;
                                                                    r13.start();
                                                                } else {
                                                                    1Gc r14 = 1G9.A03(0Rv.A01, 1Eu.A00, new NIC(qse, viewLifecycleOwner, this, null, 27), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
                                                                    this.A0e = r14;
                                                                    r14.start();
                                                                }
                                                                r3 = this.A0d;
                                                                if (r3 != null) {
                                                                    InterfaceC6726NSu interfaceC6726NSu6 = this.A08;
                                                                    this.A0d = interfaceC6726NSu6 != null ? interfaceC6726NSu6.AYO(qse, AbstractC1600L6t.A14(this, 53), AbstractC1600L6t.A13(this, 22)) : null;
                                                                } else {
                                                                    InterfaceC6726NSu interfaceC6726NSu7 = this.A08;
                                                                    this.A0d = interfaceC6726NSu7 != null ? interfaceC6726NSu7.AYO(qse, AbstractC1600L6t.A14(this, 53), AbstractC1600L6t.A13(this, 22)) : null;
                                                                }
                                                            }
                                                            r4 = this.A0c;
                                                            if (r4 != null) {
                                                                NIB.A03(r4, this, LifecycleOwnerKt.getLifecycleScope(this), 64);
                                                            }
                                                            A0E();
                                                            A0S(this);
                                                            if (this.A0g) {
                                                                return;
                                                            } else {
                                                                return;
                                                            }
                                                        }
                                                        csz.A0x("fbUserSession");
                                                    }
                                                }
                                            }
                                        }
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
}
