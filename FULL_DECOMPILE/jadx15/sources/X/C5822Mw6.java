package X;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.mentions.NotesMentionsController;
import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.music.snippeteditor.MusicNotesSnippetEditorFragment;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.presence.note.settings.ui.NotesSettingsCreationController;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;
import com.facebook.presence.note.ui.creation.NotesCreationFragment$createNote$$inlined$CoroutineExceptionHandler$1;
import com.facebook.presence.note.ui.creation.NotesCreationFragment$createNote$2;
import com.facebook.presence.note.ui.creation.NotesCreationFragment$createPrompt$$inlined$CoroutineExceptionHandler$1;
import com.facebook.presence.note.ui.shared.NotesCreationScreenInfoManager;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mw6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5822Mw6 implements InterfaceC6744NTn {
    public final /* synthetic */ C2524Lds A00;
    public final /* synthetic */ NotesCreationFragment A01;

    public C5822Mw6(C2524Lds c2524Lds, NotesCreationFragment notesCreationFragment) {
        this.A01 = notesCreationFragment;
        this.A00 = c2524Lds;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6744NTn
    public void EPa() throws 0S4 {
        NotesCreationFragment notesCreationFragment = this.A01;
        LithoView lithoView = notesCreationFragment.A07;
        if (lithoView == null) {
            Fv3.A18();
            throw 0S4.createAndThrow();
        }
        APp.A08(lithoView.A0B, notesCreationFragment.A14);
        NotesCreationFragment.A0T(notesCreationFragment);
        NotesCreationFragment.A0K(C2524Lds.A03(this.A00, null, null, null, null, null, 49151, false, false, false, false), notesCreationFragment);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.InterfaceC6744NTn
    public void ESd() throws 0S4, 0Up {
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0M;
        if (notesCreationScreenInfoManager == null) {
            AbstractC1600L6t.A18();
        } else {
            notesCreationScreenInfoManager.A03();
            LithoView lithoView = notesCreationFragment.A07;
            if (lithoView != null) {
                APp.A08(lithoView.A0B, notesCreationFragment.A14);
                if (notesCreationFragment.A0K != MAq.SOCIAL_MESSENGER) {
                    NotesCreationFragment.A0X(notesCreationFragment);
                    return;
                } else {
                    ((RYc) 19I.A0F(notesCreationFragment.A10)).A00(notesCreationFragment.getParentFragmentManager(), NotesCreationFragment.A02(notesCreationFragment));
                    return;
                }
            }
            Fv3.A18();
        }
        throw 0S4.createAndThrow();
    }

    @Override // X.InterfaceC6744NTn
    public void ETD() {
        NotesCreationFragment.A0N(this.A01);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6744NTn
    public void EUD() throws 0S4 {
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0M;
        if (notesCreationScreenInfoManager == null) {
            AbstractC1600L6t.A18();
            throw 0S4.createAndThrow();
        }
        notesCreationScreenInfoManager.A03();
        NotesCreationFragment.A0U(notesCreationFragment);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6744NTn
    public void EX6(InterfaceC6665NQk interfaceC6665NQk) throws 0S4 {
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0M;
        if (notesCreationScreenInfoManager == null) {
            AbstractC1600L6t.A18();
            throw 0S4.createAndThrow();
        }
        notesCreationScreenInfoManager.A03();
        if (!(interfaceC6665NQk instanceof GEf)) {
            throw 001.A0O("Unsupported inspiration item type");
        }
        MusicData musicData = ((GEf) interfaceC6665NQk).A00;
        NotesCreationFragment.A0L(null, musicData, notesCreationFragment, 18n.A05(musicData.A02));
    }

    @Override // X.InterfaceC6744NTn
    public void Eb5(C2408LbV c2408LbV) {
        this.A01.A0H = c2408LbV;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6744NTn
    public boolean EbK(String str) throws 0S4 {
        csz.A0q(str, 0);
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0M;
        if (notesCreationScreenInfoManager == null) {
            AbstractC1600L6t.A18();
            throw 0S4.createAndThrow();
        }
        notesCreationScreenInfoManager.A03();
        ArrayList arrayListA1F = QJb.A1F(notesCreationFragment.A0Y);
        if (arrayListA1F.size() >= 3) {
            return false;
        }
        arrayListA1F.add(str);
        notesCreationFragment.A0Y = arrayListA1F;
        NotesCreationFragment.A0K(this.A00, notesCreationFragment);
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6744NTn
    public void Ega() throws 0S4 {
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0M;
        if (notesCreationScreenInfoManager == null) {
            AbstractC1600L6t.A18();
        } else {
            notesCreationScreenInfoManager.A03();
            4qu r6 = (4qu) 19I.A0F(notesCreationFragment.A13);
            Context contextRequireContext = notesCreationFragment.requireContext();
            FbUserSession fbUserSession = notesCreationFragment.A06;
            if (fbUserSession != null) {
                62z r1 = 62z.A04;
                LifecycleOwner viewLifecycleOwner = notesCreationFragment.getViewLifecycleOwner();
                C6559NMh c6559NMhA02 = C6559NMh.A02(notesCreationFragment, 13);
                4qu.A02(contextRequireContext, viewLifecycleOwner, r6, r1.zeroFeatureKey, L75.A04(126), c6559NMhA02, r6.A06(fbUserSession, r1));
                return;
            }
            18k.A1I();
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0062  */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    @Override // X.InterfaceC6744NTn
    public void EqK() throws 0S4, 0Up {
        EnumC4070MAp enumC4070MAp;
        C2524Lds c2524Lds;
        int i;
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationFragment.A0Z(notesCreationFragment);
        EnumC4070MAp enumC4070MAp2 = notesCreationFragment.A15.A00;
        if (enumC4070MAp2 != null) {
            NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0M;
            if (notesCreationScreenInfoManager == null) {
                AbstractC1600L6t.A18();
            } else {
                notesCreationScreenInfoManager.A03();
                NotesCreationFragment.A0O(notesCreationFragment);
                int iOrdinal = enumC4070MAp2.ordinal();
                if (iOrdinal == 0) {
                    LithoView lithoView = notesCreationFragment.A07;
                    if (lithoView == null) {
                        csz.A0x("lithoView");
                    } else {
                        APp.A08(lithoView.A0B, notesCreationFragment.A14);
                        enumC4070MAp = EnumC4070MAp.QUICK;
                        c2524Lds = notesCreationFragment.A0D;
                        if (enumC4070MAp2 == enumC4070MAp) {
                            if (c2524Lds == null) {
                                csz.A0x("viewDataModel");
                            } else {
                                notesCreationFragment.A0f = c2524Lds.A08;
                                i = 48895;
                                NotesCreationFragment.A0K(C2524Lds.A03(c2524Lds, null, null, null, null, null, i, true, false, false, false), notesCreationFragment);
                            }
                        } else if (c2524Lds == null) {
                            csz.A0x("viewDataModel");
                        } else {
                            i = 65279;
                            NotesCreationFragment.A0K(C2524Lds.A03(c2524Lds, null, null, null, null, null, i, true, false, false, false), notesCreationFragment);
                        }
                    }
                } else {
                    if (iOrdinal != 1) {
                        throw 18k.A1A();
                    }
                    InputMethodManager inputMethodManager = notesCreationFragment.A02;
                    if (inputMethodManager == null) {
                        AbstractC1600L6t.A1G();
                    } else {
                        LithoView lithoView2 = notesCreationFragment.A07;
                        if (lithoView2 == null) {
                            csz.A0x("lithoView");
                        } else {
                            inputMethodManager.hideSoftInputFromWindow(lithoView2.getWindowToken(), 0);
                            enumC4070MAp = EnumC4070MAp.QUICK;
                            c2524Lds = notesCreationFragment.A0D;
                            if (enumC4070MAp2 == enumC4070MAp) {
                                if (c2524Lds == null) {
                                    csz.A0x("viewDataModel");
                                } else {
                                    notesCreationFragment.A0f = c2524Lds.A08;
                                    i = 48895;
                                    NotesCreationFragment.A0K(C2524Lds.A03(c2524Lds, null, null, null, null, null, i, true, false, false, false), notesCreationFragment);
                                }
                            } else if (c2524Lds == null) {
                                csz.A0x("viewDataModel");
                            } else {
                                i = 65279;
                                NotesCreationFragment.A0K(C2524Lds.A03(c2524Lds, null, null, null, null, null, i, true, false, false, false), notesCreationFragment);
                            }
                        }
                    }
                }
            }
            throw 0S4.createAndThrow();
        }
        4aA r5 = AbstractC1601L6u.A0e(notesCreationFragment);
        2bM r4 = 2bM.A0s;
        C2524Lds c2524Lds2 = this.A00;
        4aA.A05(2lG.A08, c2524Lds2.A00, c2524Lds2.A01, r4, r5, (Long) null, (Long) null, (Long) null, (Long) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6744NTn
    public void Eqy() throws 0S4 {
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0M;
        if (notesCreationScreenInfoManager == null) {
            AbstractC1600L6t.A18();
            throw 0S4.createAndThrow();
        }
        notesCreationScreenInfoManager.A03();
        NotesCreationFragment.A0R(notesCreationFragment);
    }

    @Override // X.InterfaceC6744NTn
    public void Eqz(NotePresentation notePresentation) {
        this.A01.A0I = notePresentation;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6744NTn
    public void Ey7() throws 0S4 {
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0M;
        if (notesCreationScreenInfoManager == null) {
            AbstractC1600L6t.A18();
            throw 0S4.createAndThrow();
        }
        notesCreationScreenInfoManager.A03();
        NotesCreationFragment.A0M(notesCreationFragment);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6744NTn
    public void F4Z(List list) throws 0S4 {
        csz.A0n(list);
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0M;
        if (notesCreationScreenInfoManager == null) {
            AbstractC1600L6t.A18();
            throw 0S4.createAndThrow();
        }
        notesCreationScreenInfoManager.A03();
        notesCreationFragment.A0Y = list;
        NotesCreationFragment.A0K(this.A00, notesCreationFragment);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6744NTn
    public void F4a() throws 0S4 {
        NotesCreationFragment notesCreationFragment = this.A01;
        0V3 r5 = notesCreationFragment.A1C;
        r5.getValue();
        FbUserSession fbUserSession = notesCreationFragment.A06;
        if (fbUserSession == null) {
            csz.A0x("fbUserSession");
        } else {
            if (!18k.A1Y(18l.A0M(fbUserSession), 72339876473213342L)) {
                return;
            }
            r5.getValue();
            if (notesCreationFragment.A06 == null) {
                csz.A0x("fbUserSession");
            } else {
                if (18k.A1Y(1B2.A06(), 72339876479373770L)) {
                    return;
                }
                4aA r7 = AbstractC1601L6u.A0e(notesCreationFragment);
                2bM r6 = 2bM.A0s;
                8eU r8 = notesCreationFragment.A04;
                2lG r3 = 2lG.A1O;
                FbUserSessionImpl fbUserSessionImpl = notesCreationFragment.A06;
                if (fbUserSessionImpl == null) {
                    csz.A0x("fbUserSession");
                } else {
                    Long lA0Z = 18l.A0Z(fbUserSessionImpl.A00);
                    Long l = notesCreationFragment.A0P;
                    MusicData musicData = notesCreationFragment.A0G;
                    4aA.A05(r3, notesCreationFragment.A03, r8, r6, r7, lA0Z, l, musicData != null ? Long.valueOf(musicData.A01) : null, (Long) null);
                    MusicData musicData2 = notesCreationFragment.A0G;
                    Long l2 = notesCreationFragment.A0Q;
                    LyricsEntry lyricsEntry = notesCreationFragment.A0E;
                    if (musicData2 == null || l2 == null) {
                        return;
                    }
                    InputMethodManager inputMethodManager = notesCreationFragment.A02;
                    if (inputMethodManager == null) {
                        AbstractC1600L6t.A1G();
                    } else {
                        LithoView lithoView = notesCreationFragment.A07;
                        if (lithoView != null) {
                            inputMethodManager.hideSoftInputFromWindow(lithoView.getWindowToken(), 0);
                            8eU r4 = notesCreationFragment.A04;
                            2lG r9 = notesCreationFragment.A03;
                            1cg r1 = BaseMigBottomSheetDialogFragment.A00;
                            ((Executor) 195.A02(16417)).execute(new NAW(MusicNotesSnippetEditorFragment.A03(r9, r4, lyricsEntry, musicData2, 0Rv.A01, l2, new C6503NKc(1), new L7C(0), 30000L, true, true), notesCreationFragment));
                            return;
                        }
                        Fv3.A18();
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:101:0x0200  */
    /* JADX WARN: Code duplicated, block: B:105:0x0225  */
    /* JADX WARN: Code duplicated, block: B:108:0x022c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0232  */
    /* JADX WARN: Code duplicated, block: B:114:0x023a  */
    /* JADX WARN: Code duplicated, block: B:117:0x024f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0256  */
    /* JADX WARN: Code duplicated, block: B:131:0x028f  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:136:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:139:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:140:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:141:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:143:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:145:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:146:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:148:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:151:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:154:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:157:0x031a  */
    /* JADX WARN: Code duplicated, block: B:159:0x031e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0330  */
    /* JADX WARN: Code duplicated, block: B:165:0x033c  */
    /* JADX WARN: Code duplicated, block: B:166:0x0341  */
    /* JADX WARN: Code duplicated, block: B:167:0x0346  */
    /* JADX WARN: Code duplicated, block: B:168:0x0349  */
    /* JADX WARN: Code duplicated, block: B:169:0x034c  */
    /* JADX WARN: Code duplicated, block: B:170:0x035a  */
    /* JADX WARN: Code duplicated, block: B:172:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:175:0x0405  */
    /* JADX WARN: Code duplicated, block: B:84:0x018f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0194  */
    /* JADX WARN: Code duplicated, block: B:87:0x019c  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:99:0x01fd  */
    /* JADX WARN: Instruction removed from duplicated block: B:146:0x02ce, please report this as an issue */
    @Override // X.InterfaceC6744NTn
    public void F5Y() throws 0S4, 0Up {
        NoteTypeEnum noteTypeEnum;
        String strA14;
        NotesSettingsCreationController notesSettingsCreationController;
        NotesAudienceControlType notesAudienceControlTypeA01;
        NotesSettingsCreationController notesSettingsCreationController2;
        NotesAudienceListType notesAudienceListTypeA05;
        8i2 r2;
        NotesMentionsController notesMentionsController;
        String strA1B;
        MusicData musicData;
        List listA1O;
        String str;
        MusicData musicData2;
        long j;
        GIFMetadata gIFMetadata;
        Object obj;
        Note note;
        Note note2;
        1CJ r10;
        Capabilities capabilitiesA02;
        String str2;
        String str3;
        5Oq r1;
        long jA01;
        MusicData musicData3;
        Long lValueOf;
        String str4;
        Boolean boolValueOf;
        String str5;
        String str6;
        String str7;
        String str8;
        Long l;
        String str9;
        Integer numValueOf;
        boolean zA1T;
        GIFMetadata gIFMetadata2;
        C2408LbV c2408LbV;
        Long lValueOf2;
        NotePresentation notePresentation;
        NotesSettingsCreationController notesSettingsCreationController3;
        8i2 r3;
        NotesSettingsCreationController notesSettingsCreationController4;
        Ro1 ro1;
        String str10;
        String str11;
        String str12;
        String str13;
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0M;
        if (notesCreationScreenInfoManager == null) {
            AbstractC1600L6t.A18();
        } else {
            notesCreationScreenInfoManager.A03();
            FbUserSession fbUserSession = notesCreationFragment.A06;
            if (fbUserSession == null) {
                csz.A0x("fbUserSession");
            } else {
                Context context = notesCreationFragment.A00;
                if (context == null) {
                    AbstractC1600L6t.A1A();
                } else {
                    if (Fza.A00(context, fbUserSession, OdV.A03)) {
                        return;
                    }
                    if (notesCreationFragment.A0i) {
                        String str14 = notesCreationFragment.A0T;
                        if (str14 == null) {
                            return;
                        }
                        FragmentActivity activity = notesCreationFragment.getActivity();
                        long jA02 = NotesCreationFragment.A01(notesCreationFragment);
                        NotesSettingsCreationController notesSettingsCreationController5 = notesCreationFragment.A0J;
                        if (notesSettingsCreationController5 == null) {
                            csz.A0x("notesSettingsCreationController");
                        } else {
                            NotesAudienceControlType notesAudienceControlTypeA02 = NotesSettingsCreationController.A01(notesSettingsCreationController5);
                            NotesSettingsCreationController notesSettingsCreationController6 = notesCreationFragment.A0J;
                            if (notesSettingsCreationController6 != null) {
                                NotesAudienceListType notesAudienceListTypeA06 = notesSettingsCreationController6.A05(NotesSettingsCreationController.A01(notesSettingsCreationController6));
                                C2421Lbi c2421Lbi = new C2421Lbi();
                                c2421Lbi.A03 = str14;
                                c2421Lbi.A00 = jA02;
                                c2421Lbi.A01 = notesAudienceControlTypeA02;
                                c2421Lbi.A02 = notesAudienceListTypeA06;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                1G9.A06(new NotesCreationFragment$createPrompt$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, activity), new NIC(activity, c2421Lbi, notesCreationFragment, null, 26), 1Ef.A01(1EX.A01()));
                                AbstractC1603L6w.A19(notesCreationFragment);
                                NotesCreationFragment.A0c(notesCreationFragment, NotesCreationFragment.A0f(notesCreationFragment));
                                return;
                            }
                            csz.A0x("notesSettingsCreationController");
                        }
                    } else {
                        0MK r4 = notesCreationFragment.A0y.A00;
                        8i2 r5 = (8i2) r4.get();
                        if (notesCreationFragment.A06 == null) {
                            csz.A0x("fbUserSession");
                        } else {
                            8i2.A00(r5).markerStart(913375233, false);
                            18l.A1N(r5.A04);
                            8i2.A00(r5).markerAnnotate(913375233, 18j.A00(109), (18k.A1Y(1B2.A06(), 72339876476555697L) ? 0Rv.A01 : 0Rv.A00).intValue() != 0 ? "GraphQL" : "MSYS");
                            r5.A02 = false;
                            r5.A03 = false;
                            r5.A01 = false;
                            r5.A00 = "";
                            AbstractC1602L6v.A0n(((C4621MWv) notesCreationFragment.A1B.getValue()).A00).markerEnd(91363306, (short) 2);
                            4aA r32 = AbstractC1601L6u.A0e(notesCreationFragment);
                            2bM r31 = 2bM.A0t;
                            8eU r6 = notesCreationFragment.A04;
                            2lG r28 = 2lG.A1q;
                            FbUserSessionImpl fbUserSessionImpl = notesCreationFragment.A06;
                            if (fbUserSessionImpl == null) {
                                csz.A0x("fbUserSession");
                            } else {
                                Long lA0Z = 18l.A0Z(fbUserSessionImpl.A00);
                                Long l2 = notesCreationFragment.A0P;
                                MusicData musicData4 = notesCreationFragment.A0G;
                                4aA.A05(r28, notesCreationFragment.A03, r6, r31, r32, lA0Z, l2, musicData4 != null ? Long.valueOf(musicData4.A01) : null, (Long) null);
                                String str15 = notesCreationFragment.A0T;
                                notesCreationFragment.A0T = str15 != null ? 4HW.A12(str15) : null;
                                if (notesCreationFragment.A0A != null) {
                                    noteTypeEnum = NoteTypeEnum.A02;
                                } else if (!notesCreationFragment.A0Y.isEmpty()) {
                                    noteTypeEnum = NoteTypeEnum.A03;
                                } else if (notesCreationFragment.A0G != null) {
                                    String str16 = notesCreationFragment.A0T;
                                    noteTypeEnum = (str16 == null || str16.length() == 0) ? NoteTypeEnum.A05 : NoteTypeEnum.A04;
                                } else {
                                    noteTypeEnum = NoteTypeEnum.A08;
                                }
                                if (noteTypeEnum == NoteTypeEnum.A05) {
                                    MusicData musicData5 = notesCreationFragment.A0G;
                                    if (musicData5 != null) {
                                        str12 = musicData5.A0C;
                                        str13 = musicData5.A0B;
                                    } else {
                                        str12 = null;
                                        str13 = null;
                                    }
                                    strA14 = 2aC.A07(0SF.A0y("🎵 ", str12, " · ", str13), 60);
                                } else if (noteTypeEnum == NoteTypeEnum.A02) {
                                    strA14 = null;
                                } else {
                                    strA14 = noteTypeEnum == NoteTypeEnum.A03 ? QJb.A14("", "", "", notesCreationFragment.A0Y) : notesCreationFragment.A0T;
                                }
                                String str17 = notesCreationFragment.A0S;
                                if (str17 != null) {
                                    8i2 r7 = (8i2) r4.get();
                                    if (notesCreationFragment.A06 == null) {
                                        csz.A0x("fbUserSession");
                                    } else {
                                        8i2.A00(r7).markerAnnotate(913375233, "session_id", str17);
                                        notesSettingsCreationController = notesCreationFragment.A0J;
                                        if (notesSettingsCreationController == null) {
                                            csz.A0x("notesSettingsCreationController");
                                        } else {
                                            notesAudienceControlTypeA01 = NotesSettingsCreationController.A01(notesSettingsCreationController);
                                            notesSettingsCreationController2 = notesCreationFragment.A0J;
                                            if (notesSettingsCreationController2 == null) {
                                                csz.A0x("notesSettingsCreationController");
                                            } else {
                                                notesAudienceListTypeA05 = notesSettingsCreationController2.A05(NotesSettingsCreationController.A01(notesSettingsCreationController2));
                                                r2 = (8i2) r4.get();
                                                if (notesCreationFragment.A06 == null) {
                                                    csz.A0x("fbUserSession");
                                                } else {
                                                    8i2.A00(r2).markerAnnotate(913375233, "note_type", noteTypeEnum.value);
                                                    8i2.A00((8i2) r4.get()).markerAnnotate(913375233, "audience_type", notesAudienceControlTypeA01.value);
                                                    ((8i2) r4.get()).A00 = strA14 != null ? strA14 : "";
                                                    notesMentionsController = notesCreationFragment.A0C;
                                                    if (notesMentionsController == null) {
                                                        csz.A0x("mentionsController");
                                                    } else {
                                                        strA1B = notesCreationFragment.A0T;
                                                        musicData = notesCreationFragment.A0G;
                                                        if (noteTypeEnum.ordinal() == 1) {
                                                            str10 = null;
                                                            if (musicData != null) {
                                                                str11 = musicData.A0C;
                                                                str10 = musicData.A0B;
                                                            } else {
                                                                str11 = null;
                                                            }
                                                            strA1B = 0SF.A1B("🎵 ", str11, "\n", str10, "\n", strA1B);
                                                        }
                                                        listA1O = QJb.A1O(notesMentionsController.A03);
                                                        190.A03(247537);
                                                        str = notesCreationFragment.A0T;
                                                        if (str == null) {
                                                            str = "";
                                                        }
                                                        musicData2 = notesCreationFragment.A0G;
                                                        if (musicData2 != null) {
                                                            j = musicData2.A01;
                                                        } else {
                                                            j = 0;
                                                        }
                                                        Long l3 = notesCreationFragment.A0Q;
                                                        long jLongValue = l3 != null ? l3.longValue() : 0L;
                                                        gIFMetadata = notesCreationFragment.A0A;
                                                        if (gIFMetadata != null) {
                                                            obj = gIFMetadata.A00().get("gif_url");
                                                        } else {
                                                            obj = null;
                                                        }
                                                        String strValueOf = String.valueOf(obj);
                                                        note = notesCreationFragment.A0B;
                                                        note2 = null;
                                                        if (note != null) {
                                                            note2 = note;
                                                        }
                                                        r10 = Capabilities.A01;
                                                        capabilitiesA02 = Capabilities.A02;
                                                        if (note2 != null) {
                                                            capabilitiesA02 = 1CJ.A02(capabilitiesA02, r10.A04(new int[]{2}));
                                                            if (!str.equals(note2.A0M) && j == note2.A02 && jLongValue == note2.A08) {
                                                                GIFMetadata gIFMetadata3 = note2.A0A;
                                                                if (!String.valueOf(gIFMetadata3 != null ? gIFMetadata3.A00().get("gif_url") : null).equals(strValueOf)) {
                                                                    capabilitiesA02 = 1CJ.A02(capabilitiesA02, r10.A04(new int[]{3}));
                                                                }
                                                            } else {
                                                                capabilitiesA02 = 1CJ.A02(capabilitiesA02, r10.A04(new int[]{3}));
                                                            }
                                                        }
                                                        str2 = notesCreationFragment.A0U;
                                                        if (str2 == null) {
                                                            str2 = null;
                                                            str3 = notesCreationFragment.A0U;
                                                            r1 = notesCreationFragment.A0c;
                                                            jA01 = NotesCreationFragment.A01(notesCreationFragment);
                                                            musicData3 = notesCreationFragment.A0G;
                                                            if (musicData3 != null) {
                                                                lValueOf = Long.valueOf(musicData3.A01);
                                                                str4 = musicData3.A05;
                                                                boolValueOf = Boolean.valueOf(musicData3.A0G);
                                                                str5 = musicData3.A0C;
                                                                str6 = musicData3.A0B;
                                                                str7 = musicData3.A0A;
                                                                str8 = musicData3.A09;
                                                            } else {
                                                                lValueOf = null;
                                                                str4 = null;
                                                                boolValueOf = null;
                                                                str5 = null;
                                                                str6 = null;
                                                                str7 = null;
                                                                str8 = null;
                                                            }
                                                            l = notesCreationFragment.A0Q;
                                                            if (musicData3 != null) {
                                                                str9 = musicData3.A07;
                                                            } else {
                                                                str9 = null;
                                                            }
                                                            if (notesAudienceListTypeA05 != null) {
                                                                numValueOf = Integer.valueOf(notesAudienceListTypeA05.value);
                                                            } else {
                                                                numValueOf = null;
                                                            }
                                                            zA1T = 001.A1T(notesCreationFragment.A0E);
                                                            gIFMetadata2 = notesCreationFragment.A0A;
                                                            c2408LbV = notesCreationFragment.A0H;
                                                            if (c2408LbV != null) {
                                                                lValueOf2 = Long.valueOf(c2408LbV.A00);
                                                                notePresentation = null;
                                                            } else {
                                                                lValueOf2 = null;
                                                                notePresentation = notesCreationFragment.A0I;
                                                            }
                                                            notesSettingsCreationController3 = notesCreationFragment.A0J;
                                                            if (notesSettingsCreationController3 == null) {
                                                                csz.A0x("notesSettingsCreationController");
                                                            } else {
                                                                1G9.A06(new NotesCreationFragment$createNote$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), new NotesCreationFragment$createNote$2(noteTypeEnum, new C2492Ld0(gIFMetadata2, noteTypeEnum, notePresentation, null, capabilitiesA02, boolValueOf, numValueOf, lValueOf, l, lValueOf2, strA14, str4, str5, str6, str7, str8, str9, str2, null, listA1O, notesSettingsCreationController3.A01, null, null, jA01, zA1T, false, false), notesAudienceControlTypeA01, notesCreationFragment, str3, str2, str17, strA1B, listA1O, null, r1), 1EX.A08());
                                                                AbstractC1603L6w.A19(notesCreationFragment);
                                                                NotesCreationFragment.A0c(notesCreationFragment, NotesCreationFragment.A0f(notesCreationFragment));
                                                                r3 = (8i2) r4.get();
                                                                if (notesCreationFragment.A06 == null) {
                                                                    r3.A02 = true;
                                                                    8i2.A00(r3).markerPoint(913375233, "creation_screen_closed");
                                                                    8i2.A01(r3);
                                                                    return;
                                                                }
                                                                csz.A0x("fbUserSession");
                                                            }
                                                        } else {
                                                            notesSettingsCreationController4 = notesCreationFragment.A0J;
                                                            if (notesSettingsCreationController4 == null) {
                                                                csz.A0x("notesSettingsCreationController");
                                                            } else if (NotesSettingsCreationController.A01(notesSettingsCreationController4) == NotesAudienceControlType.CUSTOM) {
                                                                ro1 = (Ro1) 19I.A0F(notesCreationFragment.A11);
                                                                if (notesCreationFragment.A06 == null) {
                                                                    csz.A0x("fbUserSession");
                                                                } else {
                                                                    if (!18l.A1Z(ro1.A02() ? HqD.A1X(1B2.A06(), 72344231565606538L) : false)) {
                                                                        str2 = null;
                                                                    }
                                                                    str3 = notesCreationFragment.A0U;
                                                                    r1 = notesCreationFragment.A0c;
                                                                    jA01 = NotesCreationFragment.A01(notesCreationFragment);
                                                                    musicData3 = notesCreationFragment.A0G;
                                                                    if (musicData3 != null) {
                                                                        lValueOf = Long.valueOf(musicData3.A01);
                                                                        str4 = musicData3.A05;
                                                                        boolValueOf = Boolean.valueOf(musicData3.A0G);
                                                                        str5 = musicData3.A0C;
                                                                        str6 = musicData3.A0B;
                                                                        str7 = musicData3.A0A;
                                                                        str8 = musicData3.A09;
                                                                    } else {
                                                                        lValueOf = null;
                                                                        str4 = null;
                                                                        boolValueOf = null;
                                                                        str5 = null;
                                                                        str6 = null;
                                                                        str7 = null;
                                                                        str8 = null;
                                                                    }
                                                                    l = notesCreationFragment.A0Q;
                                                                    if (musicData3 != null) {
                                                                        str9 = musicData3.A07;
                                                                    } else {
                                                                        str9 = null;
                                                                    }
                                                                    if (notesAudienceListTypeA05 != null) {
                                                                        numValueOf = Integer.valueOf(notesAudienceListTypeA05.value);
                                                                    } else {
                                                                        numValueOf = null;
                                                                    }
                                                                    zA1T = 001.A1T(notesCreationFragment.A0E);
                                                                    gIFMetadata2 = notesCreationFragment.A0A;
                                                                    c2408LbV = notesCreationFragment.A0H;
                                                                    if (c2408LbV != null) {
                                                                        lValueOf2 = Long.valueOf(c2408LbV.A00);
                                                                        notePresentation = null;
                                                                    } else {
                                                                        lValueOf2 = null;
                                                                        notePresentation = notesCreationFragment.A0I;
                                                                    }
                                                                    notesSettingsCreationController3 = notesCreationFragment.A0J;
                                                                    if (notesSettingsCreationController3 == null) {
                                                                        csz.A0x("notesSettingsCreationController");
                                                                    } else {
                                                                        1G9.A06(new NotesCreationFragment$createNote$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), new NotesCreationFragment$createNote$2(noteTypeEnum, new C2492Ld0(gIFMetadata2, noteTypeEnum, notePresentation, null, capabilitiesA02, boolValueOf, numValueOf, lValueOf, l, lValueOf2, strA14, str4, str5, str6, str7, str8, str9, str2, null, listA1O, notesSettingsCreationController3.A01, null, null, jA01, zA1T, false, false), notesAudienceControlTypeA01, notesCreationFragment, str3, str2, str17, strA1B, listA1O, null, r1), 1EX.A08());
                                                                        AbstractC1603L6w.A19(notesCreationFragment);
                                                                        NotesCreationFragment.A0c(notesCreationFragment, NotesCreationFragment.A0f(notesCreationFragment));
                                                                        r3 = (8i2) r4.get();
                                                                        if (notesCreationFragment.A06 == null) {
                                                                            r3.A02 = true;
                                                                            8i2.A00(r3).markerPoint(913375233, "creation_screen_closed");
                                                                            8i2.A01(r3);
                                                                            return;
                                                                        }
                                                                        csz.A0x("fbUserSession");
                                                                    }
                                                                }
                                                            } else {
                                                                str2 = null;
                                                                str3 = notesCreationFragment.A0U;
                                                                r1 = notesCreationFragment.A0c;
                                                                jA01 = NotesCreationFragment.A01(notesCreationFragment);
                                                                musicData3 = notesCreationFragment.A0G;
                                                                if (musicData3 != null) {
                                                                    lValueOf = Long.valueOf(musicData3.A01);
                                                                    str4 = musicData3.A05;
                                                                    boolValueOf = Boolean.valueOf(musicData3.A0G);
                                                                    str5 = musicData3.A0C;
                                                                    str6 = musicData3.A0B;
                                                                    str7 = musicData3.A0A;
                                                                    str8 = musicData3.A09;
                                                                } else {
                                                                    lValueOf = null;
                                                                    str4 = null;
                                                                    boolValueOf = null;
                                                                    str5 = null;
                                                                    str6 = null;
                                                                    str7 = null;
                                                                    str8 = null;
                                                                }
                                                                l = notesCreationFragment.A0Q;
                                                                if (musicData3 != null) {
                                                                    str9 = musicData3.A07;
                                                                } else {
                                                                    str9 = null;
                                                                }
                                                                if (notesAudienceListTypeA05 != null) {
                                                                    numValueOf = Integer.valueOf(notesAudienceListTypeA05.value);
                                                                } else {
                                                                    numValueOf = null;
                                                                }
                                                                zA1T = 001.A1T(notesCreationFragment.A0E);
                                                                gIFMetadata2 = notesCreationFragment.A0A;
                                                                c2408LbV = notesCreationFragment.A0H;
                                                                if (c2408LbV != null) {
                                                                    lValueOf2 = Long.valueOf(c2408LbV.A00);
                                                                    notePresentation = null;
                                                                } else {
                                                                    lValueOf2 = null;
                                                                    notePresentation = notesCreationFragment.A0I;
                                                                }
                                                                notesSettingsCreationController3 = notesCreationFragment.A0J;
                                                                if (notesSettingsCreationController3 == null) {
                                                                    csz.A0x("notesSettingsCreationController");
                                                                } else {
                                                                    1G9.A06(new NotesCreationFragment$createNote$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), new NotesCreationFragment$createNote$2(noteTypeEnum, new C2492Ld0(gIFMetadata2, noteTypeEnum, notePresentation, null, capabilitiesA02, boolValueOf, numValueOf, lValueOf, l, lValueOf2, strA14, str4, str5, str6, str7, str8, str9, str2, null, listA1O, notesSettingsCreationController3.A01, null, null, jA01, zA1T, false, false), notesAudienceControlTypeA01, notesCreationFragment, str3, str2, str17, strA1B, listA1O, null, r1), 1EX.A08());
                                                                    AbstractC1603L6w.A19(notesCreationFragment);
                                                                    NotesCreationFragment.A0c(notesCreationFragment, NotesCreationFragment.A0f(notesCreationFragment));
                                                                    r3 = (8i2) r4.get();
                                                                    if (notesCreationFragment.A06 == null) {
                                                                        r3.A02 = true;
                                                                        8i2.A00(r3).markerPoint(913375233, "creation_screen_closed");
                                                                        8i2.A01(r3);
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
                                    }
                                } else {
                                    notesSettingsCreationController = notesCreationFragment.A0J;
                                    if (notesSettingsCreationController == null) {
                                        csz.A0x("notesSettingsCreationController");
                                    } else {
                                        notesAudienceControlTypeA01 = NotesSettingsCreationController.A01(notesSettingsCreationController);
                                        notesSettingsCreationController2 = notesCreationFragment.A0J;
                                        if (notesSettingsCreationController2 == null) {
                                            csz.A0x("notesSettingsCreationController");
                                        } else {
                                            notesAudienceListTypeA05 = notesSettingsCreationController2.A05(NotesSettingsCreationController.A01(notesSettingsCreationController2));
                                            r2 = (8i2) r4.get();
                                            if (notesCreationFragment.A06 == null) {
                                                csz.A0x("fbUserSession");
                                            } else {
                                                8i2.A00(r2).markerAnnotate(913375233, "note_type", noteTypeEnum.value);
                                                8i2.A00((8i2) r4.get()).markerAnnotate(913375233, "audience_type", notesAudienceControlTypeA01.value);
                                                ((8i2) r4.get()).A00 = strA14 != null ? strA14 : "";
                                                notesMentionsController = notesCreationFragment.A0C;
                                                if (notesMentionsController == null) {
                                                    csz.A0x("mentionsController");
                                                } else {
                                                    strA1B = notesCreationFragment.A0T;
                                                    musicData = notesCreationFragment.A0G;
                                                    if (noteTypeEnum.ordinal() == 1) {
                                                        str10 = null;
                                                        if (musicData != null) {
                                                            str11 = musicData.A0C;
                                                            str10 = musicData.A0B;
                                                        } else {
                                                            str11 = null;
                                                        }
                                                        strA1B = 0SF.A1B("🎵 ", str11, "\n", str10, "\n", strA1B);
                                                    }
                                                    listA1O = QJb.A1O(notesMentionsController.A03);
                                                    190.A03(247537);
                                                    str = notesCreationFragment.A0T;
                                                    if (str == null) {
                                                        str = "";
                                                    }
                                                    musicData2 = notesCreationFragment.A0G;
                                                    if (musicData2 != null) {
                                                        j = musicData2.A01;
                                                    } else {
                                                        j = 0;
                                                    }
                                                    Long l4 = notesCreationFragment.A0Q;
                                                    if (l4 != null) {
                                                    }
                                                    gIFMetadata = notesCreationFragment.A0A;
                                                    if (gIFMetadata != null) {
                                                        obj = gIFMetadata.A00().get("gif_url");
                                                    } else {
                                                        obj = null;
                                                    }
                                                    String strValueOf2 = String.valueOf(obj);
                                                    note = notesCreationFragment.A0B;
                                                    note2 = null;
                                                    if (note != null) {
                                                        note2 = note;
                                                    }
                                                    r10 = Capabilities.A01;
                                                    capabilitiesA02 = Capabilities.A02;
                                                    if (note2 != null) {
                                                        capabilitiesA02 = 1CJ.A02(capabilitiesA02, r10.A04(new int[]{2}));
                                                        if (!str.equals(note2.A0M)) {
                                                            capabilitiesA02 = 1CJ.A02(capabilitiesA02, r10.A04(new int[]{3}));
                                                        } else {
                                                            capabilitiesA02 = 1CJ.A02(capabilitiesA02, r10.A04(new int[]{3}));
                                                        }
                                                    }
                                                    str2 = notesCreationFragment.A0U;
                                                    if (str2 == null) {
                                                        str2 = null;
                                                        str3 = notesCreationFragment.A0U;
                                                        r1 = notesCreationFragment.A0c;
                                                        jA01 = NotesCreationFragment.A01(notesCreationFragment);
                                                        musicData3 = notesCreationFragment.A0G;
                                                        if (musicData3 != null) {
                                                            lValueOf = Long.valueOf(musicData3.A01);
                                                            str4 = musicData3.A05;
                                                            boolValueOf = Boolean.valueOf(musicData3.A0G);
                                                            str5 = musicData3.A0C;
                                                            str6 = musicData3.A0B;
                                                            str7 = musicData3.A0A;
                                                            str8 = musicData3.A09;
                                                        } else {
                                                            lValueOf = null;
                                                            str4 = null;
                                                            boolValueOf = null;
                                                            str5 = null;
                                                            str6 = null;
                                                            str7 = null;
                                                            str8 = null;
                                                        }
                                                        l = notesCreationFragment.A0Q;
                                                        if (musicData3 != null) {
                                                            str9 = musicData3.A07;
                                                        } else {
                                                            str9 = null;
                                                        }
                                                        if (notesAudienceListTypeA05 != null) {
                                                            numValueOf = Integer.valueOf(notesAudienceListTypeA05.value);
                                                        } else {
                                                            numValueOf = null;
                                                        }
                                                        zA1T = 001.A1T(notesCreationFragment.A0E);
                                                        gIFMetadata2 = notesCreationFragment.A0A;
                                                        c2408LbV = notesCreationFragment.A0H;
                                                        if (c2408LbV != null) {
                                                            lValueOf2 = Long.valueOf(c2408LbV.A00);
                                                            notePresentation = null;
                                                        } else {
                                                            lValueOf2 = null;
                                                            notePresentation = notesCreationFragment.A0I;
                                                        }
                                                        notesSettingsCreationController3 = notesCreationFragment.A0J;
                                                        if (notesSettingsCreationController3 == null) {
                                                            csz.A0x("notesSettingsCreationController");
                                                        } else {
                                                            1G9.A06(new NotesCreationFragment$createNote$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), new NotesCreationFragment$createNote$2(noteTypeEnum, new C2492Ld0(gIFMetadata2, noteTypeEnum, notePresentation, null, capabilitiesA02, boolValueOf, numValueOf, lValueOf, l, lValueOf2, strA14, str4, str5, str6, str7, str8, str9, str2, null, listA1O, notesSettingsCreationController3.A01, null, null, jA01, zA1T, false, false), notesAudienceControlTypeA01, notesCreationFragment, str3, str2, str17, strA1B, listA1O, null, r1), 1EX.A08());
                                                            AbstractC1603L6w.A19(notesCreationFragment);
                                                            NotesCreationFragment.A0c(notesCreationFragment, NotesCreationFragment.A0f(notesCreationFragment));
                                                            r3 = (8i2) r4.get();
                                                            if (notesCreationFragment.A06 == null) {
                                                                r3.A02 = true;
                                                                8i2.A00(r3).markerPoint(913375233, "creation_screen_closed");
                                                                8i2.A01(r3);
                                                                return;
                                                            }
                                                            csz.A0x("fbUserSession");
                                                        }
                                                    } else {
                                                        notesSettingsCreationController4 = notesCreationFragment.A0J;
                                                        if (notesSettingsCreationController4 == null) {
                                                            csz.A0x("notesSettingsCreationController");
                                                        } else if (NotesSettingsCreationController.A01(notesSettingsCreationController4) == NotesAudienceControlType.CUSTOM) {
                                                            ro1 = (Ro1) 19I.A0F(notesCreationFragment.A11);
                                                            if (notesCreationFragment.A06 == null) {
                                                                csz.A0x("fbUserSession");
                                                            } else {
                                                                if (!18l.A1Z(ro1.A02() ? HqD.A1X(1B2.A06(), 72344231565606538L) : false)) {
                                                                    str2 = null;
                                                                }
                                                                str3 = notesCreationFragment.A0U;
                                                                r1 = notesCreationFragment.A0c;
                                                                jA01 = NotesCreationFragment.A01(notesCreationFragment);
                                                                musicData3 = notesCreationFragment.A0G;
                                                                if (musicData3 != null) {
                                                                    lValueOf = Long.valueOf(musicData3.A01);
                                                                    str4 = musicData3.A05;
                                                                    boolValueOf = Boolean.valueOf(musicData3.A0G);
                                                                    str5 = musicData3.A0C;
                                                                    str6 = musicData3.A0B;
                                                                    str7 = musicData3.A0A;
                                                                    str8 = musicData3.A09;
                                                                } else {
                                                                    lValueOf = null;
                                                                    str4 = null;
                                                                    boolValueOf = null;
                                                                    str5 = null;
                                                                    str6 = null;
                                                                    str7 = null;
                                                                    str8 = null;
                                                                }
                                                                l = notesCreationFragment.A0Q;
                                                                if (musicData3 != null) {
                                                                    str9 = musicData3.A07;
                                                                } else {
                                                                    str9 = null;
                                                                }
                                                                if (notesAudienceListTypeA05 != null) {
                                                                    numValueOf = Integer.valueOf(notesAudienceListTypeA05.value);
                                                                } else {
                                                                    numValueOf = null;
                                                                }
                                                                zA1T = 001.A1T(notesCreationFragment.A0E);
                                                                gIFMetadata2 = notesCreationFragment.A0A;
                                                                c2408LbV = notesCreationFragment.A0H;
                                                                if (c2408LbV != null) {
                                                                    lValueOf2 = Long.valueOf(c2408LbV.A00);
                                                                    notePresentation = null;
                                                                } else {
                                                                    lValueOf2 = null;
                                                                    notePresentation = notesCreationFragment.A0I;
                                                                }
                                                                notesSettingsCreationController3 = notesCreationFragment.A0J;
                                                                if (notesSettingsCreationController3 == null) {
                                                                    csz.A0x("notesSettingsCreationController");
                                                                } else {
                                                                    1G9.A06(new NotesCreationFragment$createNote$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), new NotesCreationFragment$createNote$2(noteTypeEnum, new C2492Ld0(gIFMetadata2, noteTypeEnum, notePresentation, null, capabilitiesA02, boolValueOf, numValueOf, lValueOf, l, lValueOf2, strA14, str4, str5, str6, str7, str8, str9, str2, null, listA1O, notesSettingsCreationController3.A01, null, null, jA01, zA1T, false, false), notesAudienceControlTypeA01, notesCreationFragment, str3, str2, str17, strA1B, listA1O, null, r1), 1EX.A08());
                                                                    AbstractC1603L6w.A19(notesCreationFragment);
                                                                    NotesCreationFragment.A0c(notesCreationFragment, NotesCreationFragment.A0f(notesCreationFragment));
                                                                    r3 = (8i2) r4.get();
                                                                    if (notesCreationFragment.A06 == null) {
                                                                        r3.A02 = true;
                                                                        8i2.A00(r3).markerPoint(913375233, "creation_screen_closed");
                                                                        8i2.A01(r3);
                                                                        return;
                                                                    }
                                                                    csz.A0x("fbUserSession");
                                                                }
                                                            }
                                                        } else {
                                                            str2 = null;
                                                            str3 = notesCreationFragment.A0U;
                                                            r1 = notesCreationFragment.A0c;
                                                            jA01 = NotesCreationFragment.A01(notesCreationFragment);
                                                            musicData3 = notesCreationFragment.A0G;
                                                            if (musicData3 != null) {
                                                                lValueOf = Long.valueOf(musicData3.A01);
                                                                str4 = musicData3.A05;
                                                                boolValueOf = Boolean.valueOf(musicData3.A0G);
                                                                str5 = musicData3.A0C;
                                                                str6 = musicData3.A0B;
                                                                str7 = musicData3.A0A;
                                                                str8 = musicData3.A09;
                                                            } else {
                                                                lValueOf = null;
                                                                str4 = null;
                                                                boolValueOf = null;
                                                                str5 = null;
                                                                str6 = null;
                                                                str7 = null;
                                                                str8 = null;
                                                            }
                                                            l = notesCreationFragment.A0Q;
                                                            if (musicData3 != null) {
                                                                str9 = musicData3.A07;
                                                            } else {
                                                                str9 = null;
                                                            }
                                                            if (notesAudienceListTypeA05 != null) {
                                                                numValueOf = Integer.valueOf(notesAudienceListTypeA05.value);
                                                            } else {
                                                                numValueOf = null;
                                                            }
                                                            zA1T = 001.A1T(notesCreationFragment.A0E);
                                                            gIFMetadata2 = notesCreationFragment.A0A;
                                                            c2408LbV = notesCreationFragment.A0H;
                                                            if (c2408LbV != null) {
                                                                lValueOf2 = Long.valueOf(c2408LbV.A00);
                                                                notePresentation = null;
                                                            } else {
                                                                lValueOf2 = null;
                                                                notePresentation = notesCreationFragment.A0I;
                                                            }
                                                            notesSettingsCreationController3 = notesCreationFragment.A0J;
                                                            if (notesSettingsCreationController3 == null) {
                                                                csz.A0x("notesSettingsCreationController");
                                                            } else {
                                                                1G9.A06(new NotesCreationFragment$createNote$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), new NotesCreationFragment$createNote$2(noteTypeEnum, new C2492Ld0(gIFMetadata2, noteTypeEnum, notePresentation, null, capabilitiesA02, boolValueOf, numValueOf, lValueOf, l, lValueOf2, strA14, str4, str5, str6, str7, str8, str9, str2, null, listA1O, notesSettingsCreationController3.A01, null, null, jA01, zA1T, false, false), notesAudienceControlTypeA01, notesCreationFragment, str3, str2, str17, strA1B, listA1O, null, r1), 1EX.A08());
                                                                AbstractC1603L6w.A19(notesCreationFragment);
                                                                NotesCreationFragment.A0c(notesCreationFragment, NotesCreationFragment.A0f(notesCreationFragment));
                                                                r3 = (8i2) r4.get();
                                                                if (notesCreationFragment.A06 == null) {
                                                                    r3.A02 = true;
                                                                    8i2.A00(r3).markerPoint(913375233, "creation_screen_closed");
                                                                    8i2.A01(r3);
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
                                }
                            }
                        }
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6744NTn
    public void FB8(String str) throws 0S4 {
        NotesCreationFragment notesCreationFragment = this.A01;
        if (notesCreationFragment.A0j) {
            notesCreationFragment.A0j = false;
        } else {
            NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0M;
            if (notesCreationScreenInfoManager == null) {
                AbstractC1600L6t.A18();
                throw 0S4.createAndThrow();
            }
            notesCreationScreenInfoManager.A03();
        }
        notesCreationFragment.A0T = str;
        C2524Lds c2524Lds = this.A00;
        if (c2524Lds.A0B && str.length() > 0) {
            NotesCreationFragment.A0K(C2524Lds.A03(c2524Lds, null, null, null, null, null, 64511, false, false, false, false), notesCreationFragment);
        }
        NotesCreationFragment.A0b(notesCreationFragment);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6744NTn
    public void FBI(int i, int i2) throws 0S4 {
        NotesCreationFragment notesCreationFragment = this.A01;
        C5423Mpe c5423Mpe = notesCreationFragment.A0L;
        if (c5423Mpe == null) {
            csz.A0x("textWatcher");
            throw 0S4.createAndThrow();
        }
        String str = notesCreationFragment.A0T;
        1G9.A06(1EX.A01(), new YQR(str, c5423Mpe, (5Bx) null, i, i2, 3), c5423Mpe.A07);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6744NTn
    public void FEz(String str, String str2) throws 0S4 {
        csz.A0o(str2);
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesMentionsController notesMentionsController = notesCreationFragment.A0C;
        if (notesMentionsController == null) {
            csz.A0x("mentionsController");
        } else {
            LithoView lithoView = notesCreationFragment.A07;
            if (lithoView != null) {
                notesMentionsController.A04(lithoView.A0B, notesCreationFragment.A14, null, str, str2, null, null, L8W.A03(notesCreationFragment, 161));
                return;
            }
            Fv3.A18();
        }
        throw 0S4.createAndThrow();
    }
}
