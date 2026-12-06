package X;

import com.facebook.presence.note.settings.model.NotesAudienceControlType;

/* JADX INFO: renamed from: X.MwA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5826MwA implements cKL {
    public final /* synthetic */ C1791LFi A00;

    public C5826MwA(C1791LFi c1791LFi) {
        this.A00 = c1791LFi;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    public void F7d(InterfaceC6667NQm interfaceC6667NQm) throws 0Up {
        boolean z;
        boolean z2;
        boolean z3;
        C1791LFi c1791LFi = this.A00;
        C4692MZz c4692MZz = C1791LFi.A06(c1791LFi).A0o;
        Yoq yoq = c4692MZz.A03;
        C2523Ldq c2523Ldq = (C2523Ldq) yoq.getValue();
        boolean z4 = c2523Ldq.A06;
        if (z4 && (interfaceC6667NQm instanceof C2543LeR)) {
            C2543LeR c2543LeR = (C2543LeR) interfaceC6667NQm;
            if (c2543LeR.A00 > 0) {
                z = c2543LeR.A02 ? false : true;
            }
        }
        if (interfaceC6667NQm.equals(C5828MwC.A00)) {
            z2 = false;
        } else {
            if (!interfaceC6667NQm.equals(C5829MwD.A00)) {
                if (interfaceC6667NQm instanceof C2542LeQ) {
                    if (c4692MZz.A02 == 0Rv.A00) {
                        z2 = false;
                    }
                } else {
                    if (!(interfaceC6667NQm instanceof C2543LeR)) {
                        throw 18k.A1A();
                    }
                    if (c4692MZz.A02 == 0Rv.A00 && ((C2543LeR) interfaceC6667NQm).A00 <= 0) {
                        z2 = false;
                    }
                }
            }
            z2 = true;
            c4692MZz.A02 = null;
        }
        if (z4) {
            z3 = z2 ? false : true;
        }
        yoq.Fpa(C2523Ldq.A00(interfaceC6667NQm, null, c2523Ldq, null, 955, 0L, z3, false));
        if (z) {
            C1791LFi.A0I(NotesAudienceControlType.CLOSE_FRIENDS, c1791LFi);
        }
    }
}
