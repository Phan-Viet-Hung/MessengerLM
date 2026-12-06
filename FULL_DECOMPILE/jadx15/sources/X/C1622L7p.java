package X;

import android.content.Context;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.quicksnap.consumption.preview.cornerpeek.MsgrQuicksnapCornerPeekComponent;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.presence.note.repository.NotesRepository;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;

/* JADX INFO: renamed from: X.L7p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1622L7p extends Vuz implements fum {
    public final int $t = 1;
    public int A00;
    public Object A01;
    public Object A02;
    public boolean A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final Object A09;
    public final Object A0A;
    public final boolean A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1622L7p(2np r2, 2np r3, 2Vu r4, 2Vu r5, REI rei, C5782MvS c5782MvS, dOq doq, AtomicReference atomicReference, 5Bx r10, Scg scg, boolean z) {
        super(2, r10);
        this.A0B = z;
        this.A01 = scg;
        this.A04 = atomicReference;
        this.A02 = c5782MvS;
        this.A08 = rei;
        this.A0A = doq;
        this.A05 = r2;
        this.A09 = r4;
        this.A07 = r5;
        this.A06 = r3;
    }

    public final 5Bx create(Object obj, 5Bx r21) {
        if (this.$t == 0) {
            boolean z = this.A03;
            2lT r5 = (2lT) this.A0A;
            Note note = (Note) this.A06;
            MsgrNoteEntryPoint msgrNoteEntryPoint = (MsgrNoteEntryPoint) this.A05;
            return new C1622L7p((UAF) this.A08, msgrNoteEntryPoint, r5, (ThreadKey) this.A09, (7Gy) this.A04, note, (0Jy) this.A07, r21, z, this.A0B);
        }
        boolean z2 = this.A0B;
        Scg scg = (Scg) this.A01;
        AtomicReference atomicReference = (AtomicReference) this.A04;
        C5782MvS c5782MvS = (C5782MvS) this.A02;
        REI rei = (REI) this.A08;
        dOq doq = (dOq) this.A0A;
        C1622L7p c1622L7p = new C1622L7p((2np) this.A05, (2np) this.A06, (2Vu) this.A09, (2Vu) this.A07, rei, c5782MvS, doq, atomicReference, r21, scg, z2);
        c1622L7p.A03 = 001.A1V(obj);
        return c1622L7p;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        2lT r5;
        Object next;
        String str;
        Object objApD = obj;
        if (this.$t != 0) {
            boolean z = this.A03;
            1HI r3 = 1HI.A02;
            if (this.A00 != 0) {
                04M.A01(objApD);
            } else {
                if (objApD instanceof 04K) {
                    04M.A01(objApD);
                }
                if (z) {
                    boolean z2 = this.A0B;
                    Scg scg = (Scg) this.A01;
                    AtomicReference atomicReference = (AtomicReference) this.A04;
                    C5782MvS c5782MvS = (C5782MvS) this.A02;
                    REI rei = (REI) this.A08;
                    dOq doq = (dOq) this.A0A;
                    2np r4 = (2np) this.A05;
                    2Vu r6 = (2Vu) this.A09;
                    2Vu r7 = (2Vu) this.A07;
                    2np r8 = (2np) this.A06;
                    this.A03 = z;
                    this.A00 = 1;
                    if (MsgrQuicksnapCornerPeekComponent.render.12.1.A00(r4, r8, r6, r7, rei, c5782MvS, doq, atomicReference, this, scg, z2) == r3) {
                        return r3;
                    }
                }
            }
        } else {
            1HI r9 = 1HI.A02;
            int i = this.A00;
            String strA00 = 18j.A00(13);
            if (i != 0) {
                r5 = (2lT) this.A02;
                04M.A01(objApD);
            } else {
                04M.A01(objApD);
                if (this.A03) {
                    0sS.A0F(strA00, "NotesConsumptionLaunchTrace stage=chained_fetch_start");
                }
                r5 = (2lT) this.A0A;
                NotesRepository notesRepository = (NotesRepository) 1DJ.A06(r5.A03, 98896);
                Context context = r5.A00;
                this.A01 = null;
                this.A02 = r5;
                this.A00 = 1;
                objApD = notesRepository.ApD(context, this);
                if (objApD == r9) {
                    return r9;
                }
            }
            ArrayList arrayListA0z = 001.A0z();
            for (Object obj2 : (List) objApD) {
                NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) obj2;
                if (!Fv5.A1b(r5.A03, noteWithUserInfo.A01.A18) && 7MZ.A00(noteWithUserInfo.A00)) {
                    arrayListA0z.add(obj2);
                }
            }
            ImmutableList immutableList = r5.A0Q.A04;
            ArrayList arrayListA0z2 = 001.A0z();
            for (Object obj3 : immutableList) {
                if (((7Gy) obj3).A07() != null) {
                    arrayListA0z2.add(obj3);
                }
            }
            ArrayList arrayListA0z3 = 001.A0z();
            Iterator it = arrayListA0z2.iterator();
            while (it.hasNext()) {
                User userA08 = ((7Gy) it.next()).A08();
                if (userA08 != null && (str = userA08.A18) != null) {
                    arrayListA0z3.add(str);
                }
            }
            List listA1V = QJb.A1V(arrayListA0z, new NCH(arrayListA0z3, 0));
            if (this.A03) {
                0sS.A0F(strA00, 0SF.A0V("NotesConsumptionLaunchTrace stage=chained_fetch_complete count=", listA1V.size()));
            }
            if (!listA1V.isEmpty()) {
                Note note = (Note) this.A06;
                Iterator it2 = listA1V.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!AbstractC1600L6t.A10(((NoteWithUserInfo) next).A00).equals(AbstractC1600L6t.A10(note)));
                NoteWithUserInfo noteWithUserInfo2 = (NoteWithUserInfo) next;
                if (noteWithUserInfo2 != null || (noteWithUserInfo2 = (NoteWithUserInfo) QJb.A0y(listA1V)) != null) {
                    if (this.A03) {
                        long j = note.A05;
                        long j2 = noteWithUserInfo2.A00.A05;
                        String str2 = noteWithUserInfo2.A01.A18;
                        StringBuilder sbA0t = 18l.A0t("NotesConsumptionLaunchTrace stage=chained_selected requested=", j);
                        sbA0t.append(" selected=");
                        sbA0t.append(j2);
                        0sS.A0F(strA00, 18n.A0W(" user=", str2, sbA0t));
                    }
                    8eU r15 = 2lT.A00((MsgrNoteEntryPoint) this.A05);
                    UAF uaf = (UAF) this.A08;
                    7Gy r10 = (7Gy) this.A04;
                    1zm r18 = r10.A0A.DIK();
                    csz.A0a(r18);
                    L9j l9jA03 = L9j.A03((ThreadKey) this.A09, noteWithUserInfo2.A00, new NoteViewerDataModel(null, r15, uaf, AjP.A00(r10, 5zX.A2B, 3n2.A00(r10)), r18, r10.C7E().A02, this.A0B), noteWithUserInfo2.A01, listA1V, false);
                    2lT r11 = (2lT) this.A0A;
                    2lT.A01(r11).A05(new RunnableC6338NBn(r11, r10, l9jA03, (0Jy) this.A07, this.A03));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1622L7p(UAF uaf, MsgrNoteEntryPoint msgrNoteEntryPoint, 2lT r4, ThreadKey threadKey, 7Gy r6, Note note, 0Jy r8, 5Bx r9, boolean z, boolean z2) {
        super(2, r9);
        this.A03 = z;
        this.A0A = r4;
        this.A06 = note;
        this.A05 = msgrNoteEntryPoint;
        this.A08 = uaf;
        this.A04 = r6;
        this.A0B = z2;
        this.A09 = threadKey;
        this.A07 = r8;
    }
}
