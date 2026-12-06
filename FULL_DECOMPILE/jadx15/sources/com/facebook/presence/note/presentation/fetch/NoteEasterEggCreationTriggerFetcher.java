package com.facebook.presence.note.presentation.fetch;

import X.001;
import X.04M;
import X.0V3;
import X.0sS;
import X.18k;
import X.1HI;
import X.1cj;
import X.34p;
import X.39B;
import X.39F;
import X.4OV;
import X.4li;
import X.5Bx;
import X.63B;
import X.7Br;
import X.C2378Lb1;
import X.C2408LbV;
import X.C6494NJt;
import X.FMQ;
import X.HqE;
import X.LVT;
import X.NGZ;
import X.NVF;
import X.NYY;
import X.NZZ;
import X.QJa;
import X.dzS;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.presentation.models.NotePresentationSerialized;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NoteEasterEggCreationTriggerFetcher {
    public FbUserSession A00;
    public 4OV A01;

    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    public final Object A00(5Bx r19) {
        boolean z;
        NGZ ngz;
        ImmutableList<NZZ> immutableListDbP;
        Long lA0A;
        if (r19 instanceof NGZ) {
            z = ((NGZ) r19).$t == 3;
        }
        if (z) {
            ngz = (NGZ) r19;
            int i = ngz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                ngz.A00 = i - Integer.MIN_VALUE;
            } else {
                ngz = new NGZ(this, r19, 3);
            }
        } else {
            ngz = new NGZ(this, r19, 3);
        }
        Object objA00 = ngz.A03;
        ArrayList arrayListA0z = 1HI.A02;
        int i2 = ngz.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            SettableFuture settableFutureA00 = 34p.A00(HqE.A0J(this.A00, 1), 7Br.A0O(7Br.A0Q(), new 1cj(LVT.class, "MessengerNotesEasterEggTriggersQuery", (String) null, "fbandroid", C6494NJt.A00, -542250259, 0, 751518713L, 751518713L, false)));
            ngz.A01 = null;
            ngz.A02 = null;
            ngz.A00 = 1;
            objA00 = 4li.A00(settableFutureA00, ngz);
            if (objA00 != arrayListA0z) {
            }
            return arrayListA0z;
        }
        if (i2 != 1) {
            throw 18k.A0i();
        }
        04M.A01(objA00);
        NVF nvf = (NVF) ((63B) objA00).Cue();
        if (nvf == null || (immutableListDbP = nvf.DbP()) == null) {
            return QJa.A00;
        }
        arrayListA0z = 001.A0z();
        for (NZZ nzz : immutableListDbP) {
            String id = nzz.getId();
            C2408LbV c2408LbV = null;
            if (id != null && (lA0A = 39F.A0A(id)) != null) {
                long jLongValue = lA0A.longValue();
                String strCft = nzz.Cft();
                if (strCft != null) {
                    try {
                        4OV r1 = this.A01;
                        0V3[] r0 = NotePresentationSerialized.A06;
                        NotePresentation notePresentationA00 = ((NotePresentationSerialized) r1.A00(strCft, FMQ.A00)).A00();
                        ImmutableList<NYY> immutableListDFo = nzz.DFo();
                        ArrayList arrayListA02 = 39B.A02(immutableListDFo);
                        for (NYY nyy : immutableListDFo) {
                            boolean zBvD = nyy.BvD();
                            String strCqb = nyy.Cqb();
                            C2378Lb1 c2378Lb1 = new C2378Lb1();
                            c2378Lb1.A01 = zBvD;
                            c2378Lb1.A00 = strCqb;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA02.add(c2378Lb1);
                        }
                        C2408LbV c2408LbV2 = new C2408LbV();
                        c2408LbV2.A00 = jLongValue;
                        c2408LbV2.A01 = notePresentationA00;
                        c2408LbV2.A02 = arrayListA02;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c2408LbV = c2408LbV2;
                    } catch (dzS e) {
                        0sS.A0H("NoteEasterEggCreationTriggerFetcher", "Failed to deserialize easter egg", e);
                    }
                }
            }
            if (c2408LbV != null) {
                arrayListA0z.add(c2408LbV);
            }
        }
        return arrayListA0z;
    }
}
