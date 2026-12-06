package com.facebook.presence.note.tray;

import X.001;
import X.04M;
import X.18k;
import X.18l;
import X.19I;
import X.1HI;
import X.5Bx;
import X.7Bt;
import X.7aW;
import X.8iT;
import X.Kd7;
import X.QJb;
import X.QJc;
import X.Vuz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.api.model.LightweightInteractions;
import com.facebook.presence.api.model.Reaction;
import com.facebook.presence.note.ui.consumption.reactions.NotesReactionsManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.presence.note.tray.NotesTrayReactionManager$fetchReactions$1", f = "NotesTrayReactionManager.kt", l = {55}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class NotesTrayReactionManager$fetchReactions$1 extends Vuz implements fum {
    public final /* synthetic */ Long $noteId;
    public final /* synthetic */ NotesReactionsManager $notesReactionsManager;
    public int label;
    public final /* synthetic */ 7aW this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotesTrayReactionManager$fetchReactions$1(7aW r2, NotesReactionsManager notesReactionsManager, Long l, 5Bx r5) {
        super(2, r5);
        this.$notesReactionsManager = notesReactionsManager;
        this.$noteId = l;
        this.this$0 = r2;
    }

    public final 5Bx create(Object obj, 5Bx r6) {
        return new NotesTrayReactionManager$fetchReactions$1(this.this$0, this.$notesReactionsManager, this.$noteId, r6);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        1HI r3 = 1HI.A02;
        int i = this.label;
        if (i == 0) {
            04M.A01(obj);
            NotesReactionsManager notesReactionsManager = this.$notesReactionsManager;
            String strA0p = 18l.A0p(this.$noteId);
            this.label = 1;
            obj = notesReactionsManager.A03(strA0p, this);
            if (obj == r3) {
                return r3;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = ((Iterable) obj).iterator();
        while (it.hasNext()) {
            QJc.A1p(((LightweightInteractions) it.next()).A01, arrayListA0z);
        }
        List listA00 = Kd7.A00(arrayListA0z, 19);
        int iA05 = 18k.A05(8iT.A00((8iT) 19I.A0F(this.this$0.A04)), 8iT.A03);
        7aW r0 = this.this$0;
        synchronized (r0.A06) {
            List list = r0.A07;
            list.clear();
            if (!(listA00 instanceof Collection) || !listA00.isEmpty()) {
                Iterator it2 = listA00.iterator();
                while (it2.hasNext()) {
                    if (((Reaction) it2.next()).A00 > iA05) {
                        ArrayList arrayListA0z2 = 001.A0z();
                        for (Object obj2 : listA00) {
                            if (((Reaction) obj2).A00 > iA05) {
                                arrayListA0z2.add(obj2);
                            }
                        }
                        HashSet hashSetA13 = 001.A13();
                        ArrayList arrayListA0z3 = 001.A0z();
                        for (Object obj3 : arrayListA0z2) {
                            7Bt.A1R(((Reaction) obj3).A01, obj3, hashSetA13, arrayListA0z3);
                        }
                        list.addAll(QJb.A1S(arrayListA0z3, 3));
                        break;
                    }
                }
            }
        }
        7aW r1 = this.this$0;
        r1.A08.set(19I.A00(r1.A01));
        return Unit.INSTANCE;
    }
}
