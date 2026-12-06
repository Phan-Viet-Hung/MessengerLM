package com.facebook.presence.note.ui.shared;

import X.04M;
import X.072;
import X.0MK;
import X.0sS;
import X.18k;
import X.18l;
import X.18w;
import X.1B2;
import X.1DJ;
import X.1EX;
import X.1G9;
import X.1HI;
import X.1bk;
import X.1cj;
import X.1cl;
import X.34p;
import X.39B;
import X.4li;
import X.5Bx;
import X.5Jf;
import X.63B;
import X.7Br;
import X.7IE;
import X.8iT;
import X.AbstractC1602L6v;
import X.AbstractC4929Mdz;
import X.C6437NGf;
import X.C6492NJr;
import X.C6499NJy;
import X.EnumC4131MDa;
import X.HqB;
import X.HqE;
import X.LU2;
import X.LVO;
import X.NGZ;
import X.NGa;
import X.NIB;
import X.NVC;
import X.NYX;
import X.QJa;
import X.csz;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotesCreationScreenInfoManager {
    public 5Jf A00;
    public final 0MK A01 = 18w.A00(98853);
    public final 8iT A02;
    public final FbUserSession A03;

    public NotesCreationScreenInfoManager(FbUserSession fbUserSession) {
        this.A03 = fbUserSession;
        this.A02 = (8iT) 1DJ.A06(fbUserSession, 131125);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    public static final Object A00(NotesAudienceControlType notesAudienceControlType, NotesCreationScreenInfoManager notesCreationScreenInfoManager, 5Bx r19) {
        boolean z;
        NGa nGa;
        if (r19 instanceof NGa) {
            z = ((NGa) r19).$t == 1;
        }
        if (z) {
            nGa = (NGa) r19;
            int i = nGa.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                nGa.A00 = i - Integer.MIN_VALUE;
            } else {
                nGa = new NGa(notesCreationScreenInfoManager, r19, 1);
            }
        } else {
            nGa = new NGa(notesCreationScreenInfoManager, r19, 1);
        }
        Object obj = nGa.A05;
        1HI r1 = 1HI.A02;
        int i2 = nGa.A00;
        try {
            if (i2 == 0) {
                04M.A01(obj);
                String strA01 = AbstractC4929Mdz.A01(notesAudienceControlType);
                072 r6 = GraphQlCallInput.A02.A02();
                GraphQlQueryParamSet graphQlQueryParamSetA0A = HqB.A0A(r6, strA01, "new_audience_setting");
                GraphQlQueryParamSet.A00(r6, graphQlQueryParamSetA0A, "params");
                SettableFuture settableFutureA00 = 34p.A00(HqE.A0J(notesCreationScreenInfoManager.A03, 1), 1cj.A00(graphQlQueryParamSetA0A, new 1cl(LU2.class, "MessengerNotesUpdateAudienceSettingMutation", (String) null, (String) null, "fbandroid", C6499NJy.A00, -797183022, 0, 2029661176L, 2029661176L, false)));
                NGa.A01(nGa, 1);
                if (4li.A00(settableFutureA00, nGa) == r1) {
                    return r1;
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
            }
        } catch (Exception e) {
            0sS.A0H("NotesCreationScreenInfoManager", "Error updating audience settings", e);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    public static final Object A01(NotesCreationScreenInfoManager notesCreationScreenInfoManager, List list, 5Bx r18) {
        C6437NGf c6437NGfA00;
        NVC nvc;
        if (r18 instanceof C6437NGf) {
            c6437NGfA00 = (C6437NGf) r18;
            if (c6437NGfA00.$t == 2) {
                int i = c6437NGfA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6437NGfA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6437NGfA00 = C6437NGf.A00(notesCreationScreenInfoManager, r18, 2);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(notesCreationScreenInfoManager, r18, 2);
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(notesCreationScreenInfoManager, r18, 2);
        }
        Object objA00 = c6437NGfA00.A04;
        1HI r2 = 1HI.A02;
        int i2 = c6437NGfA00.A00;
        try {
            if (i2 == 0) {
                04M.A01(objA00);
                ArrayList arrayListA02 = 39B.A02(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayListA02.add(((EnumC4131MDa) it.next()).value);
                }
                SettableFuture settableFutureA00 = 34p.A00(HqE.A0J(notesCreationScreenInfoManager.A03, 1), 7Br.A0O(AbstractC1602L6v.A0V(new 1bk(arrayListA02, 71)), new 1cj(LVO.class, "MessengerNotesCreationScreenInfoQuery", (String) null, "fbandroid", C6492NJr.A00, 797654470, 0, 88060150L, 88060150L, false)));
                C6437NGf.A02(c6437NGfA00, 1);
                objA00 = 4li.A00(settableFutureA00, c6437NGfA00);
                if (objA00 == r2) {
                    return r2;
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(objA00);
            }
            63B r4 = (63B) objA00;
            if (r4 == null || (nvc = (NVC) r4.Cue()) == null) {
                return null;
            }
            return nvc.Dfp();
        } catch (Exception e) {
            0sS.A0H("NotesCreationScreenInfoManager", "Failed to fetch creation screen info", e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    public final Object A02(5Bx r7) {
        NGZ ngz;
        7IE r0;
        if (r7 instanceof NGZ) {
            ngz = (NGZ) r7;
            if (ngz.$t == 5) {
                int i = ngz.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngz.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngz = new NGZ(this, r7, 5);
                }
            } else {
                ngz = new NGZ(this, r7, 5);
            }
        } else {
            ngz = new NGZ(this, r7, 5);
        }
        Object objA01 = ngz.A03;
        1HI r3 = 1HI.A02;
        int i2 = ngz.A00;
        if (i2 != 0) {
            if (i2 == 1) {
                04M.A01(objA01);
            } else {
                if (i2 != 2) {
                    throw 18k.A0i();
                }
                04M.A01(objA01);
            }
            return Unit.INSTANCE;
        }
        04M.A01(objA01);
        QJa qJa = QJa.A00;
        ngz.A00 = 1;
        objA01 = A01(this, qJa, ngz);
        if (objA01 == r3) {
            return r3;
        }
        NYX nyx = (NYX) objA01;
        NotesAudienceControlType notesAudienceControlTypeA00 = (nyx == null || (r0 = nyx.BUS()) == null) ? null : AbstractC4929Mdz.A00(r0);
        NGZ.A01(ngz, 2);
        8iT r1 = this.A02;
        if (notesAudienceControlTypeA00 != null) {
            r1.A04(notesAudienceControlTypeA00);
        } else if (!r1.A06()) {
            A04(NotesAudienceControlType.FRIENDS);
        }
        return Unit.INSTANCE;
    }

    public final void A03() {
        5Jf r1 = this.A00;
        if (r1 != null) {
            r1.AUe((CancellationException) null);
        }
    }

    public final void A04(NotesAudienceControlType notesAudienceControlType) {
        csz.A0n(notesAudienceControlType);
        this.A02.A04(notesAudienceControlType);
        18l.A1N(this.A01);
        if (18k.A1Y(1B2.A06(), 72339876474261924L)) {
            1G9.A06(new NotesCreationScreenInfoManager$updateAudienceSettings$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), new NIB(notesAudienceControlType, this, (5Bx) null, 70), 1EX.A08());
        }
    }
}
