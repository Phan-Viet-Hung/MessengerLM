package X;

import androidx.fragment.app.Fragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import com.facebook.presence.note.ui.consumption.NoteViewerActionSheetFragment;
import com.facebook.user.model.User;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mvx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5813Mvx implements InterfaceC6737NTf {
    public WeakReference A00;

    @Override // X.InterfaceC6737NTf
    public void Ao0() {
        L9j l9j = (L9j) this.A00.get();
        if (l9j != null) {
            L9j.A05(l9j);
            l9j.A1j();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6737NTf
    public void Dqa() throws 0S4 {
        L9j l9j = (L9j) this.A00.get();
        if (l9j != null) {
            L9j.A06(l9j);
            L9j.A05(l9j);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6737NTf
    public void EJg(2bM r32, User user) throws 0S4 {
        csz.A0n(user);
        L9j l9j = (L9j) this.A00.get();
        if (l9j != null) {
            AbstractC1602L6v.A0n(((C4620MWu) 190.A03(131443)).A00).markerEnd(91365879, (short) 2);
            4ax r7 = l9j.A0B;
            if (r7 == null) {
                AbstractC1600L6t.A1C();
            } else {
                GDF gdf = l9j.A0C;
                if (gdf == null) {
                    csz.A0x("consumptionViewDataModel");
                } else {
                    8eU r15 = gdf.A03;
                    Integer num = gdf.A0A;
                    UAF uaf = gdf.A04;
                    boolean z = gdf.A0C;
                    Note note = l9j.A0A;
                    if (note == null) {
                        csz.A0x("note");
                    } else {
                        long j = note.A05;
                        long jA0H = AbstractC1602L6v.A0H(gdf);
                        Note note2 = l9j.A0A;
                        if (note2 == null) {
                            csz.A0x("note");
                        } else {
                            long j2 = note2.A07;
                            2bQ r18 = 2bQ.A16;
                            GDF gdf2 = l9j.A0C;
                            if (gdf2 == null) {
                                csz.A0x("consumptionViewDataModel");
                            } else {
                                4ax.A06((2lG) null, r15, r32, uaf, r18, gdf2.A00(), r7, num, gdf2.A00, j, jA0H, j2, z, gdf2.A0B);
                                l9j.A0M = true;
                                GDF gdf3 = l9j.A0C;
                                if (gdf3 != null) {
                                    ThreadKey threadKey = gdf3.A05;
                                    if (threadKey != null) {
                                        l9j.A0L.invoke(user, threadKey);
                                        return;
                                    }
                                    return;
                                }
                                csz.A0x("consumptionViewDataModel");
                            }
                        }
                    }
                }
            }
            throw 0S4.createAndThrow();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6737NTf
    public void ELy() throws 0S4 {
        Function0 function0;
        L9j l9j = (L9j) this.A00.get();
        if (l9j != null) {
            C5027Mfe c5027Mfe = l9j.A0D;
            if (c5027Mfe == null) {
                csz.A0x("notesMusicPlayerController");
            } else {
                Note note = l9j.A0A;
                if (note == null) {
                    AbstractC1600L6t.A19();
                } else {
                    C5027Mfe.A00(note, c5027Mfe);
                    L9j.A09(l9j);
                    C5045Mfw c5045Mfw = l9j.A0E;
                    if (c5045Mfw != null && c5045Mfw.A0D && (function0 = l9j.A0J) != null) {
                        function0.invoke();
                    }
                    Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                    GDF gdf = l9j.A0C;
                    if (gdf == null) {
                        csz.A0x("consumptionViewDataModel");
                    } else {
                        ThreadKey threadKey = gdf.A05;
                        if (threadKey == null) {
                            throw 001.A0Q("threadKey required");
                        }
                        Note note2 = l9j.A0A;
                        if (note2 != null) {
                            NoteViewerActionSheetFragment noteViewerActionSheetFragmentA03 = NoteViewerActionSheetFragment.A03(gdf.A03, gdf.A04, threadKey, gdf.A00(), note2, (InterfaceC6737NTf) l9j.A0e.getValue(), gdf.A08, gdf.A00, gdf.A0C, gdf.A0B);
                            0YG r0 = ((Fragment) l9j).mFragmentManager;
                            csz.A0a(r0);
                            noteViewerActionSheetFragmentA03.A25(r0);
                            return;
                        }
                        AbstractC1600L6t.A19();
                    }
                }
            }
            throw 0S4.createAndThrow();
        }
    }

    @Override // X.InterfaceC6737NTf
    public void ELz() {
        C5045Mfw c5045Mfw;
        Function0 function0;
        L9j l9j = (L9j) this.A00.get();
        if (l9j == null || (c5045Mfw = l9j.A0E) == null || !c5045Mfw.A0D || (function0 = l9j.A0K) == null) {
            return;
        }
        function0.invoke();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6737NTf
    public void Ect() throws 0S4 {
        L9j l9j = (L9j) this.A00.get();
        if (l9j != null) {
            L9j.A05(l9j);
            l9j.A1j();
            4ax r11 = l9j.A0B;
            if (r11 == null) {
                AbstractC1600L6t.A1C();
            } else {
                GDF gdf = l9j.A0C;
                if (gdf == null) {
                    csz.A0x("consumptionViewDataModel");
                } else {
                    8eU r6 = gdf.A03;
                    Integer num = gdf.A0A;
                    UAF uaf = gdf.A04;
                    boolean z = gdf.A0C;
                    Note note = l9j.A0A;
                    if (note == null) {
                        csz.A0x("note");
                    } else {
                        long j = note.A05;
                        long jA0H = AbstractC1602L6v.A0H(gdf);
                        Note note2 = l9j.A0A;
                        if (note2 == null) {
                            csz.A0x("note");
                        } else {
                            long j2 = note2.A07;
                            2bM r7 = 2bM.A0B;
                            2bQ r9 = 2bQ.A07;
                            2lG r5 = 2lG.A0U;
                            GDF gdf2 = l9j.A0C;
                            if (gdf2 != null) {
                                4ax.A06(r5, r6, r7, uaf, r9, gdf2.A00(), r11, num, gdf2.A00, j, jA0H, j2, z, gdf2.A0B);
                                return;
                            }
                            csz.A0x("consumptionViewDataModel");
                        }
                    }
                }
            }
            throw 0S4.createAndThrow();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6737NTf
    public void Er0() throws 0S4 {
        L9j l9j = (L9j) this.A00.get();
        if (l9j != null) {
            C5027Mfe c5027Mfe = l9j.A0D;
            if (c5027Mfe == null) {
                csz.A0x("notesMusicPlayerController");
                throw 0S4.createAndThrow();
            }
            Note note = l9j.A0A;
            if (note == null) {
                csz.A0x("note");
                throw 0S4.createAndThrow();
            }
            String strValueOf = String.valueOf(note.A09);
            int i = (int) note.A08;
            if (c5027Mfe.A01) {
                NotesMusicGrootComponent.Companion companion = Tk1.A07;
                PlayerOrigin playerOrigin = PlayerOrigin.A0O;
                NotesMusicGrootComponent.Companion.A04(playerOrigin, strValueOf, i);
                companion.A07(playerOrigin, (Integer) null, strValueOf);
                c5027Mfe.A00 = true;
            }
            L9j.A09(l9j);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6737NTf
    public void Er1() throws 0S4 {
        L9j l9j = (L9j) this.A00.get();
        if (l9j != null) {
            C5027Mfe c5027Mfe = l9j.A0D;
            if (c5027Mfe == null) {
                csz.A0x("notesMusicPlayerController");
            } else {
                Note note = l9j.A0A;
                if (note != null) {
                    C5027Mfe.A00(note, c5027Mfe);
                    L9j.A09(l9j);
                    return;
                }
                AbstractC1600L6t.A19();
            }
            throw 0S4.createAndThrow();
        }
    }
}
