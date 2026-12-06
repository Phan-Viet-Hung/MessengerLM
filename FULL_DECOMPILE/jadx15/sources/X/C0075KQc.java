package X;

import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: renamed from: X.KQc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0075KQc implements InterfaceC0792Kph {
    public final int $t;
    public final Object A00;

    @NeverInline
    public C0075KQc(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // X.InterfaceC0792Kph
    public void ELw(Integer num) {
    }

    @Override // X.InterfaceC0792Kph
    public void EM3(Integer num) {
    }

    @Override // X.InterfaceC0792Kph
    public void EM4(Integer num) {
    }

    @Override // X.InterfaceC0792Kph
    public void onDismiss() {
        if (this.$t == 0) {
            JzU jzU = (JzU) this.A00;
            if (HqB.A1b(jzU.A03)) {
                JzU.A00(jzU).A1s(false);
                return;
            }
            return;
        }
        C0049KPc c0049KPc = (C0049KPc) this.A00;
        I0d i0d = c0049KPc.A01;
        I0d.A01(i0d);
        i0d.A03 = new Jrh();
        c0049KPc.A02.A02();
    }
}
