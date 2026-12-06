package X;

import androidx.fragment.app.Fragment;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.closefriendsfeed.fragment.CloseFriendsFeedFragmentNavigation;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import com.facebook.presence.note.repository.NotesRepository;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: renamed from: X.NGr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6443NGr extends Vuz implements fum {
    public final int $t;
    public int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6443NGr(Object obj, Object obj2, Object obj3, 5Bx r5, int i, long j) {
        super(2, r5);
        this.$t = i;
        this.A04 = obj3;
        this.A01 = j;
        this.A02 = obj;
        this.A03 = obj2;
    }

    public final 5Bx create(Object obj, 5Bx r10) {
        Object obj2;
        long j;
        Object obj3;
        Object obj4;
        int i;
        if (this.$t != 0) {
            obj3 = this.A02;
            obj4 = this.A03;
            j = this.A01;
            obj2 = this.A04;
            i = 1;
        } else {
            obj2 = this.A04;
            j = this.A01;
            obj3 = this.A02;
            obj4 = this.A03;
            i = 0;
        }
        return new C6443NGr(obj3, obj4, obj2, r10, i, j);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Unit unit;
        Object objApB = obj;
        if (this.$t != 0) {
            1HI r8 = 1HI.A02;
            if (this.A00 != 0) {
                04M.A01(objApB);
            } else {
                04M.A01(objApB);
                NotesMusicGrootComponent.Companion companion = Tk1.A07;
                String strValueOf = String.valueOf(((MusicData) this.A03).A01);
                int i = (int) this.A01;
                PlayerOrigin playerOrigin = ((UN6) this.A04).A04;
                this.A00 = 1;
                if (companion.A06(playerOrigin, strValueOf, this, i) == r8) {
                    return r8;
                }
            }
        } else {
            1HI r9 = 1HI.A02;
            try {
                try {
                    if (this.A00 != 0) {
                        04M.A01(objApB);
                    } else {
                        04M.A01(objApB);
                        UXn uXn = ((CloseFriendsFeedFragmentNavigation) this.A04).A0N;
                        long j = this.A01;
                        if (uXn.A00.add(Long.valueOf(j))) {
                            NotesRepository notesRepository = (NotesRepository) ANS.A0j(this.A03);
                            this.A00 = 1;
                            objApB = notesRepository.ApB(this, j);
                            if (objApB == r9) {
                                return r9;
                            }
                        }
                    }
                    Note note = (Note) objApB;
                    if (note == null) {
                        unit = Unit.INSTANCE;
                    } else {
                        CloseFriendsFeedFragmentNavigation closeFriendsFeedFragmentNavigation = (CloseFriendsFeedFragmentNavigation) this.A04;
                        WIh wIh = closeFriendsFeedFragmentNavigation.A0O;
                        if (wIh.isAdded() && ((Fragment) wIh).mView != null) {
                            19I.A0H(closeFriendsFeedFragmentNavigation.A0D);
                            if (AbstractC4492MRs.A00(note.A0B, ANR.A1Y(note.A0P), note.A0S, 23E.A04(closeFriendsFeedFragmentNavigation.A01), note.A0W)) {
                                4ax r14 = (4ax) 19I.A0F(closeFriendsFeedFragmentNavigation.A0E);
                                MsgrNoteEntryPoint msgrNoteEntryPoint = MsgrNoteEntryPoint.A08;
                                4ax.A09(msgrNoteEntryPoint, (NoteTypeEnum) null, r14, (Long) null, 0, true, true);
                                InterfaceC0780KpV interfaceC0780KpV = (InterfaceC0780KpV) 19I.A0F(closeFriendsFeedFragmentNavigation.A0C);
                                FbUserSession fbUserSession = closeFriendsFeedFragmentNavigation.A01;
                                interfaceC0780KpV.E8J(closeFriendsFeedFragmentNavigation.A0O, 2lG.A1g, 8eU.A09, msgrNoteEntryPoint, fbUserSession, note, L7B.A06(87), L7B.A06(88));
                                ((CloseFriendsFeedFragmentNavigation) this.A04).A0N.A00.remove(Long.valueOf(this.A01));
                            }
                        }
                        unit = Unit.INSTANCE;
                    }
                    ((CloseFriendsFeedFragmentNavigation) this.A04).A0N.A00.remove(Long.valueOf(this.A01));
                    return unit;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    0sS.A0R("CloseFriendsFeedNav", e2, "Failed to open repost creation for status note %d", new Object[]{7Br.A0w(this.A01)});
                }
            } catch (Throwable th) {
                ((CloseFriendsFeedFragmentNavigation) this.A04).A0N.A00.remove(Long.valueOf(this.A01));
                throw th;
            }
        }
        return Unit.INSTANCE;
    }
}
