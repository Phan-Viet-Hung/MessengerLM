package X;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.L8c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1635L8c implements NTR, 0Vk {
    public final List A00 = 001.A0z();

    public 0OP EO7(View view, 0OP r4) {
        csz.A0n(view);
        csz.A0o(r4);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((0Vk) it.next()).EO7(view, r4);
        }
        return r4;
    }

    @Override // X.NTR
    public void EbV(0R4 r3) {
        csz.A0n(r3);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((NTR) it.next()).EbV(r3);
        }
    }

    @Override // X.NTR
    public void Ewo(0R4 r3) {
        csz.A0n(r3);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((NTR) it.next()).Ewo(r3);
        }
    }

    @Override // X.NTR
    public void Exy(0OP r3, List list) {
        csz.A0n(r3);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((NTR) it.next()).Exy(r3, list);
        }
    }

    @Override // X.NTR
    public void F75(0Rr r3, 0R4 r4) {
        csz.A0n(r4);
        csz.A0o(r3);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((NTR) it.next()).F75(r3, r4);
        }
    }
}
