package X;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsOverlayView;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import com.facebook.presence.note.ui.consumption.reactions.NotesReactionsManager;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MwV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5846MwV implements Ho9 {
    public final int $t;
    public final Object A00;

    public C5846MwV(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void AXx() throws 0S4 {
        if (this.$t != 0) {
            ((C4720MaY) this.A00).A02();
        } else {
            L9j.A06((L9j) this.A00);
        }
    }

    public LifecycleOwner Boi() {
        return (LifecycleOwner) (this.$t != 0 ? ((C4720MaY) this.A00).A05 : (Fragment) this.A00).mViewLifecycleOwnerLiveData.getValue();
    }

    public /* synthetic */ boolean EFM(int i) {
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void EWm(String str) throws 0S4 {
        if (this.$t == 0) {
            Fragment fragment = (L9j) this.A00;
            C5027Mfe c5027Mfe = fragment.A0D;
            if (c5027Mfe == null) {
                csz.A0x("notesMusicPlayerController");
            } else {
                if (c5027Mfe.A01) {
                    NotesMusicGrootComponent.Companion.A00(PlayerOrigin.A0O, str);
                    c5027Mfe.A00 = false;
                }
                L9j.A09(fragment);
                L9j.A06(fragment);
                InterfaceC0780KpV interfaceC0780KpV = (InterfaceC0780KpV) 190.A03(131448);
                FbUserSession fbUserSession = fragment.A04;
                Note note = null;
                if (fbUserSession == null) {
                    18k.A1I();
                } else {
                    MsgrNoteEntryPoint msgrNoteEntryPoint = MsgrNoteEntryPoint.A08;
                    8eU r5 = 8eU.A0W;
                    2lG r4 = 2lG.A1g;
                    if (L9j.A0A(fragment) || (note = fragment.A0A) != null) {
                        interfaceC0780KpV.E8J(fragment, r4, r5, msgrNoteEntryPoint, fbUserSession, note, L7B.A06(87), L7B.A06(88));
                        return;
                    }
                    AbstractC1600L6t.A19();
                }
            }
            throw 0S4.createAndThrow();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void EhN(int i) throws 0S4 {
        Function0 function0;
        if (this.$t != 0) {
            C4720MaY c4720MaY = (C4720MaY) this.A00;
            if (c4720MaY.A0J) {
                c4720MaY.A02();
                return;
            }
            c4720MaY.A0J = true;
            c4720MaY.A01();
            C5089Mgo c5089Mgo = c4720MaY.A0E;
            c5089Mgo.A02(c5089Mgo.A01, 32);
            int dimensionPixelSize = i + c4720MaY.A00.getResources().getDimensionPixelSize(2132410453);
            LinearLayout linearLayout = c4720MaY.A04;
            if (linearLayout != null) {
                linearLayout.setPadding(0, 0, 0, dimensionPixelSize);
            }
            FrameLayout frameLayout = c4720MaY.A03;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
                return;
            }
            return;
        }
        L9j l9j = (L9j) this.A00;
        if (!l9j.A0N) {
            l9j.A0N = true;
            LithoView lithoView = l9j.A07;
            if (lithoView != null) {
                lithoView.clearFocus();
            }
            C5045Mfw c5045Mfw = l9j.A0E;
            if (c5045Mfw != null && (function0 = c5045Mfw.A09) != null) {
                function0.invoke();
            }
            L9j.A05(l9j);
            C5089Mgo c5089Mgo2 = l9j.A0F;
            if (c5089Mgo2 == null) {
                csz.A0x("consumptionViewController");
            } else {
                c5089Mgo2.A02(((Fragment) l9j).mView, 32);
                int dimensionPixelSize2 = i + 7Bs.A0A(l9j).getDimensionPixelSize(2132410453);
                LinearLayout linearLayout2 = l9j.A03;
                if (linearLayout2 != null) {
                    linearLayout2.setPadding(0, 0, 0, dimensionPixelSize2);
                }
                FrameLayout frameLayout2 = l9j.A02;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                }
            }
            throw 0S4.createAndThrow();
        }
        L9j.A06(l9j);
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
                boolean z = gdf.A0C;
                UAF uaf = gdf.A04;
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
                        2bM r7 = 2bM.A0A;
                        2bQ r9 = 2bQ.A07;
                        2lG r5 = 2lG.A0X;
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:21:0x00af  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:25:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:41:0x0104  */
    /* JADX WARN: Code duplicated, block: B:42:0x0109  */
    public void EzE(View view, C2486Lcu c2486Lcu, String str) throws 0S4 {
        Context context;
        FbUserSession fbUserSession;
        Note note;
        boolean zA00;
        Note note2;
        boolean zA01;
        GDF gdf;
        Context context2;
        int i = this.$t;
        csz.A0f(c2486Lcu);
        if (i != 0) {
            C4720MaY c4720MaY = (C4720MaY) this.A00;
            C4720MaY.A00(2bQ.A07, c4720MaY, 14);
            4ax r11 = (4ax) ANS.A0j(c4720MaY.A0I.getValue());
            NotePromptResponse notePromptResponse = c4720MaY.A0C;
            long j = notePromptResponse.A01;
            long jA08 = AbstractC1603L6w.A08(notePromptResponse.A03);
            r11.A0J(2lG.A1b, c4720MaY.A0D.A00(), j, jA08);
            MontageViewerReactionsOverlayView montageViewerReactionsOverlayView = c4720MaY.A0B;
            Context context3 = c4720MaY.A00;
            FbUserSession fbUserSession2 = c4720MaY.A06;
            boolean zA1U = 18m.A1U(context3, fbUserSession2);
            String strValueOf = String.valueOf(c4720MaY.A0C.A01);
            190.A03(100205);
            new NotesReactionsManager(fbUserSession2, context3).A04(str, strValueOf, (String) null, (String) null);
            C5089Mgo.A00(view, montageViewerReactionsOverlayView, c4720MaY.A0D, str, zA1U);
            190.A03(213720);
            AbstractC1600L6t.A1I(context3, 2132036125);
            return;
        }
        L9j l9j = (L9j) this.A00;
        C5075MgX c5075MgX = l9j.A0b;
        Note note3 = l9j.A0A;
        if (note3 == null) {
            AbstractC1600L6t.A19();
        } else if (c5075MgX.A00(AbstractC1600L6t.A10(note3))) {
            context = l9j.A00;
            if (context == null) {
                csz.A0x("context");
            } else {
                fbUserSession = l9j.A04;
                if (fbUserSession == null) {
                    18k.A1I();
                } else {
                    note = l9j.A0A;
                    if (note == null) {
                        csz.A0x("note");
                    } else {
                        zA00 = note.A0D.A00(0);
                        AbstractC4497MRx.A00(context, fbUserSession, note, c2486Lcu, str, AbstractC1600L6t.A10(note), zA00, false);
                        note2 = l9j.A0A;
                        if (note2 == null) {
                            csz.A0x("note");
                        } else {
                            zA01 = 7MZ.A00(note2);
                            if (l9j.A0F == null) {
                                csz.A0x("consumptionViewController");
                            } else {
                                gdf = l9j.A0C;
                                if (gdf == null) {
                                    C5089Mgo.A00(view, l9j.A08, gdf, str, zA01);
                                    if (zA00) {
                                        190.A03(213720);
                                        context2 = l9j.A00;
                                        if (context2 == null) {
                                            csz.A0x("context");
                                        } else {
                                            AbstractC1600L6t.A1I(context2, 2132036125);
                                        }
                                    }
                                    L9j.A04(EnumC4144MDn.REACTION, l9j);
                                    return;
                                }
                                AbstractC1600L6t.A1H();
                            }
                        }
                    }
                }
            }
        } else {
            190.A03(98874);
            if (l9j.A04 == null) {
                18k.A1I();
            } else {
                if (18k.A1Y(1B2.A06(), 72342522188606990L)) {
                    return;
                }
                context = l9j.A00;
                if (context == null) {
                    csz.A0x("context");
                } else {
                    fbUserSession = l9j.A04;
                    if (fbUserSession == null) {
                        18k.A1I();
                    } else {
                        note = l9j.A0A;
                        if (note == null) {
                            csz.A0x("note");
                        } else {
                            zA00 = note.A0D.A00(0);
                            AbstractC4497MRx.A00(context, fbUserSession, note, c2486Lcu, str, AbstractC1600L6t.A10(note), zA00, false);
                            note2 = l9j.A0A;
                            if (note2 == null) {
                                csz.A0x("note");
                            } else {
                                zA01 = 7MZ.A00(note2);
                                if (l9j.A0F == null) {
                                    csz.A0x("consumptionViewController");
                                } else {
                                    gdf = l9j.A0C;
                                    if (gdf == null) {
                                        C5089Mgo.A00(view, l9j.A08, gdf, str, zA01);
                                        if (zA00) {
                                            190.A03(213720);
                                            context2 = l9j.A00;
                                            if (context2 == null) {
                                                csz.A0x("context");
                                            } else {
                                                AbstractC1600L6t.A1I(context2, 2132036125);
                                            }
                                        }
                                        L9j.A04(EnumC4144MDn.REACTION, l9j);
                                        return;
                                    }
                                    AbstractC1600L6t.A1H();
                                }
                            }
                        }
                    }
                }
            }
        }
        throw 0S4.createAndThrow();
    }

    public /* synthetic */ void F0t() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x008b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0093  */
    public void F0u(int i) throws 0S4 {
        L9j l9j;
        2lG r4;
        if (this.$t != 0) {
            C4720MaY c4720MaY = (C4720MaY) this.A00;
            C4720MaY.A00(2bQ.A0S, c4720MaY, i);
            4ax r3 = (4ax) ANS.A0j(c4720MaY.A0I.getValue());
            NotePromptResponse notePromptResponse = c4720MaY.A0C;
            long j = notePromptResponse.A01;
            long jA08 = AbstractC1603L6w.A08(notePromptResponse.A03);
            2qm r5 = c4720MaY.A0D.A00();
            if (i == 13) {
                r4 = 2lG.A1o;
            } else if (i == 14) {
                r4 = 2lG.A1b;
            } else if (i != 17) {
                r4 = i != 18 ? null : 2lG.A1v;
            } else {
                r4 = 2lG.A0y;
            }
            r3.A0J(r4, r5, j, jA08);
            if (i == 17 || i == 18) {
                Fv7.A19(c4720MaY.A01, c4720MaY.A02);
                return;
            }
            return;
        }
        if (i == 17 || i == 18) {
            L9j l9j2 = (L9j) this.A00;
            View view = ((Fragment) l9j2).mView;
            if (view == null) {
                l9j = (L9j) this.A00;
                19I.A0H(l9j.A0a);
                if (l9j.A04 != null) {
                    if (Fzg.A00() != 0Rv.A00) {
                        19I.A0H(l9j.A0Z);
                    }
                    L9j.A04(EnumC4144MDn.REPLY, l9j);
                    return;
                }
                18k.A1I();
            } else {
                InputMethodManager inputMethodManager = l9j2.A01;
                if (inputMethodManager == null) {
                    AbstractC1600L6t.A1G();
                } else {
                    Fv7.A19(view, inputMethodManager);
                    l9j = (L9j) this.A00;
                    19I.A0H(l9j.A0a);
                    if (l9j.A04 != null) {
                        if (Fzg.A00() != 0Rv.A00) {
                            19I.A0H(l9j.A0Z);
                        }
                        L9j.A04(EnumC4144MDn.REPLY, l9j);
                        return;
                    }
                    18k.A1I();
                }
            }
        } else {
            l9j = (L9j) this.A00;
            19I.A0H(l9j.A0a);
            if (l9j.A04 != null) {
                if (Fzg.A00() != 0Rv.A00) {
                    19I.A0H(l9j.A0Z);
                }
                L9j.A04(EnumC4144MDn.REPLY, l9j);
                return;
            }
            18k.A1I();
        }
        throw 0S4.createAndThrow();
    }

    public void FBD() {
        C5045Mfw c5045Mfw;
        Function0 function0;
        if (this.$t != 0 || (c5045Mfw = ((L9j) this.A00).A0E) == null || !c5045Mfw.A0D || (function0 = c5045Mfw.A0A) == null) {
            return;
        }
        function0.invoke();
    }

    public void FBE() {
        Function0 function0;
        if (this.$t != 0) {
            LithoView lithoView = ((C4720MaY) this.A00).A0A;
            if (lithoView != null) {
                lithoView.A18(true);
                return;
            }
            return;
        }
        L9j l9j = (L9j) this.A00;
        LithoView lithoView2 = l9j.A07;
        if (lithoView2 != null) {
            lithoView2.A18(true);
        }
        C4643MXr c4643MXr = (C4643MXr) l9j.A0f.getValue();
        if (c4643MXr != null && 18m.A1V(c4643MXr.A01, true)) {
            c4643MXr.A01 = 001.A0L();
        }
        C5045Mfw c5045Mfw = l9j.A0E;
        if (c5045Mfw == null || !c5045Mfw.A0D || (function0 = c5045Mfw.A09) == null) {
            return;
        }
        function0.invoke();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void FBF() throws 0S4 {
        if (this.$t == 0) {
            L9j l9j = (L9j) this.A00;
            if (l9j.A0N) {
                L9j.A06(l9j);
            }
        }
    }

    public /* synthetic */ boolean FsP() {
        return false;
    }
}
